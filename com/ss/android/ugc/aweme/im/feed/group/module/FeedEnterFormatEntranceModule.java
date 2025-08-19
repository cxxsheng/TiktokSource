package com.ss.android.ugc.aweme.im.feed.group.module;

import X.C1226010hts;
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
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishFeedBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImMsgPost;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedEnterFormatEntranceModule extends QUIModule {
    public final View a;
    public final C1226010hts b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedEnterFormatEntranceModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedEnterFormatEntranceModule(View mLeftAboveView) {
        super(R.id.jgv);
        Intrinsics.checkNotNullParameter(mLeftAboveView, "mLeftAboveView");
        this.a = mLeftAboveView;
        this.b = new C1226010hts(mLeftAboveView);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        boolean z;
        String uid;
        String uid2;
        ImMsgPost imMsgPost;
        if (!(qModel instanceof VideoItemParams)) {
            return 8;
        }
        List<String> listLIZIZ = IMMsgPublishConfigSetting.LIZJ().LIZIZ();
        if (listLIZIZ != null && listLIZIZ.contains(((VideoItemParams) qModel).getEventType())) {
            z = true;
        } else {
            z = false;
        }
        String desc = null;
        if (z) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not_meet_white_list, ");
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            sb.append(videoItemParams.getEventType());
            sb.append(", ");
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return 8;
        }
        VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
        String eventType = videoItemParams2.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (TextUtils.equals(eventType, "personal_homepage") || TextUtils.equals(eventType, "message") || TextUtils.equals(eventType, "close_friends_moment")) {
            User author = videoItemParams2.getAweme().getAuthor();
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
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MSG_PUBLISH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("personal_page_not_show , ");
                Aweme aweme2 = videoItemParams2.getAweme();
                if (aweme2 != null) {
                    desc = aweme2.getDesc();
                }
                sb2.append(desc);
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                return 8;
            }
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            Aweme aweme3 = videoItemParams2.getAweme();
            if (!((Boolean) ABFormatPublishFeedBtnSetting.LIZ.getValue()).booleanValue() || aweme3 == null || (imMsgPost = aweme3.imMsgPost) == null) {
                return 8;
            }
            if (imMsgPost.actionType != 3 && imMsgPost.actionType != 4) {
                return 8;
            }
            return 0;
        }
        IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_MSG_PUBLISH;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("基本模式不展示 , ");
        Aweme aweme4 = videoItemParams2.getAweme();
        if (aweme4 != null) {
            desc = aweme4.getDesc();
        }
        sb3.append(desc);
        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d086b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
