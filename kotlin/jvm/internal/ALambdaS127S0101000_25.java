package kotlin.jvm.internal;

import X.C1128360fMN;
import X.C1132990fTq;
import Y.AConsumerS112S0100000_25;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletCenterAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS127S0101000_25 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S0101000_25 aLambdaS127S0101000_25, Object obj) {
        boolean z;
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        int i = aLambdaS127S0101000_25.i1;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        send.LIZJ = z;
        send.LJII = i;
        send.LIZ = (C1132990fTq) aLambdaS127S0101000_25.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS127S0101000_25 aLambdaS127S0101000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PlayletCenterAppWidgetGuideHolder) aLambdaS127S0101000_25.l0).LIZJ = Observable.timer(aLambdaS127S0101000_25.i1, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25((PlayletCenterAppWidgetGuideHolder) aLambdaS127S0101000_25.l0, 154), 92));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S0101000_25 aLambdaS127S0101000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PlayletPageAppWidgetGuideHolder) aLambdaS127S0101000_25.l0).LIZIZ = Observable.timer(aLambdaS127S0101000_25.i1, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25((PlayletPageAppWidgetGuideHolder) aLambdaS127S0101000_25.l0, 155), 93));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0101000_25(PlayletCenterAppWidgetGuideHolder playletCenterAppWidgetGuideHolder, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = playletCenterAppWidgetGuideHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0101000_25(PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = playletPageAppWidgetGuideHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0101000_25(int i, C1132990fTq c1132990fTq, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c1132990fTq;
    }
}
