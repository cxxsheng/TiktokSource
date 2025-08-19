package com.ss.android.ugc.pendant_base.presenter.photo_flow;

import X.AbstractC1133610fUq;
import X.C1126400fJD;
import X.C1128970fNM;
import X.C817760Vvn;
import X.InterfaceC1128600fMl;
import X.InterfaceC971940bI5;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PhotoFlowTimeLimitComponent extends AbstractC1133610fUq implements InterfaceC971940bI5 {
    public static final Lazy<Keva> c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(624));
    public static Boolean d;
    public static Boolean e;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        throw null;
    }

    @Override // X.InterfaceC971940bI5
    public final void LLILZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowPhotoInnerFlowLimitTips, hasShowPhotoInnerFlowLimit=");
        if (e == null) {
            e = Boolean.valueOf(C1128970fNM.LIZ().getBoolean("photo_inner_flow_limit", false));
        }
        sb.append(e);
        ALog.i("PhotoFlowLimitComponent", StringBuilderCache.release(sb));
        if (e == null) {
            e = Boolean.valueOf(C1128970fNM.LIZ().getBoolean("photo_inner_flow_limit", false));
        }
        Boolean bool = e;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            if (bool2 != null && !Intrinsics.areEqual(bool2, e)) {
                e = bool2;
                C1128970fNM.LIZ().storeBoolean("photo_inner_flow_limit", true);
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b31);
            InterfaceC1128600fMl interfaceC1128600fMl = (InterfaceC1128600fMl) this.a.query(InterfaceC1128600fMl.class);
            if (interfaceC1128600fMl != null) {
                Intrinsics.checkNotNull(strLJFF);
                interfaceC1128600fMl.LLILLIZIL(strLJFF, 5000L, null, null, null, "", null);
            }
        }
    }

    @Override // X.InterfaceC971940bI5
    public final void LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowDualFeedPhotoLimitTips, hasShowDualPhotoLimitTips=");
        if (d == null) {
            d = Boolean.valueOf(C1128970fNM.LIZ().getBoolean("dual_photo_limit", false));
        }
        sb.append(d);
        ALog.i("PhotoFlowLimitComponent", StringBuilderCache.release(sb));
        if (d == null) {
            d = Boolean.valueOf(C1128970fNM.LIZ().getBoolean("dual_photo_limit", false));
        }
        Boolean bool = d;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            if (bool2 != null && !Intrinsics.areEqual(bool2, d)) {
                d = bool2;
                C1128970fNM.LIZ().storeBoolean("dual_photo_limit", true);
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b30);
            InterfaceC1128600fMl interfaceC1128600fMl = (InterfaceC1128600fMl) this.a.query(InterfaceC1128600fMl.class);
            if (interfaceC1128600fMl != null) {
                Intrinsics.checkNotNull(strLJFF);
                interfaceC1128600fMl.LLILLIZIL(strLJFF, 5000L, null, null, null, "", null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoFlowTimeLimitComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }
}
