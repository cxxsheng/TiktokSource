package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1221690hmu;
import X.C1233910i6c;
import X.C20057313Tc;
import X.C20091713ce;
import X.C20118513gy;
import X.C773760UGt;
import X.C813980Vph;
import X.InterfaceC791210Uu4;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.NewRenderCallBackExp;
import com.ss.android.ugc.aweme.experiment.BootUploadConfig;
import com.ss.android.ugc.aweme.experiment.LowDeviceBootOptPlayConfigV1;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.requesttask.background.PreCreatePlayerTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class MAPlayerComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public volatile boolean a = true;
    public final C1233910i6c b = new InterfaceC791210Uu4() { // from class: X.0i6c
        @Override // X.InterfaceC791210Uu4
        public final void accept(Object obj) {
            if (this.a.a) {
                this.a.a = false;
                ((InterfaceC1232500i4L) C818850VxY.LIZ.LJI.getValue()).onEvent("play_first_frame");
                BizDegradeStrategy.LJI();
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCrete"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPlayerComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C20118513gy.LIZJ();
            C1221690hmu.LIZ.getClass();
            return;
        }
        if (i == 102) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 166);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZIZ(aLambdaS871S0100000_40);
            DefaultHomepageCommonFlavorService.LJIILIIL().LJII();
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.add((LegoTask) new PreCreatePlayerTask());
            taskTransaction.commit();
            VideoPlayManager.LIZ.getClass();
            VideoPlayManager.LIZJ();
            C773760UGt.LIZ = true;
            if (NewRenderCallBackExp.LIZ()) {
                C20091713ce.LJIJI.LIZJ.LIZIZ(this.b);
            }
            C20091713ce.LJIJI.LIZJ.LIZIZ(new InterfaceC791210Uu4<C20057313Tc>() { // from class: X.13N8
                @Override // X.InterfaceC791210Uu4
                public final void accept(C20057313Tc c20057313Tc) {
                    C20057313Tc c20057313Tc2 = c20057313Tc;
                    if ((((Number) LowDeviceBootOptPlayConfigV1.LIZ.getValue()).intValue() & 2) == 2 && ((((Number) BootUploadConfig.LIZ.getValue()).intValue() & 1) == 1 || (c20057313Tc2 != null && c20057313Tc2.LJFF))) {
                        C997103oM.LIZ.LJI("feed_total", true);
                    }
                    C997103oM.LIZ.LJI("play_feed_total", false);
                    C20091713ce.LJIJI.LIZJ.LIZIZ.remove(this);
                }
            });
            return;
        }
        if (i == 103) {
            LocalVideoPlayerManager.LIZLLL().LJI();
            return;
        }
        if (i == 104) {
            IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class);
            if (iMusicService != null) {
                iMusicService.LJIILJJIL();
            }
            if (!ABManager.getInstance().getBooleanValue(true, "player_release_optimize_enable", 31744, true) || AppMonitor.INSTANCE.isAppBackground()) {
                VideoPlayManager.LIZ.getClass();
                VideoPlayManager.LIZLLL();
            }
            if (NewRenderCallBackExp.LIZ()) {
                C813980Vph<C20057313Tc> c813980Vph = C20091713ce.LJIJI.LIZJ;
                C1233910i6c c1233910i6c = this.b;
                if (c1233910i6c != null) {
                    c813980Vph.LIZIZ.remove(c1233910i6c);
                } else {
                    c813980Vph.getClass();
                }
            }
        }
    }
}
