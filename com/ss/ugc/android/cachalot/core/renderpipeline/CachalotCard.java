package com.ss.ugc.android.cachalot.core.renderpipeline;

import X.C0Z1H;
import X.C0Z1I;
import X.C0Z4Q;
import X.C0ZER;
import X.C893910YvK;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class CachalotCard<Data> implements ICardLocationHelper, ICachalotCard, ItemEffectiveExposureListener {
    public static final Companion Companion = new Companion();
    public int assignmentPosition;
    public CardBindInfo bindInfo;
    public int bindPosition;
    public ICardLocationHelper cardLocationHelper;
    public final CachalotContext context;
    public boolean hasError;
    public FeedCardHost host;
    public final boolean interceptMobSuccess;
    public final boolean isStub;
    public FeedStructModel model;
    public RenderCombinedType renderCombinedType;

    public static final class Companion {
    }

    public interface IFactory {

        public static final class DefaultImpls {
            public static boolean doAsyncPreloadBeforeCreateCard(IFactory iFactory, CachalotContext cachalotContext, Function0<Boolean> canContinue) {
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                Intrinsics.checkNotNullParameter(canContinue, "canContinue");
                return false;
            }
        }

        CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup viewGroup, String str);

        boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> function0);

        String[] getBusiness();

        String getCardType();

        String getRenderType();

        String getViewType(CachalotContext cachalotContext, JsonObject jsonObject);
    }

    public void afterAsyncBind() {
    }

    public void afterPreBind() {
    }

    public void afterPreBindOnMainThread() {
    }

    public String getCardTypeName() {
        return null;
    }

    public abstract View getView();

    public void onAttachedToWindow() {
    }

    public void onBindAfterPreBind(boolean z) {
    }

    public abstract void onBindData(Data data, JSONObject jSONObject);

    public void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Data data) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void onBindStart(CachalotEvent cachalotEvent, FeedStructModel model, Data data) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void onBindUi(Data data) {
    }

    public void onEffectiveHide(float f, int i) {
    }

    public void onEffectiveShow(float f, int i) {
    }

    public void onEffectiveShowByHeight(float f, int i) {
    }

    public void onListScrollStart() {
    }

    public void onListScrollStop() {
    }

    public abstract Data onParseData(FeedStructModel feedStructModel);

    public void onPreBind(Trigger trigger) {
    }

    public void onViewRecycled() {
    }

    public static class DefaultFactory implements IFactory {
        public final String[] business;
        public final String cardType;
        public final String renderType = "";

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public String[] getBusiness() {
            return this.business;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public String getCardType() {
            return this.cardType;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public String getRenderType() {
            return this.renderType;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> function0) {
            return IFactory.DefaultImpls.doAsyncPreloadBeforeCreateCard(this, cachalotContext, function0);
        }
    }

    public final int getAssignmentPosition() {
        return this.assignmentPosition;
    }

    public final CardBindInfo getBindInfo() {
        return this.bindInfo;
    }

    public final CachalotContext getContext() {
        return this.context;
    }

    public boolean getHasError() {
        return this.hasError;
    }

    public final FeedCardHost getHost() {
        return this.host;
    }

    public boolean getInterceptMobSuccess() {
        return this.interceptMobSuccess;
    }

    public final RenderCombinedType getRenderCombinedType() {
        return this.renderCombinedType;
    }

    public boolean isStub() {
        return this.isStub;
    }

    public void onDetachedFromWindow() {
        setHasError(false);
    }

    public final int getBindPosition() {
        int adapterPosition;
        FeedCardHost feedCardHost = this.host;
        if (feedCardHost != null && (adapterPosition = feedCardHost.getAdapterPosition()) > -1) {
            return adapterPosition;
        }
        return this.assignmentPosition;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public int getCardBottom() {
        return getCardLocationHelper().getCardBottom();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public int getCardLeft() {
        return getCardLocationHelper().getCardLeft();
    }

    public final ICardLocationHelper getCardLocationHelper() {
        ICardLocationHelper iCardLocationHelper = this.cardLocationHelper;
        if (iCardLocationHelper != null) {
            return iCardLocationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardLocationHelper");
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public int getCardRight() {
        return getCardLocationHelper().getCardRight();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public int getCardTop() {
        return getCardLocationHelper().getCardTop();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public int getContainerBottom() {
        return getCardLocationHelper().getContainerBottom();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper
    public int getContainerTop() {
        return getCardLocationHelper().getContainerTop();
    }

    public final FeedStructModel getModel() {
        FeedStructModel feedStructModel = this.model;
        if (feedStructModel != null) {
            return feedStructModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public final RenderInfoItem getRenderInfo() {
        if (this.model != null) {
            return getModel().getRenderInfoItem();
        }
        return null;
    }

    public final void setAssignmentPosition(int i) {
        this.assignmentPosition = i;
    }

    public final void setBindInfo(CardBindInfo cardBindInfo) {
        this.bindInfo = cardBindInfo;
    }

    public final void setBindPosition(int i) {
        this.bindPosition = i;
    }

    public void setHasError(boolean z) {
        this.hasError = z;
    }

    public final void setHost(FeedCardHost feedCardHost) {
        this.host = feedCardHost;
    }

    public final void setRenderCombinedType$cachalot_core_release(RenderCombinedType renderCombinedType) {
        this.renderCombinedType = renderCombinedType;
    }

    public final void setCardLocationHelper(ICardLocationHelper iCardLocationHelper) {
        Intrinsics.checkNotNullParameter(iCardLocationHelper, "<set-?>");
        this.cardLocationHelper = iCardLocationHelper;
    }

    public final void setModel(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<set-?>");
        this.model = feedStructModel;
    }

    public CachalotCard(CachalotContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public int onCardBindError(FeedStructModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ICachalotDowngrade iCachalotDowngrade = C0Z1H.LIZ;
        if (C0Z1H.LIZIZ != 1) {
            return 0;
        }
        C0Z1I parent = model.getParent();
        if (parent != null) {
            parent.removeChild(model, false);
        }
        return 1;
    }

    private final Data parseData(FeedStructModel feedStructModel) {
        CachalotEvent cachalotEventLIZJ = C0Z4Q.LIZJ("cachalot_card_parse", null, 6);
        try {
            C0Z4Q.LIZ(cachalotEventLIZJ, this);
            Data dataOnParseData = onParseData(feedStructModel);
            if (dataOnParseData != null) {
                C0Z4Q.LJFF(cachalotEventLIZJ);
                return dataOnParseData;
            }
            C0Z4Q.LIZLLL(cachalotEventLIZJ);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.cac.co.ren2.cac7", "pad", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z4Q.LJI(cachalotEventLIZJ, th);
            return null;
        }
    }

    public JSONObject onParseLog(FeedStructModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        JsonObject log = model.getLog();
        if (log != null) {
            String string = log.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onParseLog, feedStructModel: ");
            sb.append(System.identityHashCode(model));
            sb.append(", log: ");
            sb.append(string);
            CachalotALog.LJ("CachalotCard", StringBuilderCache.release(sb));
            return new JSONObject(string);
        }
        return new JSONObject();
    }

    public void monitorSuccess(FeedStructModel model, int i, CachalotEvent cachalotEvent) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        C0Z4Q.LJFF(cachalotEvent);
        ICachalotDowngrade iCachalotDowngrade = C0Z1H.LIZ;
        FeedModel feedModel = model.getFeedModel();
        String dataId = model.getDataId();
        CachalotContext cachalotContext = this.context;
        C0ZER cardInfo = C0Z1H.LIZ(feedModel, dataId, cachalotContext.LIZIZ, cachalotContext.LIZLLL, Integer.valueOf(i), null);
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        ICachalotDowngrade iCachalotDowngrade2 = C0Z1H.LIZ;
        if (iCachalotDowngrade2 != null) {
            iCachalotDowngrade2.LIZIZ(cardInfo);
        }
    }

    public void monitorError(FeedStructModel model, int i, CachalotEvent cachalotEvent, Throwable th) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(th, "th");
        C0Z4Q.LJI(cachalotEvent, th);
        ICachalotDowngrade iCachalotDowngrade = C0Z1H.LIZ;
        FeedModel feedModel = model.getFeedModel();
        String dataId = model.getDataId();
        CachalotContext cachalotContext = this.context;
        C0Z1H.LIZIZ(C0Z1H.LIZ(feedModel, dataId, cachalotContext.LIZIZ, cachalotContext.LIZLLL, Integer.valueOf(i), null), CameraPositionSearchWaitTime.DEFAULT, C0Z1H.LIZIZ, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(FeedStructModel model, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData, feedStructModel: ");
        sb.append(System.identityHashCode(model));
        sb.append(", position: ");
        sb.append(i);
        sb.append(", this: ");
        sb.append(this);
        CachalotALog.LJ("CachalotCard", StringBuilderCache.release(sb));
        setModel(model);
        if (isStub() && getHasError()) {
            onCardBindError(model);
            return;
        }
        setHasError(false);
        this.assignmentPosition = i;
        String simpleName = null;
        CachalotEvent cachalotEventLIZJ = C0Z4Q.LIZJ("cachalot_card_bind", null, 6);
        cachalotEventLIZJ.LIZLLL = new C893910YvK();
        try {
            C0Z4Q.LIZ(cachalotEventLIZJ, this);
            RenderCache renderCache = model.store().get("data");
            if (renderCache.getData() == null) {
                renderCache.setData(parseData(model));
            }
            RenderCache renderCache2 = model.store().get("logData");
            if (((JSONObject) renderCache2.getData()) == null) {
                renderCache2.setData(onParseLog(model));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            onBindStart(cachalotEventLIZJ, model, renderCache.getData());
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            CardBindInfo cardBindInfo = this.bindInfo;
            if (cardBindInfo != null) {
                cardBindInfo.setOnBindStartCost(jCurrentTimeMillis2);
            }
            onBindUi(renderCache.getData());
            StringBuilder sb2 = new StringBuilder("onBindData, data.type: ");
            Object data = renderCache.getData();
            if (data != null) {
                simpleName = data.getClass().getSimpleName();
            }
            sb2.append(simpleName);
            CachalotALog.LJ("CachalotCard", sb2.toString());
            onBindData(renderCache.getData(), (JSONObject) renderCache2.getData());
            if (!getInterceptMobSuccess()) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                onBindFinish(cachalotEventLIZJ, model, renderCache.getData());
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                CardBindInfo cardBindInfo2 = this.bindInfo;
                if (cardBindInfo2 != null) {
                    cardBindInfo2.setOnBindFinishCost(jCurrentTimeMillis4);
                }
                if (z2) {
                    monitorSuccess(model, i, cachalotEventLIZJ);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.cac.co.ren2.cac7", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            if (!z) {
                setHasError(true);
                if (z2 && !getInterceptMobSuccess()) {
                    monitorError(model, i, cachalotEventLIZJ, th);
                }
                onCardBindError(model);
                return;
            }
            throw th;
        }
    }

    public static /* synthetic */ void bind$default(CachalotCard cachalotCard, FeedStructModel feedStructModel, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                z2 = true;
            }
            cachalotCard.bind(feedStructModel, i, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bind");
    }
}
