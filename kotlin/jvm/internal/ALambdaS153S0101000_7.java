package kotlin.jvm.internal;

import X.AbstractC321350Cby;
import X.C0CWR;
import X.C334710CxW;
import X.InterfaceC321340Cbx;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponVH;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS153S0101000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS153S0101000_7 aLambdaS153S0101000_7) {
        AnchorV4LogisticsAndCouponVH anchorV4LogisticsAndCouponVH = (AnchorV4LogisticsAndCouponVH) aLambdaS153S0101000_7.l0;
        anchorV4LogisticsAndCouponVH.e.notifyItemChanged(aLambdaS153S0101000_7.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS153S0101000_7 aLambdaS153S0101000_7) {
        Map<String, String> map = C334710CxW.LIZJ;
        Window window = (Window) aLambdaS153S0101000_7.l0;
        int i = aLambdaS153S0101000_7.i1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        UIUtils.LIZ(window, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS153S0101000_7 aLambdaS153S0101000_7) {
        int iIntValue;
        InterfaceC321340Cbx interfaceC321340Cbx;
        Integer defaultIndex;
        InterfaceC321340Cbx interfaceC321340Cbx2 = ((AbstractC321350Cby) aLambdaS153S0101000_7.l0).c;
        if (interfaceC321340Cbx2 != null && (defaultIndex = interfaceC321340Cbx2.getDefaultIndex()) != null) {
            iIntValue = defaultIndex.intValue();
        } else {
            iIntValue = 0;
        }
        if (aLambdaS153S0101000_7.i1 == iIntValue && (interfaceC321340Cbx = ((AbstractC321350Cby) aLambdaS153S0101000_7.l0).c) != null) {
            interfaceC321340Cbx.LJIIZILJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS153S0101000_7 aLambdaS153S0101000_7) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session_id: ");
        sb.append(((CartTwoRevNestedScrollView) aLambdaS153S0101000_7.l0).getSessionId());
        sb.append(", is_scrolling: ");
        if (aLambdaS153S0101000_7.i1 == 0) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[EDGE_INSN: B:40:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:20:0x004c->B:42:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS153S0101000_7 r7) {
        /*
            java.lang.Object r0 = r7.l0
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView r0 = (com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView) r0
            X.0Cqb r0 = r0.b
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO r0 = r0.rS()
            r3 = 0
            if (r0 == 0) goto L73
            java.util.List r1 = r0.getCells()
            if (r1 == 0) goto L73
            int r0 = r7.i1
            java.lang.Object r6 = r1.get(r0)
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel r6 = (com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel) r6
            if (r6 == 0) goto L73
            java.lang.Object r5 = r7.l0
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView r5 = (com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView) r5
            com.bytedance.android.ecom.arch.slice.action.IAction r0 = r6.getClickAction()
            r2 = 0
            if (r0 == 0) goto L92
            java.lang.String r1 = r0.getType()
        L2c:
            java.lang.String r0 = "Group"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r4 = "HeadPreview"
            if (r0 == 0) goto L81
            com.bytedance.android.ecom.arch.slice.action.IAction r1 = r6.getClickAction()
            boolean r0 = r1 instanceof com.bytedance.android.ecom.arch.slice.action.SlcCommonAction
            if (r0 == 0) goto L65
            com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r1 = (com.bytedance.android.ecom.arch.slice.action.SlcCommonAction) r1
            if (r1 == 0) goto L65
            java.util.List r0 = r1.getActions()
            if (r0 == 0) goto L65
            java.util.Iterator r2 = r0.iterator()
        L4c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.ecom.arch.slice.action.IAction r0 = (com.bytedance.android.ecom.arch.slice.action.IAction) r0
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L4c
            if (r1 != 0) goto L73
        L65:
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r5.h
            if (r0 == 0) goto L6c
            r0.LJJII(r3)
        L6c:
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r0 = r5.h
            if (r0 == 0) goto L73
            r0.LJIJI()
        L73:
            java.lang.Object r0 = r7.l0
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView r0 = (com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView) r0
            X.0Cqb r1 = r0.b
            int r0 = r7.i1
            r1.tg(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L81:
            com.bytedance.android.ecom.arch.slice.action.IAction r0 = r6.getClickAction()
            if (r0 == 0) goto L8b
            java.lang.String r2 = r0.getType()
        L8b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r0 != 0) goto L73
            goto L65
        L92:
            r1 = r2
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS153S0101000_7.invoke$2(kotlin.jvm.internal.ALambdaS153S0101000_7):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0101000_7(HeadVideoView headVideoView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = headVideoView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0101000_7(CartTwoRevNestedScrollView cartTwoRevNestedScrollView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = cartTwoRevNestedScrollView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0101000_7(Window window, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = window;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0101000_7(AnchorV4LogisticsAndCouponVH anchorV4LogisticsAndCouponVH, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = anchorV4LogisticsAndCouponVH;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S0101000_7(AbstractC321350Cby abstractC321350Cby, AbstractC321350Cby<C0CWR> abstractC321350Cby2, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC321350Cby;
        this.i1 = abstractC321350Cby2;
    }
}
