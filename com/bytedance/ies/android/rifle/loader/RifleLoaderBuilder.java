package com.bytedance.ies.android.rifle.loader;

import X.InterfaceC1223540hpt;
import X.InterfaceC1542580q8T;
import X.InterfaceC1543750qAM;
import X.InterfaceC1543890qAa;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IDisableSwipeHandler;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulRifleBridgeFilter;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class RifleLoaderBuilder {
    public static final /* synthetic */ KProperty[] LJJJIL;
    public Bundle LIZ;
    public boolean LIZIZ;
    public IBulletLifeCycle LIZLLL;
    public BulletWebViewClient LJFF;
    public BulletWebChromeClient LJI;
    public BaseLynxClientDelegate LJII;
    public IBulletLoadLifeCycle LJIIIIZZ;
    public BuiltPackageBundleType LJIIIZ;
    public IResourceLoadDepend LJIIJ;
    public IBridgeMethodProvider LJIIJJI;
    public IStatefulBridgeMethodProvider LJIIL;
    public IStatefulRifleBridgeFilter LJIILIIL;
    public ILynxBehaviorProvider LJIILJJIL;
    public OnContainerCloseCallback LJIILL;
    public IWebScrollListener LJIILLIIL;
    public IOverScrollListener LJIIZILJ;
    public View.OnTouchListener LJIJI;
    public IOpenUrlHintConfig LJIJJLI;
    public IDisableSwipeHandler LJIL;
    public AbsDownloadStatusBarProvider LJJ;
    public ILynxInnerViewTouchListener LJJI;
    public BaseLynxInnerViewScrollListener LJJIFFI;
    public Map<String, ? extends Object> LJJII;
    public InterfaceC1542580q8T LJJIIJ;
    public String LJJIIJZLJL;
    public IRifleUrlInterceptor LJJIIZ;
    public AbsBottomBarContentProvider LJJIIZI;
    public AbsTitleBarIconResIdProvider LJJIJ;
    public ILoadingViewSetter LJJIJIIJI;
    public InterfaceC1223540hpt LJJIJIIJIL;
    public boolean LJJIJIL;
    public InterfaceC1543890qAa LJJIJLIJ;
    public InterfaceC1543750qAM LJJIL;
    public boolean LJJIZ;
    public final String LJJJ;
    public final ILoadContainerStrategy LJJJI;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(29));
    public ContextProviderFactory LJ = new ContextProviderFactory();
    public final boolean LJIJ = true;
    public final boolean LJIJJ = true;
    public final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(32));
    public boolean LJJIJL = true;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleLoaderBuilder.class), "extraHttpHeaders", "getExtraHttpHeaders()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleLoaderBuilder.class), "observeEvents", "getObserveEvents()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl2);
        LJJJIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final IRifleContainerHandler load() {
        InterfaceC1542580q8T interfaceC1542580q8T = this.LJJIIJ;
        if (interfaceC1542580q8T != null) {
            this.LJ.registerHolder(InterfaceC1542580q8T.class, interfaceC1542580q8T);
        }
        return Rifle.Companion.getInstance().load$rifle_api_release(this);
    }

    public final RifleLoaderBuilder bridgeMethodProvider(IBridgeMethodProvider iBridgeMethodProvider) {
        this.LJIIJJI = iBridgeMethodProvider;
        return this;
    }

    public final RifleLoaderBuilder dependBuiltPackageBundle(BuiltPackageBundleType builtPackageBundleType) {
        this.LJIIIZ = builtPackageBundleType;
        return this;
    }

    public final RifleLoaderBuilder loadingViewSetter(ILoadingViewSetter iLoadingViewSetter) {
        this.LJJIJIIJI = iLoadingViewSetter;
        return this;
    }

    public final RifleLoaderBuilder lynxBehaviorProvider(ILynxBehaviorProvider iLynxBehaviorProvider) {
        this.LJIILJJIL = iLynxBehaviorProvider;
        return this;
    }

    public final RifleLoaderBuilder lynxClientDelegate(BaseLynxClientDelegate baseLynxClientDelegate) {
        this.LJII = baseLynxClientDelegate;
        return this;
    }

    public final RifleLoaderBuilder lynxGlobalPropsMap(Map<String, ? extends Object> map) {
        this.LJJII = map;
        return this;
    }

    public final RifleLoaderBuilder params(Bundle bundle) {
        this.LIZ = bundle;
        return this;
    }

    public final RifleLoaderBuilder resourceLoaderDepend(IResourceLoadDepend iResourceLoadDepend) {
        this.LJIIJ = iResourceLoadDepend;
        return this;
    }

    public final RifleLoaderBuilder uriLoadDelegate(IBulletLifeCycle iBulletLifeCycle) {
        this.LIZLLL = iBulletLifeCycle;
        return this;
    }

    public RifleLoaderBuilder(String str, ILoadContainerStrategy iLoadContainerStrategy) {
        this.LJJJ = str;
        this.LJJJI = iLoadContainerStrategy;
    }
}
