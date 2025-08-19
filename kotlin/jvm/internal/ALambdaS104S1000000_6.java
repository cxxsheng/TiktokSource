package kotlin.jvm.internal;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class ALambdaS104S1000000_6 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS104S1000000_6 aLambdaS104S1000000_6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 19982);
        sb.append(aLambdaS104S1000000_6.s0);
        sb.append("的连接已断开");
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS104S1000000_6 aLambdaS104S1000000_6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 19982);
        sb.append(aLambdaS104S1000000_6.s0);
        sb.append("的连接已断开");
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS104S1000000_6 aLambdaS104S1000000_6) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", "chat"), TuplesKt.to("enter_method", "ktv_fiend_live_link"), TuplesKt.to("room_id", aLambdaS104S1000000_6.s0));
        mapMutableMapOf.put("pk_id", String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().d0().LJ));
        String str = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().d0().LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str, "getConnectionType(...)");
        mapMutableMapOf.put("connection_type", str);
        KtvLoggerHelper.LJJJJLI("18\nlivesdk_live_play", mapMutableMapOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1000000_6(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
