package com.ss.android.ugc.aweme.api.tab.ability;

import X.C1BK0;
import X.C1BKP;
import X.C1FJ0;
import X.C2253991D3y;
import X.C782350Ufm;
import X.C853280XSp;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onBottomTabClickListener$1;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes42.dex */
public interface IHomeBottomTabAbility extends IHomeTabAbilityCommon, IAbility {
    void Bs();

    void C20(boolean z, FTDSimpleUser fTDSimpleUser, String str, C2253991D3y c2253991D3y, String str2, String str3, C853280XSp c853280XSp, boolean z2);

    void DW(String str, XRecommendHomeTab$onBottomTabClickListener$1 xRecommendHomeTab$onBottomTabClickListener$1);

    int FM0();

    void GY(float f);

    void Hn();

    boolean J21(int i, int i2, String str, boolean z);

    void Q8();

    void QO0(Animation animation);

    boolean Ql();

    void UC0(int i);

    void UP0(float f, boolean z, boolean z2);

    String V40();

    boolean Y10(boolean z);

    void ZD0(String str, C1FJ0 c1fj0, int i);

    Class<?> bj0(String str);

    void c40(String str, boolean z);

    List<Pair<String, WeakReference<C1BK0>>> cM0(String str);

    void e31();

    String fH0();

    void gB(Animation animation);

    boolean gI0(boolean z);

    void ga0(String str, TabRouteConfig tabRouteConfig);

    void gb(float f, String str);

    float getAlpha();

    View getContentView();

    Fragment getCurrentFragment();

    String getEnterFrom(String str, boolean z);

    <T extends IAbility> T getTabAbility(Class<T> cls);

    C782350Ufm getViewModel();

    Integer getVisibility();

    void hg0(String str);

    void i81(String str, boolean z);

    boolean jg0();

    void lm(String str, boolean z);

    View md1(String str);

    void nJ0(float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    void p40(String str, boolean z);

    C1BKP ph1();

    Boolean rC0(FragmentActivity fragmentActivity);

    String rQ();

    Fragment te1(String str);

    boolean ux(String str);

    void xB();

    void xZ0(Animation animation);
}
