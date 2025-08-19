package com.bytedance.user.engagement.sys.suggestion.service.impl;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.service.impl.DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1", f = "DeviceRegisterServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $forceRequest;
    public final /* synthetic */ String $updateEvent;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1(String str, boolean z, Continuation<? super DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1> continuation) {
        super(2, continuation);
        this.$updateEvent = str;
        this.$forceRequest = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1 deviceRegisterServiceImpl$requestAndUploadDeviceToken$1 = new DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1(this.$updateEvent, this.$forceRequest, continuation);
        deviceRegisterServiceImpl$requestAndUploadDeviceToken$1.L$0 = obj;
        return deviceRegisterServiceImpl$requestAndUploadDeviceToken$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0127  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.user.engagement.sys.suggestion.service.impl.DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
