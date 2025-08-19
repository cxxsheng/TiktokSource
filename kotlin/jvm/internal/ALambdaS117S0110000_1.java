package kotlin.jvm.internal;

import X.C8148030d;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FirstFeedRequestSequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FirstFeedRequestSequenceData;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS117S0110000_1 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS117S0110000_1 aLambdaS117S0110000_1) {
        ((Function1) aLambdaS117S0110000_1.l0).invoke(Boolean.valueOf(!aLambdaS117S0110000_1.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS117S0110000_1 aLambdaS117S0110000_1) {
        Function1 function1 = (Function1) aLambdaS117S0110000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(aLambdaS117S0110000_1.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS117S0110000_1 aLambdaS117S0110000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfJudgeFrequency, field: ");
        sb.append((Map) aLambdaS117S0110000_1.l0);
        sb.append(", isSkipAppFrequency: ");
        sb.append(aLambdaS117S0110000_1.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS117S0110000_1 aLambdaS117S0110000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfJudgeFrequency, field: ");
        sb.append((Map) aLambdaS117S0110000_1.l0);
        sb.append(", isSkipAppFrequency: ");
        sb.append(aLambdaS117S0110000_1.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS117S0110000_1 aLambdaS117S0110000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent ");
        sb.append(((MotionEvent) aLambdaS117S0110000_1.l0).getAction());
        sb.append(" result: ");
        sb.append(aLambdaS117S0110000_1.z1);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS117S0110000_1 r4) throws org.json.JSONException {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.settings.ECVideoToMallBoost.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r3 = 0
            r2 = 1
            if (r0 != r2) goto L21
            boolean r0 = r4.z1
            java.lang.String r1 = "ec_video_to_mall_boost"
            if (r0 == 0) goto L24
            boolean r0 = X.C905003Yv.LIZIZ
            if (r0 != 0) goto L2c
        L1a:
            java.lang.Object r0 = r4.l0
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r0.put(r1, r3)
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LIZ
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LIZIZ()
            if (r0 == 0) goto L1a
        L2c:
            java.lang.Object r0 = r4.l0
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r0.put(r1, r2)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS117S0110000_1.invoke$6(kotlin.jvm.internal.ALambdaS117S0110000_1):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS117S0110000_1 aLambdaS117S0110000_1) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savedInstance ");
        if (((Bundle) aLambdaS117S0110000_1.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" savedInstanceHasData ");
        sb.append(aLambdaS117S0110000_1.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS117S0110000_1 aLambdaS117S0110000_1) throws JSONException {
        FirstFeedRequestSequenceData firstFeedRequestSequenceData = (FirstFeedRequestSequenceData) FirstFeedRequestSequenceConfig.LIZIZ.getValue();
        if (aLambdaS117S0110000_1.z1 && firstFeedRequestSequenceData.getEnable()) {
            FeedCacheLoader.LIZ.getClass();
            boolean zLJI = FeedCacheLoader.LJI(true);
            List<String> sequences = firstFeedRequestSequenceData.getSequences();
            if (sequences == null) {
                sequences = CollectionsKt__CollectionsKt.emptyList();
            }
            JSONObject jSONObject = (JSONObject) aLambdaS117S0110000_1.l0;
            for (String str : sequences) {
                if ((firstFeedRequestSequenceData.getNeedVideoCache() && zLJI) || !firstFeedRequestSequenceData.getNeedVideoCache()) {
                    JSONArray jSONArrayLIZIZ = CommonFeedServiceImpl.LJJJ().LIZ().LIZIZ(str);
                    if (jSONArrayLIZIZ != null) {
                        jSONObject.put(str, jSONArrayLIZIZ);
                        C8148030d.LIZ(str);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0110000_1(Bundle bundle, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0110000_1(MotionEvent motionEvent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = motionEvent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0110000_1(Map map, Map<String, ? extends Object> map2, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = map;
        this.z1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0110000_1(Function1 function1, Function1<? super Boolean, Unit> function12, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = function1;
        this.z1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0110000_1(boolean z, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = jSONObject;
    }
}
