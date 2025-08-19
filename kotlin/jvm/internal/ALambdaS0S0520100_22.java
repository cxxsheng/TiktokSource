package kotlin.jvm.internal;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdkapi.model.BackendItem;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes16.dex */
public class ALambdaS0S0520100_22 extends Lambda implements Function1 {
    public final int $t;
    public long j7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0520100_22 aLambdaS0S0520100_22, Object obj) throws JSONException {
        LiveRoomBackendUtils.LJ((Class) aLambdaS0S0520100_22.l0, (MiddlewareRoomContext) aLambdaS0S0520100_22.l2, (Consumer) aLambdaS0S0520100_22.l1, (LifecycleOwner) aLambdaS0S0520100_22.l4, (CompositeDisposable) aLambdaS0S0520100_22.l3, aLambdaS0S0520100_22.j7, aLambdaS0S0520100_22.z6, aLambdaS0S0520100_22.z5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0520100_22 aLambdaS0S0520100_22, Object obj) throws JSONException {
        LiveRoomBackendUtils.LJ((Class) aLambdaS0S0520100_22.l0, (MiddlewareRoomContext) aLambdaS0S0520100_22.l2, (Consumer) aLambdaS0S0520100_22.l1, (LifecycleOwner) aLambdaS0S0520100_22.l4, (CompositeDisposable) aLambdaS0S0520100_22.l3, aLambdaS0S0520100_22.j7, aLambdaS0S0520100_22.z6, aLambdaS0S0520100_22.z5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0520100_22 aLambdaS0S0520100_22, Object obj) throws JSONException {
        LiveRoomBackendUtils.LJ((Class) aLambdaS0S0520100_22.l0, (MiddlewareRoomContext) aLambdaS0S0520100_22.l2, (Consumer) aLambdaS0S0520100_22.l1, (LifecycleOwner) aLambdaS0S0520100_22.l4, (CompositeDisposable) aLambdaS0S0520100_22.l3, aLambdaS0S0520100_22.j7, aLambdaS0S0520100_22.z6, aLambdaS0S0520100_22.z5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0520100_22 aLambdaS0S0520100_22, Object obj) throws JSONException {
        LiveRoomBackendUtils.LJ((Class) aLambdaS0S0520100_22.l0, (MiddlewareRoomContext) aLambdaS0S0520100_22.l2, (Consumer) aLambdaS0S0520100_22.l1, (LifecycleOwner) aLambdaS0S0520100_22.l4, (CompositeDisposable) aLambdaS0S0520100_22.l3, aLambdaS0S0520100_22.j7, aLambdaS0S0520100_22.z6, aLambdaS0S0520100_22.z5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000f: IPUT (r10 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS0S0520100_22) (LINE:151191567) kotlin.jvm.internal.ALambdaS0S0520100_22.z6 boolean, block:B:2:0x0000 */
    public ALambdaS0S0520100_22(Class cls, Class<Object> cls2, MiddlewareRoomContext middlewareRoomContext, Consumer<BackendItem> consumer, LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, long j, boolean z, boolean z2) {
        boolean z3;
        super(1);
        this.$t = z2 ? 1 : 0;
        this.l0 = cls;
        this.l2 = cls2;
        this.l1 = middlewareRoomContext;
        this.l4 = consumer;
        this.l3 = lifecycleOwner;
        this.j7 = compositeDisposable;
        this.z6 = z3;
        this.z5 = z;
    }
}
