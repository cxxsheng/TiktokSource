package com.ss.android.ugc.aweme.userservice.jedi.repository;

import X.C19341710ey;
import X.C19341810ez;
import X.C19341910f0;
import X.C19342010f1;
import X.C556160Lkp;
import X.InterfaceC19339910eg;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.jedi.repository.JediUserBridge;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class JediUserBridge {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JediUserBridge$basicUserService$2) new Function0<InterfaceC19339910eg>() { // from class: com.ss.android.ugc.aweme.userservice.jedi.repository.JediUserBridge$basicUserService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC19339910eg invoke() {
            C556160Lkp.LIZ.LJJJJJ();
            return BasicUserService.LIZ;
        }
    });
    public final C19341910f0 LIZIZ = new Observer() { // from class: X.10f0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            C19342310f4 c19342310f4LIZ;
            FollowStatus followStatus = (FollowStatus) obj;
            if (followStatus != null && (c19342310f4LIZ = ((InterfaceC19339910eg) this.a.LIZ.getValue()).LIZ(followStatus.getUserId())) != null) {
                C19342210f3<Integer> c19342210f3 = c19342310f4LIZ.LJIIIIZZ;
                if (c19342210f3 != null) {
                    c19342210f3.LIZ(Integer.valueOf(followStatus.getFollowStatus()));
                }
                if (followStatus.getFollowStatus() != 0) {
                    c19342310f4LIZ.LJIIJ.LIZ(Boolean.FALSE);
                }
            }
        }
    };
    public final C19341810ez LIZJ = new Observer() { // from class: X.10ez
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            Integer num;
            C19312810aJ c19312810aJ = (C19312810aJ) obj;
            C19342310f4 c19342310f4LIZ = ((InterfaceC19339910eg) this.a.LIZ.getValue()).LIZ(c19312810aJ.LIZ);
            if (c19342310f4LIZ != null) {
                JediUserBridge jediUserBridge = this.a;
                c19342310f4LIZ.LIZ(Integer.valueOf(c19312810aJ.LIZJ));
                C19342210f3<Integer> c19342210f3 = c19342310f4LIZ.LJIIIIZZ;
                if (c19342210f3.LIZIZ && c19312810aJ.LIZJ == 0 && (num = c19342210f3.LIZ) != null && num.intValue() == 2) {
                    c19342310f4LIZ.LJIIIIZZ.LIZ(1);
                    String str = c19342310f4LIZ.LIZ;
                    Integer value = c19342310f4LIZ.LJIIIIZZ.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    FollowStatus followStatus = new FollowStatus(str, value.intValue());
                    followStatus.setFollowerStatus(c19312810aJ.LIZJ);
                    Integer value2 = c19342310f4LIZ.LJIIIIZZ.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value2, "value");
                    followStatus.setLastFollowStatus(value2.intValue());
                    jediUserBridge.getClass();
                    EventBusWrapper.post(followStatus);
                    C556160Lkp.LIZ.LJJII(followStatus);
                }
            }
        }
    };
    public final C19341710ey LIZLLL = new Observer() { // from class: X.10ey
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            C19342310f4 c19342310f4LIZ;
            Integer num;
            Integer num2;
            C1050920dLT c1050920dLT = (C1050920dLT) obj;
            if (c1050920dLT != null && (c19342310f4LIZ = ((InterfaceC19339910eg) this.a.LIZ.getValue()).LIZ(c1050920dLT.LIZ)) != null) {
                boolean z = true;
                if (c1050920dLT.LIZJ != 1) {
                    z = false;
                }
                c19342310f4LIZ.LJIIJ.LIZ(Boolean.valueOf(z));
                C19342210f3<Integer> c19342210f3 = c19342310f4LIZ.LJIIIIZZ;
                if (c19342210f3.LIZIZ && ((num2 = c19342210f3.LIZ) == null || num2.intValue() != 0)) {
                    IUserService iUserService = C556160Lkp.LIZ;
                    FollowStatus followStatus = new FollowStatus();
                    followStatus.setUserId(c19342310f4LIZ.LIZ);
                    followStatus.setSecUserId(c19342310f4LIZ.LIZIZ);
                    followStatus.setFollowStatus(0);
                    followStatus.setFollowerStatus(0);
                    Integer value = c19342310f4LIZ.LJIIIIZZ.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    followStatus.setLastFollowStatus(value.intValue());
                    iUserService.LJJII(followStatus);
                    c19342310f4LIZ.LJIIIIZZ.LIZ(0);
                }
                C19342210f3<Integer> c19342210f32 = c19342310f4LIZ.LJIIIZ;
                if (c19342210f32.LIZIZ && ((num = c19342210f32.LIZ) == null || num.intValue() != 0)) {
                    IUserService iUserService2 = C556160Lkp.LIZ;
                    String str = c19342310f4LIZ.LIZ;
                    Intrinsics.checkNotNullExpressionValue(str, "getUid(...)");
                    String str2 = c19342310f4LIZ.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str2, "getSecUid(...)");
                    Integer value2 = c19342310f4LIZ.LJIIIZ.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value2, "value");
                    iUserService2.LJJ(new C19312810aJ(str, str2, 0, value2.intValue(), 8));
                }
                c19342310f4LIZ.LIZ(0);
            }
        }
    };
    public final C19342010f1 LJ = C19342010f1.a;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.10f0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.10ez] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.10ey] */
    public JediUserBridge() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JediUserBridge_<init>");
        transmitHandler.post(new Runnable() { // from class: X.10f2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LJJJJZI(this.a.LIZJ);
                iUserService.LJJIII(this.a.LIZIZ);
                iUserService.LIZJ(this.a.LIZLLL);
                iUserService.LJIIIZ(this.a.LJ);
            }
        });
    }
}
