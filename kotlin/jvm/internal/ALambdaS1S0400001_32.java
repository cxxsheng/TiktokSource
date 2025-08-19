package kotlin.jvm.internal;

import X.C1606750rny;
import X.InterfaceC1606730rnw;
import X.InterfaceC1606760rnz;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader$loadResizableImage$2;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS1S0400001_32 extends Lambda implements Function1 {
    public final int $t;
    public float f4;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1S0400001_32 r4, java.lang.Object r5) {
        /*
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 == 0) goto L37
            java.lang.Object r3 = r4.l2
            com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader r3 = (com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader) r3
            java.lang.Object r2 = r4.l1
            android.view.View r2 = (android.view.View) r2
            float r1 = r4.f4
            r0 = 1
            android.graphics.drawable.NinePatchDrawable r1 = r3.buildNinePatchDrawable(r5, r2, r1, r0)
            if (r1 == 0) goto L22
            java.lang.Object r0 = r4.l0
            X.0rnw r0 = (X.InterfaceC1606730rnw) r0
            if (r0 == 0) goto L22
            r0.LIZ(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L34
        L22:
            java.lang.Object r2 = r4.l2
            com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader r2 = (com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader) r2
            java.lang.Object r1 = r4.l0
            X.0rnw r1 = (X.InterfaceC1606730rnw) r1
            java.lang.String r0 = "NinePatchChunk is null"
            r2.LIZJ(r0)
            if (r1 == 0) goto L34
            r1.onFail()
        L34:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L37:
            java.lang.Object r1 = r4.l2
            com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader r1 = (com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader) r1
            java.lang.String r0 = "srcBitmap or flexData is null"
            r1.LIZJ(r0)
            java.lang.Object r0 = r4.l0
            X.0rnw r0 = (X.InterfaceC1606730rnw) r0
            if (r0 == 0) goto L34
            r0.onFail()
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0400001_32.invoke$0(kotlin.jvm.internal.ALambdaS1S0400001_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS1S0400001_32 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0400001_32.invoke$1(kotlin.jvm.internal.ALambdaS1S0400001_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0400001_32(ResizableImageLoader resizableImageLoader, View view, float f, ResizableImageLoader$loadResizableImage$2 resizableImageLoader$loadResizableImage$2, InterfaceC1606730rnw interfaceC1606730rnw, int i) {
        super(1);
        this.$t = i;
        this.l2 = resizableImageLoader;
        this.l1 = view;
        this.f4 = f;
        this.l3 = resizableImageLoader$loadResizableImage$2;
        this.l0 = interfaceC1606730rnw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0400001_32(C1606750rny c1606750rny, View view, float f, com.ss.android.ugc.aweme.discover.commodity.util.ninepatch.ResizableImageLoader$loadResizableImage$2 resizableImageLoader$loadResizableImage$2, InterfaceC1606760rnz interfaceC1606760rnz, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1606750rny;
        this.l1 = view;
        this.f4 = f;
        this.l3 = resizableImageLoader$loadResizableImage$2;
        this.l0 = interfaceC1606760rnz;
    }
}
