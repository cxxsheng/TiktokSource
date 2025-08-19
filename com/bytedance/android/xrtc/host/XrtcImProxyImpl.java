package com.bytedance.android.xrtc.host;

import X.AbstractC2246591Cpi;
import X.C0LKR;
import X.C0MOW;
import X.C0MPA;
import X.C1723450uqC;
import X.C1724860usT;
import X.C1730040v0p;
import X.C1730050v0q;
import X.C1736590vBO;
import X.C1736600vBP;
import X.C1748700vUv;
import X.C1754620veT;
import X.C1757200vid;
import X.C1813210xAy;
import X.C1816760xGh;
import X.C1817810xIO;
import X.C1820140xM9;
import X.C1821260xNx;
import X.C1824700xTV;
import X.C1837620xoL;
import X.C1837670xoQ;
import X.C1838840xqJ;
import X.C1849500y7V;
import X.C1854550yFe;
import X.C1865470yXG;
import X.C20437114rG;
import X.C20437514rK;
import X.C20956082t;
import X.C452930Hii;
import X.C555440Ljf;
import X.InterfaceC1736700vBZ;
import X.InterfaceC1745520vPn;
import X.InterfaceC1754890veu;
import X.InterfaceC1817040xH9;
import X.InterfaceC1820380xMX;
import X.InterfaceC1831410xeK;
import X.InterfaceC1837660xoP;
import X.InterfaceC1849040y6l;
import X.InterfaceC1854380yFN;
import X.InterfaceC557060LmH;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrEmojiContent;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.ISimpleMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IIMXRtcService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMessageService;
import com.ss.android.ugc.aweme.im.service.sub.xrtc.XrInteractiveProviderImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class XrtcImProxyImpl implements InterfaceC1817040xH9 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((XrtcImProxyImpl$imService$2) new Function0<IIMService>() { // from class: com.bytedance.android.xrtc.host.XrtcImProxyImpl$imService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IIMService invoke() {
            return (IIMService) C1837670xoQ.LIZ(IIMService.class);
        }
    });
    public C1865470yXG LIZIZ;

    @Override // X.InterfaceC1817040xH9
    public final boolean LJJI() {
        return UserActiveStatusManager.LJIJJ();
    }

    @Override // X.InterfaceC1817040xH9
    public final String LIZ() {
        return LJJJI().getConversationService().LIZ();
    }

    @Override // X.InterfaceC1817040xH9
    public final boolean LJ() {
        LJJJI().getConversationService().LJ();
        return false;
    }

    @Override // X.InterfaceC1817040xH9
    public final long LJIILIIL() {
        return ((IIMXRtcService) C1837670xoQ.LIZ(IIMXRtcService.class)).LIZ();
    }

    public final boolean LJJJ() {
        return LJJJI().getExperimentService().LIZJ();
    }

    public final IIMService LJJJI() {
        return (IIMService) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1817040xH9
    public final boolean isPersonalRecommendOn() {
        return ((IComplianceBusinessService) C1837670xoQ.LIZ(IComplianceBusinessService.class)).isPersonalRecommendOn();
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIIZILJ() {
        IMProxy.get().getInnerPushService().LIZJ(!IMProxy.get().getInnerPushService().LIZIZ());
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIIJ() {
        C1736590vBO c1736590vBO;
        InterfaceC1736700vBZ interfaceC1736700vBZLJIILIIL = LJJJI().getEmojiService().LJIILIIL();
        if (interfaceC1736700vBZLJIILIIL != null) {
            XrInteractiveProviderImpl xrInteractiveProviderImpl = (XrInteractiveProviderImpl) interfaceC1736700vBZLJIILIIL;
            C1736600vBP c1736600vBP = xrInteractiveProviderImpl.LIZ;
            if (c1736600vBP != null && (c1736590vBO = c1736600vBP.b) != null) {
                c1736590vBO.LIZJ(true);
            }
            xrInteractiveProviderImpl.LIZ = null;
        }
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIII(String str) {
        SecUidOfIMUserManager.LJFF(str);
    }

    @Override // X.InterfaceC1817040xH9
    public final Pair<Boolean, String> LJI(long j) {
        return UserActiveStatusManager.LJJIFFI(j);
    }

    @Override // X.InterfaceC1817040xH9
    public final DialogFragment LIZIZ(Activity activity) {
        return LJJJI().getConversationService().LIZIZ(activity);
    }

    @Override // X.InterfaceC1817040xH9
    public final int LIZJ(String birthday) {
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        return C452930Hii.LIZ(birthday);
    }

    @Override // X.InterfaceC1817040xH9
    public final Long LJJII(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        return UserActiveStatusManager.LJIIJ(secUid);
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIL(final C1816760xGh observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1865470yXG c1865470yXG = this.LIZIZ;
        if (c1865470yXG != null) {
            c1865470yXG.b.i2(new ISimpleMessageObserver() { // from class: X.0xol
                @Override // com.bytedance.im.core.model.ISimpleMessageObserver
                public final void onAddMessage(int i, Message message) {
                }

                @Override // com.bytedance.im.core.model.ISimpleMessageObserver
                public final void onSendMessageAsyncResp(Message message, boolean z) {
                }

                @Override // com.bytedance.im.core.model.ISimpleMessageObserver
                public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onGetMessage list = ");
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", msgSource = ");
                    sb.append(i);
                    sb.append(", extra = ");
                    sb.append(receiveMsgExtra);
                    StringBuilderCache.release(sb);
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        XrtcImProxyImpl xrtcImProxyImpl = this;
                        for (Message message : list) {
                            xrtcImProxyImpl.getClass();
                            C1821260xNx c1821260xNxLJJIZ = XrtcImProxyImpl.LJJIZ(message);
                            if (c1821260xNxLJJIZ != null) {
                                arrayList.add(c1821260xNxLJJIZ);
                            }
                        }
                    }
                    observer.LIZ(arrayList);
                }

                @Override // com.bytedance.im.core.model.ISimpleMessageObserver
                public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                    Map<String, String> localExt;
                    Activity currentActivity;
                    CheckMsg.MessageContent msgContent;
                    if (message != null && (localExt = message.getLocalExt()) != null && !localExt.isEmpty()) {
                        int msgStatus = message.getMsgStatus();
                        if (localExt.containsKey("s:send_response_check_msg") && msgStatus == 3) {
                            String tips = null;
                            try {
                                CheckMsg checkMsg = (CheckMsg) C20437514rK.LIZ(CheckMsg.class, localExt.get("s:send_response_check_msg"));
                                if (checkMsg != null) {
                                    CheckMsg.StatusMessage statusMsg = checkMsg.getStatusMsg();
                                    if (statusMsg != null && (msgContent = statusMsg.getMsgContent()) != null) {
                                        tips = msgContent.getTips();
                                    }
                                    if (C1748690vUu.LIZ(tips) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                                        UIUtils.displayToast(currentActivity, tips);
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.xrt.hos.XrtcImProxyImpl$register$1", "osenme", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.catchException(e);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1817040xH9
    public final String LJJ(long j) {
        return IMProxy.get().getGroupService().LJIJJ(String.valueOf(j));
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIJIL(String str) {
        C1748700vUv.LIZ.LIZJ(str, null, "chat_room", "click_button");
        new C1854550yFe().LJIILIIL(str, "chat_room", "click_button");
    }

    @Override // X.InterfaceC1817040xH9
    public final int LJJIJLIJ(C1821260xNx messageModel) {
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        int i = messageModel.LJ;
        if (i == XrChatMsgType.TEXT.getValue()) {
            return 7;
        }
        if (i == XrChatMsgType.INTERACTIVE_EMOJI.getValue()) {
            return 5;
        }
        return -1;
    }

    @Override // X.InterfaceC1817040xH9
    public final String getUidFromConversationId(String str) {
        long jLJ = C1754620veT.LJ(str);
        if (jLJ == -1) {
            return null;
        }
        return String.valueOf(jLJ);
    }

    @Override // X.InterfaceC1817040xH9
    public final Map LJIIIZ(List secUidList) {
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        List<IMUser> listLJIIL = IMProxy.get().getContactService().LJIIL("missCall", secUidList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listLJIIL != null) {
            for (IMUser iMUser : listLJIIL) {
                String secUid = iMUser.getSecUid();
                if (secUid != null) {
                    linkedHashMap.put(secUid, C1849500y7V.LIZ(iMUser));
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$3] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0xXT, X.1Cpi] */
    @Override // X.InterfaceC1817040xH9
    public final void LJIIJ(final C1820140xM9 content) {
        IExternalInnerPushService innerPushService;
        Intrinsics.checkNotNullParameter(content, "content");
        final String str = content.LIZ.a;
        final ?? r1 = new AbstractC2246591Cpi(content, str) { // from class: X.0xXT
            public final long i;
            public final View j;
            public final int k;
            public final boolean l;

            /* renamed from: m, reason: collision with root package name */
            public final boolean f3790m;
            public final boolean n;
            public final /* synthetic */ InterfaceC1827170xXU o;

            @Override // X.AbstractC2246591Cpi
            public final View LIZIZ() {
                return this.j;
            }

            @Override // X.AbstractC2246591Cpi
            public final long LIZJ() {
                return this.i;
            }

            @Override // X.AbstractC2246591Cpi
            public final boolean LJ() {
                return this.f3790m;
            }

            @Override // X.AbstractC2246591Cpi
            public final boolean LJFF() {
                return this.l;
            }

            @Override // X.AbstractC2246591Cpi
            public final int LJI() {
                return this.k;
            }

            @Override // X.AbstractC2246591Cpi
            public final boolean LJII() {
                return this.n;
            }

            @Override // X.AbstractC2246591Cpi
            public final void LJIIIIZZ() {
                this.o.onBind();
            }

            @Override // X.AbstractC2246591Cpi
            public final void LJIIJ() {
                this.b = true;
                this.o.onShow();
            }

            @Override // X.AbstractC2246591Cpi
            public final void LJIIIZ() {
                super.LJIIIZ();
                this.o.onDismiss();
                if (C01G3.LIZ(7)) {
                    NotificationManager.LIZLLL = null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str);
                this.o = content;
                this.i = content.LIZIZ();
                this.j = content.LIZ();
                this.k = content.LIZJ();
                content.LJ();
                this.l = false;
                content.LIZLLL();
                this.f3790m = false;
                this.n = content.LJFF();
            }
        };
        content.LJI(new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("implDismissBlock, dismiss it = ");
                sb.append(zBooleanValue);
                xrALogGlobal.LJFF("XrtcImProxyImpl", StringBuilderCache.release(sb), true);
                LIZ(zBooleanValue);
                return Unit.INSTANCE;
            }
        });
        content.LJII(new Function0<Boolean>() { // from class: com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(r1.b);
            }
        });
        content.LJIIIIZZ(new Function0<Boolean>() { // from class: com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(r1.c);
            }
        });
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (innerPushService = iIMService.getInnerPushService()) != 0) {
            innerPushService.LJJIJIL(r1);
        }
        NotificationManager.LIZLLL = new DialogInterface.OnDismissListener() { // from class: X.0xXV
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
                if (content.isShowing() && (iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) != null) {
                    iXrtcSdkInquireServiceLIZLLL.LJJIJIIJIL();
                }
            }
        };
    }

    public static C1821260xNx LJJIZ(Message message) {
        int value;
        Object objFromJson;
        Object obj = null;
        if (message == null) {
            return null;
        }
        int msgType = message.getMsgType();
        if (msgType != 5) {
            if (msgType != 7) {
                value = XrChatMsgType.UNKNOWN.getValue();
            } else {
                value = XrChatMsgType.TEXT.getValue();
            }
        } else {
            value = XrChatMsgType.INTERACTIVE_EMOJI.getValue();
        }
        if (value == XrChatMsgType.TEXT.getValue()) {
            objFromJson = GsonProtectorUtils.fromJson(new Gson(), message.getContent(), (Class<Object>) XrTextContent.class);
            if (objFromJson == null) {
                return null;
            }
        } else {
            if (value == XrChatMsgType.INTERACTIVE_EMOJI.getValue()) {
                objFromJson = GsonProtectorUtils.fromJson(new Gson(), message.getContent(), (Class<Object>) XrEmojiContent.class);
                if (objFromJson == null) {
                    return null;
                }
            }
            long sender = message.getSender();
            String secSender = message.getSecSender();
            long msgId = message.getMsgId();
            return new C1821260xNx(Long.valueOf(sender), secSender, message.getUuid(), msgId, value, obj, message.getConversationId(), 448);
        }
        obj = objFromJson;
        long sender2 = message.getSender();
        String secSender2 = message.getSecSender();
        long msgId2 = message.getMsgId();
        return new C1821260xNx(Long.valueOf(sender2), secSender2, message.getUuid(), msgId2, value, obj, message.getConversationId(), 448);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    @Override // X.InterfaceC1817040xH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIL(X.C1821260xNx r7) {
        /*
            r6 = this;
            java.lang.String r0 = "messageModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            int r1 = r7.LJ
            com.bytedance.android.xrsdk.api.model.XrChatMsgType r0 = com.bytedance.android.xrsdk.api.model.XrChatMsgType.TEXT
            int r0 = r0.getValue()
            if (r1 != r0) goto L33
            java.lang.Object r1 = r7.LJFF
            boolean r0 = r1 instanceof com.bytedance.android.xrsdk.api.model.XrTextContent
            if (r0 == 0) goto L33
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.xrsdk.api.model.XrTextContent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.xrsdk.api.model.XrTextContent r1 = (com.bytedance.android.xrsdk.api.model.XrTextContent) r1
            java.lang.String r1 = r1.getText()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r3 = com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent.obtain(r1)
        L2e:
            java.lang.String r0 = X.C20437514rK.LIZIZ(r3)
            return r0
        L33:
            int r1 = r7.LJ
            com.bytedance.android.xrsdk.api.model.XrChatMsgType r0 = com.bytedance.android.xrsdk.api.model.XrChatMsgType.INTERACTIVE_EMOJI
            int r0 = r0.getValue()
            if (r1 != r0) goto L6a
            java.lang.Object r1 = r7.LJFF
            boolean r0 = r1 instanceof com.bytedance.android.xrsdk.api.model.XrEmojiContent
            if (r0 == 0) goto L6a
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.xrsdk.api.model.XrEmojiContent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.xrsdk.api.model.XrEmojiContent r1 = (com.bytedance.android.xrsdk.api.model.XrEmojiContent) r1
            java.lang.Object r4 = r1.getEmoji()
            if (r4 == 0) goto L6a
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.emoji.model.Emoji
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.emoji.model.Emoji r4 = (com.ss.android.ugc.aweme.emoji.model.Emoji) r4
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r3 = com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent.obtain(r4)
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService r2 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZIZ
            java.lang.String r1 = r7.LJIIIZ
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.getClass()
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LJIIJ(r4, r1, r5, r0)
            goto L2e
        L6a:
            r3 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xrtc.host.XrtcImProxyImpl.LJIIL(X.0xNx):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.xrtc.host.XrtcImProxyImpl$checkInNotBotherbMode$1] */
    @Override // X.InterfaceC1817040xH9
    public final void LJFF(String conversationId, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJJI().getConversationService().LJJIIJ(conversationId, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xrtc.host.XrtcImProxyImpl$checkInNotBotherbMode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                callback.invoke(Boolean.valueOf(bool.booleanValue()));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIILLIIL(AvatarImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
        c555440Ljf.LIZ("cause_XrtcImProxyImpl");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = str;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // X.InterfaceC1817040xH9
    public final Boolean LJJIFFI(Emoji emoji, String str) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        InterfaceC1736700vBZ interfaceC1736700vBZLJIILIIL = LJJJI().getEmojiService().LJIILIIL();
        if (interfaceC1736700vBZLJIILIIL != null) {
            return ((XrInteractiveProviderImpl) interfaceC1736700vBZLJIILIIL).LIZ(emoji, str);
        }
        return null;
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIJIIJI(String conversationId, final Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1723450uqC.LIZ().LJIIIIZZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0KJX
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                callback.invoke(null);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Map<String, String> ext;
                String str;
                Conversation conversation2 = conversation;
                Long longOrNull = null;
                if (conversation2 != null) {
                    C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                    if (c1838840xqJ.LIZJ().LJIIIZ(conversation2) && !c1838840xqJ.LIZJ().LJIIJ(conversation2)) {
                        ConversationCoreInfo coreInfo = conversation2.getCoreInfo();
                        if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:voip_room_id")) != null) {
                            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                        }
                        callback.invoke(longOrNull);
                        return;
                    }
                }
                callback.invoke(null);
            }
        });
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIJL(long j, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1730050v0q.LIZ().getClass();
        C1730040v0p.LIZ.getClass();
        this.LIZIZ = new C1865470yXG(conversationId, j);
    }

    public final void LJJJIL(String decisionConf, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(decisionConf, "decisionConf");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJJI().getSecurityService().LJI(decisionConf, callback);
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJII(LifecycleOwner lifecycleOwner, ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        InterfaceC1736700vBZ interfaceC1736700vBZLJIILIIL = LJJJI().getEmojiService().LJIILIIL();
        if (interfaceC1736700vBZLJIILIIL != null) {
            XrInteractiveProviderImpl xrInteractiveProviderImpl = (XrInteractiveProviderImpl) interfaceC1736700vBZLJIILIIL;
            if (xrInteractiveProviderImpl.LIZ == null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d18dd);
                xrInteractiveProviderImpl.LIZ = new C1736600vBP(lifecycleOwner, new C1736590vBO(lifecycleOwner, viewStub));
            }
        }
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIILL(List secUidList, final C1757200vid callback) {
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = secUidList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(C1724860usT.LIZIZ((String) it.next()));
        }
        UserActiveStatusManager.LJII(UserActiveFetchScene.VOIP, linkedHashSet, new InterfaceC1854380yFN() { // from class: X.0voN
            @Override // X.InterfaceC1854380yFN
            public final void ML(Throwable th) {
                callback.onError(th);
            }

            @Override // X.InterfaceC1854380yFN
            public final void bF(C1733480v6N fetchedResult) {
                Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                callback.onResult(fetchedResult.LIZ);
            }
        }, false);
    }

    @Override // X.InterfaceC1817040xH9
    public final void LIZLLL(long j, String str, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1723450uqC.LIZ().LJIIJJI(j, new IRequestListener<Conversation>() { // from class: X.0K4p
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                callback.invoke(Boolean.FALSE);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.bytedance.im.core.model.Conversation r4) {
                /*
                    r3 = this;
                    com.bytedance.im.core.model.Conversation r4 = (com.bytedance.im.core.model.Conversation) r4
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r2 = r1
                    if (r4 == 0) goto L25
                    X.0xqJ r1 = X.C1838840xqJ.LIZIZ
                    X.0y6W r0 = r1.LIZJ()
                    boolean r0 = r0.LJIIIZ(r4)
                    if (r0 == 0) goto L25
                    X.0y6W r0 = r1.LIZJ()
                    boolean r0 = r0.LJIIJ(r4)
                    if (r0 != 0) goto L25
                    r0 = 1
                L1d:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r2.invoke(r0)
                    return
                L25:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C515800K4p.onSuccess(java.lang.Object):void");
            }
        }, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0xoO] */
    @Override // X.InterfaceC1817040xH9
    public final void LJIJJLI(String str, String secUid, final InterfaceC1837660xoP<C1824700xTV> callback) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IExternalContactService contactService = IMProxy.get().getContactService();
        if (contactService != 0) {
            contactService.LJJJI(str, secUid, new InterfaceC1754890veu() { // from class: X.0xoO
                @Override // X.InterfaceC1754890veu
                public final void LIZ(IMUser iMUser) {
                    callback.onResult(C1849500y7V.LIZ(iMUser));
                }
            });
        }
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIIJZLJL(String uid, String secUid, final C1813210xAy callback) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMProxy.get().getXrtcService().LIZIZ(uid, secUid, new InterfaceC1849040y6l() { // from class: X.0zue
            @Override // X.InterfaceC1849040y6l
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onError(throwable);
            }

            @Override // X.InterfaceC1849040y6l
            public final void LIZIZ(User user) {
                C1814670xDK c1814670xDK;
                int i;
                boolean z;
                boolean z2;
                InterfaceC1837660xoP<C1814670xDK> interfaceC1837660xoP = callback;
                if (user != null) {
                    String uid2 = user.getUid();
                    String secUid2 = user.getSecUid();
                    C20956082t c20956082tLIZIZ = C1849500y7V.LIZIZ(C1849500y7V.LIZLLL(user));
                    String nickname = user.getNickname();
                    String strLIZIZ = UserNameUtils.LIZIZ(user, "");
                    String signature = user.getSignature();
                    int gender = user.getGender();
                    int showGenderStrategy = user.getShowGenderStrategy();
                    String birthday = user.getBirthday();
                    int birthdayHideLevel = user.getBirthdayHideLevel();
                    String str = user.schoolName;
                    boolean zIsHideCity = user.isHideCity();
                    String country = user.getCountry();
                    String province = user.getProvince();
                    String cityName = user.getCityName();
                    String district = user.getDistrict();
                    user.getSchoolInfoShowRange();
                    String strLJFF = C19294910Tw.LJFF(user);
                    if (user.getFollowStatus() == 2) {
                        i = 3;
                    } else if (user.getFollowerStatus() == 1) {
                        i = 2;
                    } else if (user.getFollowStatus() == 0) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    user.getFollowerStatus();
                    user.getVerifyInfo();
                    boolean z3 = !TextUtils.isEmpty(user.getEnterpriseVerifyReason());
                    if (TextUtils.isEmpty(user.getEnterpriseVerifyReason()) && user.getVerificationType() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (TextUtils.isEmpty(user.getCustomVerify()) && TextUtils.isEmpty(user.getWeiboVerify())) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c1814670xDK = new C1814670xDK(uid2, secUid2, c20956082tLIZIZ, nickname, strLIZIZ, signature, gender, showGenderStrategy, birthday, strLJFF, birthdayHideLevel, str, zIsHideCity, country, province, cityName, district, i, z2, z, z3, user.getTotalFavorited(), user.getFollowerCount(), user.getFollowingCount(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), user.getAccountCertInfoStruct());
                } else {
                    c1814670xDK = null;
                }
                interfaceC1837660xoP.onResult(c1814670xDK);
            }
        });
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIJ(String str, String secUid, final C1817810xIO callback) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMProxy.get().getXrtcService().LIZIZ(str, secUid, new InterfaceC1849040y6l() { // from class: X.0xoM
            @Override // X.InterfaceC1849040y6l
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onError(throwable);
            }

            @Override // X.InterfaceC1849040y6l
            public final void LIZIZ(User user) {
                callback.onResult(C1849500y7V.LIZJ(user));
            }
        });
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIILJJIL(XrAvCallActivity context, String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && !Intrinsics.areEqual(str, "")) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII == null) {
                callback.invoke(Boolean.TRUE);
                return;
            }
            if (!conversationLJII.isMember()) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f11488a).show();
                callback.invoke(Boolean.FALSE);
                return;
            } else if (conversationLJII.isDissolved()) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f114133).show();
                callback.invoke(Boolean.FALSE);
                return;
            } else if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f1140b1).show();
                callback.invoke(Boolean.FALSE);
                return;
            } else {
                callback.invoke(Boolean.TRUE);
                return;
            }
        }
        callback.invoke(Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent] */
    @Override // X.InterfaceC1817040xH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(X.C1821260xNx r12, java.lang.String r13, final X.C1817600xI3 r14) {
        /*
            r11 = this;
            java.lang.String r0 = "messageModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            int r1 = r12.LJ
            com.bytedance.android.xrsdk.api.model.XrChatMsgType r0 = com.bytedance.android.xrsdk.api.model.XrChatMsgType.TEXT
            int r0 = r0.getValue()
            if (r1 != r0) goto L43
            java.lang.Object r1 = r12.LJFF
            boolean r0 = r1 instanceof com.bytedance.android.xrsdk.api.model.XrTextContent
            if (r0 == 0) goto L43
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.xrsdk.api.model.XrTextContent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.xrsdk.api.model.XrTextContent r1 = (com.bytedance.android.xrsdk.api.model.XrTextContent) r1
            java.lang.String r1 = r1.getText()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent.obtain(r1)
            r7.element = r0
        L3a:
            int r6 = r11.LJJIJLIJ(r12)
            T r0 = r7.element
            if (r0 != 0) goto L77
            return
        L43:
            int r1 = r12.LJ
            com.bytedance.android.xrsdk.api.model.XrChatMsgType r0 = com.bytedance.android.xrsdk.api.model.XrChatMsgType.INTERACTIVE_EMOJI
            int r0 = r0.getValue()
            if (r1 != r0) goto L3a
            java.lang.Object r1 = r12.LJFF
            boolean r0 = r1 instanceof com.bytedance.android.xrsdk.api.model.XrEmojiContent
            if (r0 == 0) goto L3a
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.xrsdk.api.model.XrEmojiContent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.xrsdk.api.model.XrEmojiContent r1 = (com.bytedance.android.xrsdk.api.model.XrEmojiContent) r1
            java.lang.Object r2 = r1.getEmoji()
            if (r2 == 0) goto L3a
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.emoji.model.Emoji
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.emoji.model.Emoji r2 = (com.ss.android.ugc.aweme.emoji.model.Emoji) r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent.obtain(r2)
            r7.element = r0
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService r1 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZIZ
            java.lang.String r0 = r12.LJIIIZ
            r1.getClass()
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LJIIJ(r2, r0, r8, r9)
            goto L3a
        L77:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            java.lang.String r0 = r12.LJIIIZ
            r5.element = r0
            if (r0 != 0) goto Lb2
            if (r13 != 0) goto L85
            return
        L85:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Long r1 = kotlin.text.StringsKt.toLongOrNull(r0)
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r13)
            if (r1 != 0) goto L9b
            return
        L9b:
            if (r0 != 0) goto L9e
            return
        L9e:
            com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService r4 = com.bytedance.android.xrtc.proxy.XrtcSdkProxy.LIZLLL()
            if (r4 == 0) goto Lb7
            long r2 = r0.longValue()
            long r0 = r1.longValue()
            java.lang.String r0 = r4.LJJIL(r2, r0)
        Lb0:
            r5.element = r0
        Lb2:
            T r0 = r5.element
            if (r0 != 0) goto Lb9
            return
        Lb7:
            r0 = 0
            goto Lb0
        Lb9:
            r10 = r14
            if (r13 == 0) goto Ld7
            X.14qf r1 = X.C1723450uqC.LIZ()
            T r0 = r5.element
            java.lang.String r0 = (java.lang.String) r0
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 != 0) goto Ld7
            X.14qf r0 = X.C1723450uqC.LIZ()
            X.0xeJ r4 = new X.0xeJ
            r4.<init>()
            r0.LIZJ(r13, r4)
            return
        Ld7:
            LJJJJ(r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xrtc.host.XrtcImProxyImpl.LJJIIZ(X.0xNx, java.lang.String, X.0xI3):void");
    }

    @Override // X.InterfaceC1817040xH9
    public final String LJIJJ(Context context, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            str = C1754620veT.LIZJ(str2);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isMember()) {
            return str;
        }
        if (z) {
            DmtToast.makeNeutralToast(context, "无法发送消息").show();
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIJ(long j, String conversationId, String str, final Function1 callback) {
        String uri;
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMMember iMMemberLJJ = IMProxy.get().getGroupService().LJJ(j, conversationId);
        if (iMMemberLJJ != null) {
            String strValueOf = String.valueOf(j);
            UrlModel displayAvatar = iMMemberLJJ.getDisplayAvatar();
            if (displayAvatar != null) {
                uri = displayAvatar.getUri();
            } else {
                uri = null;
            }
            UrlModel displayAvatar2 = iMMemberLJJ.getDisplayAvatar();
            if (displayAvatar2 == null || (listEmptyList = displayAvatar2.getUrlList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            callback.invoke(new C1824700xTV(strValueOf, null, new C20956082t(uri, listEmptyList), iMMemberLJJ.getNickName(), iMMemberLJJ.getDisplayName(), 0, 0, 0, null, false, false, false));
            return;
        }
        if (str == null) {
            return;
        }
        LJIJJLI(String.valueOf(j), str, new InterfaceC1837660xoP<C1824700xTV>() { // from class: X.0xAz
            @Override // X.InterfaceC1837660xoP
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC1837660xoP
            public final void onResult(C1824700xTV c1824700xTV) {
                if (c1824700xTV != null) {
                    callback.invoke(c1824700xTV);
                }
            }
        });
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIJI(Context context, Long l, String str, String str2) {
        IExternalConversationService conversationService;
        String strLJIJJ;
        int i;
        if (l != null) {
            l.longValue();
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (conversationService = iIMService.getConversationService()) != null && (strLJIJJ = conversationService.LJIJJ(l.toString())) != null && strLJIJJ.length() != 0) {
                if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                    i = 22;
                } else {
                    i = 21;
                }
                IExternalConversationService conversationService2 = iIMService.getConversationService();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                c0lkr.LIZIZ = l.toString();
                c0lkr.LJI = str2;
                c0lkr.LJII = str;
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setEnterFromEnum(i);
                c0lkr.LJIIIIZZ = businessExtra;
                conversationService2.LJIILL(context, c0lkr.LIZ(), null);
            }
        }
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIL(final Context context, final String str, final String str2, Function1 function1, final boolean z) {
        final String strLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0) {
            strLIZJ = str;
        } else {
            strLIZJ = C1754620veT.LIZJ(str2);
        }
        if (C1723450uqC.LIZ().LJII(strLIZJ) == null) {
            DmtToast.makeNeutralToast(context, "无法发送消息").show();
            return;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.xrtc.host.XrtcImProxyImpl$showIMPage$startChat$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z2;
                ChatRoomEnterType chatRoomEnterType;
                String str3;
                XrtcImProxyImpl xrtcImProxyImpl = this.this$0;
                String conversationId = strLIZJ;
                xrtcImProxyImpl.getClass();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                boolean z3 = false;
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && !this.this$0.LJJJI().getConversationService().LJIILLIIL()) {
                    z3 = true;
                }
                if (z2) {
                    chatRoomEnterType = ChatRoomEnterType.TypeGroup;
                } else {
                    chatRoomEnterType = ChatRoomEnterType.TypeFriend;
                }
                IExternalConversationService conversationService = this.this$0.LJJJI().getConversationService();
                Context context2 = context;
                C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
                c0lkr.LIZLLL = str;
                c0lkr.LIZIZ = str2;
                c0lkr.LJI = "co_play";
                if (z3) {
                    str3 = "co_play_mini_message";
                } else {
                    str3 = "click_input_box";
                }
                c0lkr.LJII = str3;
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setEnterFromEnum(31);
                businessExtra.setNeedHalfScreen(z3);
                businessExtra.setAutoFocus(true);
                c0lkr.LJIIIIZZ = businessExtra;
                conversationService.LJIILL(context2, c0lkr.LIZ(), AFLambdaS365S0000000_12.get$arr$(75));
                return Unit.INSTANCE;
            }
        };
        if (function1 != null) {
            function1.invoke(function0);
        } else {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJIIIIZZ(Context context, int i, String str, String str2, String str3, String str4) {
        ChatRoomEnterType chatRoomEnterType;
        Conversation conversationLJII;
        String str5 = str4;
        if (str != null && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null && conversationLJII.isGroupChat()) {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        }
        IExternalConversationService conversationService = LJJJI().getConversationService();
        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
        c0lkr.LIZLLL = str;
        c0lkr.LIZIZ = str2;
        c0lkr.LJI = str5;
        c0lkr.LJII = str3;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        if (str5 == null) {
            str5 = "";
        }
        businessExtra.setEnterFromForEnterMob(str5);
        businessExtra.setCheckAndJumpToCall(i);
        c0lkr.LJIIIIZZ = businessExtra;
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0xMY] */
    @Override // X.InterfaceC1817040xH9
    public final void LJJIJIIJIL(Context context, String str, String str2, String followStatus, boolean z, String str3, final InterfaceC1820380xMX interfaceC1820380xMX) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        IMProxy.get().getContactService().LJIIZILJ(str, str2, followStatus, z, str3, context, new C0MOW() { // from class: X.0xMY
            @Override // X.C0MOW
            public final void onFollowSuccess(FollowStatus followStatus2) {
                Integer numValueOf;
                InterfaceC1820380xMX<Integer> interfaceC1820380xMX2 = interfaceC1820380xMX;
                if (interfaceC1820380xMX2 != null) {
                    if (followStatus2 != null) {
                        numValueOf = Integer.valueOf(followStatus2.getFollowStatus());
                    } else {
                        numValueOf = null;
                    }
                    interfaceC1820380xMX2.onResult(numValueOf);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0xeL] */
    public static final void LJJJJ(Ref.ObjectRef<String> objectRef, int i, Ref.ObjectRef<Object> objectRef2, Map<String, String> map, Map<String, String> map2, final InterfaceC1831410xeK interfaceC1831410xeK, final XrtcImProxyImpl xrtcImProxyImpl) {
        int conversationType;
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.LIZ.conversationId = objectRef.element;
        builderLIZ.msgType(i);
        builderLIZ.content(C20437514rK.LIZIZ(objectRef2.element));
        final Message messageBuild = builderLIZ.build();
        messageBuild.addExt("a:co_play", ProfileManager.VERSION);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(objectRef.element);
        if (conversationLJII != null) {
            conversationType = conversationLJII.getConversationType();
        } else {
            conversationType = 0;
        }
        messageBuild.setConversationType(conversationType);
        messageBuild.putExt(map);
        messageBuild.putLocalExt(map2);
        if (interfaceC1831410xeK != null) {
            xrtcImProxyImpl.getClass();
            interfaceC1831410xeK.LIZJ(LJJIZ(messageBuild));
        }
        IExternalMessageService messageService = IMProxy.get().getMessageService();
        Intrinsics.checkNotNull(messageBuild);
        messageService.LJIILL(messageBuild, new InterfaceC1745520vPn() { // from class: X.0xeL
            @Override // X.InterfaceC1745520vPn
            public final void onSuccess() {
                InterfaceC1831410xeK interfaceC1831410xeK2 = interfaceC1831410xeK;
                if (interfaceC1831410xeK2 != null) {
                    XrtcImProxyImpl xrtcImProxyImpl2 = xrtcImProxyImpl;
                    Message message = messageBuild;
                    xrtcImProxyImpl2.getClass();
                    interfaceC1831410xeK2.LIZIZ(XrtcImProxyImpl.LJJIZ(message));
                }
            }

            @Override // X.InterfaceC1745520vPn
            public final void onFailure(String str, String str2) {
                InterfaceC1831410xeK interfaceC1831410xeK2 = interfaceC1831410xeK;
                if (interfaceC1831410xeK2 != null) {
                    interfaceC1831410xeK2.LIZ(str, str2);
                }
            }
        });
    }

    @Override // X.InterfaceC1817040xH9
    public final void LJJIIZI(Activity activity, String str, String str2, String clickFrom, String mediaType, boolean z, boolean z2, String str3, Function1 callback, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMProxy.get().getShareService().LJJJJIZL(activity, str, str2, clickFrom, mediaType, z, z2, str3, callback, bundle);
    }

    @Override // X.InterfaceC1817040xH9
    public final Fragment LJIIJJI(Activity activity, String str, String str2, String clickFrom, String mediaType, boolean z, boolean z2, String str3, Function1 callback, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1837620xoL c1837620xoL = new C1837620xoL();
        c1837620xoL.LIZ = activity;
        c1837620xoL.LIZIZ = R.id.l68;
        c1837620xoL.LIZJ = str;
        c1837620xoL.LIZLLL = str2;
        c1837620xoL.LJ = 231;
        c1837620xoL.LJFF = clickFrom;
        c1837620xoL.LJI = mediaType;
        c1837620xoL.LJII = z;
        c1837620xoL.LJIIIZ = z2;
        c1837620xoL.LJIIJ = str3;
        c1837620xoL.LJIIJJI = callback;
        c1837620xoL.LJIIL = bundle;
        return IMProxy.get().getShareService().LJJIII(c1837620xoL);
    }
}
