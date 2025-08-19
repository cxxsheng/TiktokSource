package kotlin.jvm.internal;

import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595420rVh;
import X.C267290ASu;
import X.C941030aUE;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public class ALambdaS21S0300100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0300100_32 aLambdaS21S0300100_32, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pin event failed. pinType=");
        sb.append((PinType) aLambdaS21S0300100_32.l1);
        C267290ASu.LIZIZ(StringBuilderCache.release(sb), th);
        ExceptionUtils.handleException(((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).getContext(), th);
        C1595150rVG pinEvent = (C1595150rVG) aLambdaS21S0300100_32.l0;
        long j = aLambdaS21S0300100_32.j3;
        Room roomLJIL = ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).LJIL();
        Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
        C1595420rVh.LIZ("request_pin", pinEvent.LIZ, th, j, null, roomLJIL, String.valueOf(pinEvent.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0300100_32 aLambdaS21S0300100_32, Object obj) {
        String str;
        C941030aUE c941030aUE = (C941030aUE) obj;
        String str2 = c941030aUE.logId;
        if (c941030aUE.statusCode == 0) {
            C267290ASu.LIZ("remove all success");
            C1595140rVF event = (C1595140rVF) aLambdaS21S0300100_32.l1;
            long j = aLambdaS21S0300100_32.j3;
            Room roomLJIL = ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).LJIL();
            Intrinsics.checkNotNullParameter(event, "event");
            C1595420rVh.LIZIZ("request_unpin", event.LIZ, j, str2, roomLJIL, String.valueOf(event.LIZJ));
            ArrayList arrayList = (ArrayList) aLambdaS21S0300100_32.l0;
            if (arrayList != null) {
                PinContainerHighlightProcessor pinContainerHighlightProcessor = (PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    HighlightItem highlightItem = (HighlightItem) it.next();
                    Intrinsics.checkNotNull(highlightItem);
                    pinContainerHighlightProcessor.LJJI(highlightItem, "deleted");
                }
            }
            ((LinkedHashMap) ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).j).clear();
            ((HashMap) ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).n).clear();
            ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).f6646m.clear();
            if (((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).i.isEmpty()) {
                ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).LJJII();
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove all failed, log_id: ");
            sb.append(c941030aUE.logId);
            C267290ASu.LIZ(StringBuilderCache.release(sb));
            RequestError requestError = c941030aUE.error;
            if (requestError != null && (str = requestError.prompts) != null && !StringsKt__StringsKt.isBlank(str)) {
                ToastUtil.centerToast(str);
            }
            C1595420rVh.LIZJ((C1595140rVF) aLambdaS21S0300100_32.l1, null, aLambdaS21S0300100_32.j3, str2, ((PinContainerHighlightProcessor) aLambdaS21S0300100_32.l2).LJIL());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS21S0300100_32) (LINE:84017152) kotlin.jvm.internal.ALambdaS21S0300100_32.$t int, block:B:2:0x0000 */
    public ALambdaS21S0300100_32(PinType pinType, PinType pinType2, PinContainerHighlightProcessor pinContainerHighlightProcessor, C1595150rVG<?> c1595150rVG, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = pinType;
        this.l2 = pinType2;
        this.l0 = pinContainerHighlightProcessor;
        this.j3 = c1595150rVG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS21S0300100_32) (LINE:84082695) kotlin.jvm.internal.ALambdaS21S0300100_32.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS21S0300100_32(C1595140rVF c1595140rVF, C1595140rVF<Object> c1595140rVF2, long j, PinContainerHighlightProcessor pinContainerHighlightProcessor, ArrayList<HighlightItem> arrayList) {
        Object obj;
        super(1);
        this.$t = arrayList;
        this.l1 = c1595140rVF;
        this.j3 = c1595140rVF2;
        this.l2 = obj;
        this.l0 = pinContainerHighlightProcessor;
    }
}
