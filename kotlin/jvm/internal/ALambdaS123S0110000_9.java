package kotlin.jvm.internal;

import X.C2317371Fga;
import android.animation.ValueAnimator;
import android.util.Log;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS123S0110000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS123S0110000_9 aLambdaS123S0110000_9) {
        ValueAnimator valueAnimator = ((InfiniAILivePhotoComponent) aLambdaS123S0110000_9.l0).A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (aLambdaS123S0110000_9.z1) {
            ((InfiniAILivePhotoComponent) aLambdaS123S0110000_9.l0).d.setValue(Float.valueOf(0.0f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS123S0110000_9 aLambdaS123S0110000_9) {
        if (Log.isLoggable("aigc_debug_keywords", 2)) {
            if (aLambdaS123S0110000_9.z1) {
                ((Function0) aLambdaS123S0110000_9.l0).invoke();
                new Throwable();
            } else {
                ((Function0) aLambdaS123S0110000_9.l0).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS123S0110000_9 aLambdaS123S0110000_9) {
        boolean z;
        C2317371Fga.LJJIII.LJJIIZ();
        if (!DraftServiceOld.LIZ.LJIIJJI(Boolean.valueOf(aLambdaS123S0110000_9.z1)) && ((AwemeDraft) aLambdaS123S0110000_9.l0).LJJL() != null && ((AwemeDraft) aLambdaS123S0110000_9.l0).LJJL().getImageAlbumItems() != null && ((AwemeDraft) aLambdaS123S0110000_9.l0).LJJL().getImageAlbumItems().size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0110000_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniAILivePhotoComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S0110000_9(boolean z, boolean z2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0110000_9(boolean z, AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = awemeDraft;
    }
}
