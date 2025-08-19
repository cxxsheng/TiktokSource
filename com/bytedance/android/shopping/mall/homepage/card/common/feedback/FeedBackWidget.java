package com.bytedance.android.shopping.mall.homepage.card.common.feedback;

import X.C589700Mxp;
import X.C591350N1e;
import X.C591430N1m;
import X.C591650N2i;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedConstraintLayout;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S0100001_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FeedBackWidget {
    public final BaseViewHolder LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public FeedbackView LIZLLL;
    public Boolean LJ;
    public final C591430N1m LJFF;

    public final void LIZIZ() {
        ViewGroup viewGroup;
        FeedbackView feedbackView = this.LIZLLL;
        if (feedbackView == null) {
            return;
        }
        ViewParent parent = feedbackView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZLLL);
        }
        this.LIZLLL = null;
        ECEventCenter.unregisterJsEventSubscriber("negfeedback_hide_notification", this.LJFF);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0N1m] */
    public FeedBackWidget(int i, BaseViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = viewHolder;
        this.LIZIZ = i;
        this.LIZJ = "";
        this.LJFF = new ECJsEventSubscriber() { // from class: X.0N1m
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                FeedBackWidget feedBackWidget = this.LIZ;
                feedBackWidget.onReceiveFeedbackGlobalEvent(feedBackWidget.LIZ, jsEvent);
            }
        };
    }

    public static void LIZ(BaseViewHolder baseViewHolder, Function1 function1) {
        Object cachedApiResponse = baseViewHolder.getCachedApiResponse("negfeedback", null, null, null);
        if (cachedApiResponse != null) {
            try {
                FeedbackData feedbackData = (FeedbackData) C591350N1e.LIZIZ(cachedApiResponse.toString(), FeedbackData.class);
                Intrinsics.checkNotNull(feedbackData);
                function1.invoke(feedbackData);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.fee2.fee354", "qfeed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void onReceiveFeedbackGlobalEvent(final BaseViewHolder baseViewHolder, ECJs2NativeEvent eCJs2NativeEvent) {
        Object objLJ;
        int iIntValue;
        IDataResolver iDataResolver;
        Integer numValueOf;
        Integer num;
        Integer num2;
        Map<String, Object> params = eCJs2NativeEvent.getParams();
        final int iIntValue2 = -1;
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
        LIZIZ();
        LIZ(baseViewHolder, new Function1<FeedbackData, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget.onReceiveFeedbackGlobalEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeedbackData feedbackData) {
                FeedbackData feedbackData2 = feedbackData;
                Intrinsics.checkNotNullParameter(feedbackData2, "feedbackData");
                int i = iIntValue2;
                if (i == 1) {
                    C591650N2i.LIZLLL(baseViewHolder, feedbackData2, "3");
                } else if (i == 2) {
                    C591650N2i.LIZLLL(baseViewHolder, feedbackData2, "4");
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZJ(String sceneID, ECRoundedConstraintLayout parent, ConstraintLayout.LayoutParams layoutParams, float f) {
        Integer numValueOf;
        IDataResolver iDataResolver;
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        if (this.LIZLLL != null) {
            return;
        }
        ECEventCenter eCEventCenter = ECEventCenter.LIZ;
        ECEventCenter.registerJsEventSubscriber$default("negfeedback_hide_notification", this.LJFF, sceneID, 0L, null, 24, null);
        FeedbackView feedbackView = new FeedbackView(parent.getContext());
        if (Intrinsics.areEqual(this.LJ, Boolean.TRUE)) {
            feedbackView.I1();
        }
        this.LIZLLL = feedbackView;
        parent.addView(feedbackView, layoutParams);
        AbilityManager abilityManager = this.LIZ.getAbilityManager();
        if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
            numValueOf = Integer.valueOf(iDataResolver.getIndexInSectionByPosition(this.LIZ.getAdapterPosition()));
        } else {
            numValueOf = null;
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "negfeedback_hide_notification", sceneID, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("triggerBy", 2), TuplesKt.to("index", numValueOf)), false, false));
        LIZ(this.LIZ, new ALambdaS19S0100001_14(this, f, 2));
    }
}
