package com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar;

import X.C842960WvL;
import X.C843010WvQ;
import X.C843160Wvf;
import X.C843200Wvj;
import X.C843220Wvl;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.time.PlayTimeModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class BottomBarModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BottomBarModule";
    }

    public BottomBarModule() {
        super(R.id.hua);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BottomBarPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        C843200Wvj c843200Wvj = new C843200Wvj();
        c843200Wvj.LJIIIIZZ = R.id.dt1;
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 108, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        Pair<Integer, Integer> pair2 = new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 140, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 78, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        C843160Wvf c843160Wvf = c843200Wvj.LJII;
        c843160Wvf.b = pair;
        c843160Wvf.c = pair2;
        c843160Wvf.a = true;
        c843200Wvj.LIZIZ.LJ = false;
        c843200Wvj.LIZJ.LIZLLL.LIZLLL = 255;
        c843200Wvj.LIZJ.LIZLLL.LJ = C842960WvL.LIZ(R.color.ConstTextInverse);
        float f = 6;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C843220Wvl c843220Wvl = c843200Wvj.LIZJ.LIZLLL;
        c843220Wvl.LIZ = iRoundToInt;
        c843220Wvl.LIZIZ = iRoundToInt2;
        c843200Wvj.LIZJ.LIZLLL.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c843200Wvj.LIZJ.LIZIZ.LIZIZ = C842960WvL.LIZ(R.color.__res_0x7f060097);
        c843200Wvj.LIZJ.LIZ.LIZIZ = C842960WvL.LIZ(R.color.__res_0x7f06008e);
        c843200Wvj.LIZLLL.LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C843220Wvl c843220Wvl2 = c843200Wvj.LIZLLL.LIZLLL;
        c843220Wvl2.LIZ = iRoundToInt3;
        c843220Wvl2.LIZIZ = iRoundToInt4;
        c843200Wvj.LIZLLL.LIZLLL.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((ArrayList) c843200Wvj.LIZ.d).add(new C843010WvQ());
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new PlayTimeModule(), new SeekBarTopRightActionModule(), new SeekBarBottomLeftActionModule(), new SeekbarBottomRightActionModule(), c843200Wvj.LIZ()});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06b5, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
