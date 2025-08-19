package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class bullet_Creator_qa_verify_success {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0Vdi
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "qa_verify_success";
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
            @Override // X.AbstractC1506330pC0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r4, X.InterfaceC537170KvI r5) {
                /*
                    r3 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "iReturn"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "verify_ticket"
                    java.lang.String r2 = r4.optString(r0)
                    X.0VNl r1 = new X.0VNl
                    com.ss.android.ugc.aweme.account.event.AccountEventCode r0 = com.ss.android.ugc.aweme.account.event.AccountEventCode.GENERAL_NOTIFY_FINISH_QA_VERIFY
                    r1.<init>(r0, r2)
                    X.C800130VKe.LIZ(r1)
                    android.content.Context r2 = r3.getContext()
                    if (r2 == 0) goto L4b
                    boolean r0 = r2 instanceof android.app.Activity
                    if (r0 == 0) goto L4b
                    r1 = r2
                    android.app.Activity r1 = (android.app.Activity) r1
                    boolean r0 = r1.isFinishing()
                    if (r0 != 0) goto L4b
                    boolean r0 = r2 instanceof com.bytedance.ies.ugc.appcontext.AppMonitor.IHomeActivity
                    if (r0 == 0) goto L65
                    X.0US5 r2 = new X.0US5
                    com.bytedance.ies.bullet.service.base.utils.KitType r1 = r3.getHybridType()
                    com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
                    if (r1 != r0) goto L4c
                    com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r3.getKitContainerApi()
                    if (r0 == 0) goto L63
                    int r0 = r0.hashCode()
                L45:
                    r2.<init>(r0)
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r2)
                L4b:
                    return
                L4c:
                    com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r3.getKitContainerApi()
                    if (r0 == 0) goto L63
                    com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
                    if (r0 == 0) goto L63
                    android.view.View r0 = r0.realView()
                    if (r0 == 0) goto L63
                    int r0 = r0.hashCode()
                    goto L45
                L63:
                    r0 = 0
                    goto L45
                L65:
                    r1.finish()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C806550Vdi.handle(org.json.JSONObject, X.0KvI):void");
            }
        };
    }
}
