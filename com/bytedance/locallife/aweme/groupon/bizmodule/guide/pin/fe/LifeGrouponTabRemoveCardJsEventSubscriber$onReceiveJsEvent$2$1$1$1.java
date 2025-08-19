package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.fe;

import X.C547560LSt;
import X.C984140bbl;
import X.C984150bbm;
import X.C984160bbn;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.fe.LifeGrouponTabRemoveCardJsEventSubscriber$onReceiveJsEvent$2$1$1$1", f = "LifeGrouponTabRemoveCardJsEventSubscriber.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class LifeGrouponTabRemoveCardJsEventSubscriber$onReceiveJsEvent$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C984140bbl $frequencyInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeGrouponTabRemoveCardJsEventSubscriber$onReceiveJsEvent$2$1$1$1(C984140bbl c984140bbl, Continuation<? super LifeGrouponTabRemoveCardJsEventSubscriber$onReceiveJsEvent$2$1$1$1> continuation) {
        super(2, continuation);
        this.$frequencyInfo = c984140bbl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeGrouponTabRemoveCardJsEventSubscriber$onReceiveJsEvent$2$1$1$1(this.$frequencyInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolBoxBoolean;
        String strLIZIZ;
        String strLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> listLIZ = this.$frequencyInfo.LIZ();
            String strLIZLLL = null;
            if (listLIZ != null) {
                String lowerCase = "CLOSE".toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                boolBoxBoolean = Boxing.boxBoolean(listLIZ.contains(lowerCase));
            } else {
                boolBoxBoolean = null;
            }
            if (C547560LSt.LIZLLL(boolBoxBoolean, false)) {
                Log.d("Craig", "上报close成功");
                ImpressionData.Type type = ImpressionData.Type.CLOSE;
                C984140bbl c984140bbl = this.$frequencyInfo;
                if (c984140bbl != null) {
                    strLIZLLL = c984140bbl.LIZLLL();
                }
                String str = "";
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                C984140bbl c984140bbl2 = this.$frequencyInfo;
                if (c984140bbl2 == null || (strLIZIZ = c984140bbl2.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                C984140bbl c984140bbl3 = this.$frequencyInfo;
                if (c984140bbl3 != null && (strLIZJ = c984140bbl3.LIZJ()) != null) {
                    str = strLIZJ;
                }
                C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLIZLLL, strLIZIZ, str), 8);
                MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
