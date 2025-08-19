package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0TYY;
import X.C1G59;
import X.C2268221DjV;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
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
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$launchCompileJob$1", f = "ShareMsgTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareMsgTask$launchCompileJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $compileKey;
    public final /* synthetic */ Continuation<String> $cont;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ InfiniPackData $data;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ShareMsgTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareMsgTask$launchCompileJob$1(String str, CreationData creationData, ShareMsgTask shareMsgTask, InfiniPackData infiniPackData, Continuation<? super String> continuation, Continuation<? super ShareMsgTask$launchCompileJob$1> continuation2) {
        super(2, continuation2);
        this.$compileKey = str;
        this.$creationData = creationData;
        this.this$0 = shareMsgTask;
        this.$data = infiniPackData;
        this.$cont = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareMsgTask$launchCompileJob$1 shareMsgTask$launchCompileJob$1 = new ShareMsgTask$launchCompileJob$1(this.$compileKey, this.$creationData, this.this$0, this.$data, this.$cont, continuation);
        shareMsgTask$launchCompileJob$1.L$0 = obj;
        return shareMsgTask$launchCompileJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===> compile launch, key: ");
            sb.append(this.$compileKey);
            C1G59.LIZLLL(sendMsg, "infini_send_msg", StringBuilderCache.release(sb));
            String creationId = this.$creationData.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId);
            ShareMsgTask shareMsgTask = this.this$0;
            InfiniPackData infiniPackData = this.$data;
            CreationData creationData = this.$creationData;
            Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
            final C0TYY c0tyy = new C0TYY(creationId, infiniPackData, creationData, InfiniPackDataReviewerExtKt.LJJIL(infiniPackData), false, 48);
            ((ArrayList) shareMsgTask.q).add(c0tyy);
            c0tyy.LJIIL(12);
            c0tyy.LIZLLL(new INLEListenerCommon() { // from class: X.0Kms
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i, long j, float f, String str2) {
                    if (i == 4116) {
                        c0tyy.LJIILJJIL();
                    }
                }
            });
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Map<String, String> shareMsgOutputPath = this.$data.getSyntheticData().getShareMsgOutputPath();
            String str2 = this.$compileKey;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C2268221DjV.LIZ().LJJIIJ().LIZJ(creationId));
            sb2.append(UUID.randomUUID());
            if (this.$data.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                str = ".png";
            } else {
                str = ".mp4";
            }
            sb2.append(str);
            shareMsgOutputPath.put(str2, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("===> start compile, key: ");
            sb3.append(this.$compileKey);
            C1G59.LIZLLL(sendMsg, "infini_send_msg", StringBuilderCache.release(sb3));
            String str3 = this.$data.getSyntheticData().getShareMsgOutputPath().get(this.$compileKey);
            Intrinsics.checkNotNull(str3);
            final String str4 = this.$compileKey;
            final ShareMsgTask shareMsgTask2 = this.this$0;
            final InfiniPackData infiniPackData2 = this.$data;
            final Continuation<String> continuation = this.$cont;
            c0tyy.LIZ(str3, new INLEListenerCompile() { // from class: X.0Kmo
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileDone() {
                    ToolsLogBusiness.SendMsg sendMsg2 = ToolsLogBusiness.SendMsg.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("===> onCompileDone, cost = ");
                    sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb4.append(", key: ");
                    sb4.append(str4);
                    C1G59.LIZLLL(sendMsg2, "infini_send_msg", StringBuilderCache.release(sb4));
                    Continuation<String> continuation2 = continuation;
                    String str5 = infiniPackData2.getSyntheticData().getShareMsgOutputPath().get(str4);
                    Intrinsics.checkNotNull(str5);
                    Result.m1866constructorimpl(str5);
                    continuation2.resumeWith(str5);
                    ShareMsgTask shareMsgTask3 = shareMsgTask2;
                    C0TYY c0tyy2 = c0tyy;
                    ((ArrayList) shareMsgTask3.q).remove(c0tyy2);
                    C531930Kmq.LIZ.execute(new RunnableC531920Kmp(c0tyy2));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileProgress(float f) {
                    ToolsLogBusiness.SendMsg sendMsg2 = ToolsLogBusiness.SendMsg.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("===> onCompileProgress, progress: ");
                    sb4.append(f);
                    sb4.append(", key: ");
                    sb4.append(str4);
                    C1G59.LIZLLL(sendMsg2, "infini_send_msg", StringBuilderCache.release(sb4));
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileError(int i, int i2, float f, String str5) {
                    ToolsLogBusiness.SendMsg sendMsg2 = ToolsLogBusiness.SendMsg.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("===> onCompileError, error: ");
                    sb4.append(i);
                    sb4.append(", ext: ");
                    sb4.append(i2);
                    sb4.append(", f: ");
                    sb4.append(f);
                    sb4.append(", msg: ");
                    sb4.append(str5);
                    sb4.append(", key: ");
                    sb4.append(str4);
                    C1G59.LJII(sendMsg2, "infini_send_msg", StringBuilderCache.release(sb4));
                    ShareMsgTask shareMsgTask3 = shareMsgTask2;
                    C0TYY c0tyy2 = c0tyy;
                    String str6 = infiniPackData2.getSyntheticData().getShareMsgOutputPath().get(str4);
                    Intrinsics.checkNotNull(str6);
                    ((ArrayList) shareMsgTask3.q).remove(c0tyy2);
                    C531930Kmq.LIZ.execute(new RunnableC531920Kmp(c0tyy2));
                    File file = new File(str6);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        Continuation<String> continuation2 = continuation;
                        Object objCreateFailure = ResultKt.createFailure(new RuntimeException(str5));
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation2.resumeWith(objCreateFailure);
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
