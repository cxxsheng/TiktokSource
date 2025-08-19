package com.ss.android.ugc.aweme.shortvideo;

import X.C505090Jke;
import X.C505100Jkf;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishNoLandingStack implements Serializable {
    public static final Companion Companion = new Companion();
    public final String landingSchema;
    public final String stackId;

    public final String getLandingSchema() {
        return this.landingSchema;
    }

    public PublishNoLandingStack(String str) {
        this.landingSchema = str;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.stackId = string;
    }

    public final boolean processSavedActivity(Activity activity) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C505090Jke c505090Jke = C505100Jkf.LIZ;
        String stackId = this.stackId;
        c505090Jke.getClass();
        Intrinsics.checkNotNullParameter(stackId, "stackId");
        List<String> arrayList = c505090Jke.b.get(stackId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        String stackId2 = this.stackId;
        Intrinsics.checkNotNullParameter(stackId2, "stackId");
        Boolean bool = c505090Jke.c.get(stackId2);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!arrayList.contains(activity.getLocalClassName()) || !zBooleanValue || activity.isFinishing()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishing activity:");
        sb.append(activity.getLocalClassName());
        CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb));
        activity.finish();
        return true;
    }

    public static final class Companion {
        public final PublishNoLandingStack getPublishNoLandingStack(String str) {
            boolean z;
            boolean z2;
            boolean z3;
            Application application;
            C505090Jke c505090Jke = C505100Jkf.LIZ;
            if (c505090Jke.d > 0) {
                z = true;
            } else {
                z = false;
            }
            ConcurrentHashMap<String, List<String>> concurrentHashMap = c505090Jke.a;
            if (!concurrentHashMap.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : concurrentHashMap.entrySet()) {
                    String key = entry.getKey();
                    List<String> value = entry.getValue();
                    if (!Intrinsics.areEqual(c505090Jke.c.get(key), Boolean.TRUE) && (!value.isEmpty())) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            CrashlyticsWrapper.log("PublishNoLandingStack", "shouldClearOnInit: activeStacks=" + c505090Jke.d + ", hasUnprocessedData=" + z2 + ", shouldClear=" + z3);
            if (z3) {
                c505090Jke.a.clear();
                c505090Jke.b.clear();
                c505090Jke.c.clear();
                c505090Jke.d = 0;
                CrashlyticsWrapper.log("PublishNoLandingStack", "clear all stacks");
                CrashlyticsWrapper.log("PublishNoLandingStack", "cleared callback data for clean start");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processActivityStack callbackInstance:");
            sb.append(C505100Jkf.LIZ);
            CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("processActivityStack callback:");
            sb2.append(c505090Jke);
            CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb2));
            CrashlyticsWrapper.log("PublishNoLandingStack", Log.getStackTraceString(new Throwable()));
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null && (application = validTopActivity.getApplication()) != null) {
                application.registerActivityLifecycleCallbacks(c505090Jke);
            }
            PublishNoLandingStack publishNoLandingStack = new PublishNoLandingStack(str);
            String stackId = publishNoLandingStack.stackId;
            Intrinsics.checkNotNullParameter(stackId, "stackId");
            if (!c505090Jke.a.containsKey(stackId)) {
                c505090Jke.a.put(stackId, new ArrayList());
                c505090Jke.b.put(stackId, new ArrayList());
                c505090Jke.c.put(stackId, Boolean.FALSE);
                c505090Jke.d++;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("initStackRecord stackId:");
                sb3.append(stackId);
                sb3.append(", active stacks:");
                sb3.append(c505090Jke.d);
                CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb3));
            }
            return publishNoLandingStack;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4 A[Catch: Exception -> 0x0100, TRY_LEAVE, TryCatch #0 {Exception -> 0x0100, blocks: (B:31:0x00ac, B:33:0x00c4), top: B:76:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean processActivityStack(boolean r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack.processActivityStack(boolean, kotlin.jvm.functions.Function1):boolean");
    }
}
