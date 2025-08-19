package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C529510Kiw;
import com.GlobalProxyLancet;
import com.bytedance.im.core.internal.utils.EnumTypeAdapterFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.ExtraMapTypeAdapterFactory;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.BooleanDefaultFalseAdapter;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.IntegerDefaultZeroAdater;
import com.ss.android.ugc.aweme.im.sdk.utils.gson.JSONObjectAdapter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class MemoryStorageHelper {
    public static final /* synthetic */ int LJFF = 0;
    public volatile String LIZ;
    public volatile Keva LIZIZ;
    public final Mutex LIZJ = MutexKt.Mutex$default(false, 1, null);
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MemoryStorageHelper$extraFieldGson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$extraFieldGson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
            Class cls = Boolean.TYPE;
            gsonBuilder.registerTypeAdapter(cls, new BooleanDefaultFalseAdapter());
            gsonBuilder.registerTypeAdapter(cls, new BooleanDefaultFalseAdapter());
            gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDefaultZeroAdater());
            gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectAdapter());
            gsonBuilder.registerTypeAdapterFactory(new ExtraMapTypeAdapterFactory());
            Gson gsonCreate = gsonBuilder.create();
            Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
            return gsonCreate;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(187));

    public final Gson LIZJ() {
        return (Gson) this.LIZLLL.getValue();
    }

    public final ConcurrentMap<String, C529510Kiw> LIZLLL() {
        return (ConcurrentMap) this.LJ.getValue();
    }

    public final Keva LJI() {
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        Keva keva = this.LIZIZ;
        if (keva != null && Intrinsics.areEqual(this.LIZ, curUserId)) {
            return keva;
        }
        synchronized (this) {
            Keva keva2 = this.LIZIZ;
            if (keva2 != null && Intrinsics.areEqual(this.LIZ, curUserId)) {
                return keva2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_petai_memory_");
            sb.append(curUserId);
            Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
            this.LIZIZ = repo;
            this.LIZ = curUserId;
            Intrinsics.checkNotNullExpressionValue(repo, "also(...)");
            return repo;
        }
    }

    public final String LJIIJJI(String convShortId) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Keva kevaLJI = LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send_msg_encrypt_key_");
        sb.append(convShortId);
        return kevaLJI.getString(StringBuilderCache.release(sb), null);
    }

    public final String LJIIL(String convShortId) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Keva kevaLJI = LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_encrypt_key_");
        sb.append(convShortId);
        return kevaLJI.getString(StringBuilderCache.release(sb), null);
    }

    public final void LJIILLIIL(long j, String convShortId) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_ask_time_");
        sb.append(convShortId);
        LJI().storeLong(StringBuilderCache.release(sb), j);
    }

    public final long LJII(String convShortId, String uid) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_update_time_");
        sb.append(convShortId);
        sb.append('_');
        sb.append(uid);
        return LJI().getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean LJIIIIZZ(long j, boolean z) {
        String strValueOf = String.valueOf(j);
        if ((z && !LJIIIZ(strValueOf, "feature_enable_")) || !LJIIIZ(strValueOf, "pet_ai_switch_") || !LJIIIZ(strValueOf, "memory_switch_")) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ(String convShortId, String funcName) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Keva kevaLJI = LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(funcName);
        sb.append(convShortId);
        return kevaLJI.getBoolean(StringBuilderCache.release(sb), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            java.lang.String r7 = "petai_memory_conv_ids"
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$ensureMemoryConvIds$1
            if (r0 == 0) goto L30
            r8 = r11
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$ensureMemoryConvIds$1 r8 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$ensureMemoryConvIds$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L30
            int r2 = r2 - r1
            r8.label = r2
        L14:
            java.lang.Object r6 = r8.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r4 = 0
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L36
            java.lang.Object r3 = r8.L$2
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r2 = r8.L$1
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            java.lang.Object r10 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L30:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$ensureMemoryConvIds$1 r8 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$ensureMemoryConvIds$1
            r8.<init>(r9, r11)
            goto L14
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.bytedance.keva.Keva r2 = r9.LJI()
            kotlinx.coroutines.sync.Mutex r3 = r9.LIZJ
            r8.L$0 = r10
            r8.L$1 = r2
            r8.L$2 = r3
            r8.label = r0
            java.lang.Object r0 = r3.lock(r4, r8)
            if (r0 != r5) goto L56
            return r5
        L56:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L6e
            r0.<init>()     // Catch: java.lang.Throwable -> L6e
            java.util.Set r1 = r2.getStringSet(r7, r0)     // Catch: java.lang.Throwable -> L6e
            boolean r0 = r1.add(r10)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L68
            r2.storeStringSet(r7, r1)     // Catch: java.lang.Throwable -> L6e
        L68:
            r3.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6e:
            r0 = move-exception
            r3.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            java.lang.String r7 = "petai_memory_conv_ids"
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$removeMemoryConvIds$1
            if (r0 == 0) goto L30
            r8 = r11
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$removeMemoryConvIds$1 r8 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$removeMemoryConvIds$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L30
            int r2 = r2 - r1
            r8.label = r2
        L14:
            java.lang.Object r6 = r8.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r4 = 0
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L36
            java.lang.Object r3 = r8.L$2
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r2 = r8.L$1
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            java.lang.Object r10 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L30:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$removeMemoryConvIds$1 r8 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$removeMemoryConvIds$1
            r8.<init>(r9, r11)
            goto L14
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.bytedance.keva.Keva r2 = r9.LJI()
            kotlinx.coroutines.sync.Mutex r3 = r9.LIZJ
            r8.L$0 = r10
            r8.L$1 = r2
            r8.L$2 = r3
            r8.label = r0
            java.lang.Object r0 = r3.lock(r4, r8)
            if (r0 != r5) goto L56
            return r5
        L56:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L71
            r0.<init>()     // Catch: java.lang.Throwable -> L71
            java.util.Set r1 = r2.getStringSet(r7, r0)     // Catch: java.lang.Throwable -> L71
            boolean r0 = r1.contains(r10)     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L6b
            r1.remove(r10)     // Catch: java.lang.Throwable -> L71
            r2.storeStringSet(r7, r1)     // Catch: java.lang.Throwable -> L71
        L6b:
            r3.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L71:
            r0 = move-exception
            r3.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper.LJIILIIL(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIILJJIL(String convShortId, String funcName, boolean z) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Keva kevaLJI = LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(funcName);
        sb.append(convShortId);
        kevaLJI.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void LJIILL(String convShortId, String feature, long j) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Keva kevaLJI = LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(feature);
        sb.append(convShortId);
        kevaLJI.storeLong(StringBuilderCache.release(sb), j);
    }

    public static long LJIIJ(MemoryStorageHelper memoryStorageHelper, String convShortId, String feature) {
        memoryStorageHelper.getClass();
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Keva kevaLJI = memoryStorageHelper.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(feature);
        sb.append(convShortId);
        return kevaLJI.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final Object LIZ(String str, String str2, Continuation<? super Unit> continuation) {
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteMemory,shortId=");
        sb.append(str);
        sb.append(",source=");
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZLLL().remove(str);
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MemoryStorageHelper$deleteMemory$2(this, str, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public final void LJIIZILJ(long j, String convShortId, String uid) {
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_update_time_");
        sb.append(convShortId);
        sb.append('_');
        sb.append(uid);
        LJI().storeLong(StringBuilderCache.release(sb), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r13, boolean r14, boolean r15, kotlin.coroutines.Continuation<? super X.C529510Kiw> r16) {
        /*
            r12 = this;
            r3 = r16
            r7 = r13
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$getMemoryData$1
            r6 = r12
            if (r0 == 0) goto L64
            r4 = r3
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$getMemoryData$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$getMemoryData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L64
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L36
            if (r0 != r1) goto L6a
            java.lang.Object r7 = r4.L$1
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L2c:
            if (r3 == 0) goto L35
            java.util.concurrent.ConcurrentMap r0 = r0.LIZLLL()
            r0.put(r7, r3)
        L35:
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r3)
            java.util.concurrent.ConcurrentMap r0 = r6.LIZLLL()
            java.lang.Object r0 = r0.get(r7)
            if (r0 == 0) goto L44
            return r0
        L44:
            if (r14 == 0) goto L72
            r4.L$0 = r6
            r4.L$1 = r7
            r4.label = r1
            long r8 = android.os.SystemClock.elapsedRealtime()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$readMemoryFromDisk$2 r5 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$readMemoryFromDisk$2
            r11 = 0
            r10 = r15
            r5.<init>(r6, r7, r8, r10, r11)
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r3 != r2) goto L62
            return r2
        L62:
            r0 = r6
            goto L2c
        L64:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$getMemoryData$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper$getMemoryData$1
            r4.<init>(r6, r3)
            goto L16
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L72:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper.LJ(java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
