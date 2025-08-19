package kotlin.jvm.internal;

import X.C1C5L;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.BdpPluginConfig;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.tt.SafeBundle;
import com.tt.miniapp.business.permission.PermissionServiceImpl;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS36S1400000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S1400000_11 aLambdaS36S1400000_11) {
        ((C1C5L) aLambdaS36S1400000_11.l3).LIZ((AwemeCloudConstant$ResultType) aLambdaS36S1400000_11.l4, aLambdaS36S1400000_11.s0, (Integer) aLambdaS36S1400000_11.l1, (JSONObject) aLambdaS36S1400000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S1400000_11 aLambdaS36S1400000_11) {
        ((PermissionServiceImpl) aLambdaS36S1400000_11.l4).getSecurityCore().checkUnsafeParams((BdpAppContext) aLambdaS36S1400000_11.l1, aLambdaS36S1400000_11.s0, (JSONObject) aLambdaS36S1400000_11.l2, (JSONObject) aLambdaS36S1400000_11.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S1400000_11 aLambdaS36S1400000_11) {
        BdpPluginService bdpPluginService = (BdpPluginService) aLambdaS36S1400000_11.l4;
        BdpPluginConfig.Builder builder = new BdpPluginConfig.Builder();
        builder.setContext((Context) aLambdaS36S1400000_11.l1);
        builder.setShowDialog(true);
        builder.setPackageName(((BdpPluginService) aLambdaS36S1400000_11.l4).getMiniAppPluginName());
        final IBdpPluginInstallListener iBdpPluginInstallListener = (IBdpPluginInstallListener) aLambdaS36S1400000_11.l3;
        final String str = aLambdaS36S1400000_11.s0;
        final SafeBundle safeBundle = (SafeBundle) aLambdaS36S1400000_11.l2;
        builder.setListener(new IBdpPluginInstallListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePluginInner$loadPluginAsync$1$1
            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final /* synthetic */ void onFailedWithMessage(String str2, boolean z, int i, Throwable th) {
                IBdpPluginInstallListener.CC.$default$onFailedWithMessage(this, str2, z, i, th);
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public void onDownloadProgressUpdate(long j, long j2) {
                IBdpPluginInstallListener iBdpPluginInstallListener2 = iBdpPluginInstallListener;
                if (iBdpPluginInstallListener2 != null) {
                    iBdpPluginInstallListener2.onDownloadProgressUpdate(j, j2);
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public void onSuccess(String str2, boolean z) {
                MiniGamePluginInner.INSTANCE.sdkInitOnPluginReady(safeBundle);
                IBdpPluginInstallListener iBdpPluginInstallListener2 = iBdpPluginInstallListener;
                if (iBdpPluginInstallListener2 != null) {
                    iBdpPluginInstallListener2.onSuccess(str2, z);
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public void onFailed(String str2, boolean z, int i) throws InterruptedException, IOException {
                IBdpPluginInstallListener iBdpPluginInstallListener2 = iBdpPluginInstallListener;
                if (iBdpPluginInstallListener2 != null) {
                    iBdpPluginInstallListener2.onFailed(str2, z, i);
                }
                MiniGamePluginInner miniGamePluginInner = MiniGamePluginInner.INSTANCE;
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
                miniGamePluginInner.onPluginLoadFailed(hostApplication);
            }
        });
        bdpPluginService.install(builder.build());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0093, code lost:
    
        if (r4 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
    
        r8 = r11.LIZ(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        if (r8 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009b, code lost:
    
        if (r5 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009d, code lost:
    
        r8 = r11.LIZ(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a1, code lost:
    
        if (r8 != null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS36S1400000_11 r12) {
        /*
            java.lang.Object r0 = r12.l4
            com.minigame.merge.miniapp.business.permission.PermissionServiceImpl r0 = (com.minigame.merge.miniapp.business.permission.PermissionServiceImpl) r0
            X.0JHM r11 = r0.getSecurityCore()
            java.lang.Object r10 = r12.l1
            com.bytedance.bdp.appbase.context.BdpAppContext r10 = (com.bytedance.bdp.appbase.context.BdpAppContext) r10
            java.lang.String r2 = r12.s0
            java.lang.Object r4 = r12.l2
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            java.lang.Object r5 = r12.l3
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            r11.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r11.LIZJ
            if (r0 == 0) goto La3
            boolean r0 = r11.LIZLLL
            if (r0 != 0) goto La3
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.net.Uri r6 = android.net.Uri.parse(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.getHost()
            r1.append(r0)
            java.lang.String r0 = r6.getPath()
            r1.append(r0)
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.ArrayList<java.lang.String> r0 = r11.LJFF
            boolean r0 = r0.contains(r9)
            if (r0 != 0) goto La3
            java.util.ArrayList<java.lang.String> r0 = r11.LJI
            java.util.Iterator r1 = r0.iterator()
        L64:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = r6.getQueryParameter(r3)
            if (r2 == 0) goto L64
            java.lang.String r0 = "[0-9]+[.][0-9]*"
            boolean r0 = java.util.regex.Pattern.matches(r0, r2)
            if (r0 == 0) goto L64
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 61
            r1.append(r0)
            r1.append(r2)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r8 != 0) goto La6
        L93:
            if (r4 == 0) goto L9b
            java.lang.String r8 = r11.LIZ(r4)
            if (r8 != 0) goto La6
        L9b:
            if (r5 == 0) goto La3
            java.lang.String r8 = r11.LIZ(r5)
            if (r8 != 0) goto La6
        La3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La6:
            long r5 = java.lang.System.currentTimeMillis()
            r12 = 1
            java.lang.Object[] r2 = new java.lang.Object[r12]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hit unsafe param, time: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7 = 0
            r2[r7] = r0
            java.lang.String r0 = "SecurityCore"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            boolean r0 = r11.LJ
            if (r0 == 0) goto Ld2
            r11.LJ = r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            X.C482310Ip0.LJJIJLIJ(r10, r9, r0, r8)
        Ld2:
            long r0 = r11.LIZ
            long r3 = r5 - r0
            long r1 = r11.LIZIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Le6
            r11.LIZLLL = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            X.C482310Ip0.LJJIJLIJ(r10, r9, r0, r8)
            goto La3
        Le6:
            r11.LIZ = r5
            goto La3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S1400000_11.invoke$2(kotlin.jvm.internal.ALambdaS36S1400000_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1400000_11(C1C5L c1c5l, AwemeCloudConstant$ResultType awemeCloudConstant$ResultType, String str, Integer num, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l3 = c1c5l;
        this.l4 = awemeCloudConstant$ResultType;
        this.s0 = str;
        this.l1 = num;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1400000_11(BdpPluginService bdpPluginService, Context context, IBdpPluginInstallListener iBdpPluginInstallListener, String str, SafeBundle safeBundle, int i) {
        super(0);
        this.$t = i;
        this.l4 = bdpPluginService;
        this.l1 = context;
        this.l3 = iBdpPluginInstallListener;
        this.s0 = str;
        this.l2 = safeBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1400000_11(com.minigame.merge.miniapp.business.permission.PermissionServiceImpl permissionServiceImpl, BdpAppContext bdpAppContext, String str, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(0);
        this.$t = i;
        this.l4 = permissionServiceImpl;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = jSONObject;
        this.l3 = jSONObject2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1400000_11(PermissionServiceImpl permissionServiceImpl, BdpAppContext bdpAppContext, String str, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(0);
        this.$t = i;
        this.l4 = permissionServiceImpl;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = jSONObject;
        this.l3 = jSONObject2;
    }
}
