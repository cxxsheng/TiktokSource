package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply;

import X.AbstractC1714740uc9;
import X.C0MFH;
import X.C0MXR;
import X.C0MYJ;
import X.C1704980uMP;
import X.C817760Vvn;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaRefCellLogic extends AbsCellLogic<MediaRefState, MediaRefCellUI> {
    public final AdapterController<Message> adapterController;
    public final C0MYJ contentClickListener;
    public final AbstractC1714740uc9 messageModel;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final LightInteractiveReplyContent replyContent;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final boolean forceHideDmLikePanel() {
        return Intrinsics.areEqual(getCurrentMessage().getLocalExt().get("hades_force_hide"), ProfileManager.VERSION);
    }

    private final Bundle getGoToDetailFeedBundle() {
        boolean z;
        boolean z2;
        Integer withoutPanel;
        LightInteractiveReplyContent lightInteractiveReplyContent = this.replyContent;
        if (lightInteractiveReplyContent != null && (withoutPanel = lightInteractiveReplyContent.getWithoutPanel()) != null && withoutPanel.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        String commentId = null;
        if (z) {
            return null;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent2 = this.replyContent;
        if (lightInteractiveReplyContent2 != null && lightInteractiveReplyContent2.isCommentReply()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (isCanShowComment()) {
                Bundle bundle = new Bundle();
                LightInteractiveReplyContent lightInteractiveReplyContent3 = this.replyContent;
                if (lightInteractiveReplyContent3 != null) {
                    commentId = lightInteractiveReplyContent3.getCommentId();
                }
                bundle.putString("cid", commentId);
                bundle.putInt("comment_list_tab", 1);
                return bundle;
            }
            getMainHandler().postDelayed(new Runnable() { // from class: X.0LV6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f11443f, 0, 12);
                }
            }, 1000L);
            return null;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent4 = this.replyContent;
        if (lightInteractiveReplyContent4 == null || lightInteractiveReplyContent4.getType() != 11400) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        PlatformAbility.LIZIZ.getAwemeComment().LJJIIZ();
        bundle2.putInt("comment_list_tab", 2);
        return bundle2;
    }

    private final boolean isCanShowComment() {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        Integer commentType;
        String commentContent;
        LightInteractiveReplyContent lightInteractiveReplyContent2 = this.replyContent;
        String commentId = null;
        if (lightInteractiveReplyContent2 != null) {
            commentId = lightInteractiveReplyContent2.getCommentId();
        }
        if (commentId == null || commentId.length() == 0) {
            return false;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent3 = this.replyContent;
        if ((lightInteractiveReplyContent3 == null || (commentContent = lightInteractiveReplyContent3.getCommentContent()) == null || commentContent.length() == 0) && (lightInteractiveReplyContent = this.replyContent) != null && (commentType = lightInteractiveReplyContent.getCommentType()) != null && commentType.intValue() == 1) {
            return false;
        }
        String localExtValue = getCurrentMessage().getLocalExtValue("is_show_comment");
        if (localExtValue == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r4v6, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, kotlin.Pair] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.MediaRefCellLogic.asyncUpdateState():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0MYJ] */
    public MediaRefCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        LightInteractiveReplyContent lightInteractiveReplyContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof LightInteractiveReplyContent) {
            lightInteractiveReplyContent = (LightInteractiveReplyContent) t2;
        } else {
            lightInteractiveReplyContent = null;
        }
        this.replyContent = lightInteractiveReplyContent;
        this.messageModel = (AbstractC1714740uc9) getInjectionAware().LIZ(AbstractC1714740uc9.class, null);
        this.adapterController = (AdapterController) getInjectionAware().LIZ(AdapterController.class, null);
        this.contentClickListener = new C0MFH() { // from class: X.0MYJ
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                this.a.handleClick(new Pair<>(view, sessionInfo));
            }
        };
    }

    private final String getInvalidMsgHint(BaseContent baseContent) {
        Message currentMessage = getCurrentMessage();
        if ((baseContent != null && baseContent.getType() == 11408) || (currentMessage != null && Intrinsics.areEqual(currentMessage.getExt().get("a:is_moment_note"), ProfileManager.VERSION))) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114454);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
            String str = String.format(strLJFF, Arrays.copyOf(new Object[]{"喊话"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        LightInteractiveReplyContent lightInteractiveReplyContent = this.replyContent;
        if (lightInteractiveReplyContent != null && lightInteractiveReplyContent.isCloseFriend()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            return platformAbility.getBrand().getString(R.string.__res_0x7f114453, platformAbility.getBrand().getDefaultMapForMoment());
        }
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114465);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        return strLJFF2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleClick(kotlin.Pair<? extends android.view.View, ? extends com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo> r14) {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent r0 = r13.replyContent
            if (r0 == 0) goto La4
            boolean r1 = r0.isCloseFriend()
            r0 = 1
            if (r1 != r0) goto La4
        Lb:
            java.lang.String r4 = ""
            r11 = 0
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService r5 = com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService.LIZLLL()
            com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent r0 = r13.replyContent
            java.lang.String r3 = r0.getItemId()
            com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent r0 = r13.replyContent
            r0.getCommentId()
            r14.getFirst()
            r13.getCurrentMessage()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.im.core.model.Message r0 = r13.getCurrentMessage()
            long r0 = r0.getIndex()
            r2.append(r0)
            r2.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            r14.getSecond()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController<com.bytedance.im.core.model.Message> r1 = r13.adapterController
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController$TypeEnum r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController.TypeEnum.IN_MEMORY
            r1.LJIILLIIL(r0)
        L46:
            r13.getGoToDetailFeedBundle()
            com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent r0 = r13.replyContent
            java.lang.String r0 = r0.getUser()
            r5.LIZ(r3, r0)
        L52:
            java.lang.Object r0 = r14.getFirst()
            android.view.View r0 = (android.view.View) r0
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.im.core.model.Message r0 = r13.getCurrentMessage()
            X.C576790Md0.LJIIIZ(r0, r1)
            return
        L69:
            java.lang.Object r5 = r14.getFirst()
            android.view.View r5 = (android.view.View) r5
            com.bytedance.im.core.model.Message r6 = r13.getCurrentMessage()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.im.core.model.Message r0 = r13.getCurrentMessage()
            long r0 = r0.getIndex()
            r2.append(r0)
            r2.append(r4)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r8 = 0
            X.0uc9 r9 = r13.messageModel
            java.lang.Object r10 = r14.getSecond()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r10 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r10
            com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController<com.bytedance.im.core.model.Message> r1 = r13.adapterController
            if (r1 == 0) goto L9c
            com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController$TypeEnum r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController.TypeEnum.IN_MEMORY
            java.util.List r11 = r1.LJIILLIIL(r0)
        L9c:
            android.os.Bundle r12 = r13.getGoToDetailFeedBundle()
            X.C1732430v4g.LJ(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L52
        La4:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.MediaRefCellLogic.handleClick(kotlin.Pair):void");
    }
}
