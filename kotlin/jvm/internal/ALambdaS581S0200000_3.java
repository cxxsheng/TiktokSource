package kotlin.jvm.internal;

import X.C06U4;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes34.dex */
public class ALambdaS581S0200000_3 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS581S0200000_3(Room room, Room room2, Map<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = room;
        this.l0 = room2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS581S0200000_3(Room room, DataCenter dataCenter, int i) {
        super(2);
        this.$t = i;
        this.l1 = room;
        this.l0 = dataCenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS581S0200000_3 aLambdaS581S0200000_3, Object obj, Object obj2) throws JSONException {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        C06U4.LIZIZ((Room) aLambdaS581S0200000_3.l1, null, (Map) obj2, true, (Map) aLambdaS581S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS581S0200000_3 aLambdaS581S0200000_3, Object obj, Object obj2) throws JSONException {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        C06U4.LIZIZ((Room) aLambdaS581S0200000_3.l1, (DataCenter) aLambdaS581S0200000_3.l0, (Map) obj2, false, null);
        return Unit.INSTANCE;
    }
}
