package kotlin.jvm.internal;

import X.C1786910wUY;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.log.CpLogServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.SaveHistoryMiddleware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS145S0201000_35 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS145S0201000_35 aLambdaS145S0201000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        BdpNetResponse it = (BdpNetResponse) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCpLogWithRetryCount: retry=");
        sb.append(aLambdaS145S0201000_35.i2);
        sb.append(", errCode=");
        sb.append(it.getCode());
        BdpLogger.i("CpLogService", StringBuilderCache.release(sb));
        if (it.isSuccessful()) {
            return Chain.Companion.simple(it);
        }
        if (aLambdaS145S0201000_35.i2 > 0 && it.getCode() == DefLocalErrorCode.netError.code) {
            return ((CpLogServiceImpl) aLambdaS145S0201000_35.l1).sendCpLogWithRetryCount((Chain) aLambdaS145S0201000_35.l0, aLambdaS145S0201000_35.i2 - 1);
        }
        return Chain.Companion.simple(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S0201000_35 aLambdaS145S0201000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BdpNetResponse it = (BdpNetResponse) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccessful()) {
            ((Function2) aLambdaS145S0201000_35.l0).invoke(0, "");
        } else {
            ((Function2) aLambdaS145S0201000_35.l0).invoke(2, it.getMessage());
        }
        ((CpLogServiceImpl) aLambdaS145S0201000_35.l1).postCpLogEvent(aLambdaS145S0201000_35.i2, 0, it.getCode(), it.getMessage(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS145S0201000_35 aLambdaS145S0201000_35, Object obj, Object obj2) throws JSONException {
        ArrayList arrayList;
        List<C1786910wUY> list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C1786910wUY c1786910wUY : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message_id", c1786910wUY.LIZIZ);
                jSONObject2.put("session_id", c1786910wUY.LIZJ);
                jSONObject2.put("scene_type", c1786910wUY.LJ);
                jSONObject2.put("data", c1786910wUY.LJFF);
                jSONObject2.put("create_time", c1786910wUY.LIZLLL);
                arrayList.add(jSONObject2);
            }
        } else {
            arrayList = null;
        }
        jSONObject.put("data_list", new JSONArray((Collection) arrayList));
        jSONObject.put("scene_type", aLambdaS145S0201000_35.i2);
        jSONObject.put("total", iIntValue);
        ((ECBaseBridgeMethod.IReturn) aLambdaS145S0201000_35.l0).onRawSuccess(jSONObject);
        ((SaveHistoryMiddleware) aLambdaS145S0201000_35.l1).LIZJ.close();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S0201000_35(int i, int i2, CpLogServiceImpl cpLogServiceImpl, Chain<BdpNetResponse> chain) {
        super(2);
        this.$t = chain;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = cpLogServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0201000_35(int i, ECBaseBridgeMethod.IReturn iReturn, SaveHistoryMiddleware saveHistoryMiddleware, int i2) {
        super(2);
        this.$t = i2;
        this.i2 = i;
        this.l0 = iReturn;
        this.l1 = saveHistoryMiddleware;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S0201000_35(Function2 function2, Function2<? super Integer, ? super String, Unit> function22, CpLogServiceImpl cpLogServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = function2;
        this.l1 = function22;
        this.i2 = cpLogServiceImpl;
    }
}
