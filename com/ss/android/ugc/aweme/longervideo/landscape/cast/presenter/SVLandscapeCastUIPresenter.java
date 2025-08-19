package com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter;

import X.C094F;
import X.C1D7C;
import X.C2264931DeC;
import X.C2335708ym;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SVLandscapeCastUIPresenter extends LandscapeFragmentBasePresenter {
    public View u;
    public final ICastService v;
    public final C094F w;

    /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL() {
        /*
            r5 = this;
            super.LLJJL()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r5.l
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
        Lb:
            kotlin.jvm.internal.ALambdaS932S0100000_48 r1 = new kotlin.jvm.internal.ALambdaS932S0100000_48
            r0 = 258(0x102, float:3.62E-43)
            r1.<init>(r5, r0)
            X.1De9 r2 = X.C1671140tTp.LIZ(r2, r1)
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLongVideoAutoPlayOptExperiment.LIZ()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L9f
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils.LIZ
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r5.l
            boolean r0 = com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils.LJFF(r0)
            if (r0 == 0) goto L9f
            X.094F r0 = r5.w
            if (r0 == 0) goto L39
            X.1DeC r1 = r0.LJIILL()
            if (r1 == 0) goto L39
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.setValue(r0)
        L39:
            X.094F r0 = r5.w
            if (r0 == 0) goto L46
            X.1DeC r0 = r0.LJI()
            if (r0 == 0) goto L46
            r0.setValue(r2)
        L46:
            X.094F r0 = r5.w
            if (r0 == 0) goto L9d
            X.1DeC r0 = r0.LIZJ()
            if (r0 == 0) goto L9d
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9d
            X.094F r0 = r5.w
            if (r0 == 0) goto L9d
            X.1DeC r0 = r0.LJIJJ()
            if (r0 == 0) goto L9d
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9d
        L72:
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = r5.v
            r0.LIZLLL(r2)
            if (r4 == 0) goto L9c
            X.094F r0 = r5.w
            if (r0 == 0) goto L88
            X.1DeC r1 = r0.LIZJ()
            if (r1 == 0) goto L88
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L88:
            X.094F r0 = r5.w
            if (r0 == 0) goto L97
            X.1DeC r1 = r0.LJIIJJI()
            if (r1 == 0) goto L97
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L97:
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = r5.v
            r0.LJIIZILJ(r2)
        L9c:
            return
        L9d:
            r4 = 0
            goto L72
        L9f:
            X.094F r0 = r5.w
            if (r0 == 0) goto L39
            X.1DeC r1 = r0.LJIILL()
            if (r1 == 0) goto L39
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.setValue(r0)
            goto L39
        Lb1:
            r2 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.SVLandscapeCastUIPresenter.LLJJL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVLandscapeCastUIPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ICastService.Companion companion = ICastService.LIZ;
        this.v = companion.getInstance();
        this.w = companion.getInstance().getViewModel();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C2264931DeC c2264931DeCLJII;
        Intrinsics.checkNotNullParameter(view, "view");
        if (CastUtils.LJFF(qModel)) {
            if (!C1D7C.LIZ()) {
                return;
            }
        } else {
            Lazy lazy = SVCastIconShowExperiment.LIZ;
            if (!SVCastIconShowExperiment.LIZJ(LLJZ().y1)) {
                return;
            }
        }
        C094F c094f = this.w;
        if (c094f != null && (c2264931DeCLJII = c094f.LJII()) != null) {
            c2264931DeCLJII.observe(getQContext().lifecycleOwner(), new C2335708ym(new ALambdaS477S0200000_4(this, view, 48)));
        }
    }
}
