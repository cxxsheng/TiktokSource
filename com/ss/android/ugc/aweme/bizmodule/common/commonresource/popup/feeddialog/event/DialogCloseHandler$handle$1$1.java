package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.event;

import X.C547560LSt;
import X.C984150bbm;
import X.C984160bbn;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.event.DialogCloseHandler$handle$1$1", f = "EvenHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class DialogCloseHandler$handle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PopupDataStruct $config;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogCloseHandler$handle$1$1(PopupDataStruct popupDataStruct, Continuation<? super DialogCloseHandler$handle$1$1> continuation) {
        super(2, continuation);
        this.$config = popupDataStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DialogCloseHandler$handle$1$1(this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String objectType;
        FrequencyInfo frequencyInfo;
        String objectSvrData;
        FrequencyInfo frequencyInfo2;
        FrequencyInfo frequencyInfo3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ImpressionData.Type type = ImpressionData.Type.CLOSE;
            CommonDataStruct commonData = this.$config.getCommonData();
            String objectIndex = null;
            if (commonData != null && (frequencyInfo3 = commonData.getFrequencyInfo()) != null) {
                objectType = frequencyInfo3.getObjectType();
            } else {
                objectType = null;
            }
            String strLJFF = C547560LSt.LJFF(objectType);
            CommonDataStruct commonData2 = this.$config.getCommonData();
            if (commonData2 != null && (frequencyInfo2 = commonData2.getFrequencyInfo()) != null) {
                objectIndex = frequencyInfo2.getObjectIndex();
            }
            String str = "";
            if (objectIndex == null) {
                objectIndex = "";
            }
            CommonDataStruct commonData3 = this.$config.getCommonData();
            if (commonData3 != null && (frequencyInfo = commonData3.getFrequencyInfo()) != null && (objectSvrData = frequencyInfo.getObjectSvrData()) != null) {
                str = objectSvrData;
            }
            C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 8);
            MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
