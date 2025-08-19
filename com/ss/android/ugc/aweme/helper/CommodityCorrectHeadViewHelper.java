package com.ss.android.ugc.aweme.helper;

import X.C0ZB3;
import X.C0ZB6;
import X.C891280Yr5;
import X.C891590Yra;
import X.InterfaceC891270Yr4;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CommodityCorrectHeadViewHelper implements C0ZB6, InterfaceC891270Yr4 {
    public final C0ZB3 a;
    public final Lazy b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public CommodityCorrectHeadViewHelper(C0ZB3 correctHeadView) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(correctHeadView, "correctHeadView");
        this.a = correctHeadView;
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 761));
        Context context = correctHeadView.getContext();
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        Context context2 = correctHeadView.getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        C891590Yra c891590YraLIZ = C891280Yr5.LIZ(fragmentActivity);
        if (c891590YraLIZ != null) {
            c891590YraLIZ.Yk1(this);
        }
    }

    @Override // X.C0ZB6
    public final void LIZ(C0ZB3 c0zb3, QueryCorrectInfo info, String originalKeyWord) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(originalKeyWord, "originalKeyWord");
        if (c0zb3 != null) {
            c0zb3.LIZIZ(info, originalKeyWord, this.c, this.d, this.e, this.f, this.g);
        }
    }
}
