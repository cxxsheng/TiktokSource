package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil$openFileByThirdApp$1", f = "FileManageUtil.kt", i = {0}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class FileManageUtil$openFileByThirdApp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ FileContent $fileContent;
    public final /* synthetic */ String $filePath;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileManageUtil$openFileByThirdApp$1(String str, FileContent fileContent, Activity activity, Continuation<? super FileManageUtil$openFileByThirdApp$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$fileContent = fileContent;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileManageUtil$openFileByThirdApp$1 fileManageUtil$openFileByThirdApp$1 = new FileManageUtil$openFileByThirdApp$1(this.$filePath, this.$fileContent, this.$activity, continuation);
        fileManageUtil$openFileByThirdApp$1.L$0 = obj;
        return fileManageUtil$openFileByThirdApp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            Object obj2 = this.L$0;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            FileManageUtil$openFileByThirdApp$1$shareFile$1 fileManageUtil$openFileByThirdApp$1$shareFile$1 = new FileManageUtil$openFileByThirdApp$1$shareFile$1(this.$filePath, this.$fileContent, null);
            this.L$0 = obj2;
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, fileManageUtil$openFileByThirdApp$1$shareFile$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        File file = (File) objWithContext;
        if (file != null && file.isFile() && file.exists()) {
            Activity activity = this.$activity;
            try {
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilesKt__UtilsKt.getExtension(file));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.getPackageName());
                sb.append(".im_file");
                Uri uriForFile = FileProvider.getUriForFile(activity, StringBuilderCache.release(sb), file);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriForFile, mimeTypeFromExtension);
                intent.addFlags(1);
                intent.addFlags(268435456);
                Intent intentCreateChooser = Intent.createChooser(intent, activity.getString(R.string.__res_0x7f113fc9));
                Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
                AppJumpEntry.startActivity(activity, intentCreateChooser, (Cert) TokenCert.Companion.with("bpea-im_file_open_by_third_party"));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.biz.FileManageUtil$openFileByThirdApp$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Activity activity2 = this.$activity;
            String str = this.$filePath;
            FileContent fileContent = this.$fileContent;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity2, activity2.getString(R.string.__res_0x7f113fb5), null, null, 0, false, null, false, 252, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed to open file by share ");
                sb2.append(str);
                sb2.append(' ');
                sb2.append(fileContent);
                IMLog.LIZLLL("FileManageUtil", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
            }
        }
        return Unit.INSTANCE;
    }
}
