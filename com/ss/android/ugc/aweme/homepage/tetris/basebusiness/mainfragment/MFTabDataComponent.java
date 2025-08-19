package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C0O4K;
import X.C1BP3;
import X.C1BPH;
import X.C1BPI;
import X.C21293218El;
import X.C459680Htb;
import X.C806920VeJ;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MFTabDataComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final String a = "MFHomeDataComponent";
    public final C1BPI b = new ActivityStack.OnAppBackGroundListener() { // from class: X.1BPI
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            C806920VeJ.LIZIZ.LIZLLL(this.a.a, "onAppForeground");
            if (C1BP3.LIZIZ()) {
                C1BPH.LIZJ.LJIIIIZZ(new C21293218El("warm_launch", null, null, null, null, null, null, null, null, null, 8190));
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFTabDataComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
    }

    @Subscribe
    public final void onNetStateChanged(C459680Htb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1BP3.LIZIZ() && C1BP3.LIZIZ) {
            boolean zLIZ = NetworkStateManager.getInstance().LIZ();
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNetStateChanged: ");
            sb.append(zLIZ);
            c806920VeJ.LIZLLL(str, StringBuilderCache.release(sb));
            if (zLIZ && !ActivityStack.isAppBackGround()) {
                C1BPH.LIZJ.LJIIIIZZ(new C21293218El("net_resume", null, null, null, null, null, null, null, null, null, 8190));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            return;
        }
        if (i == 102) {
            C806920VeJ.LIZIZ.LIZLLL(this.a, "onViewCreated");
            EventBusWrapper.register(this);
            ActivityStack.addAppBackGroundListener(this.b);
        } else if (i == 103) {
            C806920VeJ.LIZIZ.LIZLLL(this.a, "onDestroyView");
            ActivityStack.removeAppBackGroundListener(this.b);
            EventBusWrapper.unregister(this);
        }
    }
}
