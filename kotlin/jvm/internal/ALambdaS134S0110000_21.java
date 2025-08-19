package kotlin.jvm.internal;

import X.C0Y3F;
import X.C0Y3G;
import X.C883110Ydu;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideo;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideoV2;
import com.ss.android.ugc.aweme.xsearch.longvideo.SearchLongVideoV2ForLynx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS134S0110000_21 extends Lambda implements Function0 {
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS134S0110000_21.l0).mView).setAutoPlay(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS134S0110000_21.l0).mView).setGuide(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS134S0110000_21.l0).mView).setMuted(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS134S0110000_21.l0).mView).setProgressBar(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS134S0110000_21.l0).mView).setRepeat(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS134S0110000_21.l0).mView).setInFreePlayTime(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS134S0110000_21.l0).mView).setMuted(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS134S0110000_21.l0).mView).setRepeat(aLambdaS134S0110000_21.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS134S0110000_21.l0).LIZIZ();
        boolean z = aLambdaS134S0110000_21.z1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onBuffering(z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S0110000_21 aLambdaS134S0110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS134S0110000_21.l0).LIZIZ();
        boolean z = aLambdaS134S0110000_21.z1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onDecoderBuffering(z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0110000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchVideoListenerDelegate;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0110000_21(LynxSearchLongVideo lynxSearchLongVideo, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxSearchLongVideo;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0110000_21(LynxSearchLongVideoV2 lynxSearchLongVideoV2, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxSearchLongVideoV2;
        this.z1 = z;
    }
}
