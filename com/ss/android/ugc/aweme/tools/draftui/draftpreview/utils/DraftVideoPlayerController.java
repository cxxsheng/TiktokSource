package com.ss.android.ugc.aweme.tools.draftui.draftpreview.utils;

import X.C0S1E;
import X.C0S1J;
import X.C1ANX;
import X.C713010RrE;
import X.C713310Rri;
import X.C714970RuO;
import X.C715160Ruh;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C720770S8y;
import X.C720780S8z;
import X.C721060SAb;
import X.C908020Zcz;
import Y.AObjectS52S0400000_17;
import Y.AObjectS74S0200000_17;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DraftVideoPlayerController {
    public C0S1E LIZ;
    public VEPreviewParams LIZIZ;
    public LifecycleOwner LIZJ;
    public final MutableLiveData<C715290Ruu> LIZLLL = new MutableLiveData<>();
    public final C0S1J<C715160Ruh> LJ = new C0S1J<>();
    public final C908020Zcz<C713310Rri> LJFF = new C908020Zcz<>();

    public final C0S1E LIZ() {
        C0S1E c0s1e = this.LIZ;
        if (c0s1e != null) {
            return c0s1e;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    public DraftVideoPlayerController() {
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
    }

    public final void LIZIZ(LifecycleOwner owner, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZJ = owner;
        this.LIZ = new C0S1E(model);
        C715310Ruw.LJ("dvpc#init", new ALambdaS542S0200000_17(this, model, 40));
        LIZ().LJFF(4);
    }

    public final void LIZJ(Context context, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        C715310Ruw.LJ("dvpc#init", new ALambdaS542S0200000_17(model, this, 41));
        C0S1E c0s1eLIZ = LIZ();
        VEPreviewParams vEPreviewParamsLJIIIZ = EditPageModelExtension.LJIIIZ(model, 2, 30);
        this.LIZIZ = vEPreviewParamsLJIIIZ;
        int i = model.mVideoCanvasWidth;
        if (i == 0) {
            vEPreviewParamsLJIIIZ.mCanvasWidth = vEPreviewParamsLJIIIZ.getPreviewWidth();
        } else {
            vEPreviewParamsLJIIIZ.mCanvasWidth = i;
        }
        LifecycleOwner lifecycleOwner = null;
        if (model.mVideoCanvasWidth == 0) {
            VEPreviewParams vEPreviewParams = this.LIZIZ;
            if (vEPreviewParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vePreviewParams");
                vEPreviewParams = null;
            }
            VEPreviewParams vEPreviewParams2 = this.LIZIZ;
            if (vEPreviewParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vePreviewParams");
                vEPreviewParams2 = null;
            }
            vEPreviewParams.mCanvasHeight = vEPreviewParams2.getPreviewHeight();
        } else {
            VEPreviewParams vEPreviewParams3 = this.LIZIZ;
            if (vEPreviewParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vePreviewParams");
                vEPreviewParams3 = null;
            }
            vEPreviewParams3.mCanvasHeight = model.mVideoCanvasHeight;
        }
        VEPreviewParams vEPreviewParams4 = this.LIZIZ;
        if (vEPreviewParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vePreviewParams");
            vEPreviewParams4 = null;
        }
        vEPreviewParams4.setEnableAutoStart(false);
        MutableLiveData mutableLiveData = new MutableLiveData();
        VEPreviewParams vEPreviewParams5 = this.LIZIZ;
        if (vEPreviewParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vePreviewParams");
            vEPreviewParams5 = null;
        }
        mutableLiveData.setValue(vEPreviewParams5);
        c0s1eLIZ.LJFF = mutableLiveData;
        C0S1E c0s1eLIZ2 = LIZ();
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        VEPreviewMusicParams vEPreviewMusicParams = new VEPreviewMusicParams();
        vEPreviewMusicParams.l = model.isFastImport();
        vEPreviewMusicParams.a = model.getMusicPath();
        vEPreviewMusicParams.b = model.mMusicStart;
        vEPreviewMusicParams.c = C721060SAb.LIZ(model.music, model.getMusicPath());
        AVMusic aVMusic = model.music;
        if ((!model.isDuet() || model.isDuetSing()) && aVMusic != null && aVMusic.getShootDuration() > 0 && Math.abs(vEPreviewMusicParams.c - aVMusic.getShootDuration()) >= 1000) {
            vEPreviewMusicParams.d = aVMusic.getShootDuration();
        } else {
            vEPreviewMusicParams.d = vEPreviewMusicParams.c;
        }
        vEPreviewMusicParams.e = model.musicVolume;
        vEPreviewMusicParams.f = model.musicId;
        vEPreviewMusicParams.j = model.previewStartTime;
        mutableLiveData2.setValue(vEPreviewMusicParams);
        c0s1eLIZ2.LJI = mutableLiveData2;
        LIZ().LJIIIZ = this.LJFF;
        LIZ().LJII = new MutableLiveData();
        LIZ().LJIIIIZZ = this.LIZLLL;
        LIZ().LJJIIZI.LJFF = new ArrayList<>();
        C0S1E c0s1eLIZ3 = LIZ();
        C0S1J<C714970RuO> c0s1j = new C0S1J<>();
        C714970RuO c714970RuOLIZLLL = C1ANX.LIZLLL(LIZ().LJJIIZI.LJIJJLI(), model.mTimeEffect);
        if (c714970RuOLIZLLL != null) {
            c0s1j.setValue(c714970RuOLIZLLL);
        }
        c0s1eLIZ3.LJIIJ = c0s1j;
        LIZ().LJIIJJI = this.LJ;
        LIZ().LJIIL = new MutableLiveData();
        LIZ().LJIILIIL = new MutableLiveData();
        LIZ().LJIILJJIL = new MutableLiveData();
        LIZ().LJJIIZI.LIZJ = new MutableLiveData<>();
        C0S1E c0s1eLIZ4 = LIZ();
        MutableLiveData<InfoStickerModel> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(model.infoStickerModel);
        c0s1eLIZ4.LJIILL = mutableLiveData3;
        C0S1E c0s1eLIZ5 = LIZ();
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        mutableLiveData4.setValue(new C713010RrE(model.autoEnhanceOn, model.autoEnhanceType, true, C720780S8z.LIZ(), C720780S8z.LIZIZ(), C720770S8y.LIZIZ(model.autoEnhanceType)));
        c0s1eLIZ5.LJIJ = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        if (model.getTuningData() != null) {
            mutableLiveData5.setValue(model.getTuningData());
        }
        LIZ().getClass();
        HashMap map = new HashMap();
        MutableLiveData<Void> mutableLiveData6 = LIZ().LJJ;
        LifecycleOwner lifecycleOwner2 = this.LIZJ;
        if (lifecycleOwner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            lifecycleOwner2 = null;
        }
        mutableLiveData6.observe(lifecycleOwner2, new AObjectS52S0400000_17(map, this, model, context, 1));
        MutableLiveData<Integer> mutableLiveData7 = LIZ().LJIJJLI;
        LifecycleOwner lifecycleOwner3 = this.LIZJ;
        if (lifecycleOwner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
        } else {
            lifecycleOwner = lifecycleOwner3;
        }
        mutableLiveData7.observe(lifecycleOwner, new AObjectS74S0200000_17(this, model, 4));
    }
}
