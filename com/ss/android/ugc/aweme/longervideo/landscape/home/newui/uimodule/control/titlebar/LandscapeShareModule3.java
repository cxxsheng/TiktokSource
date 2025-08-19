package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C2266508nc;
import X.C2297808sf;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class LandscapeShareModule3 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeShareModule3";
    }

    public LandscapeShareModule3() {
        super(R.id.p64);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeSimplePresenter(fragment) { // from class: X.08nZ
            public LandscapeFeedItem f;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                EventBusWrapper.unregister(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            public final String LLJZIJLIL(long j) {
                if (j > 0 && C1695730u7U.LIZJ(LLJLILLLLZIIL().getAweme())) {
                    String strLIZIZ = C1HGI.LIZIZ(j);
                    Intrinsics.checkNotNull(strLIZIZ);
                    return strLIZIZ;
                }
                return "分享";
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) {
                long shareCount;
                AwemeStatistics statistics;
                Intrinsics.checkNotNullParameter(model, "model");
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJJ(model.getAweme()) && !LLJLIL().b2) {
                    getQuery().gone();
                    return;
                }
                this.f = model;
                C2266508nc c2266508nc = (C2266508nc) getQuery().viewNullable();
                if (c2266508nc != null) {
                    Aweme aweme = model.getAweme();
                    if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                        shareCount = statistics.getShareCount();
                    } else {
                        shareCount = 0;
                    }
                    c2266508nc.setText(LLJZIJLIL(shareCount));
                }
                getQuery().clickListener(new ACListenerS42S0100000_4(this, 403));
                C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
                C0HHR.LIZ(getView(), "分享");
                if (!EventBusWrapper.isRegistered(this)) {
                    EventBusWrapper.register(this);
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
                Long shareCount;
                AwemeStatistics statistics;
                Aweme aweme;
                Aweme aweme2;
                String aid = null;
                if (iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getAid() != null && (shareCount = iMFakeWriteAwemeShareCountEvent.getShareCount()) != null) {
                    long jLongValue = shareCount.longValue();
                    LandscapeFeedItem landscapeFeedItem = this.f;
                    if (landscapeFeedItem != null && (aweme2 = landscapeFeedItem.getAweme()) != null) {
                        statistics = aweme2.getStatistics();
                    } else {
                        statistics = null;
                    }
                    long addCount = jLongValue + iMFakeWriteAwemeShareCountEvent.getAddCount();
                    if (statistics != null) {
                        String aid2 = iMFakeWriteAwemeShareCountEvent.getAid();
                        LandscapeFeedItem landscapeFeedItem2 = this.f;
                        if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                            aid = aweme.getAid();
                        }
                        if (TextUtils.equals(aid2, aid)) {
                            statistics.setShareCount(addCount);
                            C2266508nc c2266508nc = (C2266508nc) getQuery().viewNullable();
                            if (c2266508nc != null) {
                                c2266508nc.setText(LLJZIJLIL(addCount));
                            }
                        }
                    }
                }
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        if (com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService.Companion.LIZ().LJJ(r1) != false) goto L26;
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
            r5 = 8
            if (r0 != 0) goto L9
            return r5
        L9:
            if (r7 != 0) goto Lc
            return r5
        Lc:
            boolean r4 = r7 instanceof com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem
            r0 = 0
            if (r4 == 0) goto L14
            r0 = r7
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
        L14:
            r3 = 0
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L57
            boolean r0 = r0.isCopyRightLongVideo()
        L21:
            r2 = 1
            if (r0 == 0) goto L46
            if (r4 == 0) goto L5a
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
        L46:
            if (r4 == 0) goto L59
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r7 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r7
            if (r7 == 0) goto L59
            com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams r0 = r7.getEnterParams()
            if (r0 == 0) goto L59
            boolean r0 = r0.c
            if (r0 != r2) goto L59
            return r5
        L57:
            r0 = 0
            goto L21
        L59:
            return r3
        L5a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeShareModule3.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2266508nc c2266508nc = new C2266508nc(context);
        C2266508nc.LIZJ(c2266508nc, R.drawable.__res_0x7f082ad1, null, 14);
        FontMode fontMode = FontMode.LargeFont115;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ.isLargeFontMode() || iLargeFontModeServiceLIZ.isElderModeEnable()) {
            float fApplyDimension = TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * fontMode.getFontScale();
            c2266508nc.LIZLLL(fApplyDimension, fApplyDimension);
            C2266508nc.LJ(c2266508nc, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 19.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 12.8d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C2266508nc.LIZJ(c2266508nc, R.drawable.__res_0x7f082ad1, null, 14);
        }
        c2266508nc.getRootFrameLayout().setMinimumWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c2266508nc.getRootFrameLayout().setMinimumHeight(0);
        c2266508nc.getTextView().setMaxLines(1);
        c2266508nc.getTextView().LJIJJ();
        FrameLayout rootFrameLayout = c2266508nc.getRootFrameLayout();
        ViewGroup.LayoutParams layoutParams = rootFrameLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootFrameLayout, layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            int i = C2297808sf.LIZIZ;
            layoutParams2.setMargins(0, i, 0, i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2266508nc, layoutParams2);
            return c2266508nc;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
