package com.ss.android.ugc.aweme.ml.video.channel.utils;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil$readFileToBitmapIntoImageView$1", f = "CoverUtil.kt", i = {0, 0}, l = {138}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "startTime"}, s = {"L$5", "J$0"})
/* loaded from: classes45.dex */
public final class CoverUtil$readFileToBitmapIntoImageView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ ImageView $itemView;
    public final /* synthetic */ String $md5Name;
    public final /* synthetic */ Integer $showOrder;
    public final /* synthetic */ String $url;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverUtil$readFileToBitmapIntoImageView$1(Aweme aweme, String str, String str2, Integer num, ImageView imageView, Continuation<? super CoverUtil$readFileToBitmapIntoImageView$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$md5Name = str;
        this.$url = str2;
        this.$showOrder = num;
        this.$itemView = imageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoverUtil$readFileToBitmapIntoImageView$1 coverUtil$readFileToBitmapIntoImageView$1 = new CoverUtil$readFileToBitmapIntoImageView$1(this.$aweme, this.$md5Name, this.$url, this.$showOrder, this.$itemView, continuation);
        coverUtil$readFileToBitmapIntoImageView$1.L$0 = obj;
        return coverUtil$readFileToBitmapIntoImageView$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:15:0x006d, B:16:0x0070, B:17:0x0072, B:23:0x0093, B:28:0x00a4, B:29:0x00ac, B:33:0x00ba, B:35:0x00cb, B:37:0x00da, B:9:0x0043, B:11:0x0054), top: B:42:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:15:0x006d, B:16:0x0070, B:17:0x0072, B:23:0x0093, B:28:0x00a4, B:29:0x00ac, B:33:0x00ba, B:35:0x00cb, B:37:0x00da, B:9:0x0043, B:11:0x0054), top: B:42:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da A[Catch: all -> 0x010c, TRY_LEAVE, TryCatch #0 {all -> 0x010c, blocks: (B:15:0x006d, B:16:0x0070, B:17:0x0072, B:23:0x0093, B:28:0x00a4, B:29:0x00ac, B:33:0x00ba, B:35:0x00cb, B:37:0x00da, B:9:0x0043, B:11:0x0054), top: B:42:0x000b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil$readFileToBitmapIntoImageView$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
