package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C0KV8;
import X.C19586211dJ;
import X.C525220Kc1;
import X.C525230Kc2;
import X.C525270Kc6;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader$start$1", f = "FileDownloader.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileDownloader$Downloader$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ FileDownloader.Downloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloader$Downloader$start$1(FileDownloader.Downloader downloader, Continuation<? super FileDownloader$Downloader$start$1> continuation) {
        super(2, continuation);
        this.this$0 = downloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloader$Downloader$start$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FileDownloader.Downloader downloader;
        String str;
        List<String> list;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                downloader = (FileDownloader.Downloader) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZIZ.setValue(new C525220Kc1(0));
            downloader = this.this$0;
            this.L$0 = downloader;
            this.label = 1;
            obj = downloader.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        downloader.LIZJ = (C525270Kc6) obj;
        FileDownloader.Downloader downloader2 = this.this$0;
        if (downloader2.LIZJ == null) {
            downloader2.LIZIZ(new Triple<>(Boxing.boxBoolean(false), Boxing.boxInt(-1000), "params error"));
            this.this$0.LIZIZ.setValue(new C525230Kc2("params error"));
        } else {
            FileManageUtil fileManageUtil = FileManageUtil.LIZ;
            Message message = downloader2.LIZ;
            fileManageUtil.getClass();
            File fileLIZLLL = FileManageUtil.LIZLLL(message);
            FileDownloader.Downloader downloader3 = this.this$0;
            C0KV8 download = PlatformAbility.LIZIZ.getDownload();
            C525270Kc6 c525270Kc6 = this.this$0.LIZJ;
            if (c525270Kc6 != null && (list = c525270Kc6.LIZLLL) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            } else {
                str = null;
            }
            C19586211dJ c19586211dJLIZIZ = download.LIZIZ(str);
            c19586211dJLIZIZ.LIZIZ.name(fileLIZLLL.getName());
            c19586211dJLIZIZ.LIZIZ.savePath(fileLIZLLL.getParent());
            c19586211dJLIZIZ.LIZIZ.monitorScene("im_file_message_download_from_im");
            c19586211dJLIZIZ.LIZIZ.subThreadListener(this.this$0.LJIIIIZZ);
            downloader3.LJII = c19586211dJLIZIZ.LJIILLIIL();
        }
        return Unit.INSTANCE;
    }
}
