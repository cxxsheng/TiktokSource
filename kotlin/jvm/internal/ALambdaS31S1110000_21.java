package kotlin.jvm.internal;

import X.C0Y3F;
import X.C0Y3G;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS31S1110000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S1110000_21 aLambdaS31S1110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS31S1110000_21.l1).LIZIZ();
        String str = aLambdaS31S1110000_21.s0;
        boolean z = aLambdaS31S1110000_21.z2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onBuffering(str, z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S1110000_21 aLambdaS31S1110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS31S1110000_21.l1).LIZIZ();
        String str = aLambdaS31S1110000_21.s0;
        boolean z = aLambdaS31S1110000_21.z2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onCompleteLoaded(str, z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S1110000_21 aLambdaS31S1110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS31S1110000_21.l1).LIZIZ();
        String str = aLambdaS31S1110000_21.s0;
        boolean z = aLambdaS31S1110000_21.z2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onDecoderBuffering(str, z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S1110000_21 aLambdaS31S1110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS31S1110000_21.l1).LIZIZ();
        String str = aLambdaS31S1110000_21.s0;
        boolean z = aLambdaS31S1110000_21.z2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayStop(str, z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS31S1110000_21 aLambdaS31S1110000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS31S1110000_21.l1).LIZIZ();
        String str = aLambdaS31S1110000_21.s0;
        boolean z = aLambdaS31S1110000_21.z2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onSeekEnd(str, z);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1110000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.s0 = str;
        this.z2 = z;
    }
}
