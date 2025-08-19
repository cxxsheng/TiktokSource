package com.ss.android.ugc.aweme.download;

import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$2", f = "DownloadImageManager.kt", i = {0, 0, 0, 1}, l = {89, 101}, m = "invokeSuspend", n = {"ImageUrlStruct", "index$iv", "index", "index$iv"}, s = {"L$4", "I$0", "I$1", "I$0"})
/* loaded from: classes11.dex */
public final class DownloadImageManager$startDownload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Integer, String, Unit> $action;
    public final /* synthetic */ List<ImageEditBean> $imageAlbumItems;
    public final /* synthetic */ List<ImageUrlStruct> $images;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ DownloadImageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DownloadImageManager$startDownload$2(List<ImageUrlStruct> list, DownloadImageManager downloadImageManager, List<ImageEditBean> list2, Function2<? super Integer, ? super String, Unit> function2, Continuation<? super DownloadImageManager$startDownload$2> continuation) {
        super(2, continuation);
        this.$images = list;
        this.this$0 = downloadImageManager;
        this.$imageAlbumItems = list2;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadImageManager$startDownload$2(this.$images, this.this$0, this.$imageAlbumItems, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x002a, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0123 -> B:7:0x0029). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0126 -> B:8:0x002a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
