package com.ss.android.ugc.aweme.trends.utils;

import X.C1335180kjx;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.music.service.IMusicAbilityService;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TrendsDetailUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(TrendsInfo trendsInfo) {
        Object next;
        Intrinsics.checkNotNullParameter(trendsInfo, "<this>");
        List<TrendsMaterial> list = trendsInfo.trendsMaterials;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                TrendsMaterial trendsMaterial = (TrendsMaterial) next;
                if (trendsMaterial != null && trendsMaterial.materialType == 8) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TrendsMaterial trendsMaterial2 = (TrendsMaterial) next;
        if (trendsMaterial2 == null) {
            return null;
        }
        return trendsMaterial2.id;
    }

    @JvmStatic
    public static final Map<String, String> LJ(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        Object objCreateFailure;
        Pair pair;
        String str;
        Map<String, String> mobParam;
        try {
            if (trendsDetailActivityPageData == null || (mobParam = trendsDetailActivityPageData.getMobParam()) == null || (str = mobParam.get("activity_mob_json")) == null) {
                str = "";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.ut.tre1", "gtre1detacmj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            return null;
        }
        Iterable<Pair<String, Object>> iterableLJII = CommonUtilsKt.LJII(jSONObject);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) iterableLJII).iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            Object first = pair2.getFirst();
            Object second = pair2.getSecond();
            if (!(second instanceof String)) {
                pair = null;
            } else {
                pair = TuplesKt.to(first, second);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = 0
            android.net.Uri r2 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = r2.getAuthority()     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "studio"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2f
            java.util.List r0 = r2.getPathSegments()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2b
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L38
        L22:
            java.lang.String r0 = "composer"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2f
            goto L2d
        L2b:
            r1 = r5
            goto L22
        L2d:
            r0 = 1
            goto L30
        L2f:
            r0 = 0
        L30:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L38
            goto L4b
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.tre.ut.tre1"
            java.lang.String r2 = "isComposerSchema"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L4b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L52
            r5 = r1
        L52:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = X.C0G0D.LIZLLL(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LJI(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = 0
            android.net.Uri r2 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = r2.getAuthority()     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "mv_template"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2f
            java.util.List r0 = r2.getPathSegments()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2b
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L38
        L22:
            java.lang.String r0 = "detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L2f
            goto L2d
        L2b:
            r1 = r5
            goto L22
        L2d:
            r0 = 1
            goto L30
        L2f:
            r0 = 0
        L30:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L38
            goto L4b
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.tre.ut.tre1"
            java.lang.String r2 = "isCupcutPageSchema"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L4b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L52
            r5 = r1
        L52:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = X.C0G0D.LIZLLL(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LJII(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = 0
            android.net.Uri r2 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = r2.getAuthority()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "follow_shoot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L44
            java.util.List r0 = r2.getPathSegments()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L42
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L4d
        L22:
            java.lang.String r0 = "choose_popup"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L44
            java.util.List r0 = r2.getPathSegments()     // Catch: java.lang.Throwable -> L4d
            r2 = 1
            if (r0 == 0) goto L40
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L4d
        L37:
            java.lang.String r0 = "capcut_panel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L45
            goto L44
        L40:
            r1 = r5
            goto L37
        L42:
            r1 = r5
            goto L22
        L44:
            r2 = 0
        L45:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L4d
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4d
            goto L60
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.tre.ut.tre1"
            java.lang.String r2 = "isPopupSchema"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L60:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L67
            r5 = r1
        L67:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = X.C0G0D.LIZLLL(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LJIIIIZZ(java.lang.String):boolean");
    }

    @JvmStatic
    public static final List<OriginalMaterial> LIZJ(Aweme aweme) {
        boolean z;
        String extra;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        String url;
        String path;
        boolean z2;
        Object next;
        String str;
        boolean z3;
        String extra2;
        String str2;
        Integer numValueOf;
        List listSplit$default;
        Object next2;
        String str3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ArrayList arrayList = new ArrayList();
        String stickerIDs = aweme.getStickerIDs();
        boolean z4 = true;
        if (stickerIDs != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
                    if (awemeAigcStruct != null) {
                        str3 = awemeAigcStruct.aigcStickerId;
                    } else {
                        str3 = null;
                    }
                    if (!Intrinsics.areEqual(next2, str3)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            String str4 = (String) next2;
            if (str4 != null) {
                arrayList.add(new OriginalMaterial(str4, 1, null, null, null));
            }
        }
        AwemeAigcStruct awemeAigcStruct2 = aweme.aigcInfo;
        if (awemeAigcStruct2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (awemeAigcStruct2 != null) {
                str2 = awemeAigcStruct2.aigcStickerId;
            } else {
                str2 = null;
            }
            String strValueOf = String.valueOf(str2);
            AwemeAigcStruct awemeAigcStruct3 = aweme.aigcInfo;
            if (awemeAigcStruct3 != null) {
                numValueOf = Integer.valueOf(awemeAigcStruct3.aigcType);
            } else {
                numValueOf = null;
            }
            arrayList.add(new OriginalMaterial(strValueOf, 2, null, numValueOf, null));
        }
        if (StringExtKt.isNotNullOrEmpty(aweme.duetOriginItemId)) {
            arrayList.add(new OriginalMaterial(String.valueOf(aweme.duetOriginItemId), 3, null, null, null));
        }
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        if (anchorInfo2 != null && (extra2 = anchorInfo2.getExtra()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(extra2);
                String strOptString = jSONObject.optString("mv_id");
                int iOptInt = jSONObject.optInt("mv_type");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    arrayList.add(new OriginalMaterial(strOptString, 4, Integer.valueOf(iOptInt), null, null));
                } else if (StringExtKt.isNotNullOrEmpty(aweme.getUploadMiscInfoStruct().mvThemeId)) {
                    arrayList.add(new OriginalMaterial(aweme.getUploadMiscInfoStruct().mvThemeId, 4, Integer.valueOf(aweme.getUploadMiscInfoStruct().mvType), null, null));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.ut.tre1", "gori1mat5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs != null) {
            Iterator<T> it2 = interactStickerStructs.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((InteractStickerStruct) next).getType() == 24) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
            if (interactStickerStruct != null) {
                FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct == null || (str = flashMobInfoStruct.id) == null) {
                    str = "";
                }
                arrayList.add(new OriginalMaterial(str, 5, null, null, null));
            }
        }
        Music music = aweme.getMusic();
        if (music != null) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IMusicAbilityService iMusicAbilityService = (IMusicAbilityService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicAbilityService.class));
            if (iMusicAbilityService != null && iMusicAbilityService.LIZ(music.convertToMusicModel(), null, false)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList.add(new OriginalMaterial(music.getMid(), 6, null, null, null));
            }
        }
        AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
        if (anchorInfo3 != null && (extra = anchorInfo3.getExtra()) != null) {
            try {
                OpenPlatformAnchorExtra openPlatformAnchorExtra = (OpenPlatformAnchorExtra) GsonUtil.getGson().fromJson(extra, OpenPlatformAnchorExtra.class);
                if (openPlatformAnchorExtra != null && (anchorInfo = openPlatformAnchorExtra.getAnchorInfo()) != null && (url = anchorInfo.getUrl()) != null) {
                    Uri uri = Uri.parse(url);
                    if (uri == null || (path = uri.getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "lv-feed", false, 2, (Object) null)) {
                        z4 = false;
                    }
                    if (z4) {
                        String queryParameter = uri.getQueryParameter("template_id");
                        if (StringExtKt.isNotNullOrEmpty(queryParameter)) {
                            arrayList.add(new OriginalMaterial(queryParameter, 7, null, null, null));
                            return arrayList;
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.ut.tre1", "gori1mat5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Map<String, String> LJFF(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        Aweme aweme;
        String str;
        String str2;
        String string;
        String string2;
        String string3;
        TrendsInfo trendsInfo;
        String str3;
        String string4;
        Map<String, String> mobParam;
        String str4;
        Map<String, String> mobParam2;
        Map<String, String> mobParam3;
        TrendsInfo trendsInfo2;
        TrendsInfo trendsInfo3;
        TrendsInfo trendsInfo4;
        TrendsInfo trendsInfo5;
        TrendsInfo trendsInfo6;
        Map<String, String> mobParam4;
        Map<String, String> mobParam5;
        String str5 = null;
        if (trendsDetailActivityPageData != null) {
            aweme = trendsDetailActivityPageData.getAweme();
        } else {
            aweme = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "trends_page");
        linkedHashMap.put("enter_method", "click_trends_publish");
        linkedHashMap.put("shoot_enter_from", "trends_page");
        String strLIZ = C1335180kjx.LIZ(trendsDetailActivityPageData);
        if (strLIZ == null) {
            if (trendsDetailActivityPageData != null && trendsDetailActivityPageData.isFromFlashMob()) {
                strLIZ = "flash_mob_page";
            } else {
                strLIZ = "single_song";
            }
        }
        linkedHashMap.put("shoot_way", strLIZ);
        String str6 = "";
        if (trendsDetailActivityPageData == null || (mobParam5 = trendsDetailActivityPageData.getMobParam()) == null || (str = mobParam5.get("enter_method")) == null) {
            str = "";
        }
        linkedHashMap.put("enter_detail_method", str);
        if (trendsDetailActivityPageData == null || (mobParam4 = trendsDetailActivityPageData.getMobParam()) == null || (str2 = mobParam4.get("enter_method")) == null) {
            str2 = "";
        }
        linkedHashMap.put("shoot_enter_detail_method", str2);
        Map<String, String> mapLJ = LJ(trendsDetailActivityPageData);
        if (mapLJ != null) {
            linkedHashMap.putAll(mapLJ);
        }
        if (trendsDetailActivityPageData == null || (trendsInfo6 = trendsDetailActivityPageData.getTrendsInfo()) == null || (string = Long.valueOf(trendsInfo6.ugId).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ugid", string);
        if (trendsDetailActivityPageData == null || (trendsInfo5 = trendsDetailActivityPageData.getTrendsInfo()) == null || (string2 = Long.valueOf(trendsInfo5.majorUgId).toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("major_ug_id", string2);
        if (trendsDetailActivityPageData == null || (trendsInfo4 = trendsDetailActivityPageData.getTrendsInfo()) == null || (string3 = Long.valueOf(trendsInfo4.minorUgId).toString()) == null) {
            string3 = "";
        }
        linkedHashMap.put("minor_ug_id", string3);
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        if (trendsDetailActivityPageData != null) {
            trendsInfo = trendsDetailActivityPageData.getTrendsInfo();
        } else {
            trendsInfo = null;
        }
        linkedHashMap.put("trends_type", TrendsDetailMobUtils.LJI(trendsInfo));
        if (trendsDetailActivityPageData == null || (trendsInfo3 = trendsDetailActivityPageData.getTrendsInfo()) == null || (str3 = trendsInfo3.title) == null) {
            str3 = "";
        }
        linkedHashMap.put("trends_name", str3);
        if (trendsDetailActivityPageData == null || (trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo()) == null || (string4 = Long.valueOf(trendsInfo2.id).toString()) == null) {
            string4 = "";
        }
        linkedHashMap.put("trends_id", string4);
        linkedHashMap.put("shoot_enter_method", "click_trends_publish");
        if (trendsDetailActivityPageData != null && (mobParam3 = trendsDetailActivityPageData.getMobParam()) != null) {
            str5 = mobParam3.get("previous_page");
        }
        if (!TextUtils.isEmpty(str5)) {
            if (trendsDetailActivityPageData != null && (mobParam2 = trendsDetailActivityPageData.getMobParam()) != null) {
                str4 = mobParam2.get("previous_page");
                if (str4 == null) {
                }
            }
            str4 = "";
        } else {
            if (trendsDetailActivityPageData != null && (mobParam = trendsDetailActivityPageData.getMobParam()) != null) {
                str4 = mobParam.get("enter_from");
                if (str4 == null) {
                }
            }
            str4 = "";
        }
        linkedHashMap.put("previous_page", str4);
        if (aweme != null) {
            linkedHashMap.put("group_id", String.valueOf(aweme.getAid()));
            if (StringExtKt.isNotNullOrEmpty(aweme.duetOriginItemId)) {
                linkedHashMap.put("duet_group_id", String.valueOf(aweme.getAid()));
                linkedHashMap.put("duet_original_group_id", String.valueOf(aweme.duetOriginItemId));
            }
            String strLIZIZ = AwemeMaterialUtil.LIZIZ(aweme);
            if (strLIZIZ != null) {
                str6 = strLIZIZ;
            }
            linkedHashMap.put("item_sucai_type", str6);
        }
        return linkedHashMap;
    }

    public static Map LIZIZ(TrendsDetailActivityPageData trendsDetailActivityPageData, MaterialStruct materialStruct, String shootEnterMethod, String enterFromButton) {
        String awemeId;
        String strLJFF;
        String strLJIIJJI;
        String string;
        String str;
        String typeName;
        TrendsInfo trendsInfo;
        TrendsType trendsTypeLJ;
        TrendsInfo trendsInfo2;
        TrendsInfo trendsInfo3;
        Intrinsics.checkNotNullParameter(shootEnterMethod, "shootEnterMethod");
        Intrinsics.checkNotNullParameter(enterFromButton, "enterFromButton");
        Pair[] pairArr = new Pair[14];
        if (trendsDetailActivityPageData != null) {
            awemeId = trendsDetailActivityPageData.getAwemeId();
        } else {
            awemeId = null;
        }
        pairArr[0] = TuplesKt.to("group_id", awemeId);
        pairArr[1] = TuplesKt.to("enter_from", "trends_page");
        pairArr[2] = TuplesKt.to("enter_method", "trends_page");
        pairArr[3] = TuplesKt.to("shoot_enter_method", shootEnterMethod);
        pairArr[4] = TuplesKt.to("enter_from_button", enterFromButton);
        pairArr[5] = TuplesKt.to("show_type", "jianying");
        pairArr[6] = TuplesKt.to("page_name", "trends_page");
        pairArr[7] = TuplesKt.to("page_type", "jianying_page");
        if (materialStruct != null) {
            strLJFF = materialStruct.LJFF();
        } else {
            strLJFF = null;
        }
        pairArr[8] = TuplesKt.to("jianying_mv_id", strLJFF);
        if (materialStruct != null) {
            strLJIIJJI = materialStruct.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        pairArr[9] = TuplesKt.to("jianying_mv_name", strLJIIJJI);
        if (trendsDetailActivityPageData != null && (trendsInfo3 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
            string = Long.valueOf(trendsInfo3.id).toString();
        } else {
            string = null;
        }
        pairArr[10] = TuplesKt.to("trends_id", string);
        if (trendsDetailActivityPageData != null && (trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
            str = trendsInfo2.title;
        } else {
            str = null;
        }
        pairArr[11] = TuplesKt.to("trends_name", str);
        if (trendsDetailActivityPageData != null && (trendsInfo = trendsDetailActivityPageData.getTrendsInfo()) != null && (trendsTypeLJ = TrendsDetailMobUtils.LJ(trendsInfo)) != null) {
            typeName = trendsTypeLJ.getTypeName();
        } else {
            typeName = null;
        }
        pairArr[12] = TuplesKt.to("trends_type", typeName);
        pairArr[13] = TuplesKt.to("btn_name", null);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL(android.content.Context r9, com.ss.ugc.aweme.TrendsInfo r10, com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel r11, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LIZLLL(android.content.Context, com.ss.ugc.aweme.TrendsInfo, com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LJIIIZ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
