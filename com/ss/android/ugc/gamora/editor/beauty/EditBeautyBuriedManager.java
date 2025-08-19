package com.ss.android.ugc.gamora.editor.beauty;

import X.C1392610mEa;
import X.C1393170mFU;
import X.C1393310mFi;
import X.C1394100mGz;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393400mFr;
import X.InterfaceC1393830mGY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS45S0301000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditBeautyBuriedManager implements InterfaceC1393830mGY {
    public InterfaceC1393240mFb LIZ;
    public InterfaceC1393400mFr LIZIZ;
    public C1394100mGz LIZJ;

    @Override // X.InterfaceC1393830mGY
    public final void LIZ() {
        this.LIZJ = null;
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJ(ComposerBeauty beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJFF() {
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIIJJI(ComposerBeauty beauty, List<String> tags) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Intrinsics.checkNotNullParameter(tags, "tags");
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIILL(ComposerBeauty beauty, int i, List<String> tags) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Intrinsics.checkNotNullParameter(tags, "tags");
    }

    @Override // X.InterfaceC1393830mGY
    public final void LIZJ() {
        CreativeMonitorExperiment.LJII("save_beautify_setting", new ALambdaS913S0100000_29(this, 1132));
    }

    @Override // X.InterfaceC1393830mGY
    public final void LIZLLL() {
        CreativeMonitorExperiment.LJII("exit_beautify_entrance", AFLambdaS371S0000000_16.get$arr$(502));
    }

    @Override // X.InterfaceC1393830mGY
    public final void LJII() {
        CreativeMonitorExperiment.LJII("click_beautify_entrance", AFLambdaS371S0000000_16.get$arr$(503));
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIIIZ() {
        CreativeMonitorExperiment.LJII("reset_beautify_popup", new ALambdaS913S0100000_29(this, 1133));
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIIJ() {
        CreativeMonitorExperiment.LJII("reset_beautify_all", new ALambdaS913S0100000_29(this, 1135));
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIILJJIL() {
        CreativeMonitorExperiment.LJII("reset_beautify_all", new ALambdaS913S0100000_29(this, 1134));
    }

    public final BeautyCategory LJIIZILJ() {
        String strLJIIIZ;
        List<BeautyCategory> listLJJIIJZLJL;
        InterfaceC1393400mFr interfaceC1393400mFr = this.LIZIZ;
        Object obj = null;
        if (interfaceC1393400mFr != null) {
            String strLIZIZ = C1392610mEa.LIZIZ(ProfileManager.VERSION);
            BeautyCategoryGender beautyCategoryGender = BeautyCategoryGender.FEMALE;
            if (!Intrinsics.areEqual(strLIZIZ, beautyCategoryGender.getFlag())) {
                BeautyCategoryGender beautyCategoryGender2 = BeautyCategoryGender.MALE;
                if (Intrinsics.areEqual(strLIZIZ, beautyCategoryGender2.getFlag())) {
                    beautyCategoryGender = beautyCategoryGender2;
                }
            }
            strLJIIIZ = interfaceC1393400mFr.LJIIIZ(beautyCategoryGender);
        } else {
            strLJIIIZ = null;
        }
        InterfaceC1393240mFb interfaceC1393240mFb = this.LIZ;
        if (interfaceC1393240mFb == null || (listLJJIIJZLJL = interfaceC1393240mFb.LJJIIJZLJL()) == null) {
            return null;
        }
        Iterator<T> it = listLJJIIJZLJL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((BeautyCategory) next).getCategoryResponse().getId(), strLJIIIZ)) {
                obj = next;
                break;
            }
        }
        return (BeautyCategory) obj;
    }

    @Override // X.InterfaceC1393830mGY
    public final void LJI(InterfaceC1393240mFb interfaceC1393240mFb) {
        this.LIZ = interfaceC1393240mFb;
    }

    @Override // X.InterfaceC1393830mGY
    public final void LJIIIIZZ(C1393310mFi c1393310mFi) {
        this.LIZIZ = c1393310mFi;
    }

    @Override // X.InterfaceC1393520mG3
    public final void LIZIZ(BeautyCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        CreativeMonitorExperiment.LJII("click_beautify_tab", new ALambdaS913S0100000_29(category, 1136));
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIILIIL(ComposerBeauty beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (this.LIZJ == null) {
            this.LIZJ = new C1394100mGz();
        }
        C1394100mGz c1394100mGz = this.LIZJ;
        if (c1394100mGz != null) {
            if (beauty.getExtra().isNone()) {
                c1394100mGz.LIZIZ(beauty);
            } else {
                LJIILLIIL(beauty);
            }
        }
    }

    public final void LJIILLIIL(ComposerBeauty composerBeauty) {
        C1394100mGz c1394100mGz = this.LIZJ;
        if (c1394100mGz != null) {
            c1394100mGz.LIZIZ(composerBeauty);
            ((ArrayList) c1394100mGz.LIZJ).add(composerBeauty.getEffect().getName());
            ((ArrayList) c1394100mGz.LIZLLL).add(composerBeauty.getEffect().getEffectId());
            ((ArrayList) c1394100mGz.LJ).add(String.valueOf(composerBeauty.getProgressValue()));
            if (C1393170mFU.LJFF(composerBeauty)) {
                ((ArrayList) c1394100mGz.LIZ).add(composerBeauty.getParentName());
                ((ArrayList) c1394100mGz.LIZIZ).add(composerBeauty.getParentId());
            } else {
                ((ArrayList) c1394100mGz.LIZ).add(composerBeauty.getEffect().getName());
                ((ArrayList) c1394100mGz.LIZIZ).add(composerBeauty.getEffect().getEffectId());
            }
            if (C1393170mFU.LJII(composerBeauty)) {
                c1394100mGz.LJFF.put(composerBeauty.getCategoryId(), composerBeauty.getEffect().getEffectId());
            }
        }
    }

    @Override // X.InterfaceC1393520mG3
    public final void LJIIL(ComposerBeauty beauty, int i, List<String> tags) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Intrinsics.checkNotNullParameter(tags, "tags");
        CreativeMonitorExperiment.LJII("select_beautify", new ALambdaS45S0301000_29(this, beauty, beauty, i, 1));
        if (this.LIZJ == null) {
            this.LIZJ = new C1394100mGz();
        }
        LJIILLIIL(beauty);
    }
}
