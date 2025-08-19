package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator;

import X.C1200530hEm;
import X.C1201570hGS;
import X.C1201890hGy;
import X.C1202560hI3;
import X.C1203060hIr;
import X.C1204110hKY;
import X.C938603ev;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceShowEvent;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiNavigatorChatPresenter extends BaseAiNavigatorPresenter {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 573));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 571));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 575));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 574));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 572));

    public final void V(String str) {
        C1202560hI3 c1202560hI3Yk1;
        String enterFrom;
        String enterFromSecond;
        String enterMethod;
        String enterType;
        String groupId;
        String str2;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk15;
        EnterMobParams enterMobParams4;
        EnterMobParams enterMobParams5;
        C1200530hEm c1200530hEmT = T();
        String str3 = null;
        if (c1200530hEmT != null) {
            c1202560hI3Yk1 = c1200530hEmT.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        if (c1202560hI3Yk1 != null && (enterMobParams5 = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        C1200530hEm c1200530hEmT2 = T();
        if (c1200530hEmT2 != null && (c1202560hI3Yk15 = c1200530hEmT2.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk15.LIZ) != null) {
            enterFromSecond = enterMobParams4.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        C1200530hEm c1200530hEmT3 = T();
        if (c1200530hEmT3 != null && (c1202560hI3Yk14 = c1200530hEmT3.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk14.LIZ) != null) {
            enterMethod = enterMobParams3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        searchAiPageClickEvent.LJJJLZIJ(enterMethod);
        C1200530hEm c1200530hEmT4 = T();
        if (c1200530hEmT4 != null && (c1202560hI3Yk13 = c1200530hEmT4.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk13.LIZ) != null) {
            enterType = enterMobParams2.getEnterType();
        } else {
            enterType = null;
        }
        searchAiPageClickEvent.LJJJZ(enterType);
        C1200530hEm c1200530hEmT5 = T();
        if (c1200530hEmT5 != null && (c1202560hI3Yk12 = c1200530hEmT5.Yk1()) != null && (enterMobParams = c1202560hI3Yk12.LIZ) != null) {
            groupId = enterMobParams.getGroupId();
        } else {
            groupId = null;
        }
        searchAiPageClickEvent.LJJIJIL(groupId);
        searchAiPageClickEvent.LJLJLLL("ai_chat");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        C1201890hGy c1201890hGy = (C1201890hGy) this.g.getValue();
        if (c1201890hGy != null) {
            str2 = c1201890hGy.b;
        } else {
            str2 = null;
        }
        PageFinder pageFinderVia = PageFinder.via(str2);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        searchAiPageClickEvent.LJJIIZ(btmSDK.createReportParams("a1128.b91781.c0.d0", pageFinderVia));
        C1201570hGS c1201570hGS = (C1201570hGS) this.f.getValue();
        if (c1201570hGS != null) {
            str3 = c1201570hGS.c;
        }
        searchAiPageClickEvent.LJJZ(str3);
        searchAiPageClickEvent.LJLJL(str);
        searchAiPageClickEvent.post();
    }

    public final void W(String str) {
        String enterFrom;
        String enterFromSecond;
        String enterMethod;
        String enterType;
        String groupId;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams4;
        C1202560hI3 c1202560hI3Yk15;
        EnterMobParams enterMobParams5;
        SearchAiPageShowEvent searchAiPageShowEvent = new SearchAiPageShowEvent();
        C1200530hEm c1200530hEmT = T();
        String str2 = null;
        if (c1200530hEmT != null && (c1202560hI3Yk15 = c1200530hEmT.Yk1()) != null && (enterMobParams5 = c1202560hI3Yk15.LIZ) != null) {
            enterFrom = enterMobParams5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageShowEvent.LJJIJIIJI(enterFrom);
        C1200530hEm c1200530hEmT2 = T();
        if (c1200530hEmT2 != null && (c1202560hI3Yk14 = c1200530hEmT2.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
            enterFromSecond = enterMobParams4.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageShowEvent.LJJJLL(enterFromSecond);
        C1200530hEm c1200530hEmT3 = T();
        if (c1200530hEmT3 != null && (c1202560hI3Yk13 = c1200530hEmT3.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
            enterMethod = enterMobParams3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        searchAiPageShowEvent.LJJJLZIJ(enterMethod);
        C1200530hEm c1200530hEmT4 = T();
        if (c1200530hEmT4 != null && (c1202560hI3Yk12 = c1200530hEmT4.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
            enterType = enterMobParams2.getEnterType();
        } else {
            enterType = null;
        }
        searchAiPageShowEvent.LJJJZ(enterType);
        C1200530hEm c1200530hEmT5 = T();
        if (c1200530hEmT5 != null && (c1202560hI3Yk1 = c1200530hEmT5.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            groupId = enterMobParams.getGroupId();
        } else {
            groupId = null;
        }
        searchAiPageShowEvent.LJJIJIL(groupId);
        searchAiPageShowEvent.LJLJLLL("ai_chat");
        searchAiPageShowEvent.LJLJL(str);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        C1201890hGy c1201890hGy = (C1201890hGy) this.g.getValue();
        if (c1201890hGy != null) {
            str2 = c1201890hGy.b;
        }
        PageFinder pageFinderVia = PageFinder.via(str2);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        searchAiPageShowEvent.LJJIIZ(btmSDK.createReportParams("a1128.b91781.c0.d0", pageFinderVia));
        searchAiPageShowEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.BaseAiNavigatorPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FrameLayout.LayoutParams layoutParams;
        super.onBind(qModel);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0wf_res_0x7f0aaeff);
        Context context = getQContext().context();
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableLIZIZ = SearchImageHelper.LIZIZ(context, "ai_chat_page_title", false, false, 12);
        if (drawableLIZIZ != null) {
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = (int) C938603ev.LIZ(74);
                layoutParams.height = (int) C938603ev.LIZ(24);
            }
            appCompatImageView.setImageDrawable(drawableLIZIZ);
            if (C1203060hIr.LIZ()) {
                SearchAiTopBarAppGuideEntranceShowEvent searchAiTopBarAppGuideEntranceShowEvent = new SearchAiTopBarAppGuideEntranceShowEvent();
                searchAiTopBarAppGuideEntranceShowEvent.LJJIJIIJI("ai_search_page");
                searchAiTopBarAppGuideEntranceShowEvent.LJLJL(615883);
                searchAiTopBarAppGuideEntranceShowEvent.LJJI("show_position", "aichat_bot_logo");
                Intrinsics.checkNotNull(searchAiTopBarAppGuideEntranceShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceMob");
                searchAiTopBarAppGuideEntranceShowEvent.LJJI("guide_type", "guide_card");
                Intrinsics.checkNotNull(searchAiTopBarAppGuideEntranceShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceMob");
                searchAiTopBarAppGuideEntranceShowEvent.LJJIIJ("a1128.b91781.c245537");
                searchAiTopBarAppGuideEntranceShowEvent.post();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS63S0100000_26(this, 42));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w1o), new ACListenerS42S0100000_4(this, 494));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w2l), new ACListenerS63S0100000_26(this, 43));
        W("click_history_settings");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w2p), new ACListenerS63S0100000_26(this, 44));
        W("click_new_chat");
        C1204110hKY c1204110hKY = (C1204110hKY) this.e.getValue();
        if (c1204110hKY != null && c1204110hKY.b) {
            View viewFindViewById = QPresenterKt.getActivity(this).findViewById(R.id.v4m);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) viewFindViewById).iterator();
            while (it.hasNext()) {
                it.next().setAlpha(0.0f);
            }
        }
    }
}
