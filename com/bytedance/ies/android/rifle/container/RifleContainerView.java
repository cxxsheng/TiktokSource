package com.bytedance.ies.android.rifle.container;

import X.C0KZV;
import X.C0XNL;
import X.C1540990q5u;
import X.C1541590q6s;
import X.C1542940q93;
import X.C1543260q9Z;
import X.C1543300q9d;
import X.InterfaceC1541330q6S;
import X.InterfaceC1541350q6U;
import X.InterfaceC1544060qAr;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS150S0400000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class RifleContainerView extends BulletContainerView implements InterfaceC1544060qAr {
    public C1543260q9Z a;
    public IKitViewService b;
    public Activity c;
    public SSWebView d;
    public View e;
    public String f;
    public IBulletActivityWrapper g;
    public BDXContainerModel h;

    public RifleContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public final Activity getActivity() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public IBulletActivityWrapper getActivityWrapper() {
        return this.g;
    }

    public final IKitViewService getKitViewService() {
        return this.b;
    }

    public final C1543260q9Z getRootContainer() {
        return this.a;
    }

    public final SSWebView getWebView() {
        return this.d;
    }

    @Override // X.InterfaceC1544060qAr
    public final boolean hideLoading() {
        dispatchHideLoading();
        return true;
    }

    @Override // X.InterfaceC1544060qAr
    public final boolean showLoading() {
        dispatchShowLoading();
        return true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            c1543260q9Z.LJIILL();
        }
        C1543260q9Z c1543260q9Z2 = this.a;
        if (c1543260q9Z2 != null) {
            c1543260q9Z2.LJIJJ();
        }
    }

    public final void LJJIFFI() {
        Activity activityLIZ;
        if (getActivityWrapper() == null && (activityLIZ = C1543300q9d.LIZ(getContext())) != null) {
            setActivityWrapper(new C1541590q6s(activityLIZ));
        }
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            IBulletActivityWrapper activityWrapper = getActivityWrapper();
            if (activityWrapper != null) {
                Activity activity = activityWrapper.getActivity();
                if (activity != null) {
                    c1543260q9Z.y = activity;
                } else {
                    activity = null;
                }
                this.c = activity;
            }
            C1542940q93 c1542940q93 = new C1542940q93(c1543260q9Z);
            IBulletActivityWrapper activityWrapper2 = getActivityWrapper();
            if (activityWrapper2 != null) {
                activityWrapper2.LJI(c1542940q93);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void bind(String str) {
        super.bind(str);
    }

    public final void setActivity(Activity activity) {
        this.c = activity;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
        this.g = iBulletActivityWrapper;
    }

    public final void setIsAutoReleasableWhenDetached(boolean z) {
        setAutoReleasableWhenDetached(z);
    }

    public final void setKitViewService(IKitViewService iKitViewService) {
        this.b = iKitViewService;
    }

    public final void setRootContainer(C1543260q9Z c1543260q9Z) {
        this.a = c1543260q9Z;
    }

    public final void setWebView(SSWebView sSWebView) {
        this.d = sSWebView;
    }

    public final void setAutoReleaseWhenDetached(boolean z) {
        IBulletActivityWrapper activityWrapper;
        setAutoReleasableWhenDetached(z);
        if (!isAutoReleasableWhenDetached() && (activityWrapper = getActivityWrapper()) != null) {
            activityWrapper.LJI(new BaseBulletActivityDelegate() { // from class: X.0q6i
                @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onDestroy(Activity activity) {
                    this.a.release();
                }
            });
        }
    }

    public void LJJIII(RifleLoaderBuilder rifleLoaderBuilder) {
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            ViewParent parent = getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            c1543260q9Z.LIZJ(context, rifleLoaderBuilder, true, (ViewGroup) parent);
        }
        C1543260q9Z c1543260q9Z2 = this.a;
        if (c1543260q9Z2 != null) {
            c1543260q9Z2.f3408O = this;
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleContainerView", "com_bytedance_ies_android_rifle_container_RifleContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable th) {
        super.onLoadFail(uri, th);
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            c1543260q9Z.onLoadFail(uri, th);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        super.onLoadStart(uri, iBulletContainer);
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            c1543260q9Z.onLoadStart(uri, iBulletContainer);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        KitType kitType;
        super.onKitViewCreate(uri, iKitViewService);
        View view = null;
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.WEB) {
            View viewRealView = iKitViewService.realView();
            if (viewRealView instanceof SSWebView) {
                view = viewRealView;
            }
            this.d = (SSWebView) view;
        }
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            c1543260q9Z.onKitViewCreate(uri, iKitViewService);
        }
        this.b = iKitViewService;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        UIColorParam uIColorParamLIZJ;
        BDXContainerModel bDXContainerModel = this.h;
        if (bDXContainerModel != null && (uIColorParamLIZJ = bDXContainerModel.LIZJ()) != null) {
            uIColorParamLIZJ.getValue();
        }
        C0KZV.LIZ("RifleContainerView");
        super.onLoadUriSuccess(uri, iKitViewService);
        setBackgroundColor(0);
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            c1543260q9Z.onLoadUriSuccess(uri, iKitViewService);
        }
    }

    public final void LJJI(String str, RifleLoaderBuilder rifleLoaderBuilder) {
        String packageName;
        InterfaceC1541330q6S interfaceC1541330q6SLIZ;
        bind(str);
        rifleLoaderBuilder.getClass();
        BuiltPackageBundleType builtPackageBundleType = rifleLoaderBuilder.LJIIIZ;
        InterfaceC1541330q6S interfaceC1541330q6S = null;
        if (builtPackageBundleType != null) {
            packageName = builtPackageBundleType.getPackageName();
        } else {
            packageName = null;
        }
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IServiceCenter iServiceCenterInstance = companion.instance();
        if (packageName == null) {
            packageName = "Rifle";
        }
        InterfaceC1541350q6U interfaceC1541350q6U = (InterfaceC1541350q6U) iServiceCenterInstance.get(packageName, InterfaceC1541350q6U.class);
        if (interfaceC1541350q6U == null || (interfaceC1541330q6SLIZ = interfaceC1541350q6U.LIZ(new ContextProviderFactory())) == null) {
            InterfaceC1541350q6U interfaceC1541350q6U2 = (InterfaceC1541350q6U) companion.instance().get(InterfaceC1541350q6U.class);
            if (interfaceC1541350q6U2 != null) {
                interfaceC1541330q6SLIZ = interfaceC1541350q6U2.LIZ(new ContextProviderFactory());
            } else {
                interfaceC1541330q6SLIZ = null;
            }
        }
        if (interfaceC1541330q6SLIZ instanceof C1543260q9Z) {
            interfaceC1541330q6S = interfaceC1541330q6SLIZ;
        }
        C1543260q9Z c1543260q9Z = (C1543260q9Z) interfaceC1541330q6S;
        this.a = c1543260q9Z;
        if (c1543260q9Z != null) {
            c1543260q9Z.A = this;
        }
        LJJIII(rifleLoaderBuilder);
        LJJIFFI();
        C1543260q9Z c1543260q9Z2 = this.a;
        if (c1543260q9Z2 != null) {
            getProviderFactory().registerWeakHolder(InterfaceC1541330q6S.class, c1543260q9Z2);
        }
    }

    public final void LJJII(RifleLoaderBuilder rifleLoaderBuilder, Uri uri) {
        ContextProviderFactory contextProviderFactory;
        View viewLIZIZ;
        FrameLayout.LayoutParams layoutParams;
        int gravity;
        int i;
        int i2;
        int i3;
        int[] margin;
        int[] margin2;
        int[] margin3;
        int[] margin4;
        if (!rifleLoaderBuilder.LIZIZ && Intrinsics.areEqual(this.f, uri.toString())) {
            return;
        }
        this.f = uri.toString();
        if (this.e == null && rifleLoaderBuilder.LJJIJL) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            ILoadingViewSetter iLoadingViewSetter = rifleLoaderBuilder.LJJIJIIJI;
            if (iLoadingViewSetter == null || (viewLIZIZ = iLoadingViewSetter.getLoadingView(context)) == null) {
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                viewLIZIZ = C1543300q9d.LIZIZ(context2);
            }
            ILoadingViewSetter iLoadingViewSetter2 = rifleLoaderBuilder.LJJIJIIJI;
            if (iLoadingViewSetter2 == null || (layoutParams = iLoadingViewSetter2.getLayoutParams()) == null) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
                ILoadingViewSetter iLoadingViewSetter3 = rifleLoaderBuilder.LJJIJIIJI;
                if (iLoadingViewSetter3 != null) {
                    gravity = iLoadingViewSetter3.getGravity();
                } else {
                    gravity = 17;
                }
                layoutParams.gravity = gravity;
                ILoadingViewSetter iLoadingViewSetter4 = rifleLoaderBuilder.LJJIJIIJI;
                int i4 = 0;
                if (iLoadingViewSetter4 != null && (margin4 = iLoadingViewSetter4.getMargin()) != null) {
                    i = margin4[0];
                } else {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                ILoadingViewSetter iLoadingViewSetter5 = rifleLoaderBuilder.LJJIJIIJI;
                if (iLoadingViewSetter5 != null && (margin3 = iLoadingViewSetter5.getMargin()) != null) {
                    i2 = margin3[1];
                } else {
                    i2 = 0;
                }
                layoutParams.topMargin = i2;
                ILoadingViewSetter iLoadingViewSetter6 = rifleLoaderBuilder.LJJIJIIJI;
                if (iLoadingViewSetter6 != null && (margin2 = iLoadingViewSetter6.getMargin()) != null) {
                    i3 = margin2[2];
                } else {
                    i3 = 0;
                }
                layoutParams.rightMargin = i3;
                ILoadingViewSetter iLoadingViewSetter7 = rifleLoaderBuilder.LJJIJIIJI;
                if (iLoadingViewSetter7 != null && (margin = iLoadingViewSetter7.getMargin()) != null) {
                    i4 = margin[3];
                }
                layoutParams.bottomMargin = i4;
            }
            setLoadingView(viewLIZIZ, layoutParams);
            this.e = viewLIZIZ;
        }
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z == null || (contextProviderFactory = c1543260q9Z.H) == null) {
            contextProviderFactory = rifleLoaderBuilder.LJ;
        }
        C1540990q5u.LIZJ(contextProviderFactory, rifleLoaderBuilder);
        C1540990q5u.LIZIZ(rifleLoaderBuilder, new ALambdaS150S0400000_31(this, uri, rifleLoaderBuilder, contextProviderFactory, 2));
    }

    public RifleContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setAutoReleasableWhenDetached(true);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        if (!(iSchemaModel instanceof BDXContainerModel)) {
            iSchemaModel = null;
        }
        BDXContainerModel bDXContainerModel = (BDXContainerModel) iSchemaModel;
        if (bDXContainerModel != null) {
            this.h = bDXContainerModel;
        }
        C1543260q9Z c1543260q9Z = this.a;
        if (c1543260q9Z != null) {
            c1543260q9Z.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        }
    }

    public /* synthetic */ RifleContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setLoadingView(View view, int i, int i2, int i3, int i4, int i5) {
        this.e = view;
        super.setLoadingView(view, i, i2, i3, i4, i5);
    }
}
