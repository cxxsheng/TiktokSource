package kotlin.jvm.internal;

import X.C0SPH;
import X.C691690Qxw;
import X.C692300Qyv;
import X.C698080RJr;
import X.C701330RWe;
import X.C705310Reo;
import android.text.TextUtils;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS6S0220000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0220000_16 aLambdaS6S0220000_16, Object obj) {
        ITransparentContextBuilder strategy = (ITransparentContextBuilder) obj;
        Intrinsics.checkNotNullParameter(strategy, "$this$strategy");
        ((C705310Reo) aLambdaS6S0220000_16.l0).LIZ(RecordRatioApiComponent.StrategyTag.OTHER);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS6S0220000_16.l0;
        strategy.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        strategy.previewRatio(PreviewRatio.RATIO_9_TO_16);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS6S0220000_16.l1) || aLambdaS6S0220000_16.z3 || aLambdaS6S0220000_16.z2) {
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.previewSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.renderSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            strategy.fitMode(((C705310Reo) aLambdaS6S0220000_16.l0).LIZIZ());
        }
        if (C698080RJr.LJ()) {
            strategy.LIZIZ(Boolean.TRUE);
        }
        if (C698080RJr.LJFF()) {
            strategy.LIZJ(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0220000_16 aLambdaS6S0220000_16, Object obj) {
        ITransparentContextBuilder strategy = (ITransparentContextBuilder) obj;
        Intrinsics.checkNotNullParameter(strategy, "$this$strategy");
        ((C705310Reo) aLambdaS6S0220000_16.l0).LIZ(RecordRatioApiComponent.StrategyTag.PHOTO);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS6S0220000_16.l0;
        strategy.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        strategy.previewRatio(PreviewRatio.RATIO_3_TO_4);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS6S0220000_16.l1) || aLambdaS6S0220000_16.z3 || aLambdaS6S0220000_16.z2) {
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.previewSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.renderSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            strategy.fitMode(((C705310Reo) aLambdaS6S0220000_16.l0).LIZIZ());
        }
        if (C698080RJr.LJ()) {
            strategy.LIZIZ(Boolean.TRUE);
        }
        if (C698080RJr.LJFF()) {
            strategy.LIZJ(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0220000_16 aLambdaS6S0220000_16, Object obj) {
        ITransparentContextBuilder strategy = (ITransparentContextBuilder) obj;
        Intrinsics.checkNotNullParameter(strategy, "$this$strategy");
        ((C705310Reo) aLambdaS6S0220000_16.l0).LIZ(RecordRatioApiComponent.StrategyTag.OTHER);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS6S0220000_16.l0;
        strategy.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        strategy.previewRatio(PreviewRatio.RATIO_9_TO_16);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS6S0220000_16.l1) || aLambdaS6S0220000_16.z3 || aLambdaS6S0220000_16.z2) {
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.previewSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.renderSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            strategy.fitMode(((C705310Reo) aLambdaS6S0220000_16.l0).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S0220000_16 aLambdaS6S0220000_16, Object obj) {
        ITransparentContextBuilder strategy = (ITransparentContextBuilder) obj;
        Intrinsics.checkNotNullParameter(strategy, "$this$strategy");
        ((C705310Reo) aLambdaS6S0220000_16.l0).LIZ(RecordRatioApiComponent.StrategyTag.PHOTO);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS6S0220000_16.l0;
        strategy.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        strategy.previewRatio(PreviewRatio.RATIO_3_TO_4);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS6S0220000_16.l1) || aLambdaS6S0220000_16.z3 || aLambdaS6S0220000_16.z2) {
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.previewSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS6S0220000_16.l0;
            strategy.renderSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            strategy.fitMode(((C705310Reo) aLambdaS6S0220000_16.l0).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S0220000_16 aLambdaS6S0220000_16, Object obj) {
        AdvanceEditorModel advanceEditorModel;
        TextUtils.TruncateAt truncateAt;
        C692300Qyv c692300QyvEC0;
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) aLambdaS6S0220000_16.l1;
        AVMusic aVMusic = (AVMusic) aLambdaS6S0220000_16.l0;
        C0SPH c0sphU0 = infiniMusicEntranceComponent.u0();
        if (c0sphU0 != null && (c692300QyvEC0 = c0sphU0.EC0()) != null) {
            advanceEditorModel = (AdvanceEditorModel) c692300QyvEC0.getValue();
        } else {
            advanceEditorModel = null;
        }
        CharSequence charSequenceS0 = infiniMusicEntranceComponent.s0(aVMusic, advanceEditorModel);
        UIEvent uIEvent = new UIEvent(Boolean.valueOf(aLambdaS6S0220000_16.z3));
        if (aLambdaS6S0220000_16.z2) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            truncateAt = null;
        }
        return C691690Qxw.LIZ(setState, truncateAt, null, null, null, null, charSequenceS0, null, uIEvent, null, null, null, null, 8030);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0220000_16(InfiniMusicEntranceComponent infiniMusicEntranceComponent, AVMusic aVMusic, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniMusicEntranceComponent;
        this.l0 = aVMusic;
        this.z3 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0220000_16(C705310Reo c705310Reo, ShortVideoContext shortVideoContext, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c705310Reo;
        this.l1 = shortVideoContext;
        this.z3 = z;
        this.z2 = z2;
    }
}
