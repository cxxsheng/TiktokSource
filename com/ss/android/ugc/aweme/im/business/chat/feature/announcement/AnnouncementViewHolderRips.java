package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C1723450uqC;
import X.C1848800y6N;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.group.impl.common.ui.view.TopBarMarqueeView;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class AnnouncementViewHolderRips {
    public final View LIZ;
    public final AnnounceLogic LIZIZ;
    public final ImageView LIZJ;
    public final DmtButton LIZLLL;
    public final DuxTextView LJ;
    public final TopBarMarqueeView LJFF;
    public final Lazy LJI;
    public AnnouncementInfo LJII;

    public final void LIZ(String str) {
        String str2;
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        AnnouncementInfo announcementInfo = this.LJII;
        if (announcementInfo != null && announcementInfo.getType() == 1) {
            str2 = "live_notice";
        } else {
            str2 = "group_notice";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZIZ.getSessionInfo().getConversationId());
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        C1848800y6N.LJIL(String.valueOf(lValueOf), this.LIZIZ.getSessionInfo().getConversationId(), str2, str, ConversationExtKt.LJJJLZIJ(conversationLJII), null, null, null, null, null, null);
    }

    public AnnouncementViewHolderRips(View itemView, AnnounceLogic logic) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(logic, "logic");
        this.LIZ = itemView;
        this.LIZIZ = logic;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (DmtButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e47);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJFF = (TopBarMarqueeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 177));
    }
}
