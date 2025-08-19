package com.ss.android.ugc.aweme.feed.mask.utils;

import X.C14AO;
import X.C14AS;
import android.text.TextUtils;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class VideoMaskChecker {
    public static final Map<String, C14AO> LIZ;

    static {
        Map<String, C14AO> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, C14AO>() { // from class: com.ss.android.ugc.aweme.feed.mask.utils.VideoMaskChecker$checkResults$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, C14AO>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, C14AO>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<C14AO> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<C14AO> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(C14AO c14ao) {
                return super.containsValue((Object) c14ao);
            }

            public /* bridge */ C14AO get(String str) {
                return (C14AO) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof C14AO)) {
                    return false;
                }
                return containsValue((C14AO) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C14AO remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ C14AO get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ C14AO remove(String str) {
                return (C14AO) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, C14AO> entry) {
                String key;
                Log log = Log.INSTANCE;
                Map<String, C14AO> map = VideoMaskChecker.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeEldestEntry : key = ");
                C14AO value = null;
                if (entry != null) {
                    key = entry.getKey();
                } else {
                    key = null;
                }
                sb.append(key);
                sb.append(" , value = ");
                if (entry != null) {
                    value = entry.getValue();
                }
                sb.append(value);
                log.d("VideoMaskChecker", StringBuilderCache.release(sb));
                if (size() > PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJFF()) {
                    return true;
                }
                return false;
            }

            public /* bridge */ C14AO getOrDefault(String str, C14AO c14ao) {
                return (C14AO) super.getOrDefault((Object) str, (String) c14ao);
            }

            public /* bridge */ boolean remove(String str, C14AO c14ao) {
                return super.remove((Object) str, (Object) c14ao);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (C14AO) obj2);
            }

            public final /* bridge */ C14AO getOrDefault(Object obj, C14AO c14ao) {
                if (!(obj instanceof String)) {
                    return c14ao;
                }
                return getOrDefault((String) obj, c14ao);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof C14AO)) {
                    return false;
                }
                return remove((String) obj, (C14AO) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZ = mapSynchronizedMap;
    }

    public static Pair LJ() {
        Pair<Integer, Float> pairLJ = PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJ();
        if (pairLJ == null) {
            return TuplesKt.to(4, Float.valueOf(0.3f));
        }
        return pairLJ;
    }

    public static long LIZIZ(float f) {
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        float fLJIJ = 1.0f;
        if (f >= playerSettingCenter.getVideoBrightConfig().LJIJI()) {
            if (f > playerSettingCenter.getVideoBrightConfig().LJIILLIIL()) {
                fLJIJ = playerSettingCenter.getVideoBrightConfig().LJIJ() / playerSettingCenter.getVideoBrightConfig().LJIILL();
            } else {
                fLJIJ = 1.0f - ((1.0f - (playerSettingCenter.getVideoBrightConfig().LJIJ() / playerSettingCenter.getVideoBrightConfig().LJIILL())) * ((float) Math.pow((f - playerSettingCenter.getVideoBrightConfig().LJIJI()) / (playerSettingCenter.getVideoBrightConfig().LJIILLIIL() - playerSettingCenter.getVideoBrightConfig().LJIJI()), playerSettingCenter.getVideoBrightConfig().LJIIJ())));
            }
        }
        float fLJIILL = playerSettingCenter.getVideoBrightConfig().LJIILL() * fLJIJ;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateTargetInterval :lightStd = ");
        sb.append(f);
        sb.append(",ratio = ");
        sb.append(fLJIJ);
        sb.append(",interval = ");
        sb.append(fLJIILL);
        sb.append('}');
        log.d("VideoMaskChecker", StringBuilderCache.release(sb));
        return (long) fLJIILL;
    }

    public static Pair LIZLLL(int i, Aweme aweme) {
        float fFloatValue;
        Float fLIZIZ = VideoBottomLightUtilsKt.LIZIZ("std_br_l", aweme, i);
        float fFloatValue2 = -1.0f;
        if (fLIZIZ != null) {
            fFloatValue = fLIZIZ.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        Float fLIZIZ2 = VideoBottomLightUtilsKt.LIZIZ("ratio_br_l", aweme, i);
        if (fLIZIZ2 != null) {
            fFloatValue2 = fLIZIZ2.floatValue();
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLightInfoByMeta : videoBottomLightMean = ");
        sb.append(fFloatValue2);
        sb.append(",videoBottomLightStd = ");
        sb.append(fFloatValue);
        log.d("VideoMaskChecker", StringBuilderCache.release(sb));
        return new Pair(Float.valueOf(fFloatValue2 / 255), Float.valueOf(fFloatValue));
    }

    public static Pair LIZ(View view, View view2, CheckType checkType) {
        int measuredHeight;
        int measuredHeight2;
        double d;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int measuredHeight3;
        int measuredHeight4;
        double d2;
        double d3;
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (checkType == CheckType.INIT && PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJI()) {
            return LJ();
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getVideoBrightConfig().LJII() == 1) {
            int[] iArr = new int[2];
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nv7)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr);
            }
            if (view2 != null && view2.getVisibility() == 0) {
                measuredHeight3 = view2.getMeasuredHeight();
            } else {
                measuredHeight3 = 0;
            }
            int i3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
            int i4 = iArr[1];
            while (i4 > i3) {
                i4 -= i3;
            }
            int i5 = i3 - i4;
            int iMax = Math.max(i5, measuredHeight3);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateBottomLightIndex : authorLayout = ");
            sb.append(iArr[0]);
            sb.append('*');
            sb.append(iArr[1]);
            sb.append(",authorHeight = ");
            sb.append(i5);
            sb.append("maskView height = ");
            sb.append(measuredHeight3);
            sb.append(",maskLayerHeight = ");
            sb.append(iMax);
            log.d("VideoMaskChecker", StringBuilderCache.release(sb));
            if (view == null || (measuredHeight4 = view.getMeasuredHeight()) <= 0) {
                int[] iArr2 = new int[2];
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
                }
                int i6 = iArr2[1];
                while (i6 > i3) {
                    i6 -= i3;
                }
                measuredHeight4 = i3 - i6;
                Log log2 = Log.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("calculateBottomLightIndex : rootViewLocation = ");
                sb2.append(iArr2[0]);
                sb2.append('*');
                sb2.append(iArr2[1]);
                sb2.append(",rootViewAboveBottomHeight = ");
                sb2.append(measuredHeight4);
                sb2.append(' ');
                log2.d("VideoMaskChecker", StringBuilderCache.release(sb2));
            }
            float f = iMax / measuredHeight4;
            Log.INSTANCE.d("VideoMaskChecker", " maskLayerHeight = " + iMax + ",displayHeight = " + measuredHeight4 + ",ratio = " + f + ",screenHeight = " + i3);
            double d4 = (double) f;
            if (d4 > 0.0d && d4 <= 0.1d) {
                i2 = 0;
            } else if (d4 > 0.1d && d4 <= 0.15d) {
                i2 = 1;
            } else {
                if (d4 > 0.15d) {
                    d2 = 0.2d;
                    if (d4 <= 0.2d) {
                        i2 = 2;
                    }
                } else {
                    d2 = 0.2d;
                }
                if (d4 > d2) {
                    d3 = 0.25d;
                    if (d4 <= 0.25d) {
                        i2 = 3;
                    }
                } else {
                    d3 = 0.25d;
                }
                if (d4 > d3 && d4 <= 0.3d) {
                    i2 = 4;
                } else {
                    i2 = 5;
                }
            }
            return new Pair(Integer.valueOf(i2), Float.valueOf(f));
        }
        if (playerSettingCenter.getVideoBrightConfig().LJII() == 2) {
            int[] iArr3 = new int[2];
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nv7)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr3);
            }
            if (view2 != null && view2.getVisibility() == 0) {
                measuredHeight = view2.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            int i7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
            int i8 = iArr3[1];
            while (i8 < 0) {
                i8 += i7;
            }
            while (i8 > i7) {
                i8 -= i7;
            }
            int i9 = i7 - i8;
            int iMax2 = Math.max(i9, measuredHeight);
            Log log3 = Log.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("calculateBottomLightIndex : authorLayout = ");
            sb3.append(iArr3[0]);
            sb3.append('*');
            sb3.append(iArr3[1]);
            sb3.append(",authorHeight = ");
            sb3.append(i9);
            sb3.append("maskView height = ");
            sb3.append(measuredHeight);
            sb3.append(",maskLayerHeight = ");
            sb3.append(iMax2);
            log3.d("VideoMaskChecker", StringBuilderCache.release(sb3));
            if (view == null || (measuredHeight2 = view.getMeasuredHeight()) <= 0) {
                int[] iArr4 = new int[2];
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr4);
                }
                int i10 = iArr4[1];
                while (i10 < 0) {
                    i10 += i7;
                }
                while (i10 > i7) {
                    i10 -= i7;
                }
                measuredHeight2 = i7 - i10;
                Log log4 = Log.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("calculateBottomLightIndex : rootViewLocation = ");
                sb4.append(iArr4[0]);
                sb4.append('*');
                sb4.append(iArr4[1]);
                sb4.append(",rootViewAboveBottomHeight = ");
                sb4.append(measuredHeight2);
                sb4.append(' ');
                log4.d("VideoMaskChecker", StringBuilderCache.release(sb4));
            }
            float f2 = iMax2 / measuredHeight2;
            Log.INSTANCE.d("VideoMaskChecker", " maskLayerHeight = " + iMax2 + ",displayHeight = " + measuredHeight2 + ",ratio = " + f2 + ",screenHeight = " + i7);
            double d5 = (double) f2;
            if (d5 > 0.0d && d5 <= 0.1d) {
                i = 0;
            } else if (d5 > 0.1d && d5 <= 0.15d) {
                i = 1;
            } else if (d5 > 0.15d && d5 <= 0.2d) {
                i = 2;
            } else {
                if (d5 > 0.2d) {
                    d = 0.25d;
                    if (d5 <= 0.25d) {
                        i = 3;
                    }
                } else {
                    d = 0.25d;
                }
                if (d5 > d && d5 <= 0.3d) {
                    i = 4;
                } else {
                    i = 5;
                }
            }
            return new Pair(Integer.valueOf(i), Float.valueOf(f2));
        }
        return LJ();
    }

    public static C14AO LIZJ(Aweme aweme, View view, View view2, View view3, CheckType checkType) {
        String aid;
        String desc;
        int iIntValue;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        boolean z;
        String strRelease;
        int iIntValue2;
        float fFloatValue4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z2;
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkVideoBottomLight : aweme:");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",desc = ");
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(",checkType = ");
        sb.append(checkType);
        log.d("VideoMaskChecker", StringBuilderCache.release(sb));
        if (aweme == null) {
            return null;
        }
        String strValueOf = String.valueOf(aweme.getAid());
        Map<String, C14AO> map = LIZ;
        C14AO c14ao = map.get(strValueOf);
        if (c14ao != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getCheckResult from cache whit aid,cacheKey = ");
            sb2.append(strValueOf);
            sb2.append(",result = ");
            sb2.append(c14ao);
            log.d("VideoMaskChecker", StringBuilderCache.release(sb2));
            return c14ao;
        }
        if (checkType == CheckType.OBTAIN) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strValueOf);
            sb3.append("-LAST");
            String strRelease2 = StringBuilderCache.release(sb3);
            C14AO c14ao2 = map.get(strRelease2);
            if (c14ao2 == null) {
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getCheckResult from last cache,cacheKey = ");
            sb4.append(strRelease2);
            sb4.append(",result = ");
            sb4.append(c14ao2);
            log.d("VideoMaskChecker", StringBuilderCache.release(sb4));
            return c14ao2;
        }
        C14AO c14ao3 = new C14AO(0);
        c14ao3.LJIIIIZZ = checkType;
        Video video = aweme.getVideo();
        if (video != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("width :");
            sb5.append(video.getWidth());
            sb5.append(",height :");
            sb5.append(video.getHeight());
            sb5.append(",isHorizontal :");
            if (video.getWidth() >= video.getHeight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb5.append(z2);
            log.d("VideoMaskChecker", StringBuilderCache.release(sb5));
            if (video.getWidth() >= video.getHeight() && video.getHeight() > 0) {
                log.d("VideoMaskChecker", "canMaskHide : Horizontal Video !!!");
                c14ao3.LIZ = false;
                c14ao3.LIZIZ = Boolean.FALSE;
                c14ao3.LIZLLL = true;
                c14ao3.LJ = 0.0f;
                c14ao3.LJI = "HorizontalVideo";
                map.put(strValueOf, c14ao3);
                return c14ao3;
            }
        }
        if (checkType != CheckType.INIT) {
            int[] iArr = new int[2];
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nv7)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                int[] iArr2 = new int[2];
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr2);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("isMaskOverlapWithVideo : authorLayout = ");
                    sb6.append(iArr[0]);
                    sb6.append('*');
                    sb6.append(iArr[1]);
                    sb6.append(",videoLocation = ");
                    sb6.append(iArr2[0]);
                    sb6.append('*');
                    sb6.append(iArr2[1]);
                    sb6.append(",videoView height = ");
                    sb6.append(view3.getMeasuredHeight());
                    log.d("VideoMaskChecker", StringBuilderCache.release(sb6));
                    if (iArr[1] >= iArr2[1] + view3.getMeasuredHeight()) {
                        log.d("VideoMaskChecker", "canMaskHide : not over with video!!!");
                        c14ao3.LIZ = false;
                        c14ao3.LIZIZ = Boolean.FALSE;
                        c14ao3.LIZLLL = true;
                        c14ao3.LJ = 0.0f;
                        c14ao3.LJI = "MaskNotOverlapWithVideo";
                        map.put(strValueOf, c14ao3);
                        return c14ao3;
                    }
                }
            }
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        int iLJIIL = playerSettingCenter.getVideoBrightConfig().LJIIL();
        if (iLJIIL != 1) {
            fFloatValue = 0.3f;
            iIntValue = 10;
            fFloatValue2 = -1.0f;
            if (iLJIIL != 2) {
                if (iLJIIL != 3) {
                    if (iLJIIL != 4) {
                        iIntValue = -1;
                        fFloatValue = -1.0f;
                        fFloatValue3 = -1.0f;
                        fFloatValue2 = -1.0f;
                    } else {
                        Pair<Float, Float> pairLIZ = VideoBottomLightUtilsKt.LIZ(aweme);
                        if (pairLIZ.getFirst().floatValue() >= 0.0f && pairLIZ.getSecond().floatValue() >= 0.0f) {
                            if (pairLIZ.getFirst().floatValue() >= 0.0f) {
                                fFloatValue2 = pairLIZ.getFirst().floatValue() / 100;
                            }
                            fFloatValue3 = pairLIZ.getSecond().floatValue();
                            c14ao3.LJII = "upload";
                        } else {
                            Pair pairLIZ2 = LIZ(view, view2, checkType);
                            iIntValue2 = ((Number) pairLIZ2.getFirst()).intValue();
                            fFloatValue4 = ((Number) pairLIZ2.getSecond()).floatValue();
                            Pair pairLIZLLL = LIZLLL(iIntValue2, aweme);
                            fFloatValue2 = ((Number) pairLIZLLL.getFirst()).floatValue();
                            fFloatValue3 = ((Number) pairLIZLLL.getSecond()).floatValue();
                            c14ao3.LJII = "transform";
                            fFloatValue = fFloatValue4;
                            iIntValue = iIntValue2;
                        }
                    }
                } else {
                    Pair pairLIZ3 = LIZ(view, view2, checkType);
                    iIntValue2 = ((Number) pairLIZ3.getFirst()).intValue();
                    fFloatValue4 = ((Number) pairLIZ3.getSecond()).floatValue();
                    Pair pairLIZLLL2 = LIZLLL(iIntValue2, aweme);
                    if (((Number) pairLIZLLL2.getFirst()).floatValue() >= 0.0f && ((Number) pairLIZLLL2.getSecond()).floatValue() >= 0.0f) {
                        fFloatValue2 = ((Number) pairLIZLLL2.getFirst()).floatValue();
                        fFloatValue3 = ((Number) pairLIZLLL2.getSecond()).floatValue();
                        c14ao3.LJII = "transform";
                        fFloatValue = fFloatValue4;
                        iIntValue = iIntValue2;
                    } else {
                        Pair<Float, Float> pairLIZ4 = VideoBottomLightUtilsKt.LIZ(aweme);
                        if (pairLIZ4.getFirst().floatValue() >= 0.0f) {
                            fFloatValue2 = pairLIZ4.getFirst().floatValue() / 100;
                        }
                        fFloatValue3 = pairLIZ4.getSecond().floatValue();
                        c14ao3.LJII = "upload";
                    }
                }
            } else {
                Pair<Float, Float> pairLIZ5 = VideoBottomLightUtilsKt.LIZ(aweme);
                if (pairLIZ5.getFirst().floatValue() >= 0.0f) {
                    fFloatValue2 = pairLIZ5.getFirst().floatValue() / 100;
                }
                fFloatValue3 = pairLIZ5.getSecond().floatValue();
                c14ao3.LJII = "upload";
            }
        } else {
            Pair pairLIZ6 = LIZ(view, view2, checkType);
            iIntValue = ((Number) pairLIZ6.getFirst()).intValue();
            fFloatValue = ((Number) pairLIZ6.getSecond()).floatValue();
            Pair pairLIZLLL3 = LIZLLL(iIntValue, aweme);
            fFloatValue2 = ((Number) pairLIZLLL3.getFirst()).floatValue();
            fFloatValue3 = ((Number) pairLIZLLL3.getSecond()).floatValue();
            c14ao3.LJII = "transform";
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("getVideoBottomLightInfo : index = ");
        sb7.append(iIntValue);
        sb7.append(", heightRatio = ");
        sb7.append(fFloatValue);
        sb7.append(", lightNormalization = ");
        sb7.append(fFloatValue2);
        sb7.append(" ,videoBottomLightStd = ");
        sb7.append(fFloatValue3);
        sb7.append(" , mode = ");
        sb7.append(playerSettingCenter.getVideoBrightConfig().LJIIL());
        log.d("VideoMaskChecker", StringBuilderCache.release(sb7));
        c14ao3.LJFF = Integer.valueOf(iIntValue);
        c14ao3.LJIIIZ = fFloatValue;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(strValueOf);
        sb8.append('-');
        sb8.append(iIntValue);
        String strRelease3 = StringBuilderCache.release(sb8);
        C14AO c14ao4 = map.get(strRelease3);
        if (c14ao4 != null) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("getCheckResult from cache with index info,cacheKey = ");
            sb9.append(strRelease3);
            sb9.append(",result = ");
            sb9.append(c14ao4);
            log.d("VideoMaskChecker", StringBuilderCache.release(sb9));
            if (checkType == CheckType.EXPAND || checkType == CheckType.COLLAPSE) {
                DynamicLightCheck.LIZLLL(strValueOf, c14ao4);
            }
            return c14ao4;
        }
        if (fFloatValue3 >= 0.0f && fFloatValue2 >= 0.0f) {
            if (fFloatValue3 < playerSettingCenter.getVideoBrightConfig().LJIIIZ()) {
                c14ao3.LIZ = true;
                c14ao3.LIZIZ = Boolean.FALSE;
                c14ao3.LJI = "ValidLightInfoStatic";
            } else {
                c14ao3.LIZ = false;
                c14ao3.LIZIZ = Boolean.TRUE;
                c14ao3.LIZJ = Long.valueOf(LIZIZ(fFloatValue3));
                c14ao3.LJI = "ValidLightInfoDetection";
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("checkVideoBottomLight: 亮度波动比较大，需要动态检测 ---- result.samplingInterval = ");
                sb10.append(c14ao3.LIZJ);
                log.d("VideoMaskChecker", StringBuilderCache.release(sb10));
            }
            float fLIZ = C14AS.LIZ(fFloatValue2, aweme.isAd());
            c14ao3.LJ = fLIZ;
            if (fLIZ < playerSettingCenter.getVideoBrightConfig().LIZLLL()) {
                z = true;
                if (!TextUtils.isEmpty(c14ao3.LJI)) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(c14ao3.LJI);
                    sb11.append(",AlphaLessThanThreshold");
                    strRelease = StringBuilderCache.release(sb11);
                } else {
                    strRelease = "AlphaLessThanThreshold";
                }
            } else {
                z = false;
                strRelease = c14ao3.LJI;
            }
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c14ao3.LJI = strRelease;
            c14ao3.LIZLLL = z;
        } else {
            log.d("VideoMaskChecker", "invalid videoBottomLightInfo");
            c14ao3.LJII = "";
            if (playerSettingCenter.getVideoBrightConfig().LJJI()) {
                c14ao3.LIZ = false;
                c14ao3.LIZIZ = Boolean.TRUE;
                c14ao3.LJI = "InvalidLightInfoDetection";
                c14ao3.LIZJ = Long.valueOf(LIZIZ(playerSettingCenter.getVideoBrightConfig().LJIILIIL()));
            } else {
                c14ao3.LJFF = null;
                c14ao3.LJIIIZ = 0.0f;
                c14ao3.LJI = "InvalidLightInfo";
            }
        }
        map.put(strRelease3, c14ao3);
        if (checkType != CheckType.SELECTED) {
            map.put(strValueOf.concat("-LAST"), c14ao3);
        }
        if (checkType == CheckType.EXPAND || checkType == CheckType.COLLAPSE) {
            DynamicLightCheck.LIZLLL(strValueOf, c14ao3);
        }
        return c14ao3;
    }
}
