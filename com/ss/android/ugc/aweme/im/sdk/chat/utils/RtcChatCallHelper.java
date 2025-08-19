package com.ss.android.ugc.aweme.im.sdk.chat.utils;

import X.C1299250jo0;
import X.C1723450uqC;
import X.C1733870v70;
import X.C1754270vdu;
import X.C1754620veT;
import X.C568800MCl;
import X.InterfaceC1722510uog;
import com.bd.im.model.xr.StartCallPointer;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RtcChatCallHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* loaded from: classes29.dex */
    public static final class CallingCheckParams implements Serializable, InterfaceC1722510uog {
        public static final C1733870v70 Companion = new C1733870v70();
        public final int chatType;
        public final String conversationId;
        public final boolean enableUnderAgeDialog;
        public final IMUser fromUser;
        public final boolean isSingleChat;
        public final boolean loadingByHalfScreen;

        public final int getChatType() {
            return this.chatType;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final boolean getEnableUnderAgeDialog() {
            return this.enableUnderAgeDialog;
        }

        public final IMUser getFromUser() {
            return this.fromUser;
        }

        public final boolean getLoadingByHalfScreen() {
            return this.loadingByHalfScreen;
        }

        public final boolean isSingleChat() {
            return this.isSingleChat;
        }

        public CallingCheckParams(int i, String conversationId, boolean z, boolean z2, IMUser iMUser, boolean z3) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.chatType = i;
            this.conversationId = conversationId;
            this.loadingByHalfScreen = z;
            this.isSingleChat = z2;
            this.fromUser = iMUser;
            this.enableUnderAgeDialog = z3;
        }
    }

    public static boolean LIZIZ() {
        IIMXRtcProxy xrtcProxy;
        Boolean boolLJI;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && (boolLJI = xrtcProxy.LJI()) != null) {
            return boolLJI.booleanValue();
        }
        return false;
    }

    public static int LJ() {
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            return xrtcProxy.LIZIZ();
        }
        return 0;
    }

    public static boolean LJI() {
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && xrtcProxy.LJIIJJI()) {
            return true;
        }
        return false;
    }

    public static boolean LJII() {
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && xrtcProxy.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIJJI() {
        IIMXRtcProxy xrtcProxy;
        IMLog.i("RtcChatCallHelper", "unObserveChatCallRoomStatus");
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            xrtcProxy.LJ();
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(Function0<Unit> callback) {
        IIMXRtcProxy xrtcProxy;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMLog.i("RtcChatCallHelper", "observeChatCallRoomStatus");
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            xrtcProxy.LJIILLIIL(callback);
        }
    }

    @JvmStatic
    public static final void LJIIJ(StartIMGroupCallParams params, Function0<Unit> function0) {
        IIMXRtcProxy xrtcProxy;
        long jCalCulateRecordTime;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChatCallMulti: conversationId:");
        sb.append(params.getConversationId());
        IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
        StartCallPointer startCallPointer = params.getStartCallPointer();
        if (startCallPointer != null) {
            StartCallPointer startCallPointer2 = params.getStartCallPointer();
            if (startCallPointer2 != null) {
                jCalCulateRecordTime = startCallPointer2.calCulateRecordTime();
            } else {
                jCalCulateRecordTime = 0;
            }
            startCallPointer.setStartTime(jCalCulateRecordTime);
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            xrtcProxy = proxy.getXrtcProxy();
        } else {
            xrtcProxy = null;
        }
        if (params.getCameraOffStatus() == 0) {
            C1754270vdu.LIZIZ().LJLJLJ(16, String.valueOf(params.getConversationId()));
        } else if (params.getCameraOffStatus() == 1) {
            C1754270vdu.LIZIZ().LJLJLJ(15, String.valueOf(params.getConversationId()));
        }
        if (xrtcProxy != null) {
            xrtcProxy.LJJJLIIL(AppContextManager.INSTANCE.getApplicationContext(), params, function0);
        }
    }

    public static boolean LIZ(String str, String str2, String str3) throws NumberFormatException {
        Long lValueOf;
        IIMXRtcProxy xrtcProxy;
        long j;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (ConversationExtKt.LLJJIJIL(conversationLJII)) {
            return false;
        }
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = -1;
            }
            if (!xrtcProxy.LJJIJIL(j, lValueOf)) {
                return false;
            }
        }
        if (!C1299250jo0.LIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str, String str2, String str3) throws NumberFormatException {
        Long lValueOf;
        IIMXRtcProxy xrtcProxy;
        long j;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (ConversationExtKt.LLJJIJIL(conversationLJII)) {
            return false;
        }
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = -1;
            }
            if (!xrtcProxy.LJIJ(j, lValueOf, str3)) {
                return false;
            }
        }
        if (!C1299250jo0.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(SessionInfo sessionInfo, int i, Callback<Boolean> callback) {
        Boolean boolValueOf;
        IIMXRtcProxy xrtcProxy;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C1299250jo0.LIZ()) {
            IMLog.i("RtcChatCallHelper", "checkShowChatCallEntrance: settings disabled");
            callback.run(Boolean.FALSE);
            return;
        }
        if (sessionInfo != null && !sessionInfo.isGroupChat() && !sessionInfo.isAuthorSupporterChat()) {
            if (C568800MCl.LJII(String.valueOf(C1754620veT.LJ(sessionInfo.getConversationId())))) {
                IMLog.i("RtcChatCallHelper", "checkShowChatCallEntrance self conversation");
                callback.run(Boolean.FALSE);
                return;
            }
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
                xrtcProxy.LJJJJI(i, null, new ALambdaS918S0100000_34(callback, (Callback<Boolean>) 832));
                return;
            } else {
                IMLog.i("RtcChatCallHelper", "checkShowChatCallEntrance rtcProxy null");
                callback.run(Boolean.FALSE);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkShowChatCallEntrance session invalid: ");
        Boolean boolValueOf2 = null;
        if (sessionInfo != null) {
            boolValueOf = Boolean.valueOf(sessionInfo.isGroupChat());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", ");
        if (sessionInfo != null) {
            boolValueOf2 = Boolean.valueOf(sessionInfo.isAuthorSupporterChat());
        }
        sb.append(boolValueOf2);
        IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
        callback.run(Boolean.FALSE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
    
        if (r3 == null) goto L38;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIZ(com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams r8, com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.CallingCheckParams r9, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper.LJIIIZ(com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams, com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper$CallingCheckParams, kotlin.jvm.functions.Function2):void");
    }

    @JvmStatic
    public static final void LJFF(long j, List<Pair<Long, String>> imUidList, List<String> list, String str, String str2, Function0<Unit> function0) {
        IIMXRtcProxy xrtcProxy;
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inviteChatCallMulti: callId: ");
        sb.append(j);
        sb.append(", imUidList: ");
        sb.append(imUidList);
        IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            xrtcProxy.LJJJJ(AppContextManager.INSTANCE.getApplicationContext(), j, imUidList, list, str, str2, function0);
        }
    }
}
