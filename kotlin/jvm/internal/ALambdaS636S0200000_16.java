package kotlin.jvm.internal;

import X.C0RUQ;
import X.C1339120kqJ;
import X.C1G59;
import X.C2186281Aad;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.RecordBackgroundVideoProcessor;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public class ALambdaS636S0200000_16 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS636S0200000_16(RecordBackgroundVideoProcessor recordBackgroundVideoProcessor, Effect effect, int i) {
        super(3);
        this.$t = i;
        this.l1 = recordBackgroundVideoProcessor;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS636S0200000_16(ObservableEmitter observableEmitter, ObservableEmitter<Effect> observableEmitter2, ProfileNaviEditorViewModel profileNaviEditorViewModel) {
        super(3);
        this.$t = profileNaviEditorViewModel;
        this.l0 = observableEmitter;
        this.l1 = observableEmitter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS636S0200000_16 aLambdaS636S0200000_16, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        Effect effect = (Effect) obj3;
        if (!((Boolean) obj2).booleanValue() && effect != null) {
            C2186281Aad.LIZ("完成下载AvatarCreation from EP");
            ((ObservableEmitter) aLambdaS636S0200000_16.l0).onNext(effect);
        } else {
            C2186281Aad.LIZ("download AvatarCreation from EP fail");
            Function2<? super Integer, ? super String, Unit> function2 = ((ProfileNaviEditorViewModel) aLambdaS636S0200000_16.l1).j;
            if (function2 != null) {
                function2.invoke(2, "download AvatarCreation from EP fail");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS636S0200000_16 aLambdaS636S0200000_16, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final String defaultVideoPath = (String) obj2;
        final String defaultAudioPath = (String) obj3;
        Intrinsics.checkNotNullParameter(defaultVideoPath, "defaultVideoPath");
        Intrinsics.checkNotNullParameter(defaultAudioPath, "defaultAudioPath");
        AppCompatActivity appCompatActivity = ((RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1).LIZ;
        if (appCompatActivity != null && !appCompatActivity.isFinishing()) {
            if (zBooleanValue) {
                ((RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1).LJIIJ = C0RUQ.LIZ((Effect) aLambdaS636S0200000_16.l0);
                Handler handler = (Handler) ((RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1).LJIILIIL.getValue();
                final RecordBackgroundVideoProcessor recordBackgroundVideoProcessor = (RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1;
                handler.post(new Runnable() { // from class: X.0RUR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recordBackgroundVideoProcessor.LJIIIIZZ(defaultVideoPath, defaultAudioPath);
                    }
                });
            } else {
                C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo default video parse fail");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS636S0200000_16 aLambdaS636S0200000_16, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final String defaultVideoPath = (String) obj2;
        final String defaultAudioPath = (String) obj3;
        Intrinsics.checkNotNullParameter(defaultVideoPath, "defaultVideoPath");
        Intrinsics.checkNotNullParameter(defaultAudioPath, "defaultAudioPath");
        AppCompatActivity appCompatActivity = ((RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1).LIZ;
        if (appCompatActivity != null && !appCompatActivity.isFinishing()) {
            if (zBooleanValue) {
                ((RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1).LJIIJ = C0RUQ.LIZ((Effect) aLambdaS636S0200000_16.l0);
                Handler handler = (Handler) ((RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1).LJIILIIL.getValue();
                final RecordBackgroundVideoProcessor recordBackgroundVideoProcessor = (RecordBackgroundVideoProcessor) aLambdaS636S0200000_16.l1;
                handler.post(new Runnable() { // from class: X.0RUS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recordBackgroundVideoProcessor.LJIIIIZZ(defaultVideoPath, defaultAudioPath);
                    }
                });
            } else {
                C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo default video parse fail");
            }
        }
        return Unit.INSTANCE;
    }
}
