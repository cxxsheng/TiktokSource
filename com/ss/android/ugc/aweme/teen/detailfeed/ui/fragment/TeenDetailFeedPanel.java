package com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment;

import X.AbstractC1304120jvr;
import X.C1298460jmj;
import X.C1304650jwi;
import X.C1305840jyd;
import X.C2282408qB;
import X.InterfaceC1306000jyt;
import Y.ACListenerS3S0201000_4;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.constants.TeenPanelType;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.FollowSubscribeGuideEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenDetailFeedPanel extends TeenBaseFeedPanel {
    public final Lazy A;
    public final Lazy B;
    public final int u;
    public int v;
    public final ArrayList<String> w;
    public boolean x;
    public View y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLIZIL(boolean z, Aweme aweme, Aweme aweme2) {
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final boolean LLIFFJFJJ() {
        return UiExtKt.LJIIZILJ(LLILZ());
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final C1304650jwi LLIILII() {
        return (C1304650jwi) this.B.getValue();
    }

    public final View LLILZ() {
        return (View) this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1304120jvr LLILL(TeenAmeBaseFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new TeenVideoMobPresenter(it, false);
    }

    public TeenDetailFeedPanel(int i) {
        super(i, 1);
        this.u = i;
        this.w = new ArrayList<>();
        this.x = true;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 678));
        this.A = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 679));
        this.B = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 680));
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void handlePageResume(boolean z) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder;
        MutableLiveData<Aweme> mutableLiveData;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = LLIIIL();
        Aweme value = null;
        if ((interfaceC1306000jytLLIIIL instanceof TeenBaseFeedViewHolder) && (teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) interfaceC1306000jytLLIIIL) != null) {
            teenBaseFeedViewHolder.handlePageResume();
            C1305840jyd c1305840jydLLIILZL = LLIILZL();
            if (c1305840jydLLIILZL != null && (mutableLiveData = c1305840jydLLIILZL.d) != null) {
                value = mutableLiveData.getValue();
            }
            LLILZIL(value, "teen_shoot_entrance_show");
            return;
        }
        super.handlePageResume(z);
    }

    public final void LLILZIL(Aweme aweme, String str) {
        String aid;
        if (LLILZ().getVisibility() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "groot_page");
            eventMapBuilderNewBuilder.appendParam("shoot_way", "groot_video_bottom_button");
            String authorUid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("from_author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("from_pedia_id", this.a.getExtraMob().get("pedia_id"));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            if (Intrinsics.areEqual(str, "shoot")) {
                Intrinsics.checkNotNull(mapBuilder);
                mapBuilder.put("shoot_type", "recognize");
                mapBuilder.put("special_show_type", LiveAudienceAvatarConfig.DEFAULT);
            }
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent(str, mapBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        MutableLiveData<Integer> mutableLiveData;
        super.onViewCreated(view, bundle);
        if (this.b == 6) {
            C1304650jwi c1304650jwi = (C1304650jwi) this.B.getValue();
            if (c1304650jwi != null && (mutableLiveData = c1304650jwi.l) != null) {
                mutableLiveData.observe(getFragment(), new C2282408qB(new ALambdaS888S0100000_4(this, 733)));
            }
            TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.A.getValue();
            if (teenFeedStatusVM != null && (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) != null) {
                cleanModeEvent.observe(getFragment(), new C2282408qB(new ALambdaS888S0100000_4(this, 734)));
            }
        }
        if (this.b == 6) {
            LLILZ().setVisibility(0);
            ViewParent parent = LLIIII().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(LLIIII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, iIndexOfChild);
            viewGroup.addView(LLILZ(), iIndexOfChild);
            LLILZ().getLayoutParams().height = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 58.0f);
            this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLILZ(), R.id.j8__res_0x7f0a4556);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLILZ(), R.id._1tb_res_0x7f0ab4cc), new ACListenerS42S0100000_4(this, 550));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLILZ(), R.id.mu__res_0x7f0a5685), new ACListenerS3S0201000_4(iIndexOfChild, viewGroup, this, 19));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLJJLI(Aweme aweme, Aweme aweme2, int i, Boolean bool) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder;
        String aid;
        Aweme aweme3;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = LLIIIL();
        FollowSubscribeGuideEvent followSubscribeGuideEvent = null;
        if (interfaceC1306000jytLLIIIL instanceof TeenBaseFeedViewHolder) {
            teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) interfaceC1306000jytLLIIIL;
        } else {
            teenBaseFeedViewHolder = null;
        }
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            if (teenBaseFeedViewHolder != null && (aweme3 = teenBaseFeedViewHolder.x) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
        }
        if (TeenPanelType.Companion.isAuthorWorks(this.u)) {
            if (aid != null && !this.w.contains(aid)) {
                this.v++;
                this.w.add(aid);
            }
            if (this.v == 3) {
                if (aid != null) {
                    followSubscribeGuideEvent = new FollowSubscribeGuideEvent(aid, true);
                }
                EventBusWrapper.post(followSubscribeGuideEvent);
            }
        }
    }
}
