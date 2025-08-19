package kotlin.jvm.internal;

import X.AbstractC1602080rgR;
import X.InterfaceC672060QHp;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.artist.core.CoreEngine;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS9S0200001_32 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0200001_32 aLambdaS9S0200001_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS9S0200001_32((RecordDragContainer) aLambdaS9S0200001_32.l1, aLambdaS9S0200001_32.f2, (InterfaceC672060QHp) aLambdaS9S0200001_32.l0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S0200001_32 aLambdaS9S0200001_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS9S0200001_32((RecordDragContainer) aLambdaS9S0200001_32.l1, aLambdaS9S0200001_32.f2, (InterfaceC672060QHp) aLambdaS9S0200001_32.l0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0200001_32 aLambdaS9S0200001_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((RecordDragContainer) aLambdaS9S0200001_32.l1));
        play.setDuration(200L);
        play.setInterpolator(((RecordDragContainer) aLambdaS9S0200001_32.l1).n);
        play.translationX(new float[]{aLambdaS9S0200001_32.f2, ((InterfaceC672060QHp) aLambdaS9S0200001_32.l0).getAreaMarginLeft()}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS9S0200001_32 aLambdaS9S0200001_32, Object obj) {
        try {
            ((AbstractC1602080rgR) obj).LIZIZ((RenderRequest) aLambdaS9S0200001_32.l0, aLambdaS9S0200001_32.f2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.artist.co.CoreEngine$process$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((CoreEngine) aLambdaS9S0200001_32.l1).LJIJ.LIZIZ("system exception", th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0200001_32 aLambdaS9S0200001_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((RecordDragContainer) aLambdaS9S0200001_32.l1));
        play.setDuration(200L);
        play.translationX(new float[]{aLambdaS9S0200001_32.f2, (((InterfaceC672060QHp) aLambdaS9S0200001_32.l0).getAreaWidth() - ((InterfaceC672060QHp) aLambdaS9S0200001_32.l0).getAreaMarginRight()) - ((RecordDragContainer) aLambdaS9S0200001_32.l1).getWidth()}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS9S0200001_32 aLambdaS9S0200001_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(((PublicScreenConfigSliderView) aLambdaS9S0200001_32.l1).b));
        play.setDuration(200L);
        play.setInterpolator(new LinearInterpolator());
        Property<View, Float> Y2 = View.Y;
        Intrinsics.checkNotNullExpressionValue(Y2, "Y");
        play.property(Y2, new float[]{((PublicScreenConfigSliderView) aLambdaS9S0200001_32.l1).b.getY(), aLambdaS9S0200001_32.f2}, new ALambdaS505S0200000_32((Ref.IntRef) aLambdaS9S0200001_32.l0, (PublicScreenConfigSliderView) aLambdaS9S0200001_32.l1, 241));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200001_32(RecordDragContainer recordDragContainer, float f, InterfaceC672060QHp interfaceC672060QHp, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordDragContainer;
        this.f2 = f;
        this.l0 = interfaceC672060QHp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200001_32(PublicScreenConfigSliderView publicScreenConfigSliderView, float f, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = publicScreenConfigSliderView;
        this.f2 = f;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200001_32(CoreEngine coreEngine, RenderRequest renderRequest, float f, int i) {
        super(1);
        this.$t = i;
        this.l1 = coreEngine;
        this.l0 = renderRequest;
        this.f2 = f;
    }
}
