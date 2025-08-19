package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$searchList$2$1", f = "CKTemplateUserInfoHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateUserInfoHandler$searchList$2$1 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public int label;
    public final /* synthetic */ CKTemplateUserInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateUserInfoHandler$searchList$2$1(CKTemplateUserInfoHandler cKTemplateUserInfoHandler, Continuation<? super CKTemplateUserInfoHandler$searchList$2$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateUserInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKTemplateUserInfoHandler$searchList$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String nickname;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            User user = (User) this.this$0.LIZIZ.getValue();
            if (user != null && (nickname = user.getNickname()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(nickname);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                    return strRelease;
                }
            }
            return "";
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
