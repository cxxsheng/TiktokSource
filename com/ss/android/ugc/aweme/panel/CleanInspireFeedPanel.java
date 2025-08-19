package com.ss.android.ugc.aweme.panel;

import X.AbstractBinderC21692719oI;
import X.C0LMC;
import X.C1024360ced;
import X.C1345200l07;
import X.C1345260l0D;
import X.C1345280l0F;
import X.C1345300l0H;
import X.C14HE;
import X.C1969307gm;
import X.C21629419e5;
import X.C500380Jd3;
import X.C515890K4y;
import X.C545980LMr;
import X.C871930Y2i;
import X.C920003bv;
import X.InterfaceC1345240l0B;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil;
import com.ss.android.ugc.aweme.familiar.inspire.InspireAweme;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.ReversionForwardFeedDetailPagerAdapter;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService;
import com.ss.android.ugc.aweme.ug.guide.SwipeUpGuideServiceImpl;
import com.ss.android.ugc.aweme.utils.FamiliarGlobalState;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class CleanInspireFeedPanel extends C0LMC implements View.OnClickListener {
    public View C2;
    public boolean G2;
    public boolean H2;
    public IBinder P2;
    public ActivityManager.AppTask T2;
    public InterfaceC1345240l0B k4;
    public ViewGroup n4;
    public int o4;
    public float p4;
    public final C1345200l07 V2 = new C515890K4y() { // from class: X.0l07
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Activity activity2;
            ActivityManager.RecentTaskInfo taskInfo;
            int i;
            ActivityManager.RecentTaskInfo taskInfo2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                int i2 = Build.VERSION.SDK_INT;
                CleanInspireFeedPanel cleanInspireFeedPanel = this.a;
                if (cleanInspireFeedPanel.P2 == null || cleanInspireFeedPanel.getActivity() == null) {
                    return;
                }
                Activity activity3 = this.a.getActivity();
                if ((activity3 != null && activity3.isFinishing()) || (activity2 = this.a.getActivity()) == null || activity2.getTaskId() < 0) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                    return;
                }
                CleanInspireFeedPanel cleanInspireFeedPanel2 = this.a;
                if (cleanInspireFeedPanel2.H2) {
                    return;
                }
                boolean zLLIIIL = AbstractBinderC21692719oI.LLJJ(cleanInspireFeedPanel2.P2).LLIIIL(activity.getTaskId());
                boolean zIsValid = AbstractBinderC21692719oI.LLJJ(this.a.P2).isValid();
                if (zLLIIIL || !zIsValid) {
                    if (i2 >= 29) {
                        ActivityManager.AppTask appTask = this.a.T2;
                        if (appTask != null && (taskInfo = appTask.getTaskInfo()) != null) {
                            i = taskInfo.taskId;
                        } else {
                            return;
                        }
                    } else {
                        ActivityManager.AppTask appTask2 = this.a.T2;
                        if (appTask2 != null && (taskInfo2 = appTask2.getTaskInfo()) != null) {
                            i = taskInfo2.id;
                        } else {
                            return;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf != null && numValueOf.intValue() >= 0) {
                        ActivityManager.AppTask appTask3 = this.a.T2;
                        if (appTask3 != null) {
                            appTask3.finishAndRemoveTask();
                        }
                        this.a.x();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.CleanInspireFeedPanel$releaseTask$1", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    };
    public final Lazy o3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 522));
    public final Lazy C3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 521));
    public final List<SmartImageView> G3 = new ArrayList();
    public final List<TextView> H3 = new ArrayList();
    public final List<TextView> P3 = new ArrayList();
    public final List<View> V3 = new ArrayList();
    public final Map<Integer, Integer> b4 = new LinkedHashMap();
    public final Lazy l4 = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(438));
    public final HashMap<Aweme, InspireAweme> m4 = new HashMap<>();

    @Override // X.C0LMC
    public final boolean LLLZIL() {
        return false;
    }

    @Override // X.C0LMC
    public final void g() {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onBottomTabClicked(C1969307gm c1969307gm) {
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC
    @Subscribe
    public void onSeekBarDragEvent(C545980LMr c545980LMr) {
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        x();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
        y();
    }

    public final View v() {
        return (View) this.o3.getValue();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onPause() {
        super.onPause();
        if (getActivity().isFinishing()) {
            x();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        ViewGroup.LayoutParams layoutParams;
        super.onAdapterFinish();
        if (v() != null) {
            View viewV = v();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (viewV != null) {
                layoutParams = viewV.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                View viewV2 = v();
                if (viewV2 != null) {
                    layoutParams2 = viewV2.getLayoutParams();
                }
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                int iDip2Px = C14HE.LJIJ;
                if (iDip2Px == 0) {
                    iDip2Px = (int) UIUtils.dip2Px(getContext(), 58.0f);
                }
                double d = iDip2Px;
                marginLayoutParams.height = (int) (0.64d * d);
                marginLayoutParams.bottomMargin = (int) (d * 0.23d);
                View viewV3 = v();
                if (viewV3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewV3, marginLayoutParams);
                }
            }
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        super.onResume();
        Keva keva = FamiliarFeedUtil.LIZIZ;
        if (!keva.getBoolean("SWIPE_UP_REFRESH_GUIDE", false)) {
            ISwipeUpGuideService iSwipeUpGuideServiceLJ = SwipeUpGuideServiceImpl.LJ();
            ViewGroup viewGroup = (ViewGroup) this.o;
            Intrinsics.checkNotNullExpressionValue(viewGroup, "getViewRoot(...)");
            VerticalViewPager verticalViewPager = this.mViewPager;
            String swipeUpStrengthenResource = this.swipeUpStrengthenResource;
            Intrinsics.checkNotNullExpressionValue(swipeUpStrengthenResource, "swipeUpStrengthenResource");
            C1345260l0D.LIZ.getClass();
            this.k4 = iSwipeUpGuideServiceLJ.LIZIZ(viewGroup, verticalViewPager, swipeUpStrengthenResource, false, TextUtils.equals(getEventType(), "homepage_hot"), 9, "上滑查看更多灵感", null);
            keva.storeBoolean("SWIPE_UP_REFRESH_GUIDE", true);
            C1345280l0F c1345280l0F = InterfaceC1345240l0B.J1;
            InterfaceC1345240l0B interfaceC1345240l0B = this.k4;
            c1345280l0F.getClass();
            if (interfaceC1345240l0B != null) {
                interfaceC1345240l0B.show();
            }
        }
    }

    public final void x() {
        if (this.H2) {
            return;
        }
        this.H2 = true;
        FamiliarFeedUtil.LJ().LJI();
        FamiliarGlobalState.LIZJ = false;
        getActivity().getApplication().unregisterActivityLifecycleCallbacks(this.V2);
        try {
            IBinder iBinder = this.P2;
            if (iBinder != null) {
                AbstractBinderC21692719oI.LLJJ(iBinder).LLILII();
                getActivity().overridePendingTransition(R.anim.slide_in_top, R.anim.slide_out_bottom);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.cle4", "maksur1relres2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void y() {
        Integer inspiration_category;
        String str;
        if (this.mCurrentPosition >= 1) {
            C1345280l0F c1345280l0F = InterfaceC1345240l0B.J1;
            InterfaceC1345240l0B interfaceC1345240l0B = this.k4;
            c1345280l0F.getClass();
            if (interfaceC1345240l0B != null) {
                interfaceC1345240l0B.dismiss();
            }
            this.k4 = null;
        }
        if (getCurrentAweme() != null) {
            HashMap<Aweme, InspireAweme> map = this.m4;
            Aweme currentAweme = getCurrentAweme();
            Intrinsics.checkNotNull(currentAweme);
            InspireAweme inspireAweme = map.get(currentAweme);
            if (inspireAweme != null && (inspiration_category = inspireAweme.getInspiration_category()) != null) {
                int iIntValue = inspiration_category.intValue();
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            if (iIntValue == 5) {
                                str = "拍同款影集";
                            } else {
                                return;
                            }
                        } else {
                            str = "拍同款音乐";
                        }
                    } else {
                        str = "拍同款道具";
                    }
                } else {
                    str = "拍同款话题";
                }
                View viewV = v();
                if (viewV != null) {
                    viewV.setVisibility(0);
                }
                TextView textView = (TextView) this.C3.getValue();
                if (textView != null) {
                    textView.setText(str);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            u(this, view);
        } else {
            OperateMonitor.onClick(view, CleanInspireFeedPanel.class.getName());
            u(this, view);
        }
    }

    public final View w(int i) {
        ViewGroup viewGroup = this.n4;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        this.C2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C1345300l0H.LIZ();
        }
        View view = this.C2;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i status) {
        View viewV;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = status.LIZJ;
        if (i != 3 && i != 10 && i != 5) {
            if ((i != 6 && i != 7) || this.G2) {
                return;
            }
            View viewV2 = v();
            if (viewV2 != null) {
                viewV2.setAnimation((Animation) this.l4.getValue());
                viewV2.getAnimation().reset();
                viewV2.startAnimation(viewV2.getAnimation());
                this.G2 = true;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            handleMsg(messageObtain);
            return;
        }
        if (!this.G2 || (viewV = v()) == null) {
            return;
        }
        Animation animation = viewV.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        this.G2 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r5.T2 = r3;
     */
    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil.LJ()
            r0.LJI()
            boolean r0 = com.ss.android.ugc.aweme.utils.FamiliarGlobalState.LIZJ
            if (r0 == 0) goto L18
            android.app.Activity r0 = r5.getActivity()
            if (r0 == 0) goto L17
            r0.finish()
        L17:
            return
        L18:
            com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil.LJ()
            r0.LJI()
            r0 = 1
            com.ss.android.ugc.aweme.utils.FamiliarGlobalState.LIZJ = r0
            android.app.ActivityManager$AppTask r0 = r5.T2     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L7f
            android.app.Activity r0 = r5.getActivity()     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L7f
            android.app.Activity r1 = r5.getActivity()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L6a
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L7f
            java.util.List r0 = r0.getAppTasks()     // Catch: java.lang.Throwable -> L6a
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L6a
        L42:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L7f
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Throwable -> L6a
            android.app.ActivityManager$AppTask r3 = (android.app.ActivityManager.AppTask) r3     // Catch: java.lang.Throwable -> L6a
            android.app.ActivityManager$RecentTaskInfo r2 = r3.getTaskInfo()     // Catch: java.lang.Throwable -> L6a
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L6a
            r0 = 29
            if (r1 >= r0) goto L67
            int r1 = r2.id     // Catch: java.lang.Throwable -> L6a
        L5a:
            android.app.Activity r0 = r5.getActivity()     // Catch: java.lang.Throwable -> L6a
            int r0 = r0.getTaskId()     // Catch: java.lang.Throwable -> L6a
            if (r1 != r0) goto L42
            r5.T2 = r3     // Catch: java.lang.Throwable -> L6a
            goto L7f
        L67:
            int r1 = r2.taskId     // Catch: java.lang.Throwable -> L6a
            goto L5a
        L6a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pa.cle4"
            java.lang.String r0 = "inpar4appta"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            android.app.Activity r0 = r5.getActivity()
            if (r0 == 0) goto L7f
            r0.finish()
        L7f:
            android.app.Activity r0 = r5.getActivity()
            if (r0 == 0) goto L9f
            android.app.Activity r0 = r5.getActivity()
            android.content.Intent r1 = r0.getIntent()
            if (r1 == 0) goto Lb1
            java.lang.String r0 = "gotoInspireFeedPage_binder"
            android.os.Bundle r1 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(r1, r0)
            if (r1 == 0) goto Lb1
            java.lang.String r0 = "ibinder"
            android.os.IBinder r0 = r1.getBinder(r0)
        L9d:
            r5.P2 = r0
        L9f:
            android.app.Activity r0 = r5.getActivity()
            if (r0 == 0) goto Lb0
            android.app.Application r1 = r0.getApplication()
            if (r1 == 0) goto Lb0
            X.0l07 r0 = r5.V2
            r1.registerActivityLifecycleCallbacks(r0)
        Lb0:
            return
        Lb1:
            r0 = 0
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel.onCreate(android.os.Bundle):void");
    }

    @Override // X.C0LMC
    public final void LLLF(View view) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Context context;
        float f;
        super.LLLF(view);
        if (getActivity() instanceof FragmentActivity) {
            CleanModeService cleanModeService = CleanModeService.INSTANCE;
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            String eventType = getEventType();
            CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "CleanInspire");
            cleanModeCommand.LIZLLL();
            cleanModeCommand.LIZ();
            cleanModeCommand.LIZJ();
            cleanModeService.toggleCleanMode((FragmentActivity) activity, eventType, cleanModeCommand);
        }
        if (view != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            ViewGroup viewGroup = (ViewGroup) view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0b32, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            this.n4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            ViewGroup viewGroup2 = null;
            if (v() != null) {
                View viewV = v();
                if (viewV != null) {
                    layoutParams = viewV.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    View viewV2 = v();
                    if (viewV2 != null) {
                        layoutParams2 = viewV2.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int i = C14HE.LJIIL;
                    C920003bv.LIZ.getClass();
                    if (C14HE.LJIILIIL) {
                        context = getContext();
                        f = 7.0f;
                    } else {
                        context = getContext();
                        f = 1.0f;
                    }
                    marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context, f);
                }
            }
            ((ArrayList) this.V3).clear();
            ((ArrayList) this.V3).add(w(R.id.l0e));
            ((ArrayList) this.V3).add(w(R.id.l0f));
            ((ArrayList) this.H3).clear();
            List<TextView> list = this.H3;
            ViewGroup viewGroup3 = this.n4;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
                viewGroup3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.l0k);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ((ArrayList) list).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            List<TextView> list2 = this.H3;
            ViewGroup viewGroup4 = this.n4;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
                viewGroup4 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.l0l);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ((ArrayList) list2).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ((ArrayList) this.P3).clear();
            List<TextView> list3 = this.P3;
            ViewGroup viewGroup5 = this.n4;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
                viewGroup5 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.l0g);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            ((ArrayList) list3).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            List<TextView> list4 = this.P3;
            ViewGroup viewGroup6 = this.n4;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
                viewGroup6 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.l0h);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            ((ArrayList) list4).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            ((ArrayList) this.G3).clear();
            List<SmartImageView> list5 = this.G3;
            ViewGroup viewGroup7 = this.n4;
            if (viewGroup7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
                viewGroup7 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.l0i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            ((ArrayList) list5).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            List<SmartImageView> list6 = this.G3;
            ViewGroup viewGroup8 = this.n4;
            if (viewGroup8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
                viewGroup8 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.l0j);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            ((ArrayList) list6).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            ViewGroup viewGroup9 = this.n4;
            if (viewGroup9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inspireRootView");
            } else {
                viewGroup2 = viewGroup9;
            }
            viewGroup.addView(viewGroup2);
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        this.mViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0l08
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.y();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                float f2;
                int i3;
                float f3;
                CleanInspireFeedPanel cleanInspireFeedPanel = this.a;
                cleanInspireFeedPanel.o4 = i;
                cleanInspireFeedPanel.p4 = f;
                int i4 = 1;
                float f4 = 1 - cleanInspireFeedPanel.p4;
                if (f4 >= 0.5f) {
                    f2 = (f4 - 0.5f) * 2;
                } else {
                    f2 = 0.0f;
                }
                Integer num = (Integer) ((LinkedHashMap) cleanInspireFeedPanel.b4).get(0);
                int i5 = cleanInspireFeedPanel.o4;
                if (num != null && num.intValue() == i5) {
                    ((View) ((ArrayList) cleanInspireFeedPanel.V3).get(0)).setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(1.0f, f2)));
                } else {
                    Integer num2 = (Integer) ((LinkedHashMap) cleanInspireFeedPanel.b4).get(1);
                    int i6 = cleanInspireFeedPanel.o4;
                    if (num2 != null && num2.intValue() == i6) {
                        ((View) ((ArrayList) cleanInspireFeedPanel.V3).get(1)).setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(1.0f, f2)));
                    } else {
                        Integer num3 = (Integer) ((LinkedHashMap) cleanInspireFeedPanel.b4).get(0);
                        int i7 = cleanInspireFeedPanel.o4 + 1;
                        if (num3 != null && num3.intValue() == i7) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        cleanInspireFeedPanel.z(cleanInspireFeedPanel.o4, i3);
                        ((View) ((ArrayList) cleanInspireFeedPanel.V3).get(i3)).setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(1.0f, f2)));
                    }
                }
                float f5 = cleanInspireFeedPanel.p4;
                if (f5 >= 0.5f) {
                    f3 = (f5 - 0.5f) * 2;
                } else {
                    f3 = 0.0f;
                }
                int i8 = cleanInspireFeedPanel.o4 + 1;
                Integer num4 = (Integer) ((LinkedHashMap) cleanInspireFeedPanel.b4).get(0);
                if (num4 != null && num4.intValue() == i8) {
                    ((View) ((ArrayList) cleanInspireFeedPanel.V3).get(0)).setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(1.0f, f3)));
                    return;
                }
                Integer num5 = (Integer) ((LinkedHashMap) cleanInspireFeedPanel.b4).get(1);
                if (num5 != null && num5.intValue() == i8) {
                    ((View) ((ArrayList) cleanInspireFeedPanel.V3).get(1)).setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(1.0f, f3)));
                    return;
                }
                Integer num6 = (Integer) ((LinkedHashMap) cleanInspireFeedPanel.b4).get(0);
                int i9 = cleanInspireFeedPanel.o4;
                if (num6 == null || num6.intValue() != i9) {
                    i4 = 0;
                }
                cleanInspireFeedPanel.z(i8, i4);
                ((View) ((ArrayList) cleanInspireFeedPanel.V3).get(i4)).setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(1.0f, f3)));
            }
        });
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onAttach(Activity activity, Fragment fragment) throws Exception {
        String strLIZ;
        Intent intent;
        super.onAttach(activity, fragment);
        Lazy lazy = FamiliarFeedUtil.LIZ;
        Activity activity2 = getActivity();
        if (activity2 == null || (intent = activity2.getIntent()) == null || (strLIZ = intent.getStringExtra("creation_id")) == null) {
            strLIZ = C500380Jd3.LIZ();
        }
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        FamiliarFeedUtil.LIZJ = strLIZ;
        FamiliarFeedUtil.LJI(getActivity());
    }

    public final Aweme A(InspireAweme inspireAweme, int i) {
        String aid;
        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(inspireAweme.getAweme());
        if (awemeLLIIIZ != null) {
            awemeLLIIIZ.setRequestId(inspireAweme.getAweme().getRequestId());
        }
        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
        StringBuilder sb = StringBuilderCache.get();
        if (awemeLLIIIZ != null) {
            aid = awemeLLIIIZ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(getPageType());
        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), inspireAweme.getAweme().getRequestId());
        return awemeLLIIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LMC, X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        Aweme awemeA;
        if (list != null && !list.isEmpty() && (list.get(0) instanceof InspireAweme)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof InspireAweme) && (awemeA = A((InspireAweme) obj, list.indexOf(obj))) != null) {
                    arrayList.add(awemeA);
                    this.m4.put(awemeA, obj);
                }
            }
            list = arrayList;
        }
        super.onLoadLatestResult(list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LMC, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        Aweme awemeA;
        if (list != null && !list.isEmpty() && (list.get(0) instanceof InspireAweme)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof InspireAweme) && (awemeA = A((InspireAweme) obj, list.indexOf(obj))) != null) {
                    arrayList.add(awemeA);
                    this.m4.put(awemeA, obj);
                }
            }
            list = arrayList;
        }
        super.onLoadMoreResult(list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LMC, X.C0XH9
    public final void onRefreshResult(List<Object> list, boolean z) throws NumberFormatException {
        Aweme awemeA;
        if (list != null && !list.isEmpty() && (list.get(0) instanceof InspireAweme)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof InspireAweme) && (awemeA = A((InspireAweme) obj, list.indexOf(obj))) != null) {
                    arrayList.add(awemeA);
                    this.m4.put(awemeA, obj);
                }
            }
            list = arrayList;
        }
        super.onRefreshResult(list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x016f A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #1 {all -> 0x0179, blocks: (B:34:0x00bf, B:36:0x00c3, B:38:0x00c9, B:40:0x00cf, B:42:0x00e8, B:43:0x00f3, B:45:0x00f9, B:47:0x0112, B:48:0x011c, B:50:0x0122, B:52:0x013b, B:53:0x0145, B:55:0x014c, B:57:0x0165, B:58:0x016f), top: B:85:0x00bf }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void u(com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel.u(com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel.z(int, int):void");
    }

    @Override // X.C0LMC
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (getActivity().isFinishing() || i != 10086 || i2 != -1) {
            return false;
        }
        IBinder iBinder = this.P2;
        if (iBinder != null) {
            try {
                AbstractBinderC21692719oI.LLJJ(iBinder).LJJLJ(i, i2, intent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.cle4", "oacres", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            Activity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
            Activity activity2 = getActivity();
            if (activity2 != null) {
                activity2.overridePendingTransition(0, 0);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        return new ReversionForwardFeedDetailPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
    }
}
