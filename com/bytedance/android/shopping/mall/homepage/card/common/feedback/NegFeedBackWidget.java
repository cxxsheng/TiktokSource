package com.bytedance.android.shopping.mall.homepage.card.common.feedback;

import X.C589700Mxp;
import X.C591310N1a;
import X.C591350N1e;
import X.C591400N1j;
import X.C591410N1k;
import X.C591650N2i;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S0101000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class NegFeedBackWidget {
    public final BaseViewHolder LIZ;
    public final int LIZIZ;
    public FeedbackView LIZJ;
    public final String LIZLLL;
    public final C591400N1j LJ;

    public abstract void LIZLLL(FeedbackView feedbackView);

    public final void LIZ() {
        FeedbackView feedbackView = this.LIZJ;
        if (feedbackView != null) {
            LIZLLL(feedbackView);
        }
        this.LIZJ = null;
        ECEventCenter.unregisterJsEventSubscriber("negfeedback_hide_notification", this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0N1j] */
    public NegFeedBackWidget(BaseViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = viewHolder;
        this.LIZIZ = 2;
        this.LIZLLL = "";
        this.LJ = new ECJsEventSubscriber() { // from class: X.0N1j
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                NegFeedBackWidget negFeedBackWidget = this.LIZ;
                negFeedBackWidget.onReceiveFeedbackGlobalEvent(negFeedBackWidget.LIZ, jsEvent);
            }
        };
    }

    public void LIZIZ(FeedbackData feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        BaseViewHolder baseViewHolder = this.LIZ;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ToolsKt.LJIJJLI(baseViewHolder, "click_ecom_similar", "c9582.d1455", C591650N2i.LIZIZ(baseViewHolder, feedbackData), null);
    }

    public final void LJ(C591410N1k config) {
        Integer numValueOf;
        IDataResolver iDataResolver;
        Intrinsics.checkNotNullParameter(config, "config");
        ECEventCenter eCEventCenter = ECEventCenter.LIZ;
        ECEventCenter.registerJsEventSubscriber$default("negfeedback_hide_notification", this.LJ, config.LIZ, 0L, null, 24, null);
        AbilityManager abilityManager = this.LIZ.getAbilityManager();
        if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
            numValueOf = Integer.valueOf(iDataResolver.getIndexInSectionByPosition(this.LIZ.getAdapterPosition()));
        } else {
            numValueOf = null;
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "negfeedback_hide_notification", config.LIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("triggerBy", 2), TuplesKt.to("index", numValueOf)), false, false));
        this.LIZJ = ((C591310N1a) this).LJFF;
        LIZJ(this.LIZ, new ALambdaS487S0200000_14(this, config, 55));
    }

    public static void LIZJ(BaseViewHolder baseViewHolder, Function1 function1) {
        Object cachedApiResponse = baseViewHolder.getCachedApiResponse("negfeedback", null, null, null);
        if (cachedApiResponse != null) {
            try {
                FeedbackData feedbackData = (FeedbackData) C591350N1e.LIZIZ(cachedApiResponse.toString(), FeedbackData.class);
                Intrinsics.checkNotNull(feedbackData);
                function1.invoke(feedbackData);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.fee2.neg", "qfeed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void onReceiveFeedbackGlobalEvent(BaseViewHolder baseViewHolder, ECJs2NativeEvent eCJs2NativeEvent) {
        Object objLJ;
        int iIntValue;
        IDataResolver iDataResolver;
        Integer numValueOf;
        Integer num;
        Integer num2;
        Map<String, Object> params = eCJs2NativeEvent.getParams();
        int iIntValue2 = -1;
        Object objLJ2 = null;
        if (params != null) {
            objLJ = C589700Mxp.LJ(-1, "index", params);
        } else {
            objLJ = null;
        }
        if ((objLJ instanceof Integer) && (num2 = (Integer) objLJ) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        Map<String, Object> params2 = eCJs2NativeEvent.getParams();
        if (params2 != null) {
            objLJ2 = C589700Mxp.LJ(-1, "triggerBy", params2);
        }
        if ((objLJ2 instanceof Integer) && (num = (Integer) objLJ2) != null) {
            iIntValue2 = num.intValue();
        }
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null && (numValueOf = Integer.valueOf(iDataResolver.getIndexInSectionByPosition(baseViewHolder.getAdapterPosition()))) != null && numValueOf.intValue() == iIntValue) {
            return;
        }
        LIZ();
        LIZJ(baseViewHolder, new ALambdaS118S0101000_14(iIntValue2, baseViewHolder, 1));
    }
}
