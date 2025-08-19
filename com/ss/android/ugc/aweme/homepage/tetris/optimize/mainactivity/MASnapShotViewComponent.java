package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1254950ieY;
import X.C1267060iy5;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.services.HomePageUIService;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MASnapShotViewComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(6);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(105, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChanged"));
        arrayList.add(new C0O4K(106, 0, State.ON_SAVE_INSTANCE_STATE, false, "onSaveInstanceState"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MASnapShotViewComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Intent intent;
        super.run(i, state, bundle, c039g, z);
        boolean z2 = false;
        if (i == 101) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("KEY_IS_INNER_START_MAIN_ACTIVITY", false)) {
                z2 = true;
            }
            C1254950ieY.LIZIZ = z2;
            SnapShotPlayer.LIZLLL = true;
            return;
        }
        if (i == 102) {
            C1267060iy5.LIZIZ("MASnapShotViewComponent prepareSnapShotSurface");
            this.a = false;
            try {
                if (SurfaceSnapShotAB.LIZ().getPlayStrategy() == 1 || SurfaceSnapShotService.INSTANCE.isV3Enable()) {
                    View viewFindViewById = getActivity().findViewById(R.id.content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, HomePageUIService.INSTANCE.getGlobalCommentContainerId());
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    SnapShotPlayer.LIZJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    return;
                }
                return;
            } catch (UninitializedPropertyAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.opt.mai5.mas4", "oc", "kotlin/UninitializedPropertyAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (i == 103) {
            SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.MAIN_ACTIVITY_DESTROY);
            return;
        }
        if (i == 104) {
            if (SurfaceSnapShotAB.LIZ().getEnableCollection()) {
                SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.MAIN_ACTIVITY_PAUSE);
                return;
            }
            return;
        }
        if (i == 105) {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                Activity mainActivity = ActivityStack.getMainActivity();
                if (!(mainActivity instanceof FragmentActivity) || (activity2 = (FragmentActivity) mainActivity) == null) {
                    return;
                }
            }
            if (!SurfaceSnapShotService.INSTANCE.isV3Enable() || !(activity2 instanceof IMainActivity) || activity2.getSupportFragmentManager().isDestroyed() || activity2.getSupportFragmentManager().isStateSaved() || activity2.getSupportFragmentManager().findFragmentByTag("tag_main_root_fragment") != null || this.a) {
                return;
            }
            HomePageUIService.INSTANCE.addRootFragment(activity2);
            return;
        }
        if (i == 106) {
            this.a = true;
        }
    }
}
