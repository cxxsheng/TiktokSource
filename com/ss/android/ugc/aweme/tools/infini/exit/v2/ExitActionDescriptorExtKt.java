package com.ss.android.ugc.aweme.tools.infini.exit.v2;

import X.C014P;
import X.C0S0W;
import X.C0S0X;
import X.C0S0Y;
import X.C0TQ4;
import X.C1385750m3W;
import X.C1385760m3X;
import X.C1385820m3d;
import X.C19781212Kx;
import X.C2268221DjV;
import X.C716280RwV;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ExitActionDescriptorExtKt {
    public static final boolean LJFF() {
        C2268221DjV.LIZ().LJJLL();
        C0TQ4 c0tq4 = C0TQ4.LIZ;
        C2268221DjV.LIZ().LJJLL();
        return Intrinsics.areEqual(c0tq4.LIZJ(C19781212Kx.LIZ, null), "album_panel");
    }

    public static final C1385750m3W LIZ(View anchorView, List<C0S0Y> buttonList) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        FamiliarEditBegForStayWorker.j.getClass();
        return new C1385750m3W(new C0S0W(buttonList, new C0S0X(FamiliarEditBegForStayWorker.s, null, 14)), new C716280RwV(anchorView, 80, DuxPopoverPrompt.ArrowLocation.LEFT), DuxMultiStylePrompt.Style.POP_OVER);
    }

    public static final C1385760m3X LJ(String tag, String actionKey, Function0<Unit> directExitAction) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(actionKey, "actionKey");
        Intrinsics.checkNotNullParameter(directExitAction, "directExitAction");
        return new C1385760m3X(ExitActionDescriptorType.DoAction, tag, new C1385820m3d(directExitAction, actionKey), null, 8);
    }

    public static final C1385760m3X LIZLLL(String tag, View anchorView, Function0<Unit> exitButtonListener, Function0<Unit> saveButtonListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(exitButtonListener, "exitButtonListener");
        Intrinsics.checkNotNullParameter(saveButtonListener, "saveButtonListener");
        String strLIZ = C014P.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "text(...)");
        C0S0Y c0s0y = new C0S0Y(strLIZ, Integer.valueOf(R.drawable.__res_0x7f082595), true, null, new ALambdaS888S0100000_4(exitButtonListener, (Function0<Unit>) CameraPositionConfigMaxFrameSize.DEFAULT), 8);
        FamiliarEditBegForStayWorker.j.getClass();
        return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, tag, null, LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(FamiliarEditBegForStayWorker.r, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS888S0100000_4(saveButtonListener, (Function0<Unit>) 769), 12)})), 4);
    }

    public static final C1385760m3X LIZIZ(String tag, View anchorView, Function0<Unit> giveUpButtonListener, Function0<Unit> saveButtonListener, Function0<Unit> continueShootButtonListener, boolean z, boolean z2, boolean z3) {
        String str;
        Integer num;
        String str2;
        List listListOf;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(giveUpButtonListener, "giveUpButtonListener");
        Intrinsics.checkNotNullParameter(saveButtonListener, "saveButtonListener");
        Intrinsics.checkNotNullParameter(continueShootButtonListener, "continueShootButtonListener");
        if (z) {
            FamiliarEditBegForStayWorker.j.getClass();
            str = FamiliarEditBegForStayWorker.w;
        } else {
            FamiliarEditBegForStayWorker.j.getClass();
            str = FamiliarEditBegForStayWorker.u;
        }
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f082593);
        Integer num2 = null;
        if (z) {
            num = 14;
        } else {
            num = null;
        }
        C0S0Y c0s0y = new C0S0Y(str, numValueOf, true, num, new ALambdaS888S0100000_4(giveUpButtonListener, (Function0<Unit>) 766));
        if (z) {
            FamiliarEditBegForStayWorker.j.getClass();
            str2 = FamiliarEditBegForStayWorker.r;
        } else {
            FamiliarEditBegForStayWorker.j.getClass();
            str2 = FamiliarEditBegForStayWorker.v;
        }
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f08259a);
        if (z) {
            num2 = 15;
        }
        C0S0Y c0s0y2 = new C0S0Y(str2, numValueOf2, false, num2, new ALambdaS888S0100000_4(saveButtonListener, (Function0<Unit>) 767), 4);
        FamiliarEditBegForStayWorker.j.getClass();
        C0S0Y c0s0y3 = new C0S0Y(FamiliarEditBegForStayWorker.f9750m, Integer.valueOf(R.drawable.__res_0x7f082592), false, null, new ALambdaS888S0100000_4(continueShootButtonListener, (Function0<Unit>) 765), 12);
        ExitActionDescriptorType exitActionDescriptorType = ExitActionDescriptorType.ShowExitDialog;
        if (z2) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(c0s0y);
        } else if (z3) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, c0s0y2, c0s0y3});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, c0s0y2});
        }
        return new C1385760m3X(exitActionDescriptorType, tag, null, LIZ(anchorView, listListOf), 4);
    }
}
