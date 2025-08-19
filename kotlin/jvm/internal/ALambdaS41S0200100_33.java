package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS41S0200100_33 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS41S0200100_33 r13, java.lang.Object r14) {
        /*
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            r12 = 0
            r7 = 0
            r3 = 1
            if (r14 == 0) goto L6f
            int r11 = r14.getHeight()
            r10 = 0
            r9 = 0
            r8 = 0
            r6 = 0
            r5 = 0
        L10:
            if (r10 >= r11) goto L34
            int r4 = r14.getWidth()
            r2 = 0
        L17:
            if (r2 >= r4) goto L31
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(r14, r2, r10)
            int r8 = r8 + 1
            int r0 = android.graphics.Color.red(r1)
            int r9 = r9 + r0
            int r0 = android.graphics.Color.green(r1)
            int r6 = r6 + r0
            int r0 = android.graphics.Color.blue(r1)
            int r5 = r5 + r0
            int r2 = r2 + 1
            goto L17
        L31:
            int r10 = r10 + 1
            goto L10
        L34:
            int r9 = r9 / r8
            int r6 = r6 / r8
            int r5 = r5 / r8
            int r0 = android.graphics.Color.rgb(r9, r6, r5)
            int r2 = android.graphics.Color.red(r0)
            int r1 = android.graphics.Color.green(r0)
            int r0 = android.graphics.Color.blue(r0)
            float[] r5 = com.bytedance.ies.ugc.aha.util.ColorUtils.RGBtoHSB(r2, r1, r0, r7)
            r0 = r5[r3]
            r1 = 1050253722(0x3e99999a, float:0.3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L56
            r5[r3] = r1
        L56:
            r4 = 2
            r2 = r5[r4]
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc1
            r5[r4] = r1
        L5f:
            r2 = r5[r12]
            r1 = r5[r3]
            r0 = r5[r4]
            int r0 = com.bytedance.ies.ugc.aha.util.ColorUtils.HSBtoRGB(r2, r1, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            if (r6 != 0) goto L7b
        L6f:
            r1 = 91
            r0 = 255(0xff, float:3.57E-43)
            int r0 = android.graphics.Color.argb(r1, r0, r0, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L7b:
            java.lang.Object[] r2 = new java.lang.Object[r3]
            int r1 = r6.intValue()
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2[r12] = r0
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r0 = "#%06X"
            java.lang.String r2 = java.lang.String.format(r0, r1)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.ugc.aweme.creative.ChapterBarColorModel r5 = new com.ss.ugc.aweme.creative.ChapterBarColorModel
            long r0 = r13.j2
            r5.<init>(r0, r2)
            java.lang.Object r4 = r13.l0
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.ALambdaS32S0000100_33 r3 = new kotlin.jvm.internal.ALambdaS32S0000100_33
            long r1 = r13.j2
            r0 = 1
            r3.<init>(r1, r0)
            kotlin.collections.CollectionsKt.removeAll(r4, r3)
            java.lang.Object r0 = r13.l0
            java.util.List r0 = (java.util.List) r0
            r0.add(r5)
            java.lang.Object r0 = r13.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc1:
            r1 = 1036831949(0x3dcccccd, float:0.1)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L5f
            r5[r4] = r1
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS41S0200100_33.invoke$1(kotlin.jvm.internal.ALambdaS41S0200100_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS41S0200100_33 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS41S0200100_33.invoke$0(kotlin.jvm.internal.ALambdaS41S0200100_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS41S0200100_33) (LINE:67239939) kotlin.jvm.internal.ALambdaS41S0200100_33.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS41S0200100_33) (LINE:67239941) kotlin.jvm.internal.ALambdaS41S0200100_33.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS41S0200100_33, kotlin.jvm.internal.Lambda] */
    public ALambdaS41S0200100_33(long j, long j2, List<ChapterBarColorModel> list, Function1<? super Integer, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = list;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0200100_33(MediaMixViewHolder mediaMixViewHolder, MixStruct mixStruct, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaMixViewHolder;
        this.l0 = mixStruct;
        this.j2 = j;
    }
}
