package kotlin.jvm.internal;

import X.C0MM6;
import X.C2396851IlU;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS177S1100000_53 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS177S1100000_53 aLambdaS177S1100000_53, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2396851IlU c2396851IlU = (C2396851IlU) aLambdaS177S1100000_53.l1;
        String str = aLambdaS177S1100000_53.s0;
        if (str == null) {
            str = "";
        }
        c2396851IlU.t4(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS177S1100000_53 aLambdaS177S1100000_53, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2396851IlU c2396851IlU = (C2396851IlU) aLambdaS177S1100000_53.l1;
        String str = aLambdaS177S1100000_53.s0;
        if (str == null) {
            str = "";
        }
        c2396851IlU.t4(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS177S1100000_53 aLambdaS177S1100000_53, Object obj) {
        EditToolbarState setState = (EditToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.backVisible, setState.backTipVisible, setState.backTipText, setState.titleBarItems, setState.titleBarItemPair, setState.bottomBarItems, setState.promptTitleBarViewMap, setState.promptMusicView, (Drawable) aLambdaS177S1100000_53.l1, aLambdaS177S1100000_53.s0, setState.hideMoreEvent, setState.chooseMusicText, setState.chooseMusicIcon, setState.chooseMusicLoading, setState.hasChosenMusic, setState.chooseMusicHighlightAnim, setState.autoEnhanceIcon, setState.autoEnhanceDescription, setState.autoEnhanceAnnouncement, setState.addHashTagIndirect, setState.addHashTagSet, setState.removeHashTagIndirect, setState.disableNextStepFromOut, setState.showSmartVideoEntranceAnim, setState.isGuideBubbleShowing, setState.redPacketText, setState.isBottomBarEnable, setState.isEnterByToast);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS177S1100000_53(C2396851IlU c2396851IlU, C2396851IlU<C0MM6> c2396851IlU2, String str) {
        super(1);
        this.$t = str;
        this.l1 = c2396851IlU;
        this.s0 = c2396851IlU2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S1100000_53(Drawable drawable, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = drawable;
        this.s0 = str;
    }
}
