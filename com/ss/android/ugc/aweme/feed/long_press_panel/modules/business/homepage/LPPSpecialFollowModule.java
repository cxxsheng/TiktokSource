package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C10W6;
import X.C1115400f1T;
import X.C1328330kYu;
import X.C19456510xU;
import X.C1DCZ;
import X.InterfaceC19380410lD;
import X.InterfaceC841560Wt5;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPSpecialFollowModule extends LongPressPanelAbsModule {
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final float LJJIJIIJI() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPSpecialFollowModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPConfigSpace.PRIORITY_SPECIAL_FOLLOW;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String uid;
        User author;
        C19456510xU c19456510xU = C19456510xU.LIZIZ;
        String str = LJIL().b;
        Aweme aweme = getAweme();
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        c19456510xU.LIZ(str, "trans_layer", null, uid);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        User author;
        User author2;
        Aweme aweme2;
        User author3;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1328330kYu.LIZIZ.LJ() && C1115400f1T.LIZIZ() && C10W6.LJIIL(params.getAweme()) && ((aweme = params.getAweme()) == null || (author2 = aweme.getAuthor()) == null || author2.newFriendType != 1 || ((aweme2 = params.getAweme()) != null && (author3 = aweme2.getAuthor()) != null && author3.specialFollowStatus == 1))) {
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            Aweme aweme3 = params.getAweme();
            if (aweme3 != null) {
                author = aweme3.getAuthor();
            } else {
                author = null;
            }
            if (!interfaceC19380410lDLIZ.LJI(author, "special_follow") && (TextUtils.equals(params.b, "homepage_follow") || TextUtils.equals(params.b, "homepage_hot") || TextUtils.equals(params.b, "others_homepage") || TextUtils.equals(params.b, "follow_recent_update"))) {
                return 0;
            }
        }
        return 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJIJ(android.content.Context r5, android.view.ViewGroup r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.q
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r4.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView r3 = X.C841600Wt9.LIZ(r5, r0)
            java.lang.String r0 = X.C1115400f1T.LIZ()
            r3.e2(r0)
            r0 = 2131242988(0x7f082fec, float:1.8102383E38)
            r2 = 0
            r3.T1(r0, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L6e
            int r0 = r0.specialFollowStatus
            r1 = 1
            if (r0 != r1) goto L6e
        L2e:
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule$onCreateViewNormal$view$1$1 r0 = new com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule$onCreateViewNormal$view$1$1
            r0.<init>()
            r3.a2(r1, r0)
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams$Companion$StyleMode r0 = r3.a
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L5d
            android.widget.ImageView r0 = r3.getTitleHintView()
            if (r0 == 0) goto L47
            r0.setVisibility(r2)
        L47:
            android.widget.ImageView r2 = r3.getTitleHintView()
            if (r2 == 0) goto L5d
            android.content.Context r1 = r3.getContext()
            r0 = 2131100050(0x7f060192, float:1.781247E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            r2.setColorFilter(r1, r0)
        L5d:
            android.widget.ImageView r2 = r3.getTitleHintView()
            if (r2 == 0) goto L6d
            Y.ACListenerS49S0100000_12 r1 = new Y.ACListenerS49S0100000_12
            r0 = 26
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L6d:
            return r3
        L6e:
            r1 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule.LJJIJ(android.content.Context, android.view.ViewGroup):android.view.View");
    }
}
