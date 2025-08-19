package com.ss.android.ugc.aweme.challenge.ui.viewholder;

import X.C951603h1;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeShareDelegate extends AbsChallengeViewHolder {
    public final int c;
    public final Lazy d;

    public final ImageView i2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final void j2() {
        if (h2().PD() == null) {
            return;
        }
        Context context = this.itemView.getContext();
        Challenge challengePD = h2().PD();
        Intrinsics.checkNotNull(challengePD);
        MobClickHelper.onEvent(context, "click_share_button", "challenge_hot", challengePD.getCid(), 0L);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
        eventMapBuilderNewBuilder.appendParam("challenge_id", ((ChallengeDetailParam) this.a.getValue()).getCid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_challenge", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.viewholder.ChallengeShareDelegate", "com.ss.android.ugc.aweme.challenge.ui.viewholder.ChallengeShareDelegate", "mobShareChallenge", "()V", "0");
        SecApiImpl.LIZ().reportData("share");
        ShareService shareService = ShareProxyService.shareService();
        Activity activity = ViewUtils.getActivity(this.itemView);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Challenge challengePD2 = h2().PD();
        List<Aweme> listGu = h2().Gu();
        String cid = ((ChallengeDetailParam) this.a.getValue()).getCid();
        boolean zIsHashTag = ((ChallengeDetailParam) this.a.getValue()).isHashTag();
        String requestId = h2().getRequestId();
        String processId = ((ChallengeDetailParam) this.a.getValue()).getProcessId();
        String awemeId = ((ChallengeDetailParam) this.a.getValue()).getAwemeId();
        if (awemeId == null) {
            awemeId = "";
        }
        shareService.shareChallenge(activity, challengePD2, listGu, cid, zIsHashTag, requestId, processId, awemeId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeShareDelegate(View itemView, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = i;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(this, itemView, 19));
        C951603h1.LIZ(i2());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(i2(), new ACListenerS40S0100000_2(this, 1538));
        i2().setContentDescription("分享");
        if (i < 0) {
            i2().setImageResource(R.drawable.__res_0x7f080f75);
        }
    }
}
