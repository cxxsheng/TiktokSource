package com.ss.ugc.android.cachalot.core.renderpipeline;

import X.C0Z4Q;
import X.C0ZER;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class RenderPipelineContext implements RenderPipelineManager.IContext {
    public static final Companion Companion = new Companion();
    public static final Map<String, PipelineCache> cache = new HashMap();
    public final PipelineCache pipelineCache;

    public static final class CachalotCardStub extends CachalotCard<Object> {
        public final boolean interceptMobSuccess;
        public final boolean isStub;
        public final View view;

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public void onBindData(Object obj, JSONObject jSONObject) {
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public Object onParseData(FeedStructModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public boolean getInterceptMobSuccess() {
            return this.interceptMobSuccess;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public View getView() {
            return this.view;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public boolean isStub() {
            return this.isStub;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CachalotCardStub(ViewGroup parent, CachalotContext context) {
            super(context);
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(context, "context");
            this.interceptMobSuccess = true;
            this.isStub = true;
            this.view = new View(parent.getContext());
        }
    }

    public static final class PipelineCache {
        public final String business;
        public final boolean isAllowCardReuseWithCardType;
        public final HashMap<String, HashMap<String, HashMap<String, RenderCombinedType>>> mapRenderType2ViewType2CardType2RenderCombinedType;
        public final SparseArray<RenderCombinedType> mapViewTypeInt2RenderCombinedType;
        public final HashMap<String, RenderPipeline> pipelines;

        private final int getRenderCombinedTypeSize() {
            return this.mapViewTypeInt2RenderCombinedType.size();
        }

        private final RenderCombinedType getRenderCombinedType(int i) {
            return this.mapViewTypeInt2RenderCombinedType.get(i);
        }

        private final HashMap<String, HashMap<String, RenderCombinedType>> getViewType2CardType2RenderCombinedTypeMapByRenderType(String str) {
            return this.mapRenderType2ViewType2CardType2RenderCombinedType.get(str);
        }

        private final void setRenderCombinedType(int i, RenderCombinedType renderCombinedType) {
            this.mapViewTypeInt2RenderCombinedType.put(i, renderCombinedType);
        }

        private final void setViewType2CardType2RenderCombinedTypeMapForRenderType(String str, HashMap<String, HashMap<String, RenderCombinedType>> map) {
            this.mapRenderType2ViewType2CardType2RenderCombinedType.put(str, map);
        }

        public final RenderCombinedType getCombinedTypeByRenderInfo(CachalotContext cachalotContext, RenderInfoItem renderInfo) {
            RenderCombinedType combinedTypeByRenderInfoLocked;
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
            synchronized (this) {
                combinedTypeByRenderInfoLocked = getCombinedTypeByRenderInfoLocked(cachalotContext, renderInfo);
            }
            return combinedTypeByRenderInfoLocked;
        }

        public final int getViewType(CachalotContext cachalotContext, FeedStructModel data) {
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(data, "data");
            RenderCombinedType combinedType = getCombinedType(cachalotContext, data);
            if (combinedType != null) {
                return combinedType.getViewTypeInt();
            }
            return -1;
        }

        public final RenderCombinedType getCombinedType(CachalotContext cachalotContext, FeedStructModel data) {
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(data, "data");
            RenderCombinedType renderCombinedType = (RenderCombinedType) data.store().get(RenderCombinedType.class).getData();
            if (renderCombinedType != null) {
                return renderCombinedType;
            }
            RenderInfoItem renderInfoItem = data.getRenderInfoItem();
            if (renderInfoItem == null) {
                return null;
            }
            RenderCombinedType combinedTypeByRenderInfo = getCombinedTypeByRenderInfo(cachalotContext, renderInfoItem);
            data.store().get(RenderCombinedType.class).setData(combinedTypeByRenderInfo);
            return combinedTypeByRenderInfo;
        }

        public PipelineCache(String business, boolean z) {
            Intrinsics.checkNotNullParameter(business, "business");
            this.business = business;
            this.isAllowCardReuseWithCardType = z;
            this.pipelines = new HashMap<>();
            this.mapRenderType2ViewType2CardType2RenderCombinedType = new HashMap<>();
            this.mapViewTypeInt2RenderCombinedType = new SparseArray<>();
            ServiceManager.get();
            Set<RenderPipeline.IFactory> setCom_ss_ugc_android_cachalot_core_renderpipeline_RenderPipeline$IFactory = MonsterSingleTon.com_ss_ugc_android_cachalot_core_renderpipeline_RenderPipeline$IFactory(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_ugc_android_cachalot_core_renderpipeline_RenderPipeline$IFactory, "getServices(...)");
            for (RenderPipeline.IFactory iFactory : setCom_ss_ugc_android_cachalot_core_renderpipeline_RenderPipeline$IFactory) {
                if (RenderPipelineContext.Companion.matchScene(this.business, iFactory.getBusiness())) {
                    String renderType = iFactory.getRenderType();
                    if (!this.pipelines.containsKey(renderType)) {
                        try {
                            RenderPipeline renderPipelineCreateRenderPipeline = iFactory.createRenderPipeline(this.business);
                            if (renderPipelineCreateRenderPipeline == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("createRenderPipeline failed, renderType: ");
                                sb.append(renderType);
                                CachalotALog.LJ("RenderPipeline", StringBuilderCache.release(sb));
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("createRenderPipeline succeed, renderType: ");
                                sb2.append(renderType);
                                CachalotALog.LJ("RenderPipeline", StringBuilderCache.release(sb2));
                                this.pipelines.put(renderType, renderPipelineCreateRenderPipeline);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.u.a.cac.co.ren2.ren7", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }
            ServiceManager.get();
            Set<CachalotCard.IFactory> setCom_ss_ugc_android_cachalot_core_renderpipeline_CachalotCard$IFactory = MonsterSingleTon.com_ss_ugc_android_cachalot_core_renderpipeline_CachalotCard$IFactory(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_ugc_android_cachalot_core_renderpipeline_CachalotCard$IFactory, "getServices(...)");
            for (CachalotCard.IFactory iFactory2 : setCom_ss_ugc_android_cachalot_core_renderpipeline_CachalotCard$IFactory) {
                RenderPipeline renderPipeline = this.pipelines.get(iFactory2.getRenderType());
                if (renderPipeline != null && RenderPipelineContext.Companion.matchScene(this.business, iFactory2.getBusiness())) {
                    HashMap<String, CachalotCard.IFactory> cardFactoryMap = renderPipeline.getCardFactoryMap();
                    if (!cardFactoryMap.containsKey(iFactory2.getCardType())) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("put cardType provider for ");
                        sb3.append(iFactory2.getCardType());
                        CachalotALog.LJ("RenderPipeline", StringBuilderCache.release(sb3));
                        cardFactoryMap.put(iFactory2.getCardType(), iFactory2);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType getCombinedTypeByRenderInfoLocked(com.ss.ugc.android.cachalot.core.CachalotContext r11, com.ss.ugc.android.cachalot.core.model.RenderInfoItem r12) {
            /*
                r10 = this;
                java.lang.String r9 = r12.LIZJ()
                r1 = 0
                if (r9 != 0) goto L8
                return r1
            L8:
                java.util.HashMap<java.lang.String, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline> r0 = r10.pipelines
                java.lang.Object r5 = r0.get(r9)
                com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline r5 = (com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline) r5
                if (r5 != 0) goto L13
                return r1
            L13:
                com.google.gson.JsonObject r0 = r12.LIZ()
                java.lang.String r6 = r5.getCardType(r0)
                com.google.gson.JsonObject r0 = r12.LIZ()
                java.lang.String r7 = r5.getViewType(r11, r0)
                java.util.HashMap r4 = r10.getViewType2CardType2RenderCombinedTypeMapByRenderType(r9)
                java.lang.String r2 = "RenderPipeline"
                if (r4 != 0) goto L46
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "createRenderTypeMap for "
                r1.append(r0)
                r1.append(r9)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.ugc.android.cachalot.core.util.CachalotALog.LJ(r2, r0)
                r10.setViewType2CardType2RenderCombinedTypeMapForRenderType(r9, r4)
            L46:
                java.lang.Object r3 = r4.get(r7)
                java.util.HashMap r3 = (java.util.HashMap) r3
                if (r3 != 0) goto L69
                java.util.HashMap r3 = new java.util.HashMap
                r3.<init>()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "createViewTypeMap for "
                r1.append(r0)
                r1.append(r7)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.ugc.android.cachalot.core.util.CachalotALog.LJ(r2, r0)
                r4.put(r7, r3)
            L69:
                java.lang.Object r4 = r3.get(r6)
                com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType r4 = (com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType) r4
                boolean r0 = r10.isAllowCardReuseWithCardType
                if (r0 == 0) goto Lab
                if (r4 != 0) goto Lea
                boolean r0 = r3.isEmpty()
                r0 = r0 ^ 1
                if (r0 == 0) goto Lad
                java.util.Set r4 = r3.keySet()
                java.lang.String r0 = "<get-keys>(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                boolean r0 = r4.isEmpty()
                r0 = r0 ^ 1
                if (r0 == 0) goto Lad
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "reuseWithCardType: "
                r1.append(r0)
                r1.append(r6)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.ugc.android.cachalot.core.util.CachalotALog.LJ(r2, r0)
                java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r4)
                java.lang.Object r4 = r3.get(r0)
                com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType r4 = (com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType) r4
            Lab:
                if (r4 != 0) goto Lea
            Lad:
                com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType r4 = new com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType
                int r8 = r10.getRenderCombinedTypeSize()
                r4.<init>(r5, r6, r7, r8, r9)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "putCardTypeMapping for "
                r1.append(r0)
                r1.append(r6)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.ugc.android.cachalot.core.util.CachalotALog.LJ(r2, r0)
                r3.put(r6, r4)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "putViewTypeIntMapping for "
                r1.append(r0)
                int r0 = r4.getViewTypeInt()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.ugc.android.cachalot.core.util.CachalotALog.LJ(r2, r0)
                int r0 = r4.getViewTypeInt()
                r10.setRenderCombinedType(r0, r4)
            Lea:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineContext.PipelineCache.getCombinedTypeByRenderInfoLocked(com.ss.ugc.android.cachalot.core.CachalotContext, com.ss.ugc.android.cachalot.core.model.RenderInfoItem):com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType");
        }

        public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, int i, Function0<Boolean> canContinue) {
            String cardType;
            RenderPipeline pipeline;
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(canContinue, "canContinue");
            RenderCombinedType renderCombinedType = getRenderCombinedType(i);
            if (renderCombinedType == null || (cardType = renderCombinedType.getCardType()) == null || (pipeline = renderCombinedType.getPipeline()) == null) {
                return false;
            }
            return pipeline.doAsyncPreloadBeforeCreateCard(cachalotContext, cardType, canContinue);
        }

        public final CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup parent, int i, boolean z) {
            String renderType;
            CachalotCard<?> cachalotCardCreateCard;
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            String business = this.business;
            Intrinsics.checkNotNullParameter(business, "business");
            CachalotEvent event = C0Z4Q.LIZJ("cachalot_card_create", business, 4);
            RenderCombinedType renderCombinedType = getRenderCombinedType(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createCard, viewType: ");
            sb.append(i);
            sb.append(", combinedType.hashCode: ");
            sb.append(System.identityHashCode(renderCombinedType));
            CachalotALog.LJ("RenderPipeline", StringBuilderCache.release(sb));
            if (renderCombinedType != null) {
                renderType = renderCombinedType.getRenderType();
            } else {
                renderType = null;
            }
            ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(new C0ZER(null, renderType, null, null, cachalotContext.LIZLLL, cachalotContext.LIZIZ, null), 275);
            try {
                if (renderCombinedType == null) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    event.LIZIZ.LJIILJJIL(2, 4, "type_not_found");
                    CachalotEventServiceImpl.LJ().LIZLLL(event);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("combinedType == null, viewType = ");
                    sb2.append(i);
                    aLambdaS905S0100000_21.invoke(new Throwable(StringBuilderCache.release(sb2)));
                    return null;
                }
                C0Z4Q.LIZIZ(event, renderCombinedType);
                RenderPipeline pipeline = renderCombinedType.getPipeline();
                if (pipeline != null && (cachalotCardCreateCard = pipeline.createCard(cachalotContext, parent, renderCombinedType.getCardType(), renderCombinedType.getViewType())) != null) {
                    cachalotCardCreateCard.setRenderCombinedType$cachalot_core_release(renderCombinedType);
                    C0Z4Q.LJFF(event);
                    return cachalotCardCreateCard;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("card == null, combinedType = ");
                sb3.append(renderCombinedType);
                aLambdaS905S0100000_21.invoke(new Throwable(StringBuilderCache.release(sb3)));
                C0Z4Q.LIZLLL(event);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.a.cac.co.ren2.ren7", "ccar", "java/lang/Throwable", ProfileManager.VERSION);
                if (!z) {
                    aLambdaS905S0100000_21.invoke(th);
                    C0Z4Q.LJI(event, th);
                    return null;
                }
                throw th;
            }
        }
    }

    public static final class Companion {
        public final boolean matchScene(String business, String[] strArr) {
            Intrinsics.checkNotNullParameter(business, "business");
            if (strArr == null) {
                return true;
            }
            for (String str : strArr) {
                if (Intrinsics.areEqual(str, business)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext
    public RenderCombinedType getCombinedType(CachalotContext cachalotContext, FeedStructModel data) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(data, "data");
        RenderCombinedType combinedType = this.pipelineCache.getCombinedType(cachalotContext, data);
        if (combinedType == null) {
            return new RenderCombinedType(null, null, null, -1, null);
        }
        return combinedType;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext
    public RenderCombinedType getCombinedTypeByRenderInfo(CachalotContext cachalotContext, RenderInfoItem renderInfo) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        RenderCombinedType combinedTypeByRenderInfo = this.pipelineCache.getCombinedTypeByRenderInfo(cachalotContext, renderInfo);
        if (combinedTypeByRenderInfo == null) {
            return new RenderCombinedType(null, null, null, -1, null);
        }
        return combinedTypeByRenderInfo;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext
    public int getViewType(CachalotContext cachalotContext, FeedStructModel data) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(data, "data");
        return this.pipelineCache.getViewType(cachalotContext, data);
    }

    public RenderPipelineContext(String business, boolean z) {
        PipelineCache pipelineCache;
        Intrinsics.checkNotNullParameter(business, "business");
        Map<String, PipelineCache> map = cache;
        synchronized (map) {
            pipelineCache = map.get(business);
            if (pipelineCache == null) {
                pipelineCache = new PipelineCache(business, z);
                map.put(business, pipelineCache);
            }
        }
        this.pipelineCache = pipelineCache;
    }

    public final CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup parent, FeedStructModel data) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        return RenderPipelineManager.IContext.DefaultImpls.createCard$default(this, cachalotContext, parent, getViewType(cachalotContext, data), false, 8, null);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext
    public boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, int i, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        return this.pipelineCache.doAsyncPreloadBeforeCreateCard(cachalotContext, i, canContinue);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext
    public CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup parent, RenderCombinedType combinedType) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(combinedType, "combinedType");
        return RenderPipelineManager.IContext.DefaultImpls.createCard$default(this, cachalotContext, parent, combinedType.getViewTypeInt(), false, 8, null);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext
    public CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup parent, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        CachalotCard<?> cachalotCardCreateCard = this.pipelineCache.createCard(cachalotContext, parent, i, z);
        if (cachalotCardCreateCard == null) {
            cachalotCardCreateCard = new CachalotCardStub(parent, cachalotContext);
            cachalotCardCreateCard.setHasError(true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderPipelineContext createCard: viewType=");
        sb.append(i);
        sb.append(" card=");
        sb.append(cachalotCardCreateCard);
        CachalotALog.LJ("RenderPipeline", StringBuilderCache.release(sb));
        return cachalotCardCreateCard;
    }
}
