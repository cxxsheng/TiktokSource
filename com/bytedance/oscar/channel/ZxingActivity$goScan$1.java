package com.bytedance.oscar.channel;

import X.C0WNU;
import X.C857760Xe7;
import X.InterfaceC857830XeE;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.oscar.channel.model.BindDeviceModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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

@DebugMetadata(c = "com.bytedance.oscar.channel.ZxingActivity$goScan$1", f = "ZxingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ZxingActivity$goScan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ ZxingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZxingActivity$goScan$1(ZxingActivity zxingActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = zxingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ZxingActivity$goScan$1 zxingActivity$goScan$1 = new ZxingActivity$goScan$1(this.this$0, continuation);
        zxingActivity$goScan$1.p$ = (CoroutineScope) obj;
        return zxingActivity$goScan$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BindDeviceModel bindDeviceModel = new BindDeviceModel();
            CmdManager.LJJI.getClass();
            bindDeviceModel.setDid(CmdManager.LJIIJJI().LJJII());
            bindDeviceModel.setUdid(CmdManager.LJIIJJI().LJJIIJZLJL());
            bindDeviceModel.setUser("jiangwei.1517");
            InterfaceC857830XeE interfaceC857830XeELJIIJJI = CmdManager.LJIIJJI();
            String strLIZIZ = C857760Xe7.LIZIZ(bindDeviceModel);
            if (strLIZIZ == null) {
                Intrinsics.throwNpe();
            }
            if (interfaceC857830XeELJIIJJI.LJJI(strLIZIZ)) {
                CmdManager.LJIIJJI().LIZJ(CmdManager.LJIIJJI().LJJII(), CmdManager.LJIIJJI().LJJIIJZLJL());
                str = "绑定成功";
            } else {
                str = "绑定失败";
            }
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
            C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
            QmiHandler.setName2(c0wnu, "ZxingActivity$goScan$1_invokeSuspend");
            c0wnu.post(new Runnable() { // from class: X.0WN7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C823920WDr.LIZ(str);
                    this.a.this$0.finish();
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
