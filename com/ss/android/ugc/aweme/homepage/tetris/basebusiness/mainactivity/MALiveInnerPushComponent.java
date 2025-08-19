package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C788130Up6;
import X.C871930Y2i;
import X.InterfaceC848203Cz;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.notice.api.LiveInnerPushManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class MALiveInnerPushComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MALiveInnerPushComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNextVideo(C871930Y2i videoPlayerStatus) {
        Intrinsics.checkNotNullParameter(videoPlayerStatus, "videoPlayerStatus");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        Boolean boolValueOf = null;
        if (videoPlayerStatus.LIZJ == 10) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC848203Cz interfaceC848203Cz = (InterfaceC848203Cz) C788130Up6.LJFF(InterfaceC848203Cz.class, activity);
            if (interfaceC848203Cz != null) {
                boolValueOf = Boolean.valueOf(interfaceC848203Cz.W61());
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                IMProxy.get().getInnerPushService().LJIIJ();
                LiveInnerPushManager.LIZ.getClass();
                LiveInnerPushManager.LIZ().setCanShowLiveInnerPush(false);
                iIMServiceCreateIIMServicebyMonsterPlugin.getInnerPushService().LJJIIJZLJL(true);
                return;
            }
            LiveInnerPushManager.LIZ.getClass();
            LiveInnerPushManager.LIZ().setCanShowLiveInnerPush(true);
            iIMServiceCreateIIMServicebyMonsterPlugin.getInnerPushService().LJJIIJZLJL(false);
            return;
        }
        C788130Up6 c788130Up62 = C788130Up6.LIZ;
        FragmentActivity activity2 = getActivity();
        c788130Up62.getClass();
        InterfaceC848203Cz interfaceC848203Cz2 = (InterfaceC848203Cz) C788130Up6.LJFF(InterfaceC848203Cz.class, activity2);
        if (interfaceC848203Cz2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC848203Cz2.W61());
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue()) {
            LiveInnerPushManager.LIZ.getClass();
            LiveInnerPushManager.LIZ().setCanShowLiveInnerPush(true);
            iIMServiceCreateIIMServicebyMonsterPlugin.getInnerPushService().LJJIIJZLJL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(this, 282);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZ("live_inner_push_component", aLambdaS832S0100000_1);
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
