package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system;

import X.C05I4;
import X.C1720800ulv;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1754270vdu;
import X.C1842380xw1;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1892540zEv;
import X.C20433414qf;
import X.C2234501CQz;
import X.C366501Ns;
import X.C555440Ljf;
import X.C558280LoF;
import X.C559630LqQ;
import X.C562980Lvp;
import X.C581710Mkw;
import X.C581730Mky;
import X.InterfaceC1893170zFw;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS110S0200000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatThemeMobServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RewardToastContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.ImAwardCenterDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS18S2200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public class SystemCellUI extends AbsCellUI<SystemState> implements Observer<ChatRoomState> {
    public SystemContent content;
    public Conversation conversation;
    public Message currentMessage;
    public TextView descTv;
    public RemoteImageView iconIv;
    public SessionInfo mSessionInfo;
    public View noticePanelView;
    public String noticeSchema;
    public TextView textView;
    public View tickleGuideView;
    public TextView titleTv;
    public final Lazy chatThemeMobServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 393));
    public final Lazy tickleServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 395));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 391));
    public final Lazy chatStillServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 392));
    public final Lazy roomStateServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 394));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    public final Message getCurrentMessage() {
        return this.currentMessage;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    private final ChatListStillServiceLogic getChatStillServiceLogic() {
        return (ChatListStillServiceLogic) this.chatStillServiceLogic$delegate.getValue();
    }

    private final ChatThemeMobServiceLogic getChatThemeMobServiceLogic() {
        return (ChatThemeMobServiceLogic) this.chatThemeMobServiceLogic$delegate.getValue();
    }

    public final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue();
    }

    public final TickleServiceLogic getTickleServiceLogic() {
        return (TickleServiceLogic) this.tickleServiceLogic$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIJJLI(this);
        }
    }

    private final void logShowGroupManageLogNotice() {
        String conversationId;
        int role;
        Member member;
        Conversation conversation = this.conversation;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(this.conversation);
        Conversation conversation2 = this.conversation;
        if (conversation2 != null && (member = conversation2.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        String strLJJIJIIJIL = C1854550yFe.LJJIJIIJIL(role);
        HashMap map = new HashMap();
        map.put("conversation_id", conversationId);
        map.put("group_type", strLJJJLZIJ);
        map.put("user_role", strLJJIJIIJIL);
        C1866710yZG.LJFF("show_group_manage_log_notice", map);
    }

    public final boolean shouldBlockByAiChatStatus() {
        AIChatStatusServiceLogic aiChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        Integer value;
        SystemState mState = getMState();
        if (mState != null && (aiChatStatusServiceLogic = mState.getAiChatStatusServiceLogic()) != null && (mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ()) != null && (value = mutableLiveDataLJIIZILJ.getValue()) != null && value.intValue() == 0) {
            return true;
        }
        return false;
    }

    private final int getScreenWidth() {
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo != null && sessionInfo.isInPadMode()) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
            if (chatScreenSizeLogic == null) {
                return ScreenUtils.getScreenWidth(getItemView().getContext());
            }
            return chatScreenSizeLogic.LJIJI();
        }
        return ScreenUtils.getScreenWidth(getItemView().getContext());
    }

    private final void handleTickleNotice() {
        Message messageLJJI;
        if (getTickleServiceLogic() != null) {
            TickleServiceLogic.LJJIII(this.currentMessage);
        }
        View view = this.tickleGuideView;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        TickleServiceLogic tickleServiceLogic = getTickleServiceLogic();
        String conversationId = null;
        if (tickleServiceLogic != null && (messageLJJI = tickleServiceLogic.LJJI(this.currentMessage)) != null) {
            Object contentObj = messageLJJI.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJJI, true);
            }
            if (!(contentObj instanceof SystemContent)) {
                contentObj = null;
            }
            SystemContent systemContent = (SystemContent) contentObj;
            if (systemContent != null) {
                if (this.tickleGuideView == null) {
                    this.tickleGuideView = tryToInflateViewStub(R.id.sdc);
                }
                View view2 = this.tickleGuideView;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._3eu_res_0x7f0abf1a);
                MessageViewHelper.LJIIZILJ(messageLJJI, systemContent, textView, null, null);
                Context context = getItemView().getContext();
                Message message = this.currentMessage;
                if (message != null) {
                    conversationId = message.getConversationId();
                }
                MessageViewHelper.LIZJ(textView, context, C558280LoF.LJII(conversationId), R.color.__res_0x7f060198);
            }
        }
    }

    private final void setTextViewPadding() {
        TextView textView = this.textView;
        boolean z = true;
        if (textView != null) {
            float f = 8;
            float f2 = 2;
            textView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView2 = this.textView;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
            z = false;
        }
        MessageViewHelper.LJIILL(getItemView().getContext(), textView2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01cf A[PHI: r3
      0x01cf: PHI (r3v74 java.util.Map<java.lang.String, java.lang.String>) = (r3v71 java.util.Map<java.lang.String, java.lang.String>), (r3v78 java.util.Map<java.lang.String, java.lang.String>) binds: [B:126:0x01e9, B:121:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0111 A[PHI: r20
      0x0111: PHI (r20v3 java.lang.String) = (r20v1 java.lang.String), (r20v5 java.lang.String) binds: [B:76:0x0132, B:64:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0134  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI.onAttachedToWindow():void");
    }

    public final void setCurrentMessage(Message message) {
        this.currentMessage = message;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        C1754270vdu.LJFF().LJJIIJ();
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    private final void showActivityToast(RewardToastContent rewardToastContent) {
        if (rewardToastContent == null) {
            return;
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ImAwardCenterDialog(context, rewardToastContent));
    }

    private final View tryToInflateViewStub(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
            return ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final boolean achieveFriends(SystemContent systemContent) {
        Integer numValueOf;
        Map<String, String> ext;
        if (C366501Ns.LIZIZ.LIZ()) {
            List listLIZ = C366501Ns.LIZ();
            String str = null;
            if (systemContent != null) {
                numValueOf = Integer.valueOf(systemContent.getType());
            } else {
                numValueOf = null;
            }
            if (!CollectionsKt___CollectionsKt.contains(listLIZ, numValueOf)) {
                Message message = this.currentMessage;
                if (message != null && (ext = message.getExt()) != null) {
                    str = ext.get("a:follow_hello_msg");
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    private final String getRedPacketOrderNo(SystemContent systemContent) {
        SystemContent.Key[] template = systemContent.getTemplate();
        if (template != null) {
            for (SystemContent.Key key : template) {
                if (key.getAction() == 8) {
                    Map<String, String> extra = key.getExtra();
                    if (extra == null) {
                        extra = MapsKt__MapsKt.emptyMap();
                    }
                    if (extra.containsKey("order_no")) {
                        Map<String, String> extra2 = key.getExtra();
                        if (extra2 == null) {
                            return null;
                        }
                        return extra2.get("order_no");
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.rm0);
        this.textView = textView;
        if (textView != null) {
            textView.setMaxWidth(getScreenWidth() - (((int) textView.getContext().getResources().getDimension(R.dimen.__res_0x7f070649)) * 2));
        }
    }

    private final void reportSilentMobIfNeed(SystemContent systemContent) {
        SystemContent.Key[] template;
        SystemContent.Key key;
        Map<String, String> extra;
        SystemContent.Key key2;
        if ((systemContent.getType() == 108 || systemContent.getType() == 109) && (template = systemContent.getTemplate()) != null && (key = template[0]) != null && (extra = key.getExtra()) != null && !extra.isEmpty() && Intrinsics.areEqual(extra.get("silent_notice_need_mob"), ProfileManager.VERSION)) {
            SystemContent.Key[] template2 = systemContent.getTemplate();
            if (template2 != null && (key2 = template2[0]) != null) {
                extra.put("silent_notice_need_mob", "0");
                key2.setExtra(extra);
            }
            String str = extra.get("group_type");
            String str2 = extra.get("notice_type");
            String str3 = extra.get("is_mute_person");
            HashMap map = new HashMap();
            map.put("group_type", str);
            map.put("notice_type", str2);
            map.put("is_mute_person", str3);
            C1866710yZG.LJFF("group_mute_notice_show", map);
            ImTask.callInBackground("SystemViewHolder_reportSilentMobIfNeed", new ACallableS110S0200000_13(systemContent, this, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        SystemContent.Key[] template;
        SystemContent.Key key;
        Map<String, String> extra;
        Intrinsics.checkNotNullParameter(message, "message");
        super.logOnlyOnceWhenAttachToWindow(message);
        SystemContent systemContent = this.content;
        if (systemContent != null && systemContent.getType() == 114) {
            SystemContent systemContent2 = this.content;
            if ((systemContent2 instanceof SystemContent) && systemContent2 != null && (template = systemContent2.getTemplate()) != null && (key = template[0]) != null && (extra = key.getExtra()) != null) {
                C1854550yFe.LLFZ(extra.get("conversation_id"), extra.get("uid"), extra.get("company_name"));
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMessageQueried(C581730Mky event) {
        Message message;
        TextView textView;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ.isSameConversation(this.mSessionInfo) && (message = this.currentMessage) != null && (textView = this.textView) != null) {
            Iterator<T> it = event.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!C1729600v07.LJJJJIZL((Message) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MessageViewHelper.LJIIJJI(textView, "msg", message);
            MessageViewHelper.LJIIJJI(textView, "last_non_system_msg", (Message) next);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logChatGroupNoticeShow(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r6) {
        /*
            r5 = this;
            com.bytedance.im.core.model.Message r0 = r5.currentMessage
            r1 = 0
            if (r0 == 0) goto L1c
            java.util.Map r2 = r0.getExt()
            if (r2 == 0) goto L1c
            java.lang.String r0 = "a:mix_photo_notice_type"
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L1c
            int r0 = r2.hashCode()
            switch(r0) {
                case 49: goto L59;
                case 50: goto L64;
                case 51: goto L6f;
                case 52: goto L7a;
                case 53: goto L85;
                case 54: goto L90;
                case 55: goto L9b;
                default: goto L1c;
            }
        L1c:
            java.lang.String r4 = "go_visit"
        L1e:
            java.lang.String r0 = X.C1848800y6N.LIZ
            com.bytedance.im.core.model.Conversation r0 = r5.conversation
            r2 = 1
            if (r0 == 0) goto L56
            boolean r0 = r0.isSingleChat()
            if (r0 != r2) goto L56
            java.lang.String r3 = "private"
        L2d:
            com.bytedance.im.core.model.Conversation r0 = r5.conversation
            if (r0 == 0) goto L53
            boolean r0 = r0.isSingleChat()
            if (r0 != r2) goto L53
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.mSessionInfo
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            if (r0 == 0) goto L51
            java.lang.String r2 = r0.getUid()
        L45:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.mSessionInfo
            if (r0 == 0) goto L4d
            java.lang.String r1 = r0.getConversationId()
        L4d:
            X.C1848800y6N.LLIFFJFJJ(r3, r2, r1, r4)
            return
        L51:
            r2 = r1
            goto L45
        L53:
            java.lang.String r2 = ""
            goto L45
        L56:
            java.lang.String r3 = "group"
            goto L2d
        L59:
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "go_invite"
            goto L1e
        L64:
            java.lang.String r0 = "2"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "go_initiate"
            goto L1e
        L6f:
            java.lang.String r0 = "3"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "new_participator"
            goto L1e
        L7a:
            java.lang.String r0 = "4"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "generating"
            goto L1e
        L85:
            java.lang.String r0 = "5"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "done"
            goto L1e
        L90:
            java.lang.String r0 = "6"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "failure"
            goto L1e
        L9b:
            java.lang.String r0 = "7"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            java.lang.String r4 = "reflux_chat_notice"
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI.logChatGroupNoticeShow(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0y7D] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void logGoodLuckNoticeShow(SystemContent systemContent) {
        ?? AreEqual;
        String str;
        String conversationId;
        SystemContent.Key[] template;
        Map<String, String> extra;
        String str2;
        String uid;
        String singleChatFromUserId = null;
        if (systemContent != null && (template = systemContent.getTemplate()) != null) {
            int length = template.length;
            int i = 0;
            AreEqual = 0;
            while (i < length) {
                SystemContent.Key key = template[i];
                if (key != null && (extra = key.getExtra()) != null && (str2 = extra.get("luckiest_uid")) != null) {
                    User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
                    if (curUser != null) {
                        uid = curUser.getUid();
                    } else {
                        uid = null;
                    }
                    AreEqual = Intrinsics.areEqual(uid, str2);
                }
                i++;
                AreEqual = AreEqual;
            }
        } else {
            AreEqual = 0;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        ?? r2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        r2.LJJIFFI("chat_type", str);
        SessionInfo sessionInfo2 = this.mSessionInfo;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        r2.LJJIFFI("conversation_id", conversationId);
        SessionInfo sessionInfo3 = this.mSessionInfo;
        if (sessionInfo3 != null) {
            singleChatFromUserId = sessionInfo3.getSingleChatFromUserId();
        }
        r2.LJJIFFI("to_user_id", singleChatFromUserId);
        r2.LJJIFFI("params_for_activity", "ug_activity");
        r2.LJIL(AreEqual, "is_lucky_king");
        C1866710yZG.LJFF("chat_lucky_king_notice_show", r2.builder());
    }

    private final void handleCreateAIProfileView(SystemContent systemContent) {
        Object objCreateFailure;
        String strLJIILL;
        UrlModel avatarSmall;
        IMUser singleChatFromUser;
        boolean z;
        IMUser singleChatFromUser2;
        IMUser singleChatFromUser3;
        TimeCellLogic timeCellLogic;
        IMUser singleChatFromUser4;
        String conversationId;
        try {
            tryToInflateViewStub(R.id.abb);
            SessionInfo sessionInfo = this.mSessionInfo;
            objCreateFailure = null;
            uid = null;
            String uid = null;
            if (sessionInfo != null && (singleChatFromUser4 = sessionInfo.getSingleChatFromUser()) != null) {
                Message message = this.currentMessage;
                if (message != null) {
                    conversationId = message.getConversationId();
                } else {
                    conversationId = null;
                }
                strLJIILL = C1729700v0H.LJIILL(singleChatFromUser4, true, "message_card.name", conversationId);
            } else {
                strLJIILL = null;
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (timeCellLogic = (TimeCellLogic) cellInteractLIZ.LJIJI(TimeCellLogic.class)) != null) {
                timeCellLogic.hideTime();
            }
            TextView textView = this.textView;
            if (textView != null) {
                textView.setVisibility(8);
            }
            String tips = systemContent.getTips();
            SessionInfo sessionInfo2 = this.mSessionInfo;
            if (sessionInfo2 == null || (singleChatFromUser3 = sessionInfo2.getSingleChatFromUser()) == null || (avatarSmall = singleChatFromUser3.getAvatarLarger()) == null) {
                SessionInfo sessionInfo3 = this.mSessionInfo;
                if (sessionInfo3 != null && (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) != null) {
                    avatarSmall = singleChatFromUser.getAvatarSmall();
                } else {
                    avatarSmall = null;
                }
            }
            View itemView = getItemView();
            if (itemView != null) {
                AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ndp);
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bea);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.beb);
                LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uzm);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ack);
                SessionInfo sessionInfo4 = this.mSessionInfo;
                boolean z2 = true;
                if (sessionInfo4 != null && sessionInfo4.getChatType() == 7) {
                    frameLayout.setVisibility(0);
                    C562980Lvp.LIZ(getItemView().getContext(), imageView);
                    textView2.setVisibility(0);
                } else {
                    frameLayout.setVisibility(8);
                    textView2.setVisibility(8);
                }
                ImFrescoUtils.INSTANCE.getClass();
                ImFrescoUtils.LIZ(avatarImageView, avatarSmall, "SystemViewHolder");
                C1720800ulv.LIZIZ(avatarImageView);
                Intrinsics.checkNotNull(avatarImageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS40S0100000_2(this, 2419));
                DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._20u_res_0x7f0abc46);
                Context context = getItemView().getContext();
                CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
                if (cellInteractLIZ2 != null && cellInteractLIZ2.isWallpaperFinalSet()) {
                    z = true;
                } else {
                    z = false;
                }
                MessageViewHelper.LIZIZ(context, linearLayout, duxTextView, z);
                SessionInfo sessionInfo5 = this.mSessionInfo;
                if (sessionInfo5 != null && sessionInfo5.getChatType() == 7) {
                    SessionInfo sessionInfo6 = this.mSessionInfo;
                    if (sessionInfo6 != null && (singleChatFromUser2 = sessionInfo6.getSingleChatFromUser()) != null) {
                        uid = singleChatFromUser2.getUid();
                    }
                    SingleAIDoubleHelper.LIZIZ(uid, new ALambdaS130S1100000_4(duxTextView, strLJIILL, 10));
                } else {
                    duxTextView.setText(strLJIILL);
                }
                DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._20s_res_0x7f0abc43);
                Context context2 = getItemView().getContext();
                CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
                if (cellInteractLIZ3 == null || !cellInteractLIZ3.isWallpaperFinalSet()) {
                    z2 = false;
                }
                MessageViewHelper.LIZJ(duxTextView2, context2, z2, R.color.__res_0x7f060198);
                duxTextView2.setText(tips);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sys3.SystemCellUI", "hcaiprov", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message2 = thM1869exceptionOrNullimpl.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            C559630LqQ.LJFF(message2, false, false, false, 14);
        }
    }

    public final void logHuolongguoNoticeShow(SystemContent content) {
        String strJoinToString$default;
        SystemContent.Key key;
        Long longOrNull;
        String str;
        String str2;
        Long lValueOf;
        String strLJIL;
        String str3;
        String conversationId;
        Map<String, String> ext;
        Map<String, String> ext2;
        Map<String, String> ext3;
        String str4;
        String link;
        Long lValueOf2;
        Map<String, String> ext4;
        int length;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(content, "content");
        SystemContent.Key[] template = content.getTemplate();
        if (template != null) {
            ArrayList arrayList = new ArrayList();
            for (SystemContent.Key key2 : template) {
                Map<String, String> extra = key2.getExtra();
                if (extra != null) {
                    str6 = extra.get("a:spring_notice_type");
                } else {
                    str6 = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str6)) {
                    arrayList.add(key2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map<String, String> extra2 = ((SystemContent.Key) it.next()).getExtra();
                if (extra2 != null) {
                    str5 = extra2.get("a:spring_notice_type");
                } else {
                    str5 = null;
                }
                arrayList2.add(str5);
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        SystemContent.Key[] template2 = content.getTemplate();
        if (template2 != null && template2.length - 1 >= 0) {
            while (true) {
                int i = length - 1;
                key = template2[length];
                if (key.getAction() == 6 && IMExtensionsKt.isNonNullOrEmpty(key.getLink())) {
                    break;
                } else if (i < 0) {
                    break;
                } else {
                    length = i;
                }
            }
        } else {
            key = null;
        }
        if (key != null && (link = key.getLink()) != null) {
            Message message = this.currentMessage;
            if (message != null) {
                lValueOf2 = Long.valueOf(message.getConversationShortId());
            } else {
                lValueOf2 = null;
            }
            Uri uri = Uri.parse(C581710Mkw.LIZIZ(link, String.valueOf(lValueOf2), MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "click_chat_notice"))));
            String queryParameter = uri.getQueryParameter("chat_type");
            String queryParameter2 = uri.getQueryParameter("to_user_id");
            String queryParameter3 = uri.getQueryParameter("cid");
            String queryParameter4 = uri.getQueryParameter("chat_game_type");
            String queryParameter5 = uri.getQueryParameter("task_type");
            String queryParameter6 = uri.getQueryParameter("task_id");
            String queryParameter7 = uri.getQueryParameter("enter_from");
            String queryParameter8 = uri.getQueryParameter("enter_method");
            if (strJoinToString$default == null || strJoinToString$default.length() == 0) {
                Message message2 = this.currentMessage;
                if (message2 != null && (ext4 = message2.getExt()) != null) {
                    strJoinToString$default = ext4.get("a:spring_notice_type");
                } else {
                    strJoinToString$default = null;
                }
            }
            C1866710yZG.LJFF("sf_2024_chat_task_notice_show", MapsKt__MapsKt.mapOf(TuplesKt.to("params_for_activity", "ug_activity"), TuplesKt.to("enter_from", queryParameter7), TuplesKt.to("enter_method", queryParameter8), TuplesKt.to("chat_type", queryParameter), TuplesKt.to("to_user_id", queryParameter2), TuplesKt.to("conversation_id", queryParameter3), TuplesKt.to("chat_game_type", queryParameter4), TuplesKt.to("task_type", queryParameter5), TuplesKt.to("task_id", queryParameter6), TuplesKt.to("notice_type", strJoinToString$default)));
            return;
        }
        Message message3 = this.currentMessage;
        if (message3 != null && (ext3 = message3.getExt()) != null && (str4 = ext3.get("a:spring_notice_task_type")) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
        } else {
            longOrNull = null;
        }
        Message message4 = this.currentMessage;
        if (message4 != null && (ext2 = message4.getExt()) != null) {
            str = ext2.get("a:spring_notice_task_id");
        } else {
            str = null;
        }
        Message message5 = this.currentMessage;
        if (message5 == null || (ext = message5.getExt()) == null || (str2 = ext.get("a:spring_notice_type")) == null) {
            str2 = "others";
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message6 = this.currentMessage;
        if (message6 != null) {
            lValueOf = Long.valueOf(message6.getConversationShortId());
        } else {
            lValueOf = null;
        }
        Conversation conversationLJI = c20433414qfLIZ.LJI(lValueOf);
        if (conversationLJI != null) {
            if (conversationLJI.isSingleChat()) {
                str3 = "private";
            } else {
                str3 = "group";
            }
            if (conversationLJI.isSingleChat()) {
                strLJIL = ConversationExtKt.LJIL(conversationLJI);
            } else {
                strLJIL = "";
            }
        } else {
            strLJIL = null;
            str3 = null;
        }
        String strLIZ = C1842380xw1.LIZ(longOrNull);
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("params_for_activity", "ug_activity");
        pairArr[1] = TuplesKt.to("enter_from", "chat");
        pairArr[2] = TuplesKt.to("enter_method", "click_chat_notice");
        pairArr[3] = TuplesKt.to("chat_type", String.valueOf(str3));
        pairArr[4] = TuplesKt.to("to_user_id", String.valueOf(strLJIL));
        Message message7 = this.currentMessage;
        if (message7 != null) {
            conversationId = message7.getConversationId();
        } else {
            conversationId = null;
        }
        pairArr[5] = TuplesKt.to("conversation_id", String.valueOf(conversationId));
        pairArr[6] = TuplesKt.to("chat_game_type", strLIZ);
        pairArr[7] = TuplesKt.to("task_type", String.valueOf(longOrNull));
        pairArr[8] = TuplesKt.to("task_id", String.valueOf(str));
        pairArr[9] = TuplesKt.to("notice_type", str2);
        C1866710yZG.LJFF("sf_2024_chat_task_notice_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    private final void reportTemplateKeyShowEvent(SystemContent systemContent, String str) {
        Message message = this.currentMessage;
        if (message != null) {
            SystemNoticeMobHelper.LJFF(message, systemContent, new ALambdaS138S1100000_13(systemContent, str, 12));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19e3, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final boolean shouldShowActivityToast(SystemContent systemContent, Message message) {
        long serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime();
        if (serverTime <= 0) {
            serverTime = System.currentTimeMillis();
        }
        if (systemContent.getRewardToastContent() != null && serverTime - (message.getCreatedAt() / 1000) < 20) {
            return true;
        }
        return false;
    }

    private final String addConversationIdForSchema(String str, String str2) {
        boolean z = true;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, " https", false, 2, null)) {
                z = false;
            }
            if (z) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String string = replaceQueryParameterSafely(uri, "conversation_id", str2).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://webview?url=");
                sb.append(Uri.encode(string));
                return StringBuilderCache.release(sb);
            }
            Uri uri2 = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            return replaceQueryParameterSafely(uri2, "conversation_id", str2).toString();
        }
        return str;
    }

    private final void handleCreateGroupRewardView(Message message, SystemContent systemContent) throws Resources.NotFoundException {
        WallpaperMaskCellLogic wallpaperMaskCellLogic;
        String conversationId;
        float dimension;
        Context context;
        Resources resources;
        WallpaperMaskCellLogic wallpaperMaskCellLogic2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        tryToInflateViewStub(R.id.sc5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sc4);
        this.noticePanelView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.content_layout)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(MessageCellStyleHelper.LIZ(message.isSelf()).LJIIJ);
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && (wallpaperMaskCellLogic2 = (WallpaperMaskCellLogic) cellInteractLIZ2.LJIJI(WallpaperMaskCellLogic.class)) != null) {
                wallpaperMaskCellLogic2.setMaskViewVisiblity(true);
            }
        } else {
            CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
            if (cellInteractLIZ3 != null && (wallpaperMaskCellLogic = (WallpaperMaskCellLogic) cellInteractLIZ3.LJIJI(WallpaperMaskCellLogic.class)) != null) {
                wallpaperMaskCellLogic.setMaskViewVisiblity(false);
            }
        }
        this.titleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vz6);
        this.iconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.icon_iv);
        this.descTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fw7);
        String schema = systemContent.getSchema();
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        this.noticeSchema = addConversationIdForSchema(schema, conversationId);
        TextView textView = this.textView;
        int i = 8;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.noticePanelView;
        if (view != null) {
            String title = systemContent.getTitle();
            if (title != null && title.length() != 0) {
                i = 0;
            }
            view.setVisibility(i);
        }
        View view2 = this.noticePanelView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2420));
        }
        TextView textView2 = this.titleTv;
        if (textView2 != null) {
            textView2.setText(systemContent.getTitle());
        }
        TextView textView3 = this.descTv;
        if (textView3 != null) {
            textView3.setText(systemContent.getDesc());
        }
        String iconUrl = systemContent.getIconUrl();
        if (iconUrl != null) {
            RemoteImageView remoteImageView = this.iconIv;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            RemoteImageView remoteImageView2 = this.iconIv;
            if (remoteImageView2 != null && (context = remoteImageView2.getContext()) != null && (resources = context.getResources()) != null) {
                dimension = resources.getDimension(R.dimen.__res_0x7f0706e2);
            } else {
                dimension = 4.0f;
            }
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.LJFF = new C1892540zEv(dimension, 0.0f, 0.0f, dimension);
            C555440Ljf c555440Ljf = new C555440Ljf(this.iconIv);
            c555440Ljf.LIZ("cause_SystemViewHolder");
            CircleOptions circleOptionsBuild = builderNewBuilder.build();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJ = circleOptionsBuild;
            frescoLoadParams.LIZLLL = iconUrl;
            frescoLoadParams.LJIIL = new InterfaceC1893170zFw() { // from class: X.0Mkz
                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view3) {
                }

                @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view3, Throwable th) {
                    RemoteImageView remoteImageView3 = this.LIZIZ.iconIv;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setVisibility(8);
                    }
                }
            };
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
        String iconUrl2 = systemContent.getIconUrl();
        if (iconUrl2 == null || iconUrl2.length() == 0) {
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.iconIv);
            c555440Ljf2.LIZ.LJ = R.drawable.im_share_web_cover;
            c555440Ljf2.LIZ("cause_SystemViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((SystemState) c05i4, i, (List<? extends Object>) list);
    }

    public final void logChatMilestoneNoticeShow(String str, Boolean bool, String str2) {
        Message message = this.currentMessage;
        if (message != null) {
            SystemContent systemContent = this.content;
            if (!(systemContent instanceof SystemContent)) {
                systemContent = null;
            }
            SystemNoticeMobHelper.LJFF(message, systemContent, new ALambdaS18S2200000_13(str, this, bool, str2, 1));
        }
    }

    private final Uri replaceQueryParameterSafely(Uri uri, String str, String str2) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str3 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str3, str)) {
                Iterator<String> it = uri.getQueryParameters(str3).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str3, it.next());
                }
            }
        }
        builderClearQuery.appendQueryParameter(str, str2);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState r13, int r14, java.util.List<? extends java.lang.Object> r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState, int, java.util.List):void");
    }

    public static /* synthetic */ void logChatMilestoneNoticeShow$default(SystemCellUI systemCellUI, String str, Boolean bool, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "chat";
            }
            systemCellUI.logChatMilestoneNoticeShow(str, bool, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logChatMilestoneNoticeShow");
    }
}
