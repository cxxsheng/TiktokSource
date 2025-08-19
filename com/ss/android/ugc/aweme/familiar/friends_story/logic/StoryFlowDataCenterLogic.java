package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.C1023330ccy;
import X.C1024940cfZ;
import X.C1318760kJT;
import X.InterfaceC972203kL;
import Y.AObjectS161S0100000_23;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.presenter.StoryFlowFetchPresenter;
import com.ss.android.ugc.aweme.familiar.notice.service.FamiliarDotServiceImpl;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StoryFlowDataCenterLogic extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;
    public final Lazy c;
    public final Lazy d;
    public final AObjectS161S0100000_23 e;

    public final C1318760kJT LJIIIIZZ() {
        return (C1318760kJT) this.d.getValue();
    }

    public final StoryFlowFetchPresenter LJIIIZ() {
        return (StoryFlowFetchPresenter) this.c.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFlowDataCenterLogic(InterfaceC972203kL storyFlowContext) {
        super(storyFlowContext);
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.b = storyFlowContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 351));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 350));
        this.e = new AObjectS161S0100000_23(this, 58);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        int iIntValue;
        int iIntValue2;
        FamiliarDotType familiarDotType;
        Set<String> set;
        int iIntValue3;
        String str;
        Set<String> set2;
        String str2;
        String str3;
        BaseFamiliarModel baseFamiliarModel;
        String str4;
        BaseFamiliarModel baseFamiliarModel2;
        Set<String> set3;
        BaseFamiliarModel baseFamiliarModel3;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Intrinsics.checkNotNullParameter(view, "view");
        C1318760kJT c1318760kJTLJIIIIZZ = LJIIIIZZ();
        int iIntValue4 = 0;
        if (c1318760kJTLJIIIIZZ != null) {
            c1318760kJTLJIIIIZZ.al1("action_remove_recommend_user_card", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_unread_count", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_showing_avatar_info", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_fake_unread_count", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_dot_type", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_familiar_feed_context", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_unread_count_source", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_dot_familiar_aweme_ids", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_dot_reduced_familiar_aweme_ids", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_enter_method", this.e, false);
            c1318760kJTLJIIIIZZ.al1("action_enter_from", this.e, false);
            c1318760kJTLJIIIIZZ.bl1("homepage_familiar", "key_enter_from");
            c1318760kJTLJIIIIZZ.bl1("homepage_familiar", "key_previous_page");
        }
        C1318760kJT c1318760kJTLJIIIIZZ2 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ2 != null && (num4 = (Integer) c1318760kJTLJIIIIZZ2.get("action_unread_count")) != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 0;
        }
        C1024940cfZ.LJ(iIntValue);
        C1318760kJT c1318760kJTLJIIIIZZ3 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ3 != null && (num3 = (Integer) c1318760kJTLJIIIIZZ3.get("action_fake_unread_count")) != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        C1024940cfZ.LJII = iIntValue2;
        C1318760kJT c1318760kJTLJIIIIZZ4 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ4 != null) {
            familiarDotType = (FamiliarDotType) c1318760kJTLJIIIIZZ4.get("action_dot_type");
        } else {
            familiarDotType = null;
        }
        C1024940cfZ.LJIIIIZZ = familiarDotType;
        C1318760kJT c1318760kJTLJIIIIZZ5 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ5 != null) {
            set = (Set) c1318760kJTLJIIIIZZ5.get("action_dot_reduced_familiar_aweme_ids");
        } else {
            set = null;
        }
        C1024940cfZ.LIZLLL = set;
        C1318760kJT c1318760kJTLJIIIIZZ6 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ6 != null && (num2 = (Integer) c1318760kJTLJIIIIZZ6.get("action_unread_count")) != null) {
            iIntValue3 = num2.intValue();
        } else {
            iIntValue3 = 0;
        }
        C1023330ccy.LJIJJLI = iIntValue3;
        C1023330ccy.LJIL = FamiliarDotServiceImpl.a.LJIILIIL();
        C1318760kJT c1318760kJTLJIIIIZZ7 = LJIIIIZZ();
        String str5 = "";
        if (c1318760kJTLJIIIIZZ7 == null || (str = (String) c1318760kJTLJIIIIZZ7.get("action_unread_count_source")) == null) {
            str = "";
        }
        C1024940cfZ.LJIIJJI = str;
        C1318760kJT c1318760kJTLJIIIIZZ8 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ8 != null) {
            set2 = (Set) c1318760kJTLJIIIIZZ8.get("action_dot_familiar_aweme_ids");
        } else {
            set2 = null;
        }
        C1024940cfZ.LIZ = set2;
        C1318760kJT c1318760kJTLJIIIIZZ9 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ9 == null || (str2 = (String) c1318760kJTLJIIIIZZ9.get("action_enter_method")) == null) {
            str2 = "";
        }
        C1024940cfZ.LJIILIIL = str2;
        C1318760kJT c1318760kJTLJIIIIZZ10 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ10 == null || (str3 = (String) c1318760kJTLJIIIIZZ10.get("action_enter_from")) == null) {
            str3 = "";
        }
        C1024940cfZ.LJIIL = str3;
        StoryFlowFetchPresenter storyFlowFetchPresenterLJIIIZ = LJIIIZ();
        if (storyFlowFetchPresenterLJIIIZ != null && (baseFamiliarModel3 = (BaseFamiliarModel) storyFlowFetchPresenterLJIIIZ.getModel()) != null) {
            C1318760kJT c1318760kJTLJIIIIZZ11 = LJIIIIZZ();
            if (c1318760kJTLJIIIIZZ11 != null && (num = (Integer) c1318760kJTLJIIIIZZ11.get("action_unread_count")) != null) {
                iIntValue4 = num.intValue();
            }
            baseFamiliarModel3.LJLJJL(iIntValue4);
        }
        StoryFlowFetchPresenter storyFlowFetchPresenterLJIIIZ2 = LJIIIZ();
        if (storyFlowFetchPresenterLJIIIZ2 != null && (baseFamiliarModel2 = (BaseFamiliarModel) storyFlowFetchPresenterLJIIIZ2.getModel()) != null) {
            C1318760kJT c1318760kJTLJIIIIZZ12 = LJIIIIZZ();
            if (c1318760kJTLJIIIIZZ12 != null) {
                set3 = (Set) c1318760kJTLJIIIIZZ12.get("action_dot_reduced_familiar_aweme_ids");
            } else {
                set3 = null;
            }
            baseFamiliarModel2.LJLJJLL(set3);
        }
        StoryFlowFetchPresenter storyFlowFetchPresenterLJIIIZ3 = LJIIIZ();
        if (storyFlowFetchPresenterLJIIIZ3 != null && (baseFamiliarModel = (BaseFamiliarModel) storyFlowFetchPresenterLJIIIZ3.getModel()) != null) {
            C1318760kJT c1318760kJTLJIIIIZZ13 = LJIIIIZZ();
            if (c1318760kJTLJIIIIZZ13 != null && (str4 = (String) c1318760kJTLJIIIIZZ13.get("action_familiar_feed_context")) != null) {
                str5 = str4;
            }
            baseFamiliarModel.LJJZ(str5);
        }
        C1318760kJT c1318760kJTLJIIIIZZ14 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ14 != null) {
            c1318760kJTLJIIIIZZ14.bl1(null, "action_unread_count");
        }
        C1318760kJT c1318760kJTLJIIIIZZ15 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ15 != null) {
            c1318760kJTLJIIIIZZ15.bl1(null, "action_fake_unread_count");
        }
        C1318760kJT c1318760kJTLJIIIIZZ16 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ16 != null) {
            c1318760kJTLJIIIIZZ16.bl1(null, "action_dot_type");
        }
        C1318760kJT c1318760kJTLJIIIIZZ17 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ17 != null) {
            c1318760kJTLJIIIIZZ17.bl1(null, "action_familiar_feed_context");
        }
        C1318760kJT c1318760kJTLJIIIIZZ18 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ18 != null) {
            c1318760kJTLJIIIIZZ18.bl1(null, "action_unread_count_source");
        }
        C1318760kJT c1318760kJTLJIIIIZZ19 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ19 != null) {
            c1318760kJTLJIIIIZZ19.bl1(null, "action_dot_familiar_aweme_ids");
        }
        C1318760kJT c1318760kJTLJIIIIZZ20 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ20 != null) {
            c1318760kJTLJIIIIZZ20.bl1(null, "action_dot_reduced_familiar_aweme_ids");
        }
        C1318760kJT c1318760kJTLJIIIIZZ21 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ21 != null) {
            c1318760kJTLJIIIIZZ21.bl1(null, "action_enter_method");
        }
        C1318760kJT c1318760kJTLJIIIIZZ22 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ22 != null) {
            c1318760kJTLJIIIIZZ22.bl1(null, "action_enter_from");
        }
        C1318760kJT c1318760kJTLJIIIIZZ23 = LJIIIIZZ();
        if (c1318760kJTLJIIIIZZ23 != null) {
            c1318760kJTLJIIIIZZ23.bl1(null, "action_showing_avatar_info");
        }
    }
}
