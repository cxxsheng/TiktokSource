package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C0XVK;
import X.C0XVL;
import X.C0XVW;
import X.C0XZ1;
import X.C10U1;
import X.C817760Vvn;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleSearchBtn extends C0XZ1 {
    public C0XVK e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 629));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 630));
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // X.C0XZ1
    public final boolean LIZ() {
        return true;
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.SEARCH_BTN;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        if (!LJIILJJIL() && !this.k) {
            this.k = true;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("action_type", "show");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSearchBtn", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSearchBtn", "mobSearchBtnShow", "()V", "0");
        }
    }

    public final void LJIJJ() {
        if (LJIILL() && LJI().i) {
            this.h = true;
            if (ShowSearchIconIInProfilePageV3.LIZ() == 2) {
                LJIIIIZZ().LJII(true);
            } else {
                if (ShowSearchIconIInProfilePageV3.LIZ() != 4 || !this.i) {
                    return;
                }
                LJIIIIZZ().LJII(false);
            }
        }
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "full_icon";
        c0xvl.LIZLLL = (Drawable) this.g.getValue();
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f117894));
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk, new ALambdaS904S0100000_20(this, 282));
        }
    }

    @Override // X.C0XZ1
    public final void LJIILLIIL(PandaEventViewModel.PageVisibleChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.pageChangeBySwipOrPage == 0) {
            LJIJJ();
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        C0XVK c0xvk;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int i = C0XVW.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && (c0xvk = this.e) != null) {
                c0xvk.setIconDrawable((Drawable) this.g.getValue());
                return;
            }
            return;
        }
        LJIJJ();
    }

    @Override // X.C0XZ1
    public final void LJIIZILJ(float f, int i, int i2) {
        boolean z;
        C0XVK c0xvk;
        if (1 - f < 0.75d) {
            z = true;
        } else {
            z = false;
        }
        if (LJIILJJIL()) {
            if (z) {
                if (!this.j) {
                    if (ShowSearchIconIInProfilePageV3.LIZ() == 3 || ShowSearchIconIInProfilePageV3.LIZIZ() || ShowSearchIconIInProfilePageV3.LIZ() == 4) {
                        C0XVK c0xvk2 = this.e;
                        Intrinsics.checkNotNull(c0xvk2);
                        c0xvk2.setVisibility(0);
                    }
                    if (ShowSearchIconIInProfilePageV3.LIZ() == 4) {
                        this.i = true;
                        if (this.h) {
                            LJIIIIZZ().LJII(false);
                        }
                    }
                    C0XVK c0xvk3 = this.e;
                    Intrinsics.checkNotNull(c0xvk3);
                    c0xvk3.setIconDrawable((Drawable) this.f.getValue());
                    this.j = true;
                    return;
                }
                return;
            }
            if (!this.j) {
                return;
            }
            C0XVK c0xvk4 = this.e;
            if (c0xvk4 != null) {
                c0xvk4.setIconDrawable((Drawable) this.g.getValue());
            }
            ((C10U1) LJIIIIZZ().LIZJ.getValue()).LIZ(false);
            this.j = false;
            return;
        }
        C0XVK c0xvk5 = this.e;
        if (c0xvk5 != null) {
            if (z) {
                c0xvk5.setVisibility(0);
                C0XVK c0xvk6 = this.e;
                if (c0xvk6 != null) {
                    c0xvk6.setIconDrawable((Drawable) this.f.getValue());
                }
            } else {
                c0xvk5.setVisibility(8);
                if ((ShowSearchIconIInProfilePageV3.LIZ() == 1 || ShowSearchIconIInProfilePageV3.LIZ() == 2) && (c0xvk = this.e) != null) {
                    c0xvk.setIconDrawable((Drawable) this.g.getValue());
                }
                C0XVK c0xvk7 = this.e;
                if (c0xvk7 != null) {
                    c0xvk7.setVisibility(0);
                }
                C0XVK c0xvk8 = this.e;
                if (c0xvk8 != null) {
                    c0xvk8.setIconDrawable((Drawable) this.g.getValue());
                }
            }
        }
        C0XVK c0xvk9 = this.e;
        if (c0xvk9 == null) {
            return;
        }
        c0xvk9.setVisibility(0);
        if (ShowSearchIconIInProfilePageV3.LIZ() != 4) {
            return;
        }
        if (f == 1.0f) {
            LJIIIIZZ().LJII(false);
        } else {
            if (f != 0.0f) {
                return;
            }
            ((C10U1) LJIIIIZZ().LIZJ.getValue()).LIZ(false);
        }
    }
}
