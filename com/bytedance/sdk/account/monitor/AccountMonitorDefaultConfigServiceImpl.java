package com.bytedance.sdk.account.monitor;

import X.C20315214Uh;
import X.C20315314Ui;
import com.bytedance.sdk.account.monitor.settings.IAccountMonitorDefaultConfigService;
import com.bytedance.sdk.account.monitor.settings.MonitorControlSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class AccountMonitorDefaultConfigServiceImpl implements IAccountMonitorDefaultConfigService {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Lazy defaultMonitorConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 105));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AccountMonitorDefaultConfigServiceImpl.class), "defaultMonitorConfig", "getDefaultMonitorConfig()Lcom/bytedance/sdk/account/monitor/settings/MonitorConfig;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.sdk.account.monitor.settings.IAccountMonitorDefaultConfigService
    public C20315314Ui getDefaultMonitorConfig() {
        Lazy lazy = this.defaultMonitorConfig$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (C20315314Ui) lazy.getValue();
    }

    @Override // com.bytedance.sdk.account.monitor.settings.IAccountMonitorDefaultConfigService
    public int getDefaultSeed() {
        MonitorControlSettings.LJIIJ.getClass();
        Lazy lazy = MonitorControlSettings.LJII;
        KProperty[] kPropertyArr = MonitorControlSettings.LJI;
        return ((Number) lazy.getValue()).intValue();
    }

    public final C20315314Ui buildConfig(Function1<? super C20315214Uh, Unit> function1) {
        int defaultSeed = getDefaultSeed();
        UInt.m1961constructorimpl(defaultSeed);
        C20315214Uh c20315214Uh = new C20315214Uh(defaultSeed);
        function1.invoke(c20315214Uh);
        return c20315214Uh.LIZ;
    }
}
