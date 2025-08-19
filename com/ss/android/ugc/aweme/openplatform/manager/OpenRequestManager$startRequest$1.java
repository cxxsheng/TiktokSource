package com.ss.android.ugc.aweme.openplatform.manager;

import X.C0LIN;
import X.C0LIX;
import com.ss.android.ugc.aweme.openplatform.entity.IMCardData;
import com.ss.android.ugc.aweme.openplatform.entity.IMCardDataResponse;
import com.ss.android.ugc.aweme.openplatform.network.ContactsApi;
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
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.manager.OpenRequestManager$startRequest$1", f = "OpenRequestManager.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class OpenRequestManager$startRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ C0LIX $listener;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenRequestManager$startRequest$1(String str, C0LIX c0lix, Continuation<? super OpenRequestManager$startRequest$1> continuation) {
        super(2, continuation);
        this.$content = str;
        this.$listener = c0lix;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenRequestManager$startRequest$1(this.$content, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        int iIntValue;
        int iIntValue2;
        String msgContent;
        Integer msgType;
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
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.$content);
            ContactsApi.LIZ.getClass();
            ContactsApi contactsApiLIZ = C0LIN.LIZ();
            Intrinsics.checkNotNull(requestBodyCreate);
            this.label = 1;
            obj = contactsApiLIZ.getImCardDynamicData(requestBodyCreate, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IMCardDataResponse iMCardDataResponse = (IMCardDataResponse) obj;
        Integer errNo = iMCardDataResponse.getErrNo();
        int iIntValue3 = 0;
        if (errNo != null && errNo.intValue() == 0) {
            C0LIX c0lix = this.$listener;
            if (c0lix != null) {
                Integer errNo2 = iMCardDataResponse.getErrNo();
                if (errNo2 != null) {
                    iIntValue3 = errNo2.intValue();
                }
                String errMsg = iMCardDataResponse.getErrMsg();
                JSONObject jSONObject = new JSONObject();
                IMCardData data = iMCardDataResponse.getData();
                if (data != null && (msgType = data.getMsgType()) != null) {
                    iIntValue2 = msgType.intValue();
                } else {
                    iIntValue2 = 110;
                }
                jSONObject.put("msg_type", iIntValue2);
                IMCardData data2 = iMCardDataResponse.getData();
                if (data2 == null || (msgContent = data2.getMsgContent()) == null) {
                    msgContent = "";
                }
                jSONObject.put("msg_content", msgContent);
                c0lix.onResult(true, iIntValue3, errMsg, jSONObject);
            }
        } else {
            C0LIX c0lix2 = this.$listener;
            if (c0lix2 != null) {
                Integer errNo3 = iMCardDataResponse.getErrNo();
                if (errNo3 != null) {
                    iIntValue = errNo3.intValue();
                } else {
                    iIntValue = 0;
                }
                c0lix2.onResult(false, iIntValue, iMCardDataResponse.getErrMsg(), null);
            }
        }
        return Unit.INSTANCE;
    }
}
