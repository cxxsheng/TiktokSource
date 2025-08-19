package com.ss.android.ugc.aweme.innerpush.api.request;

import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushRequest implements Comparable<InnerPushRequest> {
    public static final Companion Companion = new Companion();
    public static AtomicLong idGenerator = new AtomicLong(0);
    public final String bannerType;
    public String id;
    public String imcGroup;
    public long imcTemplateID;
    public String imcTemplateTag;
    public String imcType;
    public long inQueueTime;
    public final InnerPushMessage innerPushMessage;
    public InnerPushPriority innerPushPriority;
    public final BannerWindowConfig innerPushWindowConfig;
    public boolean isAdaptOldPush;
    public boolean isDynamicOptLayer;
    public final Function0<QueryResult> isEnableToDisplay;
    public boolean isEvadeGlobalDialog;
    public boolean isForceUseDialogWindow;
    public boolean isIgnoreCheckNotLogin;
    public final KickInnerPushPolicy kickInnerPushPolicy;
    public int maxOverTime;
    public int maxRetryCount;
    public Map<String, Long> mobMap;
    public Function1<? super QueryResult, Unit> onRequestQueried;
    public TraceLog traceLog;
    public int tryDisplayCount;

    public static final class Companion {
    }

    public final String getBannerType() {
        return this.bannerType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImcGroup() {
        return this.imcGroup;
    }

    public final long getImcTemplateID() {
        return this.imcTemplateID;
    }

    public final String getImcTemplateTag() {
        return this.imcTemplateTag;
    }

    public final String getImcType() {
        return this.imcType;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final InnerPushPriority getInnerPushPriority() {
        return this.innerPushPriority;
    }

    public final BannerWindowConfig getInnerPushWindowConfig() {
        return this.innerPushWindowConfig;
    }

    public final KickInnerPushPolicy getKickInnerPushPolicy() {
        return this.kickInnerPushPolicy;
    }

    public final int getMaxOverTime() {
        return this.maxOverTime;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final Map<String, Long> getMobMap() {
        return this.mobMap;
    }

    public final TraceLog getTraceLog() {
        return this.traceLog;
    }

    public final int getTryDisplayCount() {
        return this.tryDisplayCount;
    }

    public final boolean isAdaptOldPush() {
        return this.isAdaptOldPush;
    }

    public final boolean isDynamicOptLayer() {
        return this.isDynamicOptLayer;
    }

    public final Function0<QueryResult> isEnableToDisplay() {
        return this.isEnableToDisplay;
    }

    public final boolean isEvadeGlobalDialog() {
        return this.isEvadeGlobalDialog;
    }

    public final boolean isForceUseDialogWindow() {
        return this.isForceUseDialogWindow;
    }

    public final boolean isIgnoreCheckNotLogin() {
        return this.isIgnoreCheckNotLogin;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public final boolean isOutOfRetryCount() {
        if (this.tryDisplayCount >= this.maxRetryCount) {
            return true;
        }
        return false;
    }

    public final InnerPushRequest autoFillParams() {
        this.inQueueTime = System.currentTimeMillis();
        this.innerPushWindowConfig.getBannerView().setInnerPushRequestId(this.id);
        return this;
    }

    public final boolean isOverTime() {
        if (System.currentTimeMillis() - this.inQueueTime >= this.maxOverTime) {
            return true;
        }
        return false;
    }

    public final void setAdaptOldPush(boolean z) {
        this.isAdaptOldPush = z;
    }

    public final void setDynamicOptLayer(boolean z) {
        this.isDynamicOptLayer = z;
    }

    public final void setEvadeGlobalDialog(boolean z) {
        this.isEvadeGlobalDialog = z;
    }

    public final void setForceUseDialogWindow(boolean z) {
        this.isForceUseDialogWindow = z;
    }

    public final void setIgnoreCheckNotLogin(boolean z) {
        this.isIgnoreCheckNotLogin = z;
    }

    public final void setImcTemplateID(long j) {
        this.imcTemplateID = j;
    }

    public final void setMaxOverTime(int i) {
        this.maxOverTime = i;
    }

    public final void setMaxRetryCount(int i) {
        this.maxRetryCount = i;
    }

    public final void setTraceLog(TraceLog traceLog) {
        this.traceLog = traceLog;
    }

    public final void setTryDisplayCount(int i) {
        this.tryDisplayCount = i;
    }

    public final void setImcGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imcGroup = str;
    }

    public final void setImcTemplateTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imcTemplateTag = str;
    }

    public final void setImcType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imcType = str;
    }

    public final void setInnerPushPriority(InnerPushPriority innerPushPriority) {
        Intrinsics.checkNotNullParameter(innerPushPriority, "<set-?>");
        this.innerPushPriority = innerPushPriority;
    }

    public final void setMobMap(Map<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mobMap = map;
    }

    public final void setOnRequestQueryListener(Function1<? super QueryResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onRequestQueried = callback;
    }

    public final void notifyRequestQueried(QueryResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Function1<? super QueryResult, Unit> function1 = this.onRequestQueried;
        if (function1 != null) {
            function1.invoke(result);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof InnerPushRequest) {
            return Intrinsics.areEqual(((InnerPushRequest) obj).id, this.id);
        }
        return false;
    }

    public final boolean isHigherPriority(InnerPushRequest innerPushRequest) {
        if (innerPushRequest == null || this.innerPushPriority.getValue() >= innerPushRequest.innerPushPriority.getValue()) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(InnerPushRequest other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int value = this.innerPushPriority.getValue() - other.innerPushPriority.getValue();
        if (value != 0) {
            return -value;
        }
        long j = this.inQueueTime - other.inQueueTime;
        if (j == 0) {
            return 0;
        }
        if (j > 0) {
            return 1;
        }
        return -1;
    }

    public final boolean isTheSameInnerPush(InnerPushRequest innerPushRequest) {
        if (innerPushRequest == null) {
            return false;
        }
        if (Intrinsics.areEqual(this.id, innerPushRequest.id)) {
            return true;
        }
        if (!Intrinsics.areEqual(this.bannerType, innerPushRequest.bannerType) || this.innerPushPriority.getValue() != innerPushRequest.innerPushPriority.getValue()) {
            return false;
        }
        return true;
    }

    public InnerPushRequest(String bannerType, InnerPushPriority innerPushPriority, BannerWindowConfig innerPushWindowConfig, KickInnerPushPolicy kickInnerPushPolicy, InnerPushMessage innerPushMessage, Function0<QueryResult> isEnableToDisplay) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        Intrinsics.checkNotNullParameter(innerPushPriority, "innerPushPriority");
        Intrinsics.checkNotNullParameter(innerPushWindowConfig, "innerPushWindowConfig");
        Intrinsics.checkNotNullParameter(kickInnerPushPolicy, "kickInnerPushPolicy");
        Intrinsics.checkNotNullParameter(isEnableToDisplay, "isEnableToDisplay");
        this.bannerType = bannerType;
        this.innerPushPriority = innerPushPriority;
        this.innerPushWindowConfig = innerPushWindowConfig;
        this.kickInnerPushPolicy = kickInnerPushPolicy;
        this.innerPushMessage = innerPushMessage;
        this.isEnableToDisplay = isEnableToDisplay;
        this.id = "";
        this.maxRetryCount = 30;
        this.maxOverTime = 180000;
        this.isEvadeGlobalDialog = true;
        this.isDynamicOptLayer = true;
        this.imcTemplateTag = "";
        this.imcGroup = "";
        this.imcType = "";
        this.mobMap = new ConcurrentHashMap();
        this.id = String.valueOf(idGenerator.incrementAndGet());
    }
}
