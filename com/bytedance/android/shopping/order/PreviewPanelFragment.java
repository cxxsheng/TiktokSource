package com.bytedance.android.shopping.order;

import X.C0DY9;
import X.C0DYA;
import X.C0DYB;
import X.C0DYC;
import X.C0XNL;
import X.C20588815ad;
import X.C20589215ah;
import X.C20590015ap;
import X.InterfaceC329470Cp4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import Y.AConsumerS95S0100000_7;
import Y.AObjectS147S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.share.ShareInfoRequestParam;
import com.bytedance.android.ec.sdk.helper.ECOrderShowOffService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.order.api.OrderApi;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS5S2400000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class PreviewPanelFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C0DYB Companion = new Object() { // from class: X.0DYB
    };
    public View bgView;
    public Function0<Unit> cancelSynthesizeSignal;
    public View closePanelBtn;
    public View commentFirstLineContainer;
    public Context commentPageContext;
    public Button confirmBtn;
    public C0DYA jsBridgeCallBack;
    public ECStatusView loadingView;
    public View logo;
    public String musicId;
    public float playProgress;
    public C20590015ap postCommentRequestParam;
    public FrameLayout previewVideoHolder;
    public ShareInfoRequestParam shareInfoRequestParam;
    public String synthesizedVideoPath;
    public TextView videoContent;
    public VideoHolder videoHolder;
    public TextView videoTitle;
    public C0DYC viewModel;
    public String videoMaterial = "";
    public List<String> imageMaterial = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/order/PreviewPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PreviewPanelFragment";
    }

    private final void showLoadingAnim() {
        ECStatusView eCStatusView = this.loadingView;
        if (eCStatusView != null) {
            eCStatusView.showLoading();
        }
    }

    private final int getPeekHeight() {
        return (int) UIUtils.dip2Px(getContext(), 537.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        PlayerBlock playerBlock;
        VideoHolder videoHolder = this.videoHolder;
        if (videoHolder != null && (playerBlock = videoHolder.l) != null) {
            playerBlock.LJJ(false);
        }
        super.onPause();
    }

    public final void onVideoSynthesized() {
        ECStatusView eCStatusView = this.loadingView;
        if (eCStatusView != null) {
            eCStatusView.reset();
        }
        View view = this.logo;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.bgView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    private final void initSubscribe() {
        C0DYC c0dyc = this.viewModel;
        C0DYC c0dyc2 = null;
        if (c0dyc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0dyc = null;
        }
        c0dyc.b.observe(this, new AObjectS147S0100000_7(this, 129));
        C0DYC c0dyc3 = this.viewModel;
        if (c0dyc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0dyc2 = c0dyc3;
        }
        c0dyc2.c.observe(this, new AObjectS147S0100000_7(this, 130));
        Button button = this.confirmBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.bytedance.android.shopping.order.PreviewPanelFragment.initSubscribe.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    boolean z;
                    C20588815ad c20588815ad;
                    String str = PreviewPanelFragment.this.synthesizedVideoPath;
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String simpleName = null;
                    if (!z) {
                        C0DYC c0dyc4 = PreviewPanelFragment.this.viewModel;
                        if (c0dyc4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c0dyc4 = null;
                        }
                        PreviewPanelFragment previewPanelFragment = PreviewPanelFragment.this;
                        Context context = previewPanelFragment.commentPageContext;
                        C20590015ap c20590015ap = previewPanelFragment.postCommentRequestParam;
                        String str2 = previewPanelFragment.synthesizedVideoPath;
                        String str3 = previewPanelFragment.musicId;
                        final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(previewPanelFragment, 423);
                        c0dyc4.getClass();
                        if (c20590015ap != null && str2 != null) {
                            Boolean bool = Boolean.TRUE;
                            aLambdaS891S0100000_7.invoke(bool);
                            CompositeDisposable compositeDisposable = c0dyc4.a;
                            TransmitHandler transmitHandler = PublishUtil.LIZ;
                            C20589215ah value = c0dyc4.c.getValue();
                            final ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(c0dyc4, 118);
                            ALambdaS891S0100000_7 aLambdaS891S0100000_72 = new ALambdaS891S0100000_7(c0dyc4, 426);
                            aLambdaS891S0100000_7.invoke(bool);
                            List<C20588815ad> list = c20590015ap.LIZLLL;
                            if (list != null) {
                                c20588815ad = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                            } else {
                                c20588815ad = null;
                            }
                            Disposable disposableSubscribe = PublishUtil.LIZLLL(c20590015ap, null, value, aLambdaS891S0100000_7).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS5S2400000_7(context, (Context) c20588815ad, (C20588815ad) str2, str3, (String) null, (Object) new Function2<Boolean, String, Unit>() { // from class: com.bytedance.android.shopping.order.PublishUtil$publishCommentAndVideo$onFinished$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2, String str4) {
                                    boolean zBooleanValue = bool2.booleanValue();
                                    String str5 = str4;
                                    Function1<Boolean, Unit> function1 = aLambdaS891S0100000_7;
                                    if (function1 != null) {
                                        function1.invoke(Boolean.FALSE);
                                    }
                                    aLambdaS944S0100000_7.invoke(Boolean.valueOf(zBooleanValue), str5);
                                    return Unit.INSTANCE;
                                }
                            }, (Function2<? super Boolean, ? super String, Unit>) 1), 82), new AConsumerS95S0100000_7((Function1) aLambdaS891S0100000_72, 82));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            compositeDisposable.add(disposableSubscribe);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ord.PreviewPanelFragment$initSubscribe$3", "com_bytedance_android_shopping_order_PreviewPanelFragment$initSubscribe$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0DY8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(R.style.__res_0x7f120523);
                        }
                    }
                }, 300L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord.pre159", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C0DYA c0dya;
        PlayerBlock playerBlock;
        C0DYC c0dyc = this.viewModel;
        C0DYC c0dyc2 = null;
        if (c0dyc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0dyc = null;
        }
        Integer value = c0dyc.b.getValue();
        if ((value == null || value.intValue() != 1) && (c0dya = this.jsBridgeCallBack) != null) {
            c0dya.LIZJ();
        }
        ECStatusView eCStatusView = this.loadingView;
        if (eCStatusView != null) {
            eCStatusView.reset();
        }
        Function0<Unit> function0 = this.cancelSynthesizeSignal;
        if (function0 != null) {
            function0.invoke();
        }
        this.cancelSynthesizeSignal = null;
        C0DYC c0dyc3 = this.viewModel;
        if (c0dyc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0dyc2 = c0dyc3;
        }
        c0dyc2.a.clear();
        VideoHolder videoHolder = this.videoHolder;
        if (videoHolder != null && (playerBlock = videoHolder.l) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC329470Cp4 interfaceC329470Cp4 = playerBlock.a;
            if (interfaceC329470Cp4 != null) {
                interfaceC329470Cp4.LJ(jElapsedRealtime - playerBlock.y, playerBlock.getFromEntrance());
            }
            playerBlock.y = jElapsedRealtime;
            ?? r0 = playerBlock.f7025m;
            if (r0 != 0) {
                r0.release();
            }
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        AppCompatDialog appCompatDialog;
        View viewFindViewById;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null) {
            Window window = appCompatDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
            }
            AppCompatDelegate delegate = appCompatDialog.getDelegate();
            if (delegate != null && (viewFindViewById = delegate.findViewById(R.id.ehu)) != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.height = getPeekHeight();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                bottomSheetBehaviorFrom.setPeekHeight(getPeekHeight());
                bottomSheetBehaviorFrom.setState(3);
                View view = this.closePanelBtn;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(bottomSheetBehaviorFrom, 903));
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        super.onCreate(bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context);
    }

    private final void initView(View view) {
        ECStatusView eCStatusView;
        if (view == null) {
            return;
        }
        this.closePanelBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjv);
        this.previewVideoHolder = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ulp);
        this.confirmBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_7_res_0x7f0a5f4e);
        this.videoTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zkr);
        this.videoContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zd3);
        this.loadingView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pwm);
        Context context = getContext();
        C0DYC c0dyc = null;
        if (context != null && (eCStatusView = this.loadingView) != null) {
            eCStatusView.setEmptyViewAndErrorView(context, null, null);
        }
        this.logo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.logo);
        this.bgView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3x);
        this.commentFirstLineContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d___res_0x7f0a1ffc);
        C0DYC c0dyc2 = this.viewModel;
        if (c0dyc2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0dyc = c0dyc2;
        }
        c0dyc.b.setValue(0);
    }

    public final void addVideoVideoView(final Context context) {
        if (context == null) {
            return;
        }
        C0DYC c0dyc = this.viewModel;
        if (c0dyc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0dyc = null;
        }
        ShareInfoRequestParam shareInfoRequestParam = this.shareInfoRequestParam;
        if (shareInfoRequestParam == null) {
            c0dyc.getClass();
        } else {
            CompositeDisposable compositeDisposable = c0dyc.a;
            OrderApi.LIZ.getClass();
            compositeDisposable.add(SchedulerUtilKt.io2main(C0DY9.LIZIZ.getShareInfo(shareInfoRequestParam.getOrderId(), shareInfoRequestParam.getProductId(), shareInfoRequestParam.getContent(), shareInfoRequestParam.getRankShop(), shareInfoRequestParam.getRankLogistic(), shareInfoRequestParam.getRankGood())).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(c0dyc, 424), 83), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(c0dyc, 425), 83)));
        }
        String str = this.synthesizedVideoPath;
        if (str == null) {
            str = "";
        }
        PlayInfo playInfo = new PlayInfo(str, "", "", 0L, 0L, 0L, null, true, true, false, false, false, null, false, 0L, null, null);
        VideoHolder videoHolder = new VideoHolder(context, null, false, false, 30);
        videoHolder.LJI(playInfo, null, AFLambdaS303S0000000_7.get$arr$(457));
        this.videoHolder = videoHolder;
        final View viewLIZJ = videoHolder.LIZJ();
        if (viewLIZJ != null) {
            TimonTransmit.android_view_View_post(viewLIZJ, new Runnable() { // from class: X.03dg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams;
                    float fDip2Px = UIUtils.dip2Px(context, 295.0f);
                    View view = viewLIZJ;
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams3 = null;
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.width = (int) fDip2Px;
                        layoutParams.height = (int) (fDip2Px * 1.7777778f);
                        layoutParams.gravity = 16;
                        layoutParams3 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                }
            });
        }
        FrameLayout frameLayout = this.previewVideoHolder;
        if (frameLayout != null) {
            frameLayout.addView(viewLIZJ, 0);
        }
        VideoHolder videoHolder2 = this.videoHolder;
        if (videoHolder2 != null) {
            videoHolder2.LJIIIIZZ(false);
            ProgressBar progressBar = videoHolder2.k;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            PlayerBlock playerBlock = videoHolder2.l;
            if (playerBlock != null) {
                playerBlock.i.reset();
            }
            videoHolder2.q = new ALambdaS480S0200000_7(this, videoHolder2, 139);
        }
        FrameLayout frameLayout2 = this.previewVideoHolder;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS44S0100000_7(this, 59));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.viewModel = (C0DYC) ViewModelProviders.of(activity).get(C0DYC.class);
        initView(view);
        initSubscribe();
        showLoadingAnim();
        this.cancelSynthesizeSignal = ECOrderShowOffService.INSTANCE.getSynthesizedOrderShowOffVideo(getContext(), this.imageMaterial, this.videoMaterial, new ALambdaS944S0100000_7(this, 117));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0caf, viewGroup, false);
        }
        return null;
    }
}
