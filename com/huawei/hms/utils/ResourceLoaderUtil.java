package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public abstract class ResourceLoaderUtil {
    public static Context a;
    public static String b;

    public static Context getmContext() {
        return a;
    }

    public static int getAnimId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "anim", b);
    }

    public static int getColorId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "color", b);
    }

    public static Drawable getDrawable(String str) {
        return a.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "drawable", b);
    }

    public static int getIdId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "id", b);
    }

    public static int getLayoutId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "layout", b);
    }

    public static int getStringId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "string", b);
    }

    public static int getStyleId(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(a.getResources(), str, "style", b);
    }

    public static void setmContext(Context context) {
        a = context;
        b = context.getPackageName();
    }

    public static String getString(String str) {
        return a.getResources().getString(getStringId(str));
    }

    public static String getString(String str, Object... objArr) {
        return a.getResources().getString(getStringId(str), objArr);
    }
}
