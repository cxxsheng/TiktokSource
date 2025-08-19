package com.ss.android.ugc.aweme.basic.utils;

import X.C1002590c5W;
import X.C2003107mE;
import X.C2401111IsM;
import X.C777310UUk;
import X.C970840bGJ;
import X.C972830bJW;
import X.C974340bLx;
import X.C974610bMO;
import X.C974770bMe;
import X.C974970bMy;
import X.C976390bPG;
import X.C976530bPU;
import X.C990710bmM;
import X.C990720bmN;
import X.RunnableC547401y1;
import X.RunnableC974400bM3;
import X.RunnableC975000bN1;
import X.RunnableC994540bsX;
import Y.AContinuationS671S0100000_23;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyValueReverse;
import com.ss.android.ugc.aweme.bizmodule.c2feed.NearbyDualAbManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadDelayExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2DiamondImageManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFullFeedPrepareManager;
import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleInitConfig;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleKeva;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.fence.NearbyDualAbParam;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFenceManager {
    public static final C972830bJW<NearbyFenceManager> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(113));
    public final NearbyPageType LIZ;

    public NearbyFenceManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZ(NearbyFenceResponse res) {
        Boolean boolValueOf;
        NearbyFeedStyle nearbyFeedStyle;
        NearbyPageType nearbyPageType;
        NearbyFeedStyle nearbyFeedStyle2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(res, "res");
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType2 = this.LIZ;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType2);
        if (nearbyPageConfigLIZ != null) {
            nearbyPageConfigLIZ.doOnFenceResult(res);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create instance for ");
        sb.append(this.LIZ);
        sb.append(' ');
        NearbyPageConfig nearbyPageConfigLIZ2 = C976390bPG.LIZ(this.LIZ);
        String feedCacheConf = null;
        if (nearbyPageConfigLIZ2 != null) {
            boolValueOf = Boolean.valueOf(nearbyPageConfigLIZ2.needRequestDiamond());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append("   ");
        NearbyDualAbParam nearbyDualAbParamLJLJJL = res.LJLJJL();
        if (nearbyDualAbParamLJLJJL != null) {
            feedCacheConf = nearbyDualAbParamLJLJJL.getFeedCacheConf();
        }
        sb.append(feedCacheConf);
        CrashlyticsWrapper.log("sxhLog", StringBuilderCache.release(sb));
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(this.LIZ, true);
        if (nearbyC2StrategyManagerLIZ != null) {
            nearbyC2StrategyManagerLIZ.LIZIZ.storeInt("key_life_dual_strategy", res.LJJLIIJ());
            NearbyC2SearchStyleConfig nearbyC2SearchStyleConfigLJLLLL = res.LJLLLL();
            if (nearbyC2SearchStyleConfigLJLLLL != null) {
                nearbyC2StrategyManagerLIZ.LIZJ = nearbyC2SearchStyleConfigLJLLLL;
            } else {
                NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig = new NearbyC2SearchStyleConfig();
                nearbyC2SearchStyleConfig.setStyle(0);
                nearbyC2StrategyManagerLIZ.LIZJ = nearbyC2SearchStyleConfig;
            }
            NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig2 = nearbyC2StrategyManagerLIZ.LIZJ;
            if (nearbyC2SearchStyleConfig2 != null) {
                nearbyC2StrategyManagerLIZ.LIZIZ.storeString("key_nearby_dual_search_config", GsonUtil.toJson(nearbyC2SearchStyleConfig2));
            }
            nearbyC2StrategyManagerLIZ.LIZIZ.storeBoolean("key_multi_tab", res.LJLIIL());
            nearbyC2StrategyManagerLIZ.LIZIZ.storeInt("key_page_style", res.LJLLILLLL());
            nearbyC2StrategyManagerLIZ.LIZIZ.storeBoolean("groupon_tab_enable", res.LJJZZI());
        }
        NearbyDualAbManager nearbyDualAbManagerLIZ = NearbyDualAbManager.LJIIL.LIZ(this.LIZ, true);
        if (nearbyDualAbManagerLIZ != null) {
            NearbyDualAbParam param = res.LJLJJL();
            Intrinsics.checkNotNullParameter(param, "param");
            nearbyDualAbManagerLIZ.LIZ.storeInt("key_feed_preload", param.getFeedPreload());
            nearbyDualAbManagerLIZ.LIZ.storeString("key_feed_preload_conf", param.getFeedPreloadConf());
            nearbyDualAbManagerLIZ.LIZ.storeInt("key_cover_update", param.getCoverUpdate());
            nearbyDualAbManagerLIZ.LIZ.storeInt("key_cover_load_num_to_play", param.getCoverLoadNumToPlay());
            nearbyDualAbManagerLIZ.LIZ.storeInt("key_feed_inner_cache", param.getFeedInnerCache());
            nearbyDualAbManagerLIZ.LIZ.storeString("key_feed_inner_cache_conf", param.getFeedInnerCacheConf());
            nearbyDualAbManagerLIZ.LIZ.storeInt("key_feed_cache", param.getFeedCache());
            nearbyDualAbManagerLIZ.LIZ.storeString("key_feed_cache_conf", param.getFeedCacheConf());
            nearbyDualAbManagerLIZ.LIZ.storeString("key_refresh_play_conf", param.getRefreshPlayConf());
            nearbyDualAbManagerLIZ.LIZ.storeString("key_cell_gap_conf", param.getCellGapConf());
            nearbyDualAbManagerLIZ.LIZ.storeString("key_search_gap_conf", param.getSearchGapConf());
        }
        NearbyPreloadManager nearbyPreloadManagerLIZ = NearbyPreloadManager.LIZIZ.LIZ(this.LIZ, true);
        if (nearbyPreloadManagerLIZ != null) {
            C972830bJW<NearbyC2FeedCacheManager> c972830bJW = NearbyC2FeedCacheManager.LJIJ;
            final NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(nearbyPreloadManagerLIZ.LIZ);
            if (nearbyC2FeedCacheManagerLIZ != null) {
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bYx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (nearbyC2FeedCacheManagerLIZ.LIZJ()) {
                            nearbyC2FeedCacheManagerLIZ.LIZ();
                        }
                    }
                });
            }
            if (C1002590c5W.LIZIZ(nearbyPreloadManagerLIZ.LIZ).LIZ()) {
                C972830bJW<NearbyC2FeedPreloadManager> c972830bJW2 = NearbyC2FeedPreloadManager.f8721O;
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(nearbyPreloadManagerLIZ.LIZ);
                if (nearbyC2FeedPreloadManagerLIZ != null && !nearbyC2FeedPreloadManagerLIZ.L) {
                    nearbyC2FeedPreloadManagerLIZ.L = true;
                    if (!nearbyC2FeedPreloadManagerLIZ.n) {
                        if (C1002590c5W.LIZIZ(nearbyC2FeedPreloadManagerLIZ.a).LIZ() && ((Boolean) nearbyC2FeedPreloadManagerLIZ.e.getValue()).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nearbyC2FeedPreloadManagerLIZ.I = z2;
                        if (nearbyC2FeedPreloadManagerLIZ.a == NearbyPageType.TAB_GROUP_BUY && !C2401111IsM.LIZIZ.z7()) {
                            nearbyC2FeedPreloadManagerLIZ.I = false;
                        }
                        if (nearbyC2FeedPreloadManagerLIZ.I) {
                            nearbyC2FeedPreloadManagerLIZ.q = true;
                            if (nearbyC2FeedPreloadManagerLIZ.p) {
                                nearbyC2FeedPreloadManagerLIZ.LIZJ();
                            } else {
                                nearbyC2FeedPreloadManagerLIZ.f8722J = true;
                            }
                        }
                    }
                }
                C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW3 = NearbyC2SaasFeedCacheManager.LJIJ;
                final NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(nearbyPreloadManagerLIZ.LIZ);
                if (nearbyC2SaasFeedCacheManagerLIZ != null) {
                    C970840bGJ c970840bGJ = GrouponFeedUsingSaasExperiment.LIZ;
                    if (GrouponFeedUsingSaasExperiment.LIZ(nearbyC2SaasFeedCacheManagerLIZ.LIZ)) {
                        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bYy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (nearbyC2SaasFeedCacheManagerLIZ.LIZLLL()) {
                                    nearbyC2SaasFeedCacheManagerLIZ.LIZ();
                                }
                            }
                        });
                    }
                }
            } else {
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                int iLJLLL = res.LJLLL();
                if (!NearbyFeedPreloadManager.p) {
                    if (iLJLLL > 0 && C1002590c5W.LIZIZ(NearbyFeedPreloadManager.L).isFullScreen() && !((Boolean) NearbyValueReverse.LIZ.getValue()).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    NearbyFeedPreloadManager.I = z;
                    if (NearbyFeedPreloadManager.I) {
                        NearbyFeedPreloadManager.f8757t = true;
                        if (NearbyFeedPreloadManager.s) {
                            if (((Boolean) NearbyFeedPreloadManager.n.getValue()).booleanValue()) {
                                AndroidSchedulers.mainThread().scheduleDirect(RunnableC547401y1.a);
                            }
                            Schedulers.io().scheduleDirect(RunnableC994540bsX.a);
                        } else {
                            NearbyFeedPreloadManager.f8755J = true;
                        }
                    }
                }
            }
        }
        NearbyFeedStyleInitConfig nearbyFeedStyleInitConfigLIZ = NearbyFeedStyleInitConfig.LJIIIIZZ.LIZ(this.LIZ, true);
        if (nearbyFeedStyleInitConfigLIZ != null && (nearbyPageType = nearbyFeedStyleInitConfigLIZ.LIZ) != NearbyPageType.TAB_GROUP_BUY && nearbyPageType != NearbyPageType.PAGE_GROUP_BUY) {
            Boolean boolLJJLL = res.LJJLL();
            nearbyFeedStyleInitConfigLIZ.LJFF = boolLJJLL;
            nearbyFeedStyleInitConfigLIZ.LIZJ = true;
            if (boolLJJLL != null) {
                boolLJJLL.booleanValue();
                nearbyFeedStyleInitConfigLIZ.LIZLLL().storeBoolean("enable_switch_feed_style", boolLJJLL.booleanValue());
            } else {
                nearbyFeedStyleInitConfigLIZ.LIZLLL().erase("enable_switch_feed_style");
            }
            C990710bmM c990710bmMLJJLIIIJLLLLLLLZ = res.LJJLIIIJLLLLLLLZ();
            nearbyFeedStyleInitConfigLIZ.LJI = c990710bmMLJJLIIIJLLLLLLLZ;
            nearbyFeedStyleInitConfigLIZ.LIZLLL = true;
            nearbyFeedStyleInitConfigLIZ.LIZLLL().storeString("dual_switch_guide_rule", GsonUtil.toJson(c990710bmMLJJLIIIJLLLLLLLZ));
            C990720bmN c990720bmNLJJZ = res.LJJZ();
            nearbyFeedStyleInitConfigLIZ.LJII = c990720bmNLJJZ;
            nearbyFeedStyleInitConfigLIZ.LJ = true;
            nearbyFeedStyleInitConfigLIZ.LIZLLL().storeString("full_switch_guide_rule", GsonUtil.toJson(c990720bmNLJJZ));
            Integer numLJJLJ = res.LJJLJ();
            if (numLJJLJ != null) {
                int iIntValue = numLJJLJ.intValue();
                NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ = NearbyFeedStyleKeva.LIZJ.LIZ(nearbyFeedStyleInitConfigLIZ.LIZ, true);
                if (nearbyFeedStyleKevaLIZ != null) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2 && iIntValue != 3) {
                            nearbyFeedStyle2 = NearbyFeedStyle.FULL;
                        } else {
                            nearbyFeedStyle2 = NearbyFeedStyle.DUAL;
                        }
                    } else {
                        nearbyFeedStyle2 = NearbyFeedStyle.FULL;
                    }
                    nearbyFeedStyleKevaLIZ.LIZJ(nearbyFeedStyle2);
                }
            }
        }
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = NearbyTripGuideManager.LJIIIZ.LIZ(this.LIZ, true);
        if (nearbyTripGuideManagerLIZ != null) {
            NearbyPageType nearbyPageType3 = nearbyTripGuideManagerLIZ.LIZ;
            NearbyPageType nearbyPageType4 = NearbyPageType.TAB_NEARBY;
            if (nearbyPageType3 == nearbyPageType4) {
                List<String> listLJLJL = res.LJLJL();
                nearbyTripGuideManagerLIZ.LJI = listLJLJL;
                nearbyTripGuideManagerLIZ.LJFF = true;
                if (listLJLJL != null) {
                    nearbyTripGuideManagerLIZ.LJ().storeStringArray("dual_guide_city_code_list", (String[]) listLJLJL.toArray(new String[0]));
                } else {
                    nearbyTripGuideManagerLIZ.LJ().erase("dual_guide_city_code_list");
                }
                Boolean boolValueOf2 = Boolean.valueOf(res.LJLJJL().getRemoteStrategyDual());
                nearbyTripGuideManagerLIZ.LJIIIIZZ = boolValueOf2;
                nearbyTripGuideManagerLIZ.LJII = true;
                if (boolValueOf2 != null) {
                    boolValueOf2.booleanValue();
                    nearbyTripGuideManagerLIZ.LJ().storeBoolean("dual_guide_ab", boolValueOf2.booleanValue());
                } else {
                    nearbyTripGuideManagerLIZ.LJ().erase("dual_guide_ab");
                }
                Integer numLJJLJLI = res.LJJLJLI();
                nearbyTripGuideManagerLIZ.LJ = numLJJLJLI;
                nearbyTripGuideManagerLIZ.LIZLLL = true;
                if (numLJJLJLI != null) {
                    numLJJLJLI.intValue();
                    nearbyTripGuideManagerLIZ.LJ().storeInt("dual_mode_setting_for_guide", numLJJLJLI.intValue());
                } else {
                    nearbyTripGuideManagerLIZ.LJ().erase("dual_mode_setting_for_guide");
                }
                Integer numLJJLJLI2 = res.LJJLJLI();
                if (numLJJLJLI2 != null) {
                    int iIntValue2 = numLJJLJLI2.intValue();
                    NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ2 = NearbyFeedStyleKeva.LIZJ.LIZ(nearbyTripGuideManagerLIZ.LIZ, true);
                    if (nearbyFeedStyleKevaLIZ2 != null) {
                        if (iIntValue2 == 1 || iIntValue2 != 2) {
                            nearbyFeedStyle = NearbyFeedStyle.FULL;
                        } else {
                            nearbyFeedStyle = NearbyFeedStyle.DUAL;
                        }
                        nearbyFeedStyleKevaLIZ2.LIZJ(nearbyFeedStyle);
                    }
                }
                C972830bJW<NearbyFeedColdCacheManager> c972830bJW4 = NearbyFeedColdCacheManager.LJIIJJI;
                NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(nearbyTripGuideManagerLIZ.LIZ);
                if (nearbyFeedColdCacheManagerLIZ != null && (C777310UUk.LIZ || C777310UUk.LIZJ)) {
                    C972830bJW<NearbyFullFeedPrepareManager> c972830bJW5 = NearbyFullFeedPrepareManager.LIZJ;
                    NearbyPageType pageType = nearbyFeedColdCacheManagerLIZ.LIZ;
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    NearbyFullFeedPrepareManager nearbyFullFeedPrepareManagerLIZ = NearbyFullFeedPrepareManager.LIZJ.LIZ(pageType, true);
                    if (nearbyFullFeedPrepareManagerLIZ != null) {
                        nearbyFullFeedPrepareManagerLIZ.LIZ();
                    }
                    if (nearbyFeedColdCacheManagerLIZ.LIZ == nearbyPageType4) {
                        nearbyFeedColdCacheManagerLIZ.LJFF();
                    }
                }
            }
        }
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = NearbyTabPopupMenuManager.LJIJI.LIZ(this.LIZ, true);
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LIZ == NearbyPageType.TAB_NEARBY) {
            Integer numValueOf = Integer.valueOf(res.LJLJJL().getNearbyFeedDualSwitch());
            nearbyTabPopupMenuManagerLIZ.LJIIIIZZ = numValueOf;
            nearbyTabPopupMenuManagerLIZ.LJII = true;
            if (numValueOf != null) {
                numValueOf.intValue();
                nearbyTabPopupMenuManagerLIZ.LIZJ().storeInt("dual_opt_ab", numValueOf.intValue());
            } else {
                nearbyTabPopupMenuManagerLIZ.LIZJ().erase("dual_opt_ab");
            }
            Integer numValueOf2 = Integer.valueOf(res.LJLJJL().getTabIconStyle());
            nearbyTabPopupMenuManagerLIZ.LJIIJ = numValueOf2;
            nearbyTabPopupMenuManagerLIZ.LJIIIZ = true;
            if (numValueOf2 != null) {
                numValueOf2.intValue();
                nearbyTabPopupMenuManagerLIZ.LIZJ().storeInt("tab_icon_style", numValueOf2.intValue());
            } else {
                nearbyTabPopupMenuManagerLIZ.LIZJ().erase("tab_icon_style");
            }
            Integer numValueOf3 = Integer.valueOf(res.LJLJJL().getDisableVideoAutoPlay());
            nearbyTabPopupMenuManagerLIZ.LJIIL = numValueOf3;
            nearbyTabPopupMenuManagerLIZ.LJIIJJI = true;
            if (numValueOf3 != null) {
                numValueOf3.intValue();
                nearbyTabPopupMenuManagerLIZ.LIZJ().storeInt("disable_video_auto_play", numValueOf3.intValue());
            } else {
                nearbyTabPopupMenuManagerLIZ.LIZJ().erase("disable_video_auto_play");
            }
            Integer numValueOf4 = Integer.valueOf(res.LJLJJL().getDualCardStyle());
            nearbyTabPopupMenuManagerLIZ.LJIILJJIL = numValueOf4;
            nearbyTabPopupMenuManagerLIZ.LJIILIIL = true;
            if (numValueOf4 != null) {
                numValueOf4.intValue();
                nearbyTabPopupMenuManagerLIZ.LIZJ().storeInt("dual_card_style", numValueOf4.intValue());
            } else {
                nearbyTabPopupMenuManagerLIZ.LIZJ().erase("dual_card_style");
            }
            Boolean boolValueOf3 = Boolean.valueOf(res.LJLJJL().getDualDislikeSwitch());
            nearbyTabPopupMenuManagerLIZ.LJIILLIIL = boolValueOf3;
            nearbyTabPopupMenuManagerLIZ.LJIILL = true;
            if (boolValueOf3 != null) {
                boolValueOf3.booleanValue();
                nearbyTabPopupMenuManagerLIZ.LIZJ().storeBoolean("dual_dislike_switch", boolValueOf3.booleanValue());
            } else {
                nearbyTabPopupMenuManagerLIZ.LIZJ().erase("dual_dislike_switch");
            }
            Integer numLJZI = res.LJZI();
            nearbyTabPopupMenuManagerLIZ.LJIJ = numLJZI;
            nearbyTabPopupMenuManagerLIZ.LJIIZILJ = true;
            if (numLJZI != null) {
                numLJZI.intValue();
                nearbyTabPopupMenuManagerLIZ.LIZJ().storeInt("nearby_is_oversea", numLJZI.intValue());
            } else {
                nearbyTabPopupMenuManagerLIZ.LIZJ().erase("nearby_is_oversea");
            }
        }
        NearbyC2DiamondImageManager nearbyC2DiamondImageManagerLIZ = NearbyC2DiamondImageManager.LIZJ.LIZ(this.LIZ, true);
        if (nearbyC2DiamondImageManagerLIZ != null) {
            try {
                if (nearbyC2DiamondImageManagerLIZ.LIZ == NearbyPageType.TAB_GROUP_BUY && ABManager.getInstance().getBooleanValue(true, "nearby_diamond_preload_icon", 31744, false)) {
                    String strLJLJLJ = res.LJLJLJ();
                    if ((strLJLJLJ != null || (strLJLJLJ = res.LJLILLLLZI()) != null) && strLJLJLJ.length() > 0) {
                        nearbyC2DiamondImageManagerLIZ.LIZIZ = (C2003107mE) GsonHolder.LIZIZ().getGson().fromJson(strLJLJLJ, C2003107mE.class);
                    }
                    if (ABManager.getInstance().getBooleanValue(true, "nearby_diamond_preload_icon", 31744, false)) {
                        Task.delay(ABManager.getInstance().getLongValue(true, "nearby_diamond_preload_icon_delay_time", 31744, 0L)).continueWith(new AContinuationS671S0100000_23(nearbyC2DiamondImageManagerLIZ, 1), Task.BACKGROUND_EXECUTOR);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.pre1.nea155", "doofenres", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C974340bLx c974340bLx = C974340bLx.LIZ;
        if (NearbyC2LynxPreloadExp.LIZIZ()) {
            C974340bLx.LJII = true;
            if (C974340bLx.LJII && C974340bLx.LJIIIIZZ) {
                ThreadPoolHelper.getScheduledExecutor().schedule(RunnableC974400bM3.a, ((Number) NearbyC2LynxPreloadDelayExp.LIZ.getValue()).longValue(), TimeUnit.SECONDS);
                return;
            }
            return;
        }
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        NearbyC2LynxCardPreloadManager.LJIIZILJ = true;
        if (!NearbyC2LynxCardPreloadManager.LJIIZILJ || !NearbyC2LynxCardPreloadManager.LJIJ) {
            return;
        }
        ThreadPoolHelper.getScheduledExecutor().schedule(RunnableC975000bN1.a, ((Number) NearbyC2LynxPreloadDelayExp.LIZ.getValue()).longValue(), TimeUnit.SECONDS);
    }
}
