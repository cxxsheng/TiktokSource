package ms.bd.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class l1 {
    public static String a(Context context) {
        String str = "null_";
        if (context == null) {
            return null;
        }
        try {
            String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "default_input_method");
            if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString)) {
                if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.contains("/")) {
                    str = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.split("/")[0];
                } else {
                    str = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
                }
            }
        } catch (Throwable th) {
            try {
                str = str + th.getMessage();
            } catch (Throwable unused) {
            }
        }
        StringBuilder sb = new StringBuilder(str);
        try {
            Iterator<InputMethodInfo> it = ((InputMethodManager) context.getSystemService("input_method")).getInputMethodList().iterator();
            while (it.hasNext()) {
                String packageName = it.next().getPackageName();
                if (!TextUtils.isEmpty(packageName) && sb.indexOf(packageName) < 0) {
                    sb.append("[<!>]");
                    sb.append(packageName);
                }
            }
        } catch (Throwable unused2) {
        }
        return sb.toString();
    }

    public static String b(Context context) {
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
        String str = "null_";
        if (context == null) {
            return null;
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "default_input_method");
        } catch (Throwable th) {
            try {
                strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = "null_" + th.getMessage();
            } catch (Throwable unused) {
            }
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString)) {
            if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.contains("/")) {
                strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.split("/")[0];
            }
            str = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
        }
        return new StringBuilder(str).toString();
    }
}
