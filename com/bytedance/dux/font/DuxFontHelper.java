package com.bytedance.dux.font;

import X.C1540640q5L;
import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes28.dex */
public final class DuxFontHelper {
    public static final DuxFontHelper INSTANCE = new DuxFontHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(87));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(44));
    public static final ConcurrentHashMap<String, SoftReference<Typeface>> LIZJ = new ConcurrentHashMap<>();
    public static final Set<String> LIZLLL = Collections.synchronizedSet(new HashSet());

    public interface Callback {
        void onFailed(Throwable th);

        void onSuccess(Typeface typeface);
    }

    public final String getAccessKey() {
        return (String) LIZIZ.getValue();
    }

    public final CoroutineScope getIoScope() {
        return (CoroutineScope) LIZ.getValue();
    }

    @DebugMetadata(c = "com.bytedance.dux.font.DuxFontHelper$getFont$2", f = "DuxFontHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.dux.font.DuxFontHelper$getFont$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Callback $callback;
        public final /* synthetic */ String $channel;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $fontName;
        public final /* synthetic */ long $timeout;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, String str, long j, Callback callback, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$channel = str;
            this.$timeout = j;
            this.$callback = callback;
            this.$fontName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$channel, this.$timeout, this.$callback, this.$fontName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
        
            if (r4.fetchFontsResource(r7.$timeout, r7.$channel) == false) goto L12;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                if (r0 != 0) goto Ldb
                kotlin.ResultKt.throwOnFailure(r8)
                r6 = 0
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lba
                android.content.Context r0 = r7.$context     // Catch: java.lang.Throwable -> Lba
                java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)     // Catch: java.lang.Throwable -> Lba
                java.lang.String r0 = r0.getCanonicalPath()     // Catch: java.lang.Throwable -> Lba
                r1.append(r0)     // Catch: java.lang.Throwable -> Lba
                java.lang.String r0 = "/offlineX/"
                r1.append(r0)     // Catch: java.lang.Throwable -> Lba
                java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lba
                X.0q5L r5 = new X.0q5L     // Catch: java.lang.Throwable -> Lba
                android.content.Context r2 = r7.$context     // Catch: java.lang.Throwable -> Lba
                com.bytedance.dux.font.DuxFontHelper r4 = com.bytedance.dux.font.DuxFontHelper.INSTANCE     // Catch: java.lang.Throwable -> Lba
                java.lang.String r1 = r4.getAccessKey()     // Catch: java.lang.Throwable -> Lba
                java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> Lba
                r0.<init>(r3)     // Catch: java.lang.Throwable -> Lba
                r5.<init>(r2, r0, r1)     // Catch: java.lang.Throwable -> Lba
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = r7.$channel     // Catch: java.lang.Throwable -> Lb8
                r1.append(r0)     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> Lb8
                r1.append(r0)     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lb8
                boolean r0 = r4.isChannelExist(r5, r3)     // Catch: java.lang.Throwable -> Lb8
                if (r0 != 0) goto L75
                java.util.Set<java.lang.String> r1 = com.bytedance.dux.font.DuxFontHelper.LIZLLL     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = r7.$channel     // Catch: java.lang.Throwable -> Lb8
                boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> Lb8
                if (r0 != 0) goto L63
                java.lang.String r2 = r7.$channel     // Catch: java.lang.Throwable -> Lb8
                long r0 = r7.$timeout     // Catch: java.lang.Throwable -> Lb8
                boolean r0 = r4.fetchFontsResource(r0, r2)     // Catch: java.lang.Throwable -> Lb8
                if (r0 != 0) goto L75
            L63:
                com.bytedance.dux.font.DuxFontHelper$Callback r2 = r7.$callback     // Catch: java.lang.Throwable -> Lb8
                java.lang.Exception r1 = new java.lang.Exception     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = "[DuxFont] Channel not exist."
                r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb8
                r2.onFailed(r1)     // Catch: java.lang.Throwable -> Lb8
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb8
                r5.LIZJ()
                return r0
            L75:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb8
                r1.append(r3)     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = r7.$fontName     // Catch: java.lang.Throwable -> Lb8
                r1.append(r0)     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = r5.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lb8
                android.graphics.Typeface r3 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(r0)     // Catch: java.lang.Throwable -> Lb8
                android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT     // Catch: java.lang.Throwable -> Lb8
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)     // Catch: java.lang.Throwable -> Lb8
                r0 = r0 ^ 1
                if (r0 == 0) goto Lab
                if (r3 == 0) goto Lab
                com.bytedance.dux.font.DuxFontHelper$Callback r0 = r7.$callback     // Catch: java.lang.Throwable -> Lb8
                r0.onSuccess(r3)     // Catch: java.lang.Throwable -> Lb8
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.SoftReference<android.graphics.Typeface>> r2 = com.bytedance.dux.font.DuxFontHelper.LIZJ     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r1 = r7.$fontName     // Catch: java.lang.Throwable -> Lb8
                java.lang.ref.SoftReference r0 = new java.lang.ref.SoftReference     // Catch: java.lang.Throwable -> Lb8
                r0.<init>(r3)     // Catch: java.lang.Throwable -> Lb8
                r2.put(r1, r0)     // Catch: java.lang.Throwable -> Lb8
                goto Lce
            Lab:
                com.bytedance.dux.font.DuxFontHelper$Callback r2 = r7.$callback     // Catch: java.lang.Throwable -> Lb8
                java.lang.Exception r1 = new java.lang.Exception     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r0 = "[DuxFont] Get null."
                r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb8
                r2.onFailed(r1)     // Catch: java.lang.Throwable -> Lb8
                goto Lce
            Lb8:
                r4 = move-exception
                goto Lbc
            Lba:
                r4 = move-exception
                r5 = r6
            Lbc:
                java.lang.String r3 = "c.b.du.fon.DuxFontHelper$getFont$2"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Ld4
                com.bytedance.dux.font.DuxFontHelper$Callback r0 = r7.$callback     // Catch: java.lang.Throwable -> Ld4
                r0.onFailed(r4)     // Catch: java.lang.Throwable -> Ld4
                if (r5 == 0) goto Ld1
            Lce:
                r5.LIZJ()
            Ld1:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Ld4:
                r0 = move-exception
                if (r5 == 0) goto Lda
                r5.LIZJ()
            Lda:
                throw r0
            Ldb:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.font.DuxFontHelper.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final boolean isChannelExist(C1540640q5L c1540640q5L, String str) {
        try {
            return c1540640q5L.LIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.du.fon.dux8", "ischa2exi1", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            return false;
        }
    }

    public final boolean fetchFontsResource(long j, final String str) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        System.currentTimeMillis();
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(getAccessKey());
        if (geckoClientFromRegister == null) {
            return false;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CheckRequestBodyModel.TargetChannel(str));
        map.put(getAccessKey(), arrayList);
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setChannelUpdatePriority(3);
        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0tfU
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateStart(UpdatePackage updatePackage) {
                DuxFontHelper.LIZLLL.add(str);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                booleanRef.element = false;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j2) {
                booleanRef.element = true;
                countDownLatch.countDown();
            }
        });
        geckoClientFromRegister.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
        countDownLatch.await(j, TimeUnit.MILLISECONDS);
        return booleanRef.element;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0093: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:50725011), block:B:26:0x0093 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Typeface getFontSync(android.content.Context r8, java.lang.String r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "fontName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.SoftReference<android.graphics.Typeface>> r2 = com.bytedance.dux.font.DuxFontHelper.LIZJ
            java.lang.Object r0 = r2.get(r9)
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0
            if (r0 == 0) goto L22
            java.lang.Object r0 = r0.get()
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L22
            return r0
        L22:
            r6 = 0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r8)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.lang.String r0 = r0.getCanonicalPath()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            r1.append(r0)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.lang.String r0 = "/offlineX/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            X.0q5L r5 = new X.0q5L     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.lang.String r1 = r7.getAccessKey()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            r5.<init>(r8, r0, r1)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r1.append(r10)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r1.append(r0)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r1.append(r9)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            java.lang.String r0 = r5.LIZIZ(r0)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            android.graphics.Typeface r1 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(r0)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r0 = r0 ^ 1
            if (r0 != 0) goto L6f
            r1 = r6
        L6f:
            java.lang.ref.SoftReference r0 = new java.lang.ref.SoftReference     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r0.<init>(r1)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r2.put(r9, r0)     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L92
            r5.LIZJ()
            return r1
        L7b:
            r4 = move-exception
            goto L81
        L7d:
            r0 = move-exception
            goto L94
        L7f:
            r4 = move-exception
            r5 = r6
        L81:
            java.lang.String r3 = "c.b.du.fon.dux8"
            java.lang.String r2 = "gfonsy"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L92
            if (r5 == 0) goto L91
            r5.LIZJ()
        L91:
            return r6
        L92:
            r0 = move-exception
            r6 = r5
        L94:
            if (r6 == 0) goto L99
            r6.LIZJ()
        L99:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.font.DuxFontHelper.getFontSync(android.content.Context, java.lang.String, java.lang.String):android.graphics.Typeface");
    }

    public final Job getFont(Context context, String fontName, Callback callback, String channel, long j) {
        Typeface typeface;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(channel, "channel");
        SoftReference<Typeface> softReference = LIZJ.get(fontName);
        if (softReference != null && (typeface = softReference.get()) != null) {
            callback.onSuccess(typeface);
            return null;
        }
        return BuildersKt__Builders_commonKt.launch$default(getIoScope(), null, null, new AnonymousClass2(context, channel, j, callback, fontName, null), 3, null);
    }
}
