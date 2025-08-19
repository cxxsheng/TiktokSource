package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.C1579790r6U;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_FIX;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes16.dex */
public class ALambdaS2S0210100_22 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0210100_22 aLambdaS2S0210100_22, Object obj) throws JSONException {
        BackendItem backendItem = (BackendItem) obj;
        Intrinsics.checkNotNull(backendItem);
        LiveRoomBackendUtils.LIZIZ(backendItem, (Consumer) aLambdaS2S0210100_22.l1, aLambdaS2S0210100_22.j3, (Class) aLambdaS2S0210100_22.l0, aLambdaS2S0210100_22.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S0210100_22 aLambdaS2S0210100_22, Object obj) throws JSONException {
        BackendItem backendItem = (BackendItem) obj;
        Intrinsics.checkNotNull(backendItem);
        LiveRoomBackendUtils.LIZIZ(backendItem, (Consumer) aLambdaS2S0210100_22.l1, aLambdaS2S0210100_22.j3, (Class) aLambdaS2S0210100_22.l0, aLambdaS2S0210100_22.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0210100_22 aLambdaS2S0210100_22, Object obj) {
        long jLongValue;
        String simpleName;
        BackendGeneratedData backendGeneratedData;
        Long typedRoomId;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        if (abstractC1443570nYm != null && (backendGeneratedData = (BackendGeneratedData) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null && (typedRoomId = backendGeneratedData.getTypedRoomId((Class) aLambdaS2S0210100_22.l0)) != null) {
            jLongValue = typedRoomId.longValue();
        } else {
            jLongValue = 0;
        }
        if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue() && jLongValue != aLambdaS2S0210100_22.j3 && !aLambdaS2S0210100_22.z2) {
            if (jLongValue != 0) {
                Class cls = (Class) aLambdaS2S0210100_22.l0;
                if (cls != null) {
                    simpleName = cls.getSimpleName();
                } else {
                    simpleName = "BackendTag";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current room: ");
                sb.append(aLambdaS2S0210100_22.j3);
                sb.append(", observe backend data's: ");
                sb.append(jLongValue);
                ALogger.i(simpleName, StringBuilderCache.release(sb));
            }
            ((Consumer) aLambdaS2S0210100_22.l1).accept(null);
        } else {
            Consumer consumer = (Consumer) aLambdaS2S0210100_22.l1;
            Intrinsics.checkNotNull(abstractC1443570nYm);
            consumer.accept(C1579790r6U.LIZIZ(abstractC1443570nYm));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0210100_22 aLambdaS2S0210100_22, Object obj) {
        long jLongValue;
        String simpleName;
        Long typedRoomId;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj;
        if (backendGeneratedData != null && (typedRoomId = backendGeneratedData.getTypedRoomId((Class) aLambdaS2S0210100_22.l0)) != null) {
            jLongValue = typedRoomId.longValue();
        } else {
            jLongValue = 0;
        }
        if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue() && jLongValue != aLambdaS2S0210100_22.j3 && !aLambdaS2S0210100_22.z2) {
            if (jLongValue != 0) {
                Class cls = (Class) aLambdaS2S0210100_22.l0;
                if (cls != null) {
                    simpleName = cls.getSimpleName();
                } else {
                    simpleName = "BackendTag";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current room: ");
                sb.append(aLambdaS2S0210100_22.j3);
                sb.append(", observe backend data's: ");
                sb.append(jLongValue);
                ALogger.i(simpleName, StringBuilderCache.release(sb));
            }
            ((Consumer) aLambdaS2S0210100_22.l1).accept(null);
        } else {
            ((Consumer) aLambdaS2S0210100_22.l1).accept(backendGeneratedData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0210100_22 aLambdaS2S0210100_22, Object obj) {
        long jLongValue;
        String simpleName;
        BackendGeneratedData backendGeneratedData;
        Long typedRoomId;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        if (abstractC1443570nYm != null && (backendGeneratedData = (BackendGeneratedData) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null && (typedRoomId = backendGeneratedData.getTypedRoomId((Class) aLambdaS2S0210100_22.l0)) != null) {
            jLongValue = typedRoomId.longValue();
        } else {
            jLongValue = 0;
        }
        if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue() && jLongValue != aLambdaS2S0210100_22.j3 && !aLambdaS2S0210100_22.z2) {
            if (jLongValue != 0) {
                Class cls = (Class) aLambdaS2S0210100_22.l0;
                if (cls != null) {
                    simpleName = cls.getSimpleName();
                } else {
                    simpleName = "BackendTag";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current room: ");
                sb.append(aLambdaS2S0210100_22.j3);
                sb.append(", observe backend data's: ");
                sb.append(jLongValue);
                ALogger.i(simpleName, StringBuilderCache.release(sb));
            }
            ((Consumer) aLambdaS2S0210100_22.l1).accept(null);
        } else {
            Consumer consumer = (Consumer) aLambdaS2S0210100_22.l1;
            Intrinsics.checkNotNull(abstractC1443570nYm);
            consumer.accept(C1579790r6U.LIZIZ(abstractC1443570nYm));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0210100_22 aLambdaS2S0210100_22, Object obj) {
        long jLongValue;
        String simpleName;
        Long typedRoomId;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj;
        if (backendGeneratedData != null && (typedRoomId = backendGeneratedData.getTypedRoomId((Class) aLambdaS2S0210100_22.l0)) != null) {
            jLongValue = typedRoomId.longValue();
        } else {
            jLongValue = 0;
        }
        if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue() && jLongValue != aLambdaS2S0210100_22.j3 && !aLambdaS2S0210100_22.z2) {
            if (jLongValue != 0) {
                Class cls = (Class) aLambdaS2S0210100_22.l0;
                if (cls != null) {
                    simpleName = cls.getSimpleName();
                } else {
                    simpleName = "BackendTag";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current room: ");
                sb.append(aLambdaS2S0210100_22.j3);
                sb.append(", observe backend data's: ");
                sb.append(jLongValue);
                ALogger.i(simpleName, StringBuilderCache.release(sb));
            }
            ((Consumer) aLambdaS2S0210100_22.l1).accept(null);
        } else {
            ((Consumer) aLambdaS2S0210100_22.l1).accept(backendGeneratedData);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS2S0210100_22) (LINE:84017159) kotlin.jvm.internal.ALambdaS2S0210100_22.z2 boolean, block:B:2:0x0000 */
    public ALambdaS2S0210100_22(Class cls, Class<Object> cls2, long j, boolean z, Consumer<BackendGeneratedData> consumer) {
        boolean z2;
        super(1);
        this.$t = consumer;
        this.l0 = cls;
        this.j3 = cls2;
        this.z2 = z2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S0210100_22) (LINE:84082695) kotlin.jvm.internal.ALambdaS2S0210100_22.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S0210100_22(Consumer consumer, Consumer<BackendItem> consumer2, long j, Class<Object> cls, boolean z) {
        Object obj;
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = consumer;
        this.j3 = consumer2;
        this.l0 = obj;
        this.z2 = cls;
    }
}
