package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.C19256110Ey;
import X.C506250JmW;
import X.InterfaceC1214170ham;
import X.InterfaceC19256010Ex;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailTabLayoutPresenter;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.book.view.LearningBoldTextView;
import com.bytedance.ies.uikit.viewpager.SSViewPager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookDetailTabLayoutPresenter extends LearningBookDetailBasePresenter implements InterfaceC19256010Ex {
    public SSViewPager e;
    public View f;
    public DmtTabLayout g;
    public Integer h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 25));
    public int j = -1;

    public final C19256110Ey b0() {
        return (C19256110Ey) this.i.getValue();
    }

    @Override // X.C10FX
    public final void X() {
        a0().f7601m.observe(getFragment(), new C506250JmW(new ALambdaS922S0100000_38(this, 41)));
    }

    @Override // X.C10FX
    public final void W() {
        this.g = (DmtTabLayout) getQuery().find(R.id.okr).view();
        this.e = (SSViewPager) U(R.id.okz);
        this.f = U(R.id.okh);
        DmtTabLayout dmtTabLayout = this.g;
        SSViewPager sSViewPager = null;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout = null;
        }
        dmtTabLayout.LJIJJ(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
        DmtTabLayout dmtTabLayout2 = this.g;
        if (dmtTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout2 = null;
        }
        dmtTabLayout2.setCustomTabViewResId(R.layout.__res_0x7f0d2157);
        SSViewPager sSViewPager2 = this.e;
        if (sSViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            sSViewPager = sSViewPager2;
        }
        dmtTabLayout2.setupWithViewPager(sSViewPager);
        dmtTabLayout2.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.10Fc
            @Override // X.InterfaceC1214170ham
            public final void LIZ(DmtTabLayout.Tab tab) {
                tab.LIZIZ();
            }
        });
        dmtTabLayout2.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.10Fb
            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabReselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabUnselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabSelected(DmtTabLayout.Tab tab) {
                boolean z;
                int position;
                int size;
                C2235411CUm c2235411CUm;
                AnonymousClass1042 anonymousClass1042;
                LearningBookDetailTabLayoutPresenter learningBookDetailTabLayoutPresenter = this.a;
                int i = learningBookDetailTabLayoutPresenter.j;
                int position2 = 0;
                if (i != -1) {
                    z = true;
                } else {
                    z = false;
                }
                learningBookDetailTabLayoutPresenter.c0(i, z);
                LearningBookDetailTabLayoutPresenter learningBookDetailTabLayoutPresenter2 = this.a;
                learningBookDetailTabLayoutPresenter2.getClass();
                if (tab != null) {
                    position = tab.getPosition();
                } else {
                    position = 0;
                }
                List<AnonymousClass1042> value = learningBookDetailTabLayoutPresenter2.a0().f7601m.getValue();
                if (value != null) {
                    size = value.size();
                } else {
                    size = 0;
                }
                if (size > position) {
                    if (value != null) {
                        anonymousClass1042 = value.get(position);
                    } else {
                        anonymousClass1042 = null;
                    }
                    learningBookDetailTabLayoutPresenter2.a0().l.postValue(anonymousClass1042);
                }
                Integer num = this.a.h;
                if (num != null && num.intValue() == 1 && tab != null && (c2235411CUm = tab.LJII) != null) {
                    int screenWidth = (int) (ScreenUtils.getScreenWidth(this.a.getQContext().context()) * 0.15f);
                    ViewGroup.LayoutParams layoutParams = c2235411CUm.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(screenWidth - DuxUnitExtensionKt.dp2px(16), 0, screenWidth, 0);
                    c2235411CUm.requestLayout();
                }
                LearningBookDetailViewModel learningBookDetailViewModelA0 = this.a.a0();
                if (tab != null) {
                    position2 = tab.getPosition();
                }
                learningBookDetailViewModelA0.p = position2;
            }
        });
    }

    @Override // X.InterfaceC19256010Ex
    public final void l2(int i) {
        int iLIZ;
        DmtTabLayout dmtTabLayout = null;
        if (i == 0) {
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("divider");
                view = null;
            }
            view.setBackground(b0().LIZLLL(R.drawable.__res_0x7f0841d2));
        } else {
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("divider");
                view2 = null;
            }
            view2.setBackground(b0().LIZIZ(R.drawable.__res_0x7f0841d2));
        }
        if (i == 0) {
            iLIZ = b0().LIZJ(R.color.TextPrimary);
        } else {
            iLIZ = b0().LIZ(R.color.TextPrimary);
        }
        DmtTabLayout dmtTabLayout2 = this.g;
        if (dmtTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout2 = null;
        }
        dmtTabLayout2.setSelectedTabIndicatorColor(iLIZ);
        DmtTabLayout dmtTabLayout3 = this.g;
        if (dmtTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        } else {
            dmtTabLayout = dmtTabLayout3;
        }
        dmtTabLayout.invalidate();
        this.j = i;
        c0(i, true);
    }

    public final void c0(int i, boolean z) {
        LearningBoldTextView learningBoldTextView;
        LearningBoldTextView learningBoldTextView2;
        LearningBoldTextView learningBoldTextView3;
        DmtTabLayout dmtTabLayout = this.g;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout = null;
        }
        int tabCount = dmtTabLayout.getTabCount();
        if (tabCount >= 0) {
            int i2 = 0;
            while (true) {
                DmtTabLayout dmtTabLayout2 = this.g;
                if (dmtTabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    dmtTabLayout2 = null;
                }
                DmtTabLayout.Tab tabAt = dmtTabLayout2.getTabAt(i2);
                if (tabAt != null) {
                    if (z) {
                        View customView = tabAt.getCustomView();
                        if (customView != null && (learningBoldTextView3 = (LearningBoldTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, android.R.id.text1)) != null) {
                            if (i == 0) {
                                if (tabAt.LIZ()) {
                                    learningBoldTextView3.setTextColor(b0().LIZJ(R.color.TextPrimary));
                                    learningBoldTextView3.setStrokeWidth(0.9f);
                                } else {
                                    learningBoldTextView3.setTextColor(b0().LIZJ(R.color.__res_0x7f060198));
                                    learningBoldTextView3.setStrokeWidth(0.0f);
                                }
                            } else if (tabAt.LIZ()) {
                                learningBoldTextView3.setTextColor(b0().LIZ(R.color.TextPrimary));
                                learningBoldTextView3.setStrokeWidth(0.9f);
                            } else {
                                learningBoldTextView3.setTextColor(b0().LIZ(R.color.__res_0x7f060198));
                                learningBoldTextView3.setStrokeWidth(0.0f);
                            }
                        }
                    } else if (tabAt.LIZ()) {
                        View customView2 = tabAt.getCustomView();
                        if (customView2 != null && (learningBoldTextView2 = (LearningBoldTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, android.R.id.text1)) != null) {
                            learningBoldTextView2.setStrokeWidth(0.9f);
                        }
                    } else {
                        View customView3 = tabAt.getCustomView();
                        if (customView3 != null && (learningBoldTextView = (LearningBoldTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView3, android.R.id.text1)) != null) {
                            learningBoldTextView.setStrokeWidth(0.0f);
                        }
                    }
                }
                if (i2 != tabCount) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
