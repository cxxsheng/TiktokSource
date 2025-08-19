package com.ss.android.ugc.aweme.album.ui.mixed;

import X.AbstractViewOnClickListenerC1395280mIt;
import X.C04AB;
import X.C0QRP;
import X.C429380Glp;
import X.C674970QSu;
import X.InterfaceC672920QKx;
import X.InterfaceC673550QNi;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.mixed.ExtractMusicController;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ExtractMusicController implements InterfaceC672920QKx {
    public DmtTextView LIZIZ;
    public View LIZJ;
    public AVMediaChooseBaseFragment LIZLLL;
    public AVMediaChooseBaseFragment LJ;
    public AVMediaChooseBaseFragment LJFF;
    public AVMediaChooseBaseFragment LJI;
    public InterfaceC673550QNi LJIIIIZZ;
    public Drawable LJIIIZ;
    public Drawable LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public ChooseMediaViewModel LJIILJJIL;
    public AvAlbumModel LJIILL;
    public final ArrayList<MyMediaModel> LIZ = new ArrayList<>();
    public Function0<? extends C0QRP> LJII = AFLambdaS314S0000000_16.get$arr$(124);
    public int LJIILIIL = -1;
    public int LJIILLIIL = 1;
    public List<String> LJIIZILJ = new ArrayList();

    @Override // X.InterfaceC672920QKx
    public final void LIZ(int i, int i2) {
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZIZ(MyMediaModel myMediaModel) {
        return true;
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZJ(MyMediaModel myMediaModel) {
        return true;
    }

    @Override // X.InterfaceC672920QKx
    public final View LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final View LJ() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC672920QKx
    public final CutSameVideoImageExtraData LJII() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIIIZZ(ViewStub viewStub, Function0<Boolean> function0, Function0<Unit> function02, Function2<? super View, ? super Intent, Unit> function2, Function0<Unit> function03) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIIZ(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJJI(MyMediaModel myMediaModel) {
    }

    @Override // X.InterfaceC672920QKx
    public final DuxCheckBox LJIILL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIILLIIL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final VideoImageMixedBaseAdapter LJIJ() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJJ(boolean z) {
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIJJLI(int i) {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIL() {
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJI(ECCommentModel eCCommentModel) {
    }

    @Override // X.InterfaceC672920QKx
    public final CheckBox getCheckBoxOrigin() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC672920QKx
    public final InterfaceC673550QNi LJIILJJIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIZILJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC672920QKx
    public final View getSureTextView() {
        return LJJII();
    }

    @Override // X.InterfaceC672920QKx
    public final View LJI() {
        if (this.LIZJ != null) {
            return LJJIFFI();
        }
        return null;
    }

    public final View LJJIFFI() {
        View view = this.LIZJ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final DmtTextView LJJII() {
        DmtTextView dmtTextView = this.LIZIZ;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sureTextView");
        return null;
    }

    public final void LJJIIJ() {
        Iterator<MyMediaModel> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 1;
        while (it.hasNext()) {
            it.next().b = i;
            i++;
        }
    }

    public final void LJJIII() {
        boolean z;
        LJJII().setText("提取音频");
        int size = this.LIZ.size();
        if (size != 0 && size >= this.LJIILLIIL) {
            z = true;
        } else {
            z = false;
        }
        DmtTextView dmtTextViewLJJII = LJJII();
        Drawable drawable = null;
        if (z) {
            if (dmtTextViewLJJII != null) {
                dmtTextViewLJJII.setTextColor(-1);
                Drawable drawable2 = this.LJIIIZ;
                if (drawable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickDrawable");
                } else {
                    drawable = drawable2;
                }
                dmtTextViewLJJII.setBackground(drawable);
            }
            this.LJIIJJI = true;
        } else {
            if (dmtTextViewLJJII != null) {
                dmtTextViewLJJII.setTextColor(1461065763);
                Drawable drawable3 = this.LJIIJ;
                if (drawable3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unClickDrawable");
                } else {
                    drawable = drawable3;
                }
                dmtTextViewLJJII.setBackground(drawable);
            }
            this.LJIIJJI = false;
        }
        ChooseMediaViewModel chooseMediaViewModel = this.LJIILJJIL;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.Jl1(0, LJJII().getText().toString(), this.LJIIJJI);
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void setVisibility(int i) {
        LJJIFFI().setVisibility(i);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJI(VideoImageMixedConfig videoImageMixedConfig) {
        int i;
        AvAlbumModel avAlbumModel;
        AvAlbumModel avAlbumModel2 = videoImageMixedConfig.LJIIJ;
        if (avAlbumModel2 != null) {
            this.LJIILL = avAlbumModel2;
            this.LJIILIIL = avAlbumModel2.a;
            this.LJIILLIIL = avAlbumModel2.L;
        }
        this.LIZLLL = videoImageMixedConfig.LIZJ;
        this.LJ = videoImageMixedConfig.LIZLLL;
        this.LJFF = videoImageMixedConfig.LJ;
        this.LJI = videoImageMixedConfig.LJFF;
        this.LJIIIIZZ = videoImageMixedConfig.LIZIZ;
        this.LJIILJJIL = videoImageMixedConfig.LJIIIZ;
        if (this.LJIILIIL == 5 && (avAlbumModel = this.LJIILL) != null) {
            i = avAlbumModel.M;
            this.LJIIL = i;
            this.LJIIZILJ = videoImageMixedConfig.LJII;
            this.LJII = videoImageMixedConfig.LJIIL;
        }
        C429380Glp.LIZ.getClass();
        i = 35;
        this.LJIIL = i;
        this.LJIIZILJ = videoImageMixedConfig.LJII;
        this.LJII = videoImageMixedConfig.LJIIL;
    }

    @Override // X.InterfaceC672920QKx
    public final int LJIILIIL(MyMediaModel myMediaModel, boolean z) {
        if (z) {
            if (myMediaModel != null) {
                if (!this.LIZ.contains(myMediaModel)) {
                    MyMediaModel myMediaModel2 = myMediaModel.f;
                    if (myMediaModel2 != null) {
                        myMediaModel2.g++;
                    } else {
                        myMediaModel.g++;
                    }
                }
                this.LIZ.add(myMediaModel);
                LJJIIJ();
                LJJIII();
                int size = (this.LJIIL - this.LIZ.size()) - this.LJIIZILJ.size();
                if (size < 0 || !z || size == 0) {
                }
            }
            return this.LIZ.size();
        }
        if (myMediaModel != null) {
            if (this.LIZ.contains(myMediaModel)) {
                if (myMediaModel.f != null) {
                    r1.g--;
                } else {
                    myMediaModel.g--;
                }
            }
            this.LIZ.remove(myMediaModel);
            LJJIIJ();
            LJJIII();
            if ((this.LJIIL - this.LIZ.size()) - this.LJIIZILJ.size() < 0) {
            }
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJ;
        if (aVMediaChooseBaseFragment != null) {
            aVMediaChooseBaseFragment.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJFF;
        if (aVMediaChooseBaseFragment2 != null) {
            aVMediaChooseBaseFragment2.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJI;
        if (aVMediaChooseBaseFragment3 != null) {
            aVMediaChooseBaseFragment3.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LIZLLL;
        if (aVMediaChooseBaseFragment4 != null) {
            aVMediaChooseBaseFragment4.GV();
        }
        C0QRP c0qrpInvoke = this.LJII.invoke();
        if (c0qrpInvoke != null) {
            c0qrpInvoke.SU0();
        }
        return this.LIZ.size();
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJ(Context context, LifecycleOwner lifecycleOwner, Function0 contentViewProvider) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentViewProvider, "contentViewProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        View view = (View) contentViewProvider.invoke();
        if (view == null) {
            return;
        }
        this.LIZJ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIFFI(), R.id.cu_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.LIZIZ = dmtTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJII(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QNt
            {
                super(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ExtractMusicController extractMusicController = this.f;
                InterfaceC673550QNi interfaceC673550QNi = extractMusicController.LJIIIIZZ;
                if (interfaceC673550QNi != null) {
                    interfaceC673550QNi.LIZLLL(extractMusicController.LIZ);
                }
            }
        });
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJJIFFI().getContext().getResources(), R.color.__res_0x7f06103a);
        int iLIZ = (int) C04AB.LIZ(LJJIFFI().getContext(), 2.0f);
        Drawable drawableLIZIZ = C674970QSu.LIZIZ(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0, iLIZ);
        Intrinsics.checkNotNullExpressionValue(drawableLIZIZ, "createRectNormalDrawable(...)");
        this.LJIIIZ = drawableLIZIZ;
        Drawable drawableLIZIZ2 = C674970QSu.LIZIZ(0, 253106211, 0, iLIZ);
        Intrinsics.checkNotNullExpressionValue(drawableLIZIZ2, "createRectNormalDrawable(...)");
        this.LJIIJ = drawableLIZIZ2;
        LJJIII();
    }
}
