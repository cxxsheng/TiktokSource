package com.bytedance.wttsharesdk.factory;

import X.C20717315vM;
import X.C20717415vN;
import android.app.Activity;

/* loaded from: classes38.dex */
public class ToutiaoShareHelperFactory {
    public static C20717415vN newToutiaoShareHelper(Activity activity, String str, String str2) {
        return newToutiaoShareHelper(activity, str, str2, null);
    }

    public static C20717415vN newToutiaoShareHelper(Activity activity, String str, String str2, String str3) {
        return new C20717415vN(activity, new C20717315vM(str, str2, str3));
    }
}
