package com.ss.android.ugc.aweme.qrcode.userqr.ui;

import X.AnonymousClass1160;
import X.C03WC;
import X.C087U;
import X.C0LXO;
import X.C0LXR;
import X.C0LXS;
import X.C0LXU;
import X.C0X1W;
import X.C10W6;
import X.C1321460kNp;
import X.C19404610p7;
import X.C194888116l;
import X.C20692915rQ;
import X.C20700715sg;
import X.C20700915si;
import X.C2282008q7;
import X.C769702sm;
import X.C838450Wo4;
import X.InterfaceC20654215lB;
import X.InterfaceC817150Vuo;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.QRCodeParams;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.experiments.EnableAigcQRExperiments;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QrCodeStyleDisplayLooper;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class QRCodeFragment extends Fragment implements SceneInterface {
    public boolean A;
    public QRCodeParams c;
    public List<? extends Aweme> d;
    public boolean f;
    public boolean g;
    public UserQRCodeBottomFunctionView j;
    public AnonymousClass1160 k;
    public LoadingDialog l;

    /* renamed from: m, reason: collision with root package name */
    public View f11931m;
    public TextTitleBar n;
    public RemoteImageView o;
    public C20700915si p;
    public QRSaveModule v;
    public InterfaceC20654215lB x;
    public final C20692915rQ e = new Object() { // from class: X.15rQ
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 639));
    public final boolean q = EnableAigcQRExperiments.LIZ();
    public final QrCodeStyleDisplayLooper r = new QrCodeStyleDisplayLooper();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 676));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11932t = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 632));
    public final CompositeDisposable u = new CompositeDisposable();
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 633));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 509));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/userqr/ui/QRCodeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "QRCodeFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.u.clear();
    }

    public final UserQRCodeBottomFunctionView uV() {
        return (UserQRCodeBottomFunctionView) this.h.getValue();
    }

    public final QRCodeTemplateConfig vV() {
        QRStyleModel qRStyleModelLIZ = this.r.LIZ();
        if (qRStyleModelLIZ != null) {
            return qRStyleModelLIZ.getTemplate();
        }
        return null;
    }

    public final String wV() {
        String str;
        QRCodeParams qRCodeParams = this.c;
        if (qRCodeParams == null || (str = qRCodeParams.enterFrom) == null) {
            return "";
        }
        return str;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (C1321460kNp.LIZJ == this.d) {
            C1321460kNp.LIZJ = null;
        }
        C0X1W.LIZ(this.l);
        EventBusWrapper.unregister(this);
        String enterFrom = wV();
        boolean z = this.f;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("qr_code_loaded", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_page_leave", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "mobQRCodePageLeave", "(Ljava/lang/String;Z)V", ProfileManager.VERSION);
    }

    public final void zV() {
        String str;
        this.r.LJFF();
        if (vV() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "qr_code_detail");
            QRCodeParams qRCodeParams = this.c;
            String templateTrackEvent = null;
            if (qRCodeParams != null) {
                str = qRCodeParams.enterFrom;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str);
            QRCodeTemplateConfig qRCodeTemplateConfigVV = vV();
            if (qRCodeTemplateConfigVV != null) {
                templateTrackEvent = qRCodeTemplateConfigVV.getTemplateTrackEvent();
            }
            eventMapBuilderNewBuilder.appendParam("qr_code_style", templateTrackEvent);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code_style", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.userqr.ui.QRCodeFragment", "com.ss.android.ugc.aweme.qrcode.userqr.ui.QRCodeFragment", "mobChangeStyle", "()V", "0");
        }
    }

    public final void xV(String str) {
        String btnText;
        UserQRCodeBottomFunctionView userQRCodeBottomFunctionViewUV = uV();
        if (userQRCodeBottomFunctionViewUV == null || (btnText = userQRCodeBottomFunctionViewUV.getBtnText()) == null) {
            btnText = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "qr_code_page");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("text", btnText);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_style_btn", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "mobChangeStyleBtn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, androidx.appcompat.widget.AppCompatTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView] */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        String string;
        Serializable serializable;
        QRCodeParams qRCodeParams;
        boolean z;
        boolean z2;
        UserQRCodeBottomFunctionView userQRCodeBottomFunctionView;
        RemoteImageView remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextTitleBar textTitleBar;
        ImageView backBtn;
        ViewGroup.LayoutParams layoutParams;
        String strLIZLLL;
        String str;
        MutableLiveData<Result<C0LXS>> mutableLiveData;
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        User curUser;
        TextTitleBar textTitleBar2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ImageView backBtn2;
        ImageView backBtn3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Context context;
        int dimensionPixelSize;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup viewGroup;
        Window window3;
        boolean booleanExtra;
        Intent intent;
        String curUserId;
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        String str2 = "";
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        UserQRCodeBottomFunctionView userQRCodeBottomFunctionView2 = null;
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("extra_params");
        } else {
            serializable = null;
        }
        QRCodeParams qRCodeParams2 = (QRCodeParams) serializable;
        if (qRCodeParams2 == null) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            qRCodeParams = new QRCodeParams(4, curUserId, string);
        } else {
            qRCodeParams = qRCodeParams2;
        }
        this.c = qRCodeParams;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("enable_pull_exit_activity", false);
        } else {
            z = false;
        }
        this.g = z;
        String strWV = wV();
        Intrinsics.checkNotNullParameter(strWV, "<set-?>");
        C0LXU.LIZ = strWV;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterQRCode, ");
        sb.append(wV());
        sb.append(", has_qrArg=");
        if (qRCodeParams2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        C19404610p7.LIZ(StringBuilderCache.release(sb));
        this.d = C1321460kNp.LIZJ;
        C20700715sg c20700715sg = (C20700715sg) this.w.getValue();
        if (c20700715sg != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                booleanExtra = intent.getBooleanExtra("extra_show_new_style", false);
            } else {
                booleanExtra = false;
            }
            c20700715sg.b = booleanExtra;
            String strWV2 = wV();
            Intrinsics.checkNotNullParameter(strWV2, "<set-?>");
            c20700715sg.a = strWV2;
            c20700715sg.c = this.r;
        }
        View view = getView();
        if (view != null) {
            userQRCodeBottomFunctionView = (UserQRCodeBottomFunctionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._276_res_0x7f0abd6e);
        } else {
            userQRCodeBottomFunctionView = null;
        }
        this.j = userQRCodeBottomFunctionView;
        View view2 = getView();
        if (view2 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jdt);
        } else {
            remoteImageView = null;
        }
        this.o = remoteImageView;
        View view3 = getView();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ey4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f11931m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view4 = getView();
        if (view4 != null) {
            textTitleBar = (TextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.title_bar);
        } else {
            textTitleBar = null;
        }
        this.n = textTitleBar;
        AnonymousClass1160 anonymousClass1160 = new AnonymousClass1160(getContext());
        anonymousClass1160.LIZ(R.layout.__res_0x7f0d44b8);
        anonymousClass1160.setQRCodeBackground("#3F3F3F");
        this.k = anonymousClass1160;
        this.p = new C20700915si(getContext());
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
            window3.addContentView(this.p, new FrameLayout.LayoutParams((int) FunctoolsKt.LIZJ(375), (int) FunctoolsKt.LIZJ(560)));
        }
        C20700915si c20700915si = this.p;
        if (c20700915si != null) {
            c20700915si.setTranslationY(UIUtils.getScreenHeight(getContext()) * 2);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        View view5 = getView();
        if (view5 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.u_j)) != null) {
            viewGroup.addView(this.k, layoutParams2);
        }
        View view6 = getView();
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._35o_res_0x7f0ac359)) != null && (context = getContext()) != null) {
            try {
                Resources resources = context.getApplicationContext().getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android"));
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ut.qru1", "gscrtru3he", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                RelationLog.LIZ("qr_log", "resource not found");
                dimensionPixelSize = 0;
            }
            float screenHeight = ((((UIUtils.getScreenHeight(context) + UIUtils.getStatusBarHeight(context)) + dimensionPixelSize) - UIUtils.dip2Px(context, 565.0f)) * 0.45f) + 0.0f;
            if (screenHeight > 0.0f) {
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams2.bottomMargin = (int) screenHeight;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.requestLayout();
            }
        }
        int iLJIIIZ = QrCodeImpl.LJIIJJI().LJIIIZ();
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 505);
        C838450Wo4 c838450Wo4 = new C838450Wo4(iLJIIIZ, getString(R.string.open_scan));
        c838450Wo4.LIZJ = aLambdaS873S0100000_42;
        UserQRCodeBottomFunctionView userQRCodeBottomFunctionView3 = this.j;
        if (userQRCodeBottomFunctionView3 != null) {
            userQRCodeBottomFunctionView3.setData(c838450Wo4);
        }
        if (this.g) {
            TextTitleBar textTitleBar3 = this.n;
            if (textTitleBar3 != null && (backBtn3 = textTitleBar3.getBackBtn()) != null) {
                backBtn3.setImageResource(R.drawable.__res_0x7f083021);
            }
            TextTitleBar textTitleBar4 = this.n;
            if (textTitleBar4 != null && (backBtn2 = textTitleBar4.getBackBtn()) != null) {
                DrawableCompat.setTint(backBtn2.getDrawable(), ResUtilKt.getColor(R.color.white));
            }
        } else {
            TextTitleBar textTitleBar5 = this.n;
            if (textTitleBar5 != null && (backBtn = textTitleBar5.getBackBtn()) != null) {
                backBtn.setImageResource(R.drawable.__res_0x7f083166);
            }
        }
        TextTitleBar textTitleBar6 = this.n;
        if (textTitleBar6 != null) {
            layoutParams = textTitleBar6.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = UIUtils.getStatusBarHeight(getContext());
        }
        TextTitleBar textTitleBar7 = this.n;
        if (textTitleBar7 != null) {
            textTitleBar7.requestLayout();
        }
        TextTitleBar textTitleBar8 = this.n;
        if (textTitleBar8 != null) {
            String string2 = getResources().getString(R.string.__res_0x7f117ff1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(this, 507);
            AppCompatImageView appCompatImageView = new AppCompatImageView(textTitleBar8.getContext());
            appCompatImageView.setImageResource(R.drawable.__res_0x7f083171);
            appCompatImageView.setContentDescription(string2);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) FunctoolsKt.LIZJ(44), 1073741824);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iMakeMeasureSpec, iMakeMeasureSpec);
            layoutParams4.gravity = 8388613;
            layoutParams4.rightMargin = (int) FunctoolsKt.LIZJ(6);
            int iLIZJ = (int) FunctoolsKt.LIZJ(10);
            appCompatImageView.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
            textTitleBar8.addView(appCompatImageView, layoutParams4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(aLambdaS873S0100000_422, 3613));
        }
        if (!this.q && (textTitleBar2 = this.n) != null) {
            ALambdaS873S0100000_42 aLambdaS873S0100000_423 = new ALambdaS873S0100000_42(this, 508);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? titleView = textTitleBar2.getTitleView();
            objectRef.element = titleView;
            titleView.setBackgroundDrawable(textTitleBar2.getContext().getResources().getDrawable(R.drawable.__res_0x7f0851de));
            ((AppCompatTextView) objectRef.element).setTextSize(1, 14.0f);
            String string3 = textTitleBar2.getContext().getString(R.string.__res_0x7f1172c4);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ((TextView) objectRef.element).setText(string3);
            View view7 = (View) objectRef.element;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string3);
            sb2.append(textTitleBar2.getContext().getResources().getString(R.string.__res_0x7f110ec0));
            view7.setContentDescription(sb2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) objectRef.element, new ACListenerS16S0200000_2(aLambdaS873S0100000_423, objectRef, 920));
        }
        final FragmentActivity activity3 = getActivity();
        TextTitleBar textTitleBar9 = this.n;
        if (textTitleBar9 != null) {
            textTitleBar9.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.15sk
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view8) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view8) {
                    if (this.a.g) {
                        Activity activity4 = activity3;
                        if (activity4 != null) {
                            activity4.finish();
                        }
                        Activity activity5 = activity3;
                        if (activity5 != null) {
                            activity5.overridePendingTransition(0, R.anim.bottom_out);
                            return;
                        }
                        return;
                    }
                    Activity activity6 = activity3;
                    if (activity6 == null) {
                        return;
                    }
                    activity6.onBackPressed();
                }
            });
        }
        if (C769702sm.LIZIZ.btnChangeStyleVisible()) {
            UserQRCodeBottomFunctionView userQRCodeBottomFunctionViewUV = uV();
            if (userQRCodeBottomFunctionViewUV != null) {
                ViewExtentionKt.LIZIZ(userQRCodeBottomFunctionViewUV, this.q);
            }
        } else {
            UserQRCodeBottomFunctionView userQRCodeBottomFunctionViewUV2 = uV();
            if (userQRCodeBottomFunctionViewUV2 != null) {
                ViewExtentionKt.LIZIZ(userQRCodeBottomFunctionViewUV2, false);
            }
        }
        if (this.q) {
            C838450Wo4 c838450Wo42 = new C838450Wo4(R.drawable.__res_0x7f0851e5, getString(R.string.__res_0x7f1172c4));
            c838450Wo42.LIZJ = new ALambdaS873S0100000_42(this, 502);
            UserQRCodeBottomFunctionView userQRCodeBottomFunctionViewUV3 = uV();
            if (userQRCodeBottomFunctionViewUV3 != null) {
                userQRCodeBottomFunctionViewUV3.setData(c838450Wo42);
            }
            UserQRCodeBottomFunctionView userQRCodeBottomFunctionViewUV4 = uV();
            if (userQRCodeBottomFunctionViewUV4 != null) {
                Context context2 = userQRCodeBottomFunctionViewUV4.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0851e5);
                if (drawable != null) {
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.white));
                    ImageView imageView = userQRCodeBottomFunctionViewUV4.a;
                    if (imageView != null) {
                        imageView.setImageDrawable(drawableMutate);
                    }
                }
            }
        }
        EventBusWrapper.register(this);
        IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
        if (iAccountUserServiceUserService2 == null || (curUser = iAccountUserServiceUserService2.getCurUser()) == null || (strLIZLLL = C10W6.LIZLLL(curUser)) == null) {
            strLIZLLL = "";
        }
        QRCodeParams qRCodeParams3 = this.c;
        if (qRCodeParams3 != null) {
            qRCodeParams3.setDouyinId(strLIZLLL);
        }
        if (this.l == null) {
            LoadingDialog loadingDialogShow = LoadingDialog.show(getContext(), "");
            this.l = loadingDialogShow;
            if (loadingDialogShow != null) {
                loadingDialogShow.setIndeterminate(false);
            }
            LoadingDialog loadingDialog = this.l;
            if (loadingDialog != null && (window2 = loadingDialog.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
                attributes.y = (((int) FunctoolsKt.LIZJ(269)) - UIUtils.getStatusBarHeight(getContext())) - (UIUtils.getScreenHeight(getContext()) / 2);
            }
            LoadingDialog loadingDialog2 = this.l;
            if (loadingDialog2 != null && (window = loadingDialog2.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            }
        }
        C087U c087u = (C087U) this.f11932t.getValue();
        if (c087u != null) {
            c087u.c = wV();
            c087u.b = SystemClock.elapsedRealtime();
        }
        String strWV3 = wV();
        QRCodeParams qRCodeParams4 = this.c;
        if (qRCodeParams4 != null) {
            str = qRCodeParams4.enterMethod;
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strWV3);
        if (str != null) {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_page_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "mobQRCodePageEnter", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        Observable<C0LXR> observableObserveOn = C0LXO.LIZ.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        C03WC.LIZ(observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS897S0100000_13(this, 628), 90), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 90)), this.u);
        Observable<QRStyleModel> observableObserveOn2 = C0LXO.LIZIZ.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        C03WC.LIZ(observableObserveOn2.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS897S0100000_13(this, 629), 90), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(512), 90)), this.u);
        QRSaveModule qRSaveModule = new QRSaveModule();
        this.v = qRSaveModule;
        View view8 = getView();
        if (view8 != null) {
            userQRCodeBottomFunctionView2 = (UserQRCodeBottomFunctionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._272_res_0x7f0abd6a);
        }
        qRSaveModule.LIZ(this, userQRCodeBottomFunctionView2, (C20700715sg) this.w.getValue());
        QRSaveModule qRSaveModule2 = this.v;
        if (qRSaveModule2 != null) {
            qRSaveModule2.LIZLLL = new ALambdaS873S0100000_42(this, 503);
            qRSaveModule2.LJ = new ALambdaS873S0100000_42(this, BuildConfig.VERSION_CODE);
        }
        C194888116l c194888116lLIZIZ = RelationService.INSTANCE.shareService().LIZIZ(this, false);
        this.x = c194888116lLIZIZ;
        if (c194888116lLIZIZ != null) {
            c194888116lLIZIZ.LIZJ(new ALambdaS844S0100000_13(this, 675), AFLambdaS340S0000000_42.get$arr$(262));
        }
        QRCodeParams qRCodeParams5 = this.c;
        if (qRCodeParams5 != null) {
            this.r.LIZ.observe(getViewLifecycleOwner(), new C2282008q7(new ALambdaS926S0100000_42(this, 470)));
            QrCodeStyleDisplayLooper qrCodeStyleDisplayLooper = this.r;
            qrCodeStyleDisplayLooper.LIZIZ();
            qrCodeStyleDisplayLooper.LJ();
            C20700915si c20700915si2 = this.p;
            if (c20700915si2 != null) {
                c20700915si2.setParams(qRCodeParams5);
            }
            QRPageViewModel qRPageViewModel = (QRPageViewModel) this.s.getValue();
            if (qRPageViewModel != null && (mutableLiveData = qRPageViewModel.d) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C2282008q7(new ALambdaS926S0100000_42(this, 471)));
            }
            QRPageViewModel qRPageViewModel2 = (QRPageViewModel) this.s.getValue();
            if (qRPageViewModel2 != null) {
                qRPageViewModel2.Yk1(qRCodeParams5);
            }
        }
        View view9 = this.f11931m;
        if (view9 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view9, new ALambdaS897S0100000_13(this, 627));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0149, viewGroup, false);
    }
}
