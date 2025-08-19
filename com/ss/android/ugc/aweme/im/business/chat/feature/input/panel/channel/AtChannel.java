package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel;

import X.AbstractC1722200uoB;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AtChannel extends AbstractC1722200uoB {
    public final int LIZIZ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtChannel(int i, InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r1 == null) goto L16;
     */
    @Override // X.AbstractC1722200uoB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.content.Context r9, androidx.fragment.app.Fragment r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = r8.LIZIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r0 = r0.getConversationId()
            X.C1719980ukb.LIZIZ(r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            int r0 = r0.getChatType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp.LIZ(r0)
            r6 = 0
            r7 = 0
            r5 = 25
            r4 = 23
            if (r0 == 0) goto L37
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r3 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r9, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic r3 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic) r3
            if (r3 != 0) goto L7b
            return r7
        L37:
            boolean r0 = r9 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L58
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi.class
            com.ss.android.ugc.aweme.RipsScene r2 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r9, r0, r2)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible) r1
            if (r1 != 0) goto L59
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r9, r0, r2)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible
            if (r0 != 0) goto L54
            r1 = r6
        L54:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible) r1
            if (r1 != 0) goto L59
        L58:
            return r7
        L59:
            int r0 = r8.LIZIZ
            if (r0 == r4) goto L74
            if (r0 != r5) goto L95
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r3 = r0.getConversationId()
            kotlin.jvm.internal.ALambdaS918S0100000_34 r2 = new kotlin.jvm.internal.ALambdaS918S0100000_34
            r0 = 334(0x14e, float:4.68E-43)
            r2.<init>(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJIIZILJ(r3, r2)
            goto L95
        L74:
            com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType r2 = com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType.MentionLabelAll
            r0 = 0
            r1.addMentionText(r2, r0, r0)
            goto L95
        L7b:
            int r0 = r8.LIZIZ
            if (r0 == r4) goto L97
            if (r0 != r5) goto L95
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r2 = r0.getConversationId()
            kotlin.jvm.internal.ALambdaS918S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS918S0100000_34
            r0 = 333(0x14d, float:4.67E-43)
            r1.<init>(r3, r0)
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJIIZILJ(r2, r1)
        L95:
            r0 = 1
            return r0
        L97:
            com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType r0 = com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType.MentionLabelAll
            r3.addMentionText(r0, r6, r6)
            goto L95
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.AtChannel.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
    }
}
