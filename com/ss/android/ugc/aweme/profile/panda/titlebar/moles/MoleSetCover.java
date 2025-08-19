package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C098S;
import X.C0XVJ;
import X.C0XVK;
import X.C0XVL;
import X.C0XZ1;
import X.C10RI;
import X.C10W6;
import X.C192374107t;
import X.C19270310Kk;
import X.C818910Vxe;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.CoverAndHeadImageInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleSetCover extends C0XZ1 {
    public C0XVK e;

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.SET_COVER;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        Boolean boolValueOf;
        if (C818910Vxe.LIZ.LIZLLL().getCache().intValue() <= 3) {
            if (LIZLLL().getCoverInfo() != null) {
                CoverAndHeadImageInfo coverInfo = LIZLLL().getCoverInfo();
                Intrinsics.checkNotNull(coverInfo);
                if (!CollectionUtils.isEmpty(coverInfo.getCoverList())) {
                    return false;
                }
            }
            if (!C10W6.LJIIIZ() && LJIILL() && !C192374107t.LIZJ(LIZLLL()) && C10RI.LJIIJ(LIZLLL()) == null) {
                C0XZ1 c0xz1LJJLJLI = LJFF().LJJLJLI(MoleTeenMode.class);
                if (c0xz1LJJLJLI != null) {
                    boolValueOf = Boolean.valueOf(c0xz1LJJLJLI.LIZ());
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        Drawable drawableMutate;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        Drawable drawable = ContextCompat.getDrawable(fragmentActivityLIZJ, R.drawable.__res_0x7f082d34);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.white));
        } else {
            drawableMutate = null;
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "animation_icon_text";
        c0xvl.LIZLLL = drawableMutate;
        c0xvl.LJ = fragmentActivityLIZJ.getString(R.string.__res_0x7f116d2e);
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvkLIZ, new ALambdaS922S0100000_38(this, 716));
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        Boolean boolValueOf;
        String string = null;
        if (this.d != null) {
            boolValueOf = Boolean.valueOf(C19270310Kk.LIZIZ.LJ());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            C0XVK c0xvk = this.e;
            if (c0xvk != null) {
                c0xvk.setIconAnimationAndStart("icon_cover_tip.json");
            }
            C0XVK c0xvk2 = this.e;
            if (c0xvk2 != null) {
                FragmentActivity fragmentActivityLIZJ = LIZJ();
                if (fragmentActivityLIZJ != null) {
                    string = fragmentActivityLIZJ.getString(R.string.__res_0x7f117080);
                }
                c0xvk2.setText(string);
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("background_setting_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSetCover", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSetCover", "show", "()V", "0");
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        AnimationImageView animationImageView;
        C0XVK c0xvk;
        AnimationImageView animationImageView2;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int i = C0XVJ.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && (c0xvk = this.e) != null && (animationImageView2 = c0xvk.getAnimationImageView()) != null) {
                animationImageView2.resumeAnimation();
                return;
            }
            return;
        }
        C0XVK c0xvk2 = this.e;
        if (c0xvk2 == null || (animationImageView = c0xvk2.getAnimationImageView()) == null) {
            return;
        }
        animationImageView.pauseAnimation();
    }
}
