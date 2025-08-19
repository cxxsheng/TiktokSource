package com.ss.android.ugc.gamora.editor.text.preview;

import X.C0S2Y;
import X.C0S6O;
import X.C1114490f00;
import X.C1DWL;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701690RXo;
import X.C714510Rte;
import X.C717610Rye;
import X.C721530SBw;
import X.InterfaceC716300RwX;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.ugc.aweme.creative.MusicClipData;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public final class TextEditPreviewComponent extends EditPreviewComponent<InterfaceC716300RwX> implements InterfaceC716300RwX {
    public final MutableLiveData<Unit> C2;
    public final MutableLiveData<Boolean> C3;
    public final MutableLiveData<Pair<Boolean, Boolean>> G2;
    public final MutableLiveData<Unit> G3;
    public final MutableLiveData<Boolean> H2;
    public final MutableLiveData<Unit> H3;
    public final C694510R5y<ShareMsgParam> P2;
    public final MutableLiveData<Unit> P3;
    public final MutableLiveData T2;
    public final MutableLiveData V2;
    public final MutableLiveData<Unit> V3;
    public final MutableLiveData<Unit> b4;
    public final Lazy g2;
    public final MutableLiveData<C721530SBw> o3;
    public final LifecycleAwareMusicPlayer p2;
    public int u2;
    public final Lazy v2;
    public final MutableLiveData<Unit> x2;
    public final MutableLiveData<C717610Rye> y2;

    @Override // X.InterfaceC716300RwX
    public final void Lm() {
    }

    @Override // X.InterfaceC716300RwX
    public final long Si0() {
        return -1L;
    }

    @Override // X.InterfaceC716300RwX
    public final void TE() {
    }

    @Override // X.InterfaceC716300RwX
    public final void Yz0() {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onStop() {
    }

    @Override // X.InterfaceC716300RwX
    public final void tA0(C0S6O callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData Cl() {
        return this.T2;
    }

    @Override // X.InterfaceC716300RwX
    public final C694510R5y F10() {
        return this.P2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData LLIILZL() {
        return this.V2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData NE() {
        return this.y2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData QQ() {
        return this.P3;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData T71() {
        return this.o3;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData W41() {
        return this.C2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData cH0() {
        return this.H2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData oA() {
        return this.G2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData si0() {
        return this.x2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData uo() {
        return this.V3;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData yO0() {
        return this.b4;
    }

    @Override // X.InterfaceC716300RwX
    public final void EA0() {
        this.G3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void G0() {
        this.b4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void LQ() {
        this.P3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void Oj1() {
        this.H3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void Vt0() {
        this.x2.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void quitPage() {
        this.C2.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void vW() {
        this.V3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void xU0() {
        this.C3.setValue(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final MutableLiveData Ll() {
        return (MutableLiveData) this.v2.getValue();
    }

    public final VideoPublishEditModel W0() {
        return (VideoPublishEditModel) this.g2.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0S2V] */
    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveData liveData = (LiveData) this.v2.getValue();
        final String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(C500380Jd3.LIZ(), DraftResourceType.ROOT);
        final ?? r0 = new C0S2Y() { // from class: X.0S2V
            @Override // X.C0S2Y
            public final int getCurPosition() {
                int iLIZ = this.LIZ.p2.LIZIZ().LIZ() - this.LIZ.u2;
                if (iLIZ <= 0) {
                    return 0;
                }
                return iLIZ;
            }

            @Override // X.C0S2Y
            public final int getDuration() {
                boolean z;
                int iLIZ = C721060SAb.LIZ(C701690RXo.LJ().LIZ, this.LIZ.W0().getMusicPath());
                String str = this.LIZ.W0().musicId;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z || iLIZ == 0 || iLIZ < 5000) {
                    return 5000;
                }
                return Math.min(iLIZ, 30000);
            }
        };
        liveData.setValue(new C1114490f00(strLIZIZ, r0) { // from class: X.0S2X
            public final C0S2Y LJIJJ;

            @Override // X.C1114490f00, X.C0S1H
            public final int getCurPosition() {
                return this.LJIJJ.getCurPosition();
            }

            @Override // X.C1114490f00, X.C0S1H
            public final int getDuration() {
                return this.LJIJJ.getDuration();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strLIZIZ);
                Intrinsics.checkNotNullParameter(strLIZIZ, "workSpace");
                Intrinsics.checkNotNullParameter(r0, "config");
                this.LJIJJ = r0;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void XL0(VEVolumeChangeOp volumeChangeOp) {
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayer = this.p2;
        float f = volumeChangeOp.mVolume;
        lifecycleAwareMusicPlayer.LJI(f, f);
    }

    @Override // X.InterfaceC716300RwX
    public final void iK0(ShareMsgParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.P2.LJI(param);
    }

    @Override // X.InterfaceC716300RwX
    public final void sE(C721530SBw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.o3.setValue(model);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void CE0(C714510Rte musicStartChangeOp) {
        Intrinsics.checkNotNullParameter(musicStartChangeOp, "musicStartChangeOp");
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayer = this.p2;
        int i = musicStartChangeOp.LIZ;
        lifecycleAwareMusicPlayer.LJFF(i, musicStartChangeOp.LIZIZ + i, true, null);
        this.u2 = musicStartChangeOp.LIZ;
        if (W0().getEditMusicModel().getBgmClipRange() == null) {
            EditMusicModel editMusicModel = W0().getEditMusicModel();
            MusicClipData musicClipData = new MusicClipData(0.0d, 0.0d, 0.0d, 0.0d);
            musicClipData.setStart(this.u2);
            editMusicModel.setBgmClipRange(musicClipData);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final boolean fG0(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.a == null) {
            this.p2.LIZLLL();
            this.p2.e = false;
            this.u2 = 0;
        } else {
            int i = params.b;
            int i2 = params.c + i;
            this.p2.LJII();
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                MusicBuzModel musicBuzModelLIZIZ = C1DWL.LIZIZ(aVMusic);
                if (!TextUtils.isEmpty(musicBuzModelLIZIZ.getLocalPath())) {
                    String localPath = musicBuzModelLIZIZ.getLocalPath();
                    Boolean boolValueOf = null;
                    if (localPath != null) {
                        boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null));
                    }
                    Intrinsics.checkNotNull(boolValueOf);
                    if (!boolValueOf.booleanValue()) {
                        musicBuzModelLIZIZ.setMusicType(MusicBuzModel.MusicType.LOCAL);
                    }
                }
                this.p2.LJ(musicBuzModelLIZIZ, i, i2, true);
            }
            this.p2.LJI(W0().musicVolume, W0().musicVolume);
            this.u2 = i;
            if (W0().getEditMusicModel().getBgmClipRange() == null) {
                EditMusicModel editMusicModel = W0().getEditMusicModel();
                MusicClipData musicClipData = new MusicClipData(0.0d, 0.0d, 0.0d, 0.0d);
                musicClipData.setStart(this.u2);
                editMusicModel.setBgmClipRange(musicClipData);
                return true;
            }
        }
        return true;
    }

    @Override // X.InterfaceC716300RwX
    public final void Ci(boolean z, boolean z2) {
        this.G2.setValue(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextEditPreviewComponent(ObjectContainer diContainer, VEPreviewParams params) {
        super(diContainer, params, null, 12);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g2 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 1156));
        this.p2 = new LifecycleAwareMusicPlayer(getActivity(), diContainer, false);
        this.v2 = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(379));
        this.x2 = new MutableLiveData<>();
        this.y2 = new MutableLiveData<>();
        this.C2 = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.G2 = new MutableLiveData<>(TuplesKt.to(bool, bool));
        this.H2 = new MutableLiveData<>(bool);
        this.P2 = new C694510R5y<>();
        this.T2 = new MutableLiveData();
        this.V2 = new MutableLiveData();
        this.o3 = new MutableLiveData<>();
        this.C3 = new MutableLiveData<>();
        this.G3 = new MutableLiveData<>();
        this.H3 = new MutableLiveData<>();
        this.P3 = new MutableLiveData<>();
        new C692300Qyv(bool);
        this.V3 = new MutableLiveData<>();
        this.b4 = new MutableLiveData<>();
    }
}
