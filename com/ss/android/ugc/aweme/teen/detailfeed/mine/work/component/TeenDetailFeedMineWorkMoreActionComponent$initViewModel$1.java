package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component;

import X.C1305390jxu;
import X.C1305400jxv;
import X.C2203708dU;
import X.C548730LXg;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final /* synthetic */ class TeenDetailFeedMineWorkMoreActionComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<C2203708dU<Aweme>, Unit> {
    public TeenDetailFeedMineWorkMoreActionComponent$initViewModel$1(Object obj) {
        super(1, obj, C548730LXg.class, "handleAwemeMoreAction", "handleAwemeMoreAction(Lcom/ss/android/ugc/aweme/teen/commonfeed/more/share/TeenShareActionModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2203708dU<Aweme> c2203708dU) {
        invoke2(c2203708dU);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2203708dU<Aweme> p0) {
        Integer num;
        Aweme aweme;
        Fragment fragment;
        FragmentManager fragmentManager;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C548730LXg c548730LXg = (C548730LXg) this.receiver;
        c548730LXg.getClass();
        Integer num2 = p0.LIZIZ;
        if (((num2 != null && num2.intValue() == 3) || ((num = p0.LIZIZ) != null && num.intValue() == 4)) && (aweme = p0.LIZ) != null && (fragment = c548730LXg.getFragment()) != null && (fragmentManager = fragment.getFragmentManager()) != null) {
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            duxActionSheetBuilder.addAction(UiExtKt.LJIILJJIL(R.string.__res_0x7f11887c), null, new ALambdaS582S0200000_4(c548730LXg, aweme, 11));
            duxActionSheetBuilder.addAction(UiExtKt.LJIILJJIL(R.string.__res_0x7f118876), null, new ALambdaS589S0200000_13(c548730LXg, aweme, 15));
            DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
            Intrinsics.checkNotNullParameter(duxActionSheetBuild, "<this>");
            duxActionSheetBuild.getLifecycle().addObserver(new C1305400jxv(duxActionSheetBuild));
            duxActionSheetBuild.getLifecycle().addObserver(new C1305390jxu(duxActionSheetBuild));
            duxActionSheetBuild.show(fragmentManager, "MORE_ACTION_SHEET_TAG");
        }
    }
}
