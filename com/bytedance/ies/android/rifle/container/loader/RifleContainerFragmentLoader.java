package com.bytedance.ies.android.rifle.container.loader;

import X.C1540990q5u;
import X.C1541470q6g;
import X.C1541590q6s;
import X.C1541660q6z;
import X.C1541870q7K;
import X.C1541970q7U;
import X.C1543000q99;
import X.C1543300q9d;
import X.InterfaceC1540880q5j;
import X.InterfaceC1540970q5s;
import X.InterfaceC1541510q6k;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.container.AbsFragmentTransaction;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.container.RifleContainerFragment;
import com.bytedance.ies.android.rifle.container.loader.RifleContainerFragmentLoader;
import com.bytedance.ies.android.rifle.initializer.BulletCoreManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class RifleContainerFragmentLoader implements InterfaceC1540880q5j {
    public static final C1541870q7K LIZIZ = new C1541870q7K();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(129));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, X.0q6s] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, X.0q7N] */
    @Override // X.InterfaceC1540880q5j
    public final IRifleContainerHandler load(final RifleLoaderBuilder rifleLoaderBuilder) {
        View viewLIZIZ;
        ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
        if (iLoadContainerStrategy != null) {
            final ContainerFragmentStrategy containerFragmentStrategy = (ContainerFragmentStrategy) iLoadContainerStrategy;
            if (!rifleLoaderBuilder.LJ.has(C1543000q99.class)) {
                ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
                C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
                String str = rifleLoaderBuilder.LJJJ;
                String str2 = rifleLoaderBuilder.LJJIIJZLJL;
                boolean zNeedLoadAfterActivityCreated = containerFragmentStrategy.needLoadAfterActivityCreated();
                c1541970q7U.getClass();
                C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str, "fragment", str2, zNeedLoadAfterActivityCreated);
                c1543000q99.LIZIZ("init");
                contextProviderFactory.registerHolder(C1543000q99.class, c1543000q99);
            } else {
                C1543000q99 c1543000q992 = (C1543000q99) rifleLoaderBuilder.LJ.provideInstance(C1543000q99.class);
                if (c1543000q992 != null) {
                    c1543000q992.LIZIZ("init");
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new C1541590q6s(containerFragmentStrategy.getContext());
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            AbsFragmentTransaction fragmentTransactionParams = containerFragmentStrategy.getFragmentTransactionParams();
            final RifleContainerFragment rifleContainerFragment = null;
            if (fragmentTransactionParams != null && fragmentTransactionParams.getContainerId() != 0 && !TextUtils.isEmpty(fragmentTransactionParams.getFragmentTag())) {
                C1541870q7K c1541870q7K = LIZIZ;
                int containerId = fragmentTransactionParams.getContainerId();
                String fragmentTag = fragmentTransactionParams.getFragmentTag();
                c1541870q7K.getClass();
                synchronized (C1541870q7K.LIZIZ()) {
                    Map map = (Map) C1541870q7K.LIZIZ().get(containerId);
                    if (map != null) {
                        WeakReference weakReference = (WeakReference) map.get(fragmentTag);
                        if (weakReference != null) {
                            rifleContainerFragment = (RifleContainerFragment) weakReference.get();
                        }
                        if (rifleContainerFragment != null) {
                            booleanRef.element = true;
                        }
                    }
                    rifleContainerFragment = new RifleContainerFragment();
                    int containerId2 = fragmentTransactionParams.getContainerId();
                    String fragmentTag2 = fragmentTransactionParams.getFragmentTag();
                    c1541870q7K.getClass();
                    C1541870q7K.LIZ(containerId2, fragmentTag2, rifleContainerFragment);
                    final int containerId3 = fragmentTransactionParams.getContainerId();
                    final String fragmentTag3 = fragmentTransactionParams.getFragmentTag();
                    final Activity context = containerFragmentStrategy.getContext();
                    objectRef.element = new C1541590q6s(context, containerId3, fragmentTag3) { // from class: X.0q7N
                        public final int c;
                        public final String d;

                        @Override // X.C1541590q6s, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                        public final void onDestroy(Activity activity) {
                            C1541870q7K c1541870q7K2 = RifleContainerFragmentLoader.LIZIZ;
                            int i = this.c;
                            String str3 = this.d;
                            c1541870q7K2.getClass();
                            synchronized (C1541870q7K.LIZIZ()) {
                                Map map2 = (Map) C1541870q7K.LIZIZ().get(i);
                                if (map2 != null) {
                                }
                            }
                        }

                        {
                            this.c = containerId3;
                            this.d = fragmentTag3;
                        }
                    };
                }
            } else {
                rifleContainerFragment = new RifleContainerFragment();
            }
            BulletCoreManager.LIZLLL.getClass();
            rifleContainerFragment.n = BulletCoreManager.LIZ();
            rifleContainerFragment.f = rifleLoaderBuilder;
            rifleContainerFragment.c = (C1541590q6s) objectRef.element;
            rifleContainerFragment.g = C1540990q5u.LIZLLL(rifleLoaderBuilder.LJJJ, rifleLoaderBuilder, containerFragmentStrategy.getContext());
            if (rifleLoaderBuilder.LJJIJL) {
                Activity context2 = containerFragmentStrategy.getContext();
                ILoadingViewSetter iLoadingViewSetter = rifleLoaderBuilder.LJJIJIIJI;
                if (iLoadingViewSetter == null || (viewLIZIZ = iLoadingViewSetter.getLoadingView(context2)) == null) {
                    viewLIZIZ = C1543300q9d.LIZIZ(containerFragmentStrategy.getContext());
                }
                IBulletContainer.DefaultImpls.setLoadingView$default(rifleContainerFragment, viewLIZIZ, 0, 0, 0, 0, 0, 62, null);
            }
            C1541660q6z fragmentDelegate = containerFragmentStrategy.getFragmentDelegate();
            if (fragmentDelegate != null) {
                rifleContainerFragment.k = fragmentDelegate;
            }
            if (!containerFragmentStrategy.needLoadAfterActivityCreated()) {
                rifleContainerFragment.j = true;
            }
            containerFragmentStrategy.replaceFragment(rifleContainerFragment);
            if (booleanRef.element) {
                rifleContainerFragment.wV(containerFragmentStrategy.getContext(), false);
            }
            return new IRifleContainerFragmentHandler() { // from class: X.0q7M
                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                public final String getContainerId() {
                    return rifleContainerFragment.getSessionId();
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                public final void reload() {
                    rifleContainerFragment.reLoadUri();
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                public final void load() {
                    rifleContainerFragment.wV(containerFragmentStrategy.getContext(), false);
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                public final void onHide() {
                    C1543260q9Z c1543260q9Z = rifleContainerFragment.d;
                    if (c1543260q9Z != null) {
                        c1543260q9Z.LJIILLIIL();
                    }
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                public final void onShow() {
                    C1543260q9Z c1543260q9Z = rifleContainerFragment.d;
                    if (c1543260q9Z != null) {
                        c1543260q9Z.LJIIZILJ();
                    }
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                public final void loadNewUrl(String str3) {
                    C1543260q9Z c1543260q9Z = rifleContainerFragment.d;
                    if (c1543260q9Z != null) {
                        c1543260q9Z.LIZIZ();
                    }
                    Uri uriLIZLLL = C1540990q5u.LIZLLL(str3, rifleLoaderBuilder, containerFragmentStrategy.getContext());
                    RifleContainerFragment rifleContainerFragment2 = rifleContainerFragment;
                    rifleContainerFragment2.g = uriLIZLLL;
                    rifleContainerFragment2.wV(containerFragmentStrategy.getContext(), false);
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                public void onEvent(final String str3, final Object obj) {
                    rifleContainerFragment.onEvent(new IEvent(str3, obj) { // from class: X.0q7P
                        public final String LIZ;
                        public final Object LIZIZ;
                        public final /* synthetic */ Object LIZJ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZJ = obj;
                            this.LIZ = str3;
                            this.LIZIZ = obj;
                        }
                    });
                }
            };
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy");
    }

    @Override // X.InterfaceC1540880q5j
    public final IRiflePreRenderHandler preRender(final RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
        ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
        if (iLoadContainerStrategy != null) {
            ContainerFragmentStrategy containerFragmentStrategy = (ContainerFragmentStrategy) iLoadContainerStrategy;
            ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
            C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
            String str = rifleLoaderBuilder.LJJJ;
            String str2 = rifleLoaderBuilder.LJJIIJZLJL;
            boolean zNeedLoadAfterActivityCreated = containerFragmentStrategy.needLoadAfterActivityCreated();
            c1541970q7U.getClass();
            contextProviderFactory.registerHolder(C1543000q99.class, new C1543000q99(C1541970q7U.LIZ(), str, "fragment", str2, zNeedLoadAfterActivityCreated));
            final C1541470q6g c1541470q6g = new C1541470q6g(containerFragmentStrategy.getContext());
            C1540990q5u.LIZ(containerFragmentStrategy.getContext(), false, c1541470q6g, rifleLoaderBuilder, new InterfaceC1541510q6k() { // from class: X.0q7Q
                @Override // X.InterfaceC1541510q6k
                public final void onRelease() {
                }
            });
            return new IRiflePreRenderHandler() { // from class: X.0q7J
                @Override // com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler
                public final void remove() {
                    ViewGroup rootContainerView = c1541470q6g.getRootContainerView();
                    ViewParent parent = rootContainerView.getParent();
                    if (!(parent instanceof ViewGroup)) {
                        parent = null;
                    }
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, rootContainerView);
                    }
                    c1541470q6g.release();
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler
                public final IRifleContainerHandler show() {
                    RifleContainerFragmentLoader rifleContainerFragmentLoader = this;
                    final RifleLoaderBuilder rifleLoaderBuilder2 = rifleLoaderBuilder;
                    final C1541470q6g c1541470q6g2 = c1541470q6g;
                    rifleContainerFragmentLoader.getClass();
                    ILoadContainerStrategy iLoadContainerStrategy2 = rifleLoaderBuilder2.LJJJI;
                    if (iLoadContainerStrategy2 != null) {
                        final ContainerFragmentStrategy containerFragmentStrategy2 = (ContainerFragmentStrategy) iLoadContainerStrategy2;
                        if (!rifleLoaderBuilder2.LJ.has(C1543000q99.class)) {
                            ContextProviderFactory contextProviderFactory2 = rifleLoaderBuilder2.LJ;
                            C1541970q7U c1541970q7U2 = C1543000q99.LJJIIJ;
                            String str3 = rifleLoaderBuilder2.LJJJ;
                            String str4 = rifleLoaderBuilder2.LJJIIJZLJL;
                            boolean zNeedLoadAfterActivityCreated2 = containerFragmentStrategy2.needLoadAfterActivityCreated();
                            c1541970q7U2.getClass();
                            C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str3, "fragment", str4, zNeedLoadAfterActivityCreated2);
                            c1543000q99.LIZIZ("init");
                            contextProviderFactory2.registerHolder(C1543000q99.class, c1543000q99);
                        } else {
                            C1543000q99 c1543000q992 = (C1543000q99) rifleLoaderBuilder2.LJ.provideInstance(C1543000q99.class);
                            if (c1543000q992 != null) {
                                c1543000q992.LIZIZ("init");
                            }
                        }
                        final C1541610q6u c1541610q6u = new C1541610q6u();
                        c1541610q6u.c = c1541470q6g2;
                        C1541660q6z fragmentDelegate = containerFragmentStrategy2.getFragmentDelegate();
                        if (fragmentDelegate != null) {
                            c1541610q6u.d = fragmentDelegate;
                        }
                        containerFragmentStrategy2.replaceFragment(c1541610q6u);
                        return new IRifleContainerFragmentHandler() { // from class: X.0q7L
                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                            public final void load() {
                            }

                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                            public final String getContainerId() {
                                return c1541470q6g2.getSessionId();
                            }

                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                            public final void reload() {
                                c1541470q6g2.reLoadUri();
                            }

                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                            public final void onHide() {
                                InterfaceC1541330q6S bulletRootContainer;
                                C1541470q6g c1541470q6g3 = c1541610q6u.c;
                                InterfaceC1541330q6S interfaceC1541330q6S = null;
                                if (c1541470q6g3 != null) {
                                    bulletRootContainer = c1541470q6g3.getBulletRootContainer();
                                } else {
                                    bulletRootContainer = null;
                                }
                                if (bulletRootContainer instanceof C1543260q9Z) {
                                    interfaceC1541330q6S = bulletRootContainer;
                                }
                                C1543260q9Z c1543260q9Z = (C1543260q9Z) interfaceC1541330q6S;
                                if (c1543260q9Z != null) {
                                    c1543260q9Z.LJIILLIIL();
                                }
                            }

                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                            public final void onShow() {
                                InterfaceC1541330q6S bulletRootContainer;
                                C1541470q6g c1541470q6g3 = c1541610q6u.c;
                                InterfaceC1541330q6S interfaceC1541330q6S = null;
                                if (c1541470q6g3 != null) {
                                    bulletRootContainer = c1541470q6g3.getBulletRootContainer();
                                } else {
                                    bulletRootContainer = null;
                                }
                                if (bulletRootContainer instanceof C1543260q9Z) {
                                    interfaceC1541330q6S = bulletRootContainer;
                                }
                                C1543260q9Z c1543260q9Z = (C1543260q9Z) interfaceC1541330q6S;
                                if (c1543260q9Z != null) {
                                    c1543260q9Z.LJIIZILJ();
                                }
                            }

                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler
                            public final void loadNewUrl(String str5) {
                                c1541470q6g2.LJJII(rifleLoaderBuilder2, C1540990q5u.LIZLLL(str5, rifleLoaderBuilder2, containerFragmentStrategy2.getContext()));
                            }

                            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                            public void onEvent(final String str5, final Object obj) {
                                c1541470q6g2.onEvent(new IEvent(str5, obj) { // from class: X.0q7R
                                    public final String LIZ;
                                    public final Object LIZIZ;
                                    public final /* synthetic */ Object LIZJ;

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final String getName() {
                                        return this.LIZ;
                                    }

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final Object getParams() {
                                        return this.LIZIZ;
                                    }

                                    {
                                        this.LIZJ = obj;
                                        this.LIZ = str5;
                                        this.LIZIZ = obj;
                                    }
                                });
                            }
                        };
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy");
                }
            };
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy");
    }
}
