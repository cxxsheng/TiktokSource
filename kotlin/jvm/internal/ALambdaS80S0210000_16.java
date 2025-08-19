package kotlin.jvm.internal;

import X.C704680Rdn;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS80S0210000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S0210000_16 aLambdaS80S0210000_16) {
        ALambdaS592S0200000_16 aLambdaS592S0200000_16;
        if (aLambdaS80S0210000_16.z2) {
            aLambdaS592S0200000_16 = new ALambdaS592S0200000_16((Function0) aLambdaS80S0210000_16.l1, (Function0<? extends PreviewRatio>) aLambdaS80S0210000_16.l0, (Integer) 9);
        } else {
            Integer num = (Integer) aLambdaS80S0210000_16.l0;
            if (num != null) {
                aLambdaS592S0200000_16 = new ALambdaS592S0200000_16((Function0) aLambdaS80S0210000_16.l1, (Function0<? extends PreviewRatio>) num, (Integer) 10);
            } else {
                aLambdaS592S0200000_16 = null;
            }
        }
        return new C704680Rdn(aLambdaS592S0200000_16);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[EDGE_INSN: B:21:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:15:0x0039->B:22:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS80S0210000_16 r5) {
        /*
            boolean r0 = r5.z2
            r4 = 0
            if (r0 != 0) goto L30
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition r1 = (com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition) r1
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController r0 = (com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController) r0
            java.util.ArrayList<com.ss.android.ugc.aweme.album.model.MyMediaModel> r0 = r0.LJIIJJI
            boolean r0 = r1.checkBanCondition(r0)
            if (r0 != 0) goto L30
            java.lang.Object r3 = r5.l1
            com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController r3 = (com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController) r3
            java.util.ArrayList<com.ss.android.ugc.aweme.album.model.MyMediaModel> r2 = r3.LJIIJJI
            r3.getClass()
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L35
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L35
        L28:
            int r1 = r2.size()
            int r0 = r3.LJJIJIIJI
            if (r1 <= r0) goto L4b
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L35:
            java.util.Iterator r1 = r2.iterator()
        L39:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r0
            boolean r0 = r0.isVideoType()
            if (r0 == 0) goto L39
        L4b:
            r4 = 1
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS80S0210000_16.invoke$0(kotlin.jvm.internal.ALambdaS80S0210000_16):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0210000_16(boolean z, AlbumSmartVideoBanCondition albumSmartVideoBanCondition, VideoImageMixedController videoImageMixedController, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = albumSmartVideoBanCondition;
        this.l1 = videoImageMixedController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0210000_16(boolean z, boolean z2, Integer num, Function0<? extends PreviewRatio> function0) {
        super(0);
        this.$t = function0;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = num;
    }
}
