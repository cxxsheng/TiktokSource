package kotlin.jvm.internal;

import X.C124W;
import X.C19713611xr;
import X.C197349123c;
import X.C197394124v;
import X.C197464127n;
import X.C19758012Bz;
import X.C19862012gh;
import X.C19862112gi;
import X.InterfaceC19710211xJ;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGDouyinLoginProvider;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod;
import com.ss.android.ugc.aweme.live.model.DouPlusTorchOrderStatusResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS46S0200100_39 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0200100_39 aLambdaS46S0200100_39, Object obj) {
        String xTtLogId;
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            xTtLogId = ((CustomApiServerException) th).getXTtLogId();
            Intrinsics.checkNotNullExpressionValue(xTtLogId, "getXTtLogId(...)");
        } else {
            xTtLogId = "";
        }
        Intrinsics.checkNotNull(th);
        StrategyMonitor.LJI(SystemClock.uptimeMillis() - aLambdaS46S0200100_39.j2, Integer.valueOf(C19713611xr.LIZ(th)), C19713611xr.LIZIZ(th), xTtLogId, (Map) aLambdaS46S0200100_39.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore error : ");
        sb.append(th.getMessage());
        GameCPLogger.LIZIZ("StrategyFeedPlayController", StringBuilderCache.release(sb));
        ((Function1) aLambdaS46S0200100_39.l0).invoke(CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0200100_39 aLambdaS46S0200100_39, Object obj) {
        String strLJJLIIIJLLLLLLLZ;
        String strLJJLIIIJLLLLLLLZ2;
        String strLJJLIIIJLLLLLLLZ3;
        DouPlusTorchOrderStatusResponse douPlusTorchOrderStatusResponse = (DouPlusTorchOrderStatusResponse) obj;
        ((DouplusShowResultMethod) aLambdaS46S0200100_39.l1).LJIIIIZZ();
        String strLJJLIIIJLJLI = null;
        if (douPlusTorchOrderStatusResponse != null) {
            strLJJLIIIJLLLLLLLZ = douPlusTorchOrderStatusResponse.LJJLIIIJLLLLLLLZ();
        } else {
            strLJJLIIIJLLLLLLLZ = null;
        }
        if (!TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ)) {
            ((DouplusShowResultMethod) aLambdaS46S0200100_39.l1).LJIIJJI((JSONObject) aLambdaS46S0200100_39.l0, aLambdaS46S0200100_39.j2, true);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (douPlusTorchOrderStatusResponse != null) {
                strLJJLIIIJLLLLLLLZ2 = douPlusTorchOrderStatusResponse.LJJLIIIJLLLLLLLZ();
            } else {
                strLJJLIIIJLLLLLLLZ2 = null;
            }
            DmtToast.makeNeutralToast(applicationContext, strLJJLIIIJLLLLLLLZ2).show();
            String str = ((DouplusShowResultMethod) aLambdaS46S0200100_39.l1).f;
            if (douPlusTorchOrderStatusResponse != null) {
                strLJJLIIIJLLLLLLLZ3 = douPlusTorchOrderStatusResponse.LJJLIIIJLLLLLLLZ();
                strLJJLIIIJLJLI = douPlusTorchOrderStatusResponse.LJJLIIIJLJLI();
            } else {
                strLJJLIIIJLLLLLLLZ3 = null;
            }
            EventBusWrapper.post(new C19862112gi(str, strLJJLIIIJLLLLLLLZ3, strLJJLIIIJLJLI));
        } else {
            ((DouplusShowResultMethod) aLambdaS46S0200100_39.l1).LJIIJJI((JSONObject) aLambdaS46S0200100_39.l0, aLambdaS46S0200100_39.j2, false);
        }
        EventBusWrapper.post(new C19862012gh("order_check"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0200100_39 aLambdaS46S0200100_39, Object obj) throws JSONException {
        C124W c124wLIZIZ;
        C197394124v c197394124v;
        C124W c124wLIZIZ2;
        C124W c124wLIZIZ3;
        C197394124v c197394124v2;
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        C197464127n it = (C197464127n) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = (JSONObject) aLambdaS46S0200100_39.l0;
        jSONObject.put("success", it.LIZ);
        jSONObject.put("granted_permissions", it.LIZIZ);
        jSONObject.put("auth_code", it.LIZJ);
        jSONObject.put("type", it.LIZLLL);
        jSONObject.put("error_code", it.LJ);
        jSONObject.put("error_msg", it.LJFF);
        jSONObject.put("extra_info", jSONObject2);
        C19758012Bz c19758012Bz = ((CGDouyinLoginProvider) aLambdaS46S0200100_39.l1).a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
            iXPlayApiForLive.LJIILLIIL(jSONObject);
        }
        if (it.LIZ) {
            C19758012Bz c19758012Bz2 = ((CGDouyinLoginProvider) aLambdaS46S0200100_39.l1).a;
            if (c19758012Bz2 != null && (c124wLIZIZ3 = C197349123c.LIZIZ(c19758012Bz2)) != null && (c197394124v2 = c124wLIZIZ3.h) != null) {
                c197394124v2.LIZLLL(System.currentTimeMillis() - aLambdaS46S0200100_39.j2, String.valueOf(it.LIZJ), "api");
            }
            C19758012Bz c19758012Bz3 = ((CGDouyinLoginProvider) aLambdaS46S0200100_39.l1).a;
            if (c19758012Bz3 != null && (c124wLIZIZ2 = C197349123c.LIZIZ(c19758012Bz3)) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("login_mode", "api");
                linkedHashMap.put("login_method", "douyin_number");
                c124wLIZIZ2.LJL("livesdk_cg_authority_login", linkedHashMap);
            }
        } else {
            C19758012Bz c19758012Bz4 = ((CGDouyinLoginProvider) aLambdaS46S0200100_39.l1).a;
            if (c19758012Bz4 != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz4)) != null && (c197394124v = c124wLIZIZ.h) != null) {
                c197394124v.LIZJ(String.valueOf(it.LJFF), "api");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS46S0200100_39) (LINE:67239939) kotlin.jvm.internal.ALambdaS46S0200100_39.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS46S0200100_39) (LINE:67239941) kotlin.jvm.internal.ALambdaS46S0200100_39.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS46S0200100_39, kotlin.jvm.internal.Lambda] */
    public ALambdaS46S0200100_39(long j, long j2, Map<String, String> map, Function1<? super List<? extends InterfaceC19710211xJ>, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = map;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0200100_39(DouplusShowResultMethod douplusShowResultMethod, long j, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = douplusShowResultMethod;
        this.j2 = j;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0200100_39(CGDouyinLoginProvider cGDouyinLoginProvider, long j, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = cGDouyinLoginProvider;
        this.j2 = j;
        this.l0 = jSONObject;
    }
}
