package kotlin.jvm.internal;

import X.AbstractC621950OKw;
import X.C1886280z4p;
import X.C1886380z4z;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightWidgetV2;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;

/* loaded from: classes7.dex */
public class ALambdaS2S1510000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1510000_14 aLambdaS2S1510000_14, Object obj) {
        String str;
        C1886280z4p c1886280z4p;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!result.isEmpty() && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(result)) != null) {
            C1886380z4z c1886380z4z = (C1886380z4z) aLambdaS2S1510000_14.l3;
            ResizeOptions resizeOptions = (ResizeOptions) aLambdaS2S1510000_14.l5;
            Postprocessor postprocessor = (Postprocessor) aLambdaS2S1510000_14.l1;
            Priority priority = (Priority) aLambdaS2S1510000_14.l2;
            if (priority == null) {
                priority = Priority.MEDIUM;
            }
            ImageRequest imageRequestLJIIL = ImageExtensionsKt.LJIIL(str, c1886380z4z, resizeOptions, null, postprocessor, priority, aLambdaS2S1510000_14.s0, (RequestListener) aLambdaS2S1510000_14.l4, null, null);
            if (imageRequestLJIIL != null) {
                C1886380z4z c1886380z4z2 = (C1886380z4z) aLambdaS2S1510000_14.l3;
                if ((c1886380z4z2 instanceof C1886280z4p) && (c1886280z4p = (C1886280z4p) c1886380z4z2) != null) {
                    c1886280z4p.LJIIIIZZ();
                }
                if (aLambdaS2S1510000_14.z6) {
                    Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestLJIIL, (C1886380z4z) aLambdaS2S1510000_14.l3);
                } else {
                    Fresco.getImagePipeline().prefetchToDiskCache(imageRequestLJIIL, (C1886380z4z) aLambdaS2S1510000_14.l3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1510000_14 aLambdaS2S1510000_14, Object obj) {
        Pair pair;
        ECCurrentPromotion eCCurrentPromotion = (ECCurrentPromotion) obj;
        int i = eCCurrentPromotion.statusCode;
        if (i == 0) {
            ((Function1) aLambdaS2S1510000_14.l1).invoke(eCCurrentPromotion);
        } else if (i != 300010001 || (pair = (Pair) aLambdaS2S1510000_14.l2) == null) {
            ((Function1) aLambdaS2S1510000_14.l1).invoke(null);
        } else {
            long jLongValue = ((Number) pair.getFirst()).longValue();
            long jLongValue2 = ((Number) ((Pair) aLambdaS2S1510000_14.l2).getSecond()).longValue();
            long jNextFloat = (long) (jLongValue + ((jLongValue2 - jLongValue) * new Random().nextFloat()));
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomRightWidgetV2");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delayMaxMS ");
            sb.append(jLongValue2);
            sb.append(" delayMinMS ");
            sb.append(jLongValue);
            sb.append(" delay ");
            sb.append(jNextFloat);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            new AbstractC621950OKw() { // from class: X.0OX3
            }.LJII();
            BottomRightWidgetV2 bottomRightWidgetV2 = (BottomRightWidgetV2) aLambdaS2S1510000_14.l4;
            Observable<Long> observableTimer = Observable.timer(jNextFloat, TimeUnit.MILLISECONDS);
            final BottomRightWidgetV2 bottomRightWidgetV22 = (BottomRightWidgetV2) aLambdaS2S1510000_14.l4;
            final boolean z = aLambdaS2S1510000_14.z6;
            final Map map = (Map) aLambdaS2S1510000_14.l3;
            final String str = aLambdaS2S1510000_14.s0;
            final Function1 function1 = (Function1) aLambdaS2S1510000_14.l1;
            bottomRightWidgetV2.d = observableTimer.subscribe(new AConsumerS101S0100000_14((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1$getExplainCardPromotion$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    ECLogService.INSTANCE.tag("BottomRightWidgetV2").i("bottomcard retry startAction");
                    BottomRightWidgetV2 bottomRightWidgetV23 = bottomRightWidgetV22;
                    SchedulerUtilKt.io2main(bottomRightWidgetV23.g.LIZIZ(bottomRightWidgetV23.e, false, true, z, null, map, str)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(function1, (Function1<? super byte[], Unit>) 198), 26), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(function1, (Function1<? super byte[], Unit>) 199), 26));
                    return Unit.INSTANCE;
                }
            }, 26));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1510000_14(Function1 function1, Function1<? super ECCurrentPromotion, Unit> function12, Pair<Long, Long> pair, BottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1 bottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1, BottomRightWidgetV2 bottomRightWidgetV2, boolean z, Map<String, String> map, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.l5 = pair;
        this.l4 = bottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1;
        this.z6 = bottomRightWidgetV2;
        this.l3 = z;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1510000_14(C1886380z4z c1886380z4z, ResizeOptions resizeOptions, Postprocessor postprocessor, Priority priority, String str, RequestListener requestListener, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1886380z4z;
        this.l5 = resizeOptions;
        this.l1 = postprocessor;
        this.l2 = priority;
        this.s0 = str;
        this.l4 = requestListener;
        this.z6 = z;
    }
}
