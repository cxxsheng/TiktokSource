package com.ss.android.ugc.aweme.brush;

import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS21S0100001_17;
import kotlin.jvm.internal.ALambdaS3S2110000_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BrushMobHelpKt {
    public static final void LIZIZ(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("cancel_graffiti_confirm", new ALambdaS901S0100000_17(publishViewModel, 18));
    }

    public static final void LIZJ(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("cancel_graffiti_regret", new ALambdaS901S0100000_17(publishViewModel, 19));
    }

    public static final void LIZLLL(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("click_graffiti_color_entrance", new ALambdaS901S0100000_17(publishViewModel, 21));
    }

    public static final void LJ(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("click_graffiti_thickness_entrance", new ALambdaS901S0100000_17(publishViewModel, 22));
    }

    public static final void LJFF(VideoPublishEditModel publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("enter_graffiti_page", new ALambdaS896S0100000_12(publishViewModel, 137));
    }

    public static final void LJI(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("enter_graffiti_page", new ALambdaS901S0100000_17(publishViewModel, 23));
    }

    public static final void LJII(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("graffiti_floating_window_move", new ALambdaS901S0100000_17(publishViewModel, 24));
    }

    public static final void LJIIJ(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("save_graffiti_page", new ALambdaS901S0100000_17(publishViewModel, 25));
    }

    public static final void LJIILJJIL(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("select_undo_redo", new ALambdaS901S0100000_17(publishViewModel, 26));
    }

    public static final void LJIILL(InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("select_undo_redo", new ALambdaS901S0100000_17(publishViewModel, 27));
    }

    public static final void LIZ(InterfaceC744940T3x publishViewModel, boolean z) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("cancel_graffiti_page", new ALambdaS87S0110000_17(publishViewModel, z, 0));
    }

    public static final void LJIIIIZZ(InterfaceC744940T3x publishViewModel, int i) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("adjust_graffiti_thickness", new ALambdaS121S0101000_17(publishViewModel, i, 1));
    }

    public static final void LJIIIZ(float f, InterfaceC744940T3x publishViewModel) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("graffiti_canvas_pinch", new ALambdaS21S0100001_17(f, publishViewModel, 0));
    }

    public static final void LJIIJJI(int i, InterfaceC744940T3x publishViewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("select_graffiti_color", new ALambdaS68S0201000_17(i, publishViewModel, bool, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILIIL(java.lang.String r2, X.InterfaceC744940T3x r3, java.lang.Boolean r4) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "publishViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1938521843: goto L1f;
                case 62553065: goto L2a;
                case 2053158540: goto L35;
                case 2105384084: goto L40;
                default: goto L11;
            }
        L11:
            java.lang.String r2 = ""
        L13:
            kotlin.jvm.internal.ALambdaS99S1200000_17 r1 = new kotlin.jvm.internal.ALambdaS99S1200000_17
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            java.lang.String r0 = "select_graffiti_pen"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        L1f:
            java.lang.String r0 = "PENCIL"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r2 = "painting_brush"
            goto L13
        L2a:
            java.lang.String r0 = "ARROW"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r2 = "arrow"
            goto L13
        L35:
            java.lang.String r0 = "ERASER"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r2 = "eraser"
            goto L13
        L40:
            java.lang.String r0 = "HIGHLIGHT"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r2 = "highlighter"
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.brush.BrushMobHelpKt.LJIILIIL(java.lang.String, X.0T3x, java.lang.Boolean):void");
    }

    public static final void LJIIL(InterfaceC744940T3x publishViewModel, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(publishViewModel, "publishViewModel");
        CreativeMonitorExperiment.LJII("select_graffiti_brush", new ALambdaS3S2110000_17(publishViewModel, str, str2, z, 0));
    }
}
