package kotlin.jvm.internal;

import X.C19726011zr;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.model.user.FollowPair;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ALambdaS0S0101300_39 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public long j3;
    public long j4;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0101300_39 aLambdaS0S0101300_39, Object obj) {
        String str;
        FollowPair pair = (FollowPair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        long j = 0;
        try {
            String id = ((C19726011zr) aLambdaS0S0101300_39.l0).LIZLLL.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            j = Long.parseLong(id);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.us.UserCenter$follow$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        IHostUserService iHostUserService = ((C19726011zr) aLambdaS0S0101300_39.l0).LIZ;
        int i = pair.LIZIZ;
        String str2 = pair.LIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "getUserId(...)");
        iHostUserService.LJJLJ(i, str2);
        if (((C19726011zr) aLambdaS0S0101300_39.l0).LIZLLL != null) {
            int i2 = aLambdaS0S0101300_39.i1;
            int i3 = pair.LIZIZ;
            long j2 = aLambdaS0S0101300_39.j4;
            long j3 = aLambdaS0S0101300_39.j2;
            long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS0S0101300_39.j3;
            if (i2 == 1) {
                str = "ttlive_follow";
            } else {
                str = "ttlive_unfollow";
            }
            HashMap map = new HashMap();
            map.put("proponent_id", Long.valueOf(j));
            map.put("adopter_id", Long.valueOf(j2));
            map.put("follow_status", Integer.valueOf(i3));
            map.put("room_id", Long.valueOf(j3));
            if (GameCPManager.getGameCPService() != null) {
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_all");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("_error");
                gameCPService.V(0, jUptimeMillis, strRelease, StringBuilderCache.release(sb2), map, true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S0101300_39 r13, java.lang.Object r14) {
        /*
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            java.lang.Object r0 = r13.l0
            X.11zr r0 = (X.C19726011zr) r0
            com.bytedance.android.gamecp.host_api.model.user.IUser r0 = r0.LIZLLL
            if (r0 == 0) goto Lb4
            r7 = 0
            java.lang.String r1 = r0.getId()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = "getId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L1f
            long r7 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1f
            goto L32
        L1f:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.gam3.se.us.UserCenter$follow$4"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L32:
            int r6 = r13.i1
            long r2 = r13.j4
            long r0 = r13.j2
            long r9 = android.os.SystemClock.uptimeMillis()
            long r4 = r13.j3
            long r9 = r9 - r4
            r4 = 1
            if (r6 != r4) goto Lbb
            java.lang.String r4 = "ttlive_follow"
        L44:
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            java.lang.String r6 = "proponent_id"
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            r13.put(r6, r5)
            java.lang.String r5 = "adopter_id"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r13.put(r5, r2)
            java.lang.String r2 = "room_id"
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r13.put(r2, r0)
            if (r14 == 0) goto Lb7
            java.lang.String r2 = r14.getMessage()
            boolean r0 = r14 instanceof com.bytedance.android.gamecp.base.network.exception.ApiException
            if (r0 == 0) goto Lb9
            com.bytedance.android.gamecp.base.network.exception.ApiException r14 = (com.bytedance.android.gamecp.base.network.exception.ApiException) r14
            int r0 = r14.getErrorCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "error_code"
            r13.put(r0, r1)
            int r8 = r14.getErrorCode()
        L81:
            java.lang.String r0 = "error_msg"
            r13.put(r0, r2)
            com.bytedance.android.gamecp.base.core.service.IGameCPService r0 = com.bytedance.android.gamecp_business_api.GameCPManager.getGameCPService()
            if (r0 == 0) goto Lb4
            com.bytedance.android.gamecp.base.core.service.IGameCPService r7 = com.bytedance.android.gamecp_business_api.GameCPManager.getGameCPService()
            r14 = 0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "_all"
            r1.append(r0)
            java.lang.String r11 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "_error"
            r1.append(r0)
            java.lang.String r12 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.V(r8, r9, r11, r12, r13, r14)
        Lb4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb7:
            java.lang.String r2 = ""
        Lb9:
            r8 = 1
            goto L81
        Lbb:
            java.lang.String r4 = "ttlive_unfollow"
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0101300_39.invoke$1(kotlin.jvm.internal.ALambdaS0S0101300_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0101300_39(C19726011zr c19726011zr, int i, long j, long j2, long j3, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c19726011zr;
        this.i1 = i;
        this.j4 = j;
        this.j2 = j2;
        this.j3 = j3;
    }
}
