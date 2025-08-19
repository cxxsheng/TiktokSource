package com.oplus.pantanal.seedling.util;

import android.content.Context;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.intelligent.IIntelligent;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import com.oplus.pantanal.seedling.intent.IIntentManager;
import com.oplus.pantanal.seedling.intent.IIntentResultCallBack;
import com.oplus.pantanal.seedling.intent.a;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.update.e;
import com.oplus.pantanal.seedling.util.BaseTool;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SeedlingTool extends BaseTool implements ISeedlingDataUpdate, IIntelligent, IIntentManager {
    public static final SeedlingTool INSTANCE = new SeedlingTool();
    public static boolean initSdkOnCreate = true;

    @DebugMetadata(c = "com.oplus.pantanal.seedling.util.SeedlingTool", f = "SeedlingTool.kt", i = {0, 0, 0, 0}, l = {252}, m = "isServiceEnabled", n = {"context", "retryCount", "isEnable", "serviceType"}, s = {"L$0", "L$1", "L$2", "I$0"})
    public static final class a extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public int d;
        public /* synthetic */ Object e;
        public int g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return SeedlingTool.this.isServiceEnabled(null, 0, this);
        }
    }

    private final boolean getBooleanMetaValue(Context context, String str) {
        Object objCreateFailure;
        boolean z = false;
        try {
            z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), "com.oplus.pantanal.ums", 128).metaData.getBoolean(str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("getBooleanMetaValue error:", thM1869exceptionOrNullimpl));
        }
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBooleanMetaValue, key = ");
        sb.append(str);
        sb.append(", value = ");
        sb.append(z);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
        return z;
    }

    @JvmStatic
    public static final void setInitSdkOnCreate(boolean z) {
        initSdkOnCreate = z;
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInitSdkOnCreate initOnCreate=");
        sb.append(z);
        sb.append('}');
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
    }

    public final boolean getInitSdkOnCreate$seedling_support_liteRelease() {
        return initSdkOnCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00af A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:24:0x0081, B:26:0x00af, B:21:0x0068), top: B:46:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007e -> B:46:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isServiceEnabled(android.content.Context r10, int r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.SeedlingTool.isServiceEnabled(android.content.Context, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void registerResultCallBack(Context context, String[] actions) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actions, "actions");
        try {
            ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = com.oplus.pantanal.seedling.intent.a.c;
            a.b.LIZ().registerResultCallBack(context, actions);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("registerResultCallBack has error = ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public int sendSeedling(Context context, SeedlingIntent intent, IIntentResultCallBack iIntentResultCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = com.oplus.pantanal.seedling.intent.a.c;
        return a.b.LIZ().sendSeedling(context, intent, iIntentResultCallBack);
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    @Deprecated(message = "该方法不支持获取决策是否成功的状态，推荐使用sendSeedling方法", replaceWith = @ReplaceWith(expression = "sendSeedling(context,intent,callBack)", imports = {"com.oplus.pantanal.seedling.util.SeedlingTool.sendSeedling"}))
    public int sendSeedlings(Context context, List<SeedlingIntent> intents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intents, "intents");
        ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = com.oplus.pantanal.seedling.intent.a.c;
        return a.b.LIZ().sendSeedlings(context, intents);
    }

    public final void setInitSdkOnCreate$seedling_support_liteRelease(boolean z) {
        initSdkOnCreate = z;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void unRegisterResultCallBack(Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = com.oplus.pantanal.seedling.intent.a.c;
            a.b.LIZ().unRegisterResultCallBack(context);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("unRegisterResultCallBack has error = ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(card, "card");
        try {
            Lazy<com.oplus.pantanal.seedling.update.e> lazy = com.oplus.pantanal.seedling.update.e.g;
            e.b.LIZ().updateAllCardData(card, jSONObject, seedlingCardOptions);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("updateAllCardData error.msg=", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(card, "card");
        try {
            Lazy<com.oplus.pantanal.seedling.update.e> lazy = com.oplus.pantanal.seedling.update.e.g;
            e.b.LIZ().updateData(card, jSONObject, seedlingCardOptions);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("updateData error.msg=", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    public final HashMap<String, List<SeedlingCard>> getSeedlingCardMap() {
        Lazy<com.oplus.pantanal.seedling.update.e> lazy = com.oplus.pantanal.seedling.update.e.g;
        return e.b.LIZ().f.LIZ();
    }

    @JvmStatic
    public static final boolean isSupportFluidCloud(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseTool.Companion.getClass();
        if (!BaseTool.a.LIZ(context, null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "isSupportFluidCloud error, because isUserUnlocked is false");
            return false;
        }
        boolean zLIZIZ = BaseTool.a.LIZIZ(context, "isFluidCloudSupport", "is_fluid_cloud_support");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isSupportFluidCloud, isSupportFluidCloud = ", Boolean.valueOf(zLIZIZ)));
        return zLIZIZ;
    }

    @JvmStatic
    public static final boolean isSupportSeedlingCard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseTool.Companion.getClass();
        if (!BaseTool.a.LIZ(context, null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "isSupportSeedlingCard error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, "abnormalModeSupport")) {
            boolean zLIZIZ = BaseTool.a.LIZIZ(context, "isSeedlingSupport", "is_seedling_support");
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isSupportSeedlingCard, support = ", Boolean.valueOf(zLIZIZ)));
            return zLIZIZ;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, "isSeedlingCardSupport");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isSupportSeedlingCard, metaDataValue = ", Boolean.valueOf(booleanMetaValue)));
        return booleanMetaValue;
    }

    @JvmStatic
    public static final boolean isSupportSystemSendIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseTool.Companion.getClass();
        if (!BaseTool.a.LIZ(context, null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "isSupportSystemSendIntent error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, "abnormalModeSupport")) {
            boolean zLIZIZ = BaseTool.a.LIZIZ(context, "isSystemSendIntentSupport", "is_system_send_intent_support");
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isSupportSystemSendIntent, support = ", Boolean.valueOf(zLIZIZ)));
            return zLIZIZ;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, "isSeedlingIntentSupport");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isSupportSystemSendIntent, metaDataValue = ", Boolean.valueOf(booleanMetaValue)));
        return booleanMetaValue;
    }

    @Override // com.oplus.pantanal.seedling.intelligent.IIntelligent
    public void updateIntelligentData(Context context, IntelligentData data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getEventCode() != 20104 && (data.getBusinessData() != null || data.getSeedlingCardOptions() != null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "metis do not support deal with businessData or seedlingCardOptions when eventCode is not 20104");
        }
        Lazy<com.oplus.pantanal.seedling.intelligent.a> lazy = com.oplus.pantanal.seedling.intelligent.a.a;
        com.oplus.pantanal.seedling.intelligent.a.a.getValue().updateIntelligentData(context, data);
    }

    @JvmStatic
    public static final void isSupportFluidCloud(Context context, Function1<? super Boolean, Unit> callback) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AtomicBoolean atomicBoolean = com.oplus.pantanal.seedling.e.a.LIZ;
        if (com.oplus.pantanal.seedling.e.a.LIZ.compareAndSet(false, true)) {
            Logger.INSTANCE.i("UserUnlockManager", "init");
            ((List) com.oplus.pantanal.seedling.e.a.LIZIZ.getValue()).add(callback);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, com.oplus.pantanal.seedling.e.a.LIZJ, intentFilter);
        }
        BaseTool.Companion.getClass();
        if (!BaseTool.a.LIZ(context, null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "isSupportFluidCloud error, because isUserUnlocked is false");
            boolValueOf = Boolean.FALSE;
        } else {
            com.oplus.pantanal.seedling.e.a.LIZ(context);
            boolValueOf = Boolean.valueOf(isSupportFluidCloud(context));
        }
        callback.invoke(boolValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0071 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean queryServiceEnabled(android.content.Context r13, int r14) {
        /*
            r12 = this;
            r5 = 1
            java.lang.String[] r10 = new java.lang.String[r5]
            java.lang.String r1 = java.lang.Integer.toString(r14)
            r0 = 0
            r10[r0] = r1
            android.content.ContentResolver r6 = r13.getContentResolver()
            android.net.Uri r0 = com.oplus.pantanal.seedling.constants.Constants.LIZ
            android.net.Uri r7 = com.oplus.pantanal.seedling.constants.Constants.LIZIZ
            r8 = 0
            r9 = r8
            r11 = r8
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r6, r7, r8, r9, r10, r11)
            if (r6 == 0) goto L8f
            boolean r0 = r6.moveToFirst()
            if (r0 == 0) goto L8d
            java.lang.String r0 = "code"
            int r0 = r6.getColumnIndexOrThrow(r0)
            int r8 = r6.getInt(r0)
            java.lang.String r0 = "message"
            int r0 = r6.getColumnIndexOrThrow(r0)
            java.lang.String r7 = r6.getString(r0)
            java.lang.String r0 = "result"
            int r0 = r6.getColumnIndexOrThrow(r0)
            int r4 = r6.getInt(r0)
            com.oplus.pantanal.seedling.util.Logger r3 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isServiceEnabled "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = ",code="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ",isServiceOn="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "SEEDLING_SUPPORT_SDK(3000004)"
            r3.i(r2, r0)
            if (r5 != r8) goto L72
            if (r5 != r4) goto L72
        L6a:
            r6.close()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto L8f
            return r5
        L72:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isServiceEnabled false,"
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = ",message="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.i(r2, r0)
        L8d:
            r5 = 0
            goto L6a
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "cursor is null"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.SeedlingTool.queryServiceEnabled(android.content.Context, int):boolean");
    }
}
