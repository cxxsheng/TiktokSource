package com.ss.android.ugc.aweme.poi.ui.comment;

import X.C05L6;
import X.C05L9;
import X.C13428057f;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.newfollow.ui.AutoWarpView;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommentGradeAutoWarpAdapter extends C05L9 {
    public final int LIZJ;
    public final List<PoiTagRateGradeStruct> LIZLLL;
    public final AutoWarpView LJ;
    public final FrameLayout LJFF;
    public final View LJI;
    public final boolean LJII;
    public Function1<? super Integer, Unit> LJIIIIZZ;
    public Function0<Unit> LJIIIZ;
    public final List<C05L6> LJIIJ;
    public int LJIIJJI;
    public C13428057f LJIIL;
    public boolean LJIILIIL;

    @Override // X.C05L9
    public final int LIZ() {
        return this.LIZLLL.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    @Override // X.C05L9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZIZ(int r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r1 = r7.LIZJ
            r3 = 1
            if (r1 == 0) goto L81
            if (r1 == r3) goto L7d
            r0 = 2
            if (r1 != r0) goto L81
            r6 = 2131568924(0x7f0d291c, float:1.876346E38)
        Ld:
            X.05L6 r4 = new X.05L6
            android.content.Context r0 = r7.LIZ
            r5 = 0
            if (r0 != 0) goto L1a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L1a:
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            android.view.ViewGroup r1 = r7.LIZIZ
            if (r1 != 0) goto L28
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r5
        L28:
            r0 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r6, r1, r0)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.<init>(r7, r1)
            java.util.List<com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct> r0 = r7.LIZLLL
            java.lang.Object r2 = r0.get(r8)
            com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct r2 = (com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct) r2
            r4.LIZLLL = r2
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.LIZIZ
            if (r2 == 0) goto L45
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r2.selectedUri
        L45:
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIIJJI(r5, r0)
            com.bytedance.dux.widget.DuxCheckedTextView r1 = r4.LIZJ
            if (r2 == 0) goto L7a
            java.lang.String r0 = r2.text
            if (r0 == 0) goto L7a
        L50:
            r1.setText(r0)
            java.util.List<X.05L6> r0 = r7.LJIIJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4)
            int r1 = r7.LJIIJJI
            int r0 = r2.type
            if (r1 == r0) goto L61
            r3 = 0
        L61:
            r4.LIZ(r3)
            kotlin.jvm.internal.ALambdaS475S0200000_2 r3 = new kotlin.jvm.internal.ALambdaS475S0200000_2
            r0 = 45
            r3.<init>(r4, r7, r0)
            android.view.View r2 = r4.LIZ
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 3417(0xd59, float:4.788E-42)
            r1.<init>(r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.view.View r0 = r4.LIZ
            return r0
        L7a:
            java.lang.String r0 = ""
            goto L50
        L7d:
            r6 = 2131568923(0x7f0d291b, float:1.8763458E38)
            goto Ld
        L81:
            r6 = 2131568925(0x7f0d291d, float:1.8763462E38)
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.comment.CommentGradeAutoWarpAdapter.LIZIZ(int):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentGradeAutoWarpAdapter(int i, List<? extends PoiTagRateGradeStruct> list, AutoWarpView tagAutoWarpView, int i2, FrameLayout frameLayout, View view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(tagAutoWarpView, "tagAutoWarpView");
        this.LIZJ = i;
        this.LIZLLL = list;
        this.LJ = tagAutoWarpView;
        this.LJFF = frameLayout;
        this.LJI = view;
        this.LJII = z;
        this.LJIIJ = new ArrayList();
        if (i2 == -1 && z2 && (!list.isEmpty())) {
            i2 = ((PoiTagRateGradeStruct) list.get(0)).type;
        }
        this.LJIIJJI = i2;
        this.LJIILIIL = true;
    }
}
