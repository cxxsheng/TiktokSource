package com.ss.android.ugc.aweme.discover.ui.live.user.reserve;

import X.C0YHY;
import X.C875750YHa;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveForcastHolder {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final View LIZ;
    public final ScrollToOpenLayout LIZIZ;
    public final View LIZJ;
    public final RecyclerView LIZLLL;
    public final C875750YHa LJ;
    public final TextView LJFF;
    public final View LJI;
    public SearchLiveUserStruct LJII;
    public SearchLiveUserMob LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    public final void LIZIZ(boolean z) {
        if (z) {
            this.LJFF.setText(R.string.__res_0x7f11790e);
            this.LJFF.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getContext().getResources(), R.color.__res_0x7f060198));
        } else {
            this.LJFF.setText(R.string.__res_0x7f11790d);
            this.LJFF.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getContext().getResources(), R.color.__res_0x7f060156));
        }
    }

    public SearchLiveForcastHolder(View itemView, int i, C0YHY bindParams) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(bindParams, "bindParams");
        this.LIZ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wy__res_0x7f0a9619);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (ScrollToOpenLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hint);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LIZLLL = recyclerView;
        C875750YHa c875750YHa = new C875750YHa(bindParams);
        this.LJ = c875750YHa;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJFF = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tgh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(338));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(339));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 741));
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        recyclerView.setAdapter(c875750YHa);
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0YFm
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(GlobalContext.getContext(), 8.0f));
            }
        });
        itemView.setClipToOutline(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct r13, boolean r14, com.ss.android.ugc.aweme.search.mob.ItemMobParam r15, com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.live.user.reserve.SearchLiveForcastHolder.LIZ(com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct, boolean, com.ss.android.ugc.aweme.search.mob.ItemMobParam, com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob, boolean, boolean):void");
    }
}
