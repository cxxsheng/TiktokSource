package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.C1687080ttX;
import X.C1688430tvi;
import X.C1688520tvr;
import X.C1689420txJ;
import X.C1702050uHg;
import X.C1B4M;
import X.C1B7Q;
import X.C1B7R;
import X.C1B7S;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerEnableSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.ProcessTypeLogicMoveSetting;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playkit.common.Logger;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.GofeedBizStruct;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes42.dex */
public final class MLChannelFirstBannerUtils {
    public static Aweme LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(489));
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static int LJII() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_banner_card_repo", 1).getInt("keva_banner_show_count_key", 1);
    }

    public static boolean LJIIIZ() {
        if (!PageLayoutSetting.LIZIZ() && !PageLayoutSetting.LJFF()) {
            return false;
        }
        return true;
    }

    public static void LJIIZILJ() {
        if (LIZLLL) {
            LJIJI(1);
            LJIJ(false);
        }
    }

    public static boolean LIZLLL() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !PageLayoutSetting.LIZ() && MLVideoBannerEnableSettings.LIZ()) {
            return true;
        }
        return false;
    }

    public static int LJFF() {
        Map<String, String> map;
        String str;
        Aweme aweme;
        GofeedBizStruct gofeedBizStruct;
        List<MediumVideoBannerStruct> list;
        MediumVideoBannerStruct mediumVideoBannerStruct;
        if (MLVBannerListExp.LIZJ()) {
            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
            List<? extends Aweme> list2 = BannerComponent.d;
            if (list2 == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (gofeedBizStruct = aweme.gofeedBizFields) == null || (list = gofeedBizStruct.mediumBannerList) == null || (mediumVideoBannerStruct = (MediumVideoBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
                return 0;
            }
            return mediumVideoBannerStruct.showStrategy;
        }
        Aweme aweme2 = LIZ;
        if (aweme2 == null || (map = aweme2.mlVideoBannerStruct) == null || (str = map.get("showStrategy")) == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public static C1B4M LJI() {
        Object objCreateFailure;
        try {
            objCreateFailure = (C1B4M) JsonParseUtils.LIZJ(Keva.getRepo("keva_banner_card_repo").getString("keva_banner_card_data_key", ""), C1B4M.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.mlc2", "gcaband", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1873isSuccessimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C1B4M) objCreateFailure;
    }

    public static void LJIILLIIL() {
        LIZIZ("goto_jx", "");
        if (!LIZLLL()) {
            LIZIZ("disable_banner", "");
            return;
        }
        try {
            MLVideoChannelApi.LIZ.getClass();
            MLVideoChannelApi.Companion.LIZ();
            if (MLVBannerListExp.LIZJ()) {
                MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
                MLListBannerUtils.LIZIZ();
            }
            LIZIZ("do_request", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.mlc2", "refis1ban", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIJI(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_banner_card_repo", 1).storeInt("keva_banner_show_count_key", i);
    }

    public static boolean LJIIJ(Aweme aweme) {
        String str;
        Map<String, String> map;
        if (aweme != null && (map = aweme.mlVideoBannerStruct) != null) {
            str = map.get("videoSource");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(String.valueOf(str), "op_config");
    }

    public static boolean LJIIJJI(Aweme aweme) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        if (LJIIJ(aweme) && aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null && chanFeedVideoStruct.bigCardUrl != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIIL(Aweme aweme) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        if (LJIIJ(aweme) && aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null && chanFeedVideoStruct.smallCardUrl != null) {
            return true;
        }
        return false;
    }

    public static void LJIJ(boolean z) {
        if (z) {
            LIZ = null;
        }
        Keva.getRepo("keva_banner_card_repo").storeBoolean("keva_banner_has_closed_key", z);
    }

    public static void LIZ(C1B4M c1b4m) {
        String strLIZIZ;
        String jSONString;
        C1B4M c1b4mLJI = LJI();
        String strLIZIZ2 = null;
        if (c1b4mLJI != null) {
            strLIZIZ = c1b4mLJI.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (c1b4m != null) {
            strLIZIZ2 = c1b4m.LIZIZ();
        }
        LIZLLL = !Intrinsics.areEqual(strLIZIZ, strLIZIZ2);
        Keva repo = Keva.getRepo("keva_banner_card_repo");
        if (c1b4m == null || (jSONString = FormatExtensionKtKt.toJSONString(c1b4m)) == null) {
            jSONString = "";
        }
        repo.storeString("keva_banner_card_data_key", jSONString);
        LJIIZILJ();
    }

    public static HashMap LJ(Aweme aweme) {
        String str;
        String str2;
        String str3 = null;
        if (aweme == null || aweme.mlVideoBannerStruct == null) {
            return null;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = aweme.mlVideoBannerStruct;
        if (map2 != null) {
            str = map2.get("configId");
        } else {
            str = null;
        }
        map.put("config_id", String.valueOf(str));
        Map<String, String> map3 = aweme.mlVideoBannerStruct;
        if (map3 != null) {
            str2 = map3.get("configSource");
        } else {
            str2 = null;
        }
        map.put("config_source", String.valueOf(str2));
        Map<String, String> map4 = aweme.mlVideoBannerStruct;
        if (map4 != null) {
            str3 = map4.get("videoSource");
        }
        map.put("video_source", String.valueOf(str3));
        return map;
    }

    public static void LJIIIIZZ(List list) {
        boolean z;
        String desc;
        boolean z2 = true;
        if (LIZLLL() && LIZ != null && list != null && !list.isEmpty()) {
            if (LJIIJJI(LIZ)) {
                if (C1689420txJ.LIZLLL((Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0))) {
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    if (aweme != null) {
                        C1702050uHg.LIZJ(aweme, GeckoXAdapter.INVALID_BUCKET_ID);
                    }
                    Logger logger = Logger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("3-1 processFirstBanner BIG--存在大卡，转为小卡：大卡标题为 ");
                    Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    if (aweme2 != null) {
                        desc = aweme2.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
                }
                Aweme aweme3 = LIZ;
                if (aweme3 != null) {
                    list.add(0, aweme3);
                    return;
                }
                return;
            }
            if (!LJIIL(LIZ) || LJFF() == 3) {
                return;
            }
            if (C1688430tvi.LIZJ((Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0))) {
                Aweme aweme4 = LIZ;
                Intrinsics.checkNotNull(aweme4);
                list.add(1, aweme4);
                return;
            } else {
                Aweme aweme5 = LIZ;
                Intrinsics.checkNotNull(aweme5);
                list.add(0, aweme5);
                return;
            }
        }
        Logger logger2 = Logger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processFirstBanner PACKER--return for:\ndisable show banner is ");
        sb2.append(!LIZLLL());
        sb2.append("\nfirstBannerData-null is ");
        if (LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append("\nsourceEmpty is ");
        if (list != null && !list.isEmpty()) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append('\n');
        logger2.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb2));
        LIZIZ("first_banner_null_packer", "new_arc");
    }

    public static List LJIILL(List list) {
        C1B7R c1b7r;
        Integer numValueOf;
        Aweme aweme;
        C1B7R c1b7r2;
        GofeedBizStruct gofeedBizStruct;
        List<MediumVideoBannerStruct> list2;
        MediumVideoBannerStruct mediumVideoBannerStruct;
        Intrinsics.checkNotNullParameter(list, "list");
        float f = 0.75f;
        Integer numValueOf2 = null;
        int i = 0;
        if (MLVBannerListExp.LIZJ()) {
            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
            if (BannerComponent.d == null) {
                MLListBannerUtils.LIZIZ();
            }
            List<? extends Aweme> list3 = BannerComponent.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstBannerAweme ");
            if (list3 != null) {
                numValueOf = Integer.valueOf(list3.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            com.ss.android.ugc.aweme.utils.Logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
            if (list3 != null) {
                aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list3);
                if (aweme != null && (gofeedBizStruct = aweme.gofeedBizFields) != null && (list2 = gofeedBizStruct.mediumBannerList) != null && (mediumVideoBannerStruct = (MediumVideoBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    numValueOf2 = Integer.valueOf(mediumVideoBannerStruct.showStrategy);
                }
            } else {
                aweme = null;
            }
            if (!LIZLLL() || aweme == null || (numValueOf2 != null && numValueOf2.intValue() == 3)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("replaceFirstBannerSkeleton 不支持展示运营banner 或 骨架屏\n!IPadCommonServiceDelegate.isPad() = ");
                sb2.append(!IPadCommonServiceDelegate.INSTANCE.isPad());
                sb2.append("\n MLVideoBannerEnableSettings.enable() = ");
                sb2.append(MLVideoBannerEnableSettings.LIZ());
                sb2.append("\n !PageLayoutSetting.allBig() = ");
                sb2.append(!PageLayoutSetting.LIZ());
                sb2.append("showStrategy 3 第二刷强插 = ");
                sb2.append(numValueOf2);
                sb2.append(" )");
                com.ss.android.ugc.aweme.utils.Logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb2));
                return list;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (LJIIJJI(aweme)) {
                if (CollectionsKt___CollectionsKt.first(mutableList) instanceof C1B7Q) {
                    CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
                } else {
                    CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
                    CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
                }
                mutableList.add(0, new C2Model() { // from class: X.0uHS
                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                    public final C2FeedPayloads changePayload(C2Model c2Model) {
                        return C2Model.DefaultImpls.changePayload(this, c2Model);
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
                        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
                    }
                });
            } else if (MLChannelPerfOpt1.LIZ().LIZ() == 1) {
                Iterator it = mutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next() instanceof C1B7R) {
                        if (i >= 0) {
                            Object obj = mutableList.get(i);
                            if ((obj instanceof C1B7R) && (c1b7r2 = (C1B7R) obj) != null) {
                                f = c1b7r2.a;
                            }
                            mutableList.set(i, new C1B7S(f));
                        }
                    } else {
                        i++;
                    }
                }
            }
            return CollectionsKt___CollectionsKt.toList(mutableList);
        }
        if (LIZLLL() && ((Boolean) LIZIZ.getValue()).booleanValue() && LJFF() != 3) {
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (LJIIJJI(LIZ)) {
                if (CollectionsKt___CollectionsKt.first(mutableList2) instanceof C1B7Q) {
                    CollectionsKt__MutableCollectionsKt.removeFirst(mutableList2);
                } else {
                    CollectionsKt__MutableCollectionsKt.removeFirst(mutableList2);
                    CollectionsKt__MutableCollectionsKt.removeFirst(mutableList2);
                }
                mutableList2.add(0, new C2Model() { // from class: X.0uHS
                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                    public final C2FeedPayloads changePayload(C2Model c2Model) {
                        return C2Model.DefaultImpls.changePayload(this, c2Model);
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
                        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
                    }
                });
            } else if (MLChannelPerfOpt1.LIZ().LIZ() == 1) {
                Iterator it2 = mutableList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (it2.next() instanceof C1B7R) {
                        if (i >= 0) {
                            Object obj2 = mutableList2.get(i);
                            if ((obj2 instanceof C1B7R) && (c1b7r = (C1B7R) obj2) != null) {
                                f = c1b7r.a;
                            }
                            mutableList2.set(i, new C1B7S(f));
                        }
                    } else {
                        i++;
                    }
                }
            }
            return CollectionsKt___CollectionsKt.toList(mutableList2);
        }
        Logger logger = Logger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("replaceFirstBannerSkeleton 不支持展示运营banner 或 骨架屏\n!IPadCommonServiceDelegate.isPad() = ");
        sb3.append(!IPadCommonServiceDelegate.INSTANCE.isPad());
        sb3.append("\n MLVideoBannerEnableSettings.enable() = ");
        sb3.append(MLVideoBannerEnableSettings.LIZ());
        sb3.append("\n !PageLayoutSetting.allBig() = ");
        sb3.append(!PageLayoutSetting.LIZ());
        sb3.append("showStrategy 3 第二刷强插 = ");
        sb3.append(LJFF());
        logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb3));
        return list;
    }

    public static void LIZIZ(String result, String info) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(info, "info");
        Bundle bundle = new Bundle();
        bundle.putString("result", result);
        bundle.putString("info", info);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("banner_check_event", bundle, "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils", "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils", "emitBannerCheckEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Aweme aweme, String event) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Bundle bundle = new Bundle();
        Map<String, String> map = aweme.mlVideoBannerStruct;
        String str5 = null;
        if (map != null) {
            str = map.get("configId");
        } else {
            str = null;
        }
        bundle.putString("config_id", str);
        Map<String, String> map2 = aweme.mlVideoBannerStruct;
        if (map2 != null) {
            str2 = map2.get("configSource");
        } else {
            str2 = null;
        }
        bundle.putString("config_source", str2);
        Map<String, String> map3 = aweme.mlVideoBannerStruct;
        if (map3 != null) {
            str5 = map3.get("videoSource");
        }
        bundle.putString("video_source", str5);
        Map<String, String> map4 = aweme.mlVideoBannerStruct;
        if (map4 == null || (str3 = map4.get("showOrder")) == null) {
            str3 = "0";
        }
        bundle.putString("show_order", str3);
        bundle.putString("is_medium_video_page", ProfileManager.VERSION);
        bundle.putString("enter_from", "homepage_mediumvideo");
        if (C1689420txJ.LIZLLL(aweme)) {
            str4 = "large";
        } else if (C1688520tvr.LIZJ(aweme)) {
            str4 = "small";
        } else {
            str4 = "medium";
        }
        bundle.putString("card_type", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, bundle, "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils", "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils", "emitBannerEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LJIILJJIL(List transformResult, int i, boolean z, ProcessType processType) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(transformResult, "transformResult");
        if (MLVBannerListExp.LIZJ()) {
            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
            List<? extends Aweme> listEmptyList = BannerComponent.d;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (LIZLLL() && !listEmptyList.isEmpty() && !transformResult.isEmpty()) {
                if (ProcessTypeLogicMoveSetting.LIZ() && processType == ProcessType.APPEND && z) {
                    return;
                }
                if (!MLVBannerListExp.LIZLLL() && i == 0 && !z && (CacheSetting.LIZ().LJI() || MLChannelCacheCategoryOpt.LIZ().LJJ())) {
                    return;
                }
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listEmptyList);
                if (!LJIIJJI(aweme2) || i != 0 || !LJIIIZ() || aweme2 == null || !TypeIntrinsics.isMutableList(transformResult)) {
                    return;
                }
                transformResult.add(0, new C1687080ttX(aweme2));
                return;
            }
            return;
        }
        if (LIZLLL() && LIZ != null && !transformResult.isEmpty()) {
            if ((!ProcessTypeLogicMoveSetting.LIZ() || processType != ProcessType.APPEND || !z) && LJIIJJI(LIZ) && i == 0 && LJIIIZ() && (aweme = LIZ) != null && TypeIntrinsics.isMutableList(transformResult)) {
                transformResult.add(0, new C1687080ttX(aweme));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILIIL(java.util.List r23, int r24, boolean r25, com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType r26) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils.LJIILIIL(java.util.List, int, boolean, com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType):void");
    }
}
