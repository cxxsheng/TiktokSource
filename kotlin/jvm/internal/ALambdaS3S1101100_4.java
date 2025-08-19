package kotlin.jvm.internal;

import X.C15WW;
import X.C2388009Hf;
import X.C782502uq;
import cn.ever.cloud.sdk.exception.EcException;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterCategoryResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ALambdaS3S1101100_4 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1101100_4 aLambdaS3S1101100_4, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS3S1101100_4.j3);
        Integer num = (Integer) aLambdaS3S1101100_4.l1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("result_count", iIntValue);
        creativeMobEvent.appendParam("index", aLambdaS3S1101100_4.i2);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS3S1101100_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1101100_4 aLambdaS3S1101100_4, Object obj) {
        int code;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("duration", aLambdaS3S1101100_4.j3);
        creativeMobEvent.appendParam("count", 0);
        creativeMobEvent.appendParam("type", aLambdaS3S1101100_4.i2);
        creativeMobEvent.appendParam("album_id", aLambdaS3S1101100_4.s0);
        Throwable th = (Throwable) aLambdaS3S1101100_4.l1;
        if (th instanceof EcException) {
            code = ((EcException) th).getCode();
        } else {
            code = -1;
        }
        creativeMobEvent.appendParam("error_code", code);
        String message = ((Throwable) aLambdaS3S1101100_4.l1).getMessage();
        if (message == null) {
            message = "no msg";
        }
        creativeMobEvent.appendParam("error_msg", message);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1101100_4 aLambdaS3S1101100_4, Object obj) {
        C782502uq c782502uq;
        List<C15WW> listLIZ;
        C782502uq c782502uq2;
        List<C15WW> listLIZ2;
        C15WW c15ww;
        Integer numLIZLLL;
        FilterCategoryResponse data = (FilterCategoryResponse) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<C782502uq> listLJJLIIIJLJLI = data.LJJLIIIJLJLI();
        T tEmptyList = listLJJLIIIJLJLI;
        if (listLJJLIIIJLJLI == null) {
            tEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        objectRef.element = tEmptyList;
        if (aLambdaS3S1101100_4.s0.length() > 0 && (c782502uq = (C782502uq) CollectionsKt___CollectionsKt.firstOrNull((List) objectRef.element)) != null && (listLIZ = c782502uq.LIZ()) != null && listLIZ.size() == 1 && (c782502uq2 = (C782502uq) CollectionsKt___CollectionsKt.firstOrNull((List) objectRef.element)) != null && (listLIZ2 = c782502uq2.LIZ()) != null && (c15ww = (C15WW) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null && (numLIZLLL = c15ww.LIZLLL()) != null && numLIZLLL.intValue() == 1) {
            ?? mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) objectRef.element);
            mutableList.remove(0);
            objectRef.element = mutableList;
        }
        ((TheaterFilterViewModel) aLambdaS3S1101100_4.l1).setState(new ALambdaS888S0100000_4(objectRef, (Ref.ObjectRef<CharSequence>) 545));
        List<C782502uq> listLJJLIIIJLJLI2 = data.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLJJLIIIJLJLI2.iterator();
            while (it.hasNext()) {
                List<C15WW> listLIZ3 = ((C782502uq) it.next()).LIZ();
                if (listLIZ3 == null) {
                    listLIZ3 = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLIZ3);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Integer numLIZLLL2 = ((C15WW) next).LIZLLL();
                if (numLIZLLL2 != null && numLIZLLL2.intValue() == 1) {
                    arrayList2.add(next);
                }
            }
            TheaterFilterViewModel theaterFilterViewModel = (TheaterFilterViewModel) aLambdaS3S1101100_4.l1;
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                theaterFilterViewModel.a.LIZ((C15WW) it3.next());
            }
        }
        ((TheaterFilterViewModel) aLambdaS3S1101100_4.l1).Zk1(aLambdaS3S1101100_4.i2, false);
        C2388009Hf.LJ("lvideo_filter_category_load_result", data, System.currentTimeMillis() - aLambdaS3S1101100_4.j3, 1, new JSONObject());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1101100_4(String str, TheaterFilterViewModel theaterFilterViewModel, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = theaterFilterViewModel;
        this.i2 = i;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1101100_4(long j, Integer num, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.j3 = j;
        this.l1 = num;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1101100_4(long j, int i, String str, Throwable th, int i2) {
        super(1);
        this.$t = i2;
        this.j3 = j;
        this.i2 = i;
        this.s0 = str;
        this.l1 = th;
    }
}
