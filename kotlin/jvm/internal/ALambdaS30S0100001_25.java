package kotlin.jvm.internal;

import X.InterfaceC1113720eyl;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.cut_ui_impl.core.TemplateService;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class ALambdaS30S0100001_25 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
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
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0100001_25 aLambdaS30S0100001_25) {
        ((Ref.FloatRef) aLambdaS30S0100001_25.l0).element += aLambdaS30S0100001_25.f1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0100001_25 aLambdaS30S0100001_25) {
        ((Ref.FloatRef) aLambdaS30S0100001_25.l0).element += aLambdaS30S0100001_25.f1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0100001_25 aLambdaS30S0100001_25) {
        LottieAnimationView lottieAnimationView = ((AnimationDelegate) aLambdaS30S0100001_25.l0).LIZIZ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setProgress(aLambdaS30S0100001_25.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0100001_25 aLambdaS30S0100001_25) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((AnimationDelegate) aLambdaS30S0100001_25.l0).LIZJ;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setProgress(aLambdaS30S0100001_25.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S0100001_25 aLambdaS30S0100001_25) {
        TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener = (TemplateService.TemplateSourceBinder.StickyPrepareListener) aLambdaS30S0100001_25.l0;
        TemplateService.TemplateSourceStatus templateSourceStatus = TemplateService.TemplateSourceStatus.RUNNING;
        stickyPrepareListener.getClass();
        Intrinsics.checkNotNullParameter(templateSourceStatus, "<set-?>");
        stickyPrepareListener.LJIIIIZZ = templateSourceStatus;
        List<InterfaceC1113720eyl> list = ((TemplateService.TemplateSourceBinder.StickyPrepareListener) aLambdaS30S0100001_25.l0).LJII;
        float f = aLambdaS30S0100001_25.f1;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC1113720eyl) it.next()).onProgress(f);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS30S0100001_25 r18) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS30S0100001_25.invoke$5(kotlin.jvm.internal.ALambdaS30S0100001_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100001_25(TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = stickyPrepareListener;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100001_25(Ref.FloatRef floatRef, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = floatRef;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100001_25(MainPendantView mainPendantView, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = mainPendantView;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100001_25(AnimationDelegate animationDelegate, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = animationDelegate;
        this.f1 = f;
    }
}
