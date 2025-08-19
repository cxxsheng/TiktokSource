package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C039G;
import X.C039T;
import X.C039U;
import X.C0O4K;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class MPFTaskPageGuideComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(545));

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTaskPageGuideComponent";
    }

    @Subscribe
    public final void onTopRightLuckyBagGuideEvent(C039U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMoneyLiteTabLuckyGuideEvent is called, event.isShouldShow = ");
        event.getClass();
        sb.append(false);
        ALog.d("MPFTaskPageGuideComponent", StringBuilderCache.release(sb));
        HomePageDLiteTabServiceDummy.LIZ().invokeOnTaskDismiss();
        ALog.d("MPFTaskPageGuideComponent", "MoneyLiteTabLuckyGuideEvent is failed.");
    }

    @Subscribe
    public final void onLuckyBagGuideEvent(C039T event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMoneyLiteTabLuckyGuideEvent is called, event.isShouldShow = ");
        sb.append(event.LIZ);
        ALog.d("MPFTaskPageGuideComponent", StringBuilderCache.release(sb));
        if (event.LIZ) {
            ALog.d("MPFTaskPageGuideComponent", "MoneyLiteTabLuckyGuideEvent is success.");
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_i_res_0x7f0a7e99);
                return;
            }
            return;
        }
        HomePageDLiteTabServiceDummy.LIZ().invokeOnTaskDismiss();
        ALog.d("MPFTaskPageGuideComponent", "MoneyLiteTabLuckyGuideEvent is failed.");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ALog.d("MPFTaskPageGuideComponent", "onViewCreated");
            EventBusWrapper.register(this);
        } else if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
