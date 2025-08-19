package kotlin.jvm.internal;

import X.C349580DgP;
import android.graphics.Point;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.sku.SkuPanelHelperForSchema;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.setting.model.AuthInfoModel;
import com.ss.android.ugc.aweme.setting.viewmodel.AuthInfoState;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public class AFLambdaS420S0000000_7 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(40);
    public final int $t;

    public static AFLambdaS420S0000000_7 get$arr$(int i) {
        AFLambdaS420S0000000_7 aFLambdaS420S0000000_7 = (AFLambdaS420S0000000_7) arr$.get(i);
        if (aFLambdaS420S0000000_7 != null) {
            return aFLambdaS420S0000000_7;
        }
        arr$.compareAndSet(i, null, new AFLambdaS420S0000000_7(i));
        return (AFLambdaS420S0000000_7) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS420S0000000_7(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        ((Number) obj).intValue();
        List items = (List) obj2;
        Intrinsics.checkNotNullParameter(items, "items");
        return items;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter((Observable) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(cache, "cache");
        return cache;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "<this>");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        return TuplesKt.to((Map) obj, (Map) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        String string;
        if (obj2 != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        return Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(string));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        List list = (List) obj;
        List loadMore = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        return CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) loadMore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        List list = (List) obj;
        List refresh = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        if (!refresh.isEmpty()) {
            return refresh;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        Observable fetcher = (Observable) obj;
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Observable observableSwitchIfEmpty = cache.onExceptionResumeNext(Observable.empty()).switchIfEmpty(fetcher);
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "cache.onExceptionResumeN…  .switchIfEmpty(fetcher)");
        return observableSwitchIfEmpty;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        Observable fetcher = (Observable) obj;
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Observable observableConcatWith = cache.onExceptionResumeNext(Observable.empty()).concatWith(fetcher);
        Intrinsics.checkNotNullExpressionValue(observableConcatWith, "cache.onExceptionResumeN…     .concatWith(fetcher)");
        return observableConcatWith;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        AuthInfoState inject = (AuthInfoState) obj;
        ListState<AuthInfoModel, Payload> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("SkuPanelHelperForSchema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthUtils.checkLawHint first confirmed:");
        sb.append(zBooleanValue);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (zBooleanValue) {
            SkuPanelHelperForSchema.LIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("SkuSchemaHandler");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthUtils.checkLawHint first confirmed:");
        sb.append(zBooleanValue);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (zBooleanValue) {
            C349580DgP.LIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        int itemCount;
        RecyclerView rcv = (RecyclerView) obj;
        Point range = (Point) obj2;
        Intrinsics.checkNotNullParameter(rcv, "rcv");
        Intrinsics.checkNotNullParameter(range, "range");
        RecyclerView.Adapter adapter = rcv.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        range.set(0, itemCount);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS420S0000000_7 aFLambdaS420S0000000_7, Object obj, Object obj2) {
        int itemCount;
        RecyclerView rcv = (RecyclerView) obj;
        Point range = (Point) obj2;
        Intrinsics.checkNotNullParameter(rcv, "rcv");
        Intrinsics.checkNotNullParameter(range, "range");
        RecyclerView.Adapter adapter = rcv.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        range.set(0, itemCount);
        return Unit.INSTANCE;
    }
}
