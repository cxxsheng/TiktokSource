package kotlin.jvm.internal;

import X.C1BV4;
import android.view.View;
import android.view.animation.RotateAnimation;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.shortlyrics.ShortLyricViewController;
import com.ss.android.ugc.incentive_social.goldlike.viewmodel.GoldLikePresenter;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS156S0110000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS156S0110000_46 aLambdaS156S0110000_46) {
        ((ShortLyricViewController) aLambdaS156S0110000_46.l0).LJI.setValue(Boolean.valueOf(aLambdaS156S0110000_46.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS156S0110000_46 aLambdaS156S0110000_46) {
        RotateAnimation rotateAnimation = ((GoldLikePresenter) aLambdaS156S0110000_46.l0).c;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        ((GoldLikePresenter) aLambdaS156S0110000_46.l0).U(aLambdaS156S0110000_46.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS156S0110000_46 aLambdaS156S0110000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSightChanged, visible: ");
        sb.append(aLambdaS156S0110000_46.z1);
        sb.append(", pos: ");
        sb.append(((CellAppearStatePresenter) aLambdaS156S0110000_46.l0).j);
        sb.append(", cellId: ");
        sb.append(((CellAppearStatePresenter) aLambdaS156S0110000_46.l0).LJI());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS156S0110000_46 aLambdaS156S0110000_46) {
        View view;
        View view2;
        View view3;
        C1BV4 c1bv4 = ((MFTopTabComponent) aLambdaS156S0110000_46.l0).f;
        if (c1bv4 != null) {
            boolean z = aLambdaS156S0110000_46.z1;
            c1bv4.LJIIIZ = Boolean.valueOf(z);
            if (z) {
                if (c1bv4.LJIIIIZZ && (((view2 = c1bv4.LIZ) == null || view2.getVisibility() != 0) && (view3 = c1bv4.LIZ) != null)) {
                    view3.setVisibility(0);
                }
            } else {
                View view4 = c1bv4.LIZ;
                if (view4 != null && view4.getVisibility() == 0 && (view = c1bv4.LIZ) != null) {
                    view.setVisibility(4);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS156S0110000_46 aLambdaS156S0110000_46) {
        String strCurrentShowTab;
        if (!aLambdaS156S0110000_46.z1 && HpTabLoadingRefreshStyleExperiment.LIZLLL()) {
            C1BV4 c1bv4 = ((MFTopTabComponent) aLambdaS156S0110000_46.l0).f;
            if (c1bv4 != null) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                c1bv4.LJIIIIZZ(c1bv4.LIZIZ.getTabView(strCurrentShowTab), strCurrentShowTab);
            }
        } else {
            MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS156S0110000_46.l0;
            C1BV4 c1bv42 = mFTopTabComponent.f;
            if (c1bv42 != null) {
                int size = ((ArrayList) mFTopTabComponent.d.LIZJ).size();
                boolean z = true;
                if (size <= 1) {
                    z = false;
                }
                c1bv42.LIZLLL(z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0110000_46(boolean z, CellAppearStatePresenter cellAppearStatePresenter, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = cellAppearStatePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0110000_46(boolean z, MFTopTabComponent mFTopTabComponent, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = mFTopTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0110000_46(GoldLikePresenter goldLikePresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = goldLikePresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0110000_46(ShortLyricViewController shortLyricViewController, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortLyricViewController;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0110000_46(MFTopTabComponent mFTopTabComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFTopTabComponent;
        this.z1 = z;
    }
}
