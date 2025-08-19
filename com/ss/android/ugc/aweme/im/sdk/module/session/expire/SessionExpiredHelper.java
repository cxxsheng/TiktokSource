package com.ss.android.ugc.aweme.im.sdk.module.session.expire;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.C1723450uqC;
import X.C1858300yLh;
import X.C1858320yLj;
import X.C1858430yLu;
import X.C1861990yRe;
import X.C1894850zIe;
import X.C20433614qh;
import X.C407300FrJ;
import X.InterfaceC1858370yLo;
import X.InterfaceC515840K4t;
import Y.ACallableS399S0100000_12;
import Y.ACallableS423S0100000_36;
import android.os.Looper;
import android.os.Message;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionExpiredHelper implements InterfaceC515840K4t {
    public static final SessionExpiredHelper a;
    public static final Lazy b;
    public static final Lazy c;
    public static final CopyOnWriteArrayList<Conversation> d;
    public static C1894850zIe e;
    public static final int f;

    @Override // X.InterfaceC515840K4t
    public final void onDeleteExternalInteract(String id, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // X.InterfaceC515840K4t
    public final void onDeleteSessionData(AbstractC1860600yPP data, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // X.InterfaceC515840K4t
    public final void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // X.InterfaceC515840K4t
    public final void onUpdateExternalInteract(AbstractC1861480yQp interact, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    public static long LIZLLL() {
        return ((Number) b.getValue()).longValue();
    }

    static {
        SessionExpiredHelper sessionExpiredHelper = new SessionExpiredHelper();
        a = sessionExpiredHelper;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(662));
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(561));
        BaseSessionListLogic.Companion.LJIIL(sessionExpiredHelper);
        d = new CopyOnWriteArrayList<>();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        QmiHandler.setName2(new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0JiU
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == SessionExpiredHelper.f) {
                        CopyOnWriteArrayList<Conversation> copyOnWriteArrayList = SessionExpiredHelper.d;
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) copyOnWriteArrayList);
                        copyOnWriteArrayList.clear();
                        ImTask.callInBackground("SessionExpiredHelper_checkConversationExpired", new ACallableS399S0100000_12(mutableList, (List<? extends MediaModel>) 22));
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        }, "SessionExpiredHelper_<clinit>_handler");
        f = 1;
    }

    public static void LIZIZ(Conversation conversation) {
        String str;
        Map<String, String> ext;
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:msg_degrade");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(conversation.getLocalKV().get("a:msg_degrade"), str) && Intrinsics.areEqual(str, "2")) {
            C1858300yLh c1858300yLh = NotReadMultiDayExpiredHandler.LIZ;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1858300yLh.LIZJ(conversationId);
            ConversationExtKt.LLLII(conversation, "a:msg_degrade", "2", true);
        }
    }

    @JvmStatic
    public static final C1858320yLj LIZJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (conversation.isSingleChat()) {
            return IMABSessionExpired.LIZIZ().LIZJ();
        }
        if (!ConversationExtKt.LLD(conversation) && !Intrinsics.areEqual(ConversationExtKt.LJJIJIIJIL(conversation), "13")) {
            return IMABSessionExpired.LIZIZ().LIZIZ();
        }
        return IMABSessionExpired.LIZIZ().LIZ();
    }

    @JvmStatic
    public static final boolean LJ(Conversation conversation) {
        ConversationSettingInfo settingInfo;
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && IMABSessionExpired.LIZ(conversation)) {
            String str = settingInfo.getExt().get("a:msg_degrade");
            if (str == null && ((Boolean) IMABSessionExpireCheckOnCalculateSettings.LIZ.getValue()).booleanValue()) {
                synchronized (a) {
                    d.add(conversation);
                }
                C1894850zIe c1894850zIe = e;
                if (c1894850zIe != null) {
                    c1894850zIe.cancel();
                }
                C1894850zIe c1894850zIe2 = new C1894850zIe();
                e = c1894850zIe2;
                Task.delay(500L, c1894850zIe2.LIZ()).continueWith(new Continuation() { // from class: X.0JiV
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        List mutableList;
                        synchronized (SessionExpiredHelper.a) {
                            CopyOnWriteArrayList<Conversation> copyOnWriteArrayList = SessionExpiredHelper.d;
                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) copyOnWriteArrayList);
                            copyOnWriteArrayList.clear();
                        }
                        if (!mutableList.isEmpty()) {
                            SessionExpiredHelper.LIZ(mutableList);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return false;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(List<? extends Conversation> conversationList) {
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversationList, "conversationList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = conversationList.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Conversation conversation = (Conversation) next;
            if (IMABSessionExpired.LIZ(conversation)) {
                Lazy lazy = c;
                ((InterfaceC1858370yLo) lazy.getValue()).LIZIZ(conversation);
                ConversationSettingInfo settingInfo = conversation.getSettingInfo();
                if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
                    str = ext.get("a:msg_degrade");
                }
                if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && ((InterfaceC1858370yLo) lazy.getValue()).LIZ(conversation)) {
                    arrayList.add(next);
                }
            }
        }
        for (List<Conversation> list : CollectionsKt___CollectionsKt.chunked(arrayList, 20)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("session expire ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(96), 30, null));
            IMLog.LIZ(StringBuilderCache.release(sb));
            for (Conversation conversation2 : list) {
                ConversationExtKt.LLLII(conversation2, "a:msg_degrade", ProfileManager.VERSION, true);
                if (((Boolean) IMABSessionExpireCheckFixDelayCheckSettings.LIZ.getValue()).booleanValue()) {
                    RedPointReporter redPointReporter = RedPointReporter.a;
                    String conversationId = conversation2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    redPointReporter.LJIIIZ(conversationId, 0, true, -1000, null);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String conversationId2 = ((Conversation) it2.next()).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                arrayList2.add(new C407300FrJ(conversationId2, CollectionsKt__CollectionsJVMKt.listOf(new C1858430yLu("a:msg_degrade", ProfileManager.VERSION))));
            }
            UpsetSettingsExtHelper.LIZ(arrayList2);
            if (((Boolean) IMABSessionExpireCheckFixDelayCheckSettings.LIZ.getValue()).booleanValue()) {
                C1723450uqC.LIZ().getClass();
                C20433614qh.LJ().N("expired", true, true, list);
                C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
                c1861990yReLJFF.getClass();
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_refresh", null);
                c1861990yReLJFF.LJIIIZ.LIZJ.sendEmptyMessage(1);
            }
        }
    }

    @Override // X.InterfaceC515840K4t
    public final void onQuerySessionData(Map<String, AbstractC1860600yPP> dataList, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        ImTask.callInBackground("SessionExpiredHelper_onQuerySessionData", new ACallableS399S0100000_12(dataList, 23));
    }

    @Override // X.InterfaceC515840K4t
    public final void insertOrUpdateSessionData(AbstractC1860600yPP data, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (updateConversationInfo == null) {
            return;
        }
        ImTask.callInBackground("SessionExpiredHelper_insertOrUpdateSessionData", new ACallableS423S0100000_36(updateConversationInfo, 14));
    }
}
