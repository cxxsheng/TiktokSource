package com.ss.android.ugc.aweme.choosemusic;

import X.C0GX3;
import X.C1508805oh;
import X.C1745370vPY;
import X.C2252151Cyg;
import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.choosemusic.scene.ChooseMusicScene;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.service.ChooseMusicService;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS357S0300000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChooseMusicServiceImpl implements ChooseMusicService {
    public static volatile ChooseMusicServiceImpl LIZ;

    public static ChooseMusicServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (ChooseMusicServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ChooseMusicServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.ChooseMusicService
    public final MusicTrimPanelView LIZ(RecordMusicPanelScene rootScene) {
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        if (rootScene instanceof Scene) {
            return new MusicTrimPanelView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.service.ChooseMusicService
    public final void LIZIZ(Activity activity, ChooseMusicLyricRequest request, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(request, "request");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().start("tool_performance_open_choose_music_panel", "start_choose_music_lyric");
        if (activity != null) {
            new C1508805oh((FragmentActivity) activity).LIZ(new ALambdaS520S0200000_48(this, request, 7), new C2252151Cyg(new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 47), new ALambdaS879S0100000_48(function0, (Function0<Unit>) 49)));
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.ChooseMusicService
    public final void LIZJ(Activity activity, ChooseMusicRequest request, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(request, "request");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().start("tool_performance_open_choose_music_panel", "start_choose_music");
        if (activity != null) {
            new C1508805oh((FragmentActivity) activity).LIZ(new ALambdaS520S0200000_48(this, request, 6), new C2252151Cyg(new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 46), new ALambdaS879S0100000_48(function0, (Function0<Unit>) 48)));
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.ChooseMusicService
    public final void LIZLLL(FragmentActivity activity, FrameLayout rootView, Object navigationScene, C0GX3 c0gx3, Fragment fragment, ChooseMusicRequest requestBean, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(navigationScene, "navigationScene");
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().start("tool_performance_open_choose_music_panel", "start_choose_music");
        Bundle bundle = new Bundle();
        bundle.putSerializable(ChooseMusicRequest.class.getName(), requestBean);
        Lazy<Integer> lazy = ChooseMusicScene.k;
        ChooseMusicScene.Companion.LIZ(activity, rootView, navigationScene, c0gx3, fragment, bundle, new ALambdaS357S0300000_48(this, (ChooseMusicServiceImpl) function1, (Function1<? super ChooseMusicDResult, Unit>) function0, (Function0<Unit>) 1));
    }
}
