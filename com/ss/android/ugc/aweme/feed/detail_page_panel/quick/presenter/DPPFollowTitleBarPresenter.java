package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter;

import X.C098S;
import X.C1080410e72;
import X.C1225180hsX;
import X.C1225190hsY;
import X.C1700380uEz;
import X.C1IUN;
import X.C2227308hI;
import X.C2284208qT;
import X.C2369521HiV;
import X.C553640Lgl;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS67S0110000_26;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.theme.DetailPagePanelTheme;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS128S0101000_26;
import kotlin.jvm.internal.ALambdaS51S0210000_26;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class DPPFollowTitleBarPresenter extends C1225190hsY {
    public static final int C = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public ViewPropertyAnimator A;
    public boolean B;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f9856t;
    public SmartImageView u;
    public View v;
    public FrameLayout w;
    public DetailPagePanelLayout x;
    public View y;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(313));

    public static JSONObject LJJJZ() {
        JSONObject jSONObject = new JSONObject();
        SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
        if (searchEntranceService.getSearchC2VariableCollector().isEnable()) {
            searchEntranceService.getSearchC2VariableCollector().LIZLLL(C2Scene.FEED_RECOMMEND_PAGE.getValue(), jSONObject);
        }
        return jSONObject;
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

    public final void LJJJLL(boolean z) {
        Activity activityLIZIZ;
        if (C2369521HiV.LIZIZ() == DetailPagePanelTheme.DEFAULT && (activityLIZIZ = ActivityUtil.INSTANCE.LIZIZ()) != null) {
            if (z) {
                ViewUtils.LJIIIZ(activityLIZIZ);
                this.B = true;
            } else {
                C1225180hsX.LIZ(activityLIZIZ);
                this.B = false;
            }
        }
    }

    public final void LJJLI(boolean z) {
        if (z) {
            View view = this.f9856t;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.f9856t;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.v;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle] */
    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Boolean boolValueOf;
        DetailPagePanelLayout detailPagePanelLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean zAreEqual;
        int iRoundToInt;
        int iIntValue;
        Aweme aweme;
        Video video;
        ViewGroup.LayoutParams layoutParams;
        Aweme aweme2;
        Video video2;
        UrlModel cover;
        Integer height;
        Aweme aweme3;
        Video video3;
        UrlModel cover2;
        Integer width;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        QArchLiveData<Integer> qArchLiveData4;
        QArchLiveData<Pair<Float, Float>> qArchLiveData5;
        int iLIZ;
        QArchLiveData<Boolean> qArchLiveDataYk1;
        String str;
        String eventType;
        Aweme aweme4;
        Aweme aweme5;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL == null) {
            return;
        }
        DetailPagePanelParams detailPagePanelParams = this.q;
        UrlModel cover3 = null;
        if (detailPagePanelParams != null) {
            boolValueOf = Boolean.valueOf(detailPagePanelParams.f9845m);
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        this.s = LJJJJLI(R.id.fz8);
        View viewLJJJJLI = LJJJJLI(R.id.fz9);
        if (viewLJJJJLI instanceof DetailPagePanelLayout) {
            detailPagePanelLayout = (DetailPagePanelLayout) viewLJJJJLI;
        } else {
            detailPagePanelLayout = null;
        }
        this.x = detailPagePanelLayout;
        View viewLJJJJLI2 = LJJJJLI(R.id.y5y);
        if (viewLJJJJLI2 == null) {
            return;
        }
        this.y = viewLJJJJLI2;
        this.w = (FrameLayout) LJJJJLI(R.id.fz_);
        View viewLJJJJLI3 = LJJJJLI(R.id.fz__res_0x7f0a2ad3);
        if (viewLJJJJLI3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJJJLI3, new ACListenerS42S0100000_4(this, 258));
        }
        View view = getView();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1218704j0.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1218704j0 viewOnClickListenerC1218704j0, View view2) {
                    String simpleName;
                    viewOnClickListenerC1218704j0.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1218704j0.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.DPPFollowTitleBarPresenter$onSyncBind$2", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_presenter_DPPFollowTitleBarPresenter$onSyncBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.f9856t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gf3);
        this.u = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gf4);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg4);
        if (view != null) {
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg0);
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 139));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ATListenerS67S0110000_26(this, 1));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg4);
            if (textView != null) {
                DetailPagePanelParams detailPagePanelParams2 = this.q;
                if (detailPagePanelParams2 != null) {
                    str = detailPagePanelParams2.s;
                } else {
                    str = null;
                }
                textView.setText(str);
                DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
                DetailPagePanelParams detailPagePanelParams3 = this.q;
                if (detailPagePanelParams3 != null) {
                    eventType = detailPagePanelParams3.getEventType();
                } else {
                    eventType = null;
                }
                if (DppAIPanelExp.LIZJ(eventType)) {
                    DetailPagePanelParams detailPagePanelParams4 = this.q;
                    if (detailPagePanelParams4 != null) {
                        aweme4 = detailPagePanelParams4.getAweme();
                    } else {
                        aweme4 = null;
                    }
                    if (!C1700380uEz.LIZ(aweme4)) {
                        DetailPagePanelParams detailPagePanelParams5 = this.q;
                        if (detailPagePanelParams5 != null) {
                            aweme5 = detailPagePanelParams5.getAweme();
                        } else {
                            aweme5 = null;
                        }
                        if (!C1080410e72.LIZ(aweme5)) {
                            textView.setText(textView.getContext().getString(R.string.__res_0x7f111a94));
                        }
                    }
                }
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg3);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        VisualSpeechMiscHelper.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, AFLambdaS384S0000000_26.get$arr$(41));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = DetailPagePanelLifecycle.SHOWING;
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        int iIntValue2 = 0;
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveDataYk1 = detailPagePanelViewModelLJJJJZ.Yk1()) != null) {
            zAreEqual = Intrinsics.areEqual(qArchLiveDataYk1.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            DetailPagePanelLayout detailPagePanelLayout2 = this.x;
            if (detailPagePanelLayout2 != null) {
                iLIZ = detailPagePanelLayout2.getHeight();
            } else {
                AhaUtil.Companion.getClass();
                iLIZ = C553640Lgl.LIZ(getQContext().context());
            }
            iRoundToInt = (iLIZ * 6) / 7;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData5 = detailPagePanelViewModelLJJJJZ2.i) != null) {
            qArchLiveData5.observe(fragmentLJJJJLL, new C2284208qT(new ALambdaS128S0101000_26(this, iRoundToInt, 1)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData4 = detailPagePanelViewModelLJJJJZ3.d) != null) {
            qArchLiveData4.observe(fragmentLJJJJLL, new C2284208qT(new ALambdaS75S0110000_4(zLIZIZ, view, 4)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ4 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ4 != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ4.j) != null) {
            qArchLiveData3.observe(fragmentLJJJJLL, new C2284208qT(new ALambdaS910S0100000_26(this, 155)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ5 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ5 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ5.k) != null) {
            qArchLiveData2.observe(fragmentLJJJJLL, new C2284208qT(new ALambdaS910S0100000_26(this, 154)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ6 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ6 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ6.b) != null) {
            qArchLiveData.observe(fragmentLJJJJLL, new C2284208qT(new ALambdaS51S0210000_26(objectRef, (Ref.ObjectRef<DetailPagePanelLifecycle>) this, (DPPFollowTitleBarPresenter) zLIZIZ, false)));
        }
        if (zLIZIZ) {
            LJJLIIIIJ(true, false);
        } else {
            LJJLIIIIJ(false, false);
        }
        DetailPagePanelParams detailPagePanelParams6 = this.q;
        if (detailPagePanelParams6 != null && (aweme3 = detailPagePanelParams6.getAweme()) != null && (video3 = aweme3.getVideo()) != null && (cover2 = video3.getCover()) != null && (width = cover2.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        DetailPagePanelParams detailPagePanelParams7 = this.q;
        if (detailPagePanelParams7 != null && (aweme2 = detailPagePanelParams7.getAweme()) != null && (video2 = aweme2.getVideo()) != null && (cover = video2.getCover()) != null && (height = cover.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        if (iIntValue != 0 && iIntValue2 != 0) {
            SmartImageView smartImageView = this.u;
            if (smartImageView != null) {
                layoutParams = smartImageView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (iIntValue / iIntValue2 > 1.0f) {
                if (layoutParams != null) {
                    layoutParams.width = C;
                    layoutParams.height = (int) (C * 0.8f);
                }
            } else if (layoutParams != null) {
                layoutParams.width = (int) (C * 0.8f);
                layoutParams.height = C;
            }
            SmartImageView smartImageView2 = this.u;
            if (smartImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
            }
        }
        DetailPagePanelParams detailPagePanelParams8 = this.q;
        if (detailPagePanelParams8 != null && (aweme = detailPagePanelParams8.getAweme()) != null && (video = aweme.getVideo()) != null) {
            cover3 = video.getCover();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover3));
        lightenImageRequestBuilderLoad.into(this.u);
        lightenImageRequestBuilderLoad.with(getQContext().context());
        lightenImageRequestBuilderLoad.callerId("recommend_page_title");
        lightenImageRequestBuilderLoad.display();
        View view2 = this.f9856t;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(view2, this, 143));
        }
    }

    public final void LJJLIIIIJ(boolean z, boolean z2) {
        QArchLiveData<Pair<Boolean, View>> qArchLiveData;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData2;
        Pair<Boolean, View> value;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData3;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData4;
        Pair<Boolean, View> value2;
        if (z) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData4 = detailPagePanelViewModelLJJJJZ.q) != null && (value2 = qArchLiveData4.getValue()) != null && value2.getFirst().booleanValue()) {
                return;
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ2.q) != null) {
                qArchLiveData3.setValue(TuplesKt.to(Boolean.TRUE, getView()));
            }
            ViewPropertyAnimator viewPropertyAnimator = this.A;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            this.A = null;
            if (getView().getVisibility() != 0) {
                getView().setVisibility(0);
            }
            if (z2) {
                getView().setAlpha(0.0f);
                ViewPropertyAnimator interpolator = getView().animate().alpha(1.0f).setDuration(160L).setInterpolator((Interpolator) this.z.getValue());
                this.A = interpolator;
                if (interpolator != null) {
                    interpolator.start();
                }
            } else {
                getView().setAlpha(1.0f);
            }
            LJJJLL(true);
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ3.q) != null && (value = qArchLiveData2.getValue()) != null && !value.getFirst().booleanValue()) {
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ4 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ4 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ4.q) != null) {
            qArchLiveData.setValue(TuplesKt.to(Boolean.FALSE, getView()));
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.A;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        this.A = null;
        if (z2) {
            getView().setAlpha(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = getView().animate().alpha(0.0f).setDuration(160L).setInterpolator((Interpolator) this.z.getValue()).withEndAction(new Runnable() { // from class: X.0hsV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getView().setVisibility(4);
                }
            });
            this.A = viewPropertyAnimatorWithEndAction;
            if (viewPropertyAnimatorWithEndAction != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        } else if (getView().getVisibility() != 4) {
            getView().setVisibility(4);
            getView().setAlpha(0.0f);
        }
        LJJJLL(false);
    }
}
