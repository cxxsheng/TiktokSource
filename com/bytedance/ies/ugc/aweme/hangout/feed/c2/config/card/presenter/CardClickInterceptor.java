package com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.presenter;

import X.C0ME3;
import X.C14E2;
import X.C14M7;
import X.C14MK;
import X.C14MQ;
import X.C1671410tUG;
import X.C1BCM;
import X.C20210113vk;
import X.C20293114Lu;
import X.C20295714Mu;
import X.C427220GiL;
import X.C539701wm;
import X.InterfaceC1667310tNe;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.hangout.utils.PageJumper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CardClickInterceptor {
    public final C0ME3 LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public CardClickInterceptor(C0ME3 pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = pageContext;
        this.LIZIZ = CommonUtilsKt.LJJIIZ(AFLambdaS331S0000000_33.get$arr$(24));
        this.LIZJ = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 21));
        this.LIZLLL = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 24));
        this.LJ = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 22));
        this.LJFF = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 25));
        this.LJI = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 23));
    }

    public final void LIZ(C2CardContext cardContext) {
        Aweme aweme;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int size;
        C14E2 mPFTabLandBackAbility;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        FeedScene feedScene = ((C20295714Mu) this.LIZJ.getValue()).g;
        if (feedScene == null || (aweme = cardContext.l) == null) {
            return;
        }
        InterfaceC1667310tNe interfaceC1667310tNe = (InterfaceC1667310tNe) this.LIZIZ.getValue();
        if (interfaceC1667310tNe != null) {
            interfaceC1667310tNe.Lk(feedScene, aweme);
        }
        Context context = this.LIZ.getContext();
        if (context == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DuxToast.showText(context, R.string.network_unavailable);
            return;
        }
        if (C20210113vk.LIZIZ.LIZ() && (mPFTabLandBackAbility = EzHomePage.getMPFTabLandBackAbility()) != null && mPFTabLandBackAbility.et0()) {
            mPFTabLandBackAbility.wx();
        }
        this.LJI.getValue();
        ((C20293114Lu) this.LIZLLL.getValue()).g.setValue(Unit.INSTANCE);
        int iLIZ = cardContext.LIZ();
        C539701wm c539701wm = (C539701wm) this.LJ.getValue();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = String.valueOf(aweme.hashCode());
        }
        boolean zYk1 = c539701wm.Yk1(aid, "group_card_clicked");
        long jCurrentTimeMillis = System.currentTimeMillis() - ((C20295714Mu) this.LIZJ.getValue()).f;
        View view = cardContext.k;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cv_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C14MQ c14mq = new C14MQ(context, feedScene, aweme, iLIZ, zYk1, jCurrentTimeMillis, view, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (aweme.getAwemeType() == 68) {
            PageJumper.LIZ.getClass();
            PageJumper.LIZIZ(c14mq);
        } else {
            PageJumper.LIZ.getClass();
            PageJumper.LIZJ(c14mq);
        }
        ((StaggeredFeedRequestVM) this.LJFF.getValue()).d.getAndSet(aweme.getAid());
        if (C14M7.LIZ[c14mq.LIZIZ.LIZ.ordinal()] == 2) {
            FeedScene feedScene2 = c14mq.LIZIZ;
            Aweme aweme2 = c14mq.LIZJ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene2, aweme2);
            C14MK.LJ(eventMapBuilderNewBuilder);
            C14MK.LJIIIIZZ(eventMapBuilderNewBuilder);
            C14MK.LJFF(eventMapBuilderNewBuilder, aweme2);
            eventMapBuilderNewBuilder.appendParam("is_first_click", C427220GiL.LIZ(!c14mq.LJ));
            eventMapBuilderNewBuilder.appendParam("from_still_duration", c14mq.LJFF);
            C14MK.LIZ(eventMapBuilderNewBuilder, aweme2, c14mq.LIZLLL);
            C14MK.LIZLLL(eventMapBuilderNewBuilder, aweme2);
            if (aweme2.getAwemeType() == 68) {
                List<ImageUrlStruct> list = aweme2.images;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                eventMapBuilderNewBuilder.appendParam("pic_cnt", size);
            }
            C14MK.LJII(eventMapBuilderNewBuilder, aweme2);
            C14MK.LIZJ(eventMapBuilderNewBuilder, aweme2);
            String strLJFF = C1671410tUG.LJFF(aweme2);
            if (strLJFF != null) {
                eventMapBuilderNewBuilder.appendParam("search_query_all", strLJFF);
            }
            String strLJI = C1671410tUG.LJI(aweme2);
            if (strLJI != null) {
                eventMapBuilderNewBuilder.appendParam("sim_score", strLJI);
            }
            String strLJ = C1671410tUG.LJ(aweme2);
            if (strLJ != null) {
                eventMapBuilderNewBuilder.appendParam("keyphrase_recall_type", strLJ);
            }
            String strLIZ = C1671410tUG.LIZ(aweme2);
            if (strLIZ != null) {
                eventMapBuilderNewBuilder.appendParam("content_understand_info", strLIZ);
            }
            C14MK.LJI(eventMapBuilderNewBuilder, aweme2);
            eventMapBuilderNewBuilder.appendParam("list_req_cnt", C1BCM.LJFF(aweme2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutClick", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/vm/IFeedClickOperator$Params;)V", "0");
        }
        C14MK.LJIIIZ(c14mq.LIZIZ, c14mq.LIZJ, "lfeed_item_click");
    }
}
