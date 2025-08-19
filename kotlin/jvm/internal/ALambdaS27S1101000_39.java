package kotlin.jvm.internal;

import X.C19610911hI;
import X.C19613911hm;
import X.C197320121z;
import Y.AConsumerS191S0000000_39;
import Y.AOSubscribeS90S1100000_39;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS27S1101000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S1101000_39 aLambdaS27S1101000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.create(new AOSubscribeS90S1100000_39((C197320121z) aLambdaS27S1101000_39.l1, it, aLambdaS27S1101000_39.s0, aLambdaS27S1101000_39.i2, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S1101000_39 aLambdaS27S1101000_39, Object obj) throws JSONException {
        int i = aLambdaS27S1101000_39.i2;
        String str = aLambdaS27S1101000_39.s0;
        Map map = (Map) aLambdaS27S1101000_39.l1;
        JSONObject jSONObject = new JSONObject();
        Object obj2 = map.get("game_id");
        Object obj3 = "";
        if (obj2 == null) {
            obj2 = "";
        }
        jSONObject.put("game_id", obj2);
        jSONObject.put(Scene.SCENE_SERVICE, String.valueOf(i));
        jSONObject.put("monitor_event_name", str);
        Object obj4 = map.get("btn_type");
        if (obj4 == null) {
            obj4 = "";
        }
        jSONObject.put("btn_type", obj4);
        Object obj5 = map.get("promote_id");
        if (obj5 != null) {
            obj3 = obj5;
        }
        jSONObject.put("anchor_id", obj3);
        C19610911hI.LIZIZ(1501, jSONObject);
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1101000_39(C197320121z c197320121z, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c197320121z;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1101000_39(int i, int i2, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.i2 = i;
        this.s0 = i2;
        this.l1 = str;
    }
}
