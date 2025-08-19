package com.ss.android.ugc.aweme.setting;

import android.content.res.Resources;
import android.os.Build;
import android.util.ArrayMap;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ResourcesCacheCleaner {
    public static final ResourcesCacheCleaner INSTANCE = new ResourcesCacheCleaner();

    public final void clean(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                cleanNougats(resources);
            } else {
                cleanMarshmallows(resources);
            }
        } catch (ReflectException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res41", "cle1", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CrashlyticsWrapper.log("fail resources clean: " + e.getCause());
        }
    }

    private final void cleanLollipops(Resources resources) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear((ArrayMap) Reflect.on(resources).get("mDrawableCache", new Class[0]));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear((ArrayMap) Reflect.on(resources).get("mColorDrawableCache", new Class[0]));
        ((LongSparseArray) Reflect.on(resources).get("mComplexColorCache", new Class[0])).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear((ArrayMap) Reflect.on(Reflect.on(resources).get("mAnimatorCache", new Class[0])).get("mCache", new Class[0]));
    }

    private final void cleanMarshmallows(Resources resources) {
        Object obj = Reflect.on(resources).get("mDrawableCache", new Class[0]);
        Intrinsics.checkNotNull(obj);
        cleanThemedCaches(obj);
        Object obj2 = Reflect.on(resources).get("mColorDrawableCache", new Class[0]);
        Intrinsics.checkNotNull(obj2);
        cleanThemedCaches(obj2);
        Object obj3 = Reflect.on(resources).get("mComplexColorCache", new Class[0]);
        Intrinsics.checkNotNull(obj3);
        cleanThemedCaches(obj3);
        Object obj4 = Reflect.on(resources).get("mAnimatorCache", new Class[0]);
        Intrinsics.checkNotNull(obj4);
        cleanThemedCaches(obj4);
    }

    private final void cleanNougats(Resources resources) {
        Object obj = Reflect.on(resources).get("mResourcesImpl", new Class[0]);
        Object obj2 = Reflect.on(obj).get("mDrawableCache", new Class[0]);
        Intrinsics.checkNotNull(obj2);
        cleanThemedCaches(obj2);
        Object obj3 = Reflect.on(obj).get("mColorDrawableCache", new Class[0]);
        Intrinsics.checkNotNull(obj3);
        cleanThemedCaches(obj3);
        Object obj4 = Reflect.on(obj).get("mComplexColorCache", new Class[0]);
        Intrinsics.checkNotNull(obj4);
        cleanThemedCaches(obj4);
        Object obj5 = Reflect.on(obj).get("mAnimatorCache", new Class[0]);
        Intrinsics.checkNotNull(obj5);
        cleanThemedCaches(obj5);
    }

    private final void cleanThemedCaches(Object obj) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2;
        Reflect reflectOn = Reflect.on(obj);
        ArrayMap arrayMap = null;
        if (reflectOn != null) {
            longSparseArray = (LongSparseArray) reflectOn.get("mNullThemedEntries", new Class[0]);
        } else {
            longSparseArray = null;
        }
        Reflect reflectOn2 = Reflect.on(obj);
        if (reflectOn2 != null) {
            longSparseArray2 = (LongSparseArray) reflectOn2.get("mUnthemedEntries", new Class[0]);
        } else {
            longSparseArray2 = null;
        }
        Reflect reflectOn3 = Reflect.on(obj);
        if (reflectOn3 != null) {
            arrayMap = (ArrayMap) reflectOn3.get("mThemedEntries", new Class[0]);
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
        if (longSparseArray2 != null) {
            longSparseArray2.clear();
        }
        if (arrayMap != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(arrayMap);
        }
    }
}
