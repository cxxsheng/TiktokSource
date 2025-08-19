package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly;

import X.C05I4;
import X.C0MT8;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextBigEmojiOnlyCellUI extends AbsCellUI<TextBigEmojiOnlyState> {
    public TextContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MT8 itemData;
    public TextContent textContent;
    public IMMsgTextView textView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(TextBigEmojiOnlyCellLogic.class);
        }
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        getMHolderContext().setLongClickListener(new View.OnLongClickListener() { // from class: X.0MCL
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0MCL.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0MCL c0mcl, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0mcl.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.textbigemojionly.TextBigEmojiOnlyCellUI$onSetClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_textbigemojionly_TextBigEmojiOnlyCellUI$onSetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                TextBigEmojiOnlyCellUI textBigEmojiOnlyCellUI = c0mcl.a;
                IMMsgTextView iMMsgTextView = textBigEmojiOnlyCellUI.textView;
                if (iMMsgTextView != null) {
                    Message currentMessage = textBigEmojiOnlyCellUI.getCurrentMessage();
                    TextBigEmojiOnlyCellUI textBigEmojiOnlyCellUI2 = c0mcl.a;
                    IMMsgTextViewKt.LJIIIZ(iMMsgTextView, currentMessage, textBigEmojiOnlyCellUI2.textContent, textBigEmojiOnlyCellUI2.getMHolderContext(), false);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.textView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.content_layout);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19e6, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextBigEmojiOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyState r11, int r12, java.util.List<? extends java.lang.Object> r13) {
        /*
            r10 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            X.0MlK r0 = r10.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            r2 = 0
            if (r0 == 0) goto La8
            X.0MXR<?> r1 = r0.b
        L17:
            boolean r0 = r1 instanceof X.C0MT8
            if (r0 == 0) goto L1e
            r2 = r1
            X.0MT8 r2 = (X.C0MT8) r2
        L1e:
            r10.itemData = r2
            com.bytedance.im.core.model.Message r0 = r11.getMsg$im_chatroom_base_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r10.setCurrentMessage(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r0 = r11.getContent$im_chatroom_base_release()
            r10.content = r0
            com.bytedance.im.core.model.Message r0 = r10.getCurrentMessage()
            boolean r0 = r0.isSelf()
            r10.isSelfMessage = r0
            X.0MlK r0 = r10.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            if (r0 == 0) goto La6
            boolean r0 = r0.K
            r4 = 1
            if (r0 != r4) goto La6
        L49:
            X.0MlK r0 = r10.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r1 = r0.LIZ()
            if (r1 == 0) goto L60
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic.class
            X.0uVd r0 = r1.LJIJI(r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic) r0
            if (r0 == 0) goto L60
            r0.setHighLight(r4)
        L60:
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r0 = r10.content
            r10.textContent = r0
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r10.getMSessionInfo()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r3 = r10.content
            if (r3 == 0) goto La5
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r1 = r10.textView
            if (r1 == 0) goto L80
            com.bytedance.im.core.model.Message r2 = r10.getCurrentMessage()
            r5 = 0
            boolean r6 = r10.isSelfMessage
            r7 = 0
            r9 = 104(0x68, float:1.46E-43)
            r8 = r7
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt.LJII(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L80:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r2 = r10.textView
            if (r2 == 0) goto L96
            android.view.View r0 = r10.getItemView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131100034(0x7f060182, float:1.7812438E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        L96:
            X.0MlK r0 = r10.getMHolderContext()
            android.view.View r1 = r0.getContentView()
            java.lang.String r0 = r3.getText()
            X.C1435805cv.LIZIZ(r1, r0)
        La5:
            return
        La6:
            r4 = 0
            goto L49
        La8:
            r1 = r2
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyState, int, java.util.List):void");
    }
}
