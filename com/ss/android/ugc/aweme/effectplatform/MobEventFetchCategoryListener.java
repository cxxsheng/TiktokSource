package com.ss.android.ugc.aweme.effectplatform;

import X.C1370260leX;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MobEventFetchCategoryListener implements IFetchCategoryEffectListener {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IFetchCategoryEffectListener LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Stopwatch LJIIIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
    public final void onFail(ExceptionResult exceptionResult) {
        long jElapsed = this.LJIIIZ.elapsed(TimeUnit.MILLISECONDS);
        IFetchCategoryEffectListener iFetchCategoryEffectListener = this.LJ;
        if (iFetchCategoryEffectListener != null) {
            iFetchCategoryEffectListener.onFail(exceptionResult);
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new ALambdaS38S0200100_29(this, jElapsed, exceptionResult, 2));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(CategoryPageModel categoryPageModel) {
        final boolean zIsCache;
        final String categoryKey;
        final int cursor;
        CategoryEffectModel categoryEffects;
        CategoryEffectModel categoryEffects2;
        CategoryEffectModel category_effects;
        CategoryPageModel categoryPageModel2 = categoryPageModel;
        final long jElapsed = this.LJIIIZ.elapsed(TimeUnit.MILLISECONDS);
        IFetchCategoryEffectListener iFetchCategoryEffectListener = this.LJ;
        if (iFetchCategoryEffectListener != null) {
            iFetchCategoryEffectListener.onSuccess(categoryPageModel2);
        }
        if (this.LJI) {
            if (categoryPageModel2 != null && (category_effects = categoryPageModel2.getCategory_effects()) != null) {
                zIsCache = category_effects.isCache();
            } else {
                zIsCache = false;
            }
        } else {
            zIsCache = this.LJFF;
        }
        if (categoryPageModel2 == null || (categoryEffects2 = categoryPageModel2.getCategoryEffects()) == null || (categoryKey = categoryEffects2.getCategoryKey()) == null) {
            categoryKey = this.LIZIZ;
        }
        if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
            cursor = categoryEffects.getCursor();
        } else {
            cursor = this.LIZLLL + this.LIZJ;
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.effectplatform.MobEventFetchCategoryListener.onSuccess.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("api_type", C1370260leX.LIZ(MobEventFetchCategoryListener.this.LIZ));
                creativeMobEvent.appendParam("duration", jElapsed);
                creativeMobEvent.appendParam("status", 0);
                creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(zIsCache));
                creativeMobEvent.appendParam("page_fetch", Boolean.valueOf(MobEventFetchCategoryListener.this.LJII));
                creativeMobEvent.appendParam("category_key", categoryKey);
                creativeMobEvent.appendParam("already_load_cursor", cursor);
                Map<String, String> map = MobEventFetchCategoryListener.this.LJIIIIZZ;
                if (map != null) {
                    creativeMobEvent.appendParam("is_ai_recommend", Boolean.valueOf(map.keySet().contains("video_uri")));
                    creativeMobEvent.appendParam("duration_before_fetch", map.get("duration_before_fetch"));
                }
                return Unit.INSTANCE;
            }
        });
    }

    public MobEventFetchCategoryListener(String panel, String category, int i, int i2, IFetchCategoryEffectListener iFetchCategoryEffectListener, boolean z, boolean z2, boolean z3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = panel;
        this.LIZIZ = category;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = iFetchCategoryEffectListener;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = map;
        Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        Intrinsics.checkNotNullExpressionValue(stopwatchCreateStarted, "createStarted(...)");
        this.LJIIIZ = stopwatchCreateStarted;
    }
}
