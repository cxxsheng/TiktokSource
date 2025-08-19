package com.ss.android.ugc.aweme.openplatform.ui;

import X.C0LIM;
import X.C0LJ6;
import X.C0LJ9;
import X.C0WIE;
import X.C0WIF;
import X.C0WIG;
import X.C0WIH;
import X.C0WII;
import X.C0WIJ;
import X.C1313304yG;
import X.C1378505Ky;
import X.C18BE;
import X.C1920100zxN;
import X.C1GKG;
import X.C1GKQ;
import X.C1GKT;
import X.C1GKU;
import X.C1GKY;
import X.C1HKN;
import X.C20606915dY;
import X.C20608515do;
import X.C2265651DfM;
import X.C2334611GKa;
import X.C2334631GKc;
import X.C2334661GKf;
import X.C2334741GKn;
import X.C535900KtF;
import X.C642302Vu;
import X.InterfaceC20608615dp;
import X.InterfaceC2265671DfO;
import X.InterfaceC287090B6y;
import X.InterfaceC675100QTh;
import Y.ACListenerS56S0100000_19;
import Y.ACListenerS79S0100000_42;
import Y.ACListenerS86S0100000_50;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthOperationView;
import com.ss.android.ugc.aweme.openplatform.entity.FullPageProtocolInfo;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.entity.RiskLevel;
import com.ss.android.ugc.aweme.openplatform.entity.ScopeInfo;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.model.CustomUserModel;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigAuthBean;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS30S1100100_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AwemeAuthFragment extends Fragment implements SceneInterface {
    public static final C20608515do Companion = new Object() { // from class: X.15do
    };
    public final Lazy authCustomUsersLayout$delegate;
    public AuthLevelViewModel authLevelViewModel;
    public final Lazy authSwitchAccountDialog$delegate;
    public final Lazy backgroundSubscriber$delegate;
    public final Lazy createUserLayout$delegate;
    public final Lazy currentPageIndex$delegate;
    public int currentSelectIndex;
    public final TreeSet<String> defaultSelect;
    public final Lazy defaultSelectedSet$delegate;
    public final Lazy douyinUserLayout$delegate;
    public String exitType;
    public boolean hasEnterBackground;
    public final Lazy inflater$delegate;
    public final Lazy isHalfAndNewStyle$delegate;
    public boolean isRestoreDelMenu;
    public C1GKT randomIdentityData;
    public int selectCount;
    public View.OnClickListener selectOnClickListener;
    public InterfaceC20608615dp showStyle;
    public long startTime;
    public long stayTime;
    public boolean confirmedPrivacy = true;
    public final Lazy identityMaxCount$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 238));
    public final Lazy dp4$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 318));
    public final Lazy dp72$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 319));
    public final Lazy dp8$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 321));
    public final Lazy dp78$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 320));
    public final Lazy dp20$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 316));
    public final Lazy dp32$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 317));
    public final Lazy map$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(383));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/ui/AwemeAuthFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AwemeAuthFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    private final DuxButton getAuthCancelButton() {
        return getAuthOperationView().getAuthRefuseButton();
    }

    private final Disposable getBackgroundSubscriber() {
        return (Disposable) this.backgroundSubscriber$delegate.getValue();
    }

    private final Set<Integer> getDefaultSelectedSet() {
        return (Set) this.defaultSelectedSet$delegate.getValue();
    }

    private final int getDp20() {
        return ((Number) this.dp20$delegate.getValue()).intValue();
    }

    private final int getDp32() {
        return ((Number) this.dp32$delegate.getValue()).intValue();
    }

    private final int getDp4() {
        return ((Number) this.dp4$delegate.getValue()).intValue();
    }

    private final int getDp72() {
        return ((Number) this.dp72$delegate.getValue()).intValue();
    }

    private final int getDp78() {
        return ((Number) this.dp78$delegate.getValue()).intValue();
    }

    private final int getDp8() {
        return ((Number) this.dp8$delegate.getValue()).intValue();
    }

    private final int getIdentityMaxCount() {
        return ((Number) this.identityMaxCount$delegate.getValue()).intValue();
    }

    private final Map<Integer, CustomUserModel> getMap() {
        return (Map) this.map$delegate.getValue();
    }

    private final DuxButton getSwitchAccountTextView() {
        return getAuthOperationView().getAuthSwitchAccountButton();
    }

    private final void mobAuthNoteShow() {
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_notes_show", null, true);
        }
    }

    public final LinearLayout getAuthCustomUsersLayout() {
        return (LinearLayout) this.authCustomUsersLayout$delegate.getValue();
    }

    public final AuthSwitchAccountDialog getAuthSwitchAccountDialog() {
        return (AuthSwitchAccountDialog) this.authSwitchAccountDialog$delegate.getValue();
    }

    public final DuxButton getConfirmButton() {
        return getAuthOperationView().getAuthConfirmButton();
    }

    public final View getCreateUserLayout() {
        return (View) this.createUserLayout$delegate.getValue();
    }

    public final int getCurrentPageIndex() {
        return ((Number) this.currentPageIndex$delegate.getValue()).intValue();
    }

    public final View getDouyinUserLayout() {
        Object value = this.douyinUserLayout$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final LayoutInflater getInflater() {
        return (LayoutInflater) this.inflater$delegate.getValue();
    }

    public final boolean isHalfAndNewStyle() {
        return ((Boolean) this.isHalfAndNewStyle$delegate.getValue()).booleanValue();
    }

    public final boolean isSwitchingAccount() {
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel == null || !authLevelViewModel.B) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.stayTime += SystemClock.elapsedRealtime() - this.startTime;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.startTime = SystemClock.elapsedRealtime();
    }

    private final DmtTextView getAuthApplyTv() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_a_res_0x7f0a0c9a);
    }

    private final AuthOperationView getAuthOperationView() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (AuthOperationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_t);
    }

    private final ScrollView getAuthPageScrollView() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x);
    }

    private final AuthPageLayout getAuthPageScrollViewRoot() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (AuthPageLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_y);
    }

    private final DmtTextView getPrivacyTextView() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_v);
    }

    public final LinearLayout getAuthPageUsers() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_2);
    }

    public final ImageView getAuthPrivacyCheckBox() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_3);
    }

    public final DmtTextView getAuthUserCountLimitDesc() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_z);
    }

    private final void bindCertification() {
        Integer numLJI;
        C535900KtF.LJ("AUTH_AwemeAuthFragment", "bindCertification");
        DmtTextView privacyTextView = getPrivacyTextView();
        privacyTextView.setVisibility(0);
        privacyTextView.setText(getString(R.string.__res_0x7f116519));
        InterfaceC20608615dp interfaceC20608615dp = this.showStyle;
        if (interfaceC20608615dp != null && (numLJI = interfaceC20608615dp.LJI()) != null && numLJI.intValue() > 0) {
            privacyTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(privacyTextView.getResources(), numLJI.intValue()));
        }
        privacyTextView.setPadding(0, 0, 0, 0);
    }

    private final void getRandomIdentity() throws Throwable {
        AuthApi.LIZ.getClass();
        C0LJ9.LIZ().getRandomIdentity().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C0LJ6>() { // from class: X.0LJC
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRandomIdentity error: ");
                sb.append(e);
                C535900KtF.LIZ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C0LJ6 c0lj6) {
                C0LJ7 c0lj7LIZ;
                C0LJ6 t2 = c0lj6;
                Intrinsics.checkNotNullParameter(t2, "t");
                AwemeAuthFragment awemeAuthFragment = this.a;
                Number numberLIZIZ = t2.LIZIZ();
                if (numberLIZIZ != null && numberLIZIZ.intValue() == 0 && (c0lj7LIZ = t2.LIZ()) != null) {
                    if (awemeAuthFragment.randomIdentityData == null) {
                        awemeAuthFragment.randomIdentityData = new C1GKT();
                    }
                    C1GKT c1gkt = awemeAuthFragment.randomIdentityData;
                    if (c1gkt != null) {
                        C0LJD c0ljd = new C0LJD();
                        c0ljd.LIZ = c0lj7LIZ.LIZIZ();
                        c0ljd.LIZIZ = c0lj7LIZ.LIZ();
                        c0ljd.LIZJ = c0lj7LIZ.LIZLLL();
                        c1gkt.LJII = c0ljd;
                    }
                }
            }
        });
    }

    private final void mobAuthNotify() {
        MutableLiveData<PageInfo> mutableLiveData;
        PageInfo value;
        MetricManager metricManagerDl1;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (mutableLiveData = authLevelViewModel.l) != null && (value = mutableLiveData.getValue()) != null) {
            AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
            if (authLevelViewModel2 != null && (metricManagerDl1 = authLevelViewModel2.dl1()) != null) {
                MetricManager.LJIIJJI(metricManagerDl1, "notify", StageType.UI, 4);
            }
            AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
            if (authLevelViewModel3 != null) {
                authLevelViewModel3.yl1("aweme_auth_notify", new ALambdaS522S0200000_50(this, value, 38), true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C535900KtF.LIZ("AUTH_AwemeAuthFragment", "onDestroyView");
        EventBusWrapper.unregister(this);
        if (!getBackgroundSubscriber().isDisposed()) {
            getBackgroundSubscriber().dispose();
        }
        mobAuthPageStayTime(this.exitType, this.stayTime);
    }

    public final void updateConfirmButton() {
        AuthJsbType authJsbType;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authJsbType = authLevelViewModel.b;
        } else {
            authJsbType = null;
        }
        if (authJsbType == AuthJsbType.AUTH_TEMPLATE && this.selectCount <= 0) {
            InterfaceC20608615dp interfaceC20608615dp = this.showStyle;
            if (interfaceC20608615dp != null) {
                interfaceC20608615dp.LJ(getConfirmButton(), false);
                return;
            }
            return;
        }
        InterfaceC20608615dp interfaceC20608615dp2 = this.showStyle;
        if (interfaceC20608615dp2 == null) {
            return;
        }
        interfaceC20608615dp2.LJ(getConfirmButton(), this.confirmedPrivacy);
    }

    public final List<String> getSelectedScopes() {
        ViewGroup viewGroup;
        ArrayList arrayList = new ArrayList();
        View view = getView();
        if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_w)) != null) {
            Iterator<View> it = new C642302Vu(viewGroup).iterator();
            while (it.hasNext()) {
                View next = it.next();
                String str = (String) next.getTag();
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(next, R.id.ww__res_0x7f0a95c3).isSelected() && str != null && str.length() != 0) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void onCertificate() {
        C535900KtF.LJ("AUTH_AwemeAuthFragment", "open certificate");
        CertServiceImpl.LJII().LJFF(getActivity(), MapsKt__MapsKt.hashMapOf(TuplesKt.to("use_new_api", "true"), TuplesKt.to("enter_from", "open_authorize"), TuplesKt.to("flow", "webcast_common"), TuplesKt.to("mode", "0"), TuplesKt.to(Scene.SCENE_SERVICE, "aweme_open_auth")), new IAwemeCert.H5CallbackProxy() { // from class: X.0Viu
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
            public final void onH5Close(JSONObject data) {
                JSONObject jSONObjectOptJSONObject;
                Integer numValueOf;
                View view;
                DmtStatusView dmtStatusView;
                Intrinsics.checkNotNullParameter(data, "data");
                C535900KtF.LJ("AUTH_AwemeAuthFragment", "open certificate，onH5Close");
                int iOptInt = data.optInt("error_code", -1);
                JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("ext_data");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("state")) != null && (numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("living_detect_state"))) != null) {
                    if (numValueOf.intValue() == 1) {
                        C535900KtF.LJ("AUTH_AwemeAuthFragment", "open certificate，onH5Close cert success");
                        AuthLevelViewModel authLevelViewModel = this.LIZ.authLevelViewModel;
                        if (authLevelViewModel != null && authLevelViewModel.Dl1() && (view = this.LIZ.getView()) != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
                            dmtStatusView.showLoading();
                            return;
                        }
                        return;
                    }
                    if (numValueOf.intValue() == 3) {
                        DmtToast.makeNeutralToast(this.LIZ.getContext(), this.LIZ.getString(R.string.__res_0x7f11652f)).show();
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open certificate，onH5Close cert fail error_code: ");
                sb.append(iOptInt);
                C535900KtF.LJ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
            }
        }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.1GKV
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
            public void onWebEvent(String str, JSONObject jSONObject) {
                C535900KtF.LJ("AUTH_AwemeAuthFragment", "open certificate，onWebEvent");
            }
        });
    }

    public AwemeAuthFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.inflater$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS837S0100000_6(this, 322));
        this.defaultSelectedSet$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Set<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment$defaultSelectedSet$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<? extends Integer> invoke() {
                return SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 3, 2});
            }
        });
        this.createUserLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 437));
        this.douyinUserLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 438));
        this.authCustomUsersLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 315));
        this.authSwitchAccountDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 540));
        this.defaultSelect = new TreeSet<>();
        this.exitType = "close";
        this.currentPageIndex$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 237));
        this.backgroundSubscriber$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 456));
        this.isHalfAndNewStyle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 439));
    }

    private final void checkShowAuthRiskDialog() {
        boolean z;
        RiskLevel riskLevelLIZIZ;
        FragmentActivity fragmentActivity;
        String strLIZJ;
        C2334741GKn c2334741GKn;
        AuthParams authParamsCl1;
        WeakReference<FragmentActivity> weakReference;
        RiskLevel riskLevelLIZIZ2;
        Context context;
        AuthUIHelper authUIHelperRl1;
        C2334741GKn c2334741GKn2;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && authLevelViewModel.x == 1) {
            z = true;
        } else {
            z = false;
        }
        String strLIZ = null;
        if (z && authLevelViewModel != null && authLevelViewModel.c == 0) {
            C2334741GKn c2334741GKn3 = authLevelViewModel.g;
            if (c2334741GKn3 != null) {
                riskLevelLIZIZ2 = c2334741GKn3.LIZIZ();
            } else {
                riskLevelLIZIZ2 = null;
            }
            if (riskLevelLIZIZ2 == RiskLevel.LOW && (context = getContext()) != null) {
                C535900KtF.LJ("AUTH_AwemeAuthFragment", "showAuthLowRiskDialog");
                AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
                if (authLevelViewModel2 != null && (authUIHelperRl1 = authLevelViewModel2.rl1()) != null) {
                    AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
                    if (authLevelViewModel3 != null) {
                        c2334741GKn2 = authLevelViewModel3.g;
                    } else {
                        c2334741GKn2 = null;
                    }
                    authUIHelperRl1.LIZIZ(context, c2334741GKn2);
                }
            }
        }
        AuthLevelViewModel authLevelViewModel4 = this.authLevelViewModel;
        if (authLevelViewModel4 != null && authLevelViewModel4.x == 1 && authLevelViewModel4.c == 0) {
            C2334741GKn c2334741GKn4 = authLevelViewModel4.g;
            if (c2334741GKn4 != null) {
                riskLevelLIZIZ = c2334741GKn4.LIZIZ();
            } else {
                riskLevelLIZIZ = null;
            }
            if (riskLevelLIZIZ == RiskLevel.MEDIUM) {
                C535900KtF.LJ("AUTH_AwemeAuthFragment", "showVerifyCodeDialog");
                AuthLevelViewModel authLevelViewModel5 = this.authLevelViewModel;
                if (authLevelViewModel5 != null && (weakReference = authLevelViewModel5.e) != null) {
                    fragmentActivity = weakReference.get();
                } else {
                    fragmentActivity = null;
                }
                AuthLevelViewModel authLevelViewModel6 = this.authLevelViewModel;
                if (authLevelViewModel6 != null && (authParamsCl1 = authLevelViewModel6.cl1()) != null) {
                    strLIZJ = authParamsCl1.LIZJ();
                } else {
                    strLIZJ = null;
                }
                AuthLevelViewModel authLevelViewModel7 = this.authLevelViewModel;
                if (authLevelViewModel7 != null && (c2334741GKn = authLevelViewModel7.g) != null) {
                    strLIZ = c2334741GKn.LIZ();
                }
                C2265651DfM.LIZ(fragmentActivity, strLIZJ, this.authLevelViewModel, strLIZ, new InterfaceC2265671DfO() { // from class: X.1GKS
                    @Override // X.InterfaceC2265671DfO
                    public final void onSuccess() {
                        C535900KtF.LJ("AUTH_AwemeAuthFragment", "verifyCode success");
                    }

                    @Override // X.InterfaceC2265671DfO
                    public final void onCancel() {
                        C535900KtF.LJ("AUTH_AwemeAuthFragment", "verifyCode cancel");
                        AuthLevelViewModel authLevelViewModel8 = this.LIZ.authLevelViewModel;
                        if (authLevelViewModel8 != null) {
                            authLevelViewModel8.Al1();
                        }
                    }
                });
            }
        }
    }

    public final void bindUserPageRandomIdentity() throws Throwable {
        List<C1GKY> listLIZJ;
        List<C1GKY> listLIZ;
        C535900KtF.LIZ("AUTH_AwemeAuthFragment", "bindUserPageRandomIdentity");
        if (getAuthCustomUsersLayout().getParent() != null) {
            C535900KtF.LIZ("AUTH_AwemeAuthFragment", "bindUserPageRandomIdentity fail");
            return;
        }
        getAuthPageUsers().addView(getAuthCustomUsersLayout(), new LinearLayout.LayoutParams(-1, -2));
        C1GKT c1gkt = this.randomIdentityData;
        if (c1gkt != null && (listLIZ = c1gkt.LIZ()) != null) {
            for (C1GKY c1gky : listLIZ) {
                addCustomUser(c1gky.LIZJ(), c1gky.LIZ(), c1gky.LIZIZ(), this.selectOnClickListener);
            }
        }
        C1GKT c1gkt2 = this.randomIdentityData;
        if (c1gkt2 != null && (listLIZJ = c1gkt2.LIZJ()) != null) {
            for (C1GKY c1gky2 : listLIZJ) {
                addCustomUser(c1gky2.LIZJ(), c1gky2.LIZ(), c1gky2.LIZIZ(), this.selectOnClickListener);
            }
        }
        LinearLayout authPageUsers = getAuthPageUsers();
        View createUserLayout = getCreateUserLayout();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, getDp20());
        layoutParams.topMargin = getDp20();
        layoutParams.gravity = 8388627;
        authPageUsers.addView(createUserLayout, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCreateUserLayout(), new ACListenerS86S0100000_50(this, 0));
    }

    private final void bindBottomModules() {
        MutableLiveData<AuthInfoV4Response> mutableLiveData;
        AuthInfoV4Response value;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        Map<String, Object> map;
        C535900KtF.LJ("AUTH_AwemeAuthFragment", "bindModules");
        getAuthOperationView().getAuthBottomModuleList();
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (mutableLiveData = authLevelViewModel.i) != null && (value = mutableLiveData.getValue()) != null && (c2334661GKfLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null) {
            final C1GKU c1gkuLJ = c2334661GKfLJJLIIIJLJLI.LJ();
            if (getCurrentPageIndex() == 1 && c1gkuLJ != null) {
                if (c1gkuLJ.LIZJ()) {
                    Iterable c0wif = new C0WIF(getAuthOperationView().getAuthBottomModuleList());
                    if (!(c0wif instanceof Collection) || !((Collection) c0wif).isEmpty()) {
                        Iterator<View> it = c0wif.iterator();
                        do {
                            if (((C0WIE) it).hasNext()) {
                            }
                        } while (!(r1.next() instanceof C20606915dY));
                        return;
                    }
                    AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
                    if (authLevelViewModel2 != null && (map = authLevelViewModel2.L) != null) {
                        String token = c2334661GKfLJJLIIIJLJLI.LIZ();
                        Intrinsics.checkNotNull(token);
                        Intrinsics.checkNotNullParameter(token, "token");
                        map.put("follow", new C1GKQ(c1gkuLJ.LIZLLL(), token, c1gkuLJ.LIZIZ(), c1gkuLJ.LIZ(), c1gkuLJ.LIZ()));
                    }
                    AuthOperationView authOperationView = getAuthOperationView();
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    C20606915dY c20606915dY = new C20606915dY(contextRequireContext);
                    boolean zLIZ = c1gkuLJ.LIZ();
                    String strLIZIZ = c1gkuLJ.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    c20606915dY.D1(new C1920100zxN(zLIZ, strLIZIZ));
                    authOperationView.getClass();
                    LinearLayout authBottomModuleList = authOperationView.getAuthBottomModuleList();
                    c20606915dY.setMode(authOperationView.a);
                    c20606915dY.setAlwaysLight(authOperationView.b);
                    authBottomModuleList.addView(c20606915dY);
                    AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
                    if (authLevelViewModel3 != null) {
                        authLevelViewModel3.wl1(String.valueOf(c1gkuLJ.LIZLLL()), c1gkuLJ.LIZ());
                    }
                    C0WIH c0wih = new C0WIH(getAuthOperationView().getAuthBottomModuleList());
                    ArrayList arrayList = new ArrayList();
                    Iterator<View> it2 = c0wih.iterator();
                    while (true) {
                        C0WIG c0wig = (C0WIG) it2;
                        if (!c0wig.hasNext()) {
                            break;
                        }
                        Object next = c0wig.next();
                        if (next instanceof C20606915dY) {
                            arrayList.add(next);
                        }
                    }
                    C20606915dY c20606915dY2 = (C20606915dY) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (c20606915dY2 != null) {
                        c20606915dY2.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.1GKP
                            @Override // X.InterfaceC675100QTh
                            public final void LIZ(DuxCheckBox buttonView, boolean z) {
                                Map<String, Object> map2;
                                Object obj;
                                C1GKQ c1gkq;
                                Map<String, Object> map3;
                                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                                AuthLevelViewModel authLevelViewModel4 = this.LIZ.authLevelViewModel;
                                if (authLevelViewModel4 != null && (map2 = authLevelViewModel4.L) != null && (obj = ((LinkedHashMap) map2).get("follow")) != null) {
                                    AwemeAuthFragment awemeAuthFragment = this.LIZ;
                                    C1GKU c1gku = c1gkuLJ;
                                    if ((obj instanceof C1GKQ) && (c1gkq = (C1GKQ) obj) != null) {
                                        AuthLevelViewModel authLevelViewModel5 = awemeAuthFragment.authLevelViewModel;
                                        if (authLevelViewModel5 != null && (map3 = authLevelViewModel5.L) != null) {
                                            map3.put("follow", new C1GKQ(c1gkq.LIZJ, c1gkq.LIZLLL, c1gkq.LJ, z, c1gkq.LIZIZ));
                                        }
                                        AuthLevelViewModel authLevelViewModel6 = awemeAuthFragment.authLevelViewModel;
                                        if (authLevelViewModel6 != null) {
                                            authLevelViewModel6.vl1(String.valueOf(c1gku.LIZLLL()), c1gku.LIZ(), z);
                                        }
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            C0WIJ c0wij = new C0WIJ(getAuthOperationView().getAuthBottomModuleList());
            ArrayList arrayList2 = new ArrayList();
            Iterator<View> it3 = c0wij.iterator();
            while (true) {
                C0WII c0wii = (C0WII) it3;
                if (!c0wii.hasNext()) {
                    break;
                }
                Object next2 = c0wii.next();
                if (next2 instanceof C20606915dY) {
                    arrayList2.add(next2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                View view = (View) it4.next();
                AuthOperationView authOperationView2 = getAuthOperationView();
                authOperationView2.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(authOperationView2.getAuthBottomModuleList(), view);
            }
        }
    }

    private final void bindUsers() throws Throwable {
        TextView textView;
        String string;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        MutableLiveData<C1GKT> mutableLiveData;
        C535900KtF.LIZ("AUTH_AwemeAuthFragment", "bindUsers");
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (mutableLiveData = authLevelViewModel.E) != null) {
            mutableLiveData.observe(this, new C1313304yG(new ALambdaS934S0100000_50(this, 180)));
        }
        AuthPageLayout authPageScrollViewRoot = getAuthPageScrollViewRoot();
        if (authPageScrollViewRoot != null) {
            authPageScrollViewRoot.setOnAuthPageTouchListener(new InterfaceC287090B6y() { // from class: X.1GKR
                @Override // X.InterfaceC287090B6y
                public final boolean LIZ(Point point) {
                    C12ZT c12zt;
                    View view;
                    View view2;
                    Intrinsics.checkNotNullParameter(point, "point");
                    Iterator<View> it = new C0WIL(this.LIZ.getAuthCustomUsersLayout()).iterator();
                    while (true) {
                        C0WIK c0wik = (C0WIK) it;
                        if (c0wik.hasNext()) {
                            View view3 = (View) c0wik.next();
                            if ((view3 instanceof C12ZT) && (view = (c12zt = (C12ZT) view3).c) != null && view.getLeft() < 0 && (view2 = c12zt.c) != null) {
                                c12zt.e.smoothSlideViewTo(view2, 0, 0);
                                c12zt.invalidate();
                            }
                        } else {
                            return this.LIZ.isRestoreDelMenu;
                        }
                    }
                }
            });
        }
        View view = getView();
        int i2 = 8;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_1)) != null) {
            AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
            if (authLevelViewModel2 != null && authLevelViewModel2.c == 1) {
                i = 8;
            } else {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        View view2 = getView();
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.a_0)) != null) {
            AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
            if (authLevelViewModel3 == null || authLevelViewModel3.c != 1) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            if (AccountProxyService.userService().getCurUser().isSecret()) {
                string = getString(R.string.__res_0x7f11650d);
            } else {
                string = getString(R.string.__res_0x7f11650c);
            }
            textView.setText(string);
            textView.setTextSize(14.0f);
        }
        LinearLayout authPageUsers = getAuthPageUsers();
        authPageUsers.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(authPageUsers);
        this.selectOnClickListener = new ACListenerS79S0100000_42(this, 48);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getDouyinUserLayout(), R.id.user_avatar);
        if (remoteImageView != null) {
            if (AccountProxyService.userService().getCurUser().getAvatarMedium() != null) {
                FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarMedium(), remoteImageView);
            } else {
                FrescoHelper.bindImage(remoteImageView, AccountProxyService.userService().findSignificanUserInfo(AccountProxyService.userService().getCurUserId()).LIZJ());
            }
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getDouyinUserLayout(), R.id.user_name);
        String nickname = AccountProxyService.userService().getCurUser().getNickname();
        if (nickname == null) {
            nickname = AccountProxyService.userService().findSignificanUserInfo(AccountProxyService.userService().getCurUserId()).LJFF();
        }
        textView2.setText(nickname);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getDouyinUserLayout(), R.id.gc6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getDouyinUserLayout(), R.id._32x_res_0x7f0ac2ea);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getDouyinUserLayout(), this.selectOnClickListener);
        getAuthPageUsers().addView(getDouyinUserLayout(), 0);
        getRandomIdentity();
    }

    private final boolean isShowRefuseButton() {
        AuthLevelViewModel authLevelViewModel;
        MutableLiveData<PageInfo> mutableLiveData;
        PageInfo value;
        OpenConfigAuthBean openConfigAuthBean = C0LIM.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenConfigAuthBean openConfigAuthBean2 = C0LIM.LIZ;
        OpenConfigAuthBean openConfigAuthBean3 = (OpenConfigAuthBean) settingsManager.getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, openConfigAuthBean2);
        if (openConfigAuthBean3 == null) {
            openConfigAuthBean3 = new OpenConfigAuthBean(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);
        }
        if (openConfigAuthBean3.getShowRefuseButton() != 1 || (authLevelViewModel = this.authLevelViewModel) == null || (mutableLiveData = authLevelViewModel.l) == null || (value = mutableLiveData.getValue()) == null) {
            return false;
        }
        if (value.getScopes().contains("user_info")) {
            OpenConfigAuthBean openConfigAuthBean4 = (OpenConfigAuthBean) SettingsManager.getInstance().getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, openConfigAuthBean2);
            if (openConfigAuthBean4 == null) {
                openConfigAuthBean4 = new OpenConfigAuthBean(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);
            }
            if (openConfigAuthBean4.getShowRefuseButtonHasUserInfo() != 1) {
                if (!isHalfAndNewStyle()) {
                    return false;
                }
                OpenConfigAuthBean openConfigAuthBean5 = (OpenConfigAuthBean) SettingsManager.getInstance().getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, openConfigAuthBean2);
                if (openConfigAuthBean5 == null) {
                    openConfigAuthBean5 = new OpenConfigAuthBean(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);
                }
                if (openConfigAuthBean5.getShowRefuseButton2() == 1) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final void updateConfirmCheckBox(ImageView imageView) {
        InterfaceC20608615dp interfaceC20608615dp = this.showStyle;
        if (interfaceC20608615dp != null) {
            interfaceC20608615dp.LJIIIZ(this.confirmedPrivacy, imageView);
        }
    }

    private final boolean isTemplateScope(String str) {
        AuthJsbType authJsbType;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authJsbType = authLevelViewModel.b;
        } else {
            authJsbType = null;
        }
        if (authJsbType == AuthJsbType.AUTH_TEMPLATE && Intrinsics.areEqual("message.once.send", str)) {
            return true;
        }
        return false;
    }

    public final void viewFinish(String str) {
        this.exitType = str;
        if (!getBackgroundSubscriber().isDisposed()) {
            getBackgroundSubscriber().dispose();
        }
    }

    public final void deleteCustomUser(String str) throws Throwable {
        if (str != null) {
            AuthApi.LIZ.getClass();
            C0LJ9.LIZ().delIdentity(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C0LJ6>() { // from class: X.0LJA
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteCustomUser error: ");
                    sb.append(e);
                    C535900KtF.LIZ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C0LJ6 c0lj6) {
                    C0LJ6 t2 = c0lj6;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteCustomUser error_code: ");
                    sb.append(t2.LIZIZ());
                    sb.append("  error_tips: ");
                    sb.append(t2.LIZJ());
                    C535900KtF.LIZ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
                }
            });
        }
    }

    private final boolean isShowSwitchAccount(List<String> list) {
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL;
        AuthParams authParamsCl1;
        OpenConfigAuthBean openConfigAuthBean = C0LIM.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenConfigAuthBean openConfigAuthBean2 = C0LIM.LIZ;
        OpenConfigAuthBean openConfigAuthBean3 = (OpenConfigAuthBean) settingsManager.getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, openConfigAuthBean2);
        if (openConfigAuthBean3 != null) {
            openConfigAuthBean2 = openConfigAuthBean3;
        }
        if (openConfigAuthBean2.getShowWitchAccount() != 1 || !list.contains("user_info")) {
            return false;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AuthLevelViewModel.AUTHFROM[]{AuthLevelViewModel.AUTHFROM.JSB, AuthLevelViewModel.AUTHFROM.NATIVE});
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (authParamsCl1 = authLevelViewModel.cl1()) != null) {
            authfromLJIILJJIL = authParamsCl1.LJIILJJIL();
        } else {
            authfromLJIILJJIL = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listListOf, authfromLJIILJJIL)) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void handleVerifyResult(C18BE event) {
        AuthLevelViewModel authLevelViewModel;
        View view;
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 1) {
            if (event.LIZIZ == 1 && (authLevelViewModel = this.authLevelViewModel) != null && authLevelViewModel.Dl1() && (view = getView()) != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
                dmtStatusView.showLoading();
            }
        } else if (i == 0 && event.LIZIZ == 1) {
            DmtToast.makeNeutralToast(getContext(), getString(R.string.__res_0x7f11652f)).show();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify result: type=");
        sb.append(event.LIZ);
        sb.append(" result=");
        sb.append(event.LIZIZ);
        C535900KtF.LJ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
    }

    private final void bindPrivacy(List<FullPageProtocolInfo> list) {
        int iIntValue;
        Integer numLJI;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FullPageProtocolInfo fullPageProtocolInfo = (FullPageProtocolInfo) obj;
            if (!TextUtils.isEmpty(fullPageProtocolInfo.getProtocolTitle()) && !TextUtils.isEmpty(fullPageProtocolInfo.getProtocolUrl())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            this.confirmedPrivacy = false;
            StringBuilder sb = new StringBuilder("已阅读并同意 ");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("、");
                }
                sb.append(((FullPageProtocolInfo) arrayList.get(i)).getProtocolTitle());
            }
            SpannableString spannableString = new SpannableString(sb.toString());
            Resources resources = getResources();
            InterfaceC20608615dp interfaceC20608615dp = this.showStyle;
            if (interfaceC20608615dp != null && (numLJI = interfaceC20608615dp.LJI()) != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = R.color.__res_0x7f060198;
            }
            int i2 = 7;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, iIntValue)), 0, 7, 33);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final FullPageProtocolInfo fullPageProtocolInfo2 = (FullPageProtocolInfo) it.next();
                String protocolTitle = fullPageProtocolInfo2.getProtocolTitle();
                Intrinsics.checkNotNull(protocolTitle);
                int length = protocolTitle.length() + i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.1FwS
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(ds.linkColor);
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        WeakReference<FragmentActivity> weakReference;
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(view, "view");
                        AuthLevelViewModel authLevelViewModel = this.a.authLevelViewModel;
                        if (authLevelViewModel != null && (weakReference = authLevelViewModel.e) != null && (fragmentActivity = weakReference.get()) != null) {
                            String protocolUrl = fullPageProtocolInfo2.getProtocolUrl();
                            Intrinsics.checkNotNull(protocolUrl);
                            SmartRouter.buildRoute(fragmentActivity, protocolUrl).open();
                        }
                    }
                }, i2, length, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601f2)), i2, length, 33);
                i2 = length + 1;
            }
            DmtTextView privacyTextView = getPrivacyTextView();
            privacyTextView.setHighlightColor(0);
            privacyTextView.setText(spannableString);
            privacyTextView.setMovementMethod(LinkMovementMethod.getInstance());
            privacyTextView.setVisibility(0);
            privacyTextView.setPadding((int) C1378505Ky.LIZ(22), 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = privacyTextView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
                IMExtKt.LJIILL(privacyTextView, (int) C1378505Ky.LIZ(50));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(privacyTextView, layoutParams);
            }
            getAuthPrivacyCheckBox().setVisibility(0);
            ImageView authPrivacyCheckBox = getAuthPrivacyCheckBox();
            Intrinsics.checkNotNullExpressionValue(authPrivacyCheckBox, "<get-authPrivacyCheckBox>(...)");
            updateConfirmCheckBox(authPrivacyCheckBox);
            InterfaceC20608615dp interfaceC20608615dp2 = this.showStyle;
            if (interfaceC20608615dp2 != null) {
                interfaceC20608615dp2.LJ(getConfirmButton(), this.confirmedPrivacy);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getAuthPrivacyCheckBox(), new ACListenerS56S0100000_19(this, 65));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindPageInfo(com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment.bindPageInfo(com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response):void");
    }

    public final void mobAuthPageStayTime(String str, long j) {
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_stay_time_till_click", new ALambdaS30S1100100_50(this, str, j, 2), false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        MutableLiveData<AuthInfoV4Response> mutableLiveData;
        AuthInfoV4Response value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentPageIndex=");
        sb.append(getCurrentPageIndex());
        C535900KtF.LJ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (mutableLiveData = authLevelViewModel.i) != null && (value = mutableLiveData.getValue()) != null) {
            bindPageInfo(value);
            checkShowAuthRiskDialog();
            InterfaceC20608615dp interfaceC20608615dp = this.showStyle;
            if (interfaceC20608615dp != null) {
                interfaceC20608615dp.onViewCreated(view);
            }
            EventBusWrapper.register(this);
            getBackgroundSubscriber();
            AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
            if (authLevelViewModel2 != null) {
                authLevelViewModel2.I = new C1HKN() { // from class: X.1GKW
                    @Override // X.C1HKN
                    public final void onBack() {
                        this.LIZ.viewFinish("close");
                    }
                };
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLJFF;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC20608615dp interfaceC20608615dp = this.showStyle;
        if (interfaceC20608615dp == null || (viewLJFF = interfaceC20608615dp.LJFF(inflater, viewGroup)) == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d273b, viewGroup, false);
        }
        return viewLJFF;
    }

    public void com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) throws Throwable {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(i, i2, intent);
        if (i == 30001) {
            getRandomIdentity();
            if (i2 == -1) {
                String stringExtra3 = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("nickName");
                    stringExtra2 = intent.getStringExtra("avatarUrl");
                    stringExtra3 = intent.getStringExtra("identityId");
                } else {
                    stringExtra = null;
                    stringExtra2 = null;
                }
                View contentView = addCustomUser(stringExtra, stringExtra2, stringExtra3, this.selectOnClickListener).getContentView();
                if (contentView != null) {
                    contentView.callOnClick();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C12ZT addCustomUser(java.lang.String r7, java.lang.String r8, java.lang.String r9, android.view.View.OnClickListener r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment.addCustomUser(java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):X.12ZT");
    }

    private final boolean bindScopes(AuthorizationRequest authorizationRequest, final PageInfo pageInfo, final AuthInfoV4Response authInfoV4Response, AuthParams authParams) {
        ViewGroup viewGroup;
        String str;
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        boolean z2;
        AuthJsbType authJsbType;
        boolean z3;
        C2334611GKa c2334611GKaLJIIIZ;
        HashMap<String, ScopeInfo> mapLIZLLL;
        ScopeInfo scopeInfo;
        String desc;
        AuthJsbType authJsbType2;
        boolean z4;
        C2334611GKa c2334611GKaLJIIIZ2;
        Map<String, String> mapLJ;
        Map<String, String> mapLJ2;
        int iLIZJ;
        int i;
        C2334611GKa c2334611GKaLJIIIZ3;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334611GKa c2334611GKaLJIIIZ4;
        HashMap<String, ScopeInfo> mapLIZLLL2;
        ScopeInfo scopeInfo2;
        String desc2;
        int iLIZJ2;
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageInfo=");
        sb.append(GsonUtil.toJson(pageInfo));
        C535900KtF.LIZ("AUTH_AwemeAuthFragment", StringBuilderCache.release(sb));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        View view = getView();
        if (view == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_w)) == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        final ArrayList arrayList = new ArrayList();
        Iterator<String> it = pageInfo.getScopes().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z5 = false;
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str2 = next;
            AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
            if (authLevelViewModel != null) {
                authJsbType2 = authLevelViewModel.b;
            } else {
                authJsbType2 = null;
            }
            if (authJsbType2 == AuthJsbType.AUTH_TEMPLATE && Intrinsics.areEqual("message.once.send", str2)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                C2334661GKf c2334661GKfLJJLIIIJLJLI2 = authInfoV4Response.LJJLIIIJLJLI();
                if (c2334661GKfLJJLIIIJLJLI2 != null && (c2334611GKaLJIIIZ2 = c2334661GKfLJJLIIIJLJLI2.LJIIIZ()) != null && (mapLJ = c2334611GKaLJIIIZ2.LJ()) != null && !mapLJ.isEmpty()) {
                    C2334661GKf c2334661GKfLJJLIIIJLJLI3 = authInfoV4Response.LJJLIIIJLJLI();
                    if (c2334661GKfLJJLIIIJLJLI3 != null && (c2334611GKaLJIIIZ3 = c2334661GKfLJJLIIIJLJLI3.LJIIIZ()) != null) {
                        mapLJ2 = c2334611GKaLJIIIZ3.LJ();
                    } else {
                        mapLJ2 = null;
                    }
                    Intrinsics.checkNotNull(mapLJ2);
                    for (Map.Entry<String, String> entry : mapLJ2.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (value != null && value.length() != 0 && value != null) {
                            if (pageInfo.getCanUserSelect()) {
                                C2334631GKc.LIZ.getClass();
                                iLIZJ = C2334631GKc.LIZJ(key, authorizationRequest, authParams);
                                if (iLIZJ != 0 && iLIZJ != 1) {
                                    if (iLIZJ == 2 || iLIZJ == 3) {
                                    }
                                    arrayList.add(new C1GKG(iLIZJ, i, key, value, "", null, null));
                                } else {
                                    z5 = true;
                                }
                                i = 10;
                                arrayList.add(new C1GKG(iLIZJ, i, key, value, "", null, null));
                            } else {
                                iLIZJ = 2;
                            }
                            i = 50;
                            arrayList.add(new C1GKG(iLIZJ, i, key, value, "", null, null));
                        }
                    }
                }
            } else if (!pageInfo.getHideScopeDesc() && (c2334661GKfLJJLIIIJLJLI = authInfoV4Response.LJJLIIIJLJLI()) != null && (c2334611GKaLJIIIZ4 = c2334661GKfLJJLIIIJLJLI.LJIIIZ()) != null && (mapLIZLLL2 = c2334611GKaLJIIIZ4.LIZLLL()) != null && (scopeInfo2 = mapLIZLLL2.get(str2)) != null && (desc2 = scopeInfo2.getDesc()) != null && desc2.length() != 0 && desc2 != null) {
                if (pageInfo.getCanUserSelect()) {
                    C2334631GKc.LIZ.getClass();
                    iLIZJ2 = C2334631GKc.LIZJ(str2, authorizationRequest, authParams);
                    if (iLIZJ2 == 0 || iLIZJ2 == 1) {
                        z5 = true;
                    }
                } else {
                    iLIZJ2 = 2;
                }
                if (!scopeInfo2.getState()) {
                    booleanRef.element = true;
                }
                if (iLIZJ2 != 2 && iLIZJ2 != 3) {
                    i2 = 10;
                } else {
                    i2 = 50;
                }
                arrayList.add(new C1GKG(iLIZJ2, i2, str2, desc2, "", scopeInfo2.getShortScopeDesc(), scopeInfo2.getExplanation()));
            }
        }
        int size = arrayList.size();
        Iterator<Map.Entry<String, String>> it2 = pageInfo.getNoAuthScopes().entrySet().iterator();
        while (true) {
            str = "";
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, String> next2 = it2.next();
            C2334661GKf c2334661GKfLJJLIIIJLJLI4 = authInfoV4Response.LJJLIIIJLJLI();
            if (c2334661GKfLJJLIIIJLJLI4 != null && (c2334611GKaLJIIIZ = c2334661GKfLJJLIIIJLJLI4.LJIIIZ()) != null && (mapLIZLLL = c2334611GKaLJIIIZ.LIZLLL()) != null && (scopeInfo = mapLIZLLL.get(next2.getKey())) != null && (desc = scopeInfo.getDesc()) != null && desc.length() != 0 && desc != null) {
                String key2 = next2.getKey();
                String value2 = next2.getValue();
                if (value2 != null) {
                    str = value2;
                }
                arrayList.add(new C1GKG(4, 100, key2, desc, str, scopeInfo.getShortScopeDesc(), scopeInfo.getExplanation()));
            }
        }
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        if (size == 0 && (!arrayList.isEmpty()) && (!pageInfo.getScopes().contains("user_info") || pageInfo.getNoAuthScopes().containsKey("user_info"))) {
            z = true;
        } else {
            z = false;
        }
        booleanRef2.element = z;
        if (z) {
            AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
            if (authLevelViewModel2 != null) {
                authJsbType = authLevelViewModel2.b;
            } else {
                authJsbType = null;
            }
            if (authJsbType == AuthJsbType.AUTH_NORMAL) {
                z3 = true;
            } else {
                z3 = false;
            }
            booleanRef2.element = z3;
        }
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        if (!booleanRef2.element) {
            if (isHalfAndNewStyle() && arrayList.size() == 1 && !pageInfo.getScopes().contains("user_info") && ((C1GKG) arrayList.get(0)).LIZJ >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            booleanRef3.element = z2;
        }
        if (!arrayList.isEmpty()) {
            bindScopeItem(viewGroup, pageInfo, z5, arrayList, booleanRef3.element);
            if (!booleanRef3.element) {
                viewGroup.setVisibility(0);
            } else {
                ScrollView authPageScrollView = getAuthPageScrollView();
                if (authPageScrollView != null) {
                    layoutParams = authPageScrollView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getDp32();
                    layoutParams2.goneBottomMargin = getDp32();
                }
            }
        }
        DuxButton confirmButton = getConfirmButton();
        String actionText = pageInfo.getActionText();
        if (actionText != null) {
            str = actionText;
        }
        confirmButton.setText(str);
        if (booleanRef2.element) {
            confirmButton.setAlpha(0.34f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmButton, new View.OnClickListener() { // from class: X.1GKO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C1GKO.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C1GKO c1gko, View view2) throws Throwable {
                WeakReference<FragmentActivity> weakReference;
                FragmentActivity fragmentActivity;
                List<String> selectedScopes;
                C2334611GKa c2334611GKaLJIIIZ5;
                Map<String, String> mapLJ3;
                AuthLevelViewModel authLevelViewModel3;
                FragmentActivity fragmentActivity2;
                c1gko.getClass();
                String simpleName = null;
                if (!NoDoubleClickUtils.isDoubleClick(view2) && !c1gko.a.isSwitchingAccount()) {
                    AwemeAuthFragment awemeAuthFragment = c1gko.a;
                    if (!awemeAuthFragment.confirmedPrivacy && (authLevelViewModel3 = awemeAuthFragment.authLevelViewModel) != null && authLevelViewModel3.x == 1) {
                        WeakReference<FragmentActivity> weakReference2 = authLevelViewModel3.e;
                        if (weakReference2 != null && (fragmentActivity2 = weakReference2.get()) != null) {
                            DuxToast.showText(fragmentActivity2.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f1164fb));
                        }
                    } else if (!booleanRef2.element) {
                        AuthLevelViewModel authLevelViewModel4 = awemeAuthFragment.authLevelViewModel;
                        if (authLevelViewModel4 != null) {
                            Ref.BooleanRef booleanRef4 = booleanRef;
                            Ref.BooleanRef booleanRef5 = booleanRef3;
                            List<C1GKG> list = arrayList;
                            PageInfo pageInfo2 = pageInfo;
                            AuthInfoV4Response authInfoV4Response2 = authInfoV4Response;
                            if (booleanRef4.element) {
                                awemeAuthFragment.onCertificate();
                            } else if (authLevelViewModel4.b == AuthJsbType.AUTH_TEMPLATE) {
                                List<String> selectedScopes2 = awemeAuthFragment.getSelectedScopes();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : selectedScopes2) {
                                    C2334661GKf c2334661GKfLJJLIIIJLJLI5 = authInfoV4Response2.LJJLIIIJLJLI();
                                    if (c2334661GKfLJJLIIIJLJLI5 != null && (c2334611GKaLJIIIZ5 = c2334661GKfLJJLIIIJLJLI5.LJIIIZ()) != null && (mapLJ3 = c2334611GKaLJIIIZ5.LJ()) != null && mapLJ3.containsKey(obj)) {
                                        arrayList3.add(obj);
                                    } else {
                                        arrayList2.add(obj);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    arrayList2.add("message.once.send");
                                }
                                awemeAuthFragment.viewFinish("pass");
                                if (!(!arrayList3.isEmpty())) {
                                    arrayList3 = null;
                                }
                                authLevelViewModel4.Bl1(arrayList2, arrayList3);
                            } else if (booleanRef5.element) {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(list.get(0).LIZ);
                                awemeAuthFragment.viewFinish("pass");
                                authLevelViewModel4.Bl1(arrayList4, null);
                            } else {
                                awemeAuthFragment.viewFinish("pass");
                                if (pageInfo2.getHideScopeDesc()) {
                                    selectedScopes = pageInfo2.getScopes();
                                } else {
                                    selectedScopes = awemeAuthFragment.getSelectedScopes();
                                }
                                authLevelViewModel4.Bl1(selectedScopes, null);
                            }
                        }
                    } else {
                        AuthLevelViewModel authLevelViewModel5 = awemeAuthFragment.authLevelViewModel;
                        if (authLevelViewModel5 != null && (weakReference = authLevelViewModel5.e) != null && (fragmentActivity = weakReference.get()) != null) {
                            DuxToast.showText(fragmentActivity.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f1164fa));
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c1gko.toString());
                        sb2.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AwemeAuthFragment$bindScopes$6$1", "com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment$bindScopes$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.defaultSelect.clear();
        TreeSet<String> treeSet = this.defaultSelect;
        if (pageInfo.getHideScopeDesc()) {
            treeSet.addAll(pageInfo.getScopes());
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next3 = it3.next();
                if (getDefaultSelectedSet().contains(Integer.valueOf(((C1GKG) next3).LIZJ))) {
                    arrayList2.add(next3);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((C1GKG) it4.next()).LIZ);
            }
            treeSet.addAll(arrayList3);
        }
        return booleanRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindScopeItem(android.view.ViewGroup r19, final com.ss.android.ugc.aweme.openplatform.entity.PageInfo r20, boolean r21, java.util.List<X.C1GKG> r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment.bindScopeItem(android.view.ViewGroup, com.ss.android.ugc.aweme.openplatform.entity.PageInfo, boolean, java.util.List, boolean):void");
    }
}
