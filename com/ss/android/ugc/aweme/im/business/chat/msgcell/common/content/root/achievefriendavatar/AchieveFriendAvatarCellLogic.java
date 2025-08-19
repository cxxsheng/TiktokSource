package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.C0FQE;
import X.C1704980uMP;
import X.C571820MOb;
import X.C571880MOh;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.SayHelloCellLogical;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS32S0310000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AchieveFriendAvatarCellLogic extends AbsCellLogic<AchieveFriendAvatarState, AchieveFriendCellUI> {
    public final C1704980uMP<C571820MOb> param;

    public final C1704980uMP<C571820MOb> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C571820MOb getSplitData() {
        return (C571820MOb) this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        boolean z;
        C571880MOh c571880MOh;
        IMUser singleChatFromUser;
        SessionInfo sessionInfo = getSessionInfo();
        UrlModel avatarLarger = null;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && (avatarLarger = singleChatFromUser.getAvatarLarger()) == null) {
            avatarLarger = singleChatFromUser.getDisplayAvatar();
        }
        User userLIZIZ = C0FQE.LIZIZ();
        UrlModel avatarLarger2 = userLIZIZ.getAvatarLarger();
        if (avatarLarger2 == null) {
            avatarLarger2 = userLIZIZ.getAvatarThumb();
        }
        CellInteract cellInteract = getCellInteract();
        if ((cellInteract instanceof C571880MOh) && (c571880MOh = (C571880MOh) cellInteract) != null) {
            z = c571880MOh.f1727O;
        } else {
            z = false;
        }
        setState(new ALambdaS32S0310000_34(avatarLarger, avatarLarger2, this, z, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AchieveFriendAvatarCellLogic(C1704980uMP<? extends C571820MOb> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CharSequence getSubTip(boolean z) {
        String desc;
        SystemContent systemContent = (SystemContent) getSplitData().LIZIZ;
        String prioritySubTitle = null;
        if (systemContent != null) {
            prioritySubTitle = systemContent.getPrioritySubTitle();
        }
        if (prioritySubTitle == null) {
            prioritySubTitle = "";
        }
        if (z && prioritySubTitle.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(prioritySubTitle);
            sb.append("[More]");
            SpannableString spannableStringValueOf = SpannableString.valueOf(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ClickableSpan() { // from class: X.0uT2
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    String schema;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    SystemContent systemContent2 = (SystemContent) this.a.getSplitData().LIZIZ;
                    if (systemContent2 != null && (schema = systemContent2.getSchema()) != null) {
                        AchieveFriendAvatarCellLogic achieveFriendAvatarCellLogic = this.a;
                        SmartRouter.buildRoute(achieveFriendAvatarCellLogic.getContext(), schema).open();
                        SayHelloCellLogical sayHelloCellLogical = (SayHelloCellLogical) achieveFriendAvatarCellLogic.getCellInteract().LJIJI(SayHelloCellLogical.class);
                        if (sayHelloCellLogical != null) {
                            sayHelloCellLogical.reportNoticeAction("click");
                        }
                    }
                }
            }, 0, spannableStringValueOf.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ImageSpan(getContext(), R.drawable.im_icon_right_more_12, 2), prioritySubTitle.length(), spannableStringValueOf.length(), 33);
            Intrinsics.checkNotNull(spannableStringValueOf);
            return spannableStringValueOf;
        }
        SystemContent systemContent2 = (SystemContent) getSplitData().LIZIZ;
        if (systemContent2 == null || (desc = systemContent2.getDesc()) == null) {
            return "";
        }
        return desc;
    }
}
