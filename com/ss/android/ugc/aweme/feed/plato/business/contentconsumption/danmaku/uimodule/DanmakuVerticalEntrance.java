package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule;

import X.C21620319cc;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class DanmakuVerticalEntrance extends QUIModule {
    public final Lazy a;
    public View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DanmakuVerticalEntrance";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return (List) this.a.getValue();
    }

    public DanmakuVerticalEntrance() {
        super(R.id.fn__res_0x7f0a28f1);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 396));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (X.C1693080u3D.LJIIIZ(r2) == false) goto L24;
     */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto Lb
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r5
        L6:
            r3 = 8
            if (r5 != 0) goto Ld
            return r3
        Lb:
            r5 = 0
            goto L6
        Ld:
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            java.lang.String r2 = "getService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = r0.O()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r1 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            boolean r0 = r1.v0(r0)
            if (r0 != 0) goto L52
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.getAweme()
            X.0u2q r0 = com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII.LIZ()
            r1 = 1
            if (r0 == 0) goto L5c
            boolean r0 = r0.LIZJ()
            if (r0 != r1) goto L5c
            if (r2 == 0) goto L5c
            boolean r0 = X.C1693080u3D.LJIIZILJ(r2)
            if (r0 != r1) goto L5c
            boolean r0 = X.C1693090u3E.LJII(r2)
            if (r0 == 0) goto L5c
            boolean r0 = X.C1693080u3D.LJIIIZ(r2)
            if (r0 != 0) goto L5c
        L52:
            X.0tTq r0 = new X.0tTq
            r0.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            r3 = 0
            return r3
        L5c:
            X.0tTr r0 = new X.0tTr
            r0.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        Integer numLJIILIIL = C21620319cc.LIZIZ.LIZJ().LJIILIIL();
        if (numLJIILIIL != null) {
            iIntValue = numLJIILIIL.intValue();
        } else {
            iIntValue = 4;
        }
        marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        return frameLayout;
    }
}
