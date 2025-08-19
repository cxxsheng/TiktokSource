package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input;

import X.C099T;
import X.C0KIM;
import X.C0KOO;
import X.C0ZJD;
import X.C1197360h9f;
import X.C1200360hEV;
import X.C1201480hGJ;
import X.C1201570hGS;
import X.C1202260hHZ;
import X.C1202270hHa;
import X.C1202310hHe;
import X.C1202540hI1;
import X.C1202560hI3;
import X.C1203550hJe;
import X.C14HI;
import X.C3268018l;
import X.C517580KBl;
import X.InterfaceC1202430hHq;
import X.InterfaceC1202480hHv;
import X.InterfaceC1202680hIF;
import X.InterfaceC1204290hKq;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS223S0200000_26;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.state.ImageUploadStatus;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAIEnableImageExp;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiViewUtils;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchAIInputEditBar implements InterfaceC1204290hKq {
    public static final /* synthetic */ int LJJJJJL = 0;
    public final View LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final ConstraintLayout LJFF;
    public final FragmentActivity LJI;
    public final List<InterfaceC1202480hHv> LJII;
    public final Button LJIIIIZZ;
    public final LinearLayout LJIIIZ;
    public final TextView LJIIJ;
    public final FrameLayout LJIIJJI;
    public final FrameLayout LJIIL;
    public final ImageView LJIILIIL;
    public final ConstraintLayout LJIILJJIL;
    public final SearchEditText LJIILL;
    public final View LJIILLIIL;
    public final ConstraintLayout LJIIZILJ;
    public final FrameLayout LJIJ;
    public final FrameLayout LJIJI;
    public final FrameLayout LJIJJ;
    public final View LJIJJLI;
    public final View LJIL;
    public LinearLayout LJJ;
    public final ConstraintLayout LJJI;
    public final ConstraintLayout LJJIFFI;
    public final Lazy LJJII;
    public final C1203550hJe LJJIII;
    public final Lazy LJJIIJ;
    public final RecyclerView LJJIIJZLJL;
    public final TextView LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final int LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public final Lazy LJJIL;
    public final Lazy LJJIZ;
    public final Lazy LJJJ;
    public final ArrayList<Function0<Unit>> LJJJI;
    public final Lazy LJJJIL;
    public final int LJJJJ;
    public final ACListenerS40S0100000_2 LJJJJI;
    public String LJJJJIZL;
    public InputMode LJJJJJ;

    public final C1202270hHa LJIIIZ() {
        return C1202260hHZ.LIZ(this.LJI);
    }

    public final SearchAiViewModel LJIIJ() {
        return C517580KBl.LIZ(this.LJI);
    }

    @Override // X.InterfaceC1204290hKq
    public final void LIZ() {
        this.LIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJI, R.color.BGPrimary));
    }

    @Override // X.InterfaceC1204290hKq
    public final void LIZIZ() {
        this.LIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJI, R.color.__res_0x7f0617e2));
    }

    public final ImageView LJI() {
        return (ImageView) this.LJJII.getValue();
    }

    public final SearchAIInputImageModule LJIIIIZZ() {
        return (SearchAIInputImageModule) this.LJJIIJ.getValue();
    }

    public final boolean LJII() {
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (SearchAIEnableImageExp.LIZ() && (searchAIInputImageModuleLJIIIIZZ = LJIIIIZZ()) != null && (mutableLiveData = searchAIInputImageModuleLJIIIIZZ.LJIIJJI) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void LJ() {
        C1203550hJe c1203550hJe = this.LJJIII;
        if (c1203550hJe != null) {
            c1203550hJe.LIZ.LJ(-1, "rest_to_non", false);
        }
        if (SearchAiInputHotZoneExperiment.LIZ() && this.LJIIIZ.getVisibility() == 4) {
            this.LJIIIZ.setVisibility(8);
            this.LJJIIZI = true;
        }
    }

    public final void LJFF() {
        MutableLiveData<C1202310hHe> mutableLiveData;
        if (this.LJFF.getVisibility() == 0) {
            this.LJFF.setVisibility(8);
            this.LJ.setVisibility(8);
            SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
            if (searchAiViewModelLJIIJ != null && (mutableLiveData = searchAiViewModelLJIIJ.o) != null) {
                mutableLiveData.setValue(null);
            }
        }
    }

    public final void LJIIL() {
        C1202560hI3 c1202560hI3;
        C1202540hI1 c1202540hI1;
        String str;
        this.LJJIJ = false;
        SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
        if (searchAiViewModelLJIIJ != null && (c1202560hI3 = searchAiViewModelLJIIJ.a) != null && (c1202540hI1 = c1202560hI3.LIZIZ) != null && (str = c1202540hI1.LJ) != null && (!StringsKt__StringsKt.isBlank(str))) {
            LIZLLL();
            LJIL(str, true);
            SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(this.LJI);
            if (searchAiViewModelLIZ != null) {
                searchAiViewModelLIZ.el1(InputMode.MANUAL, false);
            }
        }
    }

    public final void LJIILIIL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.LJIJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.bottomMargin > 0) {
            LJJIII(0);
            if (C3268018l.LIZ) {
                this.LJIJI.setBackgroundResource(R.drawable.__res_0x7f085327);
                return;
            }
            this.LJIJI.setBackgroundResource(0);
            Lazy lazy = SearchAiViewUtils.LIZ;
            SearchAiViewUtils.LIZ(this.LJIJJLI);
        }
    }

    public final void LJIILJJIL() {
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        if (this.LJIILJJIL.getVisibility() == 0) {
            AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
            SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
            String str = null;
            if (searchAiViewModelLJIIJ != null && (c1202560hI3 = searchAiViewModelLJIIJ.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            aiInputButtonShowEvent.LJJIJIIJI(enterFrom);
            if (LJIIJ() != null) {
                str = "ai_chat";
            }
            aiInputButtonShowEvent.LJLJLLL(str);
            aiInputButtonShowEvent.LJLL("microphone");
            aiInputButtonShowEvent.post();
        }
    }

    public final void LJIILLIIL() {
        if (SearchAiInputHotZoneExperiment.LIZ() && this.LJIIIZ.getVisibility() == 8) {
            this.LJIIIZ.setVisibility(4);
            this.LJJIIZI = false;
        }
        LJIILIIL();
        this.LJIILL.setFocusable(true);
        this.LJIILL.setFocusableInTouchMode(true);
        this.LJIILL.requestFocus();
        C1203550hJe c1203550hJe = this.LJJIII;
        if (c1203550hJe != null) {
            c1203550hJe.LIZ.LJ(-2, "SOFT_KEYBOARD", false);
        }
    }

    public final void LJIIJJI() {
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ;
        InterfaceC1202680hIF interfaceC1202680hIFYk12;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ2;
        InterfaceC1202680hIF interfaceC1202680hIFYk13;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ3;
        if (C099T.LIZ()) {
            SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
            if (searchAiViewModelLJIIJ != null && (interfaceC1202680hIFYk13 = searchAiViewModelLJIIJ.Yk1()) != null && (interfaceC1202430hHqLJIIIIZZ3 = interfaceC1202680hIFYk13.LJIIIIZZ(null)) != null) {
                interfaceC1202430hHqLJIIIIZZ3.u();
            }
            SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
            if (searchAiViewModelLJIIJ2 != null && !searchAiViewModelLJIIJ2.al1()) {
                if (LJJI(String.valueOf(this.LJIILL.getText()))) {
                    SearchAiViewModel searchAiViewModelLJIIJ3 = LJIIJ();
                    if (searchAiViewModelLJIIJ3 != null && (interfaceC1202680hIFYk12 = searchAiViewModelLJIIJ3.Yk1()) != null && (interfaceC1202430hHqLJIIIIZZ2 = interfaceC1202680hIFYk12.LJIIIIZZ(null)) != null) {
                        interfaceC1202430hHqLJIIIIZZ2.LLLLII();
                        return;
                    }
                    return;
                }
                SearchAiViewModel searchAiViewModelLJIIJ4 = LJIIJ();
                if (searchAiViewModelLJIIJ4 == null || (interfaceC1202680hIFYk1 = searchAiViewModelLJIIJ4.Yk1()) == null || (interfaceC1202430hHqLJIIIIZZ = interfaceC1202680hIFYk1.LJIIIIZZ(null)) == null) {
                    return;
                }
                interfaceC1202430hHqLJIIIIZZ.LLLLLZIL();
            }
        }
    }

    public final void LJIILL() {
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        String enterFrom2;
        String str;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        String str2 = "ai_chat";
        if (this.LJIILJJIL.getVisibility() == 0) {
            AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
            SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
            if (searchAiViewModelLJIIJ != null && (c1202560hI32 = searchAiViewModelLJIIJ.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
                enterFrom2 = enterMobParams2.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            aiInputButtonShowEvent.LJJIJIIJI(enterFrom2);
            if (LJIIJ() != null) {
                str = "ai_chat";
            } else {
                str = null;
            }
            aiInputButtonShowEvent.LJLJLLL(str);
            aiInputButtonShowEvent.LJLL("keyboard");
            aiInputButtonShowEvent.post();
        }
        if (this.LJIILLIIL.getVisibility() == 0) {
            AiVoiceButtonShowEvent aiVoiceButtonShowEvent = new AiVoiceButtonShowEvent();
            SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
            if (searchAiViewModelLJIIJ2 != null && (c1202560hI3 = searchAiViewModelLJIIJ2.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            aiVoiceButtonShowEvent.LJJIJIIJI(enterFrom);
            if (LJIIJ() == null) {
                str2 = null;
            }
            aiVoiceButtonShowEvent.LJLJLJ(str2);
            aiVoiceButtonShowEvent.post();
        }
    }

    public final void LIZLLL() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1200360hEV> mutableLiveData2;
        if (LJII()) {
            SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ = LJIIIIZZ();
            boolean z = true;
            if (searchAIInputImageModuleLJIIIIZZ != null) {
                if (searchAIInputImageModuleLJIIIIZZ.LJIILLIIL) {
                    searchAIInputImageModuleLJIIIIZZ.LIZJ();
                }
                searchAIInputImageModuleLJIIIIZZ.LIZ.LJIIL.setVisibility(0);
                searchAIInputImageModuleLJIIIIZZ.LIZ.LJIIJJI.setAlpha(1.0f);
                searchAIInputImageModuleLJIIIIZZ.LIZJ.setVisibility(8);
                SearchAiViewModel searchAiViewModelLIZIZ = searchAIInputImageModuleLJIIIIZZ.LIZIZ();
                if (searchAiViewModelLIZIZ != null && (mutableLiveData2 = searchAiViewModelLIZIZ.x) != null) {
                    mutableLiveData2.setValue(new C1200360hEV(null, null, 3));
                }
                searchAIInputImageModuleLJIIIIZZ.LJIIJJI.setValue(Boolean.FALSE);
                C0ZJD<C1201480hGJ> c0zjd = searchAIInputImageModuleLJIIIIZZ.LJII;
                if (c0zjd != null) {
                    c0zjd.a = true;
                }
                searchAIInputImageModuleLJIIIIZZ.LIZLLL.setImageBitmap(null);
                searchAIInputImageModuleLJIIIIZZ.LJIIL = null;
                searchAIInputImageModuleLJIIIIZZ.LJIIJ = null;
            }
            this.LJJJJIZL = "";
            SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
            if (searchAiViewModelLJIIJ != null && (mutableLiveData = searchAiViewModelLJIIJ.f12012O) != null) {
                if (StringsKt__StringsKt.trim((CharSequence) String.valueOf(this.LJIILL.getText())).toString().length() <= 0) {
                    z = false;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
            }
            this.LJIILL.setMaxHeight(this.LJI.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709cb));
        }
    }

    public final void LJIIZILJ() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<C1202310hHe> mutableLiveData3;
        MutableLiveData<C1202310hHe> mutableLiveData4;
        C1202310hHe value;
        MutableLiveData<Boolean> mutableLiveData5;
        SearchAiViewModel searchAiViewModelLJIIJ;
        MutableLiveData<Boolean> mutableLiveData6;
        SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
        if (searchAiViewModelLJIIJ2 != null && (mutableLiveData4 = searchAiViewModelLJIIJ2.o) != null && (value = mutableLiveData4.getValue()) != null && value.LIZ()) {
            this.LJIILL.setText("");
            if (this.LJIILL.getVisibility() == 0) {
                this.LJIILJJIL.setVisibility(0);
                this.LJIIL.setVisibility(0);
                this.LJIIJJI.setVisibility(0);
            }
            C1202270hHa c1202270hHaLJIIIZ = LJIIIZ();
            if (c1202270hHaLJIIIZ != null && (mutableLiveData5 = c1202270hHaLJIIIZ.g) != null && Intrinsics.areEqual(mutableLiveData5.getValue(), Boolean.TRUE) && (searchAiViewModelLJIIJ = LJIIJ()) != null && (mutableLiveData6 = searchAiViewModelLJIIJ.q) != null) {
                mutableLiveData6.setValue(Boolean.TRUE);
            }
        }
        SearchAiViewModel searchAiViewModelLJIIJ3 = LJIIJ();
        if (searchAiViewModelLJIIJ3 != null && (mutableLiveData3 = searchAiViewModelLJIIJ3.o) != null) {
            mutableLiveData3.setValue(null);
        }
        C1202270hHa c1202270hHaLJIIIZ2 = LJIIIZ();
        if (c1202270hHaLJIIIZ2 != null && (mutableLiveData2 = c1202270hHaLJIIIZ2.g) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        SearchAiViewModel searchAiViewModelLJIIJ4 = LJIIJ();
        if (searchAiViewModelLJIIJ4 != null && (mutableLiveData = searchAiViewModelLJIIJ4.q) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    public final void LJIJI() {
        MutableLiveData<String> mutableLiveData;
        FrameLayout.LayoutParams layoutParams;
        C1203550hJe c1203550hJe = this.LJJIII;
        if (c1203550hJe != null) {
            c1203550hJe.LIZ.LJ(-1, "rest_to_non", false);
        }
        LJ();
        if (SearchAiInputHotZoneExperiment.LIZ() && (this.LJIIIZ.getVisibility() == 4 || this.LJIIIZ.getVisibility() == 0)) {
            this.LJIIIZ.setVisibility(8);
            this.LJJIIZI = true;
        }
        this.LJIIIIZZ.setBackgroundResource(R.drawable.__res_0x7f08740a);
        ViewGroup.LayoutParams layoutParams2 = this.LJIJI.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.leftMargin = this.LJI.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709d6);
        }
        this.LJIJI.requestLayout();
        ViewExtensionsKt.LJIIIZ(LJI());
        SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
        if (searchAiViewModelLJIIJ != null && (mutableLiveData = searchAiViewModelLJIIJ.f) != null) {
            mutableLiveData.setValue("");
        }
        LJIL(this.LJJJJIZL, true);
        this.LJIILL.clearFocus();
        LJIJJ(new ALambdaS857S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.LIZIZ.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
        LIZLLL();
    }

    public final void LIZJ() {
        InputMode value;
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        String enterFrom2;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        NextLiveData<InputMode> nextLiveData;
        ImageUploadStatus value2;
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ;
        ImageUploadStatus value3;
        MutableLiveData<ImageUploadStatus> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<ImageUploadStatus> mutableLiveData3;
        if (C0KOO.LIZ()) {
            return;
        }
        LJFF();
        String str = null;
        if (LJII()) {
            SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
            if (searchAiViewModelLJIIJ != null && (mutableLiveData3 = searchAiViewModelLJIIJ.P) != null) {
                value2 = mutableLiveData3.getValue();
            } else {
                value2 = null;
            }
            if (value2 == ImageUploadStatus.FAILED || ((searchAIInputImageModuleLJIIIIZZ = LJIIIIZZ()) != null && (mutableLiveData2 = searchAIInputImageModuleLJIIIIZZ.LJIIIZ) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE))) {
                String string = this.LJI.getString(R.string.__res_0x7f117825);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ2 = LJIIIIZZ();
                if (searchAIInputImageModuleLJIIIIZZ2 != null) {
                    searchAIInputImageModuleLJIIIIZZ2.LIZLLL(string);
                    return;
                }
                return;
            }
            SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
            if (searchAiViewModelLJIIJ2 != null && (mutableLiveData = searchAiViewModelLJIIJ2.P) != null) {
                value3 = mutableLiveData.getValue();
            } else {
                value3 = null;
            }
            if (value3 == ImageUploadStatus.UPLOADING) {
                String string2 = this.LJI.getString(R.string.__res_0x7f117826);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ3 = LJIIIIZZ();
                if (searchAIInputImageModuleLJIIIIZZ3 != null) {
                    searchAIInputImageModuleLJIIIIZZ3.LIZLLL(string2);
                    return;
                }
                return;
            }
        }
        SearchAiViewModel searchAiViewModelLJIIJ3 = LJIIJ();
        if (searchAiViewModelLJIIJ3 != null && (nextLiveData = searchAiViewModelLJIIJ3.r) != null) {
            value = nextLiveData.getValue();
        } else {
            value = null;
        }
        InputMode inputMode = InputMode.VOICE;
        if (value == inputMode) {
            LJIILLIIL();
            SearchAiViewModel searchAiViewModelLJIIJ4 = LJIIJ();
            if (searchAiViewModelLJIIJ4 != null) {
                searchAiViewModelLJIIJ4.el1(InputMode.MANUAL, true);
            }
            AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
            SearchAiViewModel searchAiViewModelLJIIJ5 = LJIIJ();
            if (searchAiViewModelLJIIJ5 != null && (c1202560hI32 = searchAiViewModelLJIIJ5.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
                enterFrom2 = enterMobParams2.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            aiInputButtonClickEvent.LJJIJIIJI(enterFrom2);
            if (LJIIJ() != null) {
                str = "ai_chat";
            }
            aiInputButtonClickEvent.LJLJLLL(str);
            aiInputButtonClickEvent.LJLL("keyboard");
            aiInputButtonClickEvent.post();
            return;
        }
        SearchAiViewModel searchAiViewModelLJIIJ6 = LJIIJ();
        if (searchAiViewModelLJIIJ6 != null) {
            searchAiViewModelLJIIJ6.el1(inputMode, true);
        }
        AiInputButtonClickEvent aiInputButtonClickEvent2 = new AiInputButtonClickEvent();
        SearchAiViewModel searchAiViewModelLJIIJ7 = LJIIJ();
        if (searchAiViewModelLJIIJ7 != null && (c1202560hI3 = searchAiViewModelLJIIJ7.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        aiInputButtonClickEvent2.LJJIJIIJI(enterFrom);
        if (LJIIJ() != null) {
            str = "ai_chat";
        }
        aiInputButtonClickEvent2.LJLJLLL(str);
        aiInputButtonClickEvent2.LJLL("microphone");
        aiInputButtonClickEvent2.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII() {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar.LJJII():void");
    }

    public final void LJIJJ(Function0<Unit> function0) {
        if (this.LJJIJIIJIL) {
            function0.invoke();
        }
    }

    public final void LJIJ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        if (z) {
            this.LJIILL.setText("");
        }
        this.LJIILL.clearFocus();
        LJ();
        C1203550hJe c1203550hJe = this.LJJIII;
        if (c1203550hJe != null) {
            c1203550hJe.LIZ();
        }
        SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
        if (searchAiViewModelLJIIJ != null && searchAiViewModelLJIIJ.al1()) {
            LJIJI();
        }
        SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
        if (searchAiViewModelLJIIJ2 != null && (mutableLiveData = searchAiViewModelLJIIJ2.D) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        LJIIJJI();
    }

    public final void LJJ(Bitmap bitmap) {
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ = LJIIIIZZ();
        if (searchAIInputImageModuleLJIIIIZZ != null) {
            if (bitmap != null && !bitmap.isRecycled()) {
                searchAIInputImageModuleLJIIIIZZ.LJIIL = bitmap;
                searchAIInputImageModuleLJIIIIZZ.LIZLLL.setImageBitmap(bitmap);
                searchAIInputImageModuleLJIIIIZZ.LJ();
            } else {
                String string = searchAIInputImageModuleLJIIIIZZ.LIZIZ.getString(R.string.__res_0x7f117823);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                searchAIInputImageModuleLJIIIIZZ.LIZLLL(string);
                searchAIInputImageModuleLJIIIIZZ.LIZ.LIZLLL();
            }
        }
    }

    public final void LJJIII(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.LJIJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginLayoutParams.bottomMargin, i);
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS223S0200000_26(marginLayoutParams, this, 5));
            valueAnimatorOfInt.start();
        }
    }

    public final void LJIJJLI(C1197360h9f c1197360h9f) {
        String enterFrom;
        String enterFromSecond;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(this.LJI);
        if (c1201570hGSLIZ != null) {
            c1201570hGSLIZ.Yk1(c1197360h9f, false, true);
        }
        SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
        if (searchAiViewModelLJIIJ != null) {
            searchAiViewModelLJIIJ.z = "type_input";
        }
        SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
        if (searchAiViewModelLJIIJ2 != null && searchAiViewModelLJIIJ2.al1()) {
            SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
            searchAiPageClickEvent.LJLJL("click_confirm_revise_query");
            SearchAiViewModel searchAiViewModelLJIIJ3 = LJIIJ();
            String str = null;
            if (searchAiViewModelLJIIJ3 != null && (c1202560hI32 = searchAiViewModelLJIIJ3.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
                enterFrom = enterMobParams2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiPageClickEvent.LJJIJIIJI(enterFrom);
            SearchAiViewModel searchAiViewModelLJIIJ4 = LJIIJ();
            if (searchAiViewModelLJIIJ4 != null && (c1202560hI3 = searchAiViewModelLJIIJ4.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                enterFromSecond = enterMobParams.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchAiPageClickEvent.LJJJLL(enterFromSecond);
            searchAiPageClickEvent.LJLJLLL("ai_chat");
            C1201570hGS c1201570hGSLIZ2 = C0KIM.LIZ(this.LJI);
            if (c1201570hGSLIZ2 != null) {
                str = c1201570hGSLIZ2.c;
            }
            searchAiPageClickEvent.LJJZ(str);
            searchAiPageClickEvent.post();
        }
        LJIJ(true);
        LIZLLL();
        this.LJJIJ = true;
    }

    public final void LJJIFFI(String str) {
        MutableLiveData<Boolean> mutableLiveData;
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ = LJIIIIZZ();
        if (searchAIInputImageModuleLJIIIIZZ != null) {
            searchAIInputImageModuleLJIIIIZZ.LJIIJ = str;
        }
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ2 = LJIIIIZZ();
        if (searchAIInputImageModuleLJIIIIZZ2 != null) {
            searchAIInputImageModuleLJIIIIZZ2.LIZJ.setVisibility(0);
            searchAIInputImageModuleLJIIIIZZ2.LJIIJJI.setValue(Boolean.TRUE);
            searchAIInputImageModuleLJIIIIZZ2.LJFF.setVisibility(0);
            searchAIInputImageModuleLJIIIIZZ2.LJFF.setImageResource(0);
        }
        SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
        if (searchAiViewModelLJIIJ != null) {
            searchAiViewModelLJIIJ.el1(InputMode.MANUAL, false);
        }
        C1203550hJe c1203550hJe = this.LJJIII;
        if (c1203550hJe != null) {
            c1203550hJe.LIZ();
        }
        LJIILLIIL();
        SearchAiViewModel searchAiViewModelLJIIJ2 = LJIIJ();
        if (searchAiViewModelLJIIJ2 != null && (mutableLiveData = searchAiViewModelLJIIJ2.f12012O) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        this.LJIILL.setMaxHeight(this.LJI.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709c9));
        this.LJIIZILJ.requestLayout();
    }

    public final boolean LJJI(String text) {
        boolean z;
        int i;
        ViewGroup.LayoutParams layoutParams;
        int marginStart;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(text, "text");
        SearchAiViewModel searchAiViewModelLJIIJ = LJIIJ();
        if (searchAiViewModelLJIIJ != null && searchAiViewModelLJIIJ.al1()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int width = LJI().getWidth();
            ImageView imageViewLJI = LJI();
            if (imageViewLJI != null) {
                layoutParams = imageViewLJI.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginStart = marginLayoutParams2.getMarginStart();
            } else {
                marginStart = 0;
            }
            int i3 = width + marginStart;
            ViewGroup.LayoutParams layoutParams2 = LJI().getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                i2 = marginLayoutParams.rightMargin;
            } else {
                i2 = 0;
            }
            i = i3 + i2;
        } else {
            i = 0;
        }
        float fLIZIZ = (C14HI.LIZIZ(this.LJI, null, null) * 0.67f) - i;
        if (this.LJIIIIZZ.getVisibility() == 0) {
            if (StringsKt__StringsKt.contains$default((CharSequence) text, (CharSequence) "\n", false, 2, (Object) null) || this.LJIILL.getPaint().measureText(text) > fLIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIL(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (z) {
            this.LJJIJIIJI = true;
        }
        this.LJIILL.setText(text);
        this.LJJIJIIJI = false;
        this.LJIILL.setSelection(text.length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:211:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x073f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchAIInputEditBar(android.view.View r44, com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.SoftInputResizeFuncLayoutView r45, android.view.View r46, android.widget.TextView r47, android.view.View r48, android.view.View r49, androidx.constraintlayout.widget.ConstraintLayout r50, androidx.fragment.app.FragmentActivity r51) {
        /*
            Method dump skipped, instructions count: 1973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar.<init>(android.view.View, com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.SoftInputResizeFuncLayoutView, android.view.View, android.widget.TextView, android.view.View, android.view.View, androidx.constraintlayout.widget.ConstraintLayout, androidx.fragment.app.FragmentActivity):void");
    }
}
