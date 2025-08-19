package com.bytedance.minigame.merge.appbase.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;

/* loaded from: classes4.dex */
public class ResUtils {
    public static Resources getResources() {
        return BdpBaseApp.getApplication().getResources();
    }

    public static int getColor(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(BdpBaseApp.getApplication(), i);
    }

    public static float getDimension(int i) {
        return getResources().getDimension(i);
    }

    public static Drawable getDrawable(int i) {
        return ContextCompat.getDrawable(BdpBaseApp.getApplication(), i);
    }

    public static int getInteger(int i) {
        return getResources().getInteger(i);
    }

    public static String getString(int i) {
        return BdpBaseApp.getApplication().getString(i);
    }

    public static int getColor(Context context, int i) {
        return getColor(i);
    }

    public static Drawable getDrawable(Context context, int i) {
        return getDrawable(i);
    }

    public static String getString(int i, Object... objArr) {
        return BdpBaseApp.getApplication().getString(i, objArr);
    }
}
