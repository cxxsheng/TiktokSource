package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$uploadFileToTos$2", f = "AigcAbilityServiceImpl.kt", i = {0, 0, 0}, l = {113}, m = "invokeSuspend", n = {"map", "startAuthKey", "startUpload"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$uploadFileToTos$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Unit> $callbackError;
    public final /* synthetic */ Function1<List<String>, Unit> $callbackSuccess;
    public final /* synthetic */ C0GFD $config;
    public final /* synthetic */ List<String> $filePath;
    public final /* synthetic */ long $startTime;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ AigcAbilityServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcAbilityServiceImpl$uploadFileToTos$2(C0GFD c0gfd, Function1<? super String, Unit> function1, AigcAbilityServiceImpl aigcAbilityServiceImpl, List<String> list, Function1<? super List<String>, Unit> function12, long j, Continuation<? super AigcAbilityServiceImpl$uploadFileToTos$2> continuation) {
        super(2, continuation);
        this.$config = c0gfd;
        this.$callbackError = function1;
        this.this$0 = aigcAbilityServiceImpl;
        this.$filePath = list;
        this.$callbackSuccess = function12;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$uploadFileToTos$2(this.$config, this.$callbackError, this.this$0, this.$filePath, this.$callbackSuccess, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f2 A[Catch: all -> 0x0221, TryCatch #0 {all -> 0x0221, blocks: (B:26:0x00e9, B:28:0x00f2, B:29:0x00f3, B:35:0x0106, B:37:0x010d, B:49:0x012c), top: B:148:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010d A[Catch: all -> 0x0221, TryCatch #0 {all -> 0x0221, blocks: (B:26:0x00e9, B:28:0x00f2, B:29:0x00f3, B:35:0x0106, B:37:0x010d, B:49:0x012c), top: B:148:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0148 A[Catch: all -> 0x021f, TRY_LEAVE, TryCatch #14 {all -> 0x021f, blocks: (B:52:0x0141, B:53:0x0148), top: B:176:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b2 A[Catch: all -> 0x0219, TryCatch #11 {all -> 0x0219, blocks: (B:64:0x0185, B:68:0x0194, B:69:0x0199, B:73:0x01a4, B:75:0x01b2, B:77:0x01b9, B:76:0x01b7), top: B:170:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b7 A[Catch: all -> 0x0219, TryCatch #11 {all -> 0x0219, blocks: (B:64:0x0185, B:68:0x0194, B:69:0x0199, B:73:0x01a4, B:75:0x01b2, B:77:0x01b9, B:76:0x01b7), top: B:170:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f5 A[Catch: all -> 0x0215, TryCatch #9 {all -> 0x0215, blocks: (B:93:0x020f, B:88:0x01e8, B:90:0x01f5, B:92:0x01fc, B:91:0x01fa), top: B:166:0x01e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01fa A[Catch: all -> 0x0215, TryCatch #9 {all -> 0x0215, blocks: (B:93:0x020f, B:88:0x01e8, B:90:0x01f5, B:92:0x01fc, B:91:0x01fa), top: B:166:0x01e8 }] */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$uploadFileToTos$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
