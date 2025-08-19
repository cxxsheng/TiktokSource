package kotlin.jvm.internal;

import X.C0RYL;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ExternalTrackComposer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS4S0302000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0302000_18 aLambdaS4S0302000_18, Object obj) {
        ExternalTrackComposer externalTrack = (ExternalTrackComposer) obj;
        Intrinsics.checkNotNullParameter(externalTrack, "$this$externalTrack");
        externalTrack.trackClip(new ALambdaS4S0302000_18(aLambdaS4S0302000_18.i3, (int) aLambdaS4S0302000_18.l1, (CanvasSegment) aLambdaS4S0302000_18.l2, (Pair<Integer, Integer>) aLambdaS4S0302000_18.i4, (int) aLambdaS4S0302000_18.l0, (CanvasFilterParam) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0302000_18 aLambdaS4S0302000_18, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(C0RYL.LIZ(aLambdaS4S0302000_18.i3));
        clip.setFileUri(((CanvasSegment) aLambdaS4S0302000_18.l1).getSourcePath());
        clip.setFileUrl(((CanvasSegment) aLambdaS4S0302000_18.l1).getSourcePath());
        clip.setInitVolume(0.0f);
        clip.setDuration(aLambdaS4S0302000_18.i4);
        clip.setEndTime(aLambdaS4S0302000_18.i4);
        clip.setOriginWidth(((Number) ((Pair) aLambdaS4S0302000_18.l2).getFirst()).intValue());
        clip.setOriginHeight(((Number) ((Pair) aLambdaS4S0302000_18.l2).getSecond()).intValue());
        clip.setRenderScale(Float.valueOf(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getScaleFactor()));
        clip.setRenderTransform(new Pair<>(Float.valueOf(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getTransX()), Float.valueOf(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getTransY())));
        Pair<Float, Float> leftTopPoint = ((CanvasFilterParam) aLambdaS4S0302000_18.l0).getLeftTopPoint();
        CanvasFilterParam.Companion companion = CanvasFilterParam.Companion;
        if (!Intrinsics.areEqual(leftTopPoint, companion.getINVALID_VALUE_PAIR()) && !Intrinsics.areEqual(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getRightBottomPoint(), companion.getINVALID_VALUE_PAIR())) {
            clip.setClipCropLeftTopPoint(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getLeftTopPoint());
            clip.setClipCropRightBottomPoint(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getRightBottomPoint());
        }
        if (((CanvasFilterParam) aLambdaS4S0302000_18.l0).getVolume() != -2.0f) {
            clip.setInitVolume(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getVolume());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0302000_18 aLambdaS4S0302000_18, Object obj) {
        ClipComposer trackClip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(trackClip, "$this$trackClip");
        trackClip.setType(C0RYL.LIZ(aLambdaS4S0302000_18.i3));
        trackClip.setFileUri(((CanvasSegment) aLambdaS4S0302000_18.l1).getSourcePath());
        trackClip.setFileUrl(((CanvasSegment) aLambdaS4S0302000_18.l1).getSourcePath());
        trackClip.setOriginWidth(((Number) ((Pair) aLambdaS4S0302000_18.l2).getFirst()).intValue());
        trackClip.setOriginHeight(((Number) ((Pair) aLambdaS4S0302000_18.l2).getSecond()).intValue());
        trackClip.setDuration(aLambdaS4S0302000_18.i4);
        trackClip.setEndTime(aLambdaS4S0302000_18.i4);
        trackClip.setRenderScale(Float.valueOf(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getScaleFactor()));
        trackClip.setRenderTransform(new Pair<>(Float.valueOf(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getTransX()), Float.valueOf(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getTransY())));
        Pair<Float, Float> leftTopPoint = ((CanvasFilterParam) aLambdaS4S0302000_18.l0).getLeftTopPoint();
        CanvasFilterParam.Companion companion = CanvasFilterParam.Companion;
        if (!Intrinsics.areEqual(leftTopPoint, companion.getINVALID_VALUE_PAIR()) && !Intrinsics.areEqual(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getRightBottomPoint(), companion.getINVALID_VALUE_PAIR())) {
            trackClip.setClipCropLeftTopPoint(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getLeftTopPoint());
            trackClip.setClipCropRightBottomPoint(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getRightBottomPoint());
        }
        if (((CanvasFilterParam) aLambdaS4S0302000_18.l0).getVolume() != -2.0f) {
            trackClip.setInitVolume(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getVolume());
        }
        if (((CanvasFilterParam) aLambdaS4S0302000_18.l0).getBorderWidthPx() != -2) {
            trackClip.setCanvasBorderWidth(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getBorderWidthPx());
            trackClip.setCanvasBorderColor(((CanvasFilterParam) aLambdaS4S0302000_18.l0).getBorderColor());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0302000_18(int i, int i2, CanvasSegment canvasSegment, int i3, Pair<Integer, Integer> pair, CanvasFilterParam canvasFilterParam) {
        super(1);
        this.$t = canvasFilterParam;
        this.i3 = i;
        this.l1 = i2;
        this.i4 = canvasSegment;
        this.l2 = i3;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0302000_18(int i, int i2, CanvasSegment canvasSegment, Pair<Integer, Integer> pair, int i3, CanvasFilterParam canvasFilterParam) {
        super(1);
        this.$t = canvasFilterParam;
        this.i3 = i;
        this.l1 = i2;
        this.l2 = canvasSegment;
        this.i4 = pair;
        this.l0 = i3;
    }
}
