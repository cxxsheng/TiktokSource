package com.ss.android.ugc.aweme.backflow.command;

import X.C818800VxT;
import X.C818910Vxe;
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
import okhttp3.HttpUrl;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$2", f = "ShareCommandUtils.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class ShareCommandUtils$getLongUrlCodeByShort$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommandUtils$getLongUrlCodeByShort$2(String str, Continuation<? super ShareCommandUtils$getLongUrlCodeByShort$2> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareCommandUtils$getLongUrlCodeByShort$2(this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strHost;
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
            for (String str : C818910Vxe.LIZ.LJIILIIL().getCache()) {
                HttpUrl httpUrl = HttpUrl.parse(this.$url);
                if (httpUrl != null) {
                    strHost = httpUrl.host();
                } else {
                    strHost = null;
                }
                if (Intrinsics.areEqual(strHost, str)) {
                    return this.$url;
                }
            }
            if (C818800VxT.LIZ(this.$url)) {
                ShareCommandUtils shareCommandUtils = ShareCommandUtils.LIZ;
                String str2 = this.$url;
                this.label = 1;
                obj = shareCommandUtils.LIZIZ(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return "";
            }
        }
        return obj;
    }
}
