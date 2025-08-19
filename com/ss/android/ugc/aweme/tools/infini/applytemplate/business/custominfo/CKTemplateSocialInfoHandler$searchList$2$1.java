package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C971970bI8;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$searchList$2$1", f = "CKTemplateSocialInfoHandler.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateSocialInfoHandler$searchList$2$1 extends SuspendLambda implements Function2<NPCustomSlotInfo, Continuation<? super String>, Object> {
    public int label;
    public final /* synthetic */ CKTemplateSocialInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateSocialInfoHandler$searchList$2$1(CKTemplateSocialInfoHandler cKTemplateSocialInfoHandler, Continuation<? super CKTemplateSocialInfoHandler$searchList$2$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateSocialInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKTemplateSocialInfoHandler$searchList$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(nPCustomSlotInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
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
            Deferred deferred = (Deferred) this.this$0.LIZIZ.getValue();
            this.label = 1;
            obj = deferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C971970bI8 c971970bI8 = (C971970bI8) ((CKTemplateSocialInfoHandler.SocialNetworkApi.SocialNetworkResponse) obj).b.getValue();
        if (c971970bI8 != null && (strLIZIZ = c971970bI8.LIZIZ()) != null && strLIZIZ.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(strLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "";
    }
}
