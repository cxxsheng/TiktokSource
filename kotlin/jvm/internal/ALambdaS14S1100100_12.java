package kotlin.jvm.internal;

import X.C0L4B;
import X.C1900090zR6;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.fe.method.upload.UploadCompressImageHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.port.BridgeCallback;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS14S1100100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(((Context) aLambdaS14S1100100_12.l1).getString(R.string.__res_0x7f111778));
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0L4B.LIZ((int) aLambdaS14S1100100_12.j2, (Context) aLambdaS14S1100100_12.l1));
        sb2.append("，");
        sb2.append(aLambdaS14S1100100_12.s0);
        String strRelease2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullExpressionValue(strRelease2, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(strRelease);
        text.setBody(StringBuilderCache.release(sb3));
        text.hashtagMarker(new ALambdaS34S2100000_12(strRelease2, strRelease, (Context) aLambdaS14S1100100_12.l1, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPreHandle finish ");
        sb.append(C1900090zR6.LJIIJJI(aLambdaS14S1100100_12.s0));
        sb.append(", isSuc ");
        sb.append(zBooleanValue);
        sb.append(" cost ");
        sb.append(System.currentTimeMillis() - aLambdaS14S1100100_12.j2);
        sb.append(" coverWidth ");
        sb.append(((Ref.IntRef) aLambdaS14S1100100_12.l1).element);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        Map<String, String> mapAppendMobExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS14S1100100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS14S1100100_12.j2);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS14S1100100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        Map<String, String> mapAppendMobExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS14S1100100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS14S1100100_12.j2);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS14S1100100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        Map<String, String> mapAppendMobExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS14S1100100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS14S1100100_12.j2);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS14S1100100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        Map<String, String> mapAppendMobExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS14S1100100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS14S1100100_12.j2);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS14S1100100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        Map<String, String> mapAppendMobExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS14S1100100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS14S1100100_12.j2);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS14S1100100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS14S1100100_12 aLambdaS14S1100100_12, Object obj) {
        Map<String, String> mapAppendMobExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS14S1100100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS14S1100100_12.j2);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS14S1100100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS14S1100100_12 r18, java.lang.Object r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS14S1100100_12.invoke$1(kotlin.jvm.internal.ALambdaS14S1100100_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1100100_12(String str, long j, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1100100_12(String str, long j, BridgeCallback bridgeCallback, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = bridgeCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1100100_12(UploadCompressImageHelper uploadCompressImageHelper, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = uploadCompressImageHelper;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1100100_12(Context context, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.j2 = j;
        this.s0 = str;
    }
}
