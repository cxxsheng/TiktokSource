package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.refresh.fully;

import X.AbstractC1714170ubE;
import X.AnonymousClass0300;
import X.C043E;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1754050vdY;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class GroupInviteTopBarStep extends AbstractC1714170ubE<C1713660uaP> {
    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS865S0100000_34(this, 207));
        return new C1713620uaL<>(null, false, 3);
    }

    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        if (!LJI().H1 || !LJIILL().isGroupChat()) {
            return false;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String conversationId = LJIILL().getConversationId();
        c1754050vdYLJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_dismiss_group_invite_more_notice");
        sb.append(conversationId);
        if (!Boolean.valueOf(c1754050vdYLJ.LIZ.getBoolean(StringBuilderCache.release(sb), true)).booleanValue()) {
            return false;
        }
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        String conversationId2 = LJIILL().getConversationId();
        c1754050vdYLJ2.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_dismiss_group_invite_more_notice_time");
        sb2.append(conversationId2);
        int i = c1754050vdYLJ2.LIZ.getInt(StringBuilderCache.release(sb2), 0);
        AnonymousClass0300 anonymousClass0300 = C043E.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        AnonymousClass0300 anonymousClass03002 = C043E.LIZ;
        AnonymousClass0300 anonymousClass03003 = (AnonymousClass0300) settingsManager.getValueSafely("im_group_share", AnonymousClass0300.class, anonymousClass03002);
        if (anonymousClass03003 != null) {
            anonymousClass03002 = anonymousClass03003;
        }
        if (i >= anonymousClass03002.LIZ()) {
            return false;
        }
        return true;
    }
}
