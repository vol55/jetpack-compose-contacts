package com.example.jetpackcomposecontacts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackcomposecontacts.ui.theme.JetpackComposeContactsTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContactDetails(
                contact = Contact(
                    name = "Алексей",
                    surname = "Сергеевич",
                    familyName = "Кузнецов",
                    imageRes = R.drawable.contact_image,
                    isFavorite = true,
                    phone = "+7 921 555 66 77",
                    address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                    email = "akuznetsov@example.com"
                )
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ContactPreviewPortrait() {
    JetpackComposeContactsTheme {
        ContactDetails(
            contact = Contact(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                imageRes = null,
                isFavorite = true,
                phone = "+7 495 495 95 95",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                email = "ELukashin@practicum.ru"
            )
        )
    }
}

@Preview(
    showBackground = true, widthDp = 891, heightDp = 411
)
@Composable
fun ContactPreviewLandscape1() {
    JetpackComposeContactsTheme {
        ContactDetails(
            contact = Contact(
                name = "Мария",
                surname = null,
                familyName = "Петрова",
                imageRes = null,
                isFavorite = false,
                phone = "+7 916 123 45 67",
                address = "г. Санкт-Петербург, Невский пр., д. 100",
                email = "mpetrova@example.com"
            )
        )
    }
}

@Preview(
    showBackground = true, widthDp = 891, heightDp = 411
)
@Composable
fun ContactPreviewLandscape2() {
    JetpackComposeContactsTheme {
        ContactDetails(
            contact = Contact(
                name = "Мария",
                surname = null,
                familyName = "Петрова",
                imageRes = null,
                isFavorite = false,
                phone = "+7 916 123 45 67",
                address = "г. Санкт-Петербург, Невский пр., д. 100",
                email = null
            )
        )
    }
}
