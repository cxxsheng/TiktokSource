package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C1BV7;
import X.C2401111IsM;
import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.HomePageTopTabIndicatorType;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.homepage.experiment.HpSupportTopTabSelectIndicatorStyle;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TopRecIndicatorSpecial implements ISpecialContentViewModify {
    public static volatile TopRecIndicatorSpecial LIZIZ;

    public static TopRecIndicatorSpecial LIZIZ() {
        if (LIZIZ == null) {
            synchronized (TopRecIndicatorSpecial.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TopRecIndicatorSpecial();
                }
            }
        }
        return LIZIZ;
    }

    public static float LIZJ(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.top.ISpecialContentViewModify
    public final void LIZ(C1BV7 iTopTopViewManager, View indicator, View specialIndicator, View normalIndicator) {
        boolean z;
        View tabView;
        Pair pair;
        Intrinsics.checkNotNullParameter(iTopTopViewManager, "iTopTopViewManager");
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(specialIndicator, "specialIndicator");
        Intrinsics.checkNotNullParameter(normalIndicator, "normalIndicator");
        int i = 0;
        if (((Number) HpSupportTopTabSelectIndicatorStyle.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        Object objCurrentShowTab = null;
        if (z) {
            List<View> listLJJLJLI = iTopTopViewManager.LJJLJLI();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                int iCurrentTabPosition = topTabAbility.currentTabPosition();
                Integer[] numArr = {Integer.valueOf(iCurrentTabPosition - 1), Integer.valueOf(iCurrentTabPosition), Integer.valueOf(iCurrentTabPosition + 1)};
                do {
                    int iIntValue = numArr[i].intValue();
                    View view = (View) CollectionsKt___CollectionsKt.getOrNull(listLJJLJLI, iIntValue);
                    Float fValueOf = Float.valueOf(0.0f);
                    if (view == null || view.getWidth() <= 0) {
                        pair = new Pair(Boolean.FALSE, fValueOf);
                    } else {
                        float fAbs = Math.abs((indicator.getX() + (indicator.getWidth() / 2.0f)) - (view.getX() + (view.getWidth() / 2.0f))) / view.getWidth();
                        if (fAbs <= 0.5f) {
                            pair = new Pair(Boolean.TRUE, Float.valueOf(fAbs));
                        } else {
                            pair = new Pair(Boolean.FALSE, Float.valueOf(fAbs));
                        }
                    }
                    boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                    float fFloatValue = ((Number) pair.getSecond()).floatValue();
                    if (zBooleanValue) {
                        Pair pair2 = new Pair(Integer.valueOf(iIntValue), Float.valueOf(fFloatValue));
                        int iIntValue2 = ((Number) pair2.getFirst()).intValue();
                        float fFloatValue2 = ((Number) pair2.getSecond()).floatValue();
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null) {
                            objCurrentShowTab = topTabAbility2.getTabIndicatorType(iIntValue2);
                        }
                        if (objCurrentShowTab == HomePageTopTabIndicatorType.C2) {
                            float f = 2 * fFloatValue2;
                            float f2 = 1;
                            normalIndicator.setAlpha(LIZJ(f - f2));
                            specialIndicator.setAlpha(LIZJ(f2 - f));
                            return;
                        }
                        float f3 = 1;
                        float f4 = 2 * fFloatValue2;
                        normalIndicator.setAlpha(LIZJ(f3 - f4));
                        specialIndicator.setAlpha(LIZJ(f4 - f3));
                        return;
                    }
                    i++;
                } while (i < 3);
                return;
            }
            return;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LJI()) {
            if (specialIndicator.getVisibility() == 0) {
                specialIndicator.setVisibility(8);
                normalIndicator.setVisibility(0);
                normalIndicator.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (specialIndicator.getVisibility() == 8) {
            specialIndicator.setVisibility(0);
        }
        View tabView2 = iTopTopViewManager.getTabView("homepage_hot_container");
        if (tabView2 == null) {
            return;
        }
        float f5 = 2;
        float fAbs2 = Math.abs(((tabView2.getX() + (tabView2.getWidth() / 2)) - (indicator.getX() + (indicator.getWidth() / 2))) / tabView2.getWidth()) * f5;
        float f6 = 1;
        normalIndicator.setAlpha(LIZJ(fAbs2 - f6));
        specialIndicator.setAlpha(LIZJ(f6 - fAbs2));
        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
        if (topTabAbility3 != null) {
            objCurrentShowTab = topTabAbility3.currentShowTab();
        }
        if (!Intrinsics.areEqual(objCurrentShowTab, "homepage_nearby") || !C2401111IsM.LIZIZ.LLJLIL() || (tabView = iTopTopViewManager.getTabView("homepage_nearby")) == null) {
            return;
        }
        float fAbs3 = f5 * Math.abs(((tabView.getX() + (tabView.getWidth() / 2)) - (indicator.getX() + (indicator.getWidth() / 2))) / tabView.getWidth());
        normalIndicator.setAlpha(LIZJ(fAbs3 - f6));
        specialIndicator.setAlpha(LIZJ(f6 - fAbs3));
    }
}
