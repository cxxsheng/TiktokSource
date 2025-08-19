package com.ss.android.ugc.aweme.bullet.bridge.jsdownload;

import X.AbstractC1558310qXq;
import X.C1550020qKT;
import X.C1550030qKU;
import X.C1568850qoq;
import X.C1568860qor;
import X.C1568870qos;
import X.C1568880qot;
import X.C1568890qou;
import X.C1568900qov;
import X.C1568910qow;
import X.C1568920qox;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class JSDownloadMethodsRegistry {
    public static void LIZIZ(final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        contextProviderFactory.registerProvider(IJsAppDownloadManager.class, new IContextProvider<IJsAppDownloadManager>(contextProviderFactory) { // from class: com.ss.android.ugc.aweme.bullet.bridge.jsdownload.JSDownloadMethodsRegistry$registerDownloadManager$1
            public final Lazy a;

            @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager, java.lang.Object] */
            @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
            public final IJsAppDownloadManager provideInstance() {
                return this.a.getValue();
            }

            {
                this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS862S0100000_31(contextProviderFactory, 296));
            }
        });
        IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) contextProviderFactory.provideInstance(IBulletActivityWrapper.class);
        if (iBulletActivityWrapper != null) {
            iBulletActivityWrapper.LJI(new IBulletActivityDelegate() { // from class: X.0qn4
                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onConfigurationChanged(Activity activity, Configuration configuration) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onCreate(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onRequestPermissionsResult(Activity activity, int i, String[] permissions, int[] grantResults) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onRestoreInstanceState(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onSaveInstanceState(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onStart(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onStop(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onWindowFocusChanged(Activity activity, boolean z) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final boolean shouldInterceptBackPressedEvent(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return false;
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onPause(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    IJsAppDownloadManager iJsAppDownloadManager = (IJsAppDownloadManager) contextProviderFactory.provideInstance(IJsAppDownloadManager.class);
                    if (iJsAppDownloadManager != null) {
                        iJsAppDownloadManager.onPause();
                    }
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onResume(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    IJsAppDownloadManager iJsAppDownloadManager = (IJsAppDownloadManager) contextProviderFactory.provideInstance(IJsAppDownloadManager.class);
                    if (iJsAppDownloadManager != null) {
                        iJsAppDownloadManager.LIZ(activity);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onDestroy(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    IJsAppDownloadManager iJsAppDownloadManager = (IJsAppDownloadManager) contextProviderFactory.provideInstance(IJsAppDownloadManager.class);
                    if (iJsAppDownloadManager != null) {
                        iJsAppDownloadManager.onDestroy();
                    }
                    IBulletActivityWrapper iBulletActivityWrapper2 = (IBulletActivityWrapper) contextProviderFactory.provideInstance(IBulletActivityWrapper.class);
                    if (iBulletActivityWrapper2 != null) {
                        iBulletActivityWrapper2.LJ(this);
                    }
                }
            });
        }
    }

    public static List LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        LIZIZ(providerFactory);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1558310qXq[]{new C1550030qKU(providerFactory), new C1568890qou(providerFactory), new C1550020qKT(providerFactory), new C1568860qor(providerFactory), new C1568870qos(providerFactory), new C1568880qot(providerFactory), new C1568850qoq(providerFactory), new C1568910qow(providerFactory), new C1568900qov(providerFactory), new C1568920qox(providerFactory)});
    }
}
