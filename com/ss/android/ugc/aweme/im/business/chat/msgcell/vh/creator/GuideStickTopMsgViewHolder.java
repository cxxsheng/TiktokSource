package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator;

import X.AbstractC1834280xix;
import X.C0FEA;
import X.C0MUR;
import X.C0MYS;
import X.C0XNL;
import X.C1435805cv;
import X.C1722340uoP;
import X.C1724700usD;
import X.C1752820vbZ;
import X.C1754620veT;
import X.C1854550yFe;
import X.C571770MNw;
import X.C574410MYa;
import X.C577040MdP;
import X.InterfaceC1709500uTh;
import X.InterfaceC1710110uUg;
import android.content.Context;
import android.view.View;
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
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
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
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class GuideStickTopMsgViewHolder extends BasicViewHolder<C0MUR> implements InterfaceC1710110uUg {
    public TextView M4;
    public TextView N4;
    public final RecyclerView O4;
    public final Lazy P4;
    public ConversationModelImpl Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return false;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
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
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, this.u2, false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        ConversationModelImpl conversationModelImpl = this.Q4;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
        this.Q4 = null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kbg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.M4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.N4 = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
    }

    public final void p4() {
        Context context;
        Boolean boolValueOf;
        Conversation conversationLIZIZ;
        View view = this.itemView;
        if (view != null && (context = view.getContext()) != null) {
            ConversationModelImpl conversationModelImpl = this.Q4;
            TextView textView = null;
            if (conversationModelImpl != null && (conversationLIZIZ = conversationModelImpl.LIZIZ()) != null) {
                boolValueOf = Boolean.valueOf(conversationLIZIZ.isStickTop());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                TextView textView2 = this.N4;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                    textView2 = null;
                }
                textView2.setText(context.getString(R.string.__res_0x7f1144ce));
                TextView textView3 = this.N4;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                    textView3 = null;
                }
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060187));
                TextView textView4 = this.N4;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                    textView4 = null;
                }
                TextView textView5 = this.N4;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                } else {
                    textView = textView5;
                }
                C1435805cv.LIZIZ(textView4, String.valueOf(textView.getText()));
                return;
            }
            TextView textView6 = this.N4;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                textView6 = null;
            }
            textView6.setText(context.getString(R.string.__res_0x7f1144cd));
            TextView textView7 = this.N4;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                textView7 = null;
            }
            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060156));
            TextView textView8 = this.N4;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
                textView8 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            TextView textView9 = this.N4;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideStickTopMsgViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.O4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(itemView, this, 45));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            o4(view, this);
        } else {
            OperateMonitor.onClick(view, GuideStickTopMsgViewHolder.class.getName());
            o4(view, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (this.u2) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZ((C1722340uoP) this.P4.getValue());
            }
        } else {
            ContentViewContainer contentViewContainer2 = this.x;
            if (contentViewContainer2 != null) {
                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
            }
        }
        Context context = this.itemView.getContext();
        if (msg.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else {
            boolean z = this.u2;
            i = c0mysLIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        TextView textView = this.M4;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
            textView = null;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C574410MYa();
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        String conversationId;
        String str = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        ConversationModelImpl conversationModelImpl = this.Q4;
        if (conversationModelImpl != null) {
            str = conversationModelImpl.LIZIZ;
        }
        if (Intrinsics.areEqual(conversationId, str)) {
            p4();
        }
    }

    public static void o4(View v, final GuideStickTopMsgViewHolder guideStickTopMsgViewHolder) throws JSONException {
        ConversationModelImpl conversationModelImpl;
        final boolean z;
        String str;
        SessionInfo sessionInfo;
        String str2;
        String str3;
        Message message;
        Conversation conversationLIZIZ;
        guideStickTopMsgViewHolder.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        super.onClick(v);
        int id = v.getId();
        TextView textView = guideStickTopMsgViewHolder.N4;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickToTv");
            textView = null;
        }
        if (id == textView.getId() && (((conversationModelImpl = guideStickTopMsgViewHolder.Q4) == null || (conversationLIZIZ = conversationModelImpl.LIZIZ()) == null || !conversationLIZIZ.isStickTop()) && (!false))) {
            T t2 = guideStickTopMsgViewHolder.v2;
            if (t2 != 0 && (message = t2.LIZ) != null) {
                C1724700usD.LJIIL(message);
            }
            String str4 = "";
            if (ImAbNewReportV2Experiment.LIZ()) {
                ConversationModelImpl conversationModelImpl2 = guideStickTopMsgViewHolder.Q4;
                if (conversationModelImpl2 != null && (str3 = conversationModelImpl2.LIZIZ) != null) {
                    str4 = str3;
                }
                C1752820vbZ c1752820vbZ = new C1752820vbZ(str4);
                c1752820vbZ.LJII();
                c1752820vbZ.LIZJ("to_status", "on");
                c1752820vbZ.report();
            } else {
                new C1854550yFe();
                ConversationModelImpl conversationModelImpl3 = guideStickTopMsgViewHolder.Q4;
                if (conversationModelImpl3 != null && (str2 = conversationModelImpl3.LIZIZ) != null) {
                    str4 = str2;
                }
                C577040MdP c577040MdP = (C577040MdP) guideStickTopMsgViewHolder.v2;
                if (c577040MdP != null && (sessionInfo = c577040MdP.LJI) != null && sessionInfo.isSingleChat()) {
                    str = "private";
                } else {
                    str = "group_type";
                }
                C1854550yFe.LLILLJJLI(str4, str, "on", "chat_top_click", "message", "", "", new HashMap());
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ConversationModelImpl conversationModelImpl4 = guideStickTopMsgViewHolder.Q4;
            if (conversationModelImpl4 != null) {
                final String str5 = conversationModelImpl4.LIZIZ;
                conversationModelImpl4.LJIIJJI(z, new AbstractC1834280xix<Conversation>(str5) { // from class: X.0xit
                    @Override // X.AbstractC1834280xix
                    public final C1834290xiy LIZ() {
                        String str6;
                        if (z) {
                            str6 = "on";
                        } else {
                            str6 = "off";
                        }
                        return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "stick_top", "GuideStickTopMsgViewHolder", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str6)));
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        super.onSuccess(obj);
                        guideStickTopMsgViewHolder.p4();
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
                        View view = guideStickTopMsgViewHolder.itemView;
                        if (view != null) {
                            context = view.getContext();
                        } else {
                            context = null;
                        }
                        C1745020vOz.LIZIZ(context, i, 0, 12);
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + guideStickTopMsgViewHolder.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.creator.GuideStickTopMsgViewHolder", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_creator_GuideStickTopMsgViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        String conversationId;
        C577040MdP item = (C577040MdP) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        SessionInfo sessionInfo = item.LJI;
        if (sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            this.Q4 = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this);
        }
        TextContent textContent = (TextContent) item.LIZIZ;
        if (textContent != null) {
            TextView textView = this.M4;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentTv");
                textView = null;
            }
            textView.setText(textContent.getText());
        }
        p4();
    }
}
