package com.ss.android.ugc.aweme.ad.feed.lynx;

import X.C1218100hh7;
import X.C146D;
import X.C1544500qBZ;
import X.C1556890qVY;
import X.C1556930qVc;
import X.C1556940qVd;
import X.C1556980qVh;
import X.C1557000qVj;
import X.C1558790qYc;
import X.C1558800qYd;
import X.C1567840qnD;
import X.C1572540qun;
import X.C1572550quo;
import X.C1673830tYA;
import X.C193D;
import X.C193J;
import X.C194A;
import X.C196Y;
import X.C20027413Hp;
import X.C20210413vn;
import X.C21401518iQ;
import X.C788480Upf;
import X.C929190aB8;
import X.C951690alQ;
import X.C951700alR;
import X.C951810alc;
import X.C959630ayE;
import X.InterfaceC944310aZW;
import X.ViewOnLayoutChangeListenerC1558810qYe;
import Y.AObjectS168S0100000_31;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.keva.Keva;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.exp.AdFeedbackBottomBarFrequencyDisableExp;
import com.ss.android.ugc.aweme.ad.feed.exp.LightFeedbackFpsExp;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.depend.AdSimilarTypeDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class FeedLynxAdLightFeedbackComponent extends BaseAdFeedComponent implements IBulletLifeCycle {
    public boolean A;
    public boolean B;
    public final JSONObject C;
    public Bundle D;
    public int E;
    public final Lazy F;
    public final Lazy G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8493J;
    public boolean K;
    public C1572540qun L;
    public C1567840qnD M;
    public C20210413vn N;

    /* renamed from: O, reason: collision with root package name */
    public final C20027413Hp f8494O;
    public final Lazy P;
    public final ViewOnLayoutChangeListenerC1558810qYe Q;
    public final AObjectS168S0100000_31 R;
    public final AObjectS168S0100000_31 S;
    public C1572550quo T;
    public C194A U;
    public C951700alR V;
    public ILynxClientDelegate W;

    /* renamed from: X, reason: collision with root package name */
    public final C1558800qYd f8495X;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FeedBottomLightFeedBackBar;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.N = null;
    }

    public final Aweme LJJLIIIJLJLI() {
        return this.a.getAweme();
    }

    public final BulletContainerView LJJLIIIJJIZ() {
        return (BulletContainerView) this.F.getValue();
    }

    public final Keva LJJLIIIJL() {
        Object value = this.P.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final AwemeRawAd LJJLIIIJLLLLLLLZ() {
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            return AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() throws JSONException {
        C1673830tYA<Boolean> c1673830tYA;
        QArchLiveData<Boolean> qArchLiveData;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1572540qun c1572540qun = this.L;
            if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null) {
                qArchLiveData.observe(fragment, this.f8495X);
            }
            C1567840qnD c1567840qnD = this.M;
            if (c1567840qnD != null && (c1673830tYA = c1567840qnD.a) != null) {
                c1673830tYA.observe(fragment, this.f8495X, false);
            }
        }
        C193J c193j = C193J.LIZIZ;
        String eventType = this.a.getEventType();
        c193j.getClass();
        if (C193J.LIZJ(eventType)) {
            LJJLJ(LJJLIIIJLJLI());
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<Boolean> c1673830tYA;
        QArchLiveData<Boolean> qArchLiveData;
        super.LJJJJLI();
        this.A = false;
        this.K = false;
        this.f8493J = false;
        LJJLIL(false, null);
        EventBusWrapper.unregister(this);
        C1558790qYc.LIZ.getClass();
        C1558790qYc.LIZIZ = false;
        C1558790qYc.LJ = null;
        C1558790qYc.LIZJ = 0L;
        C1558790qYc.LJFF = 1;
        C1572540qun c1572540qun = this.L;
        if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null) {
            qArchLiveData.removeObserver(this.f8495X);
        }
        C1567840qnD c1567840qnD = this.M;
        if (c1567840qnD != null && (c1673830tYA = c1567840qnD.a) != null) {
            c1673830tYA.removeObserver(this.f8495X);
        }
    }

    public final void LJJLIIJ() {
        QArchLiveData<Integer> qArchLiveData;
        BulletContainerView bulletContainerViewLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (bulletContainerViewLJJLIIIJJIZ != null && bulletContainerViewLJJLIIIJJIZ.getVisibility() == 8) {
            return;
        }
        Rect rectLIZLLL = ViewUtils.LIZLLL(LJJLIIIJJIZ());
        View view = (View) this.G.getValue();
        if (view != null) {
            int i = rectLIZLLL.top;
            if (view.getVisibility() != 8) {
                Context context = this.a.getContext();
                int iLJ = AdSimilarTypeDependImpl.LIZ().LJ(context, LJJLIIIJLJLI());
                Rect rectLIZLLL2 = ViewUtils.LIZLLL(view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin += (rectLIZLLL2.bottom - i) + ((int) UIUtils.dip2Px(context, 1.0f)) + iLJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                C1572550quo c1572550quo = this.T;
                if (c1572550quo != null && (qArchLiveData = c1572550quo.a) != null) {
                    qArchLiveData.setValue(Integer.valueOf((int) view.getY()));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1572550quo c1572550quo;
        C194A c194a;
        C951700alR c951700alR;
        C1572540qun c1572540qun;
        C1567840qnD c1567840qnD;
        super.LJJIJLIJ();
        this.B = false;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C20210413vn c20210413vn = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572550quo = (C1572550quo) viewModelProviderLIZ.get(C1572550quo.class);
            } else {
                c1572550quo = null;
            }
            this.T = c1572550quo;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c194a = (C194A) viewModelProviderLIZ2.get(C194A.class);
            } else {
                c194a = null;
            }
            this.U = c194a;
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                c951700alR = (C951700alR) viewModelProviderLIZ3.get(C951700alR.class);
            } else {
                c951700alR = null;
            }
            this.V = c951700alR;
            ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ4 != null) {
                c1572540qun = (C1572540qun) viewModelProviderLIZ4.get(C1572540qun.class);
            } else {
                c1572540qun = null;
            }
            this.L = c1572540qun;
            ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ5 != null) {
                c1567840qnD = (C1567840qnD) viewModelProviderLIZ5.get(C1567840qnD.class);
            } else {
                c1567840qnD = null;
            }
            this.M = c1567840qnD;
            if (((Boolean) LightFeedbackFpsExp.LIZ.getValue()).booleanValue()) {
                ViewModelProvider viewModelProviderLIZ6 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ6 != null) {
                    c20210413vn = (C20210413vn) viewModelProviderLIZ6.get(C20210413vn.class);
                }
                this.N = c20210413vn;
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.W = iLynxClientDelegate;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) throws JSONException {
        C1558790qYc.LIZ.getClass();
        C1558790qYc.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        LJJLIL(!command.LIZ, null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) throws JSONException {
        super.LJJJJI(str);
        C193J c193j = C193J.LIZIZ;
        String eventType = this.a.getEventType();
        c193j.getClass();
        if (!C193J.LIZJ(eventType)) {
            LJJLJ(LJJLIIIJLJLI());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void closeFeedbackView(C1557000qVj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJLIL(false, null);
        C193D.LIZLLL(LJJLIIIJLJLI());
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJI(params);
        C1558790qYc.LIZ.getClass();
        if (C1558790qYc.LIZIZ) {
            C1558790qYc.LJFF++;
            IKitViewService iKitViewService = C1558790qYc.LJ;
            if (iKitViewService != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("number", C1558790qYc.LJFF);
                iKitViewService.sendEvent("feedVideoPlay", jSONObject);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void lightFeedbackDelete(C959630ayE lightFeedbackDeleteEvent) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(lightFeedbackDeleteEvent, "lightFeedbackDeleteEvent");
        int i = lightFeedbackDeleteEvent.LIZIZ;
        BulletContainerView bulletContainerViewLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (bulletContainerViewLJJLIIIJJIZ != null) {
            iHashCode = bulletContainerViewLJJLIIIJJIZ.hashCode();
        } else {
            iHashCode = 0;
        }
        if (i != iHashCode) {
            AdALogHelper.LIZIZ("bullet", "hash 不匹配");
            return;
        }
        if (lightFeedbackDeleteEvent.LIZ == 0) {
            C196Y.LIZIZ.LJIJ(LJJLIIIJLJLI(), this.a.getEventType());
        }
        C193D.LIZLLL(LJJLIIIJLJLI());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0qYe] */
    public FeedLynxAdLightFeedbackComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = new JSONObject();
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 285));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 284));
        this.f8494O = new C20027413Hp("light_feedback_show", 0L, 6);
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(360));
        this.Q = new View.OnLayoutChangeListener() { // from class: X.0qYe
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJJLIIJ();
            }
        };
        this.R = new AObjectS168S0100000_31(this, 11);
        this.S = new AObjectS168S0100000_31(this, 12);
        this.f8495X = C1558800qYd.a;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void animationParams(C1556980qVh event) {
        String webUrl;
        String packageName;
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerViewLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (bulletContainerViewLJJLIIIJJIZ != null && event.LIZIZ == bulletContainerViewLJJLIIIJJIZ.hashCode()) {
            C788480Upf c788480Upf = event.LIZ;
            if (c788480Upf.LIZIZ < 0) {
                LJJLIL(false, null);
                return;
            }
            if (c788480Upf.LIZ > 0.0d) {
                LJJLIL(true, c788480Upf);
                BulletContainerView bulletContainerViewLJJLIIIJJIZ2 = LJJLIIIJJIZ();
                if (bulletContainerViewLJJLIIIJJIZ2 != null && bulletContainerViewLJJLIIIJJIZ2.getVisibility() == 0 && !this.I) {
                    this.I = true;
                    if (this.H) {
                        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
                        if (!((Boolean) AdFeedbackBottomBarFrequencyDisableExp.LIZ.getValue()).booleanValue() && awemeLJJLIIIJLJLI != null) {
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
                            if (awemeRawAdLIZIZ != null && (packageName = awemeRawAdLIZIZ.getPackageName()) != null) {
                                LJJLIIIJL().storeLong(packageName, System.currentTimeMillis());
                            }
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
                            if (awemeRawAdLIZIZ2 != null && (webUrl = awemeRawAdLIZIZ2.getWebUrl()) != null) {
                                LJJLIIIJL().storeLong(webUrl, System.currentTimeMillis());
                            }
                        }
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend != null) {
                            iAppLogDepend.onEventV3Map("transfeedbackshow", new HashMap());
                            return;
                        }
                        return;
                    }
                    C193D.LJ(LJJLIIIJLJLI(), event.LIZJ, event.LIZLLL, event.LJ);
                    return;
                }
                return;
            }
            LJJLIL(false, c788480Upf);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openLynxDialog(C1218100hh7 event) {
        int iIntValue;
        C1556890qVY c1556890qVY;
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerViewLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (bulletContainerViewLJJLIIIJJIZ != null && event.LIZIZ == bulletContainerViewLJJLIIIJJIZ.hashCode() && event.LIZ.LIZ.length() != 0 && event.LIZ.LIZIZ > 0.0d && (this.a.getContext() instanceof Activity)) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            C929190aB8<C1556940qVd> c929190aB8 = new C929190aB8<C1556940qVd>() { // from class: X.0qVe
                {
                    new C1556940qVd(0);
                }
            };
            c929190aB8.LIZ(new ALambdaS504S0200000_31(event, this, 60));
            C1556940qVd params = c929190aB8.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(params, "params");
            Integer num = params.LIZLLL;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.id.zh;
            }
            FrameLayout frameLayoutLIZ = C1556930qVc.LIZ(activity);
            C1556890qVY c1556890qVY2 = null;
            if (frameLayoutLIZ != null) {
                c1556890qVY = (C1556890qVY) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLIZ, iIntValue);
            } else {
                c1556890qVY = null;
            }
            if (c1556890qVY instanceof C1556890qVY) {
                c1556890qVY2 = c1556890qVY;
            }
            Bundle bundle = params.LIZJ;
            if (bundle != null) {
                bundle.remove("__x_session_id");
            }
            if (c1556890qVY2 == null) {
                c1556890qVY2 = new C1556890qVY(activity);
                c1556890qVY2.setId(iIntValue);
                SceneContextHookUtil.setViewInvokePoint(c1556890qVY2, "com.ss.android.ugc.aweme.ad.feed.feedback.AdConvertFeedbackWebPageView$Companion.init()");
                c1556890qVY2.g = params;
                FrameLayout frameLayoutLIZ2 = C1556930qVc.LIZ(activity);
                if (frameLayoutLIZ2 != null) {
                    frameLayoutLIZ2.addView(c1556890qVY2);
                }
            }
            c1556890qVY2.LIZIZ(new C788480Upf(300L, null, event.LIZ.LIZIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(com.ss.android.ugc.aweme.feed.model.Aweme r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent.LJJLJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        AdALogHelper.LJIIIIZZ("bullet", "onKitViewCreate");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        AdALogHelper.LJIIIIZZ("bullet", "onLoadStart");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        AdALogHelper.LJIIIIZZ("bullet", "onLoadFail");
        this.B = false;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        long jLongValue;
        Long creativeId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(uri, "uri");
        AdALogHelper.LJIIIIZZ("bullet", "onLoadUriSuccess");
        BulletContainerView bulletContainerViewLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (bulletContainerViewLJJLIIIJJIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bulletContainerViewLJJLIIIJJIZ, R.id.fp_)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        C1558790qYc c1558790qYc = C1558790qYc.LIZ;
        AwemeRawAd awemeRawAdLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
        if (awemeRawAdLJJLIIIJLLLLLLLZ != null && (creativeId = awemeRawAdLJJLIIIJLLLLLLLZ.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c1558790qYc.getClass();
        C1558790qYc.LIZLLL = jLongValue;
        C1558790qYc.LJ = iKitViewService;
        this.B = true;
    }

    public final void LJJLIL(boolean z, C788480Upf c788480Upf) {
        if (this.A && this.B && z && !C193D.LIZIZ(LJJLIIIJLJLI()) && !this.K) {
            BulletContainerView bulletContainerViewLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (bulletContainerViewLJJLIIIJJIZ != null) {
                bulletContainerViewLJJLIIIJJIZ.setVisibility(0);
            }
            BulletContainerView bulletContainerViewLJJLIIIJJIZ2 = LJJLIIIJJIZ();
            if (bulletContainerViewLJJLIIIJJIZ2 != null) {
                bulletContainerViewLJJLIIIJJIZ2.addOnLayoutChangeListener(this.Q);
            }
            if (c788480Upf != null) {
                int iDp2px = UnitUtils.dp2px(c788480Upf.LIZ);
                ValueAnimator valueAnimatorLIZ = C193D.LIZ(LJJLIIIJJIZ(), this.E, iDp2px, c788480Upf.LIZIZ);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new AnimatorListenerAdapter() { // from class: X.0qYa
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        C1673830tYA<C20027413Hp> c1673830tYA;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent = this.a;
                        C20210413vn c20210413vn = feedLynxAdLightFeedbackComponent.N;
                        if (c20210413vn != null && (c1673830tYA = c20210413vn.a) != null) {
                            c1673830tYA.setValue(feedLynxAdLightFeedbackComponent.f8494O);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        ViewGroup.LayoutParams layoutParams;
                        C1673830tYA<C20027413Hp> c1673830tYA;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        BulletContainerView bulletContainerViewLJJLIIIJJIZ3 = this.a.LJJLIIIJJIZ();
                        if (bulletContainerViewLJJLIIIJJIZ3 != null) {
                            layoutParams = bulletContainerViewLJJLIIIJJIZ3.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = -2;
                            }
                        } else {
                            layoutParams = null;
                        }
                        BulletContainerView bulletContainerViewLJJLIIIJJIZ4 = this.a.LJJLIIIJJIZ();
                        if (bulletContainerViewLJJLIIIJJIZ4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerViewLJJLIIIJJIZ4, layoutParams);
                        }
                        FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent = this.a;
                        C20210413vn c20210413vn = feedLynxAdLightFeedbackComponent.N;
                        if (c20210413vn != null && (c1673830tYA = c20210413vn.b) != null) {
                            c1673830tYA.setValue(feedLynxAdLightFeedbackComponent.f8494O);
                        }
                    }
                });
                valueAnimatorLIZ.start();
                this.E = iDp2px;
                return;
            }
            return;
        }
        if (c788480Upf != null) {
            ValueAnimator valueAnimatorLIZ2 = C193D.LIZ(LJJLIIIJJIZ(), this.E, 0, c788480Upf.LIZIZ);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ2, new AnimatorListenerAdapter() { // from class: X.0qYb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    C1673830tYA<C20027413Hp> c1673830tYA;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent = this.a;
                    C20210413vn c20210413vn = feedLynxAdLightFeedbackComponent.N;
                    if (c20210413vn != null && (c1673830tYA = c20210413vn.a) != null) {
                        c1673830tYA.setValue(feedLynxAdLightFeedbackComponent.f8494O);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    C1673830tYA<C20027413Hp> c1673830tYA;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    BulletContainerView bulletContainerViewLJJLIIIJJIZ3 = this.a.LJJLIIIJJIZ();
                    if (bulletContainerViewLJJLIIIJJIZ3 != null) {
                        bulletContainerViewLJJLIIIJJIZ3.setVisibility(8);
                    }
                    BulletContainerView bulletContainerViewLJJLIIIJJIZ4 = this.a.LJJLIIIJJIZ();
                    if (bulletContainerViewLJJLIIIJJIZ4 != null) {
                        bulletContainerViewLJJLIIIJJIZ4.removeOnLayoutChangeListener(this.a.Q);
                    }
                    FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent = this.a;
                    C20210413vn c20210413vn = feedLynxAdLightFeedbackComponent.N;
                    if (c20210413vn != null && (c1673830tYA = c20210413vn.b) != null) {
                        c1673830tYA.setValue(feedLynxAdLightFeedbackComponent.f8494O);
                    }
                }
            });
            valueAnimatorLIZ2.start();
        } else {
            BulletContainerView bulletContainerViewLJJLIIIJJIZ3 = LJJLIIIJJIZ();
            if (bulletContainerViewLJJLIIIJJIZ3 != null) {
                bulletContainerViewLJJLIIIJJIZ3.setVisibility(8);
            }
            BulletContainerView bulletContainerViewLJJLIIIJJIZ4 = LJJLIIIJJIZ();
            if (bulletContainerViewLJJLIIIJJIZ4 != null) {
                bulletContainerViewLJJLIIIJJIZ4.removeOnLayoutChangeListener(this.Q);
            }
        }
        this.E = 0;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        AdALogHelper.LJIIIIZZ("bullet", "onLoadModelSuccess");
    }
}
