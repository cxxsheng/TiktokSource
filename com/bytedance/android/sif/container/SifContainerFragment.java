package com.bytedance.android.sif.container;

import X.AbstractC1543270q9a;
import X.C1541590q6s;
import X.C1541600q6t;
import X.C1541670q70;
import X.C1541770q7A;
import X.C1542930q92;
import X.C1543410q9o;
import X.C827810WSq;
import X.InterfaceC1541530q6m;
import X.InterfaceC1541550q6o;
import X.InterfaceC1544030qAo;
import X.InterfaceC827820WSr;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.android.sif.container.SifContainerFragment;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.settings.SifSettingManager;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelTransformer;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS179S0400000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SifContainerFragment extends AbsFragment implements IBulletContainer, InterfaceC1544030qAo {
    public IBulletActivityWrapper c;
    public AbstractC1543270q9a d;
    public SifLoaderBuilder e;
    public Uri f;
    public BulletContainerView g;
    public boolean h;
    public C1541670q70 j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f7298m;
    public boolean o;
    public boolean q;
    public final Map<Integer, View> r = new LinkedHashMap();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(82));
    public final C1541600q6t p = new IBulletLifeCycle.Base() { // from class: X.0q6t
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onBulletViewCreate() {
            AbstractC1543270q9a abstractC1543270q9a;
            SifLogger.d("sif-bullet", "fragment onBulletViewCreate");
            if (this.a.vV() && (abstractC1543270q9a = this.a.d) != null) {
                abstractC1543270q9a.onBulletViewCreate();
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onBulletViewRelease() throws JSONException {
            AbstractC1543270q9a abstractC1543270q9a;
            SifLogger.d("sif-bullet", "fragment onBulletViewRelease");
            if (this.a.vV() && (abstractC1543270q9a = this.a.d) != null) {
                abstractC1543270q9a.onBulletViewRelease();
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onFallback(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            SifLogger.d("sif-bullet", "fragment onFallback");
            SifContainerFragment sifContainerFragment = this.a;
            sifContainerFragment.o = true;
            AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.onFallback(uri, e);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(uri, "uri");
            SifLogger.d("sif-bullet", "fragment onKitViewCreate");
            SifContainerFragment sifContainerFragment = this.a;
            sifContainerFragment.o = false;
            AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.onKitViewCreate(uri, iKitViewService);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            SifLogger.d("sif-bullet", "fragment onLoadStart");
            AbstractC1543270q9a abstractC1543270q9a = this.a.d;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.onLoadStart(uri, iBulletContainer);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            SifLogger.d("sif-bullet", "fragment onLoadFail");
            if (this.a.o) {
                C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                if (c1542440q8F != null) {
                    boolValueOf = Boolean.valueOf(c1542440q8F.LJIILIIL());
                } else {
                    boolValueOf = null;
                }
                if (C0KXG.LIZ(boolValueOf)) {
                    SifContainerFragment sifContainerFragment = this.a;
                    SifLoaderBuilder sifLoaderBuilder = sifContainerFragment.e;
                    if (sifLoaderBuilder != null) {
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                        Uri uri2 = C1541770q7A.LIZJ(sifLoaderBuilder, string);
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        sifContainerFragment.f = uri2;
                        sifContainerFragment.wV(sifContainerFragment.getActivity(), false);
                    }
                    this.a.o = false;
                    return;
                }
            }
            SifContainerFragment sifContainerFragment2 = this.a;
            sifContainerFragment2.o = false;
            AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment2.d;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.onLoadFail(uri, e);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            KitType kitType;
            Intrinsics.checkNotNullParameter(uri, "uri");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fragment onLoadUriSuccess, kitType = ");
            Boolean boolValueOf = null;
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            sb.append(kitType);
            sb.append(", need adjustInputMode = ");
            Lazy<SifSettingManager> lazy = SifSettingManager.LIZIZ;
            C1541020q5x c1541020q5xLIZ = C1541260q6L.LIZ().LIZ();
            if (c1541020q5xLIZ != null) {
                boolValueOf = Boolean.valueOf(c1541020q5xLIZ.LIZJ());
            }
            sb.append(boolValueOf);
            SifLogger.d("sif-bullet", StringBuilderCache.release(sb));
            AbstractC1543270q9a abstractC1543270q9a = this.a.d;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.onLoadUriSuccess(uri, iKitViewService);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
            CommonExtraParamsBundle commonExtraParamsBundle;
            boolean zBooleanValue;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
            SifLogger.d("sif-bullet", "fragment onLoadModelSuccess");
            ISchemaModel kitModel = schemaModelUnion.getKitModel();
            BooleanParam booleanParam = null;
            if ((kitModel instanceof CommonExtraParamsBundle) && (commonExtraParamsBundle = (CommonExtraParamsBundle) kitModel) != null) {
                SifContainerFragment sifContainerFragment = this.a;
                BooleanParam booleanParam2 = commonExtraParamsBundle.LIZLLL;
                if (booleanParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("openPreRender");
                    booleanParam2 = null;
                }
                Boolean value = booleanParam2.getValue();
                boolean zBooleanValue2 = false;
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                sifContainerFragment.k = zBooleanValue;
                BooleanParam booleanParam3 = commonExtraParamsBundle.LJ;
                if (booleanParam3 != null) {
                    booleanParam = booleanParam3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("openReuse");
                }
                Boolean value2 = booleanParam.getValue();
                if (value2 != null) {
                    zBooleanValue2 = value2.booleanValue();
                }
                sifContainerFragment.l = zBooleanValue2;
            }
            AbstractC1543270q9a abstractC1543270q9a = this.a.d;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            }
            AbstractC1543270q9a abstractC1543270q9a2 = this.a.d;
            if (abstractC1543270q9a2 != null) {
                abstractC1543270q9a2.LIZ();
            }
        }
    };

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final Uri getProcessingUri() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/sif/container/SifContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SifContainerFragment";
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final SchemaModelUnion getSchemaModelUnion() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IBulletActivityWrapper getActivityWrapper() {
        return this.c;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void onEnterBackground() {
        IBulletContainer.DefaultImpls.onEnterBackground(this);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void onEnterForeground() {
        IBulletContainer.DefaultImpls.onEnterForeground(this);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final BulletContext getBulletContext() {
        return IBulletContainer.DefaultImpls.getBulletContext(this);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final Uri getCurrentUri() {
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getCurrentUri();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IKitViewService getKitView() {
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getKitView();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final ContextProviderFactory getProviderFactory() {
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getProviderFactory();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final String getSessionId() {
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getSessionId();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void reLoadUri() {
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.reLoadUri();
    }

    public final boolean vV() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1544030qAo
    public final boolean hideLoading() {
        try {
            BulletContainerView bulletContainerView = this.g;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            bulletContainerView.dispatchHideLoading();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.con.SifContainerFragment", "hiloa", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onDestroy(activity);
        }
        release();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1541670q70 c1541670q70 = this.j;
        if (c1541670q70 != null) {
            c1541670q70.LIZIZ();
        }
        ((LinkedHashMap) this.r).clear();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onPause();
        C1541670q70 c1541670q70 = this.j;
        if (c1541670q70 != null) {
            c1541670q70.LIZJ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onPause(activity);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onResume();
        C1541670q70 c1541670q70 = this.j;
        if (c1541670q70 != null) {
            c1541670q70.LIZLLL();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onResume(activity);
        }
    }

    @Override // X.InterfaceC1544030qAo
    public final boolean showLoading() {
        try {
            BulletContainerView bulletContainerView = this.g;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            bulletContainerView.dispatchShowLoading();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.con.SifContainerFragment", "sloa", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        View view;
        Object tag;
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onStop(activity);
        }
        AbstractC1543270q9a abstractC1543270q9a = this.d;
        if (abstractC1543270q9a != null && (view = abstractC1543270q9a.f3411J) != null && (tag = view.getTag(-8)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), (ViewTreeObserver.OnGlobalLayoutListener) tag);
            view.setTag(-8, null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        View view;
        Object tag;
        AbstractC1543270q9a abstractC1543270q9a = this.d;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.LJIIL();
        }
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        AbstractC1543270q9a abstractC1543270q9a2 = this.d;
        if (abstractC1543270q9a2 != null && (view = abstractC1543270q9a2.f3411J) != null && (tag = view.getTag(-8)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), (ViewTreeObserver.OnGlobalLayoutListener) tag);
            view.setTag(-8, null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0q6y] */
    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        View view;
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onStart(activity);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            final Window window = activity2.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "activity.window");
            AbstractC1543270q9a abstractC1543270q9a = this.d;
            if (abstractC1543270q9a != null) {
                view = abstractC1543270q9a.f3411J;
            } else {
                view = null;
            }
            final Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            final ?? r4 = new InterfaceC827820WSr() { // from class: X.0q6y
                @Override // X.InterfaceC827820WSr
                public final void LIZ(int i) {
                    KitType kitType;
                    IKitViewService iKitViewService;
                    AbstractC1543270q9a abstractC1543270q9a2 = this.LIZ.d;
                    ViewGroup viewGroupProvideBulletContainer = null;
                    if (abstractC1543270q9a2 != null && (iKitViewService = abstractC1543270q9a2.I) != null) {
                        kitType = iKitViewService.getKitType();
                    } else {
                        kitType = null;
                    }
                    if (kitType != KitType.WEB) {
                        return;
                    }
                    AbstractC1543270q9a abstractC1543270q9a3 = this.LIZ.d;
                    if (abstractC1543270q9a3 != null) {
                        viewGroupProvideBulletContainer = abstractC1543270q9a3.provideBulletContainer();
                    }
                    if ((viewGroupProvideBulletContainer instanceof FrameLayout) && viewGroupProvideBulletContainer != null) {
                        viewGroupProvideBulletContainer.setPadding(0, 0, 0, i);
                        viewGroupProvideBulletContainer.requestLayout();
                    }
                }
            };
            if (view != null && view.getTag(-8) == null) {
                C827810WSq.LIZIZ = 0;
                C827810WSq.LIZJ = 0;
                if ((window.getAttributes().flags & 512) != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = C827810WSq.LIZ(contextRequireContext, window);
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WSs
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() throws Resources.NotFoundException {
                        Window window2 = window;
                        Context context = contextRequireContext;
                        Ref.IntRef decorViewInvisibleHeightPre = intRef;
                        InterfaceC827820WSr listener = r4;
                        Intrinsics.checkNotNullParameter(window2, "$window");
                        Intrinsics.checkNotNullParameter(context, "$context");
                        Intrinsics.checkNotNullParameter(decorViewInvisibleHeightPre, "$decorViewInvisibleHeightPre");
                        Intrinsics.checkNotNullParameter(listener, "$listener");
                        int iLIZ = C827810WSq.LIZ(context, window2);
                        if (decorViewInvisibleHeightPre.element != iLIZ) {
                            listener.LIZ(iLIZ);
                            decorViewInvisibleHeightPre.element = iLIZ;
                        }
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), onGlobalLayoutListener);
                view.setTag(-8, onGlobalLayoutListener);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
        this.c = iBulletActivityWrapper;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void bind(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.f7298m = bid;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return (T) bulletContainerView.extraSchemaModelOfType(type);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return (T) bulletContainerView.getBulletService(clazz);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onActivityCreated(bundle);
        this.q = true;
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onCreate(activity, bundle);
        }
        wV(getActivity(), this.h);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        IBulletActivityWrapper iBulletActivityWrapper;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1541670q70 c1541670q70 = this.j;
        if (c1541670q70 != null) {
            c1541670q70.LIZ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onConfigurationChanged(activity, newConfig);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.onEvent(event);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        IBulletActivityWrapper iBulletActivityWrapper;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C1541670q70 c1541670q70 = this.j;
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onSaveInstanceState(activity, outState);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onViewStateRestored(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onRestoreInstanceState(activity, bundle);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1541670q70 c1541670q70 = this.j;
        if (c1541670q70 != null) {
            c1541670q70.LJ(view);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void reload(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.reload(contextProviderFactory, iBulletLifeCycle);
    }

    public final void wV(Context context, boolean z) {
        Uri uri;
        ContextProviderFactory contextProviderFactory;
        SifLoaderBuilder sifLoaderBuilder = this.e;
        if (sifLoaderBuilder != null && (uri = this.f) != null && !z) {
            if (!this.q) {
                this.h = false;
                return;
            }
            if (context != null) {
                uV(context, sifLoaderBuilder);
            }
            Bundle bundle = sifLoaderBuilder.LIZJ;
            AbstractC1543270q9a abstractC1543270q9a = this.d;
            if (abstractC1543270q9a == null || (contextProviderFactory = abstractC1543270q9a.N) == null) {
                contextProviderFactory = sifLoaderBuilder.LJFF;
            }
            xV(uri, bundle, contextProviderFactory);
        }
    }

    public final void uV(Context context, SifLoaderBuilder sifLoaderBuilder) {
        InterfaceC1541530q6m interfaceC1541530q6mLIZ;
        AbstractC1543270q9a abstractC1543270q9a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        if (this.d == null) {
            InterfaceC1541550q6o interfaceC1541550q6o = (InterfaceC1541550q6o) ServiceCenter.Companion.instance().get("sif", InterfaceC1541550q6o.class);
            if (interfaceC1541550q6o != null) {
                interfaceC1541530q6mLIZ = interfaceC1541550q6o.LIZ(new ContextProviderFactory());
            } else {
                interfaceC1541530q6mLIZ = null;
            }
            if (interfaceC1541530q6mLIZ instanceof AbstractC1543270q9a) {
                abstractC1543270q9a = (AbstractC1543270q9a) interfaceC1541530q6mLIZ;
            } else {
                abstractC1543270q9a = null;
            }
            this.d = abstractC1543270q9a;
            if (abstractC1543270q9a != null) {
                abstractC1543270q9a.LIZJ(context, sifLoaderBuilder, false, null);
            }
            AbstractC1543270q9a abstractC1543270q9a2 = this.d;
            if (abstractC1543270q9a2 != null) {
                abstractC1543270q9a2.L0 = this;
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        xV(uri, bundle, null);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void addEventObserver(String actionType, List<String> name, List<? extends JSONObject> params) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.addEventObserver(actionType, name, params);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        IBulletActivityWrapper iBulletActivityWrapper;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onActivityResult(activity, i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        IBulletActivityWrapper iBulletActivityWrapper;
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
        C1541670q70 c1541670q70 = this.j;
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onRequestPermissionsResult(activity, i, permissions, grantResults);
        }
    }

    public final void xV(Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory) {
        CacheItem cacheItemFetch;
        C1541770q7A.LIZIZ(contextProviderFactory, this.e);
        BulletContainerView originView = this.g;
        if (originView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            originView = null;
        }
        boolean z = this.k;
        boolean z2 = this.l;
        ALambdaS179S0400000_31 aLambdaS179S0400000_31 = new ALambdaS179S0400000_31(this, contextProviderFactory, uri, bundle, 0);
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(uri, "uri");
        IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get("sif", IPreRenderService.class);
        if (iPreRenderService != null && (cacheItemFetch = iPreRenderService.fetch(uri, z, z2, originView)) != null) {
            View view = cacheItemFetch.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
            aLambdaS179S0400000_31.invoke(view, cacheItemFetch.getCacheType());
            return;
        }
        aLambdaS179S0400000_31.invoke(originView, CacheType.NONE);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
        C1543410q9o c1543410q9o;
        String value;
        BDXPageModel bDXPageModel;
        StringParam title;
        BDXPageModel bDXPageModel2;
        BDXContainerModel bDXContainerModel;
        Intrinsics.checkNotNullParameter(type, "type");
        StringParam stringParam = null;
        if (uri == null) {
            return null;
        }
        if (bundle != null) {
            SchemaConfig schemaConfig = new SchemaConfig();
            schemaConfig.addInterceptor(new BundleInterceptor(bundle));
            SchemaService.Companion.getInstance().bindConfig(uri, schemaConfig);
        }
        SchemaService.Companion companion = SchemaService.Companion;
        SchemaModelUnion schemaModelUnion = new SchemaModelUnion(companion.getInstance().generateSchemaData(null, uri));
        BDXContainerModel bDXContainerModel2 = (BDXContainerModel) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXContainerModel.class);
        if (bDXContainerModel2 != null) {
            SchemaModelTransformer.INSTANCE.transform(bDXContainerModel2);
        }
        BDXPageModel bDXPageModel3 = (BDXPageModel) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXPageModel.class);
        if (bDXPageModel3 != null) {
            SchemaModelTransformer.INSTANCE.transform(bDXPageModel3);
        }
        ISchemaModel iSchemaModelGenerateSchemaModel = companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, type);
        schemaModelUnion.LIZIZ = bDXContainerModel2;
        schemaModelUnion.LIZJ = bDXPageModel3;
        schemaModelUnion.LIZLLL = iSchemaModelGenerateSchemaModel;
        AbstractC1543270q9a abstractC1543270q9a = this.d;
        if (abstractC1543270q9a != null) {
            ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
            if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
                abstractC1543270q9a.y = bDXContainerModel;
            }
            ISchemaModel iSchemaModel2 = schemaModelUnion.LIZJ;
            if ((iSchemaModel2 instanceof BDXPageModel) && (bDXPageModel2 = (BDXPageModel) iSchemaModel2) != null) {
                abstractC1543270q9a.z = bDXPageModel2;
            }
            ISchemaModel kitModel = schemaModelUnion.getKitModel();
            if ((kitModel instanceof C1543410q9o) && (c1543410q9o = (C1543410q9o) kitModel) != null) {
                BDXPageModel bDXPageModel4 = abstractC1543270q9a.z;
                if (bDXPageModel4 != null && (title = bDXPageModel4.getTitle()) != null) {
                    value = title.getValue();
                } else {
                    value = null;
                }
                if (TextUtils.isEmpty(value) && (bDXPageModel = abstractC1543270q9a.z) != null) {
                    StringParam stringParam2 = c1543410q9o.LJJ;
                    if (stringParam2 != null) {
                        stringParam = stringParam2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("bundleWebTitle");
                    }
                    bDXPageModel.setTitle(stringParam);
                }
            }
        }
        return schemaModelUnion;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1541670q70 c1541670q70 = this.j;
        FragmentActivity activity2 = getActivity();
        BulletContainerView bulletContainerView = null;
        if (activity2 != null) {
            SifLoaderBuilder sifLoaderBuilder = this.e;
            if (sifLoaderBuilder != null) {
                uV(activity2, sifLoaderBuilder);
            }
            if (this.c == null && (activity = getActivity()) != null) {
                this.c = new C1541590q6s(activity);
            }
            AbstractC1543270q9a abstractC1543270q9a = this.d;
            if (abstractC1543270q9a != null && (iBulletActivityWrapper = this.c) != null) {
                iBulletActivityWrapper.LJI(new C1542930q92(abstractC1543270q9a));
            }
            AbstractC1543270q9a abstractC1543270q9a2 = this.d;
            if (abstractC1543270q9a2 != null) {
                ViewGroup viewGroupProvideRootContainer = abstractC1543270q9a2.provideRootContainer(activity2);
                BulletContainerView bulletContainerView2 = new BulletContainerView(activity2, null, 0);
                if (vV()) {
                    bulletContainerView2.addLifeCycleListener(this.p);
                }
                this.g = bulletContainerView2;
                onBulletViewCreate();
                BulletContainerView bulletContainerView3 = this.g;
                if (bulletContainerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                    bulletContainerView3 = null;
                }
                String str = this.f7298m;
                if (str == null) {
                    str = "default_bid";
                }
                bulletContainerView3.bind(str);
                AbstractC1543270q9a abstractC1543270q9a3 = this.d;
                if (abstractC1543270q9a3 != null) {
                    bulletContainerView3.getProviderFactory().registerWeakHolder(InterfaceC1541530q6m.class, abstractC1543270q9a3);
                }
                IBulletActivityWrapper activityWrapper = bulletContainerView3.getActivityWrapper();
                if (activityWrapper != null) {
                    bulletContainerView3.setActivityWrapper(activityWrapper);
                }
                ViewGroup viewGroupProvideBulletContainer = abstractC1543270q9a2.provideBulletContainer();
                BulletContainerView bulletContainerView4 = this.g;
                if (bulletContainerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                    bulletContainerView4 = null;
                }
                viewGroupProvideBulletContainer.addView(bulletContainerView4);
                BulletContainerView bulletContainerView5 = this.g;
                if (bulletContainerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                } else {
                    bulletContainerView = bulletContainerView5;
                }
                abstractC1543270q9a2.M = bulletContainerView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupProvideRootContainer, new ViewGroup.LayoutParams(-1, -1));
                return viewGroupProvideRootContainer;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment activity: ");
        sb.append(getActivity());
        sb.append(", rootContainer: ");
        sb.append(this.d);
        SifLogger.e("Sif-", StringBuilderCache.release(sb), null);
        return null;
    }
}
