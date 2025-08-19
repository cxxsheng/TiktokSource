package com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.utils;

import X.C2236081CXb;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ThemeHelperProxy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(543));

    public static Drawable LIZ(Context context) {
        boolean z;
        Drawable drawable;
        Lazy lazy = LIZ;
        ConcurrentHashMap cache = (ConcurrentHashMap) lazy.getValue();
        Intrinsics.checkNotNullParameter(cache, "cache");
        Integer numLJFF = C2236081CXb.LIZIZ.LJFF();
        if (numLJFF != null && numLJFF.intValue() > cache.size()) {
            z = true;
        } else {
            z = false;
        }
        Drawable nightDrawable = null;
        if (z) {
            Reference reference = (Reference) ((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(R.drawable.__res_0x7f0840bf));
            if (reference != null && (drawable = (Drawable) reference.get()) != null) {
                ALog.i("ThemeHelperProxy", "getNightDrawable is called, it hit cache.");
                return drawable;
            }
            if (context != null) {
                nightDrawable = ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf);
            }
            ((ConcurrentHashMap) lazy.getValue()).put(Integer.valueOf(R.drawable.__res_0x7f0840bf), new WeakReference(nightDrawable));
            ALog.i("ThemeHelperProxy", "getNightDrawable is called, it not hit cache.");
            return nightDrawable;
        }
        ALog.i("ThemeHelperProxy", "getNightDrawable is called, origin code.");
        if (context == null) {
            return null;
        }
        return ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf);
    }
}
