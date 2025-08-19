package kotlin.jvm.internal;

import X.C1484260ocP;
import X.C1647530srk;
import X.InterfaceC1595350rVa;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.room.business.live_ad.RoomBusinessObserver;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS60S1300000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S1300000_32 aLambdaS60S1300000_32, Object obj) {
        ((C1647530srk) aLambdaS60S1300000_32.l3).LJJ((AbsPanel) aLambdaS60S1300000_32.l1, (IProp) aLambdaS60S1300000_32.l2, aLambdaS60S1300000_32.s0, false);
        ((C1647530srk) aLambdaS60S1300000_32.l3).e = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS60S1300000_32 r6, java.lang.Object r7) {
        /*
            com.bytedance.android.live.network.response.ExtraResponse r7 = (com.bytedance.android.live.network.response.ExtraResponse) r7
            r5 = 0
            if (r7 == 0) goto L32
            DATA r0 = r7.LIZJ
            X.0AL1 r0 = (X.C0AL1) r0
            if (r0 == 0) goto L32
            java.util.List<java.lang.Long> r0 = r0.LIZLLL
            if (r0 == 0) goto L32
            boolean r0 = r0.isEmpty()
            r4 = 1
            r0 = r0 ^ 1
            if (r0 != r4) goto L32
        L18:
            java.lang.Object r3 = r6.l3
            X.0srk r3 = (X.C1647530srk) r3
            java.lang.Object r2 = r6.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel r2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel) r2
            java.lang.Object r1 = r6.l2
            com.bytedance.android.livesdk.gift.model.IProp r1 = (com.bytedance.android.livesdk.gift.model.IProp) r1
            java.lang.String r0 = r6.s0
            r3.LJJ(r2, r1, r0, r4)
            java.lang.Object r0 = r6.l3
            X.0srk r0 = (X.C1647530srk) r0
            r0.e = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L32:
            r4 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS60S1300000_32.invoke$1(kotlin.jvm.internal.ALambdaS60S1300000_32, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S1300000_32 aLambdaS60S1300000_32, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        PinType pinType = (PinType) aLambdaS60S1300000_32.l3;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        sendEvent.put("change_type", aLambdaS60S1300000_32.s0);
        List list = (List) aLambdaS60S1300000_32.l1;
        HighlightItem highlightItem = (HighlightItem) aLambdaS60S1300000_32.l2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1595350rVa) it.next()).LIZLLL(highlightItem, sendEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S1300000_32 aLambdaS60S1300000_32, Object obj) {
        Throwable th = (Throwable) obj;
        String str = ((RoomBusinessObserver) aLambdaS60S1300000_32.l3).g;
        Function1 function1 = (Function1) aLambdaS60S1300000_32.l1;
        synchronized (str) {
            function1.invoke(null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS60S1300000_32.s0);
        sb.append(' ');
        sb.append((ImageModel) aLambdaS60S1300000_32.l2);
        sb.append(" fail, ");
        sb.append(th.getMessage());
        sb.append(", roomid ");
        sb.append(((RoomBusinessObserver) aLambdaS60S1300000_32.l3).e);
        C1484260ocP.LIZIZ("RoomBusinessObserver", StringBuilderCache.release(sb), false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S1300000_32(PinType pinType, PinType pinType2, String str, List<? extends InterfaceC1595350rVa> list, HighlightItem highlightItem) {
        super(1);
        this.$t = highlightItem;
        this.l3 = pinType;
        this.s0 = pinType2;
        this.l1 = str;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S1300000_32(RoomBusinessObserver roomBusinessObserver, RoomBusinessObserver roomBusinessObserver2, String str, ImageModel imageModel, Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = roomBusinessObserver;
        this.s0 = roomBusinessObserver2;
        this.l2 = str;
        this.l1 = imageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S1300000_32(C1647530srk c1647530srk, C1647530srk c1647530srk2, AbsPanel<?> absPanel, IProp iProp, String str) {
        super(1);
        this.$t = str;
        this.l3 = c1647530srk;
        this.l1 = c1647530srk2;
        this.l2 = absPanel;
        this.s0 = iProp;
    }
}
