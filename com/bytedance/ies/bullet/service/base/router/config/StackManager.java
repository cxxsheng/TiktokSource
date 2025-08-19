package com.bytedance.ies.bullet.service.base.router.config;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class StackManager {
    public static final Companion Companion = new Companion();
    public static final Lazy<StackManager> instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(163));
    public final List<IRouterAbilityProvider> activityList = new ArrayList();
    public final List<IRouterAbilityProvider> popupList = new ArrayList();

    public static final class Companion {
        public final StackManager getInstance() {
            return StackManager.instance$delegate.getValue();
        }
    }

    public final List<IRouterAbilityProvider> getActivityList() {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getActivityList:");
        sb.append(this.activityList);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPage");
        return CollectionsKt___CollectionsKt.reversed(this.activityList);
    }

    public final void add(IRouterAbilityProvider item, String str) {
        Object objCreateFailure;
        boolean zAdd;
        Intrinsics.checkNotNullParameter(item, "item");
        LoggerContext loggerContext = new LoggerContext();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        loggerContext.pushStage("session_id", str);
        try {
            if (item instanceof Activity) {
                HybridLogger.INSTANCE.i("XPage", "add activity to stack", MapsKt__MapsKt.mapOf(TuplesKt.to("activity url", String.valueOf(item.getSchema())), TuplesKt.to("activity stack", this.activityList.toString())), loggerContext);
                zAdd = this.activityList.add(item);
            } else {
                HybridLogger.INSTANCE.i("XPopup", "add popup to stack", MapsKt__MapsKt.mapOf(TuplesKt.to("popup url", String.valueOf(item.getSchema())), TuplesKt.to("popup stack", this.popupList.toString())), loggerContext);
                zAdd = this.popupList.add(item);
            }
            objCreateFailure = Boolean.valueOf(zAdd);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ro.con1.sta41", "a", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("activity url", String.valueOf(item.getSchema()));
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message != null) {
                str2 = message;
            }
            pairArr[1] = TuplesKt.to("error message", str2);
            hybridLogger.e("XPage", "add stack error", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
        }
    }

    public final void remove(IRouterAbilityProvider item, String str) {
        Object objCreateFailure;
        boolean zRemove;
        Intrinsics.checkNotNullParameter(item, "item");
        LoggerContext loggerContext = new LoggerContext();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        loggerContext.pushStage("session_id", str);
        try {
            if (item instanceof Activity) {
                HybridLogger.INSTANCE.i("XPage", "remove activity to stack", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("activity url", String.valueOf(item.getSchema()))), loggerContext);
                zRemove = this.activityList.remove(item);
            } else {
                HybridLogger.INSTANCE.i("XPopup", "remove popup to stack", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup url", String.valueOf(item.getSchema()))), loggerContext);
                zRemove = this.popupList.remove(item);
            }
            objCreateFailure = Boolean.valueOf(zRemove);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ro.con1.sta41", "rem", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("activity url", String.valueOf(item.getSchema()));
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message != null) {
                str2 = message;
            }
            pairArr[1] = TuplesKt.to("error message", str2);
            hybridLogger.e("XPage", "remove stack error", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
        }
    }
}
