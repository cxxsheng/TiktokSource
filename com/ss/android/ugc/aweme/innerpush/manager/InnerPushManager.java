package com.ss.android.ugc.aweme.innerpush.manager;

import X.C440180H7t;
import android.app.Activity;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.handler.GeneralInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.util.SetIdAndRuleProcessor;
import com.ss.android.ugc.aweme.innerpush.manager.evade.BannerEvadeChecker;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils;
import com.ss.android.ugc.aweme.innerpush.preload.InnerPushViewPreloader;
import com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.innerpush.tools.StateCallbackManager;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushManager {
    public static boolean isBackGround;
    public static Function0<Unit> needHandlerListener;
    public static final InnerPushManager INSTANCE = new InnerPushManager();
    public static final ArrayList<InnerPushMessage> mAssembleInnerMessageList = new ArrayList<>();
    public static final AbsBaseInnerPushHandler defaultPushHandler = new GeneralInnerPushHandler();
    public static final Map<String, AbsBaseInnerPushHandler> extPushHandlerMap = new HashMap();

    public final void onAppEnterBackGround() {
        isBackGround = true;
    }

    private final InnerPushMessageStateCallback getPushStateCallback() {
        return StateCallbackManager.INSTANCE.getCallback();
    }

    public final void init() {
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "InnerPushRequestManager init", null);
    }

    public final List<String> getRegisteredInnerPushHandlers() {
        Function0<Unit> function0 = needHandlerListener;
        if (function0 != null) {
            function0.invoke();
        }
        return CollectionsKt___CollectionsKt.toList(extPushHandlerMap.keySet());
    }

    public final void onAppEnterForeground() {
        if (UIUtils.isInUIThread()) {
            onEnterForeground();
        } else {
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager.onAppEnterForeground.1
                @Override // java.util.concurrent.Callable
                public final void call() {
                    InnerPushManager.INSTANCE.onEnterForeground();
                }

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    static {
        Observable<Boolean> appEnterBackgroundOb = AppMonitor.INSTANCE.getAppEnterBackgroundOb();
        final AFLambdaS407S0000000_48 aFLambdaS407S0000000_48 = AFLambdaS407S0000000_48.get$arr$(80);
        appEnterBackgroundOb.subscribe(new Consumer(aFLambdaS407S0000000_48) { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS407S0000000_48, "function");
                this.function = aFLambdaS407S0000000_48;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        });
        SetIdAndRuleProcessor.INSTANCE.preloadSetMap();
    }

    public final void onEnterForeground() {
        isBackGround = false;
        if (!PageUtil.INSTANCE.isInHalfChatRoom() && (!mAssembleInnerMessageList.isEmpty())) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("InnerPushManager_onEnterForeground", true);
            checkAssembleNotification(traceLog);
        }
    }

    private final Map<String, ArrayList<InnerPushMessage>> buildAssemblePushMap() {
        InnerPushLog.d("buildAssemblePushMap");
        ArrayList<InnerPushMessage> arrayList = mAssembleInnerMessageList;
        if (arrayList.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<InnerPushMessage> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InnerPushMessage next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InnerPushMessage innerPushMessage = next;
            String availableHandlerKey = getAvailableHandlerKey(innerPushMessage);
            if (availableHandlerKey != null) {
                if (!linkedHashMap.containsKey(availableHandlerKey)) {
                    linkedHashMap.put(availableHandlerKey, new ArrayList());
                }
                ArrayList arrayList2 = (ArrayList) linkedHashMap.get(availableHandlerKey);
                if (arrayList2 != null) {
                    arrayList2.add(innerPushMessage);
                }
            }
        }
        return linkedHashMap;
    }

    public final void setNeedHandlerListener(Function0<Unit> function0) {
        needHandlerListener = function0;
    }

    private final AbsBaseInnerPushHandler getPushHandler(String str) {
        Function0<Unit> function0 = needHandlerListener;
        if (function0 != null) {
            function0.invoke();
        }
        AbsBaseInnerPushHandler absBaseInnerPushHandler = extPushHandlerMap.get(str);
        if (absBaseInnerPushHandler == null) {
            return defaultPushHandler;
        }
        return absBaseInnerPushHandler;
    }

    public final AbsBaseInnerPushHandler getPushHandlerOrNull(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Function0<Unit> function0 = needHandlerListener;
        if (function0 != null) {
            function0.invoke();
        }
        Map<String, AbsBaseInnerPushHandler> map = extPushHandlerMap;
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = "";
        }
        return map.get(businessType);
    }

    public final void unregisterPushHandler(AbsBaseInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!TextUtils.isEmpty(handler.businessType())) {
            extPushHandlerMap.remove(handler.businessType());
        }
    }

    private final void checkAssembleNotification(TraceLog traceLog) {
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "checkAssembleNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ())));
        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
        if (imMainProxy != null) {
            imMainProxy.registerIMPushCallback(false, new ALambdaS843S0100000_12(traceLog, 172));
        }
    }

    public final AbsBaseInnerPushHandler getPushHandler(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Function0<Unit> function0 = needHandlerListener;
        if (function0 != null) {
            function0.invoke();
        }
        Map<String, AbsBaseInnerPushHandler> map = extPushHandlerMap;
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = "";
        }
        AbsBaseInnerPushHandler absBaseInnerPushHandler = map.get(businessType);
        if (absBaseInnerPushHandler == null) {
            return defaultPushHandler;
        }
        return absBaseInnerPushHandler;
    }

    public final void registerPushHandler(AbsBaseInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        String strBusinessType = handler.businessType();
        if (!TextUtils.isEmpty(strBusinessType)) {
            Map<String, AbsBaseInnerPushHandler> map = extPushHandlerMap;
            if (map.get(strBusinessType) != null && !Intrinsics.areEqual(map.get(strBusinessType), handler)) {
                return;
            }
            map.put(strBusinessType, handler);
        }
    }

    private final String getAvailableHandlerKey(InnerPushMessage innerPushMessage) {
        String groupTag;
        String typeTag;
        Function0<Unit> function0 = needHandlerListener;
        if (function0 != null) {
            function0.invoke();
        }
        InnerPushTemplateInfo templateInfo = innerPushMessage.getTemplateInfo();
        if (templateInfo != null) {
            groupTag = templateInfo.getGroupTag();
        } else {
            groupTag = null;
        }
        InnerPushTemplateInfo templateInfo2 = innerPushMessage.getTemplateInfo();
        if (templateInfo2 != null) {
            typeTag = templateInfo2.getTypeTag();
        } else {
            typeTag = null;
        }
        String businessType = innerPushMessage.getBusinessType();
        if (!TextUtils.isEmpty(groupTag) && !TextUtils.isEmpty(typeTag)) {
            Map<String, AbsBaseInnerPushHandler> map = extPushHandlerMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(groupTag);
            sb.append('_');
            sb.append(typeTag);
            if (map.get(StringBuilderCache.release(sb)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(groupTag);
                sb2.append('_');
                sb2.append(typeTag);
                return StringBuilderCache.release(sb2);
            }
        }
        if (!TextUtils.isEmpty(groupTag) && extPushHandlerMap.get(groupTag) != null) {
            return groupTag;
        }
        if (TextUtils.isEmpty(businessType)) {
            return null;
        }
        return businessType;
    }

    private final void showAssembleAfterPlatformization(Map.Entry<String, ? extends ArrayList<InnerPushMessage>> entry) {
        AbsBaseInnerPushHandler pushHandler = getPushHandler(entry.getKey());
        ArrayList arrayList = new ArrayList();
        try {
            for (InnerPushMessage innerPushMessage : entry.getValue()) {
                if (pushHandler.shouldShowInnerPush(innerPushMessage).and(BannerEvadeChecker.INSTANCE.shouldShow(innerPushMessage)).getPass()) {
                    arrayList.add(innerPushMessage);
                }
            }
            if (!arrayList.isEmpty()) {
                pushHandler.showAssembleInnerPush(arrayList);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.InnerPushManager", "showAssembleAfterPlatformization", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void showAssembleInnerPush(TraceLog traceLog) {
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "showAssembleNotification", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ))));
        Map<String, ArrayList<InnerPushMessage>> mapBuildAssemblePushMap = buildAssemblePushMap();
        mAssembleInnerMessageList.clear();
        if (!mapBuildAssemblePushMap.isEmpty()) {
            for (Map.Entry<String, ArrayList<InnerPushMessage>> entry : mapBuildAssemblePushMap.entrySet()) {
                if ((!entry.getValue().isEmpty()) && BannerPlatformExp.INSTANCE.accessedPlatform(entry.getValue().get(0))) {
                    showAssembleAfterPlatformization(entry);
                } else {
                    showAssembleBeforePlatformization(entry);
                }
            }
        }
    }

    private final void showAssembleBeforePlatformization(Map.Entry<String, ? extends ArrayList<InnerPushMessage>> entry) {
        CheckResult checkResult;
        AbsBaseInnerPushHandler pushHandler = getPushHandler(entry.getKey());
        try {
            checkResult = pushHandler.shouldShowAssembleInnerPush(entry.getValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.InnerPushManager", "showAssembleBeforePlatformization", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("shouldShowAssembleInnerPush", pushHandler.businessType(), e, CollectionsKt___CollectionsKt.joinToString$default(entry.getValue(), null, null, null, 0, null, AFLambdaS407S0000000_48.get$arr$(82), 31, null));
            checkResult = new CheckResult(false, "error");
        }
        if (checkResult.getPass()) {
            try {
                pushHandler.showAssembleInnerPush(entry.getValue());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.man.InnerPushManager", "showAssembleBeforePlatformization", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.INSTANCE.report("showAssembleInnerPush", pushHandler.businessType(), e2, CollectionsKt___CollectionsKt.joinToString$default(entry.getValue(), null, null, null, 0, null, AFLambdaS407S0000000_48.get$arr$(81), 31, null));
            }
        }
    }

    public final void onGetInnerPushMessage(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("InnerPushManager_onGetInnerPushMessage", true);
        message.setTraceLog(traceLog);
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        InnerPushLog2 innerPushLog2 = InnerPushLog2.INSTANCE;
        InnerPushLog2.i(innerPushModuleTag, "[receiveMsg]", innerPushLog2.getPushSimpleInfo(message, null));
        InnerPushPerformanceMonitor.INSTANCE.reportPushArrive(message);
        InnerPushTechMobUtils.INSTANCE.reportInAppPushArrive(message);
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            InnerPushViewPreloader.INSTANCE.preloadViews(currentActivity);
        }
        getPushStateCallback().onChange(message, InnerPushMessageStateCallback.State.ARRIVED);
        String businessType = message.getBusinessType();
        if ((businessType == null || businessType.length() == 0) && message.getTemplateInfo() == null) {
            InnerPushLog2.discard(" receive inner push message: with empty business_type and template info, abandon", innerPushLog2.getPushSimpleInfo(message, null));
            getPushStateCallback().onChange(message, InnerPushMessageStateCallback.State.INVALID);
            return;
        }
        if (!C440180H7t.LIZJ()) {
            InnerPushLog2.discard("receive inner push message: not main process, abandon", innerPushLog2.getPushSimpleInfo(message, null));
            getPushStateCallback().onChange(message, InnerPushMessageStateCallback.State.INVALID);
            return;
        }
        if (isBackGround) {
            InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "receive inner push message: in background, add assemble list", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ))));
            mAssembleInnerMessageList.add(message);
            getPushStateCallback().onChange(message, InnerPushMessageStateCallback.State.ASSEMBLED);
        } else {
            InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "receive inner push message: in foreground, try to show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ))));
            getPushStateCallback().onChange(message, InnerPushMessageStateCallback.State.IDLE);
            showInnerPush(message, traceLog);
        }
        try {
            getPushHandler(message).receiveInnerPush(message, isBackGround);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.InnerPushManager", "onGetInnerPushMessage", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("receiveInnerPush", message.getBusinessType(), e, message.toString());
        }
    }

    private final void showInnerPush(InnerPushMessage innerPushMessage, TraceLog traceLog) {
        CheckResult checkResult;
        AbsBaseInnerPushHandler pushHandler = getPushHandler(innerPushMessage);
        long jCurrentTimeMillis = System.currentTimeMillis();
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getHandler] handler = ");
        sb.append(pushHandler);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), InnerPushLog2.INSTANCE.getPushSimpleInfo(innerPushMessage, null));
        try {
            if (BannerPlatformExp.INSTANCE.accessedPlatform(innerPushMessage)) {
                checkResult = pushHandler.shouldShowInnerPush(innerPushMessage).and(BannerEvadeChecker.INSTANCE.shouldShow(innerPushMessage));
            } else {
                checkResult = pushHandler.shouldShowInnerPush(innerPushMessage);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.InnerPushManager", "sinnpus", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("shouldShowInnerPush", innerPushMessage.getBusinessType(), e, innerPushMessage.toString());
            checkResult = new CheckResult(false, "error");
        }
        InnerPushPerformanceMonitor innerPushPerformanceMonitor = InnerPushPerformanceMonitor.INSTANCE;
        innerPushPerformanceMonitor.reportPushPreRequest(innerPushMessage, jCurrentTimeMillis, checkResult);
        InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.MILESTONE;
        InnerPushLog2 innerPushLog2 = InnerPushLog2.INSTANCE;
        InnerPushLog2.i(innerPushModuleTag2, "[shouldShow] shouldShow check result = " + checkResult, innerPushLog2.getPushSimpleInfo(innerPushMessage, null));
        if (checkResult.getPass()) {
            InnerPushLog2.i(innerPushModuleTag2, "[shouldShow] handler to show push", innerPushMessage.getSimplePushInfoMap());
            try {
                innerPushPerformanceMonitor.reportPushRequestBegin();
                pushHandler.realShowInnerPush(innerPushMessage);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.man.InnerPushManager", "sinnpus", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.INSTANCE.report("showInnerPush", innerPushMessage.getBusinessType(), e2, innerPushMessage.toString());
                return;
            }
        }
        INSTANCE.getPushStateCallback().onChange(innerPushMessage, InnerPushMessageStateCallback.State.ABANDON);
        InnerPushLog2.discard("can not show push for " + checkResult, innerPushLog2.getPushSimpleInfo(innerPushMessage, null));
    }
}
