package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareTitleBaseCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupInviteTitleCellLogic extends ShareTitleBaseCellLogic {
    public final GroupInviteContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> params;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParams() {
        return this.params;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupInviteTitleCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> params) {
        GroupInviteContent groupInviteContent;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        T t2 = params.LIZIZ.LIZIZ;
        if (t2 instanceof GroupInviteContent) {
            groupInviteContent = (GroupInviteContent) t2;
        } else {
            groupInviteContent = null;
        }
        this.content = groupInviteContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void syncUpdateEnqueued(int r6, X.C0MXW r7, java.util.List<java.lang.Object> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "visitor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r0 = r5.content
            r4 = 0
            if (r0 == 0) goto L1e
            com.bd.im.model.group.join.GroupInviteCardInfo r0 = r0.getGroupInviteCardInfo()
            if (r0 == 0) goto L1e
            java.lang.Integer r4 = r0.getCardType()
        L1e:
            r3 = 2131837227(0x7f11412b, float:1.9307643E38)
            if (r4 == 0) goto Le6
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto Lbe
            android.content.Context r1 = r5.getContext()
            r0 = 2131836750(0x7f113f4e, float:1.9306676E38)
            java.lang.String r0 = r1.getString(r0)
        L35:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.element = r0
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r0 = r5.content
            if (r0 == 0) goto L61
            com.bd.im.model.group.join.GroupInviteCardInfo r0 = r0.getGroupInviteCardInfo()
            if (r0 == 0) goto L61
            java.lang.Integer r4 = r0.getScene()
            if (r4 == 0) goto L61
            int r0 = r4.intValue()
            if (r0 != 0) goto L78
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r0 = r5.content
            java.lang.String r1 = r0.getTitle()
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L6c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        L5f:
            r2.element = r1
        L61:
            kotlin.jvm.internal.ALambdaS475S0200000_2 r1 = new kotlin.jvm.internal.ALambdaS475S0200000_2
            r0 = 31
            r1.<init>(r2, r5, r0)
            r5.setState(r1)
            return
        L6c:
            android.content.Context r0 = r5.getContext()
            java.lang.String r1 = r0.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L5f
        L78:
            int r1 = r4.intValue()
            r0 = 10
            if (r1 != r0) goto La3
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r0 = r5.content
            java.lang.String r1 = r0.getTitle()
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L92
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        L8f:
            r2.element = r1
            goto L61
        L92:
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r0 = r5.content
            com.bd.im.model.group.join.GroupInviteCardInfo r0 = r0.getGroupInviteCardInfo()
            if (r0 == 0) goto La0
            java.lang.String r1 = r0.getGroupName()
            if (r1 != 0) goto L8f
        La0:
            java.lang.String r1 = ""
            goto L8f
        La3:
            int r1 = r4.intValue()
            r0 = 9
            if (r1 != r0) goto L61
            android.content.Context r1 = r5.getContext()
            r0 = 2131836669(0x7f113efd, float:1.9306511E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.element = r1
            goto L61
        Lbe:
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto Ld2
            android.content.Context r1 = r5.getContext()
            r0 = 2131837745(0x7f114331, float:1.9308694E38)
            java.lang.String r0 = r1.getString(r0)
            goto L35
        Ld2:
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto Le6
            android.content.Context r1 = r5.getContext()
            r0 = 2131840221(0x7f114cdd, float:1.9313716E38)
            java.lang.String r0 = r1.getString(r0)
            goto L35
        Le6:
            android.content.Context r0 = r5.getContext()
            java.lang.String r0 = r0.getString(r3)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteTitleCellLogic.syncUpdateEnqueued(int, X.0MXW, java.util.List):void");
    }
}
