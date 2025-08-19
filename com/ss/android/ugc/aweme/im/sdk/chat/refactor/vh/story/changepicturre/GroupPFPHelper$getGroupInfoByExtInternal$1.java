package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C527780Kg9;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$getGroupInfoByExtInternal$1", f = "GroupPFPHelper.kt", i = {0}, l = {499}, m = "invokeSuspend", n = {"groupPFPMsgInfo"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$getGroupInfoByExtInternal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $groupPFPMsgInfoStr;
    public final /* synthetic */ Message $message;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$getGroupInfoByExtInternal$1(String str, Message message, Continuation<? super GroupPFPHelper$getGroupInfoByExtInternal$1> continuation) {
        super(2, continuation);
        this.$groupPFPMsgInfoStr = str;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$getGroupInfoByExtInternal$1(this.$groupPFPMsgInfoStr, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C527780Kg9 c527780Kg9;
        long jDoubleValue;
        boolean z;
        Double doubleOrNull;
        Double doubleOrNull2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    c527780Kg9 = (C527780Kg9) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                c527780Kg9 = (C527780Kg9) GsonUtil.LJ(C527780Kg9.class, this.$groupPFPMsgInfoStr);
                if (c527780Kg9 == null) {
                    return Unit.INSTANCE;
                }
                String str = this.$message.getExt().get("im_client_send_msg_time");
                long jDoubleValue2 = -1;
                if (str != null && (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
                    jDoubleValue = (long) doubleOrNull2.doubleValue();
                } else {
                    jDoubleValue = -1;
                }
                String str2 = this.$message.getExt().get("a:im_client_send_msg_time");
                if (str2 != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str2)) != null) {
                    jDoubleValue2 = (long) doubleOrNull.doubleValue();
                }
                c527780Kg9.LJIIIIZZ = Math.max(jDoubleValue, jDoubleValue2);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupPFPMsgInfo message = ");
                sb.append(this.$message.getMsgId());
                sb.append("  没有新消息Ext缓存 将内容更新到内存中 groupPFPMsgInfo = ");
                sb.append(c527780Kg9);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (this.$message.isSelf() && c527780Kg9.LJFF() != 2) {
                    c527780Kg9.LJIIIIZZ(2);
                }
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                String conversationId = this.$message.getConversationId();
                if (this.$message.isSelf() && !this.$message.isRecalled()) {
                    z = true;
                } else {
                    z = false;
                }
                this.L$0 = c527780Kg9;
                this.label = 1;
                if (groupPFPHelper.LJIJJ(conversationId, c527780Kg9, z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GroupPFPHelper.d.put(String.valueOf(this.$message.getMsgId()), Boxing.boxLong(c527780Kg9.LIZ()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.re.vh.sto2.cha31.GroupPFPHelper$getGroupInfoByExtInternal$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LIZLLL(th, true);
        }
        return Unit.INSTANCE;
    }
}
