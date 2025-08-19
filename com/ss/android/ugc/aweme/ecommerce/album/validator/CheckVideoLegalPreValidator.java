package com.ss.android.ugc.aweme.ecommerce.album.validator;

import X.C0M9E;
import X.InterfaceC546900LQf;
import X.InterfaceC568000M9j;
import android.app.Activity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CheckVideoLegalPreValidator implements InterfaceC546900LQf<InterfaceC568000M9j> {
    public final Activity a;
    public final long b;
    public final long c;

    @Override // X.InterfaceC546900LQf
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC546900LQf
    public final void LIZJ() {
    }

    @Override // X.InterfaceC546900LQf
    public final boolean LIZLLL() {
        return true;
    }

    public CheckVideoLegalPreValidator(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = 0L;
        this.c = 60000L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(android.app.Activity r10, long r11, X.InterfaceC568000M9j r13, boolean r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
            r9 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$1
            if (r0 == 0) goto L94
            r5 = r15
            com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$1 r5 = (com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L94
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r8 = 0
            r3 = 1
            if (r0 == 0) goto L3e
            if (r0 != r3) goto La0
            boolean r14 = r5.Z$0
            java.lang.Object r10 = r5.L$0
            android.content.Context r10 = (android.content.Context) r10
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 != 0) goto L9b
            if (r14 == 0) goto L39
            r0 = 2131842943(0x7f11577f, float:1.9319237E38)
            com.bytedance.common.utility.UIUtils.displayToast(r10, r0)
        L39:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r0
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            long r1 = r13.getDuration()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 > 0) goto L66
            if (r14 == 0) goto L61
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r11 = r11 / r0
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r11)
            r2[r8] = r0
            r0 = 2131866976(0x7f11b560, float:1.9367981E38)
            java.lang.String r0 = r10.getString(r0, r2)
            com.bytedance.common.utility.UIUtils.displayToast(r10, r0)
        L61:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r0
        L66:
            long r6 = r13.getDuration()
            long r1 = r9.c
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7d
            if (r14 == 0) goto L78
            r0 = 2131831221(0x7f1129b5, float:1.9295461E38)
            com.bytedance.common.utility.UIUtils.displayToast(r10, r0)
        L78:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r0
        L7d:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$2 r1 = new com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$2
            r0 = 0
            r1.<init>(r13, r0)
            r5.L$0 = r10
            r5.Z$0 = r14
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L29
            return r4
        L94:
            com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$1 r5 = new com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$1
            r5.<init>(r9, r15)
            goto L12
        L9b:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        La0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator.LIZ(android.app.Activity, long, X.0M9j, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC546900LQf
    public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
        InterfaceC568000M9j interfaceC568000M9j2 = interfaceC568000M9j;
        if (C0M9E.LIZLLL(interfaceC568000M9j2)) {
            return LIZ(this.a, this.b, interfaceC568000M9j2, z, continuation);
        }
        return Boxing.boxBoolean(true);
    }
}
