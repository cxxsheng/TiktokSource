package com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter;

import X.C1550910qLu;
import X.C1554520qRj;
import X.C21400218iD;
import android.animation.ObjectAnimator;
import android.os.Build;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchBottomDownloadPresenter extends BaseSearchBottomPresenter {
    public int LJIIL;
    public ObjectAnimator LJIILIIL;
    public ObjectAnimator LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public void LJIIJ() {
        super.LJIIJ();
        this.LJIIL = 0;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public final void LJIILIIL() {
        this.LJIIJ = false;
        LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public void LJIIL() {
        C1554520qRj c1554520qRjLIZ = C1550910qLu.LIZ(this.LIZIZ, "button");
        ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIILL(this.LJ, c1554520qRjLIZ, new ALambdaS852S0100000_21(this, 161), new ALambdaS852S0100000_21(this, 162)).execute();
    }

    public final void LJIJ() {
        ObjectAnimator objectAnimator = this.LJIILIIL;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.LJIILJJIL;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        View downloadMask1 = this.LIZ.getDownloadMask1();
        if (downloadMask1 != null) {
            downloadMask1.setVisibility(8);
        }
        View downloadMask2 = this.LIZ.getDownloadMask2();
        if (downloadMask2 != null) {
            downloadMask2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    public int LJ(boolean z) {
        if (z) {
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f081f89);
            numValueOf.intValue();
            if (LJII()) {
                return numValueOf.intValue();
            }
            return R.drawable.__res_0x7f081f8a;
        }
        return R.drawable.__res_0x7f081f88;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBottomDownloadPresenter(SearchAdBottomBar searchAdBottomBar, Aweme aweme) {
        super(searchAdBottomBar, aweme);
        Intrinsics.checkNotNullParameter(searchAdBottomBar, "searchAdBottomBar");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public void LJIIZILJ(String str, int i) {
        SearchAdBottomBar searchAdBottomBar = this.LIZ;
        DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
        if (bottomBarText != null) {
            bottomBarText.setText(str);
        }
        int i2 = this.LJIIL;
        if (i2 != i) {
            if (i2 != 0 && i2 != 5) {
                if (Build.VERSION.SDK_INT >= 28) {
                    DmtTextView bottomBarText2 = searchAdBottomBar.getBottomBarText();
                    if (bottomBarText2 != null) {
                        bottomBarText2.setAccessibilityPaneTitle(str);
                    }
                } else {
                    DmtTextView bottomBarText3 = searchAdBottomBar.getBottomBarText();
                    if (bottomBarText3 != null) {
                        bottomBarText3.announceForAccessibility(str);
                    }
                }
            }
            this.LJIIL = i;
            if (i == 2) {
                ObjectAnimator objectAnimator = this.LJIILIIL;
                if (objectAnimator == null || !objectAnimator.isRunning()) {
                    View downloadMask1 = this.LIZ.getDownloadMask1();
                    if (downloadMask1 != null) {
                        downloadMask1.setVisibility(0);
                    }
                    View downloadMask2 = this.LIZ.getDownloadMask2();
                    if (downloadMask2 != null) {
                        downloadMask2.setVisibility(0);
                    }
                    float screenWidth = UIUtils.getScreenWidth(this.LJ);
                    float f = -screenWidth;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getDownloadMask1(), "translationX", f, screenWidth);
                    objectAnimatorOfFloat.setDuration(4000L);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.start();
                    this.LJIILIIL = objectAnimatorOfFloat;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZ.getDownloadMask2(), "translationX", f, screenWidth);
                    objectAnimatorOfFloat2.setDuration(4000L);
                    objectAnimatorOfFloat2.setStartDelay(1000L);
                    objectAnimatorOfFloat2.setRepeatCount(-1);
                    objectAnimatorOfFloat2.start();
                    this.LJIILJJIL = objectAnimatorOfFloat2;
                }
            } else {
                LJIJ();
            }
            int i3 = this.LJIIL;
            if (i3 != 2 && i3 != 3 && i3 != 4) {
                searchAdBottomBar.LIZ(true);
            } else {
                LJIILLIIL();
            }
        }
    }
}
