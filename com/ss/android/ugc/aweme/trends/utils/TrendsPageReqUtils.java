package com.ss.android.ugc.aweme.trends.utils;

import X.AbstractC1338910kpy;
import X.C0G0D;
import X.C1335430kkM;
import X.C1338970kq4;
import X.C972120bIN;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.trends.ab.UgIdScene;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeReqParam;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.UgcTrendsGameInfo;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TrendsPageReqUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(700));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(701));

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ad A[PHI: r1
      0x00ad: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v16 java.lang.String) binds: [B:9:0x00a5, B:12:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1338890kpw LIZLLL(com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r6) {
        /*
            java.lang.String r0 = "pageData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0kpw r2 = new X.0kpw
            r0 = 0
            r2.<init>(r0)
            java.lang.Integer r3 = r6.getTrendsDetailEnterFrom()
            X.0kq4 r1 = r2.LJ
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.AbstractC1338910kpy.LJIILIIL
            r4 = 0
            r0 = r0[r4]
            r1.LIZJ(r2, r0, r3)
            com.ss.ugc.aweme.TrendsInfo r0 = r6.getTrendsInfo()
            LIZIZ(r2, r0)
            LIZ(r2, r6)
            java.lang.String r3 = r6.getAwemeId()
            X.0kq4 r1 = r2.LJIILJJIL
            kotlin.reflect.KProperty<java.lang.Object>[] r5 = X.C1338890kpw.LJIL
            r0 = r5[r4]
            r1.LIZJ(r2, r0, r3)
            java.lang.Class<com.ss.android.ugc.aweme.services.ITemplateService> r0 = com.ss.android.ugc.aweme.services.ITemplateService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r4 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.services.ITemplateService r4 = (com.ss.android.ugc.aweme.services.ITemplateService) r4
            if (r4 == 0) goto L56
            java.lang.String r3 = r4.getEffectSdkVersion()
            X.0kq4 r1 = r2.LJIILL
            r0 = 1
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
            java.lang.String r3 = r4.cutSameFeatureBits()
            X.0kq4 r1 = r2.LJIILLIIL
            r0 = 2
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
        L56:
            java.util.Map r0 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LJFF(r6)
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            X.0kq4 r1 = r2.LJIIZILJ
            r0 = 3
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
            java.lang.String r3 = r6.getCollectMaterial()
            X.0kq4 r1 = r2.LJIJ
            r0 = 4
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
            java.lang.Integer r3 = r6.getCollectMaterialValid()
            X.0kq4 r1 = r2.LJIJI
            r0 = 6
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
            com.ss.android.ugc.aweme.music.model.DemonstrationContent r1 = r6.getDemonstrationContent()
            if (r1 == 0) goto L98
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()
            com.google.gson.Gson r0 = r0.getGson()
            java.lang.String r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r1)
            X.0kq4 r1 = r2.LJIJJ
            r0 = 7
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
        L98:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r6.getAweme()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r1 = r6.getFollowMaterialInfo()
            if (r1 != 0) goto Lad
            if (r4 == 0) goto Led
            java.lang.String r1 = r4.followMaterialInfo
            if (r1 == 0) goto Lb6
        Lad:
            boolean r0 = X.C012X.LIZ
            if (r0 == 0) goto Lb6
            java.lang.String r0 = "follow_material_info"
            r3.put(r0, r1)
        Lb6:
            if (r4 == 0) goto Led
            boolean r0 = com.ss.android.ugc.aweme.trends.ab.TrendsDetailMusicCutAB.LIZ(r4)
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct r0 = r4.getUploadMiscInfoStruct()
            java.lang.String r1 = r0.musicBeginTime
            if (r1 != 0) goto Lc8
            java.lang.String r1 = "0"
        Lc8:
            java.lang.String r0 = "music_begin_time"
            r3.put(r0, r1)
        Lcd:
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt.getFlashMobSticker(r4)
            if (r0 == 0) goto Led
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r0.flashMobInfo
            if (r0 == 0) goto Led
            boolean r0 = r4.isUseMusic
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_use_music"
            r3.put(r0, r1)
            java.lang.String r1 = r4.flashMobSpeakId
            if (r1 != 0) goto Le8
            java.lang.String r1 = ""
        Le8:
            java.lang.String r0 = "flash_mob_speak_id"
            r3.put(r0, r1)
        Led:
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r3)
            X.0kq4 r1 = r2.LJIJJLI
            r0 = 8
            r0 = r5[r0]
            r1.LIZJ(r2, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils.LIZLLL(com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData):X.0kpw");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.AbstractC1338910kpy r4, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r5) {
        /*
            if (r5 == 0) goto L12
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 != 0) goto L20
            com.ss.ugc.aweme.TrendsInfo r0 = r5.getTrendsInfo()
            if (r0 == 0) goto L12
            java.lang.String r3 = r0.originalMaterials
            if (r3 != 0) goto L14
        L12:
            java.lang.String r3 = ""
        L14:
            X.0kq4 r2 = r4.LJIIL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AbstractC1338910kpy.LJIILIIL
            r0 = 8
            r0 = r1[r0]
            r2.LIZJ(r4, r0, r3)
            return
        L20:
            java.util.List r0 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LIZJ(r0)
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils.LIZ(X.0kpy, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData):void");
    }

    public static void LIZIZ(AbstractC1338910kpy abstractC1338910kpy, TrendsInfo trendsInfo) {
        if (trendsInfo == null) {
            return;
        }
        Long lValueOf = Long.valueOf(trendsInfo.id);
        C1338970kq4 c1338970kq4 = abstractC1338910kpy.LJFF;
        KProperty<?>[] kPropertyArr = AbstractC1338910kpy.LJIILIIL;
        c1338970kq4.LIZJ(abstractC1338910kpy, kPropertyArr[1], lValueOf);
        abstractC1338910kpy.LJI.LIZJ(abstractC1338910kpy, kPropertyArr[2], Long.valueOf(trendsInfo.musicId));
        Triple value = C972120bIN.LIZ(TuplesKt.to(Long.valueOf(trendsInfo.ugId), Long.valueOf(trendsInfo.majorUgId)), Long.valueOf(trendsInfo.minorUgId));
        Intrinsics.checkNotNullParameter(value, "value");
        Triple<Long, Long, Long> tripleLIZ = C1335430kkM.LIZ((Long) value.getFirst(), (Long) value.getSecond(), (Long) value.getThird(), UgIdScene.TRENDS);
        Long first = tripleLIZ.getFirst();
        Long second = tripleLIZ.getSecond();
        Long third = tripleLIZ.getThird();
        abstractC1338910kpy.LJII.LIZJ(abstractC1338910kpy, kPropertyArr[3], first);
        abstractC1338910kpy.LJIIIIZZ.LIZJ(abstractC1338910kpy, kPropertyArr[4], second);
        abstractC1338910kpy.LJIIIZ.LIZJ(abstractC1338910kpy, kPropertyArr[5], third);
        abstractC1338910kpy.LJIIJ.LIZJ(abstractC1338910kpy, kPropertyArr[6], trendsInfo.flashMobId);
        abstractC1338910kpy.LJIIJJI.LIZJ(abstractC1338910kpy, kPropertyArr[7], trendsInfo.flashMobTitle);
    }

    public static TrendsAwemeReqParam LIZJ(TrendsDetailActivityPageData pageData, Long l) {
        Long lValueOf;
        UgcTrendsGameInfo ugcTrendsGameInfo;
        String str;
        String str2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        TrendsAwemeReqParam trendsAwemeReqParam = new TrendsAwemeReqParam(0);
        trendsAwemeReqParam.LJ.LIZJ(trendsAwemeReqParam, AbstractC1338910kpy.LJIILIIL[0], pageData.getTrendsDetailEnterFrom());
        LIZIZ(trendsAwemeReqParam, pageData.getTrendsInfo());
        LIZ(trendsAwemeReqParam, pageData);
        String awemeId = pageData.getAwemeId();
        String str3 = null;
        if (awemeId != null) {
            lValueOf = Long.valueOf(Long.parseLong(awemeId));
        } else {
            lValueOf = null;
        }
        Long lValueOf2 = Long.valueOf(C0G0D.LJII(lValueOf));
        C1338970kq4 c1338970kq4 = trendsAwemeReqParam.LJIILL;
        KProperty<?>[] kPropertyArr = TrendsAwemeReqParam.LJIJJLI;
        c1338970kq4.LIZJ(trendsAwemeReqParam, kPropertyArr[0], lValueOf2);
        trendsAwemeReqParam.LJIILLIIL.LIZJ(trendsAwemeReqParam, kPropertyArr[1], pageData.getRhapRetrieverNames());
        if (l != null) {
            trendsAwemeReqParam.LJIIZILJ.LIZJ(trendsAwemeReqParam, kPropertyArr[2], l);
        }
        TrendsInfo trendsInfo = pageData.getTrendsInfo();
        Aweme aweme = pageData.getAweme();
        if (aweme != null) {
            ugcTrendsGameInfo = aweme.ugcTrendsGameInfo;
        } else {
            ugcTrendsGameInfo = null;
        }
        String[] strArr = new String[2];
        if (trendsInfo != null) {
            str = trendsInfo.gameId;
        } else {
            str = null;
        }
        strArr[0] = str;
        if (ugcTrendsGameInfo != null) {
            str2 = ugcTrendsGameInfo.gameId;
        } else {
            str2 = null;
        }
        strArr[1] = str2;
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) strArr).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str4 = (String) next;
            if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                if (next != null) {
                    trendsAwemeReqParam.LJIJ.LIZJ(trendsAwemeReqParam, TrendsAwemeReqParam.LJIJJLI[6], next);
                }
            }
        }
        String[] strArr2 = new String[2];
        if (trendsInfo != null) {
            strLIZ = TrendsDetailUtils.LIZ(trendsInfo);
        } else {
            strLIZ = null;
        }
        strArr2[0] = strLIZ;
        if (ugcTrendsGameInfo != null) {
            str3 = ugcTrendsGameInfo.mapId;
        }
        strArr2[1] = str3;
        Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) strArr2).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            String str5 = (String) next2;
            if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                if (next2 != null) {
                    trendsAwemeReqParam.LJIJI.LIZJ(trendsAwemeReqParam, TrendsAwemeReqParam.LJIJJLI[7], next2);
                }
            }
        }
        return trendsAwemeReqParam;
    }
}
