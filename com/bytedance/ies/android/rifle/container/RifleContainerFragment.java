package com.bytedance.ies.android.rifle.container;

import X.C1540990q5u;
import X.C1541010q5w;
import X.C1541080q63;
import X.C1541590q6s;
import X.C1541620q6v;
import X.C1541660q6z;
import X.C1542940q93;
import X.C1543000q99;
import X.C1543260q9Z;
import X.C1543400q9n;
import X.C453280HjH;
import X.C827780WSn;
import X.InterfaceC1541330q6S;
import X.InterfaceC1541350q6U;
import X.InterfaceC1542580q8T;
import X.InterfaceC1544060qAr;
import X.InterfaceC827790WSo;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.container.RifleContainerFragment;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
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
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS179S0400000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleContainerFragment extends AbsFragment implements IBulletContainer, InterfaceC1544060qAr {
    public IBulletActivityWrapper c;
    public C1543260q9Z d;
    public View e;
    public RifleLoaderBuilder f;
    public Uri g;
    public BulletContainerView h;
    public boolean j;
    public C1541660q6z k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7563m;
    public String n;
    public final C1541620q6v o = new IBulletLifeCycle.Base() { // from class: X.0q6v
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onFallback(Uri uri, Throwable th) {
            C1543260q9Z c1543260q9Z = this.a.d;
            if (c1543260q9Z != null) {
                c1543260q9Z.onFallback(uri, th);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
            C1543260q9Z c1543260q9Z = this.a.d;
            if (c1543260q9Z != null) {
                c1543260q9Z.onKitViewCreate(uri, iKitViewService);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable th) {
            C1543260q9Z c1543260q9Z = this.a.d;
            if (c1543260q9Z != null) {
                c1543260q9Z.onLoadFail(uri, th);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            C1543260q9Z c1543260q9Z = this.a.d;
            if (c1543260q9Z != null) {
                c1543260q9Z.onLoadStart(uri, iBulletContainer);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            KitType kitType;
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
            RifleSettingManager.LIZJ.getClass();
            C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
            if (c1541010q5wLIZ != null) {
                boolValueOf = Boolean.valueOf(c1541010q5wLIZ.LJIIIZ());
            }
            sb.append(boolValueOf);
            StringBuilderCache.release(sb);
            C1543260q9Z c1543260q9Z = this.a.d;
            if (c1543260q9Z != null) {
                c1543260q9Z.onLoadUriSuccess(uri, iKitViewService);
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
            boolean zBooleanValue;
            ISchemaModel kitModel = schemaModelUnion.getKitModel();
            if (!(kitModel instanceof C1544560qBf)) {
                kitModel = null;
            }
            C1544560qBf c1544560qBf = (C1544560qBf) kitModel;
            if (c1544560qBf != null) {
                RifleContainerFragment rifleContainerFragment = this.a;
                BooleanParam booleanParam = c1544560qBf.LJ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("openPreRender");
                }
                Boolean value = booleanParam.getValue();
                boolean zBooleanValue2 = false;
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                rifleContainerFragment.l = zBooleanValue;
                RifleContainerFragment rifleContainerFragment2 = this.a;
                BooleanParam booleanParam2 = c1544560qBf.LJFF;
                if (booleanParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("openReuse");
                }
                Boolean value2 = booleanParam2.getValue();
                if (value2 != null) {
                    zBooleanValue2 = value2.booleanValue();
                }
                rifleContainerFragment2.f7563m = zBooleanValue2;
            }
            C1543260q9Z c1543260q9Z = this.a.d;
            if (c1543260q9Z != null) {
                c1543260q9Z.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            }
            C1543260q9Z c1543260q9Z2 = this.a.d;
            if (c1543260q9Z2 != null) {
                c1543260q9Z2.LIZ();
            }
        }
    };
    public boolean p;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/android/rifle/container/RifleContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RifleContainerFragment";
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
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        return bulletContainerView.getCurrentUri();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IKitViewService getKitView() {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        return bulletContainerView.getKitView();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final ContextProviderFactory getProviderFactory() {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        return bulletContainerView.getProviderFactory();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final String getSessionId() {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        return bulletContainerView.getSessionId();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LIZLLL();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void reLoadUri() {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        bulletContainerView.reLoadUri();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final Uri getProcessingUri() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final SchemaModelUnion getSchemaModelUnion() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1544060qAr
    public final boolean hideLoading() {
        try {
            BulletContainerView bulletContainerView = this.h;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            }
            bulletContainerView.dispatchHideLoading();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleContainerFragment", "hiloa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onDestroy();
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LIZJ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onDestroy(activity);
        }
        release();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onPause();
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LJ();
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
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LJFF();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onResume(activity);
        }
    }

    @Override // X.InterfaceC1544060qAr
    public final boolean showLoading() {
        try {
            BulletContainerView bulletContainerView = this.h;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            }
            bulletContainerView.dispatchShowLoading();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleContainerFragment", "sloa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
        C1543260q9Z c1543260q9Z = this.d;
        if (c1543260q9Z != null && (view = c1543260q9Z.a) != null && (tag = view.getTag(-8)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), (ViewTreeObserver.OnGlobalLayoutListener) tag);
            view.setTag(-8, null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        View view;
        Object tag;
        C1543260q9Z c1543260q9Z = this.d;
        if (c1543260q9Z != null) {
            c1543260q9Z.LJIILL();
        }
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        C1543260q9Z c1543260q9Z2 = this.d;
        if (c1543260q9Z2 != null && (view = c1543260q9Z2.a) != null && (tag = view.getTag(-8)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), (ViewTreeObserver.OnGlobalLayoutListener) tag);
            view.setTag(-8, null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0q6x] */
    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onStart(activity);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            RifleSettingManager.LIZJ.getClass();
            C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
            if (c1541010q5wLIZ != null && c1541010q5wLIZ.LJIIIZ()) {
                final Window window = activity2.getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
                C1543260q9Z c1543260q9Z = this.d;
                View view = null;
                if (c1543260q9Z != null) {
                    view = c1543260q9Z.a;
                }
                final Context contextRequireContext = requireContext();
                Intrinsics.checkExpressionValueIsNotNull(contextRequireContext, "requireContext()");
                final ?? r4 = new InterfaceC827790WSo() { // from class: X.0q6x
                    @Override // X.InterfaceC827790WSo
                    public final void LIZ(int i) {
                        KitType kitType;
                        IKitViewService iKitViewService;
                        C1543260q9Z c1543260q9Z2 = this.LIZ.d;
                        ViewGroup viewGroupProvideBulletContainer = null;
                        if (c1543260q9Z2 != null && (iKitViewService = c1543260q9Z2.g) != null) {
                            kitType = iKitViewService.getKitType();
                        } else {
                            kitType = null;
                        }
                        if (kitType == KitType.WEB) {
                            C1543260q9Z c1543260q9Z3 = this.LIZ.d;
                            if (c1543260q9Z3 != null) {
                                viewGroupProvideBulletContainer = c1543260q9Z3.provideBulletContainer();
                            }
                            if ((viewGroupProvideBulletContainer instanceof FrameLayout) && viewGroupProvideBulletContainer != null) {
                                viewGroupProvideBulletContainer.setPadding(0, 0, 0, i);
                                viewGroupProvideBulletContainer.requestLayout();
                            }
                        }
                    }
                };
                if (view != null && view.getTag(-8) == null && view != null) {
                    C827780WSn.LIZIZ = 0;
                    if ((window.getAttributes().flags & 512) != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
                    }
                    final Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = C827780WSn.LIZ(contextRequireContext, window);
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WSp
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() throws Resources.NotFoundException {
                            int iLIZ = C827780WSn.LIZ(contextRequireContext, window);
                            if (intRef.element != iLIZ) {
                                r4.LIZ(iLIZ);
                                intRef.element = iLIZ;
                            }
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), onGlobalLayoutListener);
                    view.setTag(-8, onGlobalLayoutListener);
                }
            }
        }
    }

    public final void zV() {
        FrameLayout.LayoutParams layoutParams;
        int gravity;
        int i;
        int i2;
        int i3;
        ILoadingViewSetter iLoadingViewSetter;
        int[] margin;
        ILoadingViewSetter iLoadingViewSetter2;
        int[] margin2;
        ILoadingViewSetter iLoadingViewSetter3;
        int[] margin3;
        ILoadingViewSetter iLoadingViewSetter4;
        int[] margin4;
        ILoadingViewSetter iLoadingViewSetter5;
        ILoadingViewSetter iLoadingViewSetter6;
        View view = this.e;
        if (view != null) {
            BulletContainerView bulletContainerView = this.h;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            }
            RifleLoaderBuilder rifleLoaderBuilder = this.f;
            if (rifleLoaderBuilder == null || (iLoadingViewSetter6 = rifleLoaderBuilder.LJJIJIIJI) == null || (layoutParams = iLoadingViewSetter6.getLayoutParams()) == null) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
                RifleLoaderBuilder rifleLoaderBuilder2 = this.f;
                if (rifleLoaderBuilder2 != null && (iLoadingViewSetter5 = rifleLoaderBuilder2.LJJIJIIJI) != null) {
                    gravity = iLoadingViewSetter5.getGravity();
                } else {
                    gravity = 17;
                }
                layoutParams.gravity = gravity;
                RifleLoaderBuilder rifleLoaderBuilder3 = this.f;
                int i4 = 0;
                if (rifleLoaderBuilder3 != null && (iLoadingViewSetter4 = rifleLoaderBuilder3.LJJIJIIJI) != null && (margin4 = iLoadingViewSetter4.getMargin()) != null) {
                    i = margin4[0];
                } else {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                RifleLoaderBuilder rifleLoaderBuilder4 = this.f;
                if (rifleLoaderBuilder4 != null && (iLoadingViewSetter3 = rifleLoaderBuilder4.LJJIJIIJI) != null && (margin3 = iLoadingViewSetter3.getMargin()) != null) {
                    i2 = margin3[1];
                } else {
                    i2 = 0;
                }
                layoutParams.topMargin = i2;
                RifleLoaderBuilder rifleLoaderBuilder5 = this.f;
                if (rifleLoaderBuilder5 != null && (iLoadingViewSetter2 = rifleLoaderBuilder5.LJJIJIIJI) != null && (margin2 = iLoadingViewSetter2.getMargin()) != null) {
                    i3 = margin2[2];
                } else {
                    i3 = 0;
                }
                layoutParams.rightMargin = i3;
                RifleLoaderBuilder rifleLoaderBuilder6 = this.f;
                if (rifleLoaderBuilder6 != null && (iLoadingViewSetter = rifleLoaderBuilder6.LJJIJIIJI) != null && (margin = iLoadingViewSetter.getMargin()) != null) {
                    i4 = margin[3];
                }
                layoutParams.bottomMargin = i4;
            }
            bulletContainerView.setLoadingView(view, layoutParams);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void bind(String str) {
        this.n = str;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
        this.c = iBulletActivityWrapper;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> cls) {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        return (T) bulletContainerView.extraSchemaModelOfType(cls);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends IBulletService> T getBulletService(Class<T> cls) {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        return (T) bulletContainerView.getBulletService(cls);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LIZIZ();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEvent(IEvent iEvent) {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        bulletContainerView.onEvent(iEvent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onActivityCreated(bundle);
        this.p = true;
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onCreate(activity, bundle);
        }
        wV(getActivity(), this.j);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onConfigurationChanged(configuration);
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LIZ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onConfigurationChanged(activity, configuration);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onSaveInstanceState(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onSaveInstanceState(activity, bundle);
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

    public final void vV(BulletContainerView bulletContainerView) {
        String str = this.n;
        if (str == null) {
            str = "default_bid";
        }
        bulletContainerView.bind(str);
        C1543260q9Z c1543260q9Z = this.d;
        if (c1543260q9Z != null) {
            bulletContainerView.getProviderFactory().registerWeakHolder(InterfaceC1541330q6S.class, c1543260q9Z);
        }
        IBulletActivityWrapper iBulletActivityWrapper = this.c;
        if (iBulletActivityWrapper != null) {
            bulletContainerView.setActivityWrapper(iBulletActivityWrapper);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C1541660q6z c1541660q6z = this.k;
        if (c1541660q6z != null) {
            c1541660q6z.LJI(view);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void reload(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        bulletContainerView.reload(contextProviderFactory, iBulletLifeCycle);
    }

    public final void wV(Context context, boolean z) {
        Uri uri;
        ContextProviderFactory contextProviderFactory;
        RifleLoaderBuilder rifleLoaderBuilder = this.f;
        if (rifleLoaderBuilder != null && (uri = this.g) != null && !z) {
            if (!this.p) {
                this.j = false;
                return;
            }
            if (context != null) {
                uV(context, rifleLoaderBuilder);
            }
            Bundle bundle = rifleLoaderBuilder.LIZ;
            C1543260q9Z c1543260q9Z = this.d;
            if (c1543260q9Z == null || (contextProviderFactory = c1543260q9Z.H) == null) {
                contextProviderFactory = rifleLoaderBuilder.LJ;
            }
            xV(uri, bundle, contextProviderFactory);
        }
    }

    public final void uV(Context context, RifleLoaderBuilder rifleLoaderBuilder) {
        String packageName;
        InterfaceC1541330q6S interfaceC1541330q6SLIZ;
        if (this.d == null) {
            BuiltPackageBundleType builtPackageBundleType = rifleLoaderBuilder.LJIIIZ;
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
            if (!(interfaceC1541330q6SLIZ instanceof C1543260q9Z)) {
                interfaceC1541330q6SLIZ = null;
            }
            C1543260q9Z c1543260q9Z = (C1543260q9Z) interfaceC1541330q6SLIZ;
            this.d = c1543260q9Z;
            if (c1543260q9Z != null) {
                KProperty[] kPropertyArr = C1543260q9Z.U;
                c1543260q9Z.LIZJ(context, rifleLoaderBuilder, false, null);
            }
            C1543260q9Z c1543260q9Z2 = this.d;
            if (c1543260q9Z2 != null) {
                c1543260q9Z2.f3408O = this;
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        xV(uri, bundle, null);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void addEventObserver(String str, List<String> list, List<? extends JSONObject> list2) {
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        bulletContainerView.addEventObserver(str, list, list2);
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
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        IBulletActivityWrapper iBulletActivityWrapper;
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.c) != null) {
            iBulletActivityWrapper.onRequestPermissionsResult(activity, i, strArr, iArr);
        }
    }

    public final void xV(Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory) {
        CacheItem cacheItemFetch;
        if (contextProviderFactory != null) {
            C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
            if (c1543000q99 != null) {
                c1543000q99.LIZIZ("real_init");
            }
            InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
            if (interfaceC1542580q8T != null) {
                interfaceC1542580q8T.LIZ(contextProviderFactory);
            }
        }
        C1540990q5u.LIZJ(contextProviderFactory, this.f);
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        boolean z = this.l;
        boolean z2 = this.f7563m;
        ALambdaS179S0400000_31 aLambdaS179S0400000_31 = new ALambdaS179S0400000_31(this, contextProviderFactory, uri, bundle, 1);
        IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get("Rifle", IPreRenderService.class);
        if (iPreRenderService != null && (cacheItemFetch = iPreRenderService.fetch(uri, z, z2, bulletContainerView)) != null) {
            View view = cacheItemFetch.getView();
            if (view != null) {
                aLambdaS179S0400000_31.invoke(view, cacheItemFetch.getCacheType());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
        }
        aLambdaS179S0400000_31.invoke(bulletContainerView, CacheType.NONE);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> cls) {
        BDXPageModel bDXPageModel;
        StringParam title;
        String value = null;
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
        BDXContainerModel bDXContainerModel = (BDXContainerModel) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXContainerModel.class);
        if (bDXContainerModel != null) {
            SchemaModelTransformer.INSTANCE.transform(bDXContainerModel);
        }
        BDXPageModel bDXPageModel2 = (BDXPageModel) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXPageModel.class);
        if (bDXPageModel2 != null) {
            SchemaModelTransformer.INSTANCE.transform(bDXPageModel2);
        }
        ISchemaModel iSchemaModelGenerateSchemaModel = companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, cls);
        schemaModelUnion.LIZIZ = bDXContainerModel;
        schemaModelUnion.LIZJ = bDXPageModel2;
        schemaModelUnion.LIZLLL = iSchemaModelGenerateSchemaModel;
        C1543260q9Z c1543260q9Z = this.d;
        if (c1543260q9Z != null) {
            if ((bDXContainerModel instanceof BDXContainerModel) && bDXContainerModel != null) {
                c1543260q9Z.h = bDXContainerModel;
            }
            if ((bDXPageModel2 instanceof BDXPageModel) && bDXPageModel2 != null) {
                c1543260q9Z.i = bDXPageModel2;
            }
            ISchemaModel kitModel = schemaModelUnion.getKitModel();
            if (!(kitModel instanceof C1543400q9n)) {
                kitModel = null;
            }
            C1543400q9n c1543400q9n = (C1543400q9n) kitModel;
            if (c1543400q9n != null) {
                BDXPageModel bDXPageModel3 = c1543260q9Z.i;
                if (bDXPageModel3 != null && (title = bDXPageModel3.getTitle()) != null) {
                    value = title.getValue();
                }
                if (TextUtils.isEmpty(value) && (bDXPageModel = c1543260q9Z.i) != null) {
                    StringParam stringParam = c1543400q9n.LJJ;
                    if (stringParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bundleWebTitle");
                    }
                    bDXPageModel.setTitle(stringParam);
                }
            }
        }
        return schemaModelUnion;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        FragmentActivity activity;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            RifleLoaderBuilder rifleLoaderBuilder = this.f;
            if (rifleLoaderBuilder != null) {
                uV(activity2, rifleLoaderBuilder);
            }
            if (this.c == null && (activity = getActivity()) != null) {
                this.c = new C1541590q6s(activity);
            }
            C1543260q9Z c1543260q9Z = this.d;
            if (c1543260q9Z != null && (iBulletActivityWrapper = this.c) != null) {
                iBulletActivityWrapper.LJI(new C1542940q93(c1543260q9Z));
            }
            C1543260q9Z c1543260q9Z2 = this.d;
            if (c1543260q9Z2 != null) {
                ViewGroup viewGroupProvideRootContainer = c1543260q9Z2.provideRootContainer(activity2);
                KitType kitType = null;
                this.h = new BulletContainerView(activity2, null, 0);
                BulletContainerView bulletContainerView = this.h;
                if (bulletContainerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                }
                vV(bulletContainerView);
                zV();
                ViewGroup viewGroupProvideBulletContainer = c1543260q9Z2.provideBulletContainer();
                BulletContainerView bulletContainerView2 = this.h;
                if (bulletContainerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                }
                viewGroupProvideBulletContainer.addView(bulletContainerView2);
                BulletContainerView bulletContainerView3 = this.h;
                if (bulletContainerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                }
                c1543260q9Z2.A = bulletContainerView3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupProvideRootContainer, new ViewGroup.LayoutParams(-1, -1));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreateView: 注册键盘 listener, kitType = ");
                IKitViewService iKitViewService = c1543260q9Z2.g;
                Boolean boolValueOf = null;
                if (iKitViewService != null) {
                    kitType = iKitViewService.getKitType();
                }
                sb.append(kitType);
                sb.append(", ");
                sb.append("needAdjustInputMode = ");
                RifleSettingManager.LIZJ.getClass();
                C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
                if (c1541010q5wLIZ != null) {
                    boolValueOf = Boolean.valueOf(c1541010q5wLIZ.LJIIIZ());
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                return viewGroupProvideRootContainer;
            }
        }
        Context activity3 = getActivity();
        if (activity3 == null) {
            activity3 = getContext();
            if (activity3 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(activity3, "context!!");
        }
        View viewLIZ = C1541080q63.LIZ(activity3, R.layout.__res_0x7f0d05cb, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.but);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.bullet_container_view)");
        this.h = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BulletContainerView bulletContainerView4 = this.h;
        if (bulletContainerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        }
        vV(bulletContainerView4);
        zV();
        return viewLIZ;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setLoadingView(View view, int i, int i2, int i3, int i4, int i5) {
        this.e = view;
    }
}
