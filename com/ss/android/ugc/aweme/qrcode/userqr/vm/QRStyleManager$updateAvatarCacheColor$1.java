package com.ss.android.ugc.aweme.qrcode.userqr.vm;

import O.O;
import X.C0LXU;
import X.C1406390mao;
import X.C2227308hI;
import X.InterfaceC1406400map;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.data.AvatarInfo;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager$updateAvatarCacheColor$1", f = "QRStyleManager.kt", i = {}, l = {116, 126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class QRStyleManager$updateAvatarCacheColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<AvatarInfo, Unit> $callback;
    public final /* synthetic */ UrlModel $thumb;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public QRStyleManager$updateAvatarCacheColor$1(UrlModel urlModel, Function1<? super AvatarInfo, Unit> function1, Continuation<? super QRStyleManager$updateAvatarCacheColor$1> continuation) {
        super(2, continuation);
        this.$thumb = urlModel;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QRStyleManager$updateAvatarCacheColor$1(this.$thumb, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager$updateAvatarCacheColor$1$2", f = "QRStyleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager$updateAvatarCacheColor$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AvatarInfo $avatar;
        public final /* synthetic */ Function1<AvatarInfo, Unit> $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super AvatarInfo, Unit> function1, AvatarInfo avatarInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$avatar = avatarInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$avatar, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<AvatarInfo, Unit> function1 = this.$callback;
                if (function1 != null) {
                    function1.invoke(this.$avatar);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.userqr.vm.QRStyleManager$updateAvatarCacheColor$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            UrlModel urlModel = this.$thumb;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            InterfaceC1406400map interfaceC1406400map = new InterfaceC1406400map() { // from class: X.091Z
                @Override // X.InterfaceC1406400map
                public final void LIZ(int i2, int i3) {
                    if (!cancellableContinuationImpl.isCancelled()) {
                        CancellableContinuation<Pair<String, String>> cancellableContinuation = cancellableContinuationImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(Integer.toHexString(i2));
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('#');
                        sb2.append(Integer.toHexString(i3));
                        Pair pair = TuplesKt.to(strRelease, StringBuilderCache.release(sb2));
                        Result.m1866constructorimpl(pair);
                        cancellableContinuation.resumeWith(pair);
                    }
                }
            };
            Runnable runnable = new Runnable() { // from class: X.02ST
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CancellableContinuation<Pair<String, String>> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure2 = ResultKt.createFailure(new RuntimeException("parse color failed"));
                    Result.m1866constructorimpl(objCreateFailure2);
                    cancellableContinuation.resumeWith(objCreateFailure2);
                }
            };
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.with(applicationContext);
            lightenImageRequestBuilderLoad.callerId("url2color");
            lightenImageRequestBuilderLoad.loadBitmap(new C1406390mao(interfaceC1406400map, runnable));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objCreateFailure = (Pair) obj;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Pair pair = (Pair) objCreateFailure;
        if (pair == null) {
            pair = TuplesKt.to("", "");
        }
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        RelationLog.i("qr_log", O.C("updateAvatarCacheColor, ", str, ", ", str2));
        if (str.length() <= 0) {
            z = false;
        }
        if (z) {
            AvatarInfo avatarInfo = new AvatarInfo();
            avatarInfo.setAvatarThumb(this.$thumb);
            avatarInfo.setBgColor(str);
            avatarInfo.setQrColor(str2);
            C0LXU.LIZLLL().storeString("avatar_info", FormatExtensionKtKt.toJSONString(avatarInfo));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, avatarInfo, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
