package kotlin.jvm.internal;

import X.C039G;
import X.C0O4I;
import X.C587130Mtg;
import X.C624970OWm;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS22S0410000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0410000_14 aLambdaS22S0410000_14) {
        C0O4I c0o4i = (C0O4I) aLambdaS22S0410000_14.l1;
        c0o4i.LIZIZ.run(c0o4i.LIZ.LIZIZ, aLambdaS22S0410000_14.l3, (Bundle) aLambdaS22S0410000_14.l0, (C039G) aLambdaS22S0410000_14.l2, aLambdaS22S0410000_14.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0410000_14 aLambdaS22S0410000_14) {
        PromotionJumpDispatcher promotionJumpDispatcher = (PromotionJumpDispatcher) aLambdaS22S0410000_14.l3;
        Context context = (Context) aLambdaS22S0410000_14.l2;
        boolean z = aLambdaS22S0410000_14.z4;
        InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS22S0410000_14.l1;
        ALambdaS590S0200000_14 aLambdaS590S0200000_14 = new ALambdaS590S0200000_14(interfaceC623520OQx, (InterfaceC623520OQx) aLambdaS22S0410000_14.l0, (Function1<? super Boolean, Unit>) 2);
        promotionJumpDispatcher.getClass();
        if (z) {
            if (interfaceC623520OQx != null) {
                interfaceC623520OQx.LIZIZ("check_law_hint", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("need_law_hint", "true")), null, null);
            }
            C624970OWm.LIZIZ().checkLawHint(context, 10L, aLambdaS590S0200000_14);
        } else {
            if (interfaceC623520OQx != null) {
                interfaceC623520OQx.LIZIZ("check_law_hint", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("need_law_hint", "false")), null, null);
            }
            aLambdaS590S0200000_14.invoke(Boolean.TRUE, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS22S0410000_14 r8) throws java.lang.Throwable {
        /*
            java.lang.Object r1 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r1 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r1
            boolean r0 = r1.LJJJJI
            r7 = 1
            if (r0 != 0) goto L9b
            X.0Ms2 r0 = r1.LIZIZ
            boolean r0 = r0.bO()
            if (r0 != 0) goto L9b
            java.lang.Object r0 = r8.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2f
        L23:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0MuQ r1 = X.C587590MuQ.LIZIZ
            java.lang.String r0 = "gul data abandoned, not refresh gul"
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r1, r0)
        L2c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            boolean r0 = r8.z4
            if (r0 == 0) goto L55
            java.lang.Object r0 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r0
            com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh r0 = r0.LJIIL()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r0
            com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh r0 = r0.LJIIL()
            if (r0 == 0) goto L91
            java.lang.Object r2 = r0.LIZJ
            monitor-enter(r2)
            java.lang.String r1 = r0.LJ     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = "running"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> La6
            monitor-exit(r2)
            if (r0 != r7) goto L91
        L55:
            java.lang.Object r0 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r0
            com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch r0 = r0.LJIIJJI()
            if (r0 == 0) goto L62
            r0.LIZ()
        L62:
            java.lang.Object r0 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r0
            r0.LJIL()
            java.lang.Object r6 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r6 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r6
            com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper r5 = r6.LJJJJLL
            com.bytedance.android.ec.hybrid.list.ECHybridListEngine r4 = r6.LJJIL
            java.lang.Object r3 = r8.l1
            X.0Mtg r3 = (X.C587130Mtg) r3
            kotlin.jvm.internal.ALambdaS539S0200000_14 r2 = new kotlin.jvm.internal.ALambdaS539S0200000_14
            java.lang.Object r1 = r8.l2
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0 = 47
            r2.<init>(r6, r1, r0)
            r5.LJJ(r4, r3, r7, r2)
            java.lang.Object r0 = r8.l3
            com.bytedance.android.shopping.mall.feed.ECMallFeed r0 = (com.bytedance.android.shopping.mall.feed.ECMallFeed) r0
            com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh r0 = r0.LJIIL()
            if (r0 == 0) goto L2c
            r0.LIZJ()
            goto L2c
        L91:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0MuQ r1 = X.C587590MuQ.LIZIZ
            java.lang.String r0 = "refresh check error by gul refresh handle "
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r1, r0)
            goto L2c
        L9b:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0MuQ r1 = X.C587590MuQ.LIZIZ
            java.lang.String r0 = "has refresh or loadMore, can not refresh"
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r1, r0)
            goto L23
        La6:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS22S0410000_14.invoke$1(kotlin.jvm.internal.ALambdaS22S0410000_14):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0410000_14(PromotionJumpDispatcher promotionJumpDispatcher, PromotionJumpDispatcher promotionJumpDispatcher2, Context context, boolean z, InterfaceC623520OQx interfaceC623520OQx, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = promotionJumpDispatcher;
        this.l2 = promotionJumpDispatcher2;
        this.z4 = context;
        this.l1 = z;
        this.l0 = interfaceC623520OQx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0410000_14(ECMallFeed eCMallFeed, ECMallFeed eCMallFeed2, Function0<Boolean> function0, boolean z, C587130Mtg c587130Mtg, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l3 = eCMallFeed;
        this.l0 = eCMallFeed2;
        this.z4 = function0;
        this.l1 = z;
        this.l2 = c587130Mtg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0410000_14(C0O4I c0o4i, C0O4I<T> c0o4i2, T t2, Bundle bundle, C039G c039g, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = c0o4i;
        this.l3 = c0o4i2;
        this.l0 = t2;
        this.l2 = bundle;
        this.z4 = c039g;
    }
}
