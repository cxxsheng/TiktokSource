package kotlin.jvm.internal;

import X.C0Y3F;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS18S0102000_21 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0102000_21 aLambdaS18S0102000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS18S0102000_21.l0).LIZIZ();
        int i = aLambdaS18S0102000_21.i2;
        int i2 = aLambdaS18S0102000_21.i1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3F) it.next()).onSurfaceAvailable(i, i2);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0102000_21 aLambdaS18S0102000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS18S0102000_21.l0).LIZIZ();
        int i = aLambdaS18S0102000_21.i2;
        int i2 = aLambdaS18S0102000_21.i1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3F) it.next()).onSurfaceTextureSizeChanged(i, i2);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0102000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = searchVideoListenerDelegate;
        this.i2 = i;
        this.i1 = i2;
    }
}
