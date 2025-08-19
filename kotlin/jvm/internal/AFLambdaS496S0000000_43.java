package kotlin.jvm.internal;

import X.C212598181p;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.redpacket.trace.RedPacketTraceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes39.dex */
public class AFLambdaS496S0000000_43 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS496S0000000_43 get$arr$(int i) {
        AFLambdaS496S0000000_43 aFLambdaS496S0000000_43 = (AFLambdaS496S0000000_43) arr$.get(i);
        if (aFLambdaS496S0000000_43 != null) {
            return aFLambdaS496S0000000_43;
        }
        arr$.compareAndSet(i, null, new AFLambdaS496S0000000_43(i));
        return (AFLambdaS496S0000000_43) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS496S0000000_43(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS496S0000000_43 aFLambdaS496S0000000_43, Object obj, Object obj2, Object obj3) {
        C212598181p liveState = (C212598181p) obj;
        Boolean isVip = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(liveState, "liveState");
        Intrinsics.checkNotNullParameter(isVip, "isVip");
        Intrinsics.checkNotNullParameter((Boolean) obj3, "<unused var>");
        return new Pair(liveState, isVip);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS496S0000000_43 aFLambdaS496S0000000_43, Object obj, Object obj2, Object obj3) {
        String string;
        View view = (View) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (view == null || (string = view.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("view", string);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("url", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str2);
        RedPacketTraceMonitor.LIZ(RedPacketTraceMonitor.EventName.TTLIVE_LYNX_CARD_LOAD_ERROR.getEventName(), RedPacketTraceMonitor.Step.ON_LOAD_FAIL.getStep(), linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS496S0000000_43 aFLambdaS496S0000000_43, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) obj2);
        sb.append(" onLoadFail, ");
        sb.append((String) obj3);
        ALogger.d("RedpacketClientIconModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS496S0000000_43 aFLambdaS496S0000000_43, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) obj2);
        sb.append(" onLoadFail, ");
        sb.append((String) obj3);
        ALogger.d("RedpacketClientIconModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
