package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C05SO;
import X.C0QY6;
import X.C0TGR;
import X.C0X0R;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1389190m94;
import X.C1389200m95;
import X.C1389290m9E;
import X.C1DRD;
import X.C2268221DjV;
import X.C635802Th;
import X.C681840Qi3;
import X.C759160TjT;
import X.C857903Gs;
import X.InterfaceC1386040m3z;
import X.InterfaceC428000Gjb;
import X.InterfaceC675100QTh;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS25S0200000_12;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0200000_29;
import Y.ACListenerS553S0100000_29;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPlayerService;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PaymentConnectHistoryExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PaymentFreeEnable;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PaymentTipsEnable;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.CreateType;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaidVideoConfigSetting;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ShortVideoPrivilegeInfo;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.qualification.verification.PaymentQualificationVerificationBottomPanel;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentEntranceShowUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.view.RoundedImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creative.ChargeInfoAnchorInfoStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class PaymentInfoSettingActivity extends AmeSSActivity {
    public static final /* synthetic */ int y = 0;
    public final Lazy a;
    public final CoroutineScope b;
    public boolean c;
    public View d;
    public PaymentSettingEnterParam e;
    public int f;
    public final String g;
    public String h;
    public boolean i;
    public PaymentChargePermissionResponse j;
    public boolean k;
    public InterfaceC1386040m3z l;

    /* renamed from: m, reason: collision with root package name */
    public AuthorSettingData f12489m;
    public String n;
    public boolean o;
    public final int p;
    public final int q;
    public final int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final String f12490t;
    public DuxSingleSelectionPanelView u;
    public boolean v;
    public DuxBasicPanel w;
    public final C1389200m95 x;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        F4();
    }

    public final void d4() {
        findViewById(R.id.s83).setVisibility(8);
    }

    public final C1389190m94 j4() {
        return (C1389190m94) this.a.getValue();
    }

    public final String k4() {
        PaymentFreeEnable.LIZ();
        String string = getString(R.string.__res_0x7f116682);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber(this.f12490t, this.x);
    }

    public final void H4() {
        final View viewFindViewById;
        if (PaymentEntranceShowUtils.LIZJ()) {
            viewFindViewById = findViewById(R.id.s8w);
        } else {
            viewFindViewById = findViewById(R.id.s88);
        }
        TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.0m3y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                View contentView;
                View contentView2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup viewGroup = (ViewGroup) this.findViewById(R.id.s83);
                viewGroup.setVisibility(0);
                int[] iArr = new int[2];
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.s8r);
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                View view = viewFindViewById;
                duxWindowAdaptManager.getClass();
                int i = DuxWindowAdaptManager.LJI(view).LIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr);
                int iRoundToInt = i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int width = (iArr[0] - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth() / 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                FrameLayout frameLayout = new FrameLayout(this);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d20b6, frameLayout, true);
                PaymentInfoSettingActivity paymentInfoSettingActivity = this;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                paymentInfoSettingActivity.getClass();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7r);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS41S0200000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, paymentInfoSettingActivity, 29));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s7s);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, paymentInfoSettingActivity, 1062));
                PaymentInfoSettingActivity paymentInfoSettingActivity2 = this;
                C1386130m48 c1386130m48 = new C1386130m48();
                c1386130m48.LIZ.LIZLLL = false;
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LIZ = frameLayout;
                c1386110m46.LJIJ = false;
                c1386110m46.LJJIJ = false;
                c1386110m46.LJJIIJZLJL = false;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060265);
                C1386110m46 c1386110m462 = c1386130m48.LIZ;
                c1386110m462.LJJIIZI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                c1386110m462.LJIIIZ = 48;
                c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGInput));
                C1386110m46 c1386110m463 = c1386130m48.LIZ;
                c1386110m463.LIZIZ = -1L;
                c1386110m463.LJFF = true;
                c1386110m463.LJI = -width;
                int i2 = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                C1386110m46 c1386110m464 = c1386130m48.LIZ;
                c1386110m464.LJII = i2;
                c1386110m464.LJIIIIZZ = (iRoundToInt / 2) - 20;
                c1386110m464.LJ = false;
                c1386110m464.LJJIJIIJIL = true;
                paymentInfoSettingActivity2.l = CreativeStylePopoverFactory.LIZ(paymentInfoSettingActivity2, 1677, c1386130m48);
                InterfaceC1386040m3z interfaceC1386040m3z = this.l;
                if (interfaceC1386040m3z != null && (contentView2 = interfaceC1386040m3z.getContentView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id._0ly_res_0x7f0aad46)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iRoundToInt;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                    }
                }
                InterfaceC1386040m3z interfaceC1386040m3z2 = this.l;
                if (interfaceC1386040m3z2 != null && (contentView = interfaceC1386040m3z2.getContentView()) != null) {
                    contentView.setVisibility(0);
                }
                InterfaceC1386040m3z interfaceC1386040m3z3 = this.l;
                if (interfaceC1386040m3z3 != null) {
                    Intrinsics.checkNotNull(viewGroup);
                    interfaceC1386040m3z3.LJFF(viewGroup);
                }
            }
        });
    }

    public final void Y3() {
        View view;
        View view2 = this.d;
        if (view2 != null) {
            view2.setEnabled(a4());
        }
        PaymentSettingEnterParam paymentSettingEnterParam = this.e;
        if (paymentSettingEnterParam != null && paymentSettingEnterParam.w && (view = this.d) != null) {
            view.setEnabled(o4());
        }
    }

    public final String h4() {
        int i;
        if (PaymentFreeEnable.LIZ()) {
            i = R.string.__res_0x7f116672;
        } else {
            i = R.string.__res_0x7f116685;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String l4() {
        int i;
        if (PaymentFreeEnable.LIZ()) {
            i = R.string.__res_0x7f116698;
        } else {
            i = R.string.__res_0x7f116686;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.v = false;
        Y3();
    }

    public final boolean w4() {
        if (j4().l) {
            CreativeStyleToastFactory.LIZLLL(this, "暂不支持修改", CreativeStyleToastFactory.ToastScene.PUBLISH);
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pay.pay8", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.pay.pay8", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0m95] */
    public PaymentInfoSettingActivity() {
        NLEPlayerService.LIZ.getClass();
        NLEPlayerService.Companion.LIZIZ.getValue().LIZIZ();
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 677));
        this.b = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        this.f = 2;
        this.g = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        this.h = "0";
        this.p = 1;
        this.q = 2;
        this.r = 3;
        this.s = 1;
        this.f12490t = "vip_paid_content_enable_video";
        this.x = new JsEventSubscriber() { // from class: X.0m95
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                C0FWI c0fwi;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                PaymentInfoSettingActivity paymentInfoSettingActivity = this.a;
                paymentInfoSettingActivity.i = true;
                PaymentChargePermissionResponse paymentChargePermissionResponse = paymentInfoSettingActivity.j;
                if (paymentChargePermissionResponse != null) {
                    paymentChargePermissionResponse.setVipFeedTag(1L);
                }
                PaymentInfoSettingActivity paymentInfoSettingActivity2 = this.a;
                PaymentSettingEnterParam paymentSettingEnterParam = paymentInfoSettingActivity2.e;
                if (paymentSettingEnterParam != null) {
                    paymentSettingEnterParam.z = true;
                }
                DuxSingleSelectionPanelView duxSingleSelectionPanelView = paymentInfoSettingActivity2.u;
                if (duxSingleSelectionPanelView != null) {
                    C839350WpW c839350WpW = new C839350WpW(paymentInfoSettingActivity2.getString(R.string.__res_0x7f116682), this.a.getString(R.string.__res_0x7f116683), Boolean.FALSE, null, 37);
                    DuxSelectionPanelItemView duxSelectionPanelItemView = (DuxSelectionPanelItemView) CollectionsKt___CollectionsKt.getOrNull(duxSingleSelectionPanelView.k, 1);
                    if (duxSelectionPanelItemView != null && (c0fwi = (C0FWI) CollectionsKt___CollectionsKt.getOrNull(duxSingleSelectionPanelView.p, 1)) != null) {
                        c0fwi.LIZ(duxSingleSelectionPanelView.c, duxSelectionPanelItemView, c839350WpW);
                    }
                }
                this.a.j4().f3301m.postValue(Boolean.TRUE);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        if (j4().l) {
            View viewFindViewById = findViewById(R.id.s7y);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            View viewFindViewById2 = findViewById(R.id.s7z);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            View viewFindViewById3 = findViewById(R.id.s70);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            View viewFindViewById4 = findViewById(R.id.s88);
            View viewFindViewById5 = findViewById(R.id.s87);
            View viewFindViewById6 = findViewById(R.id.s8w);
            viewFindViewById.setAlpha(0.3f);
            viewFindViewById2.setAlpha(0.3f);
            viewFindViewById3.setAlpha(0.3f);
            viewFindViewById4.setAlpha(0.3f);
            viewFindViewById5.setAlpha(0.3f);
            viewFindViewById6.setAlpha(0.3f);
        }
    }

    public final boolean q4() {
        String str;
        if (j4().l) {
            String value = j4().c.getValue();
            PaymentSettingEnterParam paymentSettingEnterParam = this.e;
            if (paymentSettingEnterParam != null) {
                str = paymentSettingEnterParam.b;
            } else {
                str = null;
            }
            return !Intrinsics.areEqual(value, str);
        }
        return !Intrinsics.areEqual(j4().c.getValue(), getString(R.string.__res_0x7f11667b, AccountProxyService.userService().getCurUser().getNickname()));
    }

    public final void F4() {
        if (a4() && o4()) {
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = getString(R.string.__res_0x7f11666c);
            c1drd.LIZIZ(getString(R.string.__res_0x7f11666b), new DialogInterface.OnClickListener() { // from class: X.0m99
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            c1drd.LIZ(getString(R.string.__res_0x7f11666a), new ACListenerS553S0100000_29(this, 4));
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(this, 1817, c1drd);
            TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
            if (textViewLIZ != null) {
                textViewLIZ.setTextSize(17);
            }
            TextView textViewLIZ2 = interfaceC428000GjbLIZ.LIZ();
            if (textViewLIZ2 != null) {
                textViewLIZ2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(interfaceC428000GjbLIZ.getContext(), R.color.TextReverse));
            }
            TextView textViewLIZ3 = interfaceC428000GjbLIZ.LIZ();
            if (textViewLIZ3 != null) {
                C0X0R.LIZJ(textViewLIZ3);
            }
            Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
            if (buttonLIZLLL != null) {
                C0X0R.LIZJ(buttonLIZLLL);
            }
            Button buttonLIZLLL2 = interfaceC428000GjbLIZ.LIZLLL();
            if (buttonLIZLLL2 != null) {
                buttonLIZLLL2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(interfaceC428000GjbLIZ.getContext(), R.color.TextReverse));
            }
            Button buttonLIZLLL3 = interfaceC428000GjbLIZ.LIZLLL();
            if (buttonLIZLLL3 != null) {
                buttonLIZLLL3.setTextSize(15);
            }
            Button buttonLIZJ = interfaceC428000GjbLIZ.LIZJ();
            if (buttonLIZJ != null) {
                C0X0R.LIZJ(buttonLIZJ);
            }
            Button buttonLIZJ2 = interfaceC428000GjbLIZ.LIZJ();
            if (buttonLIZJ2 != null) {
                buttonLIZJ2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(interfaceC428000GjbLIZ.getContext(), R.color.TextReverse));
            }
            Button buttonLIZJ3 = interfaceC428000GjbLIZ.LIZJ();
            if (buttonLIZJ3 != null) {
                buttonLIZJ3.setTextSize(15);
            }
            interfaceC428000GjbLIZ.show();
            return;
        }
        finish();
    }

    public final boolean a4() {
        String value;
        boolean z;
        String value2;
        if (j4().l) {
            PaymentSettingEnterParam paymentSettingEnterParam = this.e;
            if (paymentSettingEnterParam == null || j4().o != paymentSettingEnterParam.l) {
                return true;
            }
            return false;
        }
        if ((PaymentEntranceShowUtils.LIZJ() && ((value2 = j4().a.getValue()) == null || value2.length() == 0)) || (value = j4().c.getValue()) == null || value.length() == 0 || j4().f <= 0) {
            return false;
        }
        if (j4().r != TrialTimeType.CLOSE && j4().o <= 0) {
            return false;
        }
        try {
            String value3 = j4().d.getValue();
            if (value3 != null && value3.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String value4 = j4().d.getValue();
                if (value4 == null) {
                    value4 = "";
                }
                if (new File(value4).exists()) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return true;
                }
            }
            j4().d.postValue("");
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pay.pay8", "chopsta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return true;
        }
    }

    public final boolean o4() {
        List<? extends ChargeInfoAnchorInfoStruct> list;
        PaymentSettingEnterParam paymentSettingEnterParam = this.e;
        if (paymentSettingEnterParam == null || !Intrinsics.areEqual(paymentSettingEnterParam.b, j4().c.getValue()) || !Intrinsics.areEqual(paymentSettingEnterParam.d, j4().e.getValue()) || !Intrinsics.areEqual(paymentSettingEnterParam.c, j4().d.getValue()) || !Intrinsics.areEqual(paymentSettingEnterParam.f, j4().g.getValue())) {
            return true;
        }
        PaymentSettingEnterParam paymentSettingEnterParam2 = this.e;
        Set set = null;
        if (paymentSettingEnterParam2 != null && paymentSettingEnterParam2.x != null) {
            if (paymentSettingEnterParam2 != null && (list = paymentSettingEnterParam2.x) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ChargeInfoAnchorInfoStruct) it.next()).getItemId());
                }
                set = CollectionsKt___CollectionsKt.toSet(arrayList);
            }
            if (!Intrinsics.areEqual(set, j4().B.getValue())) {
                return true;
            }
        }
        return false;
    }

    public final void t4() {
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(AFLambdaS413S0000000_53.get$arr$(335));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(this, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        } else {
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LJ(3);
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
            c681840Qi3.LJIJ("upload_entrance");
            c681840Qi3.LJFF(0, 1);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", false);
            bundleLIZLLL.putBoolean("key_choose_cover_distinguish_direction", true);
            bundleLIZLLL.putInt("key_choose_cover_landscape_min_w", 800);
            bundleLIZLLL.putInt("key_choose_cover_landscape_min_h", 448);
            bundleLIZLLL.putInt("key_choose_cover_portrait_min_w", 640);
            bundleLIZLLL.putInt("key_choose_cover_portrait_min_h", 854);
            C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(this, bundleLIZLLL, 101);
        }
        CreativeMonitorExperiment.LJII("paidvideo_edit_sub_page_show", new ALambdaS128S1100000_2(this, "cover_page", 12));
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0346  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B4() {
        /*
            Method dump skipped, instructions count: 895
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity.B4():void");
    }

    public final void r4(String str) {
        CreativeMonitorExperiment.LJII("paidvideo_edit_page_click", new ALambdaS128S1100000_2(this, str, 11));
    }

    public final void c4(int i) {
        if (!this.k) {
            this.k = true;
            ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.0m98
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k = false;
                }
            });
            BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$getPermission$1(this, false, i, false, null), 3, null);
        } else {
            PaymentChargePermissionResponse paymentChargePermissionResponse = this.j;
            if (paymentChargePermissionResponse == null) {
                return;
            }
            n4(paymentChargePermissionResponse, i);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$onActivityResult$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {973}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$onActivityResult$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Uri> $uri;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<Uri> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uri = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentInfoSettingActivity.this.new AnonymousClass1(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                String strConvertUriToPath = BdFileUtils.convertUriToPath(PaymentInfoSettingActivity.this, this.$uri.element);
                if (strConvertUriToPath != null && strConvertUriToPath.length() != 0 && (!false) && strConvertUriToPath != null) {
                    PaymentInfoSettingActivity paymentInfoSettingActivity = PaymentInfoSettingActivity.this;
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    PaymentInfoSettingActivity$onActivityResult$1$2$1 paymentInfoSettingActivity$onActivityResult$1$2$1 = new PaymentInfoSettingActivity$onActivityResult$1$2$1(paymentInfoSettingActivity, strConvertUriToPath, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, paymentInfoSettingActivity$onActivityResult$1$2$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean Z3(AuthorSettingData authorSettingData) {
        PaidVideoConfigSetting paidVideoConfig;
        PaidVideoConfigSetting paidVideoConfig2;
        PaidVideoConfigSetting paidVideoConfig3;
        PaidVideoConfigSetting paidVideoConfig4;
        String productTitle;
        PaymentSettingEnterParam paymentSettingEnterParam = this.e;
        if ((paymentSettingEnterParam == null || !paymentSettingEnterParam.u) && authorSettingData != null && authorSettingData.getPaidVideoConfig() != null && (((paidVideoConfig = authorSettingData.getPaidVideoConfig()) == null || paidVideoConfig.getPrice() >= 0) && (((paidVideoConfig2 = authorSettingData.getPaidVideoConfig()) == null || paidVideoConfig2.getTrialStartTime() >= 0) && (((paidVideoConfig3 = authorSettingData.getPaidVideoConfig()) == null || paidVideoConfig3.getTrialTime() >= 0) && (paidVideoConfig4 = authorSettingData.getPaidVideoConfig()) != null && (productTitle = paidVideoConfig4.getProductTitle()) != null && productTitle.length() != 0)))) {
            return true;
        }
        return false;
    }

    public final void v4(C05SO c05so) {
        DialogFragment paymentSettingKeyboardFragment;
        String str = c05so.LIZ;
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(32);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        DialogFragment dialogFragment = (DialogFragment) supportFragmentManager.findFragmentByTag(str);
        View viewFindViewById = findViewById(R.id.s8n);
        if (dialogFragment != null) {
            if (viewFindViewById != null) {
                j4().h.postValue(c05so);
                Dialog dialog = dialogFragment.getDialog();
                if (dialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                    return;
                }
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(dialogFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        if (Intrinsics.areEqual(str, getString(R.string.__res_0x7f11667c))) {
            paymentSettingKeyboardFragment = new PriceSettingPanelFragment();
        } else {
            paymentSettingKeyboardFragment = new PaymentSettingKeyboardFragment();
        }
        j4().h.postValue(c05so);
        paymentSettingKeyboardFragment.show(supportFragmentManager, str);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SubscribePrivilegeInfoResponse subscribePrivilegeInfoResponse;
        SubscribePrivilegeInfoData data;
        ShortVideoPrivilegeInfo shortVideoInfo;
        PaymentSettingEnterParam paymentSettingEnterParam;
        String string;
        final DuxImageView duxImageView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        Set<String> mutableSet;
        List<? extends ChargeInfoAnchorInfoStruct> list;
        int i;
        String str;
        Integer value;
        TrialTimeType trialTimeType;
        int i2;
        String name = PaymentInfoSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0136);
        StatusBarUtils.setTransparentSystemUI(this);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        ((MaxHeightScrollView) findViewById(R.id.s80)).setMaxHeight(UIUtils.getScreenHeight(this) - ((int) UIUtils.dip2Px(this, 241.0f)));
        View viewFindViewById = findViewById(R.id.s7x);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RoundedImageView roundedImageView = (RoundedImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.s7y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        j4().d.observe(this, new C857903Gs(new ALambdaS502S0200000_29(this, roundedImageView, 70)));
        roundedImageView.setRadius(UIUtils.dip2Px(this, 12.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS25S0200000_12(viewFindViewById2, this, 29));
        View viewFindViewById3 = findViewById(R.id.s88);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById3, R.id.s8s)).setText(getString(R.string.__res_0x7f116695));
        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById3, R.id.s8p)).setImageResource(R.drawable.__res_0x7f082dec);
        j4().c.observe(this, new C857903Gs(new ALambdaS502S0200000_29(this, (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById3, R.id.s8r), 73)));
        Intrinsics.checkNotNull(viewFindViewById3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 1066));
        View viewFindViewById4 = findViewById(R.id.s87);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById4, R.id.s8s)).setText(getString(R.string.__res_0x7f116693));
        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById4, R.id.s8p)).setImageResource(R.drawable.__res_0x7f082e9d);
        j4().e.observe(this, new C857903Gs(new ALambdaS502S0200000_29(this, (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById4, R.id.s8r), 72)));
        Intrinsics.checkNotNull(viewFindViewById4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS16S0200000_2(viewFindViewById4, this, 1065));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById4, R.id.s8o);
        if (PaymentEntranceShowUtils.LIZJ()) {
            j4().b.observe(this, new C857903Gs(new ALambdaS252S0300000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewFindViewById4, this, 20)));
        }
        if (PaymentFreeEnable.LIZ() ? !((subscribePrivilegeInfoResponse = PaymentEntranceShowUtils.LIZ) == null || (data = subscribePrivilegeInfoResponse.getData()) == null || (shortVideoInfo = data.getShortVideoInfo()) == null || !shortVideoInfo.isVipOpen()) : PaymentEntranceShowUtils.LIZJ()) {
            EventCenter.registerJsEventSubscriber(this.f12490t, this.x);
            View viewFindViewById5 = findViewById(R.id.s8w);
            Intrinsics.checkNotNull(viewFindViewById5);
            UtilityKotlinExtentionsKt.setVisibilityVisible(viewFindViewById5);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById5, R.id.s8s)).setText(getString(R.string.__res_0x7f116684));
            ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById5, R.id.s8p)).setImageResource(R.drawable.__res_0x7f083008);
            j4().a.observe(this, new C857903Gs(new ALambdaS502S0200000_29((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById5, R.id.s8r), this, 69)));
            j4().b.observe(this, new C857903Gs(new ALambdaS886S0100000_2(this, 357)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS16S0200000_2(viewFindViewById5, new ALambdaS913S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 1061));
        }
        View viewFindViewById6 = findViewById(R.id.s7v);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS16S0200000_2(viewFindViewById6, this, 1059));
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.s84).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = StatusBarUtil.getStatusBarHeight() + ((int) UIUtils.dip2Px(this, 10.0f));
        Parcelable parcelableExtra = getIntent().getParcelableExtra("enter_param");
        if (parcelableExtra instanceof PaymentSettingEnterParam) {
            paymentSettingEnterParam = (PaymentSettingEnterParam) parcelableExtra;
        } else {
            paymentSettingEnterParam = null;
        }
        this.e = paymentSettingEnterParam;
        if (paymentSettingEnterParam != null) {
            if (paymentSettingEnterParam.s) {
                if (PaymentEntranceShowUtils.LIZJ()) {
                    j4().a.postValue(l4());
                    j4().b.postValue(1);
                    this.s = this.r;
                } else {
                    j4().b.postValue(0);
                    this.s = this.p;
                }
            }
            if (!paymentSettingEnterParam.s && PaymentEntranceShowUtils.LIZJ()) {
                if (paymentSettingEnterParam.a) {
                    j4().a.postValue(l4());
                    j4().b.postValue(1);
                    this.s = this.r;
                } else if (paymentSettingEnterParam.z && paymentSettingEnterParam.y) {
                    j4().a.postValue(k4());
                    j4().b.postValue(2);
                    this.s = this.q;
                } else {
                    j4().a.postValue(h4());
                    j4().b.postValue(0);
                    this.s = this.p;
                }
            }
            j4().d.postValue(paymentSettingEnterParam.c);
            j4().e.postValue(paymentSettingEnterParam.d);
            j4().c.postValue(paymentSettingEnterParam.b);
            j4().g.postValue(paymentSettingEnterParam.f);
            C635802Th.LIZ(j4().p, Integer.valueOf(paymentSettingEnterParam.l));
            j4().x = paymentSettingEnterParam.g;
            j4().y = paymentSettingEnterParam.h;
            if (j4().x >= 0) {
                j4().z = j4().x;
            }
            if (j4().y >= 0) {
                j4().A = j4().y;
            }
            C1389190m94 c1389190m94J4 = j4();
            int i3 = paymentSettingEnterParam.k;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        trialTimeType = TrialTimeType.RECOMMEND;
                    } else {
                        trialTimeType = TrialTimeType.CLOSE;
                    }
                } else {
                    trialTimeType = TrialTimeType.CUSTOM;
                }
            } else {
                trialTimeType = TrialTimeType.RECOMMEND;
            }
            c1389190m94J4.al1(trialTimeType);
            j4().f3302t = paymentSettingEnterParam.j;
            j4().o = paymentSettingEnterParam.l;
            if (paymentSettingEnterParam.i.length() > 0) {
                j4().s = new NLEPreviewData(paymentSettingEnterParam.i, 13);
            }
            j4().f = paymentSettingEnterParam.e;
            j4().j = paymentSettingEnterParam.r;
            C1389190m94 c1389190m94J42 = j4();
            String str2 = paymentSettingEnterParam.f12491m;
            c1389190m94J42.getClass();
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1389190m94J42.k = str2;
            j4().getClass();
            j4().l = paymentSettingEnterParam.u;
            C1389190m94 c1389190m94J43 = j4();
            String str3 = paymentSettingEnterParam.v;
            if (str3 == null) {
                str3 = "";
            }
            c1389190m94J43.getClass();
            c1389190m94J43.C = str3;
            this.h = paymentSettingEnterParam.f12492t;
            BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$checkGuideHintView$1(this, paymentSettingEnterParam.o, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$checkGuideDialog$1(this, paymentSettingEnterParam.p, null), 3, null);
            String str4 = paymentSettingEnterParam.n;
            SpannableString spannableString = new SpannableString(getString(R.string.__res_0x7f116687));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1389290m9E(this, str4), 6, 18, 18);
            TextView textView = (TextView) findViewById(R.id.s8z);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.transparent));
            Intrinsics.checkNotNull(textView);
            ViewExtentionKt.LIZIZ(textView, !j4().l);
            DuxCheckBox duxCheckBox = (DuxCheckBox) findViewById(R.id.s7w);
            Intrinsics.checkNotNull(duxCheckBox);
            ViewExtentionKt.LIZIZ(duxCheckBox, !j4().l);
            BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$bindPrivacyView$2(this, duxCheckBox, null), 3, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBox, new ACListenerS40S0100000_2(this, 3939));
            duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0m97
                @Override // X.InterfaceC675100QTh
                public final void LIZ(DuxCheckBox buttonView, boolean z) {
                    Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                    PaymentInfoSettingActivity paymentInfoSettingActivity = this.LIZ;
                    paymentInfoSettingActivity.c = z;
                    if (z) {
                        paymentInfoSettingActivity.Y3();
                    }
                }
            });
            View viewFindViewById7 = findViewById(R.id.s86);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById7, R.id.s8u);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            UtilityKotlinExtentionsKt.setVisibilityGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById7, R.id.s8s)).setText(getString(R.string.__res_0x7f116692));
            ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById7, R.id.s8p)).setImageResource(R.drawable.__res_0x7f082ac7);
            DuxTextView duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById7, R.id.s8r);
            if (PreviewTimeConfigStyle.LIZ()) {
                i2 = (int) (j4().y - j4().x);
            } else {
                i2 = j4().o;
            }
            if (j4().bl1(i2) && j4().r != TrialTimeType.CLOSE) {
                j4().g.postValue(C0QY6.LIZ(i2));
            } else if (j4().r == TrialTimeType.CLOSE) {
                j4().g.postValue("已关闭");
            } else {
                j4().g.postValue("");
            }
            j4().g.observe(this, new C857903Gs(new ALambdaS502S0200000_29(duxTextView4, this, 71)));
            Intrinsics.checkNotNull(viewFindViewById7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById7, new ACListenerS16S0200000_2(viewFindViewById7, this, 1063));
            j4().q.observe(this, new C857903Gs(new ALambdaS886S0100000_2(this, 358)));
        }
        View viewFindViewById8 = findViewById(R.id.s8v);
        DuxTextView duxTextView5 = (DuxTextView) viewFindViewById8;
        if (j4().l) {
            string = getString(R.string.__res_0x7f11667e);
        } else {
            PaymentSettingEnterParam paymentSettingEnterParam2 = this.e;
            if (paymentSettingEnterParam2 != null && paymentSettingEnterParam2.w) {
                string = getString(R.string.__res_0x7f11667e);
            } else {
                string = getString(R.string.__res_0x7f116680);
            }
        }
        duxTextView5.setText(string);
        Intrinsics.checkNotNull(duxTextView5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ACListenerS41S0200000_29(duxTextView5, this, 28));
        this.d = viewFindViewById8;
        final View viewFindViewById9 = findViewById(R.id.s85);
        if (viewFindViewById9 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById9, R.id.s8p);
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById9, R.id.s8s);
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById9, R.id.s8q);
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById9, R.id.s8r);
        } else {
            duxImageView = null;
            duxTextView = null;
            duxTextView2 = null;
            duxTextView3 = null;
        }
        Lazy lazy = PaymentConnectHistoryExperiment.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue() && (value = j4().b.getValue()) != null && value.intValue() == 0 && !j4().l) {
            X3(viewFindViewById9, this, duxImageView, duxTextView, duxTextView2, duxTextView3);
        } else {
            Intrinsics.checkNotNull(viewFindViewById9);
            ViewExtensionsKt.makeGone(viewFindViewById9);
            Set<String> value2 = j4().B.getValue();
            if (value2 != null) {
                value2.clear();
            }
            if (((Boolean) lazy.getValue()).booleanValue()) {
                Set<String> value3 = j4().B.getValue();
                if (value3 != null) {
                    value3.clear();
                }
                MutableLiveData<Set<String>> mutableLiveData = j4().B;
                PaymentSettingEnterParam paymentSettingEnterParam3 = this.e;
                if (paymentSettingEnterParam3 != null && (list = paymentSettingEnterParam3.x) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ChargeInfoAnchorInfoStruct) it.next()).getItemId());
                    }
                    mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
                } else {
                    mutableSet = null;
                }
                mutableLiveData.setValue(mutableSet);
                MutableLiveData<Integer> mutableLiveData2 = j4().b;
                if (mutableLiveData2 != null) {
                    final DuxTextView duxTextView6 = duxTextView2;
                    final DuxTextView duxTextView7 = duxTextView3;
                    final DuxTextView duxTextView8 = duxTextView;
                    mutableLiveData2.observe(this, new C857903Gs(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$bindConnectToHistory$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            Integer num2 = num;
                            if (num2 != null) {
                                if (num2.intValue() == 1) {
                                    View view = viewFindViewById9;
                                    Intrinsics.checkNotNull(view);
                                    ViewExtensionsKt.makeGone(view);
                                    Set<String> value4 = this.j4().B.getValue();
                                    if (value4 != null) {
                                        value4.clear();
                                    }
                                } else if (num2.intValue() == 0) {
                                    PaymentInfoSettingActivity.X3(viewFindViewById9, this, duxImageView, duxTextView8, duxTextView6, duxTextView7);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }));
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$getConfig$1(this, null), 3, null);
        PaymentSettingEnterParam paymentSettingEnterParam4 = this.e;
        if (paymentSettingEnterParam4 != null && (str = paymentSettingEnterParam4.q) != null && str.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$getMusicCheck$1(this, null), 3, null);
        }
        DuxTextView duxTextView9 = (DuxTextView) findViewById(R.id.s81);
        PaymentSettingEnterParam paymentSettingEnterParam5 = this.e;
        if (paymentSettingEnterParam5 != null && paymentSettingEnterParam5.s) {
            i = R.string.__res_0x7f11668e;
        } else {
            i = R.string.__res_0x7f116674;
        }
        duxTextView9.setText(getString(i));
        if (j4().l) {
            C759160TjT.LIZ(duxTextView9);
        }
        Intrinsics.checkNotNull(duxTextView9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView9, new ACListenerS41S0200000_29(duxTextView9, this, 27));
        if (PaymentTipsEnable.LIZ()) {
            PaymentSettingEnterParam paymentSettingEnterParam6 = this.e;
            if (paymentSettingEnterParam6 != null && paymentSettingEnterParam6.u) {
                d4();
            } else {
                Keva keva = PaymentApiHelper.LIZ;
                PaymentApiHelper.LIZ(new ALambdaS913S0100000_29(this, 512), new ALambdaS833S0100000_2(this, 406));
            }
            Keva keva2 = PaymentApiHelper.LIZ;
            if (!keva2.getBoolean("count_key", false)) {
                keva2.storeBoolean("count_key", true);
                BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new PaymentInfoSettingActivity$getPermission$1(this, true, this.s, false, null), 3, null);
                final View viewFindViewById10 = findViewById(R.id.s82);
                TimonTransmit.android_view_View_post(viewFindViewById10, new Runnable() { // from class: X.0m40
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PaymentInfoSettingActivity paymentInfoSettingActivity = this;
                        C1386130m48 c1386130m48 = new C1386130m48();
                        C1386110m46 c1386110m46 = c1386130m48.LIZ;
                        c1386110m46.LIZLLL = true;
                        c1386110m46.LJIJ = false;
                        c1386110m46.LJJIJ = true;
                        c1386110m46.LJJIIJZLJL = true;
                        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.ConstTextInverse));
                        c1386130m48.LIZ.LJJIIZI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060265);
                        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0601d2));
                        c1386130m48.LIZ.LJFF = true;
                        c1386130m48.LIZ.LJIIL = ContextCompat.getString(this, R.string.__res_0x7f11668f);
                        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(paymentInfoSettingActivity, 1677, c1386130m48);
                        View view = viewFindViewById10;
                        Intrinsics.checkNotNull(view);
                        interfaceC1386040m3zLIZ.LJIIIIZZ(view);
                    }
                });
            }
            View viewFindViewById11 = findViewById(R.id.s82);
            Intrinsics.checkNotNull(viewFindViewById11);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById11, new ACListenerS16S0200000_2(viewFindViewById11, this, 1067));
        } else {
            d4();
            View viewFindViewById12 = findViewById(R.id.s82);
            Intrinsics.checkNotNull(viewFindViewById12);
            UtilityKotlinExtentionsKt.setVisibilityGone(viewFindViewById12);
        }
        if (!PaymentTipsEnable.LIZ()) {
            CreativeMonitorExperiment.LJII("paidvideo_edit_page_show", new ALambdaS886S0100000_2(this, 361));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PaymentInfoSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void E4(DuxTextView duxTextView, Function0 function0) {
        Integer value;
        PaymentSettingEnterParam paymentSettingEnterParam;
        if (((Boolean) function0.invoke()).booleanValue() && ((((value = j4().b.getValue()) != null && value.intValue() == 0) || j4().b.getValue() == null) && (paymentSettingEnterParam = this.e) != null && (paymentSettingEnterParam.w || paymentSettingEnterParam.u))) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060187));
        } else {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextSecondary));
        }
    }

    public final void n4(PaymentChargePermissionResponse paymentChargePermissionResponse, int i) {
        Integer create = paymentChargePermissionResponse.getCreate();
        int value = CreateType.NO.getValue();
        if (create != null && create.intValue() == value) {
            PaymentQualificationVerificationBottomPanel paymentQualificationVerificationBottomPanel = new PaymentQualificationVerificationBottomPanel();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            HashMap<String, String> map = j4().j;
            if (map == null) {
                map = new HashMap<>();
            }
            paymentQualificationVerificationBottomPanel.showPanel(supportFragmentManager, "", new C0TGR(paymentChargePermissionResponse, map, false));
            return;
        }
        int value2 = CreateType.YES.getValue();
        if (create == null || create.intValue() != value2) {
            return;
        }
        if (i == this.q) {
            Long vipFeedTag = paymentChargePermissionResponse.getVipFeedTag();
            if (vipFeedTag != null && vipFeedTag.longValue() == 1) {
                this.i = true;
                PaymentSettingEnterParam paymentSettingEnterParam = this.e;
                if (paymentSettingEnterParam != null) {
                    paymentSettingEnterParam.z = true;
                }
                j4().a.postValue(k4());
                j4().b.postValue(2);
                return;
            }
            if (this.v) {
                return;
            }
            SmartRouter.buildRoute(this, String.valueOf(paymentChargePermissionResponse.getVipSchema())).open();
            this.v = true;
            return;
        }
        this.i = true;
        j4().a.postValue(h4());
        j4().b.postValue(0);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, android.net.Uri] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ArrayList parcelableArrayListExtra;
        MediaModel mediaModel;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("PaymentInfoSettingActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 101 && intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data")) != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if ((!parcelableArrayListExtra.isEmpty()) && (mediaModel = (MediaModel) parcelableArrayListExtra.get(0)) != null && !TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                objectRef.element = Uri.parse(mediaModel.getFileLocalUriPath());
            }
            BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new AnonymousClass1(objectRef, null), 3, null);
        }
        SceneContextTracker.pop(zPush);
    }

    public static final void X3(View view, PaymentInfoSettingActivity paymentInfoSettingActivity, DuxImageView duxImageView, DuxTextView duxTextView, DuxTextView duxTextView2, DuxTextView duxTextView3) {
        Integer numValueOf;
        Intrinsics.checkNotNull(view);
        ViewExtensionsKt.LJIIIIZZ(view);
        CreativeMonitorExperiment.LJII("relate_history_panel_show", new ALambdaS886S0100000_2(paymentInfoSettingActivity, 355));
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f082f4e);
        }
        if (duxTextView != null) {
            duxTextView.setText(paymentInfoSettingActivity.getString(R.string.__res_0x7f116678));
        }
        if (duxTextView2 != null) {
            duxTextView2.setText(paymentInfoSettingActivity.getString(R.string.__res_0x7f116677));
        }
        Set<String> value = paymentInfoSettingActivity.j4().B.getValue();
        if (value != null && !value.isEmpty()) {
            if (duxTextView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已绑定");
                Set<String> value2 = paymentInfoSettingActivity.j4().B.getValue();
                if (value2 != null) {
                    numValueOf = Integer.valueOf(value2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append((char) 20010);
                duxTextView3.setText(StringBuilderCache.release(sb));
            }
        } else if (duxTextView3 != null) {
            duxTextView3.setText(paymentInfoSettingActivity.getString(R.string.__res_0x7f116676));
        }
        paymentInfoSettingActivity.j4().B.observe(paymentInfoSettingActivity, new C857903Gs(new ALambdaS502S0200000_29(paymentInfoSettingActivity, duxTextView3, 68)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, paymentInfoSettingActivity, 1060));
    }
}
