package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block;

import X.AbstractC866550XsI;
import X.C1175330ga8;
import X.C863750Xnm;
import X.C900420ZDx;
import X.InterfaceC866220Xrl;
import X.InterfaceC868510XvS;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS468S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public class StaggerBottomBlock {
    public final View LIZ;
    public final String LIZIZ;
    public Aweme LIZJ;
    public ItemMobParam LIZLLL;
    public InterfaceC868510XvS LJ;
    public InterfaceC866220Xrl LJFF;
    public final ACListenerS58S0100000_21 LJI;
    public TextView LJII;
    public final DuxTextView LJIIIIZZ;
    public final ConstraintLayout LJIIIZ;
    public final int LJIIJ;
    public String LJIIJJI;

    public void LJ() {
        throw null;
    }

    public final void LIZLLL() {
        Lazy lazy = DualColumnCoverStyleUi.LIZ;
        DuxTextView view = this.LJIIIIZZ;
        AFLambdaS356S0000000_4 originSizeFun = AFLambdaS356S0000000_4.get$arr$(230);
        AFLambdaS468S0000000_1 scaleFun = AFLambdaS468S0000000_1.get$arr$(1);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(originSizeFun, "originSizeFun");
        Intrinsics.checkNotNullParameter(scaleFun, "scaleFun");
        DualColumnCoverStyleUi.LIZIZ(view, (AbstractC866550XsI) DualColumnCoverStyleUi.LIZ.getValue(), originSizeFun, scaleFun);
    }

    public void LIZJ(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d31d6);
        C863750Xnm.LIZ(viewStub);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._12h_res_0x7f0ab63c);
    }

    public static String LIZIZ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.areEqual(desc, "")) {
            return "";
        }
        try {
            return StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(desc, "\n", " ", false, 4, (Object) null)).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.blo.sta104", "gfildes1", "java/lang/Exception", ProfileManager.VERSION);
            return desc;
        }
    }

    public StaggerBottomBlock(View itemView) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = "StaggerBottomAvatar";
        Context context = itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C900420ZDx.LIZ(fragmentActivity);
        this.LJI = new ACListenerS58S0100000_21((StaggerVideoBottomBlock) this, 48);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIIZZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIIZ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fwl);
        this.LJIIJ = C1175330ga8.LJ("#FF161823");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_a_res_0x7f0a0cc2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LIZJ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.dux.text.DuxTextView r2 = r3.LJIIIIZZ
            java.lang.String r0 = r4.getDesc()
            java.lang.String r1 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L5a
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r0 != 0) goto L5a
            r0 = 8
        L19:
            r2.setVisibility(r0)
            java.lang.String r0 = r4.getDesc()
            if (r0 == 0) goto L56
            int r0 = r0.length()
            if (r0 == 0) goto L56
            java.lang.String r0 = r4.getDesc()
            if (r0 != 0) goto L58
        L2e:
            java.lang.String r0 = LIZIZ(r1)
            r2.setText(r0)
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r0 == 0) goto L48
            r3.LJ()
            com.bytedance.dux.text.DuxTextView r1 = r3.LJIIIIZZ
            r0 = 1099169792(0x41840000, float:16.5)
            float r0 = X.C901003Xh.LIZ(r0)
            int r0 = (int) r0
            r1.setLineHeight(r0)
        L48:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings.LIZ()
            if (r0 == 0) goto L5c
            java.lang.String r1 = "StaggerBottomBlock"
            java.lang.String r0 = "[bindDesc] fixMultiColumnUiDisable"
            X.C1181120gjT.LIZ(r1, r0)
            return
        L56:
            java.lang.String r0 = "发布了内容"
        L58:
            r1 = r0
            goto L2e
        L5a:
            r0 = 0
            goto L19
        L5c:
            r0 = 1077936128(0x40400000, float:3.0)
            float r2 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            com.bytedance.dux.text.DuxTextView r1 = r3.LJIIIIZZ
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setLineSpacing(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[bindDesc] setLineSpacing:"
            r1.append(r0)
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = r3.LJIIJJI
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
