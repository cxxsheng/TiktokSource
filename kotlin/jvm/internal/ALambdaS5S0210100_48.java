package kotlin.jvm.internal;

import X.C1DRJ;
import X.C2259781DQf;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS5S0210100_48 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0210100_48 aLambdaS5S0210100_48, Object obj) {
        if (aLambdaS5S0210100_48.z2) {
            ((AIChooseMusicManager) aLambdaS5S0210100_48.l1).LJIJJ(aLambdaS5S0210100_48.j3, (ObservableEmitter) aLambdaS5S0210100_48.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0210100_48 aLambdaS5S0210100_48, Object obj) {
        List<MusicBuzModel> list;
        C2259781DQf c2259781DQf = (C2259781DQf) obj;
        List<MusicBuzModel> list2 = c2259781DQf.LIZ;
        Boolean bool = c2259781DQf.LJ;
        Intrinsics.checkNotNullExpressionValue(bool, "getHasMore(...)");
        C1DRJ c1drj = new C1DRJ(list2, bool.booleanValue(), System.currentTimeMillis() - aLambdaS5S0210100_48.j3, 3);
        if (aLambdaS5S0210100_48.z2) {
            ArrayList arrayList = new ArrayList();
            C1DRJ c1drj2 = ((AIChooseMusicManager) aLambdaS5S0210100_48.l1).LIZIZ;
            if (c1drj2 != null && (list = c1drj2.LIZ) != null) {
                arrayList.addAll(list);
            }
            List<MusicBuzModel> list3 = c2259781DQf.LIZ;
            Intrinsics.checkNotNullExpressionValue(list3, "getMusicList(...)");
            arrayList.addAll(list3);
        } else {
            ((AIChooseMusicManager) aLambdaS5S0210100_48.l1).LIZIZ = c1drj;
        }
        AIChooseMusicManager aIChooseMusicManager = (AIChooseMusicManager) aLambdaS5S0210100_48.l1;
        Integer num = c2259781DQf.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(num, "getCursor(...)");
        aIChooseMusicManager.LIZJ = num.intValue();
        ((ObservableEmitter) aLambdaS5S0210100_48.l0).onNext(c1drj);
        ((AIChooseMusicManager) aLambdaS5S0210100_48.l1).LJIIIIZZ.onNext(c1drj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS5S0210100_48) (LINE:84017152) kotlin.jvm.internal.ALambdaS5S0210100_48.$t int, block:B:2:0x0000 */
    public ALambdaS5S0210100_48(boolean z, boolean z2, AIChooseMusicManager aIChooseMusicManager, ObservableEmitter<C1DRJ> observableEmitter, long j) {
        int i;
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = aIChooseMusicManager;
        this.j3 = observableEmitter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS5S0210100_48) (LINE:84082691) kotlin.jvm.internal.ALambdaS5S0210100_48.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS5S0210100_48) (LINE:84082693) kotlin.jvm.internal.ALambdaS5S0210100_48.z2 boolean, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS5S0210100_48, kotlin.jvm.internal.Lambda] */
    public ALambdaS5S0210100_48(long j, long j2, boolean z, AIChooseMusicManager aIChooseMusicManager, ObservableEmitter<C1DRJ> observableEmitter) {
        long j3;
        boolean z2;
        lambda.$t = observableEmitter;
        lambda.j3 = j3;
        lambda.z2 = z2;
        lambda.l1 = z;
        lambda.l0 = aIChooseMusicManager;
        ?? lambda = new Lambda(1);
    }
}
