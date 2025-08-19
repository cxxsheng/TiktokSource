package com.bytedance.android.sif.container;

import X.AbstractC1543270q9a;
import X.C0HDU;
import X.C0XNL;
import X.C1541770q7A;
import X.C1541790q7C;
import X.C1542440q8F;
import X.C1548490qI0;
import X.C19567211aF;
import X.InterfaceC1541820q7F;
import X.InterfaceC1544030qAo;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.sif.event.SifAdLogUtils;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class SifContainerView extends BulletContainerView implements InterfaceC1544030qAo {
    public AbstractC1543270q9a a;
    public IKitViewService b;
    public Activity c;
    public SSWebView d;
    public String e;
    public final boolean f;
    public IBulletActivityWrapper g;
    public long h;
    public final C1541790q7C i;
    public BDXContainerModel j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SifContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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

    public final AbstractC1543270q9a getRootContainer() {
        return this.a;
    }

    public final SSWebView getWebView() {
        return this.d;
    }

    @Override // X.InterfaceC1544030qAo
    public final boolean hideLoading() {
        dispatchHideLoading();
        return true;
    }

    @Override // X.InterfaceC1544030qAo
    public final boolean showLoading() {
        dispatchShowLoading();
        return true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        super.onBulletViewCreate();
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onBulletViewCreate();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() throws JSONException {
        super.onBulletViewRelease();
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onBulletViewRelease();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.LJIIL();
        }
        AbstractC1543270q9a abstractC1543270q9a2 = this.a;
        if (abstractC1543270q9a2 != null) {
            abstractC1543270q9a2.LJIILLIIL();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC1541820q7F interfaceC1541820q7F;
        super.onAttachedToWindow();
        if (this.f && (interfaceC1541820q7F = (InterfaceC1541820q7F) BDASdkServiceManager.Companion.getService(InterfaceC1541820q7F.class, null)) != null) {
            interfaceC1541820q7F.LIZJ(this.i);
        }
        this.h = System.currentTimeMillis();
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.LIZ();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        boolean z;
        InterfaceC1541820q7F interfaceC1541820q7F;
        super.onDetachedFromWindow();
        KitType kitType = null;
        if (this.f && (interfaceC1541820q7F = (InterfaceC1541820q7F) BDASdkServiceManager.Companion.getService(InterfaceC1541820q7F.class, null)) != null) {
            interfaceC1541820q7F.LIZIZ(this.i);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        C1548490qI0 c1548490qI0 = (C1548490qI0) extraSchemaModelOfType(C1548490qI0.class);
        IKitViewService iKitViewService = this.b;
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        }
        if (kitType == KitType.LYNX) {
            z = true;
        } else {
            z = false;
        }
        SifAdLogUtils.LIZIZ(c1548490qI0, jCurrentTimeMillis, z);
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.LJIILLIIL();
        }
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

    public final void setRootContainer(AbstractC1543270q9a abstractC1543270q9a) {
        this.a = abstractC1543270q9a;
    }

    public final void setWebView(SSWebView sSWebView) {
        this.d = sSWebView;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void bind(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        super.bind(bid);
    }

    public final void setAutoReleaseWhenDetached(boolean z) {
        IBulletActivityWrapper activityWrapper;
        setAutoReleasableWhenDetached(z);
        if (!isAutoReleasableWhenDetached() && (activityWrapper = getActivityWrapper()) != null) {
            activityWrapper.LJI(new BaseBulletActivityDelegate() { // from class: X.0q7E
                @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onDestroy(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a.release();
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.con.SifContainerView", "com_bytedance_android_sif_container_SifContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onLoadStart(uri, iBulletContainer);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onRuntimeReady(uri, iKitViewService);
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onRuntimeReady(uri, iKitViewService);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onFallback(uri, e);
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onFallback(uri, e);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onLoadFail(uri, e);
        }
    }

    public final void LJJ(SifLoaderBuilder sifLoaderBuilder, Uri uri) {
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        Intrinsics.checkNotNullParameter(uri, "uri");
        sifLoaderBuilder.getClass();
        if (Intrinsics.areEqual(this.e, uri.toString())) {
            return;
        }
        this.e = uri.toString();
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a == null || (contextProviderFactory = abstractC1543270q9a.N) == null) {
            contextProviderFactory = sifLoaderBuilder.LJFF;
        }
        C1541770q7A.LIZIZ(contextProviderFactory, sifLoaderBuilder);
        loadUri(uri, sifLoaderBuilder.LIZJ, contextProviderFactory, null);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        KitType kitType;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        SSWebView sSWebView = null;
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.WEB) {
            View viewRealView = iKitViewService.realView();
            if (viewRealView instanceof SSWebView) {
                sSWebView = (SSWebView) viewRealView;
            }
            this.d = sSWebView;
        }
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onKitViewCreate(uri, iKitViewService);
        }
        this.b = iKitViewService;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        Integer value;
        UIColorParam uIColorParamLIZJ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        BDXContainerModel bDXContainerModel = this.j;
        if (bDXContainerModel != null && (uIColorParamLIZJ = bDXContainerModel.LIZJ()) != null) {
            value = uIColorParamLIZJ.getValue();
        } else {
            value = null;
        }
        SifLogger.d("SifContainerView", String.valueOf(value));
        super.onLoadUriSuccess(uri, iKitViewService);
        setBackgroundColor(0);
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onLoadUriSuccess(uri, iKitViewService);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0q7C] */
    public SifContainerView(Context context, AttributeSet attributeSet, int i) {
        boolean zLJIIJ;
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            zLJIIJ = c1542440q8F.LJIIJ();
        } else {
            zLJIIJ = false;
        }
        this.f = zLJIIJ;
        this.i = new C0HDU() { // from class: X.0q7C
            @Override // X.C0HDU
            public final void LIZ() throws JSONException {
                SifAdLogUtils.LIZ((C1548490qI0) this.LIZ.extraSchemaModelOfType(C1548490qI0.class), SifAdLogUtils.DisplayType.CARD);
            }
        };
        setAutoReleasableWhenDetached(true);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BDXContainerModel bDXContainerModel;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        }
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
            this.j = bDXContainerModel;
        }
    }

    public /* synthetic */ SifContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
