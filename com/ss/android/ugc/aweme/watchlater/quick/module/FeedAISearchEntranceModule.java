package com.ss.android.ugc.aweme.watchlater.quick.module;

import X.C355001Jh;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AiSearchStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAISearchEntranceModule extends QUIModule {
    public final View a;
    public final FeedAISearchEntrancePresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAISearchEntranceModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAISearchEntranceModule(View mLeftAboveView) {
        super(R.id.w16);
        Intrinsics.checkNotNullParameter(mLeftAboveView, "mLeftAboveView");
        this.a = mLeftAboveView;
        this.b = new FeedAISearchEntrancePresenter(mLeftAboveView);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        String uid;
        String uid2;
        String str;
        if (!(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        String desc = null;
        if (C355001Jh.LIZ.contains(videoItemParams.getEventType())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not_meet_white_list, ");
            sb.append(videoItemParams.getEventType());
            sb.append(", ");
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            StringBuilderCache.release(sb);
            return 8;
        }
        if (TextUtils.equals(videoItemParams.getEventType(), "personal_homepage") || TextUtils.equals(videoItemParams.getEventType(), "message")) {
            User author = videoItemParams.getAweme().getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                uid2 = curUser.getUid();
            } else {
                uid2 = null;
            }
            if (TextUtils.equals(uid, uid2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("personal_page_not_show , ");
                Aweme aweme2 = videoItemParams.getAweme();
                if (aweme2 != null) {
                    desc = aweme2.getDesc();
                }
                sb2.append(desc);
                StringBuilderCache.release(sb2);
                return 8;
            }
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            Aweme aweme3 = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme3, "getAweme(...)");
            String str2 = aweme3.shootWay;
            if (!TextUtils.equals("ai_chat_result_publish", str2)) {
                return 8;
            }
            AiSearchStruct aiSearchStruct = aweme3.aiSearchStruct;
            if (aiSearchStruct != null) {
                str = aiSearchStruct.aiSearchShareReplaySchema;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("aweme=");
                sb3.append(aweme3.getDesc());
                sb3.append(' ');
                sb3.append(aweme3.hashCode());
                sb3.append(", shoot_way=");
                sb3.append(str2);
                sb3.append(", scheme=");
                if (aiSearchStruct != null) {
                    desc = aiSearchStruct.aiSearchShareReplaySchema;
                }
                sb3.append(desc);
                StringBuilderCache.release(sb3);
                return 0;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("not_meet_aiSearchReplayScheme, ");
            if (aiSearchStruct != null) {
                desc = aiSearchStruct.aiSearchShareReplaySchema;
            }
            sb4.append(desc);
            sb4.append(", ");
            sb4.append(aweme3.getDesc());
            StringBuilderCache.release(sb4);
            return 8;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("基本模式不展示 , ");
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 != null) {
            desc = aweme4.getDesc();
        }
        sb5.append(desc);
        StringBuilderCache.release(sb5);
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07cf, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
