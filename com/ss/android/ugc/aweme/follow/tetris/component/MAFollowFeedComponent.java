package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C039G;
import X.C0O4K;
import X.C2397141Ilx;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.util.ChangeBanMusicMsgReceiver;
import com.ss.android.ugc.aweme.feed.util.LivePublishMsgReceiver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes44.dex */
public final class MAFollowFeedComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection f;
    public LivePublishMsgReceiver a;
    public ChangeBanMusicMsgReceiver b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 260));
    public String d = "";
    public String e = "";

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFollowFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 149);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZ("follow_feed_component", aLambdaS879S0100000_48);
            return;
        }
        if (i == 102) {
            try {
                C2397141Ilx.LIZIZ.LIZLLL();
                EventBus.getDefault().unregister(this.a);
                LivePublishMsgReceiver livePublishMsgReceiver = this.a;
                Intrinsics.checkNotNull(livePublishMsgReceiver);
                livePublishMsgReceiver.LIZ = null;
                this.a = null;
                EventBus.getDefault().unregister(this.b);
                ChangeBanMusicMsgReceiver changeBanMusicMsgReceiver = this.b;
                Intrinsics.checkNotNull(changeBanMusicMsgReceiver);
                changeBanMusicMsgReceiver.LIZ = null;
                this.b = null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.tet.com3.maf", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
    }
}
