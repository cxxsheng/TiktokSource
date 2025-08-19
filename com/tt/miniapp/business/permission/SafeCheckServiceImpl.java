package com.tt.miniapp.business.permission;

import com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SafeCheckServiceImpl extends SafeCheckService {
    public final Lazy jsbSafeChecker$delegate;
    public final String sTAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private final JsbSafeChecker getJsbSafeChecker() {
        return (JsbSafeChecker) this.jsbSafeChecker$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeCheckServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sTAG = "SafeCheckServiceImpl";
        this.jsbSafeChecker$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(519));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    @Override // com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isInJsbCheckBlockListOpt(java.lang.String r9) {
        /*
            r8 = this;
            com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker r7 = r8.getJsbSafeChecker()
            com.bytedance.bdp.appbase.context.BdpAppContext r3 = r8.getAppContext()
            r7.getClass()
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.List<java.lang.String> r1 = com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker.LIZJ
            java.util.List<java.lang.String> r5 = com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker.LIZIZ
            r6 = 0
            r4 = 1
            if (r1 == 0) goto L1e
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L28
        L1e:
            if (r5 == 0) goto Lad
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Lad
            if (r1 == 0) goto L62
        L28:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L62
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r9)
            if (r0 == 0) goto Lad
            com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService r2 = r7.LIZ()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r3.getAppInfo()
            java.lang.String r1 = r0.getAppId()
            java.lang.String r0 = com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker.LIZIZ(r3)
            com.bytedance.bdp.app.miniapp.bdpservice.BdpResult r0 = r2.checkJsbInvoke(r1, r9, r0)
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto Lad
        L4e:
            r0 = 0
        L4f:
            r3 = r0 ^ 1
            if (r3 == 0) goto L61
            java.lang.String r2 = r8.sTAG
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "#isInJsbCheckBlockList"
            r1[r6] = r0
            r1[r4] = r9
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r2, r1)
        L61:
            return r3
        L62:
            if (r5 == 0) goto Lad
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L8c
            boolean r0 = kotlin.collections.CollectionsKt.contains(r5, r9)
            if (r0 != 0) goto Lad
            com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService r2 = r7.LIZ()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r3.getAppInfo()
            java.lang.String r1 = r0.getAppId()
            java.lang.String r0 = com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker.LIZIZ(r3)
            com.bytedance.bdp.app.miniapp.bdpservice.BdpResult r0 = r2.checkJsbInvoke(r1, r9, r0)
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L4e
            if (r5 == 0) goto Lad
        L8c:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r5, r9)
            if (r0 == 0) goto Lad
            com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService r2 = r7.LIZ()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r3.getAppInfo()
            java.lang.String r1 = r0.getAppId()
            java.lang.String r0 = com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker.LIZIZ(r3)
            com.bytedance.bdp.app.miniapp.bdpservice.BdpResult r0 = r2.checkJsbInvoke(r1, r9, r0)
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto Lad
            goto L4e
        Lad:
            r0 = 1
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.permission.SafeCheckServiceImpl.isInJsbCheckBlockListOpt(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
    @Override // com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isInJsbCheckBlockList(java.lang.String r12, com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.permission.SafeCheckServiceImpl.isInJsbCheckBlockList(java.lang.String, com.bytedance.bdp.appbase.base.entity.SandboxJsonObject):boolean");
    }
}
