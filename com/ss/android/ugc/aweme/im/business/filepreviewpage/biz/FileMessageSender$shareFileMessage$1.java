package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C1723450uqC;
import X.C1724660us9;
import X.C1740710vI2;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C579600MhX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$shareFileMessage$1", f = "FileMessageSender.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FileMessageSender$shareFileMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ FileContent $fileContent;
    public final /* synthetic */ C1724660us9 $mobParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$shareFileMessage$1(String str, FileContent fileContent, C1724660us9 c1724660us9, Continuation<? super FileMessageSender$shareFileMessage$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$fileContent = fileContent;
        this.$mobParams = c1724660us9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileMessageSender$shareFileMessage$1(this.$conversationId, this.$fileContent, this.$mobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zLIZIZ;
        Object objCreateFailure;
        Object objLIZJ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.$conversationId);
            if (conversationLJII != null) {
                zLIZIZ = SettingsFileMessageConfig.LIZIZ(conversationLJII.getConversationType());
            } else {
                zLIZIZ = false;
            }
            Object obj2 = null;
            if (zLIZIZ) {
                FileMessageSender fileMessageSender = FileMessageSender.LIZ;
                String str = this.$conversationId;
                FileContent fileContent = this.$fileContent;
                C1724660us9 c1724660us9 = this.$mobParams;
                this.label = 1;
                fileMessageSender.getClass();
                if (fileContent.isAllSet()) {
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = str;
                    c1743650vMmLIZIZ.LJIIJ(fileContent);
                    c1743650vMmLIZIZ.LJI(c1724660us9);
                    c1743650vMmLIZIZ.LJII();
                    IMLog.e("FileMessageSender", "doShareFile: all set just send ");
                    objLIZJ = Unit.INSTANCE;
                } else {
                    try {
                        String name = fileContent.getName();
                        Intrinsics.checkNotNull(name);
                        String format = fileContent.getFormat();
                        Intrinsics.checkNotNull(format);
                        long fileSize = fileContent.getFileSize();
                        String externalStorageUri = fileContent.getExternalStorageUri();
                        Intrinsics.checkNotNull(externalStorageUri);
                        objCreateFailure = new C579600MhX(name, format, fileSize, externalStorageUri, fileContent.getOriginMD5());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.biz.fil58", "doshfi", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        IMLog.LIZLLL("FileMessageSender", "doShareFile: failed to get file item", thM1869exceptionOrNullimpl);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj2 = objCreateFailure;
                    }
                    C579600MhX c579600MhX = (C579600MhX) obj2;
                    if (c579600MhX == null || (objLIZJ = FileMessageSender.LIZ.LIZJ(C1740710vI2.LIZJ(), str, c579600MhX, c1724660us9, this)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objLIZJ = Unit.INSTANCE;
                    }
                }
                if (objLIZJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                FileMessageSender fileMessageSender2 = FileMessageSender.LIZ;
                String str2 = this.$conversationId;
                C1724660us9 c1724660us92 = this.$mobParams;
                fileMessageSender2.getClass();
                C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ2.LIZ.LIZIZ = str2;
                TextContent textContent = new TextContent();
                textContent.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113fc4));
                c1743650vMmLIZIZ2.LJIIJ(textContent);
                c1743650vMmLIZIZ2.LIZ.LJIIIZ = 0;
                c1743650vMmLIZIZ2.LJI(c1724660us92);
                c1743650vMmLIZIZ2.LJII();
            }
        }
        return Unit.INSTANCE;
    }
}
