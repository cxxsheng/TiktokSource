package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user;

import X.C039G;
import X.C0O4K;
import X.C19275810Mn;
import X.C19348710g6;
import X.C2262381Da5;
import X.C2262931Day;
import X.InterfaceC2262891Dau;
import X.InterfaceC2262951Db0;
import X.InterfaceC2263151DbK;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.PostTabFixCompsV2EnterAwemeSettings;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostTabLocateAwemeComponent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class PostTabLocateAwemeComponent extends AbsPostTabComponent implements InterfaceC2262891Dau {
    public static final /* synthetic */ Collection f;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 472));

    static {
        ArrayList arrayList = new ArrayList(5);
        f = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(203, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(204, 0, TabPageState.USER_VISIBLE_HINT, false, "setUserVisibleHint"));
        arrayList.add(new C0O4K(205, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabLocateAwemeComponent";
    }

    @Override // X.InterfaceC2262891Dau
    public final void If() {
        ce1().LJJI();
    }

    @Override // X.InterfaceC2262891Dau
    public final PostLocateAwemePresenter N51() {
        return ce1();
    }

    @Override // X.InterfaceC2262891Dau
    public final void hh() {
        ce1().getClass();
    }

    @Override // X.InterfaceC2262891Dau
    public final void Zi() {
        ce1().LJJIJ(false);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent
    public final PostLocateAwemePresenter ce1() {
        return (PostLocateAwemePresenter) this.e.getValue();
    }

    @Override // X.InterfaceC2262891Dau
    public final void LJIJJ(Aweme aweme) {
        ce1().LJJII(aweme);
    }

    @Override // X.InterfaceC2262891Dau
    public final void LLZZZZ(int i) throws JSONException {
        ce1().LJJ();
    }

    @Override // X.InterfaceC2262891Dau
    public final void Pg0(C19348710g6 c19348710g6) {
        ce1().LJJIJIIJI(c19348710g6);
    }

    @Override // X.InterfaceC2262891Dau
    public final void Q5(Exception exc) {
        ce1().LJIJI(exc);
    }

    @Override // X.InterfaceC2262891Dau
    public final void LLFF(int i, int i2, int i3, int i4) throws JSONException {
        ce1().LJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) throws JSONException {
        C19275810Mn c19275810Mn;
        Boolean bool;
        Aweme aweme;
        C19348710g6 c19348710g6 = null;
        if (i == 201) {
            ce1().LJIIJJI = new InterfaceC2263151DbK() { // from class: X.1Da9
                @Override // X.InterfaceC2263151DbK
                public final Fragment getFragment() {
                    return this.LIZ.b;
                }

                @Override // X.InterfaceC2263151DbK
                public final void LJFF() {
                    C10UV c10uv;
                    C2262761Dah c2262761DahLJIL = this.LIZ.LJIL();
                    if (c2262761DahLJIL != null && (c10uv = c2262761DahLJIL.LIZ) != null) {
                        c10uv.setPinOnSticked(true);
                    }
                }

                @Override // X.InterfaceC2263151DbK
                public final boolean LJI() {
                    AbsPostAwemeModel absPostAwemeModelVa1;
                    C1DZD c1dzdPy = this.LIZ.py();
                    Boolean boolValueOf = null;
                    if (c1dzdPy != null) {
                        absPostAwemeModelVa1 = c1dzdPy.Va1();
                    } else {
                        absPostAwemeModelVa1 = null;
                    }
                    PostAwemeModel postAwemeModel = (PostAwemeModel) absPostAwemeModelVa1;
                    if (postAwemeModel != null) {
                        boolValueOf = Boolean.valueOf(postAwemeModel.u);
                    }
                    return C098S.LIZIZ(boolValueOf);
                }

                @Override // X.InterfaceC2263151DbK
                public final void LIZIZ() {
                    if (this.LIZ.LJIJJLI()) {
                        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.LIZ.b);
                        if (c19290810ShLIZIZ != null) {
                            C10TZ c10tz = c19290810ShLIZIZ.a;
                            c10tz.getClass();
                            PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class);
                            if (pandaProfileUserPager != null) {
                                pandaProfileUserPager.oc1();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.LIZ.b);
                    if (c19291410SnLIZLLL == null) {
                        return;
                    }
                    C10TZ c10tz2 = c19291410SnLIZLLL.a;
                    c10tz2.getClass();
                    PandaProfileUserPager pandaProfileUserPager2 = (PandaProfileUserPager) c10tz2.LIZLLL(PandaProfileUserPager.class);
                    if (pandaProfileUserPager2 == null) {
                        return;
                    }
                    pandaProfileUserPager2.oc1();
                }

                @Override // X.InterfaceC2263151DbK
                public final void LIZ(int i2) {
                    C10UV c10uv;
                    C2262761Dah c2262761DahLJIL = this.LIZ.LJIL();
                    if (c2262761DahLJIL != null && (c10uv = c2262761DahLJIL.LIZ) != null) {
                        c10uv.smoothScrollBy(0, i2);
                    }
                }

                @Override // X.InterfaceC2263151DbK
                public final int LIZJ(int i2) {
                    C10UV c10uv;
                    C2262761Dah c2262761DahLJIL = this.LIZ.LJIL();
                    if (c2262761DahLJIL == null || (c10uv = c2262761DahLJIL.LIZ) == null) {
                        return 0;
                    }
                    return c10uv.Pl(0, i2);
                }

                @Override // X.InterfaceC2263151DbK
                public final void LJ(int i2) {
                    C10UV c10uv;
                    C2262761Dah c2262761DahLJIL = this.LIZ.LJIL();
                    if (c2262761DahLJIL != null && (c10uv = c2262761DahLJIL.LIZ) != null) {
                        c10uv.scrollBy(0, i2);
                    }
                }

                @Override // X.InterfaceC2263151DbK
                public final void LIZLLL(long j, String str, boolean z2) {
                    PostTabLocateAwemeComponent postTabLocateAwemeComponent = this.LIZ;
                    postTabLocateAwemeComponent.getClass();
                    C2262751Dag c2262751Dag = new C2262751Dag();
                    c2262751Dag.LIZ = postTabLocateAwemeComponent.LJJJ();
                    c2262751Dag.LIZIZ = UserPublishActiveness.INVALID_VALUE;
                    C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
                    Fragment fragment = postTabLocateAwemeComponent.b;
                    if (fragment != null) {
                        C19293210Tf.LIZ(fragment, postTabLocateAwemeComponent.LJIJJLI()).LJIIL(c19361310i8LIZ);
                    }
                    InterfaceC2262811Dam interfaceC2262811DamQK0 = postTabLocateAwemeComponent.QK0();
                    if (interfaceC2262811DamQK0 != null) {
                        interfaceC2262811DamQK0.zp(new C2262581DaP(UserPublishActiveness.INVALID_VALUE, str, j, 0, 0, null, ProfileManager.VERSION, false, z2, 0, null, null, 3744));
                    }
                }
            };
            if (PostTabFixCompsV2EnterAwemeSettings.LIZ()) {
                C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
                if (c2262381Da5LJIIJ != null) {
                    aweme = c2262381Da5LJIIJ.LJJIL;
                } else {
                    aweme = null;
                }
                LJIJJ(aweme);
            }
            C2262931Day c2262931DayLJIIL = LJIIL();
            if (c2262931DayLJIIL != null) {
                c19348710g6 = c2262931DayLJIIL.LIZ;
            }
            Pg0(c19348710g6);
            return;
        }
        if (i == 202) {
            ce1().LJI = LJIILJJIL();
            return;
        }
        if (i == 203) {
            if (IPadMultiScreenDelegate.INSTANCE.LJI(this.b)) {
                GlobalApiKt.ifNotNull(LIZLLL(), this.b, new ALambdaS949S0100000_12(this, 46));
                return;
            }
            return;
        }
        if (i == 204) {
            if ((c039g instanceof C19275810Mn) && (c19275810Mn = (C19275810Mn) c039g) != null && (bool = c19275810Mn.LIZ) != null) {
                ce1().LJIJJ(bool.booleanValue());
                return;
            }
            return;
        }
        if (i == 205) {
            PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
            CoroutineScopeKt.cancel$default(postLocateAwemePresenterCe1.LJIILLIIL, null, 1, null);
            postLocateAwemePresenterCe1.LJI = null;
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = postLocateAwemePresenterCe1.LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ != null) {
                interfaceC2262951Db0LJIIIZ.setOnClickListener(null);
            }
            postLocateAwemePresenterCe1.LJII = null;
            postLocateAwemePresenterCe1.LJIIJ = null;
            postLocateAwemePresenterCe1.LJIIJJI = null;
            postLocateAwemePresenterCe1.LJFF = null;
        }
    }
}
