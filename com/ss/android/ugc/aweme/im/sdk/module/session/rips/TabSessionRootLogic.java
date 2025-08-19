package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.C1866320yYd;
import X.C1866330yYe;
import X.C1866470yYs;
import X.C579310Mh4;
import X.InterfaceC1866490yYu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootLogic;
import com.ss.android.ugc.aweme.im.setting.IMB2CPushRefreshEnable;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class TabSessionRootLogic extends DouyinSessionRootLogic implements InterfaceC1866490yYu, TabChangedApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1866470yYs Companion;
    public static InterfaceC1866490yYu tabChangeListener;
    public static final InterfaceC1866490yYu tabChangeListenerMaybeLeak;
    public final FragmentActivity activity;
    public final ReadOnlyProperty rootApi$delegate;
    public final MutableLiveData<C1866330yYe> tabChangedLiveData;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabChangedApi
    public MutableLiveData<C1866330yYe> getTabChangedLiveData() {
        return this.tabChangedLiveData;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.DouyinSessionRootLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
    }

    private final TabSessionRootApi getRootApi() {
        return (TabSessionRootApi) this.rootApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.DouyinSessionRootLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        tabChangeListener = this;
        PlatformAbility.LIZIZ.getAwemeMain().B0(this.activity, tabChangeListenerMaybeLeak);
        if (IMB2CPushRefreshEnable.LIZ()) {
            AtomicBoolean atomicBoolean = IMPushRefreshWsBridge.a;
            C1866320yYd.LIZ("EnterSession");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.DouyinSessionRootLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        C579310Mh4.LIZJ().getClass();
        tabChangeListener = null;
        PlatformAbility.LIZIZ.getAwemeMain().K0(this.activity, tabChangeListenerMaybeLeak);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yYs] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TabSessionRootLogic.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/TabSessionRootApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0yYs
        };
        tabChangeListenerMaybeLeak = new InterfaceC1866490yYu() { // from class: X.0yYq
            @Override // X.InterfaceC1866490yYu
            public final void onTabChange(String str, String str2) {
                InterfaceC1866490yYu interfaceC1866490yYu = TabSessionRootLogic.tabChangeListener;
                if (interfaceC1866490yYu != null) {
                    interfaceC1866490yYu.onTabChange(str, str2);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.DouyinSessionRootLogic
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            getRootApi().closePopupWindow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabSessionRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.activity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        this.rootApi$delegate = getInjectionAware().LJIIIZ(this, TabSessionRootApi.class, null);
        this.tabChangedLiveData = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1866490yYu
    public void onTabChange(String str, String str2) {
        getTabChangedLiveData().setValue(new C1866330yYe(str, str2));
    }
}
