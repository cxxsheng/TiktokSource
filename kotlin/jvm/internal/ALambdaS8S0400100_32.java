package kotlin.jvm.internal;

import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C1595420rVh;
import X.C1615950s2o;
import X.C1615970s2q;
import X.C1644150smI;
import X.C267290ASu;
import X.InterfaceC1595400rVf;
import X.InterfaceC1607800rpf;
import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.browser.jsbridge.base.GetMessageBoardDataResultModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.interact.RefreshVSMessageBoardDataEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public class ALambdaS8S0400100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0400100_32 aLambdaS8S0400100_32, Object obj) {
        C1615950s2o c1615950s2o = (C1615950s2o) aLambdaS8S0400100_32.l3;
        GetMessageBoardDataResultModel getMessageBoardDataResultModel = (GetMessageBoardDataResultModel) aLambdaS8S0400100_32.l2;
        InterfaceC1607800rpf interfaceC1607800rpf = (InterfaceC1607800rpf) aLambdaS8S0400100_32.l0;
        List<String> list = c1615950s2o.a;
        ((C1615970s2q) aLambdaS8S0400100_32.l1).getClass();
        C1615950s2o.LJIIIIZZ(getMessageBoardDataResultModel, interfaceC1607800rpf, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0400100_32 aLambdaS8S0400100_32, Object obj) {
        ((FastGiftViewV3) aLambdaS8S0400100_32.l3).LJ((IImageModel) ((Ref.ObjectRef) aLambdaS8S0400100_32.l1).element, (IGift) aLambdaS8S0400100_32.l0, aLambdaS8S0400100_32.j4, (Bitmap) obj, (C1644150smI) aLambdaS8S0400100_32.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0400100_32 aLambdaS8S0400100_32, Object obj) {
        C1615950s2o c1615950s2o = (C1615950s2o) aLambdaS8S0400100_32.l3;
        GetMessageBoardDataResultModel getMessageBoardDataResultModel = (GetMessageBoardDataResultModel) aLambdaS8S0400100_32.l2;
        InterfaceC1607800rpf interfaceC1607800rpf = (InterfaceC1607800rpf) aLambdaS8S0400100_32.l0;
        List<String> list = c1615950s2o.a;
        ((C1615970s2q) aLambdaS8S0400100_32.l1).getClass();
        C1615950s2o.LJIIIIZZ(getMessageBoardDataResultModel, interfaceC1607800rpf, list);
        RxBus.LIZJ().LIZ(new RefreshVSMessageBoardDataEvent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0400100_32 aLambdaS8S0400100_32, Object obj) {
        C1615950s2o c1615950s2o = (C1615950s2o) aLambdaS8S0400100_32.l3;
        GetMessageBoardDataResultModel getMessageBoardDataResultModel = (GetMessageBoardDataResultModel) aLambdaS8S0400100_32.l2;
        InterfaceC1607800rpf interfaceC1607800rpf = (InterfaceC1607800rpf) aLambdaS8S0400100_32.l0;
        List<String> list = c1615950s2o.a;
        ((C1615970s2q) aLambdaS8S0400100_32.l1).getClass();
        C1615950s2o.LJIIIIZZ(getMessageBoardDataResultModel, interfaceC1607800rpf, list);
        RxBus.LIZJ().LIZ(new RefreshVSMessageBoardDataEvent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S0400100_32 aLambdaS8S0400100_32, Object obj) {
        String strLIZ;
        C1595290rVU c1595290rVU = (C1595290rVU) obj;
        String str = c1595290rVU.LIZJ;
        if (c1595290rVU.LIZ) {
            HighlightItem highlightItem = c1595290rVU.LIZIZ;
            if (highlightItem != null) {
                strLIZ = ((InterfaceC1595400rVf) aLambdaS8S0400100_32.l2).LIZ(highlightItem);
            } else {
                strLIZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pin request success. pinTyp=");
            sb.append((PinType) aLambdaS8S0400100_32.l1);
            sb.append(" uniqueKey=");
            sb.append(strLIZ);
            sb.append(" logId=");
            sb.append(str);
            C267290ASu.LIZ(StringBuilderCache.release(sb));
            if (c1595290rVU.LIZLLL && highlightItem != null) {
                ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJIJ((InterfaceC1595400rVf) aLambdaS8S0400100_32.l2, highlightItem);
                ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJIILL().LJII((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3);
            }
            C1595150rVG pinEvent = (C1595150rVG) aLambdaS8S0400100_32.l0;
            long j = aLambdaS8S0400100_32.j4;
            String str2 = c1595290rVU.LIZJ;
            Room roomLJIL = ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJIL();
            Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
            C1595420rVh.LIZIZ("request_pin", pinEvent.LIZ, j, str2, roomLJIL, String.valueOf(pinEvent.LIZJ));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pin request failed. pinType=");
            sb2.append((PinType) aLambdaS8S0400100_32.l1);
            sb2.append(" logId=");
            sb2.append(str);
            C267290ASu.LIZ(StringBuilderCache.release(sb2));
            String str3 = c1595290rVU.LJ;
            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                ToastUtil.centerToast(str3);
            }
            C1595150rVG pinEvent2 = (C1595150rVG) aLambdaS8S0400100_32.l0;
            long j2 = aLambdaS8S0400100_32.j4;
            Room roomLJIL2 = ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJIL();
            Intrinsics.checkNotNullParameter(pinEvent2, "pinEvent");
            C1595420rVh.LIZ("request_pin", pinEvent2.LIZ, null, j2, str, roomLJIL2, String.valueOf(pinEvent2.LIZJ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S0400100_32 aLambdaS8S0400100_32, Object obj) {
        C1595300rVV c1595300rVV = (C1595300rVV) obj;
        String str = c1595300rVV.LIZIZ;
        if (c1595300rVV.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unpin success. pinType=");
            sb.append((PinType) aLambdaS8S0400100_32.l2);
            sb.append(" logId=");
            sb.append(str);
            C267290ASu.LIZ(StringBuilderCache.release(sb));
            ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJJI((HighlightItem) aLambdaS8S0400100_32.l1, "deleted");
            C1595140rVF event = (C1595140rVF) aLambdaS8S0400100_32.l0;
            long j = aLambdaS8S0400100_32.j4;
            Room roomLJIL = ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJIL();
            Intrinsics.checkNotNullParameter(event, "event");
            C1595420rVh.LIZIZ("request_unpin", event.LIZ, j, str, roomLJIL, String.valueOf(event.LIZJ));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unpin failed. pinType=");
            sb2.append((PinType) aLambdaS8S0400100_32.l2);
            sb2.append(" logId=");
            sb2.append(str);
            C267290ASu.LIZ(StringBuilderCache.release(sb2));
            String str2 = c1595300rVV.LIZJ;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                ToastUtil.centerToast(str2);
            }
            C1595420rVh.LIZJ((C1595140rVF) aLambdaS8S0400100_32.l0, null, aLambdaS8S0400100_32.j4, str, ((PinContainerHighlightProcessor) aLambdaS8S0400100_32.l3).LJIL());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS8S0400100_32) (LINE:100859915) kotlin.jvm.internal.ALambdaS8S0400100_32.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS8S0400100_32(FastGiftViewV3 fastGiftViewV3, FastGiftViewV3 fastGiftViewV32, Ref.ObjectRef<IImageModel> objectRef, IGift iGift, long j, C1644150smI c1644150smI) {
        Object obj;
        super(1);
        this.$t = c1644150smI;
        this.l3 = fastGiftViewV3;
        this.l1 = fastGiftViewV32;
        this.l0 = objectRef;
        this.j4 = iGift;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0400100_32(C1615950s2o c1615950s2o, GetMessageBoardDataResultModel getMessageBoardDataResultModel, InterfaceC1607800rpf interfaceC1607800rpf, long j, C1615970s2q c1615970s2q, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1615950s2o;
        this.l2 = getMessageBoardDataResultModel;
        this.l0 = interfaceC1607800rpf;
        this.j4 = j;
        this.l1 = c1615970s2q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS8S0400100_32) (LINE:100990976) kotlin.jvm.internal.ALambdaS8S0400100_32.$t int, block:B:2:0x0000 */
    public ALambdaS8S0400100_32(InterfaceC1595400rVf interfaceC1595400rVf, InterfaceC1595400rVf interfaceC1595400rVf2, PinType pinType, PinContainerHighlightProcessor pinContainerHighlightProcessor, C1595150rVG<?> c1595150rVG, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = interfaceC1595400rVf;
        this.l1 = interfaceC1595400rVf2;
        this.l3 = pinType;
        this.l0 = pinContainerHighlightProcessor;
        this.j4 = c1595150rVG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS8S0400100_32) (LINE:101056512) kotlin.jvm.internal.ALambdaS8S0400100_32.$t int, block:B:2:0x0000 */
    public ALambdaS8S0400100_32(PinType pinType, PinType pinType2, PinContainerHighlightProcessor pinContainerHighlightProcessor, HighlightItem highlightItem, C1595140rVF<?> c1595140rVF, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = pinType;
        this.l3 = pinType2;
        this.l1 = pinContainerHighlightProcessor;
        this.l0 = highlightItem;
        this.j4 = c1595140rVF;
    }
}
