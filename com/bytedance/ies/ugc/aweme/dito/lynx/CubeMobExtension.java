package com.bytedance.ies.ugc.aweme.dito.lynx;

import X.InterfaceC1915820zqT;
import android.view.View;
import com.bytedance.ies.ugc.aweme.cube.api.mob.ICubeMobExtension;

/* loaded from: classes32.dex */
public final class CubeMobExtension implements ICubeMobExtension {
    public static volatile CubeMobExtension LIZ;

    public static CubeMobExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (CubeMobExtension.class) {
                if (LIZ == null) {
                    LIZ = new CubeMobExtension();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1915820zqT LIZJ(View view) {
        View view2 = null;
        if (view == 0) {
            return null;
        }
        if (view instanceof InterfaceC1915820zqT) {
            return (InterfaceC1915820zqT) view;
        }
        if (view.getParent() == null) {
            return null;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LIZJ(view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    @Override // com.bytedance.ies.ugc.aweme.cube.api.mob.ICubeMobExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r5, java.util.Map<java.lang.String, java.lang.Object> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "category"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 0
            if (r5 == 0) goto L60
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.contextProviderFactory()
            if (r1 == 0) goto L1e
            java.lang.Class<X.0zqT> r0 = X.InterfaceC1915820zqT.class
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
            if (r0 == 0) goto L1e
            java.lang.Object r2 = r0.provideInstance()
            X.0zqT r2 = (X.InterfaceC1915820zqT) r2
            if (r2 != 0) goto L28
        L1e:
            android.view.View r0 = r5.realView()
        L22:
            X.0zqT r2 = LIZJ(r0)
            if (r2 == 0) goto L5d
        L28:
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r2.V7()
            if (r0 == 0) goto L5e
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r0 = r0.f
            if (r0 == 0) goto L5e
            java.lang.String r1 = r0.getSessionId()
        L36:
            java.lang.String r0 = "dito_session_id"
            r6.put(r0, r1)
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r2.zc()
            if (r0 == 0) goto L45
            java.lang.String r3 = X.C1915790zqQ.LJFF(r0)
        L45:
            java.lang.String r0 = "dito_custom_tag"
            r6.put(r0, r3)
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r2.V7()
            if (r0 == 0) goto L5d
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r0 = r0.f
            if (r0 == 0) goto L5d
            java.util.Map r0 = r0.getGlobalTrackParamsStrMap()
            if (r0 == 0) goto L5d
            r6.putAll(r0)
        L5d:
            return
        L5e:
            r1 = r3
            goto L36
        L60:
            r0 = r3
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.lynx.CubeMobExtension.LIZ(com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate, java.util.Map):void");
    }
}
