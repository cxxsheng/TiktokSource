package kotlin.jvm.internal;

import X.C09LK;
import X.C09LL;
import X.C09LM;
import X.C23659098s;
import X.C2388009Hf;
import X.C676990QaE;
import X.InterfaceC2398009Lb;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterResultResponse;
import com.ss.ugc.aweme.AlbumInfoStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ALambdaS1S0110100_4 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0110100_4 aLambdaS1S0110100_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("album", ((C676990QaE) aLambdaS1S0110100_4.l0).LJI);
        creativeMobEvent.appendParam("type", ((C676990QaE) aLambdaS1S0110100_4.l0).LJFF.name());
        creativeMobEvent.appendParam("duration", aLambdaS1S0110100_4.j2);
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(aLambdaS1S0110100_4.z1), 0);
        if (objLIZ == null) {
            objLIZ = 1;
        }
        creativeMobEvent.appendParam("status", ((Number) objLIZ).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0110100_4 aLambdaS1S0110100_4, Object obj) {
        int i;
        ?? EmptyList;
        ?? EmptyList2;
        boolean zBooleanValue;
        FilterResultResponse data = (FilterResultResponse) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS1S0110100_4.j2;
        if (aLambdaS1S0110100_4.z1) {
            i = 2;
        } else {
            i = 1;
        }
        C2388009Hf.LJ("lvideo_filter_load_result", data, jCurrentTimeMillis, i, new JSONObject());
        if (aLambdaS1S0110100_4.z1) {
            List<InterfaceC2398009Lb> list = ((TheaterFilterViewModel) aLambdaS1S0110100_4.l0).e.getValue().LIZIZ;
            EmptyList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof C09LK) {
                    EmptyList.add(obj2);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) EmptyList);
        List<AlbumInfoStruct> listLJJLIIIJLLLLLLLZ = data.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLLLLLLLZ, 10));
            Iterator it = listLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                EmptyList2.add(new C09LK((AlbumInfoStruct) it.next(), data.getLogPB()));
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableList.addAll(EmptyList2);
        if (mutableList.isEmpty()) {
            mutableList.add(C09LL.LIZ);
        } else if (Intrinsics.areEqual(data.getHasMore(), Boolean.FALSE)) {
            mutableList.add(C09LM.LIZ);
        }
        TheaterFilterViewModel theaterFilterViewModel = (TheaterFilterViewModel) aLambdaS1S0110100_4.l0;
        Boolean hasMore = data.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        theaterFilterViewModel.h = zBooleanValue;
        ((TheaterFilterViewModel) aLambdaS1S0110100_4.l0).setState(new ALambdaS75S0110000_4(aLambdaS1S0110100_4.z1, (boolean) mutableList, (List<InterfaceC2398009Lb>) 7));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0110100_4(long j, boolean z, TheaterFilterViewModel theaterFilterViewModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.z1 = z;
        this.l0 = theaterFilterViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0110100_4(C676990QaE c676990QaE, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c676990QaE;
        this.j2 = j;
        this.z1 = z;
    }
}
