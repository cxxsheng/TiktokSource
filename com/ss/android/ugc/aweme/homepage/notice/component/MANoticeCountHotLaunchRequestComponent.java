package com.ss.android.ugc.aweme.homepage.notice.component;

import X.C039G;
import X.C0O4K;
import Y.AConsumerS89S0100000_1;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes12.dex */
public final class MANoticeCountHotLaunchRequestComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public Disposable a;
    public boolean b;

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MANoticeCountHotLaunchRequestComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (!this.b) {
                this.b = true;
                SystemClock.elapsedRealtime();
                this.a = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(Schedulers.io()).subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(300), 13));
                return;
            }
            return;
        }
        if (i == 102) {
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            this.a = null;
        }
    }
}
