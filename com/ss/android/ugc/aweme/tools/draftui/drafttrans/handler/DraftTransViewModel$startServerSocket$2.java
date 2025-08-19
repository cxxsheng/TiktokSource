package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C0HOR;
import android.net.TrafficStats;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.net.ServerSocket;
import java.security.InvalidParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startServerSocket$2", f = "DraftTransViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$startServerSocket$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends String>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$startServerSocket$2(DraftTransViewModel draftTransViewModel, Continuation<? super DraftTransViewModel$startServerSocket$2> continuation) {
        super(2, continuation);
        this.this$0 = draftTransViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftTransViewModel$startServerSocket$2 draftTransViewModel$startServerSocket$2 = new DraftTransViewModel$startServerSocket$2(this.this$0, continuation);
        draftTransViewModel$startServerSocket$2.L$0 = obj;
        return draftTransViewModel$startServerSocket$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Integer, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        int localPort;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            this.this$0.o = true;
            this.this$0.sl1();
            this.this$0.rl1();
            if (Cipher.getMaxAllowedKeyLength("AES") >= 256) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                keyGenerator.init(256);
                SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
                Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
                String algorithm = secretKeyGenerateKey.getAlgorithm();
                Intrinsics.checkNotNullExpressionValue(algorithm, "getAlgorithm(...)");
                String upperCase = algorithm.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, "AES")) {
                    byte[] byteArray = secretKeyGenerateKey.getEncoded();
                    Intrinsics.checkNotNull(byteArray);
                    Intrinsics.checkNotNullParameter(byteArray, "byteArray");
                    StringBuilder sb = new StringBuilder();
                    for (byte b : byteArray) {
                        sb.append(new String(new char[]{Character.forDigit((b >> 4) & 15, 16), Character.forDigit(b & 15, 16)}));
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    DraftTransViewModel draftTransViewModel = this.this$0;
                    synchronized (obj2) {
                        draftTransViewModel.v = C0HOR.LIZIZ(secretKeyGenerateKey, true);
                        draftTransViewModel.w = C0HOR.LIZIZ(secretKeyGenerateKey, false);
                        TrafficStats.setThreadStatsTag((int) ThreadMethodProxy.currentThread().getId());
                        ServerSocket serverSocket = new ServerSocket(0);
                        serverSocket.setSoTimeout(60000);
                        Cipher cipher = draftTransViewModel.v;
                        Intrinsics.checkNotNull(cipher);
                        Cipher cipher2 = draftTransViewModel.w;
                        Intrinsics.checkNotNull(cipher2);
                        draftTransViewModel.xl1(serverSocket, cipher, cipher2, false, DraftTransStage.IDLE, new ALambdaS860S0100000_29(draftTransViewModel, 784));
                        draftTransViewModel.u = serverSocket;
                    }
                    ServerSocket serverSocket2 = this.this$0.u;
                    if (serverSocket2 != null) {
                        localPort = serverSocket2.getLocalPort();
                    } else {
                        localPort = -1;
                    }
                    return new Pair(Boxing.boxInt(localPort), string);
                }
                throw new IllegalArgumentException("Not an AES key");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Key size of ");
            sb2.append(256);
            sb2.append(" not supported in this runtime");
            throw new InvalidParameterException(StringBuilderCache.release(sb2));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
