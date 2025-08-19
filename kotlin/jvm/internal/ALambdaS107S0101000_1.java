package kotlin.jvm.internal;

import X.C0PYS;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvRoomEmptyView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS107S0101000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S0101000_1 aLambdaS107S0101000_1, Object obj) {
        boolean z;
        C0PYS recordLyricState = (C0PYS) obj;
        Intrinsics.checkNotNullParameter(recordLyricState, "$this$recordLyricState");
        if (aLambdaS107S0101000_1.i1 == 0 && ((KtvRoomEmptyView) aLambdaS107S0101000_1.l0).isShown()) {
            z = true;
        } else {
            z = false;
        }
        recordLyricState.LIZ = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS107S0101000_1 aLambdaS107S0101000_1, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = aLambdaS107S0101000_1.i1;
        if (i != 1) {
            if (i == 2) {
                it.put("unshow_reason", 1);
            }
        } else {
            it.put("unshow_reason", 2);
        }
        ((List) aLambdaS107S0101000_1.l0).add(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0101000_1(int i, KtvRoomEmptyView ktvRoomEmptyView, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = ktvRoomEmptyView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0101000_1(int i, int i2, List<JSONObject> list) {
        super(1);
        this.$t = list;
        this.i1 = i;
        this.l0 = i2;
    }
}
