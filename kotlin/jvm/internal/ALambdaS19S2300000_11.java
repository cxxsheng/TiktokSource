package kotlin.jvm.internal;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS19S2300000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS19S2300000_11 r7) {
        /*
            java.lang.Object r0 = r7.l3
            com.tt.miniapp.page.AppbrandSinglePage r0 = (com.tt.miniapp.page.AppbrandSinglePage) r0
            com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r1 = r0.getRenderView()
            boolean r0 = r1 instanceof com.tt.miniapp.view.webcore.NativeNestWebView
            if (r0 == 0) goto L4f
            com.tt.miniapp.view.webcore.NativeNestWebView r1 = (com.tt.miniapp.view.webcore.NativeNestWebView) r1
            if (r1 == 0) goto L4f
            com.tt.miniapp.view.webcore.NestWebView r6 = r1.getWebView()
            if (r6 == 0) goto L4f
            java.lang.Object r1 = r7.l2
            com.tt.miniapp.base.MiniAppContext r1 = (com.tt.miniapp.base.MiniAppContext) r1
            java.lang.String r5 = r7.s1
            java.lang.Object r4 = r7.l4
            com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl r4 = (com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl) r4
            java.lang.String r3 = r7.s0
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.tt.miniapp.component.nativeview.NativeComponentService r2 = (com.tt.miniapp.component.nativeview.NativeComponentService) r2
            int r1 = r6.webviewId
            java.lang.String r0 = "webHtml"
            java.util.List r1 = r2.getComponentsByName(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L52
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            boolean r0 = r1 instanceof com.tt.miniapp.component.nativeview.webview.WebComponent
            if (r0 == 0) goto L52
            com.tt.miniapp.component.nativeview.webview.WebComponent r1 = (com.tt.miniapp.component.nativeview.webview.WebComponent) r1
            if (r1 == 0) goto L52
            X.0Id0 r0 = new X.0Id0
            r0.<init>()
            r1.evaluateJavascript(r5, r0)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            X.0Id2 r0 = new X.0Id2
            r0.<init>()
            r6.evaluateJavascript(r5, r0)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S2300000_11.invoke$0(kotlin.jvm.internal.ALambdaS19S2300000_11):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.tt.miniapp.debug.DebugSettingHelper$ErrorReason] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.tt.miniapp.debug.DebugSettingHelper$ErrorReason] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.tt.miniapp.debug.DebugSettingHelper$ErrorReason] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS19S2300000_11 r17) {
        /*
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.tt.miniapp.debug.DebugSettingHelper$ErrorReason r0 = com.tt.miniapp.debug.DebugSettingHelper.ErrorReason.ERROR
            r2.element = r0
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r4 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            com.tt.miniapp.debug.DebugSettingHelper r6 = com.tt.miniapp.debug.DebugSettingHelper.INSTANCE
            r3 = r17
            java.lang.Object r0 = r3.l2
            android.app.Activity r0 = (android.app.Activity) r0
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r9 = "activity.applicationContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r9)
            java.lang.String r0 = r3.s1
            java.lang.String r0 = r6.parseSchemaFromQRCode(r1, r0)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r4.parse(r0)
            r14 = 1
            java.lang.Object[] r5 = new java.lang.Object[r14]
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "scan success, result:"
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r10 = 0
            r5[r10] = r0
            java.lang.String r4 = "DebugSettingHelper"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r5)
            if (r1 == 0) goto L8a
            java.lang.String r0 = r1.getPackageToken()
            if (r0 != 0) goto L8a
            java.lang.String r0 = r3.s0
            boolean r0 = r6.isAppIdSame(r0, r1)
            if (r0 == 0) goto Lbc
            boolean r0 = r6.isValidSpecificVersionSchema(r1)
            if (r0 == 0) goto Lb2
            long r7 = r6.getSchemaExpireTime(r1)
            long r5 = java.lang.System.currentTimeMillis()
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto La8
            java.lang.Object r0 = r3.l2
            android.app.Activity r0 = (android.app.Activity) r0
            android.content.Context r11 = r0.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r9)
            java.lang.String r12 = r3.s0
            java.lang.String r13 = r1.toSchema()
            java.lang.Long r15 = java.lang.Long.valueOf(r7)
            java.lang.String r16 = r1.getAppVersion()
            java.lang.String r17 = r1.getAppTag()
            boolean r0 = com.tt.miniapp.debug.DebugSettingHelper.saveSpecificVersion(r11, r12, r13, r14, r15, r16, r17)
            if (r0 == 0) goto La8
            com.tt.miniapp.debug.DebugSettingHelper$ErrorReason r0 = com.tt.miniapp.debug.DebugSettingHelper.ErrorReason.NONE
            r2.element = r0
        L8a:
            com.bytedance.bdp.appbase.base.bdptask.BdpTask$TaskType r4 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.TaskType.MAIN
            kotlin.jvm.internal.ALambdaS131S0400000_11 r5 = new kotlin.jvm.internal.ALambdaS131S0400000_11
            java.lang.Object r6 = r3.l2
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.Object r1 = r3.l4
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            java.lang.Object r0 = r3.l3
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r10 = 14
            r7 = r2
            r8 = r1
            r9 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r4, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La8:
            java.lang.Object[] r1 = new java.lang.Object[r14]
            java.lang.String r0 = "scan success, but schema is expired"
            r1[r10] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r1)
            goto L8a
        Lb2:
            java.lang.Object[] r1 = new java.lang.Object[r14]
            java.lang.String r0 = "scan success, but not preview schema"
            r1[r10] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r1)
            goto L8a
        Lbc:
            com.tt.miniapp.debug.DebugSettingHelper$ErrorReason r0 = com.tt.miniapp.debug.DebugSettingHelper.ErrorReason.APPID_ERROR
            r2.element = r0
            java.lang.Object[] r1 = new java.lang.Object[r14]
            java.lang.String r0 = "scan success, but appId not same"
            r1[r10] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r1)
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S2300000_11.invoke$1(kotlin.jvm.internal.ALambdaS19S2300000_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2300000_11(AppbrandSinglePage appbrandSinglePage, MiniAppContext miniAppContext, String str, FeatureCenterServiceImpl featureCenterServiceImpl, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = appbrandSinglePage;
        this.l2 = miniAppContext;
        this.s1 = str;
        this.l4 = featureCenterServiceImpl;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2300000_11(Activity activity, String str, String str2, Runnable runnable, Runnable runnable2, int i) {
        super(0);
        this.$t = i;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
        this.l4 = runnable;
        this.l3 = runnable2;
    }
}
