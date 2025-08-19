package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC21647719h2;
import X.AbstractC2377509De;
import X.C565630M0g;
import Y.AObserverS256S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ArticleProfileScrollManagerPresenter extends AbstractC2377509De {
    public ScrollableViewPager b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1163));

    @Override // X.AbstractC2377409Dd
    public final void U() {
        final FragmentActivity fragmentActivityActivity = getQContext().activity();
        AbstractC21647719h2.w.getClass();
        final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityActivity);
        ScrollableViewPager scrollableViewPager = (ScrollableViewPager) getQuery().find(R.id.a41).view();
        this.b = scrollableViewPager;
        ScrollableViewPager scrollableViewPager2 = null;
        if (scrollableViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            scrollableViewPager = null;
        }
        scrollableViewPager.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0hug
            public boolean a;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                abstractC21647719h2LIZ.Nl1(i);
                if (i != 0) {
                    if (i == 1) {
                        this.a = true;
                        return;
                    }
                    return;
                }
                this.a = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r7) {
                /*
                    r6 = this;
                    androidx.fragment.app.FragmentActivity r0 = r2
                    X.1BRt r0 = X.C2209211BRs.LIZ(r0)
                    X.1BSi r1 = r0.f
                    java.lang.String r0 = "page_root"
                    X.C2209371BSi.LJ(r1, r0, r7)
                    r4 = 1
                    if (r7 != r4) goto L38
                    boolean r0 = r6.a
                    if (r0 == 0) goto L38
                    X.0doM r5 = X.C1068830doM.LIZ
                    com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfileScrollManagerPresenter r0 = r3
                    X.08Yc r0 = r0.a
                    r3 = 0
                    if (r0 == 0) goto L4f
                    com.ss.android.ugc.aweme.article.ArticleDetailParams r2 = r0.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
                    if (r0 == 0) goto L29
                    java.lang.String r1 = r0.getAuthorUid()
                    if (r1 != 0) goto L2b
                L29:
                    java.lang.String r1 = ""
                L2b:
                    com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfileScrollManagerPresenter r0 = r3
                    X.08Yc r0 = r0.a
                    if (r0 == 0) goto L33
                    com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.b
                L33:
                    java.lang.String r0 = "slide"
                    r5.LIZIZ(r2, r1, r3, r0)
                L38:
                    com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfileScrollManagerPresenter r0 = r3
                    kotlin.Lazy r0 = r0.c
                    java.lang.Object r0 = r0.getValue()
                    X.0dnl r0 = (X.C1068460dnl) r0
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.g
                    if (r7 == 0) goto L47
                    r4 = 0
                L47:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                    r1.postValue(r0)
                    return
                L4f:
                    r2 = r3
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1226510hug.onPageSelected(int):void");
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                abstractC21647719h2LIZ.Ml1(f, i, i2);
            }
        });
        abstractC21647719h2LIZ.xl1(fragmentActivityActivity, new AObserverS256S0100000_26(this, 99));
        abstractC21647719h2LIZ.zl1(fragmentActivityActivity, new AObserverS256S0100000_26(this, 100));
        abstractC21647719h2LIZ.yl1(fragmentActivityActivity, new AObserverS256S0100000_26(this, 101));
        ScrollableViewPager scrollableViewPager3 = this.b;
        if (scrollableViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            scrollableViewPager2 = scrollableViewPager3;
        }
        TimonTransmit.android_view_View_postDelayed(scrollableViewPager2, new Runnable() { // from class: X.0XM1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StatusBarUtil.LJ(fragmentActivityActivity, !TiktokSkinHelper.isNightMode());
            }
        }, 150L);
    }
}
