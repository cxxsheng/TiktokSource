package kotlin.jvm.internal;

import X.C0OP6;
import X.C0OS9;
import X.C0OV6;
import X.InterfaceC2346711Gmo;
import X.InterfaceC623520OQx;
import android.content.Context;
import com.bytedance.android.ec.model.response.action.ECBizParamsAddCart;
import com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.Request;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public class ALambdaS11S0501000_14 extends Lambda implements Function2 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS11S0501000_14 r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            r10 = r20
            r9 = r19
            java.lang.String r9 = (java.lang.String) r9
            java.util.Map r10 = (java.util.Map) r10
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r6 = r18
            java.lang.Object r0 = r6.l2
            com.bytedance.android.livesdk.livecommerce.model.Request r0 = (com.bytedance.android.livesdk.livecommerce.model.Request) r0
            com.bytedance.android.livesdk.livecommerce.model.ECV2DelayParam r4 = r0.delayParam
            if (r4 == 0) goto L63
            int r0 = r4.delayStrategy
            if (r0 != 0) goto L63
        L20:
            r0 = 0
            r2 = 0
        L24:
            java.lang.Object r4 = r6.l4
            com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler r4 = (com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler) r4
            X.0bVR r15 = r4.LIZ
            java.lang.Object r4 = r6.l1
            com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage r4 = (com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage) r4
            long r4 = r4.b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler$refreshProductByMessage$1$1$1 r7 = new com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler$refreshProductByMessage$1$1$1
            java.lang.Object r8 = r6.l4
            com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler r8 = (com.bytedance.android.livesdk.livecommerce.messagev2.handler.ProductRefreshMessageHandler) r8
            java.lang.Object r11 = r6.l1
            com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage r11 = (com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage) r11
            java.lang.Object r12 = r6.l3
            X.0OV6 r12 = (X.C0OV6) r12
            java.lang.Object r13 = r6.l0
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            int r14 = r6.i5
            r7.<init>()
            r15.getClass()
            r19 = 1
            java.lang.String r5 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            long r17 = X.C980220bVR.LIZIZ(r0, r2)
            r20 = r7
            r16 = r4
            r15.LIZLLL(r16, r17, r19, r20)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L63:
            r0 = 0
            r2 = 0
            if (r0 != 0) goto L20
            if (r4 == 0) goto L6f
            long r0 = r4.minDelayMs
            long r2 = r4.maxDelayMs
            goto L24
        L6f:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS11S0501000_14.invoke$1(kotlin.jvm.internal.ALambdaS11S0501000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS11S0501000_14 r39, java.lang.Object r40, java.lang.Object r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS11S0501000_14.invoke$0(kotlin.jvm.internal.ALambdaS11S0501000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S0501000_14(Request request, Request request2, ProductRefreshMessageHandler productRefreshMessageHandler, ProductRefreshMessage productRefreshMessage, C0OV6 c0ov6, Function2<? super C0OP6, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$t = i;
        this.l2 = request;
        this.l4 = request2;
        this.l1 = productRefreshMessageHandler;
        this.l3 = productRefreshMessage;
        this.l0 = c0ov6;
        this.i5 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0501000_14(ECBizParamsAddCart eCBizParamsAddCart, Context context, int i, C0OS9 c0os9, InterfaceC2346711Gmo interfaceC2346711Gmo, InterfaceC623520OQx interfaceC623520OQx, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = eCBizParamsAddCart;
        this.l1 = context;
        this.i5 = i;
        this.l4 = c0os9;
        this.l0 = interfaceC2346711Gmo;
        this.l3 = interfaceC623520OQx;
    }
}
