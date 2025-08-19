package com.ss.android.ugc.aweme.homepage.tab.top;

import X.AbstractC21647719h2;
import X.C0CZ8;
import X.C1232430i4E;
import X.C140Z;
import X.C1BTG;
import X.C1BV7;
import X.C1BWF;
import X.C2181041AHj;
import X.InterfaceC2181211AIa;
import X.InterfaceC2209201BRr;
import Y.AObjectS182S0100000_46;
import android.graphics.drawable.GradientDrawable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.homepage.experiment.BrightShadowConfig;
import com.ss.android.ugc.aweme.homepage.experiment.BrightTextConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageShadowConfigExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabChangeShadowColorExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.top.shadow.TopShadowViewProxy;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class TopTabShadowColorManager {
    public final TopShadowViewProxy LIZ;
    public Aweme LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;
    public BrightTextConfig LJFF;
    public AbstractC21647719h2 LJI;
    public boolean LJII;
    public InterfaceC2209201BRr LJIIIZ;
    public int LJ = HomePageShadowConfigExp.LIZJ();
    public int LJIIIIZZ = -1;
    public final Function0<Unit> LJIIJ = new ALambdaS877S0100000_46(this, 804);
    public final AObjectS182S0100000_46 LJIIJJI = new AObjectS182S0100000_46(this, 144);
    public final AObjectS182S0100000_46 LJIIL = new AObjectS182S0100000_46(this, 145);

    public final void LIZIZ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        boolean z = false;
        if (topTabAbility != null && topTabAbility.isCurrentDarkMode(false)) {
            z = true;
        }
        this.LIZLLL = Boolean.valueOf(z);
        if (this.LJFF != null) {
            this.LJFF = null;
            LJ();
        }
    }

    public final void LIZLLL() {
        C2181041AHj c2181041AHj;
        int i;
        TopShadowViewProxy topShadowViewProxy = this.LIZ;
        InterfaceC2181211AIa shadowContainer = null;
        if (topShadowViewProxy != null) {
            shadowContainer = topShadowViewProxy.getShadowContainer();
        }
        if ((shadowContainer instanceof C2181041AHj) && (c2181041AHj = (C2181041AHj) shadowContainer) != null && c2181041AHj.LJ != (i = this.LJ)) {
            c2181041AHj.LIZLLL.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i, c2181041AHj.LIZIZ}));
            c2181041AHj.LJ = i;
        }
    }

    public final void LIZJ() {
        TopShadowViewProxy topShadowViewProxy;
        TopShadowViewProxy topShadowViewProxy2;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.canShowShadowBackground()) {
            TopShadowViewProxy topShadowViewProxy3 = this.LIZ;
            if ((topShadowViewProxy3 == null || topShadowViewProxy3.getVisibility() != 0) && (topShadowViewProxy2 = this.LIZ) != null) {
                topShadowViewProxy2.setVisibility(0);
            }
            this.LIZJ = Boolean.TRUE;
        } else {
            TopShadowViewProxy topShadowViewProxy4 = this.LIZ;
            if (topShadowViewProxy4 != null && topShadowViewProxy4.getVisibility() == 0 && (topShadowViewProxy = this.LIZ) != null) {
                topShadowViewProxy.setVisibility(8);
            }
            this.LIZJ = Boolean.FALSE;
        }
        if (this.LJ != HomePageShadowConfigExp.LIZJ()) {
            this.LJ = HomePageShadowConfigExp.LIZJ();
            LIZLLL();
        }
    }

    public final void LJ() {
        C1BV7 c1bv7LIZIZ;
        boolean z;
        Float f;
        C1BV7 c1bv7LIZIZ2 = C1BWF.LIZIZ();
        Integer num = null;
        if ((c1bv7LIZIZ2 == null || c1bv7LIZIZ2.LJL() == null) && ((c1bv7LIZIZ = C1BWF.LIZIZ()) == null || c1bv7LIZIZ.LJJZZI() == null)) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJFF == null) {
            if (z) {
                return;
            }
            C1BV7 c1bv7LIZIZ3 = C1BWF.LIZIZ();
            if (c1bv7LIZIZ3 != null) {
                c1bv7LIZIZ3.LJJLIL(null);
            }
            C1BV7 c1bv7LIZIZ4 = C1BWF.LIZIZ();
            if (c1bv7LIZIZ4 != null) {
                c1bv7LIZIZ4.LIZJ(null);
            }
        } else {
            C1BV7 c1bv7LIZIZ5 = C1BWF.LIZIZ();
            if (c1bv7LIZIZ5 != null) {
                BrightTextConfig brightTextConfig = this.LJFF;
                if (brightTextConfig != null) {
                    f = (Float) brightTextConfig.LJ.getValue();
                } else {
                    f = null;
                }
                c1bv7LIZIZ5.LJJLIL(f);
            }
            C1BV7 c1bv7LIZIZ6 = C1BWF.LIZIZ();
            if (c1bv7LIZIZ6 != null) {
                BrightTextConfig brightTextConfig2 = this.LJFF;
                if (brightTextConfig2 != null) {
                    num = (Integer) brightTextConfig2.LJFF.getValue();
                }
                c1bv7LIZIZ6.LIZJ(num);
            }
        }
        C1BV7 c1bv7LIZIZ7 = C1BWF.LIZIZ();
        if (c1bv7LIZIZ7 != null) {
            c1bv7LIZIZ7.LJJZ();
        }
        C1BV7 c1bv7LIZIZ8 = C1BWF.LIZIZ();
        if (c1bv7LIZIZ8 != null) {
            c1bv7LIZIZ8.LJLI();
        }
    }

    @Subscribe
    public final void onVideoPageChangeEvent(C1232430i4E event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(event.LIZ, false);
    }

    public TopTabShadowColorManager(TopShadowViewProxy topShadowViewProxy) {
        this.LIZ = topShadowViewProxy;
    }

    public final void LIZ(Aweme aweme, boolean z) {
        Fragment fragmentPc1;
        String strFH0;
        Lifecycle.State currentState;
        float f;
        int iLIZJ;
        List<BrightTextConfig> listLIZJ;
        List<BrightShadowConfig> listLIZIZ;
        MainArchCommon mainArchCommon;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Lifecycle lifecycle;
        BrightTextConfig brightTextConfig = null;
        if (aweme != null) {
            if (!z && this.LJII) {
                return;
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null) {
                fragmentPc1 = iMFPageAbility.Pc1();
            } else {
                fragmentPc1 = null;
            }
            if (!(fragmentPc1 instanceof C140Z)) {
                return;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strFH0 = bottomTabAbility.fH0();
            } else {
                strFH0 = null;
            }
            if (!Intrinsics.areEqual(strFH0, "HOME")) {
                return;
            }
            LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner != null && (lifecycle = mainActivityLifecycleOwner.getLifecycle()) != null) {
                currentState = lifecycle.getCurrentState();
            } else {
                currentState = null;
            }
            if (currentState != Lifecycle.State.RESUMED) {
                return;
            }
            if (this.LIZIZ == null) {
                if (this.LIZJ == null) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        boolValueOf2 = Boolean.valueOf(topTabAbility.canShowShadowBackground());
                    } else {
                        boolValueOf2 = Boolean.TRUE;
                    }
                    this.LIZJ = boolValueOf2;
                }
                if (this.LIZLLL == null) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        boolValueOf = Boolean.valueOf(topTabAbility2.isCurrentDarkMode(false));
                    } else {
                        boolValueOf = Boolean.TRUE;
                    }
                    this.LIZLLL = boolValueOf;
                }
            }
            this.LIZIZ = aweme;
            if (aweme != null && (mainArchCommon = aweme.mainArchCommon) != null) {
                f = mainArchCommon.topLightInfo;
            } else {
                f = -1.0f;
            }
            C0CZ8 c0cz8 = (C0CZ8) HpTopTabChangeShadowColorExp.LIZ.getValue();
            if (c0cz8 != null && (listLIZIZ = c0cz8.LIZIZ()) != null) {
                for (BrightShadowConfig brightShadowConfig : listLIZIZ) {
                    if (f >= brightShadowConfig.LIZIZ() && f < brightShadowConfig.LIZJ()) {
                        C1BTG c1btg = C1BTG.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("findTopShadowColor by config: ");
                        sb.append(brightShadowConfig);
                        sb.append(", upperLightInfo: ");
                        sb.append(f);
                        String strRelease = StringBuilderCache.release(sb);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c1btg.getClass();
                            PLog.LJFF("TopTabMaskManager", strRelease);
                        }
                        Integer num = (Integer) brightShadowConfig.LIZLLL.getValue();
                        if (num != null) {
                            iLIZJ = num.intValue();
                            break;
                        }
                    }
                }
                iLIZJ = HomePageShadowConfigExp.LIZJ();
            } else {
                iLIZJ = HomePageShadowConfigExp.LIZJ();
            }
            this.LJ = iLIZJ;
            C0CZ8 c0cz82 = (C0CZ8) HpTopTabChangeShadowColorExp.LIZ.getValue();
            if (c0cz82 != null && (listLIZJ = c0cz82.LIZJ()) != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BrightTextConfig brightTextConfig2 = (BrightTextConfig) it.next();
                    if (f >= brightTextConfig2.LIZ() && f < brightTextConfig2.LIZIZ()) {
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("findTopTextColor by config: ");
                        sb2.append(brightTextConfig2);
                        sb2.append(", upperLightInfo: ");
                        sb2.append(f);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c1btg2.getClass();
                            PLog.LJFF("TopTabMaskManager", strRelease2);
                        }
                        brightTextConfig = brightTextConfig2;
                    }
                }
            }
            this.LJFF = brightTextConfig;
            Boolean bool = this.LIZJ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                LIZLLL();
            }
            if (Intrinsics.areEqual(this.LIZLLL, bool2)) {
                LJ();
            }
        }
    }
}
