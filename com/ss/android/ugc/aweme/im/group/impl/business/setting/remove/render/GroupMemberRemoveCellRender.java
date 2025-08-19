package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render;

import X.C1723450uqC;
import X.C1745020vOz;
import X.C1749070vVW;
import X.C1749120vVb;
import X.C1749130vVc;
import X.C1749160vVf;
import X.C1842120xvb;
import X.InterfaceC1749950vWw;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838610xpw;
import X.InterfaceC1838620xpx;
import X.InterfaceC555920LkR;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPrivateChatFromGroupMobOpt;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonAvatarRender;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonTagRender;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS127S1000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberRemoveCellRender extends C1749160vVf {
    public final int LIZLLL;
    public final C1749130vVc LJ;
    public final C1749120vVb LJFF;
    public final Lazy LJI;
    public final GroupMemberCommonTagRender LJII;

    @Override // X.AbstractC555800LkF, X.C0MRD
    public final InterfaceC1838620xpx LIZ() {
        return this.LJII;
    }

    @Override // X.AbstractC555800LkF, X.C0MRD
    public final InterfaceC1838610xpw LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC555800LkF
    public final void LJIILIIL(C1842120xvb model) {
        int size;
        Context context;
        List<C1842120xvb> listLIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 == null) {
            return;
        }
        if (!model.LJ && this.LIZLLL >= 0) {
            InterfaceC555920LkR interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ();
            if (interfaceC555920LkRLIZ != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
                size = listLIZ.size();
            } else {
                size = 0;
            }
            int i = size + 1;
            if (i >= this.LIZLLL) {
                InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
                if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
                    C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f11443a, Integer.valueOf(this.LIZLLL)), 0, 12);
                }
                if (i > this.LIZLLL) {
                    return;
                }
            }
            super.LJIILIIL(model);
            return;
        }
        super.LJIILIIL(model);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0vVc] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0vVb] */
    public GroupMemberRemoveCellRender(final String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZLLL = i;
        this.LJ = new InterfaceC1749950vWw() { // from class: X.0vVc
            @Override // X.InterfaceC1749950vWw
            public final C1749150vVe LIZIZ(C1842120xvb model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return new C1749150vVe(true);
            }

            @Override // X.InterfaceC1749950vWw
            public final void LIZ(View view, C1842120xvb model) {
                IMMember iMMember;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(model, "model");
                Object obj = model.LIZJ;
                if ((obj instanceof IMMember) && (iMMember = (IMMember) obj) != null) {
                    if (IMPrivateChatFromGroupMobOpt.LIZ()) {
                        C1748700vUv.LIZ.LJII(iMMember.getUidS(), iMMember.getConversationId(), iMMember.getSecUid(), false, null, null, "chat_group_member");
                    } else {
                        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
                        Object obj2 = model.LIZJ;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                        C1748700vUv.LJ(c1748700vUv, ((IMContact) obj2).getUidS());
                    }
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, conversationId);
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("enter_from", "delete_group_member");
                    c1849320y7D.LJJIFFI("enter_method", "click_head");
                    C561100Lsn.LIZ(c1849320y7D, "enter_personal_detail");
                }
            }
        };
        this.LJFF = new GroupMemberCommonAvatarRender() { // from class: X.0vVb
            @Override // X.C1843510xxq, X.InterfaceC1838610xpw
            public final InterfaceC1749950vWw LIZLLL() {
                return this.LJ.LJ;
            }
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS127S1000000_34(conversationId, 2));
        this.LJI = lazy;
        C1749070vVW c1749070vVW = new C1749070vVW();
        c1749070vVW.LIZ.LIZ = conversationId;
        if (ConversationExtKt.LLJLLIL(C1723450uqC.LIZ().LJII(conversationId))) {
            c1749070vVW.LIZ.LIZIZ = SetsKt__SetsKt.mutableSetOf(GroupMemberCommonTagRender.TagType.ROLE, GroupMemberCommonTagRender.TagType.IDENTITY, GroupMemberCommonTagRender.TagType.MEMBER_TAG);
        }
        Set<GroupMemberCommonTagRender.TagType> s = (Set) lazy.getValue();
        Intrinsics.checkNotNullParameter(s, "s");
        c1749070vVW.LIZ.LIZIZ = s;
        c1749070vVW.LIZ.getClass();
        this.LJII = new GroupMemberCommonTagRender(c1749070vVW.LIZ);
    }
}
