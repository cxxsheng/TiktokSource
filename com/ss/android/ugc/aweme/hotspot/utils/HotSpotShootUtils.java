package com.ss.android.ugc.aweme.hotspot.utils;

import X.C1325390kUA;
import X.C1343360kx9;
import X.InterfaceC1343590kxW;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.discover.model.HotSpotShootModel;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.ALambdaS2S2110000_12;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class HotSpotShootUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(Activity activity, HotSpotShootModel hotSpotShootModel, Map map) {
        InitialScene initialScene;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("biz_data", CreationDslKt.bizData(new ALambdaS501S0200000_28(hotSpotShootModel, (HotSpotShootModel) map, (Map<String, String>) 40)));
        pairArr[1] = TuplesKt.to("camera", CreationDslKt.camera(new ALambdaS896S0100000_12(hotSpotShootModel, 358)));
        if (hotSpotShootModel != null && hotSpotShootModel.LJIIJJI() && !TextUtils.isEmpty(hotSpotShootModel.LIZIZ())) {
            initialScene = InitialScene.INITIALSCENE_AIGC;
        } else {
            initialScene = InitialScene.INITIALSCENE_CAMERA;
        }
        pairArr[2] = TuplesKt.to("common_data", new CommonData(initialScene, 0));
        pairArr[3] = TuplesKt.to("infini_editor", CreationDslKt.infiniEditor(new ALambdaS896S0100000_12(hotSpotShootModel, 359)));
        pairArr[4] = TuplesKt.to("publish", CreationDslKt.publish(new ALambdaS896S0100000_12(hotSpotShootModel, 363)));
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://studio/composer?config=");
        sb.append(URLEncoder.encode(FormatExtensionKtKt.toJSONString(mapMapOf), "UTF-8"));
        SmartRouter.buildRoute(activity, StringBuilderCache.release(sb)).open();
    }

    public static void LJ(Activity activity, final HotSpotShootModel hotSpotShootModel, boolean z, boolean z2) {
        final Map<String, String> linkedHashMap;
        boolean z3;
        List mutableList;
        List listSplit$default;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (hotSpotShootModel != null) {
            Map<String, String> mapLJI = hotSpotShootModel.LJI();
            if (mapLJI == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLJI)) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay(hotSpotShootModel.LJIIIZ());
            builder.creationId(UUID.randomUUID().toString());
            builder.translationType(3);
            builder.shootEnterFrom(hotSpotShootModel.LIZJ());
            builder.publishNoLanding(Boolean.valueOf(z2));
            builder.hotSpotId(hotSpotShootModel.LJ());
            builder.contributionHotSpot(hotSpotShootModel.LJFF());
            String strLIZ = hotSpotShootModel.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                builder.challengeIds(hotSpotShootModel.LIZ());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Map<String, String> mapLJI2 = hotSpotShootModel.LJI();
            if (mapLJI2 != null && (str3 = mapLJI2.get("hotspot_params")) != null) {
                linkedHashMap2.put("hotspot_params", str3);
            }
            Map<String, String> mapLJI3 = hotSpotShootModel.LJI();
            if (mapLJI3 != null && (str2 = mapLJI3.get("search_params")) != null) {
                linkedHashMap2.put("search_params", str2);
            }
            builder.activityMobContent(FormatExtensionKtKt.toJSONString(linkedHashMap2));
            String strLIZLLL = hotSpotShootModel.LIZLLL();
            if (strLIZLLL != null) {
                builder.lastGroupId(strLIZLLL);
            }
            String strLJ = hotSpotShootModel.LJ();
            if (strLJ != null) {
                linkedHashMap.put("hotspot_id", strLJ);
            }
            String str4 = "";
            if (!z) {
                builder.build().setPassThroughMobParams(linkedHashMap);
                LIZLLL(activity, hotSpotShootModel, linkedHashMap);
                String strLJFF = hotSpotShootModel.LJFF();
                if (strLJFF != null) {
                    str4 = strLJFF;
                }
                C1325390kUA.LIZ(str4, hotSpotShootModel.LIZJ(), hotSpotShootModel.LJIIIZ(), hotSpotShootModel.LIZLLL(), linkedHashMap, null, null);
                return;
            }
            String strLJII = hotSpotShootModel.LJII();
            if (strLJII != null) {
                builder.autoUseMusic(strLJII);
            }
            String strLJFF2 = hotSpotShootModel.LJFF();
            if (strLJFF2 != null && strLJFF2.length() != 0) {
                String strLJFF3 = hotSpotShootModel.LJFF();
                if (strLJFF3 == null) {
                    strLJFF3 = "";
                }
                linkedHashMap.put("flash_mob_title", strLJFF3);
            }
            String strLIZLLL2 = hotSpotShootModel.LIZLLL();
            if (strLIZLLL2 != null && strLIZLLL2.length() != 0) {
                String strLIZLLL3 = hotSpotShootModel.LIZLLL();
                if (strLIZLLL3 == null) {
                    strLIZLLL3 = "";
                }
                linkedHashMap.put("from_group_id", strLIZLLL3);
            }
            String strLIZIZ = hotSpotShootModel.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                String strLIZIZ2 = hotSpotShootModel.LIZIZ();
                if (strLIZIZ2 != null) {
                    String str5 = null;
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ2, new char[]{','}, false, 0, 6, (Object) null);
                    if (listSplit$default2 != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default2)) != null) {
                        if (hotSpotShootModel.LJIIJJI()) {
                            builder.aiCreationStickerInfo(new AICreationStickerInfo(true, str, null, -1, null, -1, -1, null, false, null, null, null));
                        } else {
                            builder.autoUseSticker(str);
                            str = str;
                            str5 = null;
                            builder.recordPresetResource(new RecordPresetResource(str, null, null, null, null, null, null, null, null, null, null, null));
                        }
                        linkedHashMap.put("prop_id", str);
                        RecordConfig recordConfigBuild = builder.build();
                        String strLJIIJ = hotSpotShootModel.LJIIJ();
                        if (strLJIIJ != null && strLJIIJ.length() != 0) {
                            recordConfigBuild.setQuickFlashTextInfo(hotSpotShootModel.LJIIJ());
                        }
                        recordConfigBuild.setPassThroughMobParams(linkedHashMap);
                        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
                        String shootway = recordConfigBuild.getShootway();
                        String str6 = "hotspot";
                        if (shootway == null) {
                            shootway = "hotspot";
                        }
                        C1343360kx9 c1343360kx9LJIILL = iToolsExternalBusinessServiceLJJJJZI.LJIILL(activity, shootway, str5);
                        c1343360kx9LJIILL.LJJIZ = recordConfigBuild;
                        c1343360kx9LJIILL.LJIILIIL = "prop_auto";
                        String enterFrom = recordConfigBuild.getEnterFrom();
                        if (enterFrom == null) {
                            enterFrom = "";
                        }
                        c1343360kx9LJIILL.LJIILJJIL = enterFrom;
                        String shootEnterFrom = recordConfigBuild.getShootEnterFrom();
                        if (shootEnterFrom != null) {
                            str4 = shootEnterFrom;
                        }
                        c1343360kx9LJIILL.LJIILL = str4;
                        String enterFrom2 = recordConfigBuild.getEnterFrom();
                        if (enterFrom2 != null) {
                            str6 = enterFrom2;
                        }
                        c1343360kx9LJIILL.LJJJ = str6;
                        c1343360kx9LJIILL.LJJ = true;
                        c1343360kx9LJIILL.LJJIIZ = true;
                        AICreationStickerInfo aiCreationStickerInfo = recordConfigBuild.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo != null && aiCreationStickerInfo.isAIGCSticker()) {
                            c1343360kx9LJIILL.LJJI = true;
                        }
                        c1343360kx9LJIILL.LJIJI = new InterfaceC1343590kxW() { // from class: X.0kNP
                            @Override // X.InterfaceC1343590kxW
                            public final void LIZ(Effect effect, String str7) {
                                String strLJFF4;
                                String strLIZJ;
                                String strLJIIIZ;
                                String strLIZLLL4;
                                HotSpotShootModel hotSpotShootModel2 = hotSpotShootModel;
                                String str8 = "";
                                if (hotSpotShootModel2 == null || (strLJFF4 = hotSpotShootModel2.LJFF()) == null) {
                                    strLJFF4 = "";
                                }
                                HotSpotShootModel hotSpotShootModel3 = hotSpotShootModel;
                                if (hotSpotShootModel3 == null || (strLIZJ = hotSpotShootModel3.LIZJ()) == null) {
                                    strLIZJ = "";
                                }
                                HotSpotShootModel hotSpotShootModel4 = hotSpotShootModel;
                                if (hotSpotShootModel4 == null || (strLJIIIZ = hotSpotShootModel4.LJIIIZ()) == null) {
                                    strLJIIIZ = "";
                                }
                                HotSpotShootModel hotSpotShootModel5 = hotSpotShootModel;
                                if (hotSpotShootModel5 != null && (strLIZLLL4 = hotSpotShootModel5.LIZLLL()) != null) {
                                    str8 = strLIZLLL4;
                                }
                                Map<String, String> mapLJI4 = linkedHashMap;
                                String strLJ2 = null;
                                if (mapLJI4 == null) {
                                    HotSpotShootModel hotSpotShootModel6 = hotSpotShootModel;
                                    if (hotSpotShootModel6 != null) {
                                        mapLJI4 = hotSpotShootModel6.LJI();
                                    } else {
                                        mapLJI4 = null;
                                    }
                                }
                                HotSpotShootModel hotSpotShootModel7 = hotSpotShootModel;
                                if (hotSpotShootModel7 != null) {
                                    strLJ2 = hotSpotShootModel7.LJ();
                                }
                                C1325390kUA.LIZ(strLJFF4, strLIZJ, strLJIIIZ, str8, mapLJI4, effect, strLJ2);
                            }
                        };
                        c1343360kx9LJIILL.LJJIIJZLJL(CollectionsKt__CollectionsKt.arrayListOf(str));
                        return;
                    }
                    return;
                }
                return;
            }
            String strLJIIIIZZ = hotSpotShootModel.LJIIIIZZ();
            if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
                String strLJIIIZ = hotSpotShootModel.LJIIIZ();
                String strLJIIIIZZ2 = hotSpotShootModel.LJIIIIZZ();
                if (strLJIIIIZZ2 != null) {
                    str4 = strLJIIIIZZ2;
                }
                String strLJFF4 = hotSpotShootModel.LJFF();
                String strLJ2 = hotSpotShootModel.LJ();
                String strLIZ2 = hotSpotShootModel.LIZ();
                if (strLIZ2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZ2, new char[]{','}, false, 0, 6, (Object) null)) != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default);
                } else {
                    mutableList = null;
                }
                LIZ(activity, strLJIIIZ, str4, strLJFF4, strLJ2, mutableList, hotSpotShootModel, linkedHashMap, z2);
                return;
            }
            RecordConfig recordConfigBuild2 = builder.build();
            String strLJIIJ2 = hotSpotShootModel.LJIIJ();
            if (strLJIIJ2 != null && strLJIIJ2.length() != 0) {
                recordConfigBuild2.setQuickFlashTextInfo(hotSpotShootModel.LJIIJ());
            }
            recordConfigBuild2.setPassThroughMobParams(linkedHashMap);
            LIZLLL(activity, hotSpotShootModel, linkedHashMap);
            String strLJFF5 = hotSpotShootModel.LJFF();
            if (strLJFF5 != null) {
                str4 = strLJFF5;
            }
            C1325390kUA.LIZ(str4, hotSpotShootModel.LIZJ(), hotSpotShootModel.LJIIIZ(), hotSpotShootModel.LIZLLL(), linkedHashMap, null, null);
        }
    }

    public static void LIZ(Activity activity, String str, String str2, String str3, String str4, List list, HotSpotShootModel hotSpotShootModel, Map map, boolean z) {
        DataConfig dataConfig = new DataConfig(null, null, null, null, null);
        MVDataConfig mVDataConfig = new MVDataConfig(null, null, null, new ArrayList(), null, null);
        mVDataConfig.setTemplateId(str2);
        mVDataConfig.setTargetPageType(MVTargetPageType.MVTARGETPAGETYPE_ALBUM);
        dataConfig.setMvData(mVDataConfig);
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("biz_data", CreationDslKt.bizData(new ALambdaS110S1200000_28(str, (String) hotSpotShootModel, (HotSpotShootModel) map, (Map<String, String>) 2))), TuplesKt.to("common_data", new CommonData(InitialScene.INITIALSCENE_ALBUM, 0)), TuplesKt.to("infini_editor", CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(str3, 79))), TuplesKt.to("publish", CreationDslKt.publish(new ALambdaS2S2110000_12(list, (List<String>) str3, str4, (String) z, true))), TuplesKt.to("data_config", dataConfig));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://studio/composer?config=");
        sb.append(URLEncoder.encode(FormatExtensionKtKt.toJSONString(mapMapOf), "UTF-8"));
        SmartRouter.buildRoute(activity, StringBuilderCache.release(sb)).open();
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017c A[PHI: r8
      0x017c: PHI (r8v7 java.util.List) = (r8v4 java.util.List), (r8v13 java.util.List) binds: [B:115:0x02a9, B:98:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(androidx.fragment.app.FragmentActivity r101, com.ss.android.ugc.aweme.discover.model.HotSearchItem r102, com.ss.android.ugc.aweme.feed.model.Aweme r103, java.lang.String r104, java.lang.String r105, java.lang.String r106, boolean r107, X.C1320560kMN r108, java.util.Map r109, int r110) {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.utils.HotSpotShootUtils.LIZJ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.discover.model.HotSearchItem, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, boolean, X.0kMN, java.util.Map, int):void");
    }
}
