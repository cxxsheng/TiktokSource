package com.ss.ugc.android.cachalot.common.renderpipeline;

import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SimpleRenderPipeline extends RenderPipeline {

    public static final class LynxRenderPipelineFactory extends RenderPipeline.DefaultFactory {
        public static volatile LynxRenderPipelineFactory LIZIZ;
        public final String LIZ = ProfileManager.VERSION;

        public static LynxRenderPipelineFactory LIZ() {
            if (LIZIZ == null) {
                synchronized (LynxRenderPipelineFactory.class) {
                    if (LIZIZ == null) {
                        LIZIZ = new LynxRenderPipelineFactory();
                    }
                }
            }
            return LIZIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.DefaultFactory, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public final String getRenderType() {
            return this.LIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.DefaultFactory, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public final RenderPipeline createRenderPipeline(String business) {
            Intrinsics.checkNotNullParameter(business, "business");
            return new SimpleRenderPipeline(business);
        }
    }

    public static final class NativeRenderPipelineFactory extends RenderPipeline.DefaultFactory {
        public static volatile NativeRenderPipelineFactory LIZIZ;
        public final String LIZ = "0";

        public static NativeRenderPipelineFactory LIZ() {
            if (LIZIZ == null) {
                synchronized (NativeRenderPipelineFactory.class) {
                    if (LIZIZ == null) {
                        LIZIZ = new NativeRenderPipelineFactory();
                    }
                }
            }
            return LIZIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.DefaultFactory, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public final String getRenderType() {
            return this.LIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.DefaultFactory, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public final RenderPipeline createRenderPipeline(String business) {
            Intrinsics.checkNotNullParameter(business, "business");
            return new SimpleRenderPipeline(business);
        }
    }

    public static final class WebViewRenderPipelineFactory extends RenderPipeline.DefaultFactory {
        public static volatile WebViewRenderPipelineFactory LIZIZ;
        public final String LIZ = "2";

        public static WebViewRenderPipelineFactory LIZ() {
            if (LIZIZ == null) {
                synchronized (WebViewRenderPipelineFactory.class) {
                    if (LIZIZ == null) {
                        LIZIZ = new WebViewRenderPipelineFactory();
                    }
                }
            }
            return LIZIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.DefaultFactory, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public final String getRenderType() {
            return this.LIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.DefaultFactory, com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public final RenderPipeline createRenderPipeline(String business) {
            Intrinsics.checkNotNullParameter(business, "business");
            return new SimpleRenderPipeline(business);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleRenderPipeline(String business) {
        super(business, new HashMap());
        Intrinsics.checkNotNullParameter(business, "business");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline
    public final String getCardType(JsonObject jsonObject) {
        JsonElement jsonElement;
        if (jsonObject != null && (jsonElement = jsonObject.get("type")) != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        CachalotCard.IFactory iFactory = getCardFactoryMap().get(getCardType(jsonObject));
        if (iFactory != null) {
            return iFactory.getViewType(cachalotContext, jsonObject);
        }
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline
    public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, String cardType, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        CachalotCard.IFactory iFactory = getCardFactoryMap().get(cardType);
        if (iFactory != null) {
            return iFactory.doAsyncPreloadBeforeCreateCard(cachalotContext, canContinue);
        }
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline
    public final CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup parent, String str, String str2) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        CachalotCard.IFactory iFactory = getCardFactoryMap().get(str);
        if (iFactory != null) {
            return iFactory.createRenderableCard(cachalotContext, parent, str2);
        }
        return null;
    }
}
