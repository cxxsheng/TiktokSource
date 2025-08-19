package com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.component;

import X.C1126380fJB;
import X.C1128620fMn;
import X.C817760Vvn;
import X.InterfaceC1106560enD;
import X.InterfaceC1126290fJ2;
import X.InterfaceC1128600fMl;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoTimeLimitComponent implements InterfaceC1106560enD {
    public static final Lazy<Keva> b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(603));
    public static Boolean c;
    public static Boolean d;
    public final InterfaceC1126290fJ2 a;

    @Override // X.InterfaceC1106560enD
    public final void LJLJLLL() {
        if (d == null) {
            d = Boolean.valueOf(C1128620fMn.LIZ().getBoolean("video_complete", false));
        }
        Boolean bool = d;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            if (bool2 != null && !Intrinsics.areEqual(bool2, d)) {
                d = bool2;
                C1128620fMn.LIZ().storeBoolean("video_complete", true);
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b38);
            InterfaceC1128600fMl interfaceC1128600fMl = (InterfaceC1128600fMl) this.a.query(InterfaceC1128600fMl.class);
            if (interfaceC1128600fMl != null) {
                Intrinsics.checkNotNull(strLJFF);
                interfaceC1128600fMl.LLILLIZIL(strLJFF, 2000L, null, null, null, "", null);
            }
        }
    }

    @Override // X.InterfaceC1106560enD
    public final void LLFZ() {
        if (c == null) {
            c = Boolean.valueOf(C1128620fMn.LIZ().getBoolean("global_limit", false));
        }
        Boolean bool = c;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            if (bool2 != null && !Intrinsics.areEqual(bool2, c)) {
                c = bool2;
                C1128620fMn.LIZ().storeBoolean("global_limit", true);
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b2f);
            InterfaceC1128600fMl interfaceC1128600fMl = (InterfaceC1128600fMl) this.a.query(InterfaceC1128600fMl.class);
            if (interfaceC1128600fMl != null) {
                Intrinsics.checkNotNull(strLJFF);
                interfaceC1128600fMl.LLILLIZIL(strLJFF, PageSessionHandleDelay.DEFAULT, null, null, null, "", null);
            }
        }
    }

    public VideoTimeLimitComponent(C1126380fJB pContext) {
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        this.a = pContext;
    }
}
