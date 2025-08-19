package com.ss.ugc.android.cachalot.core.renderpipeline;

import android.view.ViewGroup;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class RenderPipelineManager {
    public static final RenderPipelineManager INSTANCE = new RenderPipelineManager();
    public static final Lazy gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(656));

    public final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    public final IContext build(String business, String containerName) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        return CachalotEventServiceImpl.LJ().LIZJ(business, containerName);
    }

    public interface IContext {
        CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup viewGroup, int i, boolean z);

        CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup viewGroup, RenderCombinedType renderCombinedType);

        boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, int i, Function0<Boolean> function0);

        RenderCombinedType getCombinedType(CachalotContext cachalotContext, FeedStructModel feedStructModel);

        RenderCombinedType getCombinedTypeByRenderInfo(CachalotContext cachalotContext, RenderInfoItem renderInfoItem);

        int getViewType(CachalotContext cachalotContext, FeedStructModel feedStructModel);

        public static final class DefaultImpls {
            public static /* synthetic */ CachalotCard createCard$default(IContext iContext, CachalotContext cachalotContext, ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
                if (obj == null) {
                    if ((i2 & 8) != 0) {
                        z = false;
                    }
                    return iContext.createCard(cachalotContext, viewGroup, i, z);
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCard");
            }
        }
    }
}
