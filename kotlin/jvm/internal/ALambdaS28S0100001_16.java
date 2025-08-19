package kotlin.jvm.internal;

import X.C0R26;
import com.bytedance.creativex.recorder.filter.swipe.FilterSwitcher;
import com.bytedance.creativex.recorder.filter.swipe.ScrollType;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootDragProgressBar;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordTrendsShootDragScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS28S0100001_16 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0100001_16 aLambdaS28S0100001_16) {
        ScrollType scrollType;
        C0R26 c0r26 = ((FilterSwitcher) aLambdaS28S0100001_16.l0).LIZIZ;
        if (c0r26 != null) {
            float f = aLambdaS28S0100001_16.f1;
            if (f < 1.0E-5f) {
                scrollType = ScrollType.LEFT;
            } else {
                scrollType = ScrollType.RIGHT;
            }
            c0r26.LIZ(f, scrollType);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0100001_16 aLambdaS28S0100001_16) {
        RecordTrendsShootDragScene recordTrendsShootDragSceneU0 = ((RecordFollowingShootComponent) aLambdaS28S0100001_16.l0).u0();
        float f = aLambdaS28S0100001_16.f1;
        RecordFollowingShootDragProgressBar recordFollowingShootDragProgressBar = recordTrendsShootDragSceneU0.j;
        if (recordFollowingShootDragProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            recordFollowingShootDragProgressBar = null;
        }
        recordFollowingShootDragProgressBar.setProgress(f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0100001_16 aLambdaS28S0100001_16) {
        if (aLambdaS28S0100001_16.f1 == 0.0f) {
            IMRecognizeSenseRecordComponent iMRecognizeSenseRecordComponent = (IMRecognizeSenseRecordComponent) aLambdaS28S0100001_16.l0;
            DuxTextView duxTextView = iMRecognizeSenseRecordComponent.g;
            if (duxTextView != null) {
                duxTextView.setText(((FacialGuessShootInfo) iMRecognizeSenseRecordComponent.i.getValue()).getShootPageDarkTitle());
            }
        } else {
            IMRecognizeSenseRecordComponent iMRecognizeSenseRecordComponent2 = (IMRecognizeSenseRecordComponent) aLambdaS28S0100001_16.l0;
            DuxTextView duxTextView2 = iMRecognizeSenseRecordComponent2.g;
            if (duxTextView2 != null) {
                duxTextView2.setText(((FacialGuessShootInfo) iMRecognizeSenseRecordComponent2.i.getValue()).getShootPageNormalTitle());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0100001_16(FilterSwitcher filterSwitcher, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = filterSwitcher;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0100001_16(RecordFollowingShootComponent recordFollowingShootComponent, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = recordFollowingShootComponent;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0100001_16(float f, IMRecognizeSenseRecordComponent iMRecognizeSenseRecordComponent, int i) {
        super(0);
        this.$t = i;
        this.f1 = f;
        this.l0 = iMRecognizeSenseRecordComponent;
    }
}
