package com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick;

import X.AbstractC1714740uc9;
import X.C0FF8;
import X.C0FQE;
import X.C0LKR;
import X.C0MLN;
import X.C0MZQ;
import X.C1451405fR;
import X.C1703270uJe;
import X.C1703280uJf;
import X.C1711390uWk;
import X.C1711950uXe;
import X.C1712100uXt;
import X.C1712300uYD;
import X.C1714820ucH;
import X.C1715430udG;
import X.C1719990ukc;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1731120v2Z;
import X.C1731240v2l;
import X.C1734980v8n;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1745320vPT;
import X.C1748140vU1;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1831010xdg;
import X.C1838840xqJ;
import X.C1843210xxM;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C20429614q3;
import X.C20433414qf;
import X.C20456814uR;
import X.C20861016dR;
import X.C397250Fb6;
import X.C559050LpU;
import X.C576640Mcl;
import X.InterfaceC1709710uU2;
import X.InterfaceC576400McN;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bd.im.model.group.sharedalbum.AlbumState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.ies.uikit.toast.PopupToast;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMLongPressPanelAnimOpt;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.MessageCellInteractionTrack;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MsgReportEvent;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMsgConfirmDialog;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.GroupMsgPublishServiceImpl;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.RemoveCloseFriendRequestUtil;
import com.ss.android.ugc.aweme.im.utils.report.DeleteFrom;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class DefaultLongClickHandler implements InterfaceC1709710uU2 {
    public final Context LIZ;
    public final Message LIZIZ;
    public final BaseContent LIZJ;
    public final SessionInfo LIZLLL;
    public final C0MLN LJ;
    public C1715430udG LJFF;
    public PopupToast LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC1709710uU2
    public void LJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC1709710uU2
    public void LJIIIIZZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC1709710uU2
    public void LJIIJJI(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC1709710uU2
    public void LJIILIIL(View v, C0MZQ c0mzq) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC1709710uU2
    public void LJIIZILJ(View v, C0MZQ c0mzq) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJII(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(v);
        TopMsgConfirmDialog topMsgConfirmDialog = new TopMsgConfirmDialog(this.LIZIZ, this.LIZ, true);
        C1451405fR.LIZ(topMsgConfirmDialog, 2, lifecycleOwner);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(topMsgConfirmDialog);
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIILJJIL(View v) {
        String conversationId;
        Intrinsics.checkNotNullParameter(v, "v");
        Context context = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Message message = this.LIZIZ;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.LIZLLL;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        C20861016dR.LIZLLL(context, 1, true, new Runnable() { // from class: X.0upI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJJLI(message);
            }
        }, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C20861016dR.LIZ, C1724700usD.LJI(this.LIZJ))), conversationLJII, message);
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        if (c1838840xqJ.LIZ().LIZIZ(this.LIZIZ)) {
            c1838840xqJ.LIZ().LIZ(this.LIZIZ);
        } else {
            c1838840xqJ.LIZ().LJFF(this.LIZIZ);
        }
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC576400McN interfaceC576400McNLIZLLL = C1838840xqJ.LIZIZ.LIZLLL();
        interfaceC576400McNLIZLLL.permission();
        if (C559050LpU.LIZ.LIZLLL(this.LIZIZ) == AlbumState.IN_ALBUM) {
            interfaceC576400McNLIZLLL.LIZLLL().LJII(this.LIZIZ);
        } else {
            interfaceC576400McNLIZLLL.LIZLLL().LIZ(this.LIZIZ);
        }
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIJI(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(v);
        TopMsgConfirmDialog topMsgConfirmDialog = new TopMsgConfirmDialog(this.LIZIZ, this.LIZ, false);
        C1451405fR.LIZ(topMsgConfirmDialog, 2, lifecycleOwner);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(topMsgConfirmDialog);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        if (!c1754050vdYLJ.LIZIZ.getBoolean("has_operate_top_msg", false)) {
            c1754050vdYLJ.LIZIZ.storeBoolean("has_operate_top_msg", true);
        }
    }

    public void LJIJJLI(Message toDeleteMessage) {
        SessionInfo sessionInfo;
        Intrinsics.checkNotNullParameter(toDeleteMessage, "toDeleteMessage");
        C1736770vBg.LIZJ(toDeleteMessage, false, null);
        EventBusWrapper.post(new C1703270uJe(this.LIZIZ, this.LIZLLL));
        if (ImAbNewReportExperiment.LIZ() && (sessionInfo = this.LIZLLL) != null) {
            new C1712100uXt(DeleteFrom.CLICK_DIRECT_DELETE, sessionInfo, toDeleteMessage).report();
        } else {
            C1724700usD.LJIIJJI(this.LIZIZ, this.LIZJ);
        }
    }

    @Override // X.InterfaceC1709710uU2
    public final void LIZ(View v) {
        String str;
        boolean z;
        String conversationId;
        String str2;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.LIZJ instanceof EmojiContent) {
            SessionInfo sessionInfo = this.LIZLLL;
            if (sessionInfo != null && sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            if (this.LIZIZ.getMsgStatus() != 2 && this.LIZIZ.getMsgStatus() != 5) {
                z = false;
            } else {
                z = true;
            }
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(v);
            Context context = this.LIZ;
            SessionInfo sessionInfo2 = this.LIZLLL;
            if (sessionInfo2 != null) {
                conversationId = sessionInfo2.getConversationId();
            } else {
                conversationId = null;
            }
            EmojiContent emojiContent = (EmojiContent) this.LIZJ;
            long msgId = this.LIZIZ.getMsgId();
            long conversationShortId = this.LIZIZ.getConversationShortId();
            SessionInfo sessionInfo3 = this.LIZLLL;
            if (sessionInfo3 != null && sessionInfo3.getFromHalfScreen()) {
                str2 = "chat_half";
            } else {
                str2 = "chat";
            }
            C1731120v2Z.LIZLLL(context, conversationId, emojiContent, str, "long_press", z, msgId, conversationShortId, 0L, null, lifecycleOwner, false, null, str2, 23296);
        }
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIIIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        BaseContent baseContent = this.LIZJ;
        if ((baseContent instanceof EmojiContent) && ((EmojiContent) baseContent).getPackageId() > 0) {
            EmojiServiceProxy.get().LJIILL();
            StoreManager.LJ(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(((EmojiContent) this.LIZJ).getPackageId())).toString(), new ALambdaS507S0200000_34(this, v, 78));
            EmojiBusinessMobHelper.LIZJ(((EmojiContent) this.LIZJ).getPackageId(), "long_press", null, null, false);
        }
    }

    @Override // X.InterfaceC1709710uU2
    public void LJIIJ(View v) {
        SharePackage sharePackageGenerateSharePackage;
        Intrinsics.checkNotNullParameter(v, "v");
        C1843210xxM.LIZIZ.LIZ = System.currentTimeMillis();
        BaseContent baseContent = this.LIZJ;
        if (baseContent instanceof SubscribeContent) {
            if (baseContent != null) {
                sharePackageGenerateSharePackage = baseContent.generateSharePackage();
            } else {
                sharePackageGenerateSharePackage = null;
            }
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iLegacyServiceLJFF.LJIILL(context, sharePackageGenerateSharePackage, null, null, false, AFLambdaS392S0000000_34.get$arr$(186));
            return;
        }
        if (v.getContext() instanceof Activity) {
            ILegacyService iLegacyServiceLJFF2 = C1754270vdu.LJFF();
            Context context2 = v.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            iLegacyServiceLJFF2.LJJJIL((Activity) context2);
        }
        ImTask.callInBackground("DefaultLongClickHandler_onClickShare", new Callable() { // from class: X.0MG5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1754270vdu.LJFF().LJJJ();
                return Unit.INSTANCE;
            }
        });
        Context context3 = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C1731240v2l.LJFF(context3, this.LIZJ, this.LIZIZ, null, null, 24);
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIJJ(View v) {
        Activity activity;
        Intrinsics.checkNotNullParameter(v, "v");
        String str = C1848800y6N.LIZ;
        String conversationId = this.LIZIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1848800y6N.LLILL(conversationId, "private", "chat", "long_press");
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(this.LIZIZ.getMsgId()));
        String conversationId2 = this.LIZIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        MsgReportEvent msgReportEvent = new MsgReportEvent(listListOf, conversationId2, "chat", "long_press");
        SessionInfo sessionInfo = this.LIZLLL;
        Context context = v.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        ReportMsgUtil.LIZLLL(msgReportEvent, sessionInfo, activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // X.InterfaceC1709710uU2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJFF(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZLLL
            if (r0 != 0) goto La
            return
        La:
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent r1 = X.C530240Kk7.LIZ(r1)
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L41
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent> r0 = com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent.class
            com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent r0 = r1.LJIILJJIL(r0)
            com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent r0 = (com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent) r0
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter r0 = r0.h
            if (r0 == 0) goto L41
            boolean r0 = r0.LIZIZ()
            if (r0 != r6) goto L41
            r0 = 1
        L32:
            r2 = 2131839698(0x7f114ad2, float:1.9312655E38)
            r4 = 12
            if (r0 == 0) goto L43
            android.content.Context r0 = r8.getContext()
            X.C1745020vOz.LJII(r0, r2, r5, r4)
            return
        L41:
            r0 = 0
            goto L32
        L43:
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZLLL
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            if (r1 == 0) goto L98
            boolean r0 = r1.isGroupChat()
            if (r0 != r6) goto L71
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJIJIL(r1)
            if (r0 == 0) goto L6f
            android.content.Context r1 = r8.getContext()
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r0 = r0.getString(r2)
            X.C1745020vOz.LJIIIIZZ(r1, r0, r5, r4)
            return
        L6f:
            if (r1 == 0) goto L98
        L71:
            boolean r0 = r1.isThreadChat()
            if (r0 != r6) goto L98
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJZIJLIL(r1)
            if (r0 != 0) goto L98
            android.content.Context r3 = r8.getContext()
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting.LIZLLL()
            r1[r5] = r0
            r0 = 2131838311(0x7f114567, float:1.9309842E38)
            java.lang.String r0 = r2.getString(r0, r1)
            X.C1745020vOz.LJIIIIZZ(r3, r0, r5, r4)
            return
        L98:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZLLL
            boolean r4 = r0.isGroupChat()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZLLL
            java.lang.String r3 = r0.getConversationId()
            com.bytedance.im.core.model.Message r2 = r7.LIZIZ
            java.lang.String r1 = "message_long_press"
            java.lang.String r0 = "quote_message"
            X.C1724700usD.LJIILLIIL(r0, r4, r3, r2, r1)
            X.0MLN r1 = r7.LJ
            if (r1 == 0) goto Lb6
            com.bytedance.im.core.model.Message r0 = r7.LIZIZ
            r1.LIZJ(r0, r5)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler.LJFF(android.view.View):void");
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJI(View v) {
        String str;
        Integer numValueOf;
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chat");
        if (this.LIZIZ.isSelf()) {
            str = "_self";
        } else {
            str = "_peer";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = new HashMap();
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        String strLJII = ChatBubbleHelper.LJII(this.LIZIZ);
        if (strLJII == null) {
            strLJII = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("peer_bubble_id", strLJII);
        String strLJIIIIZZ = ChatBubbleHelper.LJIIIIZZ(this.LIZIZ);
        String str2 = "0";
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "0";
        }
        map.put("peer_bubble_source", strLJIIIIZZ);
        map.put("peer_sec_uid", this.LIZIZ.getSecSender());
        map.put("conversation_id", this.LIZIZ.getConversationId());
        if (C20456814uR.LIZIZ(this.LIZIZ)) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_group_con", str2);
        map.put("enter_from", strRelease);
        if (!C20456814uR.LIZIZ(this.LIZIZ)) {
            SessionInfo sessionInfo = this.LIZLLL;
            if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            map.put("follow_status", String.valueOf(numValueOf));
        }
        Context context = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ChatBubbleHelper.LJIIJJI(context, String.valueOf(this.LIZIZ.getConversationShortId()), map);
    }

    @Override // X.InterfaceC1709710uU2
    public final void LIZLLL(View v) {
        String conversationId;
        String enterFromForMob;
        String enterMethodForMob;
        String conversationId2;
        AbstractC1714740uc9 messageModel;
        C1714820ucH c1714820ucH;
        C20429614q3 c20429614q3;
        List listReversed;
        Intrinsics.checkNotNullParameter(v, "v");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.LIZLLL;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        int size = 0;
        if (!ConversationExtKt.LLJZIJLIL(c20433414qfLIZ.LJII(conversationId))) {
            Context context = this.LIZ;
            C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f114567, ImThreadConfigsSetting.LIZLLL()), 0, 12);
            return;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context2 = this.LIZ;
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeThread.getIntValue());
        if (((Boolean) this.LJII.getValue()).booleanValue()) {
            SessionInfo sessionInfo2 = this.LIZLLL;
            if (sessionInfo2 != null) {
                enterFromForMob = sessionInfo2.getEnterFromForMob();
            } else {
                enterFromForMob = null;
            }
        } else {
            enterFromForMob = "long_click";
        }
        c0lkr.LJI = enterFromForMob;
        if (((Boolean) this.LJII.getValue()).booleanValue()) {
            SessionInfo sessionInfo3 = this.LIZLLL;
            if (sessionInfo3 != null) {
                enterMethodForMob = sessionInfo3.getEnterMethodForMob();
            } else {
                enterMethodForMob = null;
            }
        } else {
            enterMethodForMob = "thread_entrance";
        }
        c0lkr.LJII = enterMethodForMob;
        SessionInfo sessionInfo4 = this.LIZLLL;
        if (sessionInfo4 == null || (conversationId2 = sessionInfo4.getConversationId()) == null) {
            conversationId2 = "";
        }
        String uuid = this.LIZIZ.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        ThreadInfo threadInfo = new ThreadInfo(String.valueOf(this.LIZIZ.getMsgId()), uuid, Long.valueOf(this.LIZIZ.getConversationShortId()), conversationId2, Integer.valueOf(this.LIZIZ.getMsgType()));
        String threadId = this.LIZIZ.getThreadId();
        if (threadId != null) {
            ListLogicApi listLogicApi = (ListLogicApi) this.LJIIIIZZ.getValue();
            if (listLogicApi != null && (messageModel = listLogicApi.getMessageModel()) != null && (c1714820ucH = ((MessageModelImpl) messageModel).LJIIIIZZ) != null && (c20429614q3 = c1714820ucH.LIZJ.get(threadId)) != null) {
                List list = CollectionsKt___CollectionsKt.toList(c20429614q3.h);
                if (c20429614q3.LIZJ()) {
                    listReversed = CollectionsKt___CollectionsKt.reversed(list.subList(0, Math.min(c20429614q3.e, list.size())));
                } else {
                    listReversed = CollectionsKt___CollectionsKt.reversed(list.subList(Math.max(0, list.size() - c20429614q3.e), list.size()));
                }
                if (listReversed != null) {
                    size = listReversed.size();
                }
            }
            threadInfo.setThreadOutDisplayMsgCount(Integer.valueOf(size));
        }
        c0lkr.LJ = threadInfo;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(41);
        if (ImAbNewReportV3Experiment.LIZ()) {
            businessExtra.setNoEvent(Boolean.TRUE);
        }
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context2, c0lkr.LIZ(), null);
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIIL(View btn) {
        boolean z;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        String formatEnterFrom;
        Intrinsics.checkNotNullParameter(btn, "btn");
        C1712300uYD.LIZIZ(LongClickRedPointKey.PUBLISH);
        SessionInfo sessionInfo = this.LIZLLL;
        if (sessionInfo != null && sessionInfo.isFormatChat()) {
            z = true;
        } else {
            z = false;
        }
        String str = "chat";
        if (z) {
            Context context = btn.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RipsScene ripsScene = RipsScene.ChatRoom;
            ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
            if (listLogicApi != null) {
                listLogicApi.handleMsgSelected(true, this.LIZIZ);
            }
            SessionInfo sessionInfo2 = this.LIZLLL;
            if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null && (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) != null && (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) != null) {
                str = formatEnterFrom;
            }
            new C1711390uWk(sessionInfo2, "click", str, "page_tool_bar").report();
            Context context2 = btn.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context2, ChatRoomStateServiceLogic.class, ripsScene);
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.MULTI_CHOOSE, "msg_publish", "long_click_panel");
                return;
            }
            return;
        }
        SessionInfo sessionInfo3 = this.LIZLLL;
        if (sessionInfo3 != null && sessionInfo3.isSingleChat()) {
            if (C1719990ukc.LIZIZ.LJIIIZ(this.LIZIZ, this.LIZLLL)) {
                Context context3 = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                RipsScene ripsScene2 = RipsScene.ChatRoom;
                ListLogicApi listLogicApi2 = (ListLogicApi) RipsDslKt.getRipsService(context3, ListLogicApi.class, ripsScene2);
                if (listLogicApi2 != null) {
                    listLogicApi2.handleMsgSelected(true, this.LIZIZ);
                }
                Context context4 = btn.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                ChatRoomStateServiceLogic chatRoomStateServiceLogic2 = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context4, ChatRoomStateServiceLogic.class, ripsScene2);
                if (chatRoomStateServiceLogic2 != null) {
                    chatRoomStateServiceLogic2.LJIIZILJ(ChatRoomState.MULTI_CHOOSE, "msg_publish", "long_click_panel");
                    return;
                }
                return;
            }
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "single checkEnterPublish, msg publish not enable");
            return;
        }
        if (this.LIZIZ.getCreatedAt() < IMMsgPublishConfigSetting.LIZ()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context5 = btn.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context5, IMMsgPublishConfigSetting.LIZIZ(), null, null, 0, false, null, false, 252, null);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkEnterPublish, msg date filter, msgId = ");
            sb.append(this.LIZIZ.getMsgId());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        C1838840xqJ.LIZIZ.LJI().jg();
        GroupMsgPublishServiceImpl groupMsgPublishServiceImpl = GroupMsgPublishServiceImpl.LIZ;
        Context context6 = btn.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        String conversationId = this.LIZIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        SessionInfo sessionInfo4 = this.LIZLLL;
        if (sessionInfo4 != null && sessionInfo4.getLoadingByHalfScreen()) {
            str = "chat_half";
        }
        groupMsgPublishServiceImpl.LIZ(new C1831010xdg(context6, btn, conversationId, str, "", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_from", "long_press_multi_publish"))), new ALambdaS486S0200000_13(btn, this, 70));
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x018e  */
    @Override // X.InterfaceC1709710uU2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r19) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler.LIZJ(android.view.View):void");
    }

    @Override // X.InterfaceC1709710uU2
    public final void LJIILLIIL(final View v) {
        String conversationId;
        boolean z;
        String conversationId2;
        String str;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(v, "v");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.LIZLLL;
        String conversationId3 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        SessionInfo sessionInfo2 = this.LIZLLL;
        if (sessionInfo2 != null && sessionInfo2.isGroupChat() && (conversationLJII == null || !conversationLJII.isMember())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1745020vOz.LJIIIIZZ(v.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c45), 0, 12);
            return;
        }
        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
        SessionInfo sessionInfo3 = this.LIZLLL;
        if (sessionInfo3 != null) {
            conversationId2 = sessionInfo3.getConversationId();
        } else {
            conversationId2 = null;
        }
        Conversation conversationLJII2 = c20433414qfLIZ2.LJII(conversationId2);
        SessionInfo sessionInfo4 = this.LIZLLL;
        if (sessionInfo4 != null && sessionInfo4.isGroupChat() && (conversationLJII2 == null || conversationLJII2.isDissolved())) {
            C1745020vOz.LJIIIIZZ(v.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114133), 0, 12);
            return;
        }
        C20433414qf c20433414qfLIZ3 = C1723450uqC.LIZ();
        SessionInfo sessionInfo5 = this.LIZLLL;
        if (sessionInfo5 != null) {
            conversationId3 = sessionInfo5.getConversationId();
        }
        Conversation conversationLJII3 = c20433414qfLIZ3.LJII(conversationId3);
        SessionInfo sessionInfo6 = this.LIZLLL;
        if (sessionInfo6 != null && sessionInfo6.isGroupChat() && C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII3)) {
            C1745020vOz.LJIIIIZZ(v.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f11410a), 0, 12);
            return;
        }
        if (this.LJFF == null) {
            PopupWindow popupWindowLIZJ = Options.LIZJ(R.layout.__res_0x7f0d1792, v.getContext());
            Intrinsics.checkNotNullExpressionValue(popupWindowLIZJ, "obtainPopWindow(...)");
            this.LJFF = new C1715430udG(popupWindowLIZJ);
        }
        C1715430udG c1715430udG = this.LJFF;
        if (c1715430udG != null) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114728);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1715430udG.LIZJ.setText(string);
        }
        if (IMLongPressPanelAnimOpt.LIZ()) {
            Activity topActivity = PlatformAbility.LIZIZ.getApplication().getTopActivity();
            if (topActivity != null && (window = topActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                C1715430udG c1715430udG2 = this.LJFF;
                if (c1715430udG2 != null) {
                    c1715430udG2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                }
            } else {
                IMLog2.LIZJ(IMModuleTag.HADES, "click recall loading show failed due to parent is null");
            }
        } else {
            C1715430udG c1715430udG3 = this.LJFF;
            if (c1715430udG3 != null) {
                c1715430udG3.LIZIZ(v);
            }
        }
        final long jLJ = C1754620veT.LJ(this.LIZIZ.getConversationId());
        C1745320vPT.LIZ().LJIIIZ(this.LIZIZ, new IRequestListener<Message>() { // from class: X.0upH
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                Message message2 = message;
                C1715430udG c1715430udG4 = this.a.LJFF;
                if (c1715430udG4 != null) {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1715430udG4.LIZ(context);
                }
                if (message2 != null) {
                    C0K4T.LIZ.put(Long.valueOf(message2.getMsgId()), String.valueOf(System.currentTimeMillis()));
                }
                C0MLN c0mln = this.a.LJ;
                if (c0mln != null) {
                    c0mln.refresh();
                }
                if (message2 != null && message2.getMsgType() == 137) {
                    new RemoveCloseFriendRequestUtil(String.valueOf(jLJ)).LIZ();
                }
                PlatformAbility.LIZIZ.getProfile().LJJIIZI();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1715430udG c1715430udG4 = this.a.LJFF;
                if (c1715430udG4 != null) {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1715430udG4.LIZ(context);
                }
                DefaultLongClickHandler defaultLongClickHandler = this.a;
                if (defaultLongClickHandler.LJI == null) {
                    defaultLongClickHandler.LJI = new PopupToast(v.getContext(), -2, -2, 17);
                }
                String string2 = error.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                IMLog.i("IMLongClickListenerNew", string2);
                if (error.getCode() == 17 && !TextUtils.isEmpty(error.getStatusMsg())) {
                    if (IMExperienceOpt.LIZ(7)) {
                        C1745020vOz.LJIIIIZZ(v.getContext(), error.getStatusMsg(), 0, 12);
                        return;
                    }
                    PopupToast popupToast = this.a.LJI;
                    if (popupToast == null) {
                        return;
                    }
                    popupToast.showToast(error.getStatusMsg(), 17);
                    return;
                }
                if (IMExperienceOpt.LIZ(7)) {
                    C1745020vOz.LJIIIIZZ(v.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114727), 0, 12);
                    return;
                }
                PopupToast popupToast2 = this.a.LJI;
                if (popupToast2 == null) {
                    return;
                }
                popupToast2.showToast(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114727), 17);
            }
        });
        EventBusWrapper.post(new C1703280uJf(this.LIZIZ, this.LIZLLL));
        String strValueOf = String.valueOf(jLJ);
        Message message = this.LIZIZ;
        BaseContent baseContent = this.LIZJ;
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("to_user_id", strValueOf);
        map.put("message_id", String.valueOf(message.getMsgId()));
        if (message.getLocalExt().get("message_enter_method") != null) {
            map.put("message_enter_method", message.getLocalExt().get("message_enter_method"));
        }
        if (message.getLocalExt().get("message_enter_from") != null) {
            map.put("message_enter_from", message.getLocalExt().get("message_enter_from"));
        }
        if (message.getLocalExt().get("message_click_btn") != null) {
            map.put("message_click_btn", message.getLocalExt().get("message_click_btn"));
        }
        int msgType = message.getMsgType();
        if (msgType != 111 && msgType != 116) {
            if (msgType == 5) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if ((baseContentLIZ instanceof EmojiContent) && TextUtils.equals(((EmojiContent) baseContentLIZ).emojiFrom, "similar_reply")) {
                    map.put("enter_method", "click_emoji_reply_panel");
                }
            } else if (msgType == 118 && baseContent != null) {
                map.put("awetype", String.valueOf(baseContent.getType()));
            }
        } else {
            BaseContent baseContent2 = (BaseContent) GsonUtil.LJII(StoryPictureContent.class, message.getContent());
            if (baseContent2 != null) {
                map.put("awetype", String.valueOf(baseContent2.getType()));
            }
        }
        String strLJI = C1724700usD.LJI(baseContent);
        if (!strLJI.isEmpty()) {
            map.put("moment_enter_from", strLJI);
        }
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            String conversationId4 = message.getConversationId();
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            int iLIZIZ = C397250Fb6.LIZIZ(conversationId4, strLIZ);
            if (iLIZIZ == GroupRole.OWNER.getValue()) {
                str = "group_owner";
            } else if (iLIZIZ == GroupRole.MANAGER.getValue()) {
                str = "group_manager";
            } else if (iLIZIZ == GroupRole.ORDINARY.getValue()) {
                str = "group_member";
            }
            map.put("chat_authority", str);
        }
        C1711950uXe.LIZIZ(message.getConversationId(), map);
        C1724700usD.LIZ(map, message, baseContent);
        if (MessageCellInteractionTrack.LIZ()) {
            try {
                map.put("conversation_id", message.getConversationId());
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LJ = "recall_message";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = strValueOf;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                if (iMUserLJJ != null) {
                    map.put("social_relation_sub_type", String.valueOf(iMUserLJJ.getSocialRelationSubType()));
                }
                C1734980v8n c1734980v8n = (C1734980v8n) GsonUtil.LIZ(message.getExt().get("a:light_interaction"), C1734980v8n.class);
                if (c1734980v8n != null) {
                    map.put("lite_interaction_name", c1734980v8n.LIZ());
                }
                String str2 = message.getExt().get("a:enter_method");
                if (!TextUtils.isEmpty(str2)) {
                    map.put("message_enter_method", str2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.cha20", "logRecallMessage", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C1866710yZG.LJFF("recall_message", map);
    }

    @Override // X.InterfaceC1709710uU2
    public final void LIZIZ(View v, Message message) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(message, "message");
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && (activityLJ instanceof FragmentActivity)) {
            if (message.getMsgType() != 27 && message.getMsgType() != 91 && message.getMsgType() != 5 && message.getMsgType() != 111) {
                C1754270vdu.LJFF().LJIILJJIL((FragmentActivity) activityLJ, this.LIZIZ);
                return;
            }
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(0, this.LIZ.getString(R.string.__res_0x7f114486), false, new ALambdaS559S0200000_34(activityLJ, this, 43));
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(0, this.LIZ.getString(R.string.__res_0x7f114487), false, new ALambdaS559S0200000_34(activityLJ, message, 44));
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZLLL(activityLJ);
        }
    }

    public DefaultLongClickHandler(Context context, Message currentMsg, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        this.LIZ = context;
        this.LIZIZ = currentMsg;
        this.LIZJ = baseContent;
        this.LIZLLL = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
        this.LJ = (C0MLN) InjectionViewModelKt.LIZIZ(context, "long_click_data_provider");
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(391));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 506));
    }
}
