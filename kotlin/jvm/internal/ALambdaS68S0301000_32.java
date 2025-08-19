package kotlin.jvm.internal;

import X.C1590860rOL;
import X.C1603590ris;
import X.C1608240rqN;
import X.C1627630sLe;
import X.C268590AXu;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public class ALambdaS68S0301000_32 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0301000_32 aLambdaS68S0301000_32) {
        float fLJIIIZ;
        C1590860rOL c1590860rOL = (C1590860rOL) aLambdaS68S0301000_32.l2;
        int i = ((int[]) aLambdaS68S0301000_32.l0)[0];
        if (i == 0) {
            i = c1590860rOL.LJ;
        }
        c1590860rOL.LJ = i;
        View view = (View) aLambdaS68S0301000_32.l1;
        int i2 = aLambdaS68S0301000_32.i3;
        if (i2 > 0) {
            fLJIIIZ = i + (i2 / 2);
        } else {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(260) * 0.7f;
        }
        view.setPivotX(fLJIIIZ);
        ((View) aLambdaS68S0301000_32.l1).setPivotY(UtilityKotlinExtentionsKt.LJIIIZ(115));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS68S0301000_32 aLambdaS68S0301000_32) {
        ((LikeEggPSTopView) aLambdaS68S0301000_32.l2).getClass();
        C1603590ris.LIZ("cancel from composite preview dialog");
        LikeEggPSTopView likeEggPSTopView = (LikeEggPSTopView) aLambdaS68S0301000_32.l2;
        Context context = (Context) aLambdaS68S0301000_32.l0;
        C268590AXu c268590AXu = (C268590AXu) aLambdaS68S0301000_32.l1;
        int i = aLambdaS68S0301000_32.i3;
        likeEggPSTopView.getClass();
        C1608240rqN c1608240rqN = LikeEggTemplatePreviewDialog.Companion;
        ALambdaS348S0300000_32 aLambdaS348S0300000_32 = new ALambdaS348S0300000_32(likeEggPSTopView, c268590AXu, context, 5);
        ALambdaS348S0300000_32 aLambdaS348S0300000_322 = new ALambdaS348S0300000_32(likeEggPSTopView, c268590AXu, context, 6);
        DataCenter dataCenter = likeEggPSTopView.LJIILIIL;
        c1608240rqN.getClass();
        C1608240rqN.LIZ(context, c268590AXu, aLambdaS348S0300000_32, aLambdaS348S0300000_322, i, dataCenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS68S0301000_32 aLambdaS68S0301000_32) {
        ALogger.d("LikeEggManager", "cancel from composite preview dialog");
        LikeEggManager likeEggManager = (LikeEggManager) aLambdaS68S0301000_32.l2;
        Context context = (Context) aLambdaS68S0301000_32.l0;
        Intrinsics.checkNotNull(context);
        C268590AXu c268590AXu = (C268590AXu) aLambdaS68S0301000_32.l1;
        int i = aLambdaS68S0301000_32.i3;
        likeEggManager.getClass();
        C1608240rqN c1608240rqN = LikeEggTemplatePreviewDialog.Companion;
        ALambdaS608S0200000_32 aLambdaS608S0200000_32 = new ALambdaS608S0200000_32(c268590AXu, likeEggManager, 63);
        ALambdaS608S0200000_32 aLambdaS608S0200000_322 = new ALambdaS608S0200000_32(c268590AXu, likeEggManager, 64);
        DataCenter dataCenter = likeEggManager.LIZIZ;
        c1608240rqN.getClass();
        C1608240rqN.LIZ(context, c268590AXu, aLambdaS608S0200000_32, aLambdaS608S0200000_322, i, dataCenter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0301000_32 aLambdaS68S0301000_32) {
        ((Ref.IntRef) aLambdaS68S0301000_32.l1).element = RangesKt___RangesKt.coerceAtLeast((((PortraitShortTermIndicatorWidget) aLambdaS68S0301000_32.l2).Lg().LIZ.getWidth() - ((Rect) aLambdaS68S0301000_32.l0).width()) + aLambdaS68S0301000_32.i3, 0);
        int[] iArr = {0, 0};
        HorizontalScrollView horizontalScrollView = ((PortraitShortTermIndicatorWidget) aLambdaS68S0301000_32.l2).l;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            horizontalScrollView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(horizontalScrollView, iArr);
        return new C1627630sLe(0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S0301000_32 aLambdaS68S0301000_32) {
        float fLJIIIZ;
        C1590860rOL c1590860rOL = (C1590860rOL) aLambdaS68S0301000_32.l2;
        int i = ((int[]) aLambdaS68S0301000_32.l0)[0];
        if (i == 0) {
            i = c1590860rOL.LJ;
        }
        c1590860rOL.LJ = i;
        View view = (View) aLambdaS68S0301000_32.l1;
        int i2 = aLambdaS68S0301000_32.i3;
        if (i2 > 0) {
            fLJIIIZ = i + (i2 / 2);
        } else {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(260) * 0.7f;
        }
        view.setPivotX(fLJIIIZ);
        ((View) aLambdaS68S0301000_32.l1).setPivotY(UtilityKotlinExtentionsKt.LJIIIZ(115));
        ((View) aLambdaS68S0301000_32.l1).setScaleX(0.4f);
        ((View) aLambdaS68S0301000_32.l1).setScaleY(0.4f);
        ((View) aLambdaS68S0301000_32.l1).setAlpha(0.0f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0301000_32(Ref.IntRef intRef, PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget, Rect rect, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = intRef;
        this.l2 = portraitShortTermIndicatorWidget;
        this.l0 = rect;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0301000_32(LikeEggPSTopView likeEggPSTopView, Context context, C268590AXu c268590AXu, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = likeEggPSTopView;
        this.l0 = context;
        this.l1 = c268590AXu;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0301000_32(C1590860rOL c1590860rOL, int[] iArr, View view, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c1590860rOL;
        this.l0 = iArr;
        this.l1 = view;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0301000_32(LikeEggManager likeEggManager, Context context, C268590AXu c268590AXu, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = likeEggManager;
        this.l0 = context;
        this.l1 = c268590AXu;
        this.i3 = i;
    }
}
