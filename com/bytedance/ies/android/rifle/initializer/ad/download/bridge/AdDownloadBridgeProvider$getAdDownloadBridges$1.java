package com.bytedance.ies.android.rifle.initializer.ad.download.bridge;

import X.C19555611Wd;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class AdDownloadBridgeProvider$getAdDownloadBridges$1 implements IContextProvider<C19555611Wd> {
    public static final /* synthetic */ KProperty[] c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS862S0100000_31(this, 149));
    public final /* synthetic */ ContextProviderFactory b;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AdDownloadBridgeProvider$getAdDownloadBridges$1.class), "downloadManager", "getDownloadManager()Lcom/bytedance/ies/android/rifle/initializer/ad/download/handler/RifleAppDownloadManager;");
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.11Wd, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
    public final C19555611Wd provideInstance() {
        Lazy lazy = this.a;
        KProperty[] kPropertyArr = c;
        return lazy.getValue();
    }

    public AdDownloadBridgeProvider$getAdDownloadBridges$1(ContextProviderFactory contextProviderFactory) {
        this.b = contextProviderFactory;
    }
}
