package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C0VSS;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AdmireAuth;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRewardModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_REWARD;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPRewardModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String aid;
        long jLongValue;
        Long l;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (l = aweme2.authorUserId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRewardModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRewardModule", "onShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        AdmireAuth admireAuth;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = getAweme();
        if (aweme != null && (admireAuth = aweme.admireAuth) != null && admireAuth.isAdmire == 1 && !aweme.isStory()) {
            return 0;
        }
        return 8;
    }

    public final void LJJIL(final View view) {
        String secAuthorUid;
        String aid;
        String nickname;
        String aid2;
        long jLongValue;
        Long l;
        User author;
        UrlModel avatarThumb;
        List<String> urlList;
        User author2;
        UrlModel avatarThumb2;
        List<String> urlList2;
        User author3;
        String aid3 = null;
        if (!AccountProxyService.userService().isLogin()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String enterFrom = getEnterFrom();
            C0VSS c0vss = new C0VSS();
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid3 = aweme.getAid();
            }
            c0vss.LIZ.putString("group_id", aid3);
            AccountProxyService.showLogin(currentActivity, enterFrom, "click_share_button", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0eKM
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LJJIL(view);
                }
            });
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            secAuthorUid = aweme2.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        linkedHashMap.put("author_id", secAuthorUid);
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        linkedHashMap.put("item_id", aid);
        Aweme aweme4 = getAweme();
        if (aweme4 != null && (author3 = aweme4.getAuthor()) != null) {
            nickname = author3.getNickname();
        } else {
            nickname = null;
        }
        linkedHashMap.put("username", nickname);
        Aweme aweme5 = getAweme();
        if (aweme5 != null && (author = aweme5.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
            Aweme aweme6 = getAweme();
            if (aweme6 != null && (author2 = aweme6.getAuthor()) != null && (avatarThumb2 = author2.getAvatarThumb()) != null && (urlList2 = avatarThumb2.getUrlList()) != null) {
                aid3 = urlList2.get(0);
            }
            linkedHashMap.put("avatar", aid3);
        }
        linkedHashMap.put("enter_from", getEnterFrom());
        linkedHashMap.put("enter_method", "long_press");
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJJLIIIJLLLLLLLZ(linkedHashMap);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme7 = getAweme();
        if (aweme7 == null || (aid2 = aweme7.getAid()) == null) {
            aid2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        Aweme aweme8 = getAweme();
        if (aweme8 != null && (l = aweme8.authorUserId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRewardModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRewardModule", "doClick", "(Landroid/view/View;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("赞赏视频");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082bdc, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 447));
        return longPressPanelCommonItemViewLIZ;
    }
}
