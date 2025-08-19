package com.ss.android.ugc.aweme.interaction.mention.unreadmention;

import X.C14FR;
import X.C14FV;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;
import com.ss.ugc.aweme.LabelCandidate;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UnreadMentionFeedTagComponentFactory implements ICommonTagBusinessComponentFactory {
    public static volatile UnreadMentionFeedTagComponentFactory LIZ;

    public static UnreadMentionFeedTagComponentFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (UnreadMentionFeedTagComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new UnreadMentionFeedTagComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "unread_mention";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        return new C14FV() { // from class: X.039j
            @Override // X.C14FR
            public final C03UT LIZ() {
                C03UT c03ut = new C03UT();
                c03ut.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("account_type", "at")), new String[]{"video_play", "like", "video_play_finish", "play_time"});
                return c03ut;
            }

            @Override // X.C14FV, X.C14FR
            public final boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate) {
                Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
                if (super.LJIIL(aweme, str, labelCandidate) && AccountProxyService.userService().isLogin() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && !ComplianceServiceProvider.businessService().isGuestMode() && Intrinsics.areEqual(str, "homepage_hot")) {
                    return true;
                }
                return false;
            }
        };
    }
}
