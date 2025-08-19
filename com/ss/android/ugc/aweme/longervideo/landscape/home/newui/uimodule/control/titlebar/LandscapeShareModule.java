package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C2297808sf;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeShareModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeShareModule";
    }

    public LandscapeShareModule() {
        super(R.id.p63);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeSimplePresenter(fragment) { // from class: X.08nN
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) {
                Intrinsics.checkNotNullParameter(model, "model");
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJJ(model.getAweme()) && !LLJLIL().b2) {
                    getQuery().gone();
                    return;
                }
                getQuery().clickListener(new ACListenerS42S0100000_4(this, 402));
                C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
                C0HHR.LIZ(getView(), "分享");
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        if (com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService.Companion.LIZ().LJJ(r1) != false) goto L25;
     */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            boolean r0 = X.C2315108vS.LJIIIIZZ(r7)
            r5 = 1
            r0 = r0 ^ 1
            r4 = 8
            if (r0 != 0) goto Lc
            return r4
        Lc:
            if (r7 != 0) goto Lf
            return r4
        Lf:
            boolean r3 = r7 instanceof com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem
            r0 = 0
            if (r3 == 0) goto L17
            r0 = r7
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
        L17:
            r2 = 0
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L48
            boolean r0 = r0.isCopyRightLongVideo()
            if (r0 == 0) goto L48
            if (r3 == 0) goto L5a
            r0 = r7
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            if (r1 == 0) goto L5a
            boolean r0 = r1.isCopyRightLongVideo()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService$Companion r0 = com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService r0 = com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService.Companion.LIZ()
            boolean r0 = r0.LJJ(r1)
            if (r0 == 0) goto L5a
        L48:
            if (r3 == 0) goto L59
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r7 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r7
            if (r7 == 0) goto L59
            com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams r0 = r7.getEnterParams()
            if (r0 == 0) goto L59
            boolean r0 = r0.c
            if (r0 != r5) goto L59
            return r4
        L59:
            return r2
        L5a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeShareModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int i;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = null;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        int i2 = C2297808sf.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            int i3 = C2297808sf.LIZJ;
            layoutParams.setMargins(i3, i3, i3, i3);
        } else {
            int i4 = C2297808sf.LIZIZ;
            int i5 = C2297808sf.LIZJ;
            layoutParams.setMargins(i4, i5, i4, i5);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        if (LandscapeLayoutUIOpt.LJ()) {
            i = R.drawable.__res_0x7f082ad1;
        } else {
            i = R.drawable.__res_0x7f082ad3;
        }
        Drawable drawable2 = ContextCompat.getDrawable(context, i);
        if (drawable2 != null && (drawableMutate = drawable2.mutate()) != null) {
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            drawable = drawableMutate;
        }
        duxImageView.setImageDrawable(drawable);
        return duxImageView;
    }
}
