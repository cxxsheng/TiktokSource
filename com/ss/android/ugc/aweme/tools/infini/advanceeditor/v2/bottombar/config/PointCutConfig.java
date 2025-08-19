package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C0K3G;
import X.C1DRD;
import X.C2260271DSc;
import X.C722920SHf;
import X.C724500SNh;
import Y.ACListenerS544S0100000_17;
import Y.AObjectS287S0100000_17;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PointCutConfig extends AbsBottomBarItemConfig {
    public final ObjectContainer n;
    public final LifecycleOwner o;
    public final Lazy p;
    public boolean q;
    public NLEModel r;
    public final AObjectS287S0100000_17 s;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "卡点剪辑";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "卡点剪辑";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.POINT_CUT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        if (this.q) {
            return R.drawable.__res_0x7f0825c8;
        }
        return R.drawable.__res_0x7f0825c7;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        if (LJFF().o81() != 1) {
            return false;
        }
        if (EnableEditKitAudio.LIZ() && LJFF().f40().getMainTrack().LJJLIIJ().size() <= 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
        T value = LJFF().Sf1().getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.q = ((Boolean) value).booleanValue();
        LJFF().Sf1().observe(this.o, this.s);
        C722920SHf.LIZIZ(LJFF().f40(), "main_track_slot_delete_event").observe(this.o, new C0K3G(new ALambdaS901S0100000_17(this, 285)));
        C722920SHf.LIZIZ(LJFF().f40(), "main_track_slot_add_event").observe(this.o, new C0K3G(new ALambdaS901S0100000_17(this, 286)));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        if (this.q) {
            LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
            BottomBarMobHelper.LJFF(LIZLLL(), false);
            return;
        }
        BottomBarMobHelper.LJFF(LIZLLL(), true);
        InfiniMusicBeatModel musicBeatModel = LIZLLL().getEditorData().getAudioData().getMusicBeatModel();
        if (musicBeatModel != null) {
            musicBeatModel.setManualApplyBeats(true);
        }
        if (!Boolean.parseBoolean(LJFF().f40().getMainTrack().getExtra("track_extra_is_user_edit_video"))) {
            LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
            return;
        }
        FragmentActivity fragmentActivityLJ = LJ();
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = "确认卡点剪辑";
        c2260271DSc.LIZ = "卡点剪辑将覆盖当前剪辑，是否继续？";
        c1drd.LIZIZ("继续", new ACListenerS544S0100000_17(this, 18));
        c1drd.LIZ("取消", new ACListenerS544S0100000_17(this, 19));
        CreativeStyleDialogFactory.LIZ(fragmentActivityLJ, 1224, c1drd).show();
    }

    public PointCutConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = diContainer;
        this.o = lifecycleOwner;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(231));
        this.s = new AObjectS287S0100000_17(this, 60);
    }
}
