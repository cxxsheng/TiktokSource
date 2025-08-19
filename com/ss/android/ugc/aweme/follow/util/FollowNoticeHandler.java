package com.ss.android.ugc.aweme.follow.util;

import X.AbstractC205074156f;
import X.AnonymousClass1576;
import X.C0UOV;
import X.C1021790caU;
import X.C1277010jE8;
import X.C1295010jhA;
import X.C142S;
import X.C157A;
import X.C157B;
import X.C20217913x0;
import X.C2065907wM;
import X.C216400lj;
import X.C2397141Ilx;
import X.C800620VMb;
import X.C818850VxY;
import X.RunnableC20298814Nz;
import X.RunnableC205108157n;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.experiment.FollowLongLinkOpt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.follow.redpoint.FollowNoticeApiManager;
import com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachServiceImpl;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class FollowNoticeHandler extends AbstractC205074156f {
    @Override // X.InterfaceC205077156i
    public final String LLJLLIL() {
        return "follow";
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final boolean LLJZIJLIL(NoticeCount noticeCount) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        if (!C2397141Ilx.LIZIZ.LJIIIIZZ(noticeCount.getGroup()) && noticeCount.getGroup() != 42) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC205077156i
    public final void LLLIIII(C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        if (countMessage.LJII() == 50) {
            C142S.LIZLLL = System.currentTimeMillis();
        }
    }

    public static String LIZJ(Exception exc) {
        if (exc == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(exc.getMessage());
            sb.append("|");
            sb.append(exc.toString());
            sb.append("|");
            sb.append(exc.getClass().getCanonicalName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.uti.fol15", "gexcme", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return sb.toString();
    }

    @Override // X.InterfaceC205077156i
    public final void LLJLLL(int i) {
        if (i == 2 || i == 3) {
            FollowFlowerYellowDotDowngrade.LIZIZ();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            RunnableC205108157n runnableC205108157n = RunnableC205108157n.a;
            if (!callScope.getHasMatched()) {
                runnableC205108157n.run();
            }
            callScope.getCallResult();
        }
        if (i == 2) {
            FollowNoticeApiManager followNoticeApiManager = FollowNoticeApiManager.a;
            followNoticeApiManager.getClass();
            FollowNoticeApiManager.e = true;
            followNoticeApiManager.LIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler$onAccountResult$2
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            }, false, 13);
            if (MsgReachFrameConfigAB.LIZ()) {
                MsgReachServiceImpl.LIZ().LJIIJ(C1021790caU.LIZJ, null);
                return;
            }
            return;
        }
        if (i != 1 || !MsgReachFrameConfigAB.LIZ()) {
            return;
        }
        MsgReachServiceImpl.LIZ().LJIIJ(C1021790caU.LIZJ, null);
    }

    public static void LJ(Exception exc) throws JSONException {
        if (exc == null) {
            return;
        }
        StackTraceElement[] stackTrace = exc.getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (stackTrace != null) {
            for (int i = 0; i < stackTrace.length; i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                sb.append(stackTrace[i].getClassName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTrace[i].getMethodName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTrace[i].getLineNumber());
            }
        }
        if (sb.length() > 1000) {
            sb.substring(0, 999);
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error", exc.toString());
        eventJsonBuilderNewBuilder.addValuePair("error_stack", sb.toString());
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        try {
            if (!TextUtils.isEmpty("")) {
                jSONObjectBuild.put("service", "");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.uti.fol15", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog("notice_count_monitor", jSONObjectBuild);
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLIL(Message msg) {
        final NoticeList noticeList;
        int i;
        int i2;
        int i3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            C157A.LIZJ((Exception) obj);
            if (msg.obj instanceof ApiServerException) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "yellow_dot_error");
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                eventMapBuilderNewBuilder.appendParam("error_code", ((ApiException) obj2).getErrorCode());
                Object obj3 = msg.obj;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, LIZJ((Exception) obj3));
                eventMapBuilderNewBuilder.appendParam("launch_type", C20217913x0.LIZIZ(msg.what));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "handleFailRequest", "(Landroid/os/Message;)V", "0");
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_TYPE, "yellow_dot_error");
                eventMapBuilderNewBuilder2.appendParam("error_code", 4);
                Object obj4 = msg.obj;
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type java.lang.Exception");
                eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_MESSAGE, LIZJ((Exception) obj4));
                eventMapBuilderNewBuilder2.appendParam("launch_type", C20217913x0.LIZIZ(msg.what));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "handleFailRequest", "(Landroid/os/Message;)V", "0");
            }
            try {
                Object obj5 = msg.obj;
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type java.lang.Exception");
                LJ((Exception) obj5);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.uti.fol15", "hfare", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.INSTANCE.getDelegate().getClass();
                IMLog2Delegate.LIZ("follow handleFailRequest error", null);
                return;
            }
        }
        if (obj instanceof NoticeList) {
            noticeList = (NoticeList) obj;
        } else {
            noticeList = null;
        }
        int i4 = msg.what;
        if (noticeList != null) {
            if (noticeList.getResponseFrom() == 1) {
                List<NoticeCount> items = noticeList.getItems();
                if (items != null) {
                    Iterator<NoticeCount> it = items.iterator();
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    while (it.hasNext()) {
                        int group = it.next().getGroup();
                        if (group == 38) {
                            i = 1;
                        } else if (group == 40) {
                            i2 = 1;
                        } else if (group == 152) {
                            i3 = 1;
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                }
                if (noticeList.getNoDataReason() != null) {
                    Integer noDataReason = noticeList.getNoDataReason();
                    Intrinsics.checkNotNull(noDataReason);
                    iIntValue = noDataReason.intValue();
                } else {
                    iIntValue = -1;
                }
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("has_live", i);
                eventMapBuilderNewBuilder3.appendParam("has_dot", i2);
                eventMapBuilderNewBuilder3.appendParam("has_special_follow", i3);
                eventMapBuilderNewBuilder3.appendParam("empty_reason", iIntValue);
                eventMapBuilderNewBuilder3.appendParam("source", i4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("social_count_request_success", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "mobReqSuccess", "(Lcom/ss/android/ugc/aweme/notice/api/bean/NoticeList;I)V", "0");
            }
            if (noticeList.getResponseFrom() == 1 && !noticeList.isRoomDataLimited() && !noticeList.isFollowDataLimited()) {
                C2397141Ilx.LIZIZ.LJJIII().LJI(msg.what);
            }
            List<NoticeCount> items2 = noticeList.getItems();
            if (items2 != null && !items2.isEmpty()) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                Runnable runnable = new Runnable() { // from class: X.157m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (noticeList.getResponseFrom() == 1) {
                            FollowFlowerYellowDotDowngrade.LIZ();
                        }
                    }
                };
                if (!callScope.getHasMatched()) {
                    runnable.run();
                }
                callScope.getCallResult();
            }
        }
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final boolean LLLIIIIL(int i, C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        if (FollowLongLinkOpt.LIZ() && i == 3) {
            IMLog2.INSTANCE.getDelegate().getClass();
            IMLog2Delegate.LIZ("zhaohang.zoro, 来自发文长链，直接不请求接口了", null);
            return false;
        }
        return true;
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLF(int i, C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        int iLJII = countMessage.LJII();
        FollowNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1 followNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1 = new FollowNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1(this, i);
        if (countMessage.LJIIJ() != null) {
            HashMap<String, Object> map = followNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "extra(...)");
            map.put("socket_extra", countMessage.LJIIJ());
        }
        if (countMessage.LIZIZ() != null) {
            HashMap<String, Object> map2 = followNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1.LIZ;
            Intrinsics.checkNotNullExpressionValue(map2, "extra(...)");
            map2.put("feed_source_type", countMessage.LIZIZ());
        }
        int i2 = C1295010jhA.LIZ;
        int i3 = 1;
        if (i2 != 1) {
            if (i2 == 2 && (iLJII == 50 || iLJII == 51)) {
                FollowNoticeApiManager.a.LIZ(followNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1, false, i);
            }
        } else {
            if (!C216400lj.LIZ || countMessage.LJFF()) {
                IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
                String str = "need request api, group: " + countMessage.LJII() + ", source = " + i;
                delegate.getClass();
                IMLog2Delegate.LIZ(str, null);
                FollowNoticeApiManager.a.LIZ(followNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1, false, i);
                i3 = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_block", i3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("request_social_count", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler", "onWsMessageAfterHandleUnreadOld", "(Lcom/ss/android/ugc/aweme/notice/api/bean/NoticeCountMessage;I)V", "0");
        }
        C20217913x0.LIZLLL = countMessage.LIZ();
        C20217913x0.LIZJ = countMessage.LIZLLL();
        if (iLJII == 50) {
            EventBusWrapper.post(new C0UOV(countMessage));
        }
    }

    public static void LIZLLL(Message message, NoticeList noticeList, final FollowTabNoticeEvent followTabNoticeEvent) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        RunnableC20298814Nz runnableC20298814Nz = RunnableC20298814Nz.a;
        if (!callScope.getHasMatched()) {
            runnableC20298814Nz.run();
        }
        callScope.getCallResult();
        if (!CollectionUtils.isEmpty(followTabNoticeEvent.LIZ())) {
            if (noticeList.getLogPb() != null) {
                LogPbBean logPb = noticeList.getLogPb();
                Intrinsics.checkNotNull(logPb);
                if (!TextUtils.isEmpty(logPb.getImprId())) {
                    LogPbBean logPb2 = noticeList.getLogPb();
                    Intrinsics.checkNotNull(logPb2);
                    String imprId = logPb2.getImprId();
                    Intrinsics.checkNotNull(imprId);
                    Intrinsics.checkNotNullParameter(imprId, "<set-?>");
                    followTabNoticeEvent.LJFF = imprId;
                }
            }
            int i = message.what;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            followTabNoticeEvent.LIZLLL = z;
            followTabNoticeEvent.LJ = i;
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            Runnable runnable = new Runnable() { // from class: X.157l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FollowTabNoticeEvent followTabNoticeEvent2 = followTabNoticeEvent;
                    followTabNoticeEvent2.LIZJ = true;
                    EventBusWrapper.postSticky(followTabNoticeEvent2);
                }
            };
            if (!callScope2.getHasMatched()) {
                runnable.run();
            }
            callScope2.getCallResult();
        }
    }

    @Override // X.AbstractC205074156f, X.InterfaceC205077156i
    public final void LLLIIL(final Message msg, final NoticeList noticeList, List<NoticeCount> noticeCountList) {
        LogPbBean logPb;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        Intrinsics.checkNotNullParameter(noticeCountList, "noticeCountList");
        List<NoticeCount> items = noticeList.getItems();
        if (items != null && !items.isEmpty()) {
            final FollowTabNoticeEvent followTabNoticeEvent = new FollowTabNoticeEvent();
            for (final NoticeCount noticeCount : items) {
                if (noticeCount != null) {
                    if (C2397141Ilx.LIZIZ.LJIIIIZZ(noticeCount.getGroup())) {
                        if (noticeCount.getCount() > 0) {
                            followTabNoticeEvent.LIZ().add(noticeCount);
                        }
                    } else if (noticeCount.getGroup() == 42 && noticeCount.getCount() > 0) {
                        followTabNoticeEvent.LIZ().add(noticeCount);
                    }
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                Runnable runnable = new Runnable() { // from class: X.157Z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (noticeList.getResponseFrom() == 1) {
                            FollowNoticeHandler followNoticeHandler = this;
                            int group = noticeCount.getGroup();
                            followNoticeHandler.getClass();
                            if (group != 40 && group != 41) {
                                FollowNoticeHandler followNoticeHandler2 = this;
                                int group2 = noticeCount.getGroup();
                                followNoticeHandler2.getClass();
                                if (group2 == 53) {
                                    FollowFlowerYellowDotDowngrade followFlowerYellowDotDowngrade = FollowFlowerYellowDotDowngrade.LIZ;
                                    FollowFlowerYellowDotDowngrade.LJII = noticeCount.getCount();
                                    return;
                                }
                                return;
                            }
                            FollowFlowerYellowDotDowngrade followFlowerYellowDotDowngrade2 = FollowFlowerYellowDotDowngrade.LIZ;
                            FollowFlowerYellowDotDowngrade.LJI = noticeCount.getCount();
                        }
                    }
                };
                if (!callScope.getHasMatched()) {
                    runnable.run();
                }
                callScope.getCallResult();
            }
            List<String> followFeedItemIds = noticeList.getFollowFeedItemIds();
            if (!CollectionUtils.isEmpty(followFeedItemIds)) {
                Intrinsics.checkNotNull(followFeedItemIds);
                for (String str : followFeedItemIds) {
                    if (!StringUtils.isEmpty(str)) {
                        ((List) followTabNoticeEvent.LIZIZ.getValue()).add(str);
                    }
                }
            }
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            Runnable runnable2 = new Runnable() { // from class: com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler$handleNoticeUnreadAfterSave$1$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (NunkiOptAB.LIZ()) {
                        ALambdaS160S0400000_41 aLambdaS160S0400000_41 = new ALambdaS160S0400000_41(this.a, msg, noticeList, followTabNoticeEvent, 8);
                        Nunki nunki = C818850VxY.LIZ;
                        if (nunki.LJIIIIZZ && nunki.LJII) {
                            if (!C800620VMb.LIZ()) {
                                aLambdaS160S0400000_41.invoke();
                                return;
                            } else {
                                C1277010jE8.LIZLLL(aLambdaS160S0400000_41, new ALambdaS209S1100000_33("enable_tab_redpoint_degrade", aLambdaS160S0400000_41, 19));
                                return;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("nunki is not working!!!hasInit:");
                        sb.append(nunki.LJII);
                        NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                        aLambdaS160S0400000_41.invoke();
                        return;
                    }
                    ALambdaS160S0400000_41 aLambdaS160S0400000_412 = new ALambdaS160S0400000_41(this.a, msg, noticeList, followTabNoticeEvent, 9);
                    long jLIZ = C2065907wM.LIZ("enable_tab_redpoint_degrade");
                    if (jLIZ > 0) {
                        BizDegradeStrategy.LIZIZ(jLIZ, "enable_tab_redpoint_degrade", aLambdaS160S0400000_412);
                    } else {
                        BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", aLambdaS160S0400000_412);
                    }
                }
            };
            if (!callScope2.getHasMatched()) {
                runnable2.run();
            }
            callScope2.getCallResult();
            C20217913x0.LJFF = true;
            C20217913x0.LJI = true;
            C20217913x0.LIZ = msg.what;
            if (noticeList.getLogPb() != null && (logPb = noticeList.getLogPb()) != null && logPb.getImprId() != null) {
                LogPbBean logPb2 = noticeList.getLogPb();
                Intrinsics.checkNotNull(logPb2);
                String imprId = logPb2.getImprId();
                if (imprId == null) {
                    imprId = "";
                }
                C20217913x0.LIZIZ = imprId;
            }
            if (!CollectionUtils.isEmpty(noticeList.getFollowTabChannelCounts())) {
                List<AnonymousClass1576> followTabChannelCounts = noticeList.getFollowTabChannelCounts();
                Intrinsics.checkNotNull(followTabChannelCounts);
                for (AnonymousClass1576 anonymousClass1576 : followTabChannelCounts) {
                    SparseArray<Integer> sparseArray = C20217913x0.LJ;
                    Intrinsics.checkNotNull(anonymousClass1576);
                    sparseArray.put(anonymousClass1576.LIZIZ(), Integer.valueOf(anonymousClass1576.LIZ()));
                }
            }
        }
    }
}
