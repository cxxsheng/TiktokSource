package kotlin.jvm.internal;

import X.C15AX;
import android.os.SystemClock;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public class ALambdaS22S1110000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S1110000_41 aLambdaS22S1110000_41, Object obj) {
        C15AX setState = (C15AX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String title = aLambdaS22S1110000_41.s0;
        boolean z = aLambdaS22S1110000_41.z2;
        int i = ((Ref.IntRef) aLambdaS22S1110000_41.l1).element;
        setState.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        return new C15AX(title, z, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1110000_41 aLambdaS22S1110000_41, Object obj) throws NumberFormatException {
        ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIJ().put(aLambdaS22S1110000_41.s0, (Room) obj);
        HashMap<String, Boolean> mapLJIIIZ = ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIIZ();
        String str = aLambdaS22S1110000_41.s0;
        Boolean bool = Boolean.TRUE;
        mapLJIIIZ.put(str, bool);
        ((HashMap) ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).r.getValue()).put(aLambdaS22S1110000_41.s0, Long.valueOf(SystemClock.uptimeMillis()));
        if (Intrinsics.areEqual(((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIIZ().get(aLambdaS22S1110000_41.s0), bool) && Intrinsics.areEqual(((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJII().get(aLambdaS22S1110000_41.s0), bool)) {
            ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIJJI(aLambdaS22S1110000_41.s0, aLambdaS22S1110000_41.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S1110000_41 aLambdaS22S1110000_41, Object obj) throws NumberFormatException {
        HashMap<String, Boolean> mapLJIIIZ = ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIIZ();
        String str = aLambdaS22S1110000_41.s0;
        Boolean bool = Boolean.TRUE;
        mapLJIIIZ.put(str, bool);
        if (Intrinsics.areEqual(((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIIZ().get(aLambdaS22S1110000_41.s0), bool) && Intrinsics.areEqual(((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJII().get(aLambdaS22S1110000_41.s0), bool)) {
            if (!aLambdaS22S1110000_41.z2) {
                ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIILIIL();
            }
            ((HashMap) ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).j.getValue()).put(aLambdaS22S1110000_41.s0, bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1110000_41 aLambdaS22S1110000_41, Object obj) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBenefitRoomInfo failure message=");
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        HashMap<String, Boolean> mapLJII = ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJII();
        String str = aLambdaS22S1110000_41.s0;
        Boolean bool = Boolean.TRUE;
        mapLJII.put(str, bool);
        if (Intrinsics.areEqual(((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIIZ().get(aLambdaS22S1110000_41.s0), bool) && Intrinsics.areEqual(((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJII().get(aLambdaS22S1110000_41.s0), bool)) {
            if (((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIJ().get(aLambdaS22S1110000_41.s0) != null) {
                ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIIJJI(aLambdaS22S1110000_41.s0, aLambdaS22S1110000_41.z2);
            } else {
                if (!aLambdaS22S1110000_41.z2) {
                    ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).LJIILIIL();
                }
                ((HashMap) ((ChatRoomLiveStateManager) aLambdaS22S1110000_41.l1).j.getValue()).put(aLambdaS22S1110000_41.s0, bool);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1110000_41(String str, boolean z, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1110000_41(ChatRoomLiveStateManager chatRoomLiveStateManager, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatRoomLiveStateManager;
        this.s0 = str;
        this.z2 = z;
    }
}
