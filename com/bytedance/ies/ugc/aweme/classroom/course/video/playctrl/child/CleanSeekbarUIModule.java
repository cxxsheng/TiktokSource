package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child;

import X.C842960WvL;
import X.C843200Wvj;
import X.C843210Wvk;
import X.C843240Wvn;
import X.C843300Wvt;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class CleanSeekbarUIModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CleanSeekbarUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public CleanSeekbarUIModule() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.bottomToBottom = 0;
        super(R.id.hue, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        C843200Wvj c843200Wvj = new C843200Wvj();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C843240Wvn c843240Wvn = c843200Wvj.LIZJ;
        c843240Wvn.LJFF = iRoundToInt;
        c843240Wvn.LIZLLL.LIZLLL = 0;
        int iLIZ = C842960WvL.LIZ(R.color.__res_0x7f060156);
        C843240Wvn c843240Wvn2 = c843200Wvj.LIZJ;
        C843300Wvt c843300Wvt = c843240Wvn2.LIZIZ;
        c843300Wvt.LIZIZ = iLIZ;
        c843300Wvt.LIZ = 255;
        c843240Wvn2.LJII = 0;
        c843240Wvn2.LJIIIIZZ = 0;
        c843240Wvn2.LJIIIZ = 0;
        c843200Wvj.LJII.a = false;
        c843200Wvj.LJI.a = false;
        C843210Wvk c843210Wvk = c843200Wvj.LIZIZ;
        c843210Wvk.LJFF = false;
        c843210Wvk.LJII = false;
        return CollectionsKt__CollectionsJVMKt.listOf(c843200Wvj.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.REPLACE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d067e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
