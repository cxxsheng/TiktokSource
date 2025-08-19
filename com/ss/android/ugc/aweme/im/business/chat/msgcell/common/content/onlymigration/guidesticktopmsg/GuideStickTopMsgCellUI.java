package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.guidesticktopmsg;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.C05I4;
import X.C0FEA;
import X.C0MYS;
import X.C0XNL;
import X.C1435805cv;
import X.C1722340uoP;
import X.C1724700usD;
import X.C1752820vbZ;
import X.C1754620veT;
import X.C1854550yFe;
import X.InterfaceC1702450uIK;
import X.InterfaceC1710110uUg;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GuideStickTopMsgCellUI extends AbsCellUI<GuideStickTopMsgState> implements View.OnClickListener, InterfaceC1710110uUg, InterfaceC1702450uIK {
    public TextView contentTv;
    public AbstractC1754990vf4 conversationModel;
    public TextContent currentContent;
    public Message currentMessage;
    public RecyclerView recyclerView;
    public TextView stickToTv;
    public final Lazy textDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 442));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onAddMembers(List list) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final C1722340uoP getTextDyDrawableBg() {
        return (C1722340uoP) this.textDyDrawableBg$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIIL();
        }
        this.conversationModel = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // X.InterfaceC1702450uIK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C571770MNw provideBackgroundConfig() {
        /*
            r5 = this;
            X.0MNw r4 = new X.0MNw
            com.bytedance.im.core.model.Message r0 = r5.getCurrentMessage()
            r3 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.isSelf()
            r2 = 1
            if (r0 != r2) goto L18
        L10:
            r1 = 4
            r0 = 2131368261(0x7f0a1945, float:1.8356467E38)
            r4.<init>(r0, r2, r3, r1)
            return r4
        L18:
            r2 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.guidesticktopmsg.GuideStickTopMsgCellUI.provideBackgroundConfig():X.0MNw");
    }

    private final void stickTop() {
        final boolean z;
        String str;
        CellInteract cellInteractLIZ;
        SessionInfo sessionInfoLJ;
        String strLIZJ;
        String strLIZJ2;
        Conversation conversationLIZIZ;
        AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
        if ((abstractC1754990vf4 != null && (conversationLIZIZ = abstractC1754990vf4.LIZIZ()) != null && conversationLIZIZ.isStickTop()) || !(!false)) {
            return;
        }
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            C1724700usD.LJIIL(currentMessage);
        }
        String str2 = "";
        if (ImAbNewReportV2Experiment.LIZ()) {
            AbstractC1754990vf4 abstractC1754990vf42 = this.conversationModel;
            if (abstractC1754990vf42 != null && (strLIZJ2 = abstractC1754990vf42.LIZJ()) != null) {
                str2 = strLIZJ2;
            }
            C1752820vbZ c1752820vbZ = new C1752820vbZ(str2);
            c1752820vbZ.LJII();
            c1752820vbZ.LIZJ("to_status", "on");
            c1752820vbZ.report();
        } else {
            new C1854550yFe();
            AbstractC1754990vf4 abstractC1754990vf43 = this.conversationModel;
            if (abstractC1754990vf43 != null && (strLIZJ = abstractC1754990vf43.LIZJ()) != null) {
                str2 = strLIZJ;
            }
            InterfaceC581950MlK mHolderContext = getMHolderContext();
            if (mHolderContext != null && (cellInteractLIZ = mHolderContext.LIZ()) != null && (sessionInfoLJ = cellInteractLIZ.LJ(null)) != null && sessionInfoLJ.isSingleChat()) {
                str = "private";
            } else {
                str = "group_type";
            }
            C1854550yFe.LLILLJJLI(str2, str, "on", "chat_top_click", "message", "", "", new HashMap());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1754990vf4 abstractC1754990vf44 = this.conversationModel;
        if (abstractC1754990vf44 != null) {
            final String strLIZJ3 = abstractC1754990vf44.LIZJ();
            abstractC1754990vf44.LJIIJJI(z, new AbstractC1834280xix<Conversation>(strLIZJ3) { // from class: X.0xiw
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String str3;
                    if (z) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "stick_top", "GuideStickTopMsgViewHolder", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str3)));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    super.onSuccess(obj);
                    this.updateStickToState();
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    int i;
                    Context context;
                    super.onFailure(iMError);
                    if (z) {
                        i = R.string.__res_0x7f114b3c;
                    } else {
                        i = R.string.__res_0x7f113bf8;
                    }
                    View itemView = this.getItemView();
                    if (itemView != null) {
                        context = itemView.getContext();
                    } else {
                        context = null;
                    }
                    C1745020vOz.LIZIZ(context, i, 0, 12);
                }
            });
        }
    }

    public final void updateStickToState() {
        Context context;
        Boolean boolValueOf;
        Conversation conversationLIZIZ;
        View itemView = getItemView();
        if (itemView != null && (context = itemView.getContext()) != null) {
            AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
            TextView textView = null;
            if (abstractC1754990vf4 != null && (conversationLIZIZ = abstractC1754990vf4.LIZIZ()) != null) {
                boolValueOf = Boolean.valueOf(conversationLIZIZ.isStickTop());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                TextView textView2 = this.stickToTv;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                    textView2 = null;
                }
                textView2.setText(context.getString(R.string.__res_0x7f1144ce));
                TextView textView3 = this.stickToTv;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                    textView3 = null;
                }
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060187));
                TextView textView4 = this.stickToTv;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                    textView4 = null;
                }
                TextView textView5 = this.stickToTv;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                } else {
                    textView = textView5;
                }
                C1435805cv.LIZIZ(textView4, String.valueOf(textView.getText()));
                return;
            }
            TextView textView6 = this.stickToTv;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                textView6 = null;
            }
            textView6.setText(context.getString(R.string.__res_0x7f1144cd));
            TextView textView7 = this.stickToTv;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                textView7 = null;
            }
            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060156));
            TextView textView8 = this.stickToTv;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                textView8 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            TextView textView9 = this.stickToTv;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
            } else {
                textView = textView9;
            }
            sb.append((Object) textView.getText());
            sb.append(", ");
            sb.append(C0FEA.LIZ(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(textView8, StringBuilderCache.release(sb));
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        TextView textView = this.stickToTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
            textView = null;
        }
        if (id == textView.getId()) {
            stickTop();
        }
    }

    private final void updateContentBg(Message message) {
        int i;
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        if (message.isSelf()) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackground(getTextDyDrawableBg());
            }
        } else {
            View contentView2 = getMHolderContext().getContentView();
            if (contentView2 != null) {
                contentView2.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        Context context = getItemView().getContext();
        if (message.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        TextView textView = this.contentTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
            textView = null;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kbg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.contentTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.stickToTv = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        this.recyclerView = (RecyclerView) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "recycler_view");
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GuideStickTopMsgCellUI guideStickTopMsgCellUI, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(guideStickTopMsgCellUI, view);
        } else {
            OperateMonitor.onClick(view, guideStickTopMsgCellUI.getClass().getName());
            com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(guideStickTopMsgCellUI, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1965, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public void onUpdateConversation(Conversation conversation, int i) {
        String conversationId;
        String strLIZJ = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
        if (abstractC1754990vf4 != null) {
            strLIZJ = abstractC1754990vf4.LIZJ();
        }
        if (Intrinsics.areEqual(conversationId, strLIZJ)) {
            updateStickToState();
        }
    }

    public static void com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GuideStickTopMsgCellUI guideStickTopMsgCellUI, View view) {
        String simpleName;
        guideStickTopMsgCellUI.com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(guideStickTopMsgCellUI.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.guidesticktopmsg.GuideStickTopMsgCellUI", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_guidesticktopmsg_GuideStickTopMsgCellUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GuideStickTopMsgState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GuideStickTopMsgState state, int i, List<? extends Object> payloads) {
        Conversation conversationLJJIJLIJ;
        String conversationId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.currentContent = state.getContent$im_chatroom_base_release();
        updateContentBg(getCurrentMessage());
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (conversationLJJIJLIJ = cellInteractLIZ.LJJIJLIJ()) != null && (conversationId = conversationLJJIJLIJ.getConversationId()) != null) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            this.conversationModel = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this);
        }
        TextContent textContent = this.currentContent;
        if (textContent != null) {
            TextView textView = this.contentTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentTv");
                textView = null;
            }
            textView.setText(textContent.getText());
        }
        updateStickToState();
    }
}
