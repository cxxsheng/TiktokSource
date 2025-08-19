package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS13S1100100_11 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1100100_11 aLambdaS13S1100100_11, Object obj) throws JSONException {
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jSONObjectOptJSONObject = extra.optJSONObject("pkg_preload_info");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS13S1100100_11.l1;
        String str = aLambdaS13S1100100_11.s0;
        long j = aLambdaS13S1100100_11.j2;
        synchronized (jSONObjectOptJSONObject) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                try {
                    Intrinsics.checkNotNullExpressionValue(k, "k");
                    if (!MiniAppFileManager.getAppVerDir(miniAppFileDao.LIZ, miniAppFileDao.metaInfo.appId, Long.parseLong(k), RequestType.normal).exists()) {
                        itKeys.remove();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.MiniAppFileDao$updatePreloadRecord$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    itKeys.remove();
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("preloadId", str);
            jSONObject.put("preloadTs", j);
            jSONObjectOptJSONObject.put(String.valueOf(miniAppFileDao.metaInfo.versionCode), jSONObject);
        }
        extra.put("pkg_preload_info", jSONObjectOptJSONObject);
        return extra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS13S1100100_11 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            com.bytedance.bdp.appbase.netapi.base.NetResult r9 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r9
            T r2 = r9.data
            com.ss.android.ugc.aweme.minigame.merge.live.MiniGameLotteryCheckUserRight r2 = (com.ss.android.ugc.aweme.minigame.merge.live.MiniGameLotteryCheckUserRight) r2
            r5 = 0
            if (r2 == 0) goto L67
            kotlin.Lazy r0 = r2.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            r4 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L67
            kotlin.Lazy r0 = r2.LIZLLL
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            r7 = 53
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L67
            kotlin.Lazy r0 = r2.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L43:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r7) goto L43
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r6.put(r1, r0)
            goto L43
        L67:
            r4 = 0
            goto L71
        L69:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = r6.containsValue(r0)
            if (r0 != 0) goto L67
        L71:
            T r0 = r9.data
            com.ss.android.ugc.aweme.minigame.merge.live.MiniGameLotteryCheckUserRight r0 = (com.ss.android.ugc.aweme.minigame.merge.live.MiniGameLotteryCheckUserRight) r0
            if (r0 == 0) goto L83
            kotlin.Lazy r0 = r0.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
        L83:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl r0 = (com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl) r0
            r0.LIZ(r4, r5)
            if (r4 == 0) goto Ldb
            if (r5 != 0) goto Ldb
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl r0 = (com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl) r0
            java.lang.String r1 = r8.s0
            long r2 = r8.j2
            r0.getClass()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Companion r0 = com.bytedance.bdp.bdpbase.schema.SchemaInfo.Companion
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r0.parse(r1)
            if (r1 == 0) goto Ldb
            r0 = 0
            org.json.JSONObject r6 = com.bytedance.bdp.appbase.base.event.BdpAppEventHelper.getCommonParamsJSON(r1, r0)     // Catch: org.json.JSONException -> Lcf
            org.json.JSONObject r5 = r1.getBdpLog()     // Catch: org.json.JSONException -> Lcf
            if (r5 == 0) goto Lc4
            java.util.Iterator r4 = r5.keys()     // Catch: org.json.JSONException -> Lcf
        Lb0:
            boolean r0 = r4.hasNext()     // Catch: org.json.JSONException -> Lcf
            if (r0 == 0) goto Lc4
            java.lang.Object r1 = r4.next()     // Catch: org.json.JSONException -> Lcf
            java.lang.String r1 = (java.lang.String) r1     // Catch: org.json.JSONException -> Lcf
            java.lang.Object r0 = r5.opt(r1)     // Catch: org.json.JSONException -> Lcf
            r6.put(r1, r0)     // Catch: org.json.JSONException -> Lcf
            goto Lb0
        Lc4:
            java.lang.String r0 = "lottery_id"
            r6.put(r0, r2)     // Catch: org.json.JSONException -> Lcf
            java.lang.String r0 = "mp_lottery_launch"
            X.C485620IuL.LJII(r0, r6)     // Catch: org.json.JSONException -> Lcf
            goto Ldb
        Lcf:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.mi.me.bd.se.m.BdpCustomMiniAppServiceImpl"
            java.lang.String r0 = "reportLotteryLaunch"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ldb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS13S1100100_11.invoke$1(kotlin.jvm.internal.ALambdaS13S1100100_11, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1100100_11(MiniAppFileDao miniAppFileDao, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1100100_11(BdpCustomMiniAppServiceImpl bdpCustomMiniAppServiceImpl, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = bdpCustomMiniAppServiceImpl;
        this.s0 = str;
        this.j2 = j;
    }
}
