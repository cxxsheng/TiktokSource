package kotlin.jvm.internal;

import X.C1792160wd1;
import X.InterfaceC1778670wHG;
import X.TextureViewSurfaceTextureListenerC1778620wHB;
import android.view.TextureView;
import com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.he.jsbinding.JsScopedContext;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonViewAdaptor;
import com.lynx.canvas.SurfaceScaleMode;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public class ALambdaS9S0400100_35 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0400100_35 aLambdaS9S0400100_35, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup canvas id = ");
        sb.append(aLambdaS9S0400100_35.j4);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        TextureView textureView = (TextureView) aLambdaS9S0400100_35.l2;
        if (textureView instanceof TextureViewSurfaceTextureListenerC1778620wHB) {
            KryptonApp kryptonApp = ((KryptonCanvasRenderer) aLambdaS9S0400100_35.l3).LIZIZ;
            if (kryptonApp != null) {
                ((TextureViewSurfaceTextureListenerC1778620wHB) textureView).LIZJ(String.valueOf(aLambdaS9S0400100_35.j4), kryptonApp);
            }
        } else {
            KryptonViewAdaptor kryptonViewAdaptorLIZ = KryptonViewAdaptor.LIZ((InterfaceC1778670wHG) ((Ref.ObjectRef) aLambdaS9S0400100_35.l0).element, SurfaceScaleMode.SCALE_TO_CENTER);
            ((KryptonCanvasRenderer) aLambdaS9S0400100_35.l3).LJIIJJI.put((TextureView) aLambdaS9S0400100_35.l2, kryptonViewAdaptorLIZ);
            KryptonApp kryptonApp2 = ((KryptonCanvasRenderer) aLambdaS9S0400100_35.l3).LIZIZ;
            if (kryptonApp2 != null) {
                kryptonViewAdaptorLIZ.setup(String.valueOf(aLambdaS9S0400100_35.j4), kryptonApp2);
            }
        }
        ((Canvas.AddViewResultListener) aLambdaS9S0400100_35.l1).onSuccess(aLambdaS9S0400100_35.j4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0400100_35 aLambdaS9S0400100_35, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup canvas id = ");
        sb.append(aLambdaS9S0400100_35.j4);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        TextureView textureView = (TextureView) aLambdaS9S0400100_35.l2;
        if (textureView instanceof TextureViewSurfaceTextureListenerC1778620wHB) {
            KryptonApp kryptonApp = ((KryptonCanvasRenderer) aLambdaS9S0400100_35.l3).LIZIZ;
            if (kryptonApp != null) {
                ((TextureViewSurfaceTextureListenerC1778620wHB) textureView).LIZJ(String.valueOf(aLambdaS9S0400100_35.j4), kryptonApp);
            }
        } else {
            KryptonViewAdaptor kryptonViewAdaptorLIZ = KryptonViewAdaptor.LIZ((InterfaceC1778670wHG) ((Ref.ObjectRef) aLambdaS9S0400100_35.l0).element, SurfaceScaleMode.SCALE_TO_CENTER);
            ((KryptonCanvasRenderer) aLambdaS9S0400100_35.l3).LJIIJJI.put((TextureView) aLambdaS9S0400100_35.l2, kryptonViewAdaptorLIZ);
            KryptonApp kryptonApp2 = ((KryptonCanvasRenderer) aLambdaS9S0400100_35.l3).LIZIZ;
            if (kryptonApp2 != null) {
                long j = aLambdaS9S0400100_35.j4;
                Intrinsics.checkNotNull(kryptonViewAdaptorLIZ);
                kryptonViewAdaptorLIZ.setup(String.valueOf(j), kryptonApp2);
            }
        }
        ((Canvas.AddViewResultListener) aLambdaS9S0400100_35.l1).onSuccess(aLambdaS9S0400100_35.j4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS9S0400100_35) (LINE:100859907) kotlin.jvm.internal.ALambdaS9S0400100_35.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS9S0400100_35) (LINE:100859909) kotlin.jvm.internal.ALambdaS9S0400100_35.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS9S0400100_35, kotlin.jvm.internal.Lambda] */
    public ALambdaS9S0400100_35(long j, long j2, TextureView textureView, KryptonCanvasRenderer kryptonCanvasRenderer, Ref.ObjectRef<C1792160wd1> objectRef, Canvas.AddViewResultListener addViewResultListener) {
        long j3;
        Object obj;
        lambda.$t = addViewResultListener;
        lambda.j4 = j3;
        lambda.l2 = obj;
        lambda.l3 = textureView;
        lambda.l0 = kryptonCanvasRenderer;
        lambda.l1 = objectRef;
        ?? lambda = new Lambda(1);
    }
}
