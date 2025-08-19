package com.ss.android.ugc.aweme.album.api.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$2", f = "ExtractMusicChosenResultImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ExtractMusicChosenResultImpl$getFileName$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $menu;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractMusicChosenResultImpl$getFileName$2(String str, Continuation<? super ExtractMusicChosenResultImpl$getFileName$2> continuation) {
        super(2, continuation);
        this.$menu = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExtractMusicChosenResultImpl$getFileName$2(this.$menu, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            SimpleDateFormat.getDateInstance();
            StringBuilder sb = new StringBuilder();
            sb.append(this.$menu);
            sb.append("提取音乐");
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) sb);
            int i = 1;
            sb2.append(1);
            sb2.append(".m4a");
            File file = new File(StringBuilderCache.release(sb2));
            while (file.exists()) {
                i++;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((Object) sb);
                sb3.append(i);
                sb3.append(".m4a");
                file = new File(StringBuilderCache.release(sb3));
            }
            sb.append(i);
            return sb.toString();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
