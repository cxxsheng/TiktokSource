package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter;

import X.C1181130gjU;
import X.C1205740hNB;
import X.C1206030hNe;
import X.C1206220hNx;
import X.C850810XJc;
import X.C850820XJd;
import Y.AObjectS164S0100000_26;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class QueryImagePresenter extends BaseQueryCardPresenter {
    public final Function3<Integer, Integer, Boolean, SizeF> g;
    public View h;
    public ConstraintLayout i;
    public SmartImageView j;
    public ImageView k;
    public View l;
    public Size r;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12022m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 627));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 628));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 293));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 292));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 626));
    public final AObjectS164S0100000_26 s = new AObjectS164S0100000_26(this, 120);

    public final C1206030hNe Z() {
        return (C1206030hNe) this.f12022m.getValue();
    }

    public final C1206220hNx a0() {
        return (C1206220hNx) this.n.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QueryImagePresenter(Function3<? super Integer, ? super Integer, ? super Boolean, SizeF> function3) {
        this.g = function3;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    public final void X(C1205740hNB event) {
        C850810XJc c850810XJc;
        Intrinsics.checkNotNullParameter(event, "event");
        String eventName = event.LIZ;
        XReadableMap params = event.LIZIZ;
        C1206030hNe c1206030hNeZ = Z();
        if (c1206030hNeZ != null) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(params, "params");
            if (Intrinsics.areEqual(eventName, "ai_switch_question")) {
                int i = params.getInt("question_index");
                C850820XJd c850820XJd = c1206030hNeZ.LJI;
                if (c850820XJd != null && (c850810XJc = c850820XJd.LIZJ) != null) {
                    c850810XJc.setSelectedIndex(i);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("QueryQuestionHolder.appendEvent: eventName = ");
                sb.append(eventName);
                sb.append(", questionIndex = ");
                sb.append(i);
                C1181130gjU.LIZJ("SearchAiQueryCard", StringBuilderCache.release(sb));
            }
        }
        if (a0() != null) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(params, "params");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3 A[PHI: r18 r20
      0x00b3: PHI (r18v4 com.ss.android.ugc.aweme.base.model.UrlModel) = (r18v1 com.ss.android.ugc.aweme.base.model.UrlModel), (r18v5 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:84:0x00fd, B:59:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r20v5 boolean) = (r20v2 boolean), (r20v6 boolean) binds: [B:84:0x00fd, B:59:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel.BindStat r28) {
        /*
            Method dump skipped, instructions count: 1794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryImagePresenter.Y(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel$BindStat):void");
    }

    public static void b0(Size size, View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = size.getWidth();
                layoutParams.height = size.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}
