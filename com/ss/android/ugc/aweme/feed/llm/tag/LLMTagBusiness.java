package com.ss.android.ugc.aweme.feed.llm.tag;

import X.C03XB;
import X.C098S;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantService;
import com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantServiceKt;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveRecommendExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LLMTagBusiness implements ITagBusiness {
    public static volatile LLMTagBusiness LIZIZ;
    public long LIZ;

    public static LLMTagBusiness LJ() {
        if (LIZIZ == null) {
            synchronized (LLMTagBusiness.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LLMTagBusiness();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final int getType() {
        return 550;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZLLL(C03XB tagContext) {
        Intrinsics.checkNotNullParameter(tagContext, "tagContext");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZJ(C03XB c03xb) {
        if (Intrinsics.areEqual(c03xb.LIZIZ, "homepage_hot") && LLMInteractiveRecommendExp.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final void LIZ(C03XB c03xb) {
        String aid;
        String authorUid;
        RelationDynamicLabel relationLabel;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c03xb.LIZIZ);
        Aweme aweme = c03xb.LIZ;
        String labelInfo = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = c03xb.LIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("label_position", "above_name");
        eventMapBuilderNewBuilder.appendParam("label_name", "LLM_reco");
        Aweme aweme3 = c03xb.LIZ;
        if (aweme3 != null && (relationLabel = aweme3.getRelationLabel()) != null) {
            labelInfo = relationLabel.getLabelInfo();
        }
        eventMapBuilderNewBuilder.appendParam("label_title", labelInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.llm.tag.LLMTagBusiness", "com.ss.android.ugc.aweme.feed.llm.tag.LLMTagBusiness", "onShow", "(Lcom/ss/android/ugc/aweme/feed/tag/TagContext;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.ITagBusiness
    public final boolean LIZIZ(C03XB c03xb) {
        Boolean boolValueOf;
        String aid;
        FragmentActivity fragmentActivityActivity;
        RelationDynamicLabel relationLabel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Aweme aweme = c03xb.LIZ;
        String authorUid = null;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null) {
            boolValueOf = Boolean.valueOf(relationLabel.showArrow);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZ(boolValueOf) || jCurrentTimeMillis - this.LIZ < 500) {
            return true;
        }
        this.LIZ = jCurrentTimeMillis;
        QContext qContext = c03xb.LIZJ;
        if (qContext != null && (fragmentActivityActivity = qContext.activity()) != null) {
            Object value = IRecommendLlmAssistantServiceKt.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            IRecommendLlmAssistantService iRecommendLlmAssistantService = (IRecommendLlmAssistantService) value;
            String str = c03xb.LIZIZ;
            if (str == null) {
                str = "";
            }
            iRecommendLlmAssistantService.LIZ(fragmentActivityActivity, str, "click_label");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c03xb.LIZIZ);
        Aweme aweme2 = c03xb.LIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme3 = c03xb.LIZ;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("label_position", "above_name");
        eventMapBuilderNewBuilder.appendParam("label_name", "LLM_reco");
        eventMapBuilderNewBuilder.appendParam("label_title", "来自推荐助手");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.llm.tag.LLMTagBusiness", "com.ss.android.ugc.aweme.feed.llm.tag.LLMTagBusiness", "onClick", "(Lcom/ss/android/ugc/aweme/feed/tag/TagContext;)Z", "0");
        return true;
    }
}
