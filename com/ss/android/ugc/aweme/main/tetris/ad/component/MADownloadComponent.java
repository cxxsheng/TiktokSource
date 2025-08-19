package com.ss.android.ugc.aweme.main.tetris.ad.component;

import X.C039G;
import X.C0O4K;
import X.C0UEC;
import android.os.Bundle;
import bolts.Task;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class MADownloadComponent extends BaseComponent<C0UEC> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestory"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MADownloadComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            AFLambdaS297S0000000_1 aFLambdaS297S0000000_1 = AFLambdaS297S0000000_1.get$arr$(690);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZ("download_component", aFLambdaS297S0000000_1);
            return;
        }
        if (i == 102) {
            Task.call(new Callable() { // from class: X.11ay
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AppDownloadServiceDelegate.LJIIL().LJIIJ().getAdDownloadCompletedEventHandler().checkEventStatus(2);
                    return null;
                }
            }, ThreadPoolHelper.getSerialExecutor());
        }
    }
}
