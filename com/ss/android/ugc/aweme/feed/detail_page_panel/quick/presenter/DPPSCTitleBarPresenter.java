package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter;

import X.C098S;
import X.C1225180hsX;
import X.C1225190hsY;
import X.C1IUN;
import X.C2284308qU;
import X.C2369521HiV;
import Y.ACListenerS18S0200000_4;
import Y.ATListenerS67S0110000_26;
import android.animation.Animator;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedFixedPanelAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.theme.DetailPagePanelTheme;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS28S0310000_26;
import kotlin.jvm.internal.ALambdaS51S0210000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class DPPSCTitleBarPresenter extends C1225190hsY {
    public static final float x = TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final int y;
    public static final int z;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f9859t;
    public FrameLayout u;
    public Animator v;
    public DetailPagePanelLayout w;

    static {
        float f = 24;
        y = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        z = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LJJL() {
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams == null) {
            return;
        }
        C1IUN c1iun = C1IUN.LIZJ;
        ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
        if (iSearchGuessTouchPrefetchHelperLJZI != null) {
            String eventType = detailPagePanelParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetchCancel(eventType, "recommend_page");
        }
        c1iun.LLJILJILJ().cancel();
    }

    public final void LJJJZ(boolean z2) {
        Activity activityLIZIZ;
        if (C2369521HiV.LIZIZ() == DetailPagePanelTheme.DEFAULT && (activityLIZIZ = ActivityUtil.INSTANCE.LIZIZ()) != null) {
            if (z2) {
                ViewUtils.LJIIIZ(activityLIZIZ);
            } else {
                C1225180hsX.LIZ(activityLIZIZ);
            }
        }
    }

    public final void LJJJLL(int i) {
        if (DetailPagePanelC2FeedFixedPanelAB.LIZ()) {
            return;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, y);
        View view = this.f9859t;
        if (view != null) {
            int i2 = z;
            if (iCoerceAtMost >= i2) {
                UtilsKt.LJI(i2, view);
                ViewExtensionFunctionsKt.setMargin(view, -1, iCoerceAtMost - i2, -1, -1);
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            if (iCoerceAtMost != 0) {
                UtilsKt.LJI(iCoerceAtMost, view);
                if (view.getVisibility() == 0) {
                    return;
                }
                view.setVisibility(0);
                return;
            }
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle] */
    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Boolean boolValueOf;
        DetailPagePanelLayout detailPagePanelLayout;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        QArchLiveData<Pair<Float, Float>> qArchLiveData3;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL == null) {
            return;
        }
        DetailPagePanelParams detailPagePanelParams = this.q;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        String str = null;
        if (detailPagePanelParams != null) {
            boolValueOf = Boolean.valueOf(detailPagePanelParams.f9845m);
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        View view = getView();
        this.s = LJJJJLI(R.id.fz8);
        this.f9859t = LJJJJLI(R.id.fz__res_0x7f0a2ad3);
        View viewLJJJJLI = LJJJJLI(R.id.fz9);
        if (viewLJJJJLI instanceof DetailPagePanelLayout) {
            detailPagePanelLayout = (DetailPagePanelLayout) viewLJJJJLI;
        } else {
            detailPagePanelLayout = null;
        }
        this.w = detailPagePanelLayout;
        this.u = (FrameLayout) LJJJJLI(R.id.fz_);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04j1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1218804j1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1218804j1 viewOnClickListenerC1218804j1, View view2) {
                    String simpleName;
                    viewOnClickListenerC1218804j1.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1218804j1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.DPPSCTitleBarPresenter$onSyncBind$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_presenter_DPPSCTitleBarPresenter$onSyncBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg0);
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 141));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ATListenerS67S0110000_26(this, 2));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg4);
            if (textView != null) {
                DetailPagePanelParams detailPagePanelParams2 = this.q;
                if (detailPagePanelParams2 != null) {
                    str = detailPagePanelParams2.s;
                }
                textView.setText(str);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg3);
        }
        VisualSpeechMiscHelper.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, AFLambdaS384S0000000_26.get$arr$(42));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = DetailPagePanelLifecycle.SHOWING;
        if (this.w == null) {
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ.i) != null) {
            qArchLiveData3.observe(fragmentLJJJJLL, new C2284308qU(new ALambdaS28S0310000_26(zLIZIZ, (boolean) objectRef, (Ref.ObjectRef<DetailPagePanelLifecycle>) view, (View) this, (DPPSCTitleBarPresenter) 1)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ2.d) != null) {
            qArchLiveData2.observe(fragmentLJJJJLL, new C2284308qU(new ALambdaS51S0210000_26(zLIZIZ, this, view, 1)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ3.b) != null) {
            qArchLiveData.observe(fragmentLJJJJLL, new C2284308qU(new ALambdaS51S0210000_26(objectRef, (Ref.ObjectRef<DetailPagePanelLifecycle>) this, (DPPSCTitleBarPresenter) zLIZIZ, true)));
        }
        if (zLIZIZ) {
            LJJJZ(true);
            if (view != null) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
