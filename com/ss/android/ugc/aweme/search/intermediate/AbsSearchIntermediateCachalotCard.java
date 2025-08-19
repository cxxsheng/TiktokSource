package com.ss.android.ugc.aweme.search.intermediate;

import X.AbstractC893690Yuy;
import X.C0Z1L;
import X.C891880Ys3;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class AbsSearchIntermediateCachalotCard extends AbstractC893690Yuy<DynamicCardData> {
    public final Lazy b;

    @Override // X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJJLIIIJILLIZJL();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0Z1L c0z1l = (C0Z1L) this.b.getValue();
        if (c0z1l != null) {
            c0z1l.LIZIZ(new ALambdaS905S0100000_21(this, 194));
        }
    }

    public final void LJJLIIIJILLIZJL() {
        C0Z1L c0z1l = (C0Z1L) this.b.getValue();
        if (c0z1l != null) {
            c0z1l.LIZIZ(new ALambdaS905S0100000_21(this, 191));
        }
        if (getHasError()) {
            C0Z1L c0z1l2 = (C0Z1L) this.b.getValue();
            if (c0z1l2 != null) {
                c0z1l2.LIZIZ(new ALambdaS905S0100000_21(this, 192));
                return;
            }
            return;
        }
        C0Z1L c0z1l3 = (C0Z1L) this.b.getValue();
        if (c0z1l3 != null) {
            c0z1l3.LIZIZ(new ALambdaS905S0100000_21(this, 193));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSearchIntermediateCachalotCard(CachalotContext cachalotContext) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 981));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final Object onParseData(FeedStructModel model) {
        Object data;
        Object objFromJson;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        DynamicCardData dynamicCardData;
        LinkedTreeMap linkedTreeMap;
        Intrinsics.checkNotNullParameter(model, "model");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#onParseData");
        }
        try {
            BusinessDataItem businessDataItem = model.getBusinessDataItem();
            Object data2 = null;
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if (!(data instanceof LinkedTreeMap) || (linkedTreeMap = (LinkedTreeMap) data) == null) {
                objFromJson = null;
            } else {
                Gson gson = RenderPipelineManager.INSTANCE.getGson();
                objFromJson = gson.fromJson(gson.toJsonTree(linkedTreeMap), (Class<Object>) DynamicCardData.class);
            }
            BusinessDataItem businessDataItem2 = model.getBusinessDataItem();
            if (businessDataItem2 != null) {
                data2 = businessDataItem2.getData();
            }
            if ((data2 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data2) != null) {
                objFromJson = dynamicCardData;
            }
            DynamicCardData dynamicCardData2 = (DynamicCardData) objFromJson;
            if (dynamicCardData2 != null && (renderInfoItem = model.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
                C891880Ys3.LIZ(jsonObjectLIZ, dynamicCardData2);
            }
            return (DynamicCardData) objFromJson;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#onParseData");
            }
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindFinish(cachalotEvent, model, obj);
        if (getView().isAttachedToWindow()) {
            LJJLIIIJILLIZJL();
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindStart(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindStart(cachalotEvent, model, obj);
        C0Z1L c0z1l = (C0Z1L) this.b.getValue();
        if (c0z1l != null) {
            c0z1l.LIZIZ(new ALambdaS494S0200000_21(model, this, 60));
        }
    }
}
