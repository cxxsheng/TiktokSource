package kotlin.jvm.internal;

import X.C892570YtA;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.async.Mode;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes15.dex */
public class AFLambdaS482S0000000_21 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(16);
    public final int $t;

    public static AFLambdaS482S0000000_21 get$arr$(int i) {
        AFLambdaS482S0000000_21 aFLambdaS482S0000000_21 = (AFLambdaS482S0000000_21) arr$.get(i);
        if (aFLambdaS482S0000000_21 != null) {
            return aFLambdaS482S0000000_21;
        }
        arr$.compareAndSet(i, null, new AFLambdaS482S0000000_21(i));
        return (AFLambdaS482S0000000_21) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS482S0000000_21(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((View) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((View) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ViewGroup parent = (ViewGroup) obj2;
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(parent, "parent");
        return SearchPerformanceHelper.LIZJ(iIntValue, parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ViewGroup parent = (ViewGroup) obj2;
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(parent, "parent");
        return SearchPerformanceHelper.LIZJ(iIntValue, parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((View) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        Integer resultType;
        ((Number) obj2).intValue();
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 99) {
            Mode mode = Mode.ON_ASYNC_THREAD;
            return new C892570YtA(mode, mode);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        ((Number) obj2).intValue();
        FeedStructModel feedStructModel = (FeedStructModel) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return null;
        }
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        Integer resultType;
        ((Number) obj2).intValue();
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 99) {
            Mode mode = Mode.ON_ASYNC_THREAD;
            return new C892570YtA(mode, mode);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        ((Number) obj2).intValue();
        FeedStructModel feedStructModel = (FeedStructModel) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return null;
        }
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        ((Number) obj2).intValue();
        FeedStructModel feedStructModel = (FeedStructModel) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return null;
        }
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        ((Number) obj2).intValue();
        FeedStructModel feedStructModel = (FeedStructModel) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return null;
        }
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        ((Number) obj2).intValue();
        FeedStructModel feedStructModel = (FeedStructModel) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return null;
        }
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS482S0000000_21 aFLambdaS482S0000000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        ((Number) obj2).intValue();
        FeedStructModel feedStructModel = (FeedStructModel) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return null;
        }
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.AFLambdaS482S0000000_21 r0, java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment$Config r0 = (com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment.Config) r0
            boolean r0 = r0.getOpenLynx()
            r2 = 0
            if (r0 != 0) goto L34
            if (r3 == 0) goto L32
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r3.getRenderInfoItem()
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.LIZJ()
        L29:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L34
        L31:
            return r2
        L32:
            r1 = r2
            goto L29
        L34:
            if (r3 == 0) goto L50
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r3.getRenderInfoItem()
            if (r0 == 0) goto L50
            java.lang.String r1 = r0.LIZJ()
        L40:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
            X.0YtA r2 = new X.0YtA
            com.ss.ugc.android.cachalot.core.async.Mode r0 = com.ss.ugc.android.cachalot.core.async.Mode.ON_ASYNC_THREAD
            r2.<init>(r0, r0)
            return r2
        L50:
            r1 = r2
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS482S0000000_21.invoke$14(kotlin.jvm.internal.AFLambdaS482S0000000_21, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "0") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.AFLambdaS482S0000000_21 r0, java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2 = 0
            if (r3 == 0) goto L59
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r3.getRenderInfoItem()
            if (r0 == 0) goto L59
            com.google.gson.JsonObject r1 = r0.LIZ()
            if (r1 == 0) goto L59
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L59
            int r0 = r0.getAsInt()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L59
            int r0 = r0.intValue()
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.EcomShopPageOptimizeExperiment.LIZ(r0)
            if (r0 == 0) goto L59
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.absettings.EcomShopPageOptimizeExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.discover.absettings.ShopOptimizeConfig r0 = (com.ss.android.ugc.aweme.discover.absettings.ShopOptimizeConfig) r0
            boolean r0 = r0.getOnlyParallelLynx()
            if (r0 == 0) goto L5c
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r3.getRenderInfoItem()
            if (r0 == 0) goto L5a
            java.lang.String r1 = r0.LIZIZ()
        L51:
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5c
        L59:
            return r2
        L5a:
            r1 = r2
            goto L51
        L5c:
            X.0YtA r2 = new X.0YtA
            com.ss.ugc.android.cachalot.core.async.Mode r0 = com.ss.ugc.android.cachalot.core.async.Mode.ON_ASYNC_THREAD
            r2.<init>(r0, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS482S0000000_21.invoke$8(kotlin.jvm.internal.AFLambdaS482S0000000_21, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e A[PHI: r2
      0x007e: PHI (r2v3 java.lang.Integer) = (r2v2 java.lang.Integer), (r2v5 java.lang.Integer), (r2v5 java.lang.Integer), (r2v5 java.lang.Integer) binds: [B:34:0x007b, B:23:0x0058, B:25:0x005e, B:27:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.AFLambdaS482S0000000_21 r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Number r3 = (java.lang.Number) r3
            r3.intValue()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r4
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment$Config r0 = (com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment.Config) r0
            boolean r0 = r0.getOpenLynx()
            r3 = 0
            if (r0 != 0) goto L34
            if (r4 == 0) goto L32
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r4.getRenderInfoItem()
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.LIZJ()
        L29:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L34
        L31:
            return r3
        L32:
            r1 = r3
            goto L29
        L34:
            if (r4 == 0) goto L80
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r4.getRenderInfoItem()
            if (r0 == 0) goto L80
            java.lang.String r1 = r0.LIZJ()
        L40:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
            if (r4 == 0) goto L7a
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r4.getBusinessDataItem()
            if (r0 == 0) goto L7a
            java.lang.Integer r2 = r0.getType()
        L54:
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r4.getRenderInfoItem()
            if (r0 == 0) goto L7e
            com.google.gson.JsonObject r1 = r0.LIZ()
            if (r1 == 0) goto L7e
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getAsString()
        L6c:
            boolean r0 = X.C547701y4.LIZ(r2, r0)
            if (r0 != 0) goto L31
            X.0YtA r3 = new X.0YtA
            com.ss.ugc.android.cachalot.core.async.Mode r0 = com.ss.ugc.android.cachalot.core.async.Mode.ON_ASYNC_THREAD
            r3.<init>(r0, r0)
            return r3
        L7a:
            r2 = r3
            if (r4 == 0) goto L7e
            goto L54
        L7e:
            r0 = r3
            goto L6c
        L80:
            r1 = r3
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS482S0000000_21.invoke$15(kotlin.jvm.internal.AFLambdaS482S0000000_21, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
