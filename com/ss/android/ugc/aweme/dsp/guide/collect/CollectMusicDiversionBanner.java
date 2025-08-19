package com.ss.android.ugc.aweme.dsp.guide.collect;

import X.C0XNL;
import X.C1033520ctP;
import X.C2191851Ajc;
import X.C2194691AoC;
import X.C2199171AvQ;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.guide.collect.ICollectMusicDiversionBanner;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerExportService;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CollectMusicDiversionBanner implements ICollectMusicDiversionBanner {
    public View LIZ;
    public View LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    @Override // com.ss.android.ugc.aweme.guide.collect.ICollectMusicDiversionBanner
    public final void notifyVisible(int i, Function1<? super Integer, Unit> function1) {
        View view;
        View view2 = this.LIZ;
        if ((view2 == null || i != view2.getVisibility()) && (view = this.LIZ) != null) {
            view.setVisibility(i);
        }
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.ICollectMusicDiversionBanner
    public final void logCollectMusicDiversionBannerShow(String str, CollectDiversionReportData collectDiversionReportData, CollectDiversion diversionData) {
        Long totalCollectMusicCount;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(diversionData, "diversionData");
        User curUser = AccountService.LIZLLL().userService().getCurUser();
        if (collectDiversionReportData != null) {
            totalCollectMusicCount = collectDiversionReportData.getTotalCollectMusicCount();
        } else {
            totalCollectMusicCount = null;
        }
        if (this.LIZJ) {
            str2 = "collection_tab";
        } else {
            str2 = "collection_list";
        }
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        if (curUser != null && curUser.getVerificationType() == 2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        if (this.LIZJ) {
            str4 = "800";
        } else {
            str4 = "700";
        }
        C2194691AoC.LIZJ(str, str2, curUserId, "3", str3, totalCollectMusicCount, str4, diversionData);
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.ICollectMusicDiversionBanner
    public final void bindData(boolean z, final String str, final CollectDiversionReportData collectDiversionReportData, final CollectDiversion diversionData) {
        C1033520ctP c1033520ctP;
        IMusicDiversionBannerView iMusicDiversionBannerView;
        Intrinsics.checkNotNullParameter(diversionData, "diversionData");
        View view = this.LIZ;
        if (view != null) {
            C2191851Ajc c2191851AjcLIZIZ = DspMusicSettings.LJIIJ().LIZIZ();
            final boolean zLIZ = MusicDiversionService.LJ().LIZ(diversionData);
            if (this.LIZJ) {
                c1033520ctP = new C1033520ctP(c2191851AjcLIZIZ.LJII(), GuideUseLunaUtils.LJIJJ(c2191851AjcLIZIZ.LJIIIZ(), diversionData.getDiversionCountStr(), view.getResources().getString(R.string.__res_0x7f113840)), 4);
            } else if (z) {
                c1033520ctP = new C1033520ctP(c2191851AjcLIZIZ.LIZ(), c2191851AjcLIZIZ.LIZIZ(), c2191851AjcLIZIZ.LIZJ());
            } else {
                c1033520ctP = new C1033520ctP(c2191851AjcLIZIZ.LIZ(), GuideUseLunaUtils.LJIJJ(c2191851AjcLIZIZ.LJ(), diversionData.getDiversionCountStr(), null), c2191851AjcLIZIZ.LJFF());
            }
            KeyEvent.Callback callback = this.LIZIZ;
            if ((callback instanceof IMusicDiversionBannerView) && (iMusicDiversionBannerView = (IMusicDiversionBannerView) callback) != null) {
                iMusicDiversionBannerView.bindData(diversionData, c1033520ctP);
                iMusicDiversionBannerView.bindDiversionClick(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.dsp.guide.collect.CollectMusicDiversionBanner$bindData$1$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, CollectMusicDiversionBanner$bindData$1$1$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(CollectMusicDiversionBanner$bindData$1$1$1 collectMusicDiversionBanner$bindData$1$1$1, View view2) {
                        IMusicDiversionBannerExportService iMusicDiversionBannerExportServiceLIZIZ;
                        Context context;
                        String str2;
                        Long totalCollectMusicCount;
                        String str3;
                        collectMusicDiversionBanner$bindData$1$1$1.getClass();
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDiversionBannerExportService.class, false);
                        if (serviceFromMap != null) {
                            iMusicDiversionBannerExportServiceLIZIZ = (IMusicDiversionBannerExportService) serviceFromMap;
                        } else {
                            iMusicDiversionBannerExportServiceLIZIZ = MusicDiversionBannerExportService.LIZIZ();
                        }
                        View view3 = collectMusicDiversionBanner$bindData$1$1$1.a.LIZ;
                        String simpleName = null;
                        if (view3 != null) {
                            context = view3.getContext();
                        } else {
                            context = null;
                        }
                        String str4 = str;
                        if (collectMusicDiversionBanner$bindData$1$1$1.a.LIZJ) {
                            str2 = "collection_tab";
                        } else {
                            str2 = "collection_list";
                        }
                        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        CollectDiversionReportData collectDiversionReportData2 = collectDiversionReportData;
                        if (collectDiversionReportData2 != null) {
                            totalCollectMusicCount = collectDiversionReportData2.getTotalCollectMusicCount();
                        } else {
                            totalCollectMusicCount = null;
                        }
                        boolean z2 = zLIZ;
                        CollectDiversion collectDiversion = diversionData;
                        GuideUseLunaDialogScene.Companion.getClass();
                        GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.PROFILE_COLLECT;
                        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.PROFILE_COLLECT);
                        if (collectMusicDiversionBanner$bindData$1$1$1.a.LIZJ) {
                            str3 = "800";
                        } else {
                            str3 = "700";
                        }
                        iMusicDiversionBannerExportServiceLIZIZ.LIZ(context, str4, str2, curUserId, totalCollectMusicCount, null, null, z2, collectDiversion, guideUseLunaDialogScene, guideUseLunaSceneLIZ, str3, new View.OnClickListener() { // from class: X.04gH
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                ViewEventTracker.onViewClick(view4);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view4);
                                } else {
                                    OperateMonitor.onClick(view4, ViewOnClickListenerC1201804gH.class.getName());
                                    LIZ(this, view4);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1201804gH viewOnClickListenerC1201804gH, View view4) {
                                String simpleName2;
                                viewOnClickListenerC1201804gH.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1201804gH.toString());
                                        sb.append(',');
                                        if (view4 == null) {
                                            simpleName2 = null;
                                        } else {
                                            simpleName2 = view4.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName2);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.col.CollectMusicDiversionBanner$bindData$1$1$1$1", "com_ss_android_ugc_aweme_dsp_guide_collect_CollectMusicDiversionBanner$bindData$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }, new View.OnClickListener() { // from class: X.04gI
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                ViewEventTracker.onViewClick(view4);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view4);
                                } else {
                                    OperateMonitor.onClick(view4, ViewOnClickListenerC1201904gI.class.getName());
                                    LIZ(this, view4);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1201904gI viewOnClickListenerC1201904gI, View view4) {
                                String simpleName2;
                                viewOnClickListenerC1201904gI.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1201904gI.toString());
                                        sb.append(',');
                                        if (view4 == null) {
                                            simpleName2 = null;
                                        } else {
                                            simpleName2 = view4.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName2);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.col.CollectMusicDiversionBanner$bindData$1$1$1$2", "com_ss_android_ugc_aweme_dsp_guide_collect_CollectMusicDiversionBanner$bindData$1$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }, new View.OnClickListener() { // from class: X.04gJ
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                ViewEventTracker.onViewClick(view4);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view4);
                                } else {
                                    OperateMonitor.onClick(view4, ViewOnClickListenerC1202004gJ.class.getName());
                                    LIZ(this, view4);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1202004gJ viewOnClickListenerC1202004gJ, View view4) {
                                String simpleName2;
                                viewOnClickListenerC1202004gJ.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1202004gJ.toString());
                                        sb.append(',');
                                        if (view4 == null) {
                                            simpleName2 = null;
                                        } else {
                                            simpleName2 = view4.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName2);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.col.CollectMusicDiversionBanner$bindData$1$1$1$3", "com_ss_android_ugc_aweme_dsp_guide_collect_CollectMusicDiversionBanner$bindData$1$1$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }, AFLambdaS397S0000000_39.get$arr$(205));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(collectMusicDiversionBanner$bindData$1$1$1.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.col.CollectMusicDiversionBanner$bindData$1$1$1", "com_ss_android_ugc_aweme_dsp_guide_collect_CollectMusicDiversionBanner$bindData$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
