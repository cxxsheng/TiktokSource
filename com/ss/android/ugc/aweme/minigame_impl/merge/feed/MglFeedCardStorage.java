package com.ss.android.ugc.aweme.minigame_impl.merge.feed;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS86S1000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MglFeedCardStorage implements IMglFeedCardStorage {
    public static final MglFeedCardStorage LIZ = new MglFeedCardStorage();
    public static final SharedPreferences LIZIZ = ((BdpKVStorageService) BdpManager.getInst().getService(BdpKVStorageService.class)).getKVStorage(BdpBaseApp.getApplication(), "mgl_feed_card_storage");

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final void clear() {
        SharedPreferences storage = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(storage, "storage");
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(46);
        SharedPreferences.Editor editorEdit = storage.edit();
        Intrinsics.checkNotNull(editorEdit);
        aFLambdaS393S0000000_35.invoke(editorEdit);
        editorEdit.apply();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences storage = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(storage, "storage");
        ALambdaS86S1000000_35 aLambdaS86S1000000_35 = new ALambdaS86S1000000_35(key, 2);
        SharedPreferences.Editor editorEdit = storage.edit();
        Intrinsics.checkNotNull(editorEdit);
        aLambdaS86S1000000_35.invoke(editorEdit);
        editorEdit.apply();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Boolean) LIZ(key, Boolean.valueOf(z))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final float getFloat(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) LIZ(key, Float.valueOf(f))).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) LIZ(key, Integer.valueOf(i))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) LIZ(key, Long.valueOf(j))).longValue();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        return (String) LIZ(key, str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final <T> void put(String key, T t2) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences storage = LIZIZ;
            Intrinsics.checkNotNullExpressionValue(storage, "storage");
            ALambdaS132S1100000_6 aLambdaS132S1100000_6 = new ALambdaS132S1100000_6((Object) t2, key, (String) 22);
            SharedPreferences.Editor editorEdit = storage.edit();
            Intrinsics.checkNotNull(editorEdit);
            aLambdaS132S1100000_6.invoke(editorEdit);
            editorEdit.apply();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.mgl4", "pu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call put failed msg: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            ALog.e("MglFeedCardStorage", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardStorage
    public final <T> void update(String key, T t2) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            MglFeedCardStorage mglFeedCardStorage = LIZ;
            ALog.d("MglFeedCardStorage", "call update key: " + key + " oldValue: " + LIZ(key, t2) + " newValue: " + t2);
            mglFeedCardStorage.put(key, t2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.mgl4", "u", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("MglFeedCardStorage", "call update failed key: " + key + "  msg: " + thM1869exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(java.lang.String r6, java.lang.Object r7) {
        /*
            java.lang.String r3 = "this type: "
            boolean r0 = r7 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L19
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage.LIZIZ     // Catch: java.lang.Throwable -> L87
            r0 = r7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L87
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L87
            int r0 = r1.getInt(r6, r0)     // Catch: java.lang.Throwable -> L87
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L87
            goto L68
        L19:
            boolean r0 = r7 instanceof java.lang.Float     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L2f
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage.LIZIZ     // Catch: java.lang.Throwable -> L87
            r0 = r7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L87
            float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L87
            float r0 = r1.getFloat(r6, r0)     // Catch: java.lang.Throwable -> L87
            java.lang.Float r5 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L87
            goto L68
        L2f:
            boolean r0 = r7 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L45
            android.content.SharedPreferences r2 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage.LIZIZ     // Catch: java.lang.Throwable -> L87
            r0 = r7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L87
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L87
            long r0 = r2.getLong(r6, r0)     // Catch: java.lang.Throwable -> L87
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L87
            goto L68
        L45:
            boolean r0 = r7 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L5b
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage.LIZIZ     // Catch: java.lang.Throwable -> L87
            r0 = r7
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L87
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L87
            boolean r0 = r1.getBoolean(r6, r0)     // Catch: java.lang.Throwable -> L87
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L87
            goto L68
        L5b:
            boolean r0 = r7 instanceof java.lang.String     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L70
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage.LIZIZ     // Catch: java.lang.Throwable -> L87
            r0 = r7
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L87
            java.lang.String r5 = r1.getString(r6, r0)     // Catch: java.lang.Throwable -> L87
        L68:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6e
            goto L9b
        L6e:
            r4 = move-exception
            goto L89
        L70:
            java.lang.Exception r2 = new java.lang.Exception     // Catch: java.lang.Throwable -> L87
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L87
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L87
            r1.append(r7)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = " is not support!!!"
            r1.append(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L87
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L87
            throw r2     // Catch: java.lang.Throwable -> L87
        L87:
            r4 = move-exception
            r5 = r7
        L89:
            java.lang.String r3 = "c.s.a.u.aw.min3.me.f.mgl4"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L9b:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto Lc8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "call get failed key: "
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = " value: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " msg: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "MglFeedCardStorage"
            com.ss.android.agilelogger.ALog.e(r0, r1)
        Lc8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage.LIZ(java.lang.String, java.lang.Object):java.lang.Object");
    }
}
