package com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt;

import X.C039G;
import X.C0O4K;
import X.ComponentCallbacks2C793270UxO;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class TaskPageMemoryOptComponent extends BaseComponent<ViewModel> implements CountDownTimer.CountDownTimerListener {
    public static final /* synthetic */ Collection i;
    public CountDownTimer a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(644));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(BalanceExecutionNormalLow.ID));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 491));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(643));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(645));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(646));
    public Disposable h;

    static {
        ArrayList arrayList = new ArrayList(2);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "TaskPageMemoryOptComponent";
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        LLFZ(1);
    }

    public final void LLFZ(int i2) {
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.c.getValue(), null, null, new TaskPageMemoryOptComponent$tryRemoveMoneyGrowthFragment$1(this, i2, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i2, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i2, state, bundle, c039g, z);
        if (i2 == 101) {
            if (((Boolean) this.f.getValue()).booleanValue()) {
                AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks((ComponentCallbacks2C793270UxO) this.d.getValue());
            }
            if (((Boolean) this.g.getValue()).booleanValue()) {
                this.h = ((IGoldBoosterService) this.b.getValue()).luckyCatVisibleChange().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 481), 148));
                return;
            }
            return;
        }
        if (i2 == 102) {
            if (((Boolean) this.f.getValue()).booleanValue()) {
                AppContextManager.INSTANCE.getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C793270UxO) this.d.getValue());
            }
            if (((Boolean) this.g.getValue()).booleanValue()) {
                Disposable disposable = this.h;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.h = null;
                CountDownTimer countDownTimer = this.a;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                this.a = null;
            }
        }
    }
}
