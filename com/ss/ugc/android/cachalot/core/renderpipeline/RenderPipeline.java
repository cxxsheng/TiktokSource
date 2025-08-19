package com.ss.ugc.android.cachalot.core.renderpipeline;

import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class RenderPipeline {
    public final String business;
    public final HashMap<String, CachalotCard.IFactory> cardFactoryMap;

    public interface IFactory {
        RenderPipeline createRenderPipeline(String str);

        String[] getBusiness();

        String getRenderType();
    }

    public abstract CachalotCard<?> createCard(CachalotContext cachalotContext, ViewGroup viewGroup, String str, String str2);

    public abstract boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, String str, Function0<Boolean> function0);

    public abstract String getCardType(JsonObject jsonObject);

    public abstract String getViewType(CachalotContext cachalotContext, JsonObject jsonObject);

    public static class DefaultFactory implements IFactory {
        public final String[] business;
        public final String renderType = "";

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public RenderPipeline createRenderPipeline(String business) {
            Intrinsics.checkNotNullParameter(business, "business");
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public String[] getBusiness() {
            return this.business;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline.IFactory
        public String getRenderType() {
            return this.renderType;
        }
    }

    public final String getBusiness() {
        return this.business;
    }

    public final HashMap<String, CachalotCard.IFactory> getCardFactoryMap() {
        return this.cardFactoryMap;
    }

    public RenderPipeline(String business, HashMap<String, CachalotCard.IFactory> cardFactoryMap) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(cardFactoryMap, "cardFactoryMap");
        this.business = business;
        this.cardFactoryMap = cardFactoryMap;
    }
}
