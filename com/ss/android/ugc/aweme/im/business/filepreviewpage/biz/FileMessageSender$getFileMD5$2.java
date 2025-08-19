package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C0IF4;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$getFileMD5$2", f = "FileMessageSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FileMessageSender$getFileMD5$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $fileUri;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$getFileMD5$2(String str, Context context, Continuation<? super FileMessageSender$getFileMD5$2> continuation) {
        super(2, continuation);
        this.$fileUri = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileMessageSender$getFileMD5$2 fileMessageSender$getFileMD5$2 = new FileMessageSender$getFileMD5$2(this.$fileUri, this.$context, continuation);
        fileMessageSender$getFileMD5$2.L$0 = obj;
        return fileMessageSender$getFileMD5$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Uri uri;
        String scheme;
        InputStream fileInputStream;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$fileUri;
            Context context = this.$context;
            try {
                uri = Uri.parse(str);
                scheme = uri.getScheme();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.biz.FileMessageSender$getFileMD5$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (scheme != null) {
                int iHashCode = scheme.hashCode();
                if (iHashCode != 3143036) {
                    if (iHashCode == 951530617 && scheme.equals(MiPushMessage.KEY_CONTENT)) {
                        fileInputStream = new ParcelFileDescriptor.AutoCloseInputStream(context.getContentResolver().openFileDescriptor(uri, "r"));
                        objCreateFailure = C0IF4.LIZLLL(fileInputStream);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } else if (scheme.equals("file")) {
                    fileInputStream = new FileInputStream(new File(uri.getPath()));
                    objCreateFailure = C0IF4.LIZLLL(fileInputStream);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                String str2 = this.$fileUri;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to calculate md5: ");
                    sb.append(str2);
                    IMLog.LIZLLL("FileMessageSender", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str3 = (String) objCreateFailure;
                if (str3 == null || !(!StringsKt__StringsKt.isBlank(str3))) {
                    return null;
                }
                return str3;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unsupport uri:");
            sb2.append(str);
            throw new RuntimeException(StringBuilderCache.release(sb2));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
