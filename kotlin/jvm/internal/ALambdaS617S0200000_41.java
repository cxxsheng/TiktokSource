package kotlin.jvm.internal;

import X.InterfaceC534120KqN;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public class ALambdaS617S0200000_41 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS617S0200000_41(StrangerListTabModeFragment strangerListTabModeFragment, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = strangerListTabModeFragment;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS617S0200000_41(MessageModelImpl messageModelImpl, InterfaceC534120KqN interfaceC534120KqN, int i) {
        super(2);
        this.$t = i;
        this.l1 = messageModelImpl;
        this.l0 = interfaceC534120KqN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS617S0200000_41 aLambdaS617S0200000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS617S0200000_41.l1;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.registerCallbackOnPush(messageModelImpl.LIZIZ, zBooleanValue);
        }
        ((MessageModelImpl) aLambdaS617S0200000_41.l1).LJIJI((InterfaceC534120KqN) aLambdaS617S0200000_41.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS617S0200000_41 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            android.view.View r6 = (android.view.View) r6
            androidx.fragment.app.DialogFragment r7 = (androidx.fragment.app.DialogFragment) r7
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment r2 = (com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment) r2
            r2.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.stranger.ImAbStrangerGrabageOpt.LIZ()
            r4 = 0
            r3 = 0
            if (r0 != 0) goto L5a
            X.14uK r0 = r2.n
            if (r0 != 0) goto L27
            java.lang.String r0 = "pureStrangerModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L27:
            java.util.HashSet r0 = r0.cl1()
            int r0 = r0.size()
            if (r0 != 0) goto L5a
            X.14uL r0 = r2.p
            if (r0 == 0) goto L3f
            java.util.HashSet r0 = r0.cl1()
            int r0 = r0.size()
            if (r0 != 0) goto L5a
        L3f:
            androidx.fragment.app.FragmentActivity r1 = r2.getActivity()
            if (r1 == 0) goto L4b
            r0 = 2131838284(0x7f11454c, float:1.9309787E38)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
        L4b:
            java.lang.Object r1 = r5.l0
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 1
            r1.element = r0
            java.lang.String r0 = "confirm"
            X.C1727090uw4.LIZIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5a:
            java.lang.String r1 = r2.c
            java.lang.String r0 = "markAllRead start"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.stranger.ImAbStrangerGrabageOpt.LIZ()
            if (r0 != 0) goto L7c
            com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar r1 = r2.f
            if (r1 != 0) goto L71
            java.lang.String r0 = "titleBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r3
        L71:
            kotlin.Lazy r0 = r2.w
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r1.setRightText(r0)
        L7c:
            android.widget.ImageView r0 = r2.j
            if (r0 != 0) goto Lb1
            java.lang.String r0 = "loadingView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L85:
            r3.setVisibility(r4)
            X.0yOw r4 = X.InterfaceC1860300yOv.e4
            kotlin.jvm.internal.ALambdaS925S0100000_41 r3 = new kotlin.jvm.internal.ALambdaS925S0100000_41
            r0 = 55
            r3.<init>(r2, r0)
            kotlin.jvm.internal.ALambdaS925S0100000_41 r1 = new kotlin.jvm.internal.ALambdaS925S0100000_41
            r0 = 56
            r1.<init>(r2, r0)
            X.0vPS r2 = new X.0vPS
            r2.<init>(r3, r1)
            boolean r1 = com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils.LIZIZ()
            r4.getClass()
            X.0Ei5 r0 = X.C1730040v0p.LIZ
            r0.getClass()
            X.0yXN r0 = X.C20433614qh.LJIJJ()
            r0.b(r1, r2)
            goto L4b
        Lb1:
            r3 = r0
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS617S0200000_41.invoke$1(kotlin.jvm.internal.ALambdaS617S0200000_41, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
