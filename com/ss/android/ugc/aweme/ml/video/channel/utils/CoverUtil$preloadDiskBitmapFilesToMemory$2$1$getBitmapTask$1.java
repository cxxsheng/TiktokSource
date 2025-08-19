package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.C21331418Td;
import X.C2203141B4j;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1", f = "CoverUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ File $file;
    public final /* synthetic */ int $height;
    public final /* synthetic */ String $md5WHName;
    public final /* synthetic */ int $width;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1(File file, int i, int i2, String str, Continuation<? super CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$width = i;
        this.$height = i2;
        this.$md5WHName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1(this.$file, this.$width, this.$height, this.$md5WHName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                CoverUtil coverUtil = CoverUtil.LIZ;
                File file = this.$file;
                int i = this.$width;
                int i2 = this.$height;
                coverUtil.getClass();
                Bitmap bitmapLJ = CoverUtil.LJ(file, i, i2);
                Uri uri = Uri.parse(this.$md5WHName);
                if (bitmapLJ != null) {
                    z = true;
                } else {
                    z = false;
                }
                C2203141B4j.LIZJ(uri, z, System.currentTimeMillis() - jCurrentTimeMillis, null, "5", C21331418Td.LJ(), Boxing.boxInt(this.$width), Boxing.boxInt(this.$height), null, Boxing.boxInt(2), 264);
                return bitmapLJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil$preloadDiskBitmapFilesToMemory$2$1$getBitmapTask$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadCache,cache is error ");
                sb.append(e);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
