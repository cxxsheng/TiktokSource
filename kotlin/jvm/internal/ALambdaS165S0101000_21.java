package kotlin.jvm.internal;

import X.C0Y3F;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideoV2;
import com.ss.android.ugc.aweme.xsearch.longvideo.SearchLongVideoV2ForLynx;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS165S0101000_21 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS165S0101000_21 aLambdaS165S0101000_21) {
        ((SearchCommonCard) aLambdaS165S0101000_21.l0).LJLIIL(aLambdaS165S0101000_21.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS165S0101000_21 aLambdaS165S0101000_21) {
        ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS165S0101000_21.l0).mView).setStartPosition(aLambdaS165S0101000_21.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS165S0101000_21 aLambdaS165S0101000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS165S0101000_21.l0).LIZIZ();
        SearchVideoListenerDelegate searchVideoListenerDelegate = (SearchVideoListenerDelegate) aLambdaS165S0101000_21.l0;
        int i = aLambdaS165S0101000_21.i1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        for (C0Y3F c0y3f : setLIZIZ) {
            if (!Intrinsics.areEqual(c0y3f, searchVideoListenerDelegate.b)) {
                c0y3f.LJJLJLI(i);
            }
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S0101000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = searchVideoListenerDelegate;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S0101000_21(LynxSearchLongVideoV2 lynxSearchLongVideoV2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = lynxSearchLongVideoV2;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS165S0101000_21(SearchCommonCard searchCommonCard, SearchCommonCard<T> searchCommonCard2, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchCommonCard;
        this.i1 = searchCommonCard2;
    }
}
