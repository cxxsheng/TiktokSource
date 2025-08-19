package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business;

import X.C1090580eNR;
import X.C1090590eNS;
import X.C1090680eNb;
import X.C1091000eO7;
import X.C1190020gxp;
import X.C2199921Awd;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwPositionConfig;
import com.ss.android.ugc.aweme.feed.bottombar.provider.VideoDeconstructSearchExtra;
import com.ss.android.ugc.aweme.feed.bottombar.provider.VideoSearchBarType;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelModuleConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAddWatchLaterModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAutoPlayModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCastIconModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCleanModeSettingModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateGroupShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDislikeVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDouPlusModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPKeepBGPlayModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPListenAwemeModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPMultiDeviceResumeModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPResolutionChangeModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LongPressPanelPIPModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceLPPPositionExperiment;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressEnableExperiment;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressRankExperiment;
import com.ss.android.ugc.aweme.feed.subtitle.LPPSubtitleModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLPPIconIndexNewExperiment;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelFeedbackControlModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelFeedbackControlModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:342:0x082f, code lost:
    
        r6.add(r11, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0841, code lost:
    
        r6.add(r10, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0a95, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x033e  */
    /* JADX WARN: Type inference failed for: r0v287, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule> LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 2712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelFeedbackControlModule.LJJIJLIJ():java.util.List");
    }

    public final BottomBarInfo LJJLIIIJ() {
        List<BottomBarInfo> list;
        Aweme aweme = LJIL().getAweme();
        if (aweme != null && (list = aweme.commonBarInfo) != null) {
            for (BottomBarInfo bottomBarInfo : list) {
                if (Intrinsics.areEqual(bottomBarInfo.id, "video_deconstruct_search")) {
                    return bottomBarInfo;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean LJJLIIIJILLIZJL() {
        Integer numValueOf;
        BottomBarInfo bottomBarInfoLJJLIIIJ = LJJLIIIJ();
        if (bottomBarInfoLJJLIIIJ != null) {
            C1091000eO7 c1091000eO7 = VideoSearchBarType.Companion;
            VideoDeconstructSearchExtra videoDeconstructSearchExtraLJ = C1190020gxp.LJ(bottomBarInfoLJJLIIIJ);
            if (videoDeconstructSearchExtraLJ != null) {
                numValueOf = Integer.valueOf(videoDeconstructSearchExtraLJ.getEntryType());
            } else {
                numValueOf = null;
            }
            c1091000eO7.getClass();
            if (C1091000eO7.LIZ(numValueOf) != VideoSearchBarType.FEED_BOTTOM_BAR) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJJJJL(List list) {
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() instanceof LPPAutoPlayModule) {
                if (i >= 0) {
                    arrayList.add(0, arrayList.remove(i));
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty() && ((aweme = params.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isSimilarAdShowing())) {
            return 0;
        }
        return 8;
    }

    public static void LJJJJZI(List list) {
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof LPPResolutionChangeModule) {
                if (i2 >= 0) {
                    String name = LPPControlSpeedModule.class.getName();
                    Object objRemove = arrayList.remove(i2);
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it2.next().getClass().getName(), name)) {
                            if (i != -1) {
                                arrayList.add(i + 1, objRemove);
                                return;
                            }
                        } else {
                            i++;
                        }
                    }
                    arrayList.add(i2, objRemove);
                    return;
                }
                return;
            }
            i2++;
        }
    }

    public static void LJJLI(List list) {
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof LPPSubtitleModule) {
                if (i2 >= 0) {
                    Object objRemove = arrayList.remove(i2);
                    String name = LPPAddWatchLaterModule.class.getName();
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it2.next().getClass().getName(), name)) {
                            if (i != -1) {
                                arrayList.add(i + 1, objRemove);
                                return;
                            }
                        } else {
                            i++;
                        }
                    }
                    arrayList.add(i2, objRemove);
                    return;
                }
                return;
            }
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        r2 = com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule.class.getName();
        r1 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r1.hasNext() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1.next().getClass().getName(), r2) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        r7 = r7 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIIJ(java.util.List r8) {
        /*
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.util.Iterator r1 = r8.iterator()
            r7 = 0
            r5 = 0
        L8:
            boolean r0 = r1.hasNext()
            r4 = -1
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule
            if (r0 == 0) goto L73
            if (r5 < 0) goto L7a
            java.lang.Object r3 = r8.remove(r5)
            java.lang.Class<com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSettingModule> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSettingModule.class
            java.lang.String r6 = r0.getName()
            java.util.Iterator r2 = r8.iterator()
            r1 = 0
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r2.next()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L70
            if (r1 != r4) goto L65
        L42:
            java.lang.Class<com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule.class
            java.lang.String r2 = r0.getName()
            java.util.Iterator r1 = r8.iterator()
        L4c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r1.next()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L6d
            r1 = r7
        L65:
            if (r1 == r4) goto L76
            int r0 = r1 + 1
            r8.add(r0, r3)
            return
        L6d:
            int r7 = r7 + 1
            goto L4c
        L70:
            int r1 = r1 + 1
            goto L28
        L73:
            int r5 = r5 + 1
            goto L8
        L76:
            r8.add(r5, r3)
            return
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelFeedbackControlModule.LJJLIIIIJ(java.util.List):void");
    }

    public final void LJJJJI(List<LongPressPanelAbsModule> list) {
        String name;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof LPPBgPlaySettingsModule) {
                if (i2 >= 0) {
                    if (BgAudioPlayOptConfig.LIZ()) {
                        name = LPPFeedShareModule.class.getName();
                    } else {
                        name = LPPCleanModeSettingModule.class.getName();
                    }
                    Object objRemove = arrayList.remove(i2);
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it2.next().getClass().getName(), name)) {
                            if (i != -1) {
                                arrayList.add(i + 1, objRemove);
                                return;
                            }
                        } else {
                            i++;
                        }
                    }
                    arrayList.add(i2, objRemove);
                    return;
                }
                return;
            }
            i2++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static void LJJIL(List list) {
        List<String> listLIZIZ;
        String str;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((LongPressPanelAbsModule) it.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_ADD_CACHE_VIDEO) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() != -1 && 1 != 0) {
            int iIntValue = numValueOf.intValue();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (((LongPressPanelAbsModule) it2.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_SEARCH_VIDEO_SNAPSHOT) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(i2);
                if (numValueOf2.intValue() == -1 || numValueOf2.intValue() + 1 == iIntValue) {
                    return;
                }
                Object objRemove = arrayList.remove(iIntValue);
                C1090590eNS c1090590eNSLIZ = LongPressPanelModuleConfig.LIZ();
                if (c1090590eNSLIZ != null && (listLIZIZ = c1090590eNSLIZ.LIZIZ()) != null) {
                    for (int iIndexOf = listLIZIZ.indexOf(LPPFeedbackAndControlSpace.PRIORITY_SEARCH_VIDEO_SNAPSHOT.getToken()); -1 < iIndexOf; iIndexOf--) {
                        if (listLIZIZ != null) {
                            str = listLIZIZ.get(iIndexOf);
                        } else {
                            str = null;
                        }
                        Iterator it3 = arrayList.iterator();
                        int i3 = 0;
                        while (true) {
                            if (it3.hasNext()) {
                                if (Intrinsics.areEqual(C1090580eNR.LIZIZ(((LongPressPanelAbsModule) it3.next()).LJJ()), str)) {
                                    break;
                                } else {
                                    i3++;
                                }
                            } else {
                                i3 = -1;
                                break;
                            }
                        }
                        Integer numValueOf3 = Integer.valueOf(i3);
                        if (numValueOf3.intValue() != -1) {
                            arrayList.add(numValueOf3.intValue() + 1, objRemove);
                            return;
                        }
                    }
                }
                arrayList.add(iIntValue, objRemove);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJLI(java.util.List r8) {
        /*
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.util.Iterator r2 = r8.iterator()
            r5 = 0
            r1 = 0
        L8:
            boolean r0 = r2.hasNext()
            r7 = -1
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPLLMRecommendModule
            if (r0 != 0) goto L1b
            int r1 = r1 + 1
            goto L8
        L1a:
            r1 = -1
        L1b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r0 = r1.intValue()
            r2 = 1
            if (r0 < 0) goto L64
            r0 = 1
            r6 = 0
            if (r0 == 0) goto L64
            int r4 = r1.intValue()
            java.lang.Object r3 = r8.remove(r4)
            X.1Cfg r0 = com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveRecommendSetting.LIZ()
            int r1 = r0.LJIIJJI()
            if (r1 == r2) goto Laf
            r0 = 2
            if (r1 == r0) goto L89
            r0 = 3
            if (r1 == r0) goto L65
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
        L46:
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r0 = r8.size()
            r1.<init>(r5, r0)
            if (r2 == 0) goto L61
            int r0 = r2.intValue()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L61
            if (r2 == 0) goto L61
            int r4 = r2.intValue()
        L61:
            r8.add(r4, r3)
        L64:
            return
        L65:
            java.util.Iterator r2 = r8.iterator()
            r1 = 0
        L6a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r2.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateGroupShareModule
            if (r0 == 0) goto L86
            r7 = r1
        L79:
            int r0 = r7 + 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r0 = r2.intValue()
            if (r0 <= 0) goto Lad
            goto L46
        L86:
            int r1 = r1 + 1
            goto L6a
        L89:
            java.util.Iterator r2 = r8.iterator()
            r1 = 0
        L8e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r2.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule
            if (r0 == 0) goto Laa
            r7 = r1
        L9d:
            int r0 = r7 + 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r0 = r2.intValue()
            if (r0 <= 0) goto Lad
            goto L46
        Laa:
            int r1 = r1 + 1
            goto L8e
        Lad:
            r2 = r6
            goto L46
        Laf:
            java.util.Iterator r2 = r8.iterator()
            r1 = 0
        Lb4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r2.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDislikeVideoModule
            if (r0 == 0) goto Lc9
            r7 = r1
        Lc3:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            goto L46
        Lc9:
            int r1 = r1 + 1
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelFeedbackControlModule.LJJJJLI(java.util.List):void");
    }

    public static void LJJJZ(List list) {
        String name;
        QUIModule lPPSearchVideoModule = SearchEntranceService.INSTANCE.getLPPSearchVideoModule();
        Intrinsics.checkNotNull(lPPSearchVideoModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
        LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) lPPSearchVideoModule;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((LongPressPanelAbsModule) it.next()).LJJ(), longPressPanelAbsModule.LJJ())) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        if (((Boolean) VisionSearchVideoLongpressEnableExperiment.LIZ.getValue()).booleanValue() && i2 != -1) {
            Object objRemove = arrayList.remove(i2);
            int iIntValue = ((Number) VisionSearchVideoLongpressRankExperiment.LIZ.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            name = LPPControlSpeedModule.class.getName();
                        } else {
                            name = LPPCastIconModule.class.getName();
                        }
                    } else {
                        name = LPPCleanModeSettingModule.class.getName();
                    }
                } else {
                    name = LPPAddWatchLaterModule.class.getName();
                }
            } else {
                name = LPPControlSpeedModule.class.getName();
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getClass().getName(), name)) {
                    if (i != -1) {
                        arrayList.add(i + 1, objRemove);
                        return;
                    }
                } else {
                    i++;
                }
            }
            arrayList.add(i2, objRemove);
        }
    }

    public final void LJJIZ(List<LongPressPanelAbsModule> list) {
        List<String> listLIZIZ;
        String str;
        if (!C2199921Awd.LIZIZ.enable()) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((LongPressPanelAbsModule) it.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_ADD_WATCH_LATER) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() != -1 && 1 != 0) {
            int iIntValue = numValueOf.intValue();
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (((LongPressPanelAbsModule) it2.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_CLEAN_MODE) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf2 = Integer.valueOf(i2);
            if (numValueOf2.intValue() == -1 || numValueOf2.intValue() + 1 == iIntValue) {
                return;
            }
            Object objRemove = arrayList.remove(iIntValue);
            C1090590eNS c1090590eNSLIZ = LongPressPanelModuleConfig.LIZ();
            if (c1090590eNSLIZ != null && (listLIZIZ = c1090590eNSLIZ.LIZIZ()) != null) {
                for (int iIndexOf = listLIZIZ.indexOf(LPPFeedbackAndControlSpace.PRIORITY_CLEAN_MODE.getToken()); -1 < iIndexOf; iIndexOf--) {
                    if (listLIZIZ != null) {
                        str = listLIZIZ.get(iIndexOf);
                    } else {
                        str = null;
                    }
                    Iterator it3 = arrayList.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it3.hasNext()) {
                            if (Intrinsics.areEqual(C1090580eNR.LIZIZ(((LongPressPanelAbsModule) it3.next()).LJJ()), str)) {
                                break;
                            } else {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    Integer numValueOf3 = Integer.valueOf(i3);
                    if (numValueOf3.intValue() != -1) {
                        arrayList.add(numValueOf3.intValue() + 1, objRemove);
                        return;
                    }
                }
            }
            arrayList.add(iIntValue, objRemove);
        }
    }

    public final void LJJJJIZL(List<LongPressPanelAbsModule> list) {
        Aweme aweme;
        String name;
        ICastService companion = ICastService.LIZ.getInstance();
        VideoItemParams videoItemParamsLJII = LJIL().LJII();
        if (videoItemParamsLJII != null) {
            aweme = videoItemParamsLJII.getAweme();
        } else {
            aweme = null;
        }
        int i = 0;
        if (!companion.LJIIJ(aweme, LJIL().b, false)) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next() instanceof LPPCastIconModule) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        Lazy lazy = CastLPPIconIndexNewExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() != -1 && i2 != -1) {
            Object objRemove = arrayList.remove(i2);
            int iIntValue = ((Number) lazy.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            name = LPPControlSpeedModule.class.getName();
                        } else {
                            name = LPPCleanModeSettingModule.class.getName();
                        }
                    } else {
                        name = LPPFeedShareModule.class.getName();
                    }
                } else {
                    name = LPPDouPlusModule.class.getName();
                }
            } else {
                name = LPPControlSpeedModule.class.getName();
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getClass().getName(), name)) {
                    if (i != -1) {
                        arrayList.add(i + 1, objRemove);
                        return;
                    }
                } else {
                    i++;
                }
            }
            arrayList.add(i2, objRemove);
        }
    }

    public final void LJJJJZ(List<LongPressPanelAbsModule> list) {
        Aweme aweme;
        Integer num;
        int i;
        if (((Boolean) MultiDeviceLPPPositionExperiment.LIZ.getValue()).booleanValue() && (aweme = LJIL().getAweme()) != null && (num = aweme.duration) != null && num.intValue() >= 60000) {
            QUIModule lPPSearchVideoModule = SearchEntranceService.INSTANCE.getLPPSearchVideoModule();
            Intrinsics.checkNotNull(lPPSearchVideoModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
            LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) lPPSearchVideoModule;
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                i = -1;
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((LongPressPanelAbsModule) it.next()).LJJ(), longPressPanelAbsModule.LJJ())) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Iterator it2 = arrayList.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((LongPressPanelAbsModule) it2.next()).LJJ() == LPPMultiDeviceResumeModule.h.getValue()) {
                    i = i3;
                    break;
                }
                i3++;
            }
            if (i2 >= 0 && i >= 0) {
                Collections.swap(list, i2, i);
            }
        }
    }

    public final void LJJJLL(List<LongPressPanelAbsModule> list) {
        String string;
        int i;
        if (LJIL().LJIIIIZZ()) {
            Bundle extras = LJIL().getExtras();
            String string2 = null;
            if (extras != null) {
                string = extras.getString("search_tab_name");
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, UGCMonitor.TYPE_VIDEO)) {
                Bundle extras2 = LJIL().getExtras();
                if (extras2 != null) {
                    string2 = extras2.getString("search_tab_name");
                }
                if (!Intrinsics.areEqual(string2, "general_search")) {
                    return;
                }
            }
            QUIModule lPPSearchPictureModule = SearchEntranceService.INSTANCE.getLPPSearchPictureModule();
            Intrinsics.checkNotNull(lPPSearchPictureModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
            LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) lPPSearchPictureModule;
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                i = -1;
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((LongPressPanelAbsModule) it.next()).LJJ(), longPressPanelAbsModule.LJJ())) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() >= 0) {
                Object objRemove = arrayList.remove(numValueOf.intValue());
                Iterator it2 = arrayList.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (it2.next() instanceof LPPDislikeVideoModule) {
                        i = i3;
                        break;
                    }
                    i3++;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                if (numValueOf2.intValue() >= 0) {
                    arrayList.add(numValueOf2.intValue() + 1, objRemove);
                }
            }
        }
    }

    public final void LJJJLZIJ(List<LongPressPanelAbsModule> list) {
        String string;
        int i;
        if (LJIL().LJIIIIZZ()) {
            Bundle extras = LJIL().getExtras();
            String string2 = null;
            if (extras != null) {
                string = extras.getString("search_tab_name");
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, UGCMonitor.TYPE_VIDEO)) {
                Bundle extras2 = LJIL().getExtras();
                if (extras2 != null) {
                    string2 = extras2.getString("search_tab_name");
                }
                if (!Intrinsics.areEqual(string2, "general_search")) {
                    return;
                }
            }
            QUIModule lPPSearchVideoModule = SearchEntranceService.INSTANCE.getLPPSearchVideoModule();
            Intrinsics.checkNotNull(lPPSearchVideoModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
            LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) lPPSearchVideoModule;
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                i = -1;
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((LongPressPanelAbsModule) it.next()).LJJ(), longPressPanelAbsModule.LJJ())) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() >= 0) {
                Object objRemove = arrayList.remove(numValueOf.intValue());
                Iterator it2 = arrayList.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (it2.next() instanceof LPPDislikeVideoModule) {
                        i = i3;
                        break;
                    }
                    i3++;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                if (numValueOf2.intValue() >= 0) {
                    arrayList.add(numValueOf2.intValue() + 1, objRemove);
                }
            }
        }
    }

    public static void LJJJJLL(List list) {
        int i;
        boolean z;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (it.hasNext()) {
                if (it.next() instanceof LPPCreateGroupShareModule) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int iIntValue = numValueOf.intValue();
            Iterator it2 = arrayList.iterator();
            int i3 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next() instanceof LPPListenAwemeModule) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            Integer numValueOf2 = Integer.valueOf(i3);
            if (numValueOf2.intValue() >= 0) {
                int iIntValue2 = numValueOf2.intValue();
                Object objRemove = arrayList.remove(iIntValue2);
                if (iIntValue2 < iIntValue) {
                    iIntValue--;
                }
                arrayList.add(iIntValue, objRemove);
            }
        }
        Iterator it3 = arrayList.iterator();
        int i4 = 0;
        while (true) {
            if (it3.hasNext()) {
                if (it3.next() instanceof LPPListenAwemeModule) {
                    break;
                } else {
                    i4++;
                }
            } else {
                i4 = -1;
                break;
            }
        }
        Integer numValueOf3 = Integer.valueOf(i4);
        if (numValueOf3.intValue() >= 0) {
            int iIntValue3 = numValueOf3.intValue();
            Iterator it4 = arrayList.iterator();
            int i5 = 0;
            while (true) {
                if (it4.hasNext()) {
                    if (it4.next() instanceof LPPCleanModeSettingModule) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    i5 = -1;
                    break;
                }
            }
            Integer numValueOf4 = Integer.valueOf(i5);
            if (numValueOf4.intValue() >= 0) {
                int iIntValue4 = numValueOf4.intValue();
                Object objRemove2 = arrayList.remove(iIntValue4);
                if (iIntValue4 < iIntValue3) {
                    iIntValue3--;
                }
                arrayList.add(iIntValue3, objRemove2);
            }
        }
        Iterator it5 = arrayList.iterator();
        int i6 = 0;
        while (true) {
            if (it5.hasNext()) {
                if (it5.next() instanceof LPPKeepBGPlayModule) {
                    break;
                } else {
                    i6++;
                }
            } else {
                i6 = -1;
                break;
            }
        }
        Integer numValueOf5 = Integer.valueOf(i6);
        if (numValueOf5.intValue() >= 0) {
            int iIntValue5 = numValueOf5.intValue();
            Iterator it6 = arrayList.iterator();
            int i7 = 0;
            while (true) {
                if (it6.hasNext()) {
                    if (it6.next() instanceof LPPCastIconModule) {
                        break;
                    } else {
                        i7++;
                    }
                } else {
                    i7 = -1;
                    break;
                }
            }
            Integer numValueOf6 = Integer.valueOf(i7);
            if (numValueOf6.intValue() >= 0) {
                int iIntValue6 = numValueOf6.intValue();
                Object objRemove3 = arrayList.remove(iIntValue6);
                if (iIntValue6 < iIntValue5) {
                    iIntValue5--;
                }
                arrayList.add(iIntValue5, objRemove3);
            }
        }
        Iterator it7 = arrayList.iterator();
        int i8 = 0;
        while (true) {
            if (it7.hasNext()) {
                if (it7.next() instanceof LPPCastIconModule) {
                    break;
                } else {
                    i8++;
                }
            } else {
                i8 = -1;
                break;
            }
        }
        Integer numValueOf7 = Integer.valueOf(i8);
        if (numValueOf7.intValue() >= 0) {
            int iIntValue7 = numValueOf7.intValue();
            Iterator it8 = arrayList.iterator();
            int i9 = 0;
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                if (it8.next() instanceof LPPAddWatchLaterModule) {
                    i = i9;
                    break;
                }
                i9++;
            }
            Integer numValueOf8 = Integer.valueOf(i);
            if (numValueOf8.intValue() >= 0) {
                int iIntValue8 = numValueOf8.intValue();
                Object objRemove4 = arrayList.remove(iIntValue8);
                if (iIntValue8 < iIntValue7) {
                    iIntValue7--;
                }
                arrayList.add(iIntValue7, objRemove4);
            }
        }
    }

    public final void LJJJIL(List<LongPressPanelAbsModule> list) {
        if (!BgPIPPlayOptConfig.LIZ()) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof LongPressPanelPIPModule) {
                if (i2 >= 0) {
                    String name = LPPKeepBGPlayModule.class.getName();
                    Object objRemove = arrayList.remove(i2);
                    Iterator it2 = arrayList.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it2.next().getClass().getName(), name)) {
                            if (i3 != -1) {
                                if (i3 == -1) {
                                }
                            }
                        } else {
                            i3++;
                        }
                    }
                    if (!((Boolean) BgPlaySwPositionConfig.LIZ.getValue()).booleanValue()) {
                        Iterator it3 = arrayList.iterator();
                        int i4 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(it3.next().getClass().getName(), LPPCleanModeSettingModule.class.getName())) {
                                if (i4 != -1) {
                                    if (i4 != -1) {
                                        arrayList.add(i4 + 1, objRemove);
                                        return;
                                    } else {
                                        arrayList.add(i2, objRemove);
                                        return;
                                    }
                                }
                            } else {
                                i4++;
                            }
                        }
                        Iterator it4 = arrayList.iterator();
                        int i5 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(it4.next().getClass().getName(), LPPFeedShareModule.class.getName())) {
                                if (i5 != -1) {
                                    if (i5 != -1) {
                                        arrayList.add(i5 + 1, objRemove);
                                        return;
                                    } else {
                                        arrayList.add(i2, objRemove);
                                        return;
                                    }
                                }
                            } else {
                                i5++;
                            }
                        }
                    }
                    if (((Boolean) BgPlaySwPositionConfig.LIZJ.getValue()).booleanValue()) {
                        name = LPPCleanModeSettingModule.class.getName();
                    } else {
                        name = LPPFeedShareModule.class.getName();
                    }
                    Iterator it5 = arrayList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it5.next().getClass().getName(), name)) {
                            if (i != -1) {
                                arrayList.add(i + 1, objRemove);
                                return;
                            }
                        } else {
                            i++;
                        }
                    }
                    arrayList.add(i2, objRemove);
                    return;
                }
                return;
            }
            i2++;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelFeedbackControlModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL;
    }

    public static final void LJJJLIIL(List<LongPressPanelAbsModule> list, int i, LongPressPanelAbsModule longPressPanelAbsModule, String str) {
        List<String> listLIZIZ;
        C1090590eNS c1090590eNSLIZ = LongPressPanelModuleConfig.LIZ();
        if (c1090590eNSLIZ != null && (listLIZIZ = c1090590eNSLIZ.LIZIZ()) != null) {
            for (int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLIZIZ, str); -1 < iIndexOf; iIndexOf--) {
                Intrinsics.checkNotNull(listLIZIZ);
                String str2 = listLIZIZ.get(iIndexOf);
                ArrayList arrayList = (ArrayList) list;
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(C1090580eNR.LIZIZ(((LongPressPanelAbsModule) it.next()).LJJ()), str2)) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (numValueOf.intValue() != -1) {
                    arrayList.add(numValueOf.intValue() + 1, longPressPanelAbsModule);
                    return;
                }
            }
        }
        ((ArrayList) list).add(i, longPressPanelAbsModule);
    }
}
