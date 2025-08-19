package com.ss.android.ugc.aweme.feed.adapter.load;

import X.AbstractC20345214cR;
import X.C20346814ch;
import X.InterfaceC20345714cW;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class QuickViewLoader extends AbstractC20345214cR {
    public final C20346814ch LIZIZ;
    public final C20346814ch LIZJ;
    public final C20346814ch LIZLLL;
    public final C20346814ch LJ;
    public final C20346814ch LJFF;

    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
    public final InterfaceC20345714cW scheduler() {
        return new InterfaceC20345714cW() { // from class: X.14cK
            @Override // X.InterfaceC20345714cW
            public final void LIZ(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                LegoExecutor.INSTANCE.getUIResource().post(runnable);
            }
        };
    }

    /* loaded from: classes13.dex */
    public static final class OtherModuleLayoutGetter {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(512));
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(515));
        public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(516));
        public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

        public static int LIZ() {
            return ((Number) LIZ.getValue()).intValue();
        }
    }

    public QuickViewLoader(int i) {
        super(i);
        this.LIZIZ = new C20346814ch(new int[0], 1);
        this.LIZJ = new C20346814ch(new int[]{R.layout.__res_0x7f0d08d8, R.layout.__res_0x7f0d0901, R.layout.__res_0x7f0d08f8, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d090c, R.layout.__res_0x7f0d08fa, OtherModuleLayoutGetter.LIZ(), R.layout.__res_0x7f0d08fe, R.layout.__res_0x7f0d089e, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d08bb, R.layout.__res_0x7f0d081d, R.layout.__res_0x7f0d09e7, R.layout.__res_0x7f0d09d1}, 2);
        this.LIZLLL = new C20346814ch(new int[]{R.layout.__res_0x7f0d08d8, R.layout.__res_0x7f0d0901, R.layout.__res_0x7f0d08f8, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d090c, R.layout.__res_0x7f0d08fa, OtherModuleLayoutGetter.LIZ(), R.layout.__res_0x7f0d08fe, R.layout.__res_0x7f0d089e, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d08bb, R.layout.__res_0x7f0d09e7, R.layout.__res_0x7f0d09d1, R.layout.__res_0x7f0d0893, R.layout.__res_0x7f0d07c2}, 2);
        this.LJ = new C20346814ch(new int[]{R.layout.__res_0x7f0d08d8, R.layout.__res_0x7f0d0901, R.layout.__res_0x7f0d08f8, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d090c, R.layout.__res_0x7f0d08fa, OtherModuleLayoutGetter.LIZ(), R.layout.__res_0x7f0d08fe, R.layout.__res_0x7f0d089e, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d08bb, R.layout.__res_0x7f0d09e7, R.layout.__res_0x7f0d09d1, R.layout.__res_0x7f0d0893, ((Number) OtherModuleLayoutGetter.LIZLLL.getValue()).intValue(), ((Number) OtherModuleLayoutGetter.LJ.getValue()).intValue()}, 2);
        this.LJFF = new C20346814ch(new int[]{R.layout.__res_0x7f0d08d8, R.layout.__res_0x7f0d0901, R.layout.__res_0x7f0d08f8, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d090c, R.layout.__res_0x7f0d08fa, OtherModuleLayoutGetter.LIZ(), R.layout.__res_0x7f0d08fe, R.layout.__res_0x7f0d089e, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d08bb, R.layout.__res_0x7f0d09e7, R.layout.__res_0x7f0d0893, ((Number) OtherModuleLayoutGetter.LIZIZ.getValue()).intValue(), ((Number) OtherModuleLayoutGetter.LIZJ.getValue()).intValue()}, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    @Override // X.InterfaceC20345914cY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C20345814cX r12, X.InterfaceC20346414cd r13) {
        /*
            r11 = this;
            X.14cL r13 = (X.InterfaceC20344614cL) r13
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r1 = r11.LIZ
            if (r1 == 0) goto L9c
            r0 = 3
            if (r1 == r0) goto L99
            r0 = 14
            if (r1 == r0) goto L96
            r0 = 20
            if (r1 == r0) goto L93
            r0 = 81
            if (r1 == r0) goto L99
            X.14ch r0 = r11.LIZIZ
        L21:
            X.14cg r7 = new X.14cg
            r7.<init>(r0, r13)
            X.14cL r0 = r7.LIZIZ
            android.content.Context r1 = r0.getViewContext()
            if (r1 == 0) goto L91
            boolean r0 = r1 instanceof X.C0QLV
            if (r0 == 0) goto L91
            X.0QLV r1 = (X.C0QLV) r1
            X.0cU2 r6 = r1.getInflater()
            if (r6 == 0) goto L91
            boolean r0 = r6 instanceof X.AbstractC673860QOn
            if (r0 == 0) goto L91
            X.0QOn r6 = (X.AbstractC673860QOn) r6
        L40:
            X.14ch r0 = r7.LIZ
            int[] r5 = r0.LIZ
            int r4 = r5.length
            r3 = 0
        L46:
            if (r3 >= r4) goto La2
            r9 = r5[r3]
            if (r6 == 0) goto L8e
            r10 = r6
            X.0giH r10 = (X.C1180380giH) r10
            boolean r0 = r10.hasView(r9)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C098S.LIZ(r0)
            if (r0 == 0) goto L76
            int r1 = r10.LJI(r9)
            X.14ch r0 = r7.LIZ
            int r0 = r0.LIZIZ
            if (r1 >= r0) goto L76
            X.0QOm r8 = r6.LJ()
            r0 = 1
            r8.LIZ(r9, r0)
            X.0QOn r2 = r8.LIZIZ
            r0 = 0
            r2.LIZLLL(r8, r0)
        L76:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.LinkedList<android.view.View>> r1 = r10.b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Object r1 = r1.get(r0)
            java.util.LinkedList r1 = (java.util.LinkedList) r1
            if (r1 == 0) goto L89
            monitor-enter(r1)
            r1.size()     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r1)
        L89:
            X.14ch r0 = r7.LIZ
            r0.getClass()
        L8e:
            int r3 = r3 + 1
            goto L46
        L91:
            r6 = 0
            goto L40
        L93:
            X.14ch r0 = r11.LJ
            goto L21
        L96:
            X.14ch r0 = r11.LJFF
            goto L21
        L99:
            X.14ch r0 = r11.LIZLLL
            goto L21
        L9c:
            X.14ch r0 = r11.LIZJ
            goto L21
        L9f:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        La2:
            r12.LIZ(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.load.QuickViewLoader.LIZ(X.14cX, X.14cd):void");
    }
}
