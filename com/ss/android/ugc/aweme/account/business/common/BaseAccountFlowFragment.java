package com.ss.android.ugc.aweme.account.business.common;

import X.C0V48;
import X.C0V5P;
import X.C0V8G;
import X.C0VA9;
import X.C0VB8;
import X.C0VD0;
import X.C0VD8;
import X.C0VDD;
import X.C0VJ6;
import X.C0VLE;
import X.C1254780ieH;
import X.C19839812d7;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C797840VBj;
import X.C807920Vfv;
import X.InterfaceC797910VBq;
import X.InterfaceC798150VCo;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.authorize.AuthorizeFragment;
import com.ss.android.ugc.aweme.account.business.lark.LarkAuthCodeLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputSmsFragmentV2;
import com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.qrcode.paddialog.QrCodeLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.KeyBoardAnimation;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legou.biz.api.material.ILegouLoginBtmService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseAccountFlowFragment extends Fragment implements C0VDD, SceneInterface {
    public static final /* synthetic */ int K = 0;
    public AccountHeaderView A;
    public View B;
    public View C;
    public C0VD8 E;
    public KeyBoardAnimation F;
    public C0VLE G;

    /* renamed from: J, reason: collision with root package name */
    public Observer<BreakPointUpdate> f8383J;
    public boolean s;
    public View w;
    public TextView x;
    public TextView y;
    public View z;
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 114));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 260));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 261));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 262));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 113));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 110));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(180));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8384m = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 108));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 263));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 112));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 849));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(181));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 66));

    /* renamed from: t, reason: collision with root package name */
    public boolean f8385t = true;
    public int u = 1;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 173));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 111));
    public boolean H = true;
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 109));

    public View AV() {
        return null;
    }

    public void GV() {
    }

    public Integer HV() {
        return null;
    }

    public boolean KV() {
        return this instanceof QrCodeLoginPadFragment;
    }

    public int OV() {
        return -1;
    }

    public boolean PV() {
        return this instanceof LarkAuthCodeLoginFragment;
    }

    public void UV(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public abstract String VV();

    public abstract String getFragmentName();

    public int getLayout() {
        return 0;
    }

    public String getPanelType() {
        return "fullscreen";
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment";
    }

    public String getSceneSimpleName() {
        return "BaseAccountFlowFragment";
    }

    public String getSuggestMethod() {
        return "";
    }

    public boolean onBackPressed() {
        return this instanceof PushVerifyLoginPadFragment;
    }

    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    public boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // X.C0VDD
    public final void onKeyboardHeightChanged(int i, int i2) {
    }

    public abstract void showErrorToast(String str);

    public void startCountDown(int i, int i2) {
    }

    public void uV(C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public void vV(C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public Function0<Unit> zV() {
        return null;
    }

    public boolean TV() {
        return this.H;
    }

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
    }

    public final InterfaceC797910VBq BV() {
        return (InterfaceC797910VBq) this.D.getValue();
    }

    public final C0VB8 CV() {
        return (C0VB8) this.v.getValue();
    }

    public final Step EV() {
        return (Step) this.e.getValue();
    }

    public final String FV() {
        return (String) this.r.getValue();
    }

    public Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.UNKNOWN, RightAreaType.UNKNOWN);
    }

    public int WV() {
        if (Intrinsics.areEqual(getPanelType(), "fullscreen")) {
            return -1;
        }
        return 0;
    }

    public final String getEnterFrom() {
        return (String) this.f.getValue();
    }

    public final String getEnterMethod() {
        return (String) this.g.getValue();
    }

    public final boolean MV() {
        if (this.f8385t && isResumed() && getUserVisibleHint()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C0VD8 c0vd8 = this.E;
        if (c0vd8 != null) {
            c0vd8.h = null;
        }
        ILegouLoginBtmService iLegouLoginBtmService = C0V48.LIZ;
        ILegouLoginBtmService iLegouLoginBtmService2 = C0V48.LIZ;
        if (iLegouLoginBtmService2 != null) {
            iLegouLoginBtmService2.LIZLLL(this);
        }
    }

    @Override // X.C0VDD
    public void Rz() {
        KeyBoardAnimation keyBoardAnimation;
        if (BV().LIZ()) {
            this.H = true;
            C0VLE c0vle = this.G;
            if (c0vle != null) {
                c0vle.LIZLLL();
                return;
            }
            return;
        }
        if (!C0V8G.LIZJ(this) || (keyBoardAnimation = this.F) == null || keyBoardAnimation.LIZIZ.isRunning()) {
            return;
        }
        if (keyBoardAnimation.LIZ.isRunning()) {
            keyBoardAnimation.LIZJ = true;
        } else {
            keyBoardAnimation.LIZIZ.start();
        }
    }

    public final void clickHelp() {
        if (!this.d) {
            return;
        }
        if (getView() != null) {
            this.d = false;
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0VDC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d = true;
                    }
                }, 300L);
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass2(null), 2, null);
        FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZLLL();
    }

    public boolean isKeyBoardOpen() {
        if (getActivity() == null) {
            return false;
        }
        Rect rect = new Rect();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect);
        if (getResources().getDisplayMetrics().heightPixels <= rect.bottom) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (EV() != Step.ONE_KEY_LOGIN && EV() != Step.CHAIN_ONE_KEY_LOGIN) {
            Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
            C793460Uxh.LIZ().LIZ.LIZIZ(getEnterFrom(), getEnterMethod(), EV(), null);
        }
        C0VD8 c0vd8 = this.E;
        if (c0vd8 != null) {
            c0vd8.h = this;
        }
        ILegouLoginBtmService iLegouLoginBtmService = C0V48.LIZ;
        ILegouLoginBtmService iLegouLoginBtmService2 = C0V48.LIZ;
        if (iLegouLoginBtmService2 != null) {
            iLegouLoginBtmService2.LIZ(this);
        }
    }

    public final boolean xV() {
        if (EV() != Step.PHONE_SMS_LOGIN && EV() != Step.PHONE_SMS_INPUT_SMS && EV() != Step.PHONE_PASSWORD_LOGIN && EV() != Step.QR_SMS_GUIDE_LOGIN) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static boolean wV() {
        Collection collectionEmptyList;
        BaseLoginMethod baseLoginMethodLJII = LoginMethodManager.LJII();
        if (!(baseLoginMethodLJII instanceof PhoneLoginMethod)) {
            if (baseLoginMethodLJII instanceof TPLoginMethod) {
                LoginMethodManager loginMethodManager = LoginMethodManager.LIZ;
                String uid = baseLoginMethodLJII.getUid();
                loginMethodManager.getClass();
                if (uid != null && uid.length() != 0) {
                    List<BaseLoginMethod> list = LoginMethodManager.LIZJ;
                    collectionEmptyList = new ArrayList();
                    for (Object obj : list) {
                        if (TextUtils.equals(((BaseLoginMethod) obj).getUid(), uid)) {
                            collectionEmptyList.add(obj);
                        }
                    }
                } else {
                    collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!(collectionEmptyList instanceof Collection) || !collectionEmptyList.isEmpty()) {
                    Iterator it = collectionEmptyList.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof PhoneLoginMethod) {
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.C0VDD
    public void HF() {
        KeyBoardAnimation keyBoardAnimation;
        if (BV().LIZ()) {
            C0VD8 c0vd8 = this.E;
            if (c0vd8 != null) {
                View view = this.C;
                if (c0vd8.e && view != null && view.getVisibility() != 8) {
                    Rect rect = new Rect();
                    view.getGlobalVisibleRect(rect);
                    int iHeight = rect.height();
                    if (iHeight > 0) {
                        float f = rect.bottom - (c0vd8.c - c0vd8.g);
                        if (f > 0.0f && f / iHeight >= 0.15f) {
                            this.H = false;
                            C0VLE c0vle = this.G;
                            if (c0vle != null) {
                                c0vle.LJ();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!C0V8G.LIZJ(this) || (keyBoardAnimation = this.F) == null || keyBoardAnimation.LIZ.isRunning()) {
            return;
        }
        if (keyBoardAnimation.LIZIZ.isRunning()) {
            keyBoardAnimation.LIZJ = true;
        } else {
            keyBoardAnimation.LIZ.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroyView() {
        /*
            r4 = this;
            X.0VBq r0 = r4.BV()
            boolean r0 = r0.LIZ()
            r2 = 0
            if (r0 == 0) goto L61
            X.0VLE r3 = r4.G
            if (r3 == 0) goto L61
            android.animation.AnimatorSet r0 = r3.LJIIIIZZ
            java.lang.String r1 = "shrinkAnimatorSet"
            if (r0 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L19:
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L2d
            android.animation.AnimatorSet r0 = r3.LJIIIIZZ
            if (r0 != 0) goto L27
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L27:
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L38
        L2d:
            android.animation.AnimatorSet r0 = r3.LJIIIIZZ
            if (r0 != 0) goto L35
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L35:
            r0.cancel()
        L38:
            android.animation.AnimatorSet r0 = r3.LJIIIZ
            java.lang.String r1 = "restoreAnimatorSet"
            if (r0 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L42:
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L56
            android.animation.AnimatorSet r0 = r3.LJIIIZ
            if (r0 != 0) goto L50
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L50:
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L61
        L56:
            android.animation.AnimatorSet r0 = r3.LJIIIZ
            if (r0 != 0) goto L5e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L5e:
            r0.cancel()
        L61:
            super.onDestroyView()
            r0 = 0
            r4.f8385t = r0
            com.bytedance.dux.window.DuxWindowAdaptManager r1 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
            com.ss.android.ugc.aweme.compat.nullable.Observer<com.bytedance.dux.window.bean.BreakPointUpdate> r0 = r4.f8383J
            r1.getClass()
            com.bytedance.dux.window.DuxWindowAdaptManager.LJIJ(r0)
            r4.f8383J = r2
            r4._$_clearFindViewByIdCache()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment.onDestroyView():void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        setUserVisibleHint(!z);
    }

    public final void IV(IBinder windowToken) {
        Object systemService;
        Intrinsics.checkNotNullParameter(windowToken, "windowToken");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            systemService = activity.getSystemService("input_method");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C797840VBj c797840VBj = C793460Uxh.LIZ().LIZ;
        if (c797840VBj.LJ) {
            c797840VBj.LIZIZ = System.currentTimeMillis();
        }
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getView() != null && getUserVisibleHint()) {
            BV().LIZJ();
        }
    }

    public final void JV(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.A = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.header_view);
        Pair<LeftAreaType, RightAreaType> pairSV = SV();
        LeftAreaType first = pairSV.getFirst();
        RightAreaType second = pairSV.getSecond();
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.LIZIZ(this, first, second);
        }
    }

    public final void RV(TextView textView) {
        int iIntValue;
        if (ComplianceServiceProvider.businessService().isPersonalRecommendEntranceEnabled() && textView != null) {
            Integer numHV = HV();
            if (numHV != null) {
                iIntValue = numHV.intValue();
            } else {
                iIntValue = R.string.__res_0x7f1108a1;
            }
            textView.setText(iIntValue);
            C0VA9.LIZIZ(textView);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (getView() != null && getUserVisibleHint()) {
            BV().LIZJ();
        }
        int i = newConfig.orientation;
        if (i != this.u) {
            this.u = i;
            onOrientationChange(i);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment$clickHelp$2", f = "BaseAccountFlowFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment$clickHelp$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseAccountFlowFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<String> stringArrayList;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bundle arguments = BaseAccountFlowFragment.this.getArguments();
                if (arguments != null) {
                    stringArrayList = arguments.getStringArrayList("authorize_hide_platforms");
                } else {
                    stringArrayList = null;
                }
                StringBuilder sb = new StringBuilder();
                if (stringArrayList != null && stringArrayList.size() > 0) {
                    int size = stringArrayList.size();
                    for (int i = 0; i < size; i++) {
                        sb.append(stringArrayList.get(i));
                        if (i != stringArrayList.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
                C807920Vfv.LIZ.LIZIZ("platform_should_hide", sb.toString());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void XV(BreakPointUpdate breakPointUpdate) {
        ViewStub viewStub;
        if (breakPointUpdate.getPageSize().getWidth() < 390.0f) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJIILL()) {
                View view = getView();
                if (view != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3u7_res_0x7f0ac1b3)) != null) {
                    viewStub.inflate();
                }
                View view_$_findCachedViewById = _$_findCachedViewById(R.id._3u5_res_0x7f0ac1b1);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new View.OnClickListener() { // from class: X.04fZ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1197404fZ.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1197404fZ viewOnClickListenerC1197404fZ, View view2) {
                            String simpleName;
                            viewOnClickListenerC1197404fZ.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1197404fZ.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.com.BaseAccountFlowFragment$updateUnSupportSpiltScreenViewState$1$1", "com_ss_android_ugc_aweme_account_business_common_BaseAccountFlowFragment$updateUnSupportSpiltScreenViewState$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    KeyboardUtils.dismissKeyboard(view_$_findCachedViewById);
                }
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._3u4_res_0x7f0ac1b0);
                if (view_$_findCachedViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 1257));
                    return;
                }
                return;
            }
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._3u5_res_0x7f0ac1b1);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(8);
    }

    public void onOrientationChange(int i) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        Resources resources;
        DisplayMetrics displayMetrics;
        C0VD8 c0vd8 = this.E;
        if (c0vd8 != null) {
            Context context = c0vd8.b.getContext();
            if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                i2 = displayMetrics.heightPixels;
            } else {
                i2 = 0;
            }
            c0vd8.c = i2;
        }
        if (BV().LIZ()) {
            BV().onOrientationChange(i);
            SmartImageView smartImageViewLIZIZ = BV().LIZIZ();
            if (smartImageViewLIZIZ != null && (layoutParams = smartImageViewLIZIZ.getLayoutParams()) != null) {
                layoutParams.height = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701d6);
            }
        }
    }

    public void notifyResult(Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).a.postValue(bundle);
        }
    }

    public final void NV(TextView textView, TextView textView2) {
        CharSequence text;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(C0VJ6.LIZIZ(getContext(), getArguments()));
        }
        if (textView2 != null) {
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            textView2.setText(text);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        View viewAV;
        Bundle arguments;
        InterfaceC798150VCo interfaceC798150VCo;
        C0VD0 c0vd0AC;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.w = view;
        this.A = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.header_view);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0o1_res_0x7f0aadc1);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nl_res_0x7f0aad89);
        boolean z = this instanceof InterfaceC798150VCo;
        if (z && (interfaceC798150VCo = (InterfaceC798150VCo) this) != null && (c0vd0AC = interfaceC798150VCo.AC()) != null) {
            i = c0vd0AC.LIZJ;
        } else {
            i = -1;
        }
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        if (getUserVisibleHint()) {
            BV().LIZJ();
        }
        this.u = getResources().getConfiguration().orientation;
        if (TextUtils.equals(getPanelType(), "fullscreen") && (arguments = getArguments()) != null) {
            arguments.putBoolean("SHOW_HALF_PAGE_WHEN_LOGIN", false);
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("fragment_name", getFragmentName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_fragment_name_event", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment", "com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        View view2 = this.w;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        this.E = new C0VD8(this, view2);
        JV(view);
        if (z && BV().LIZ() && !(this instanceof DialogSmsLoginInputPhoneFragmentV2) && !(this instanceof DialogSmsLoginInputSmsFragmentV2)) {
            BV().LJ(view);
        } else if (Intrinsics.areEqual(getPanelType(), "fullscreen") && C0V8G.LIZJ(this) && (viewAV = AV()) != null && this.x != null && this.y != null && this.z != null) {
            TextView textView = this.x;
            Intrinsics.checkNotNull(textView);
            TextView textView2 = this.y;
            Intrinsics.checkNotNull(textView2);
            View view3 = this.z;
            Intrinsics.checkNotNull(view3);
            this.F = new KeyBoardAnimation(textView, viewAV, textView2, view3);
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            XV(new BreakPointUpdate(1, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null)));
            this.f8383J = DuxWindowAdaptManager.LIZ(new BreakPointConfig((LifecycleOwner) this), new OnBreakPointChangeListener() { // from class: X.0VDB
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    this.a.XV(windowSizeWithPageSize);
                }
            });
        }
        ILegouLoginBtmService iLegouLoginBtmService = C0V48.LIZ;
        String stackTag = VV();
        String panelType = getPanelType();
        Intrinsics.checkNotNullParameter(stackTag, "stackTag");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        ILegouLoginBtmService iLegouLoginBtmService2 = C0V48.LIZ;
        if (iLegouLoginBtmService2 != null) {
            iLegouLoginBtmService2.LIZIZ(this, C0V48.LIZ(stackTag, panelType));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void appendCommonParams(X.C793650Uy0 r11, java.util.HashMap<java.lang.String, java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment.appendCommonParams(X.0Uy0, java.util.HashMap):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f8385t = true;
        int layout = getLayout();
        if (layout <= 0) {
            View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
            C1254780ieH.LIZIZ(this, viewOnCreateView);
            return viewOnCreateView;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layout, viewGroup, false);
        if (Intrinsics.areEqual(getPanelType(), "fullscreen") && !BV().LIZ() && (!(this instanceof AuthorizeFragment))) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
            linearLayout.setOrientation(1);
            View view = new View(linearLayout.getContext());
            this.B = view;
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.addView(view, -1, C19839812d7.LIZIZ(context));
            linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return linearLayout;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
