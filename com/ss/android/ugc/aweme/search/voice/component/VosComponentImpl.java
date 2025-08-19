package com.ss.android.ugc.aweme.search.voice.component;

import X.AbstractC1172890gWC;
import X.C1163010gGG;
import X.C1170050gRc;
import X.C1172740gVx;
import X.C1173220gWj;
import X.C385601Vb;
import X.C511040JuF;
import X.InterfaceC1163310gGk;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.module.VosAsrModule;
import com.ss.android.ugc.aweme.search.voice.module.VosTrackerModule;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VosComponentImpl extends AbsVosComponent {
    public final VosAsrModule f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;

    @Override // com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent
    public final void LJIILIIL() {
        LJJII();
        LJIJ().LJIIZILJ();
    }

    @Override // X.InterfaceC1162990gGE
    public final View R() {
        return LJIJ().LJ().R();
    }

    @Override // X.InterfaceC1162990gGE
    public final boolean AD() {
        Boolean value = LJIIIZ().f12222t.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent
    public final void LJIILJJIL() {
        if (this.a.LIZ.isFinishing()) {
            return;
        }
        LJJII();
        LJIJ().LJIJ();
    }

    public final AbstractC1172890gWC LJIJ() {
        return LJIJJLI(LJIIIZ().D.getValue());
    }

    @Override // X.InterfaceC1162990gGE
    public final boolean zR() {
        Boolean value = LJIIIZ().u.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent
    public final void LJIIJ() {
        super.LJIIJ();
        LJIIIZ().E.observe(this.a.LIZIZ, new C511040JuF(new ALambdaS910S0100000_26(this, 648)));
        VosViewModel vosViewModelLJIIIZ = LJIIIZ();
        String strLJ = this.a.LJ();
        if (strLJ == null) {
            strLJ = LiveAudienceAvatarConfig.DEFAULT;
        }
        vosViewModelLJIIIZ.getClass();
        vosViewModelLJIIIZ.b = strLJ;
        LJIIIZ().el1(TouchModeEnum.CLICK);
    }

    public final void LJIIZILJ() {
        String uniquePredictId;
        if (!zR()) {
            return;
        }
        LJIJ().LIZ();
        SearchResultParam searchResultParam = LJIIIZ().r;
        if (searchResultParam != null && (uniquePredictId = searchResultParam.getUniquePredictId()) != null) {
            SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
            SearchFeedPrefetcher.LIZJ(uniquePredictId, "back");
        }
        VosViewModel vosViewModelLJIIIZ = LJIIIZ();
        vosViewModelLJIIIZ.getClass();
        vosViewModelLJIIIZ.h = "";
        LJIIIZ().o = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close ");
        sb.append(LJI());
        sb.append(" panel");
        C1170050gRc.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJJII() {
        boolean z;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig2;
        C1172740gVx c1172740gVx;
        InterfaceC1163310gGk interfaceC1163310gGkLJ;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig3;
        int iIntValue;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig4;
        VoiceSearchExperiment.AvailableSceneConfig sceneConfig5;
        boolean z2 = C385601Vb.LIZ;
        String str = LJIIIZ().b;
        if (C385601Vb.LIZ && Intrinsics.areEqual(str, LiveAudienceAvatarConfig.DEFAULT)) {
            z = true;
        } else {
            z = false;
        }
        if (z && AiEntranceButtonConfigExp.LIZJ) {
            Integer value = LIZLLL().yl1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
                if (iIntValue == 0) {
                    if (Intrinsics.areEqual(LJIIIZ().E.getValue(), Boolean.TRUE) && (sceneConfig5 = this.e.getSceneConfig("search_res_bottom")) != null) {
                        LJIIIZ().C.setValue(new C1172740gVx("search_res_bottom", sceneConfig5));
                        return;
                    }
                    return;
                }
            } else {
                iIntValue = 1;
            }
            if (iIntValue != 1) {
                if (iIntValue != 2 || !LJIIIZ().dl1() || (sceneConfig4 = this.e.getSceneConfig("search_mid_full_page")) == null) {
                    return;
                } else {
                    c1172740gVx = new C1172740gVx("search_mid_full_page", sceneConfig4);
                }
            } else {
                VoiceSearchExperiment.AvailableSceneConfig sceneConfig6 = this.e.getSceneConfig("search_mid_full_page");
                if (sceneConfig6 == null) {
                    return;
                } else {
                    c1172740gVx = new C1172740gVx("search_mid_full_page", sceneConfig6);
                }
            }
        } else {
            Integer value2 = LIZLLL().yl1().getValue();
            if (value2 == null) {
                return;
            }
            if (value2.intValue() == 2) {
                if (!LJIIIZ().dl1() || (interfaceC1163310gGkLJ = LJ()) == null || !interfaceC1163310gGkLJ.isKeyboardShowing() || (sceneConfig3 = this.e.getSceneConfig("search_keyboard")) == null) {
                    return;
                } else {
                    c1172740gVx = new C1172740gVx("search_keyboard", sceneConfig3);
                }
            } else if (value2.intValue() == 1) {
                InterfaceC1163310gGk interfaceC1163310gGkLJ2 = LJ();
                if (interfaceC1163310gGkLJ2 == null || !interfaceC1163310gGkLJ2.isKeyboardShowing() || (sceneConfig2 = this.e.getSceneConfig("search_keyboard")) == null) {
                    return;
                } else {
                    c1172740gVx = new C1172740gVx("search_keyboard", sceneConfig2);
                }
            } else {
                if (value2.intValue() != 0 || !Intrinsics.areEqual(LJIIIZ().E.getValue(), Boolean.TRUE) || (sceneConfig = this.e.getSceneConfig("search_res_bottom")) == null) {
                    return;
                }
                LJIIIZ().C.setValue(new C1172740gVx("search_res_bottom", sceneConfig));
                return;
            }
        }
        LJIIIZ().C.setValue(c1172740gVx);
    }

    @Override // com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent
    public final void LJIILL(C1172740gVx targetScene) {
        Intrinsics.checkNotNullParameter(targetScene, "targetScene");
        C1172740gVx value = LJIIIZ().D.getValue();
        if (!Intrinsics.areEqual(targetScene, value)) {
            if (value != null) {
                LJIJJLI(value).LJIJI();
            }
            LJIIIZ().D.setValue(targetScene);
            LJIJJLI(targetScene).LJIILJJIL();
            return;
        }
        LJIJJLI(targetScene).LJIILJJIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VosComponentImpl(SearchComponentContext componentContext) {
        super(componentContext);
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        new C1173220gWj(this);
        new VosTrackerModule(this);
        this.f = new VosAsrModule(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1058));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1059));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1061));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1060));
    }

    public final AbstractC1172890gWC LJIJJLI(C1172740gVx c1172740gVx) {
        String str;
        if (C1163010gGG.LIZIZ(this.a.LIZIZ().a) && !SearchInputBarAiConfig.LIZ().getKeyboardVosAi()) {
            return (AbstractC1172890gWC) this.g.getValue();
        }
        if (c1172740gVx != null && (str = c1172740gVx.LIZ) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1169145439) {
                if (iHashCode != 1015356574) {
                    if (iHashCode == 1224200881 && str.equals("search_mid_full_page")) {
                        return (AbstractC1172890gWC) this.j.getValue();
                    }
                } else if (str.equals("search_keyboard")) {
                    return (AbstractC1172890gWC) this.h.getValue();
                }
            } else if (str.equals("search_res_bottom")) {
                return (AbstractC1172890gWC) this.i.getValue();
            }
        }
        return (AbstractC1172890gWC) this.h.getValue();
    }

    public final void LJIL(boolean z) {
        boolean zAD = AD();
        AbstractC1172890gWC abstractC1172890gWCLJIJ = LJIJ();
        abstractC1172890gWCLJIJ.LJ().hide(z);
        abstractC1172890gWCLJIJ.LJIIJJI().f12222t.setValue(Boolean.FALSE);
        if (zAD) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide ");
            sb.append(LJI());
            sb.append(" entrance on ");
            sb.append(LJIIIZ().c);
            C1170050gRc.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public final void LJJIFFI(boolean z) {
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2;
        InterfaceC1163310gGk interfaceC1163310gGkLJ;
        String str = LJIIIZ().c;
        boolean zAD = AD();
        VosViewModel vosViewModelLJIIIZ = LJIIIZ();
        String strLJIIIIZZ = LJIIIIZZ();
        vosViewModelLJIIIZ.getClass();
        Intrinsics.checkNotNullParameter(strLJIIIIZZ, "<set-?>");
        vosViewModelLJIIIZ.c = strLJIIIIZZ;
        AbstractC1172890gWC abstractC1172890gWCLJIJ = LJIJ();
        abstractC1172890gWCLJIJ.LJ().LIZ(z);
        if (!((VosComponentImpl) abstractC1172890gWCLJIJ.LIZ).AD() || !abstractC1172890gWCLJIJ.LJIIJJI().o) {
            abstractC1172890gWCLJIJ.LJIIJJI().f12222t.setValue(Boolean.TRUE);
        }
        if (!zAD || !Intrinsics.areEqual(str, LJIIIZ().c)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show ");
            sb.append(LJI());
            sb.append(" entrance on ");
            sb.append(LJIIIZ().c);
            C1170050gRc.LIZJ(StringBuilderCache.release(sb));
        }
        if (!this.k && (searchEnterParam = this.a.LIZIZ().a) != null && searchEnterParam.getOpenVosPanel() && ((searchEnterParam2 = this.a.LIZIZ().a) == null || !searchEnterParam2.isPassiveSearch())) {
            if (Intrinsics.areEqual(LJI(), "search_keyboard")) {
                InterfaceC1163310gGk interfaceC1163310gGkLJ2 = LJ();
                if ((interfaceC1163310gGkLJ2 == null || !interfaceC1163310gGkLJ2.jI0()) && (interfaceC1163310gGkLJ = LJ()) != null && interfaceC1163310gGkLJ.isKeyboardShowing()) {
                    SearchTool.LJII().post(new Runnable() { // from class: X.0gVy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJ("schema", true);
                        }
                    });
                }
            } else {
                SearchTool.LJII().post(new Runnable() { // from class: X.0gVz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJ("schema", true);
                    }
                });
            }
        }
        this.k = true;
    }

    @Override // com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent
    public final void LJIIL(int i, int i2) {
        LJJII();
        LJIJ().LJIILLIIL(i, i2);
    }

    public final void LJJ(String str, boolean z) {
        String str2;
        LJIJ().LJIJJ(str, z);
        if (this.e.getGuideWordStrategy()) {
            str2 = LJIIIZ().b;
        } else {
            str2 = "";
        }
        LJIIIZ().Yk1(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open ");
        sb.append(LJI());
        sb.append(" panel");
        C1170050gRc.LIZJ(StringBuilderCache.release(sb));
    }
}
