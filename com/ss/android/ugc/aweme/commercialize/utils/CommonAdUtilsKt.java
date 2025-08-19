package com.ss.android.ugc.aweme.commercialize.utils;

import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.ss.android.ugc.aweme.ad.ab.QianChuanAdBcmSetting;
import com.ss.android.ugc.aweme.commercialize.service.AdLargeFontServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class CommonAdUtilsKt {
    public static final Map<String, Float> LIZ;

    public static final float LIZLLL() {
        return AdLargeFontServiceImpl.LIZIZ().getCurrentFontScale();
    }

    static {
        Map<String, Float> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, Float>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt$videoBrightNess$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Float>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Float>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Float> getValues() {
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
            public final /* bridge */ Collection<Float> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Float f) {
                return super.containsValue((Object) f);
            }

            public /* bridge */ Float get(String str) {
                return (Float) super.get((Object) str);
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
                if (!(obj instanceof Float)) {
                    return false;
                }
                return containsValue((Float) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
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

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Float> entry) {
                if (size() > 50) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Float get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Float remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Float remove(String str) {
                return (Float) super.remove((Object) str);
            }

            public /* bridge */ Float getOrDefault(String str, Float f) {
                return (Float) super.getOrDefault((Object) str, (String) f);
            }

            public /* bridge */ boolean remove(String str, Float f) {
                return super.remove((Object) str, (Object) f);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Float) obj2);
            }

            public final /* bridge */ Float getOrDefault(Object obj, Float f) {
                if (!(obj instanceof String)) {
                    return f;
                }
                return getOrDefault((String) obj, f);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Float)) {
                    return false;
                }
                return remove((String) obj, (Float) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZ = mapSynchronizedMap;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.pricingType != 2) {
            return false;
        }
        return true;
    }

    public static final String LJFF(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null) {
            return awemeAdData.getButtonTextAppName();
        }
        return null;
    }

    public static final boolean LJIIIZ(Aweme aweme) {
        User author;
        if (aweme == null || (author = aweme.getAuthor()) == null || !author.isLive() || aweme.isLive()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getPreloadWeb() != 7) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILLIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null) {
            return Intrinsics.areEqual(awemeAdData.getSoftAdReportClickTrack(), Boolean.TRUE);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d A[PHI: r1
      0x002d: PHI (r1v1 int) = (r1v0 int), (r1v3 int), (r1v3 int) binds: [B:18:0x002a, B:9:0x0017, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            boolean r0 = LJIIJ(r3)
            r2 = 0
            if (r0 == 0) goto L2f
            if (r3 == 0) goto L2f
            java.util.List r0 = r3.getCommerceConfigDataList()
            if (r0 == 0) goto L29
            int r1 = r0.size()
        L13:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L2d
            java.util.List r0 = r0.getLokiComponents()
            if (r0 == 0) goto L2d
            int r0 = r0.size()
        L23:
            if (r1 > 0) goto L27
            if (r0 <= 0) goto L2f
        L27:
            r0 = 1
            return r0
        L29:
            r1 = 0
            if (r3 == 0) goto L2d
            goto L13
        L2d:
            r0 = 0
            goto L23
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static final BcmParams LJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl;
        BcmParams bcmParams = new BcmParams();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null) {
            Lazy lazy = QianChuanAdBcmSetting.LIZ;
            if (((Boolean) QianChuanAdBcmSetting.LIZ.getValue()).booleanValue() && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "bcm", false, 2, (Object) null)) {
                bcmParams.merge(Uri.parse(openUrl).getQueryParameter("bcm"));
                return bcmParams;
            }
        }
        return bcmParams;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        List<CommerceConfigData> commerceConfigDataList;
        ItemLikeEggData itemLikeEggData;
        if (aweme != null) {
            commerceConfigDataList = aweme.getCommerceConfigDataList();
        } else {
            commerceConfigDataList = null;
        }
        if (commerceConfigDataList != null) {
            for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                if (commerceConfigData.getType() == 1 && (itemLikeEggData = commerceConfigData.getItemLikeEggData()) != null && itemLikeEggData.subType == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        int rit = awemeRawAdLIZIZ.getRit();
        if (rit != 40008 && rit != 40142 && rit != 28127 && rit != 28128) {
            return false;
        }
        return true;
    }

    public static final Boolean LJIILJJIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        Integer broadcastControlCleanMode;
        boolean z = false;
        if (aweme != null && AwemeAdRankUtilsKt.LIZIZ(aweme)) {
            z = true;
        }
        if (z && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && (broadcastControlCleanMode = awemeAdData.getBroadcastControlCleanMode()) != null) {
            if (broadcastControlCleanMode.intValue() == 3) {
                return Boolean.TRUE;
            }
            if (broadcastControlCleanMode.intValue() == 2) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    public static final Boolean LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        Integer broadcastControlSpeedUp;
        boolean z = false;
        if (aweme != null && AwemeAdRankUtilsKt.LIZIZ(aweme)) {
            z = true;
        }
        if (z && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && (broadcastControlSpeedUp = awemeAdData.getBroadcastControlSpeedUp()) != null) {
            if (broadcastControlSpeedUp.intValue() == 3) {
                return Boolean.TRUE;
            }
            if (broadcastControlSpeedUp.intValue() == 2) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0178 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018b A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019e A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b0 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c2 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d4 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e6 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f5 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #1 {Exception -> 0x0048, blocks: (B:17:0x0036, B:19:0x003c), top: B:160:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012f A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0153 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0165 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:76:0x0121, B:82:0x0133, B:88:0x0148, B:91:0x0153, B:92:0x0157, B:98:0x0169, B:104:0x017c, B:110:0x018f, B:116:0x01a2, B:122:0x01b4, B:128:0x01c6, B:134:0x01d8, B:140:0x01ea, B:143:0x01f5, B:144:0x01f9, B:153:0x0238, B:152:0x022e, B:139:0x01e6, B:133:0x01d4, B:127:0x01c2, B:121:0x01b0, B:115:0x019e, B:109:0x018b, B:103:0x0178, B:97:0x0165, B:87:0x0144, B:81:0x012f, B:75:0x011d, B:147:0x0204, B:150:0x020d), top: B:158:0x011d, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdk.strategy.AdStrategyFeatures LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):com.bytedance.android.livesdk.strategy.AdStrategyFeatures");
    }

    public static final String LIZ(String str, Map<String, String> map) {
        if (str != null) {
            Uri uriLJIIL = Uri.parse(str);
            if (uriLJIIL.isOpaque()) {
                return str;
            }
            if (map != null) {
                uriLJIIL = LJIIL(uriLJIIL, CollectionsKt___CollectionsKt.toList(map.keySet()));
            }
            Uri.Builder builderBuildUpon = uriLJIIL.buildUpon();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            return builderBuildUpon.build().toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LJI(com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "componentKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            if (r6 == 0) goto L9
            goto Lb
        L9:
            r1 = r5
            goto L2e
        Lb:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L9
            com.ss.android.mannor_data.model.StyleTemplate r0 = r0.styleTemplate     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L9
            java.util.Map r0 = r0.getComponentDataMap()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L9
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L32
            com.ss.android.mannor_data.model.ComponentData r0 = (com.ss.android.mannor_data.model.ComponentData) r0     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getData()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L9
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L32
        L2e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L32
            goto L45
        L32:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com1.ut.com72"
            java.lang.String r0 = "gman2com2d"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L45:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4c
            r5 = r1
        L4c:
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Float LJII(com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            if (r6 == 0) goto L72
            java.lang.String r0 = r6.getAid()     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L21
            java.lang.String r2 = r0.concat(r7)     // Catch: java.lang.Exception -> L63
            java.util.Map<java.lang.String, java.lang.Float> r1 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LIZ     // Catch: java.lang.Exception -> L63
            boolean r0 = r1.containsKey(r2)     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L21
            java.lang.Object r0 = r1.get(r2)     // Catch: java.lang.Exception -> L63
            java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Exception -> L63
            return r0
        L21:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getMeta()     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L39
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L63
            r0 = r0 ^ 1
            if (r0 != 0) goto L36
            r1 = r5
        L36:
            if (r1 == 0) goto L39
            goto L3c
        L39:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L48
        L3c:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L63
            r2.<init>(r1)     // Catch: java.lang.Exception -> L63
            r0 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r0 = r2.optDouble(r7, r0)     // Catch: java.lang.Exception -> L63
            float r3 = (float) r0     // Catch: java.lang.Exception -> L63
        L48:
            java.lang.String r0 = r6.getAid()     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L5e
            java.lang.String r2 = r0.concat(r7)     // Catch: java.lang.Exception -> L63
            java.util.Map<java.lang.String, java.lang.Float> r1 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LIZ     // Catch: java.lang.Exception -> L63
            java.lang.Float r0 = java.lang.Float.valueOf(r3)     // Catch: java.lang.Exception -> L63
            java.lang.Object r0 = r1.put(r2, r0)     // Catch: java.lang.Exception -> L63
            java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Exception -> L63
        L5e:
            java.lang.Float r0 = java.lang.Float.valueOf(r3)     // Catch: java.lang.Exception -> L63
            return r0
        L63:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.ut.com72"
            java.lang.String r2 = "gviexifmet1d"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L72:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt.LJII(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.Float");
    }

    public static final Uri LJIIL(Uri uri, List<String> queryParameterNames) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(queryParameterNames, "queryParameterNames");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str : uri.getQueryParameterNames()) {
            if (!queryParameterNames.contains(str)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
