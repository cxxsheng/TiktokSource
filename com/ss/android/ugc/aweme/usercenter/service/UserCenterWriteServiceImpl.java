package com.ss.android.ugc.aweme.usercenter.service;

import X.C379780Eo1;
import X.C379860Eo9;
import X.C381430Eqg;
import X.InterfaceC19327110cc;
import X.InterfaceC381750ErC;
import Y.ACallableS23S1100000_38;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.EnableUserCenterExp;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterObserverManager;
import com.ss.android.ugc.aweme.usercenter.internal.storage.operate.TableWriteOperateImpl;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class UserCenterWriteServiceImpl implements IUserCenterWriteService {
    public static volatile UserCenterWriteServiceImpl LIZIZ;
    public boolean LIZ;

    public static UserCenterWriteServiceImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (UserCenterWriteServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UserCenterWriteServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC19327110cc LJFF() {
        return UCUserRelationStatusLocalUpdateService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LIZIZ() {
        return new C379780Eo1(AFLambdaS304S0000000_8.get$arr$(401));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final void LJ() {
        if (!EnableUserCenterExp.LIZ()) {
            return;
        }
        UserCenterObserverManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LJII() {
        return new C379780Eo1(AFLambdaS304S0000000_8.get$arr$(403));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LIZ() {
        return new TableWriteOperateImpl(UCTable.MATE, "mate_widget", C379860Eo9.LIZ, AFLambdaS304S0000000_8.get$arr$(402));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LJI() {
        return new TableWriteOperateImpl(UCTable.CLOSE_FRIEND, "close_friends", C381430Eqg.LIZ, AFLambdaS304S0000000_8.get$arr$(400));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final Object LIZJ(Continuation<? super Unit> continuation) {
        if (!EnableUserCenterExp.LIZ()) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runLaunchTask, ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        UserCenterUtils.LJFF(StringBuilderCache.release(sb));
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new UserCenterWriteServiceImpl$runLaunchTask$2(this, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl$runLaunchTaskIfNeverExecute$1
            if (r0 == 0) goto L55
            r5 = r7
            com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl$runLaunchTaskIfNeverExecute$1 r5 = (com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl$runLaunchTaskIfNeverExecute$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L55
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L30
            if (r0 == r1) goto L28
            if (r0 != r2) goto L5b
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl r1 = (com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r4)
            goto L45
        L30:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0Elw r0 = X.C378490Elw.LIZIZ
            X.0Emv r0 = r0.initService()
            r5.L$0 = r6
            r5.label = r1
            java.lang.Object r0 = r0.LIZJ(r5)
            if (r0 != r3) goto L44
            return r3
        L44:
            r1 = r6
        L45:
            boolean r0 = r1.LIZ
            if (r0 != 0) goto L63
            r0 = 0
            r5.L$0 = r0
            r5.label = r2
            java.lang.Object r0 = r1.LIZJ(r5)
            if (r0 != r3) goto L25
            return r3
        L55:
            com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl$runLaunchTaskIfNeverExecute$1 r5 = new com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl$runLaunchTaskIfNeverExecute$1
            r5.<init>(r6, r7)
            goto L12
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L63:
            java.lang.String r0 = "runLaunchTask, skip because not first"
            X.C379350EnK.LIZIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl.LJIIIIZZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final void LJIIIZ(String str, List list) {
        if (list != null && !list.isEmpty() && UserCenterUtils.LIZ()) {
            Task.callInBackground(new ACallableS23S1100000_38(str, list, 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final void LIZLLL(int i, List blockList) {
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    UCUserRelationStatusLocalUpdateService.LJIILIIL("not_show_list", new ALambdaS839S0100000_8(blockList, (List<Member>) 427));
                    return;
                }
                return;
            }
            UCUserRelationStatusLocalUpdateService.LJIILIIL("not_other_show_list", new ALambdaS839S0100000_8(blockList, (List<Member>) 428));
            return;
        }
        UCUserRelationStatusLocalUpdateService.LJIILIIL("block_list", new ALambdaS839S0100000_8(blockList, (List<Member>) 426));
    }
}
