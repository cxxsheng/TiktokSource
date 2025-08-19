package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class bullet_Creator_ad_resumePlayVideo {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0YXQ
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "ad.resumePlayVideo";
            }

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
            @Override // X.AbstractC1506330pC0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r8, X.InterfaceC537170KvI r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "iReturn"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r7.getContextProviderFactory()
                    java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
                    com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
                    r5 = 0
                    if (r0 == 0) goto L7a
                    java.lang.Object r6 = r0.provideInstance()
                    androidx.fragment.app.Fragment r6 = (androidx.fragment.app.Fragment) r6
                L1d:
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r7.getContextProviderFactory()
                    java.lang.Class<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.feed.model.Aweme.class
                    com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
                    if (r0 == 0) goto L78
                    java.lang.Object r4 = r0.provideInstance()
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
                L2f:
                    r0 = 1
                    androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r6, r5, r0)
                    if (r1 == 0) goto L76
                    java.lang.Class<com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM> r0 = com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM.class
                    androidx.lifecycle.ViewModel r3 = r1.get(r0)
                    com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r3 = (com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM) r3
                L3e:
                    java.lang.String r1 = "aid"
                    java.lang.String r0 = ""
                    java.lang.String r2 = r8.optString(r1, r0)
                    if (r6 == 0) goto L53
                    if (r4 != 0) goto L5a
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    int r0 = r2.length()
                    if (r0 != 0) goto L5a
                L53:
                    r1 = -2
                    java.lang.String r0 = "fragment or aid or playerVM is null"
                    r9.onFailed(r1, r0)
                    return
                L5a:
                    if (r3 == 0) goto L53
                    X.0tYA<java.lang.String> r1 = r3.o
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    int r0 = r2.length()
                    if (r0 != 0) goto L6d
                    if (r4 == 0) goto L74
                    java.lang.String r2 = r4.getAid()
                L6d:
                    r1.postValue(r2)
                    r9.onSuccess(r5)
                    return
                L74:
                    r2 = r5
                    goto L6d
                L76:
                    r3 = r5
                    goto L3e
                L78:
                    r4 = r5
                    goto L2f
                L7a:
                    r6 = r5
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0YXQ.handle(org.json.JSONObject, X.0KvI):void");
            }
        };
    }
}
