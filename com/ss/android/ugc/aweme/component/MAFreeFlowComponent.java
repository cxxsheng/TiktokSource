package com.ss.android.ugc.aweme.component;

import X.C039G;
import X.C0O4K;
import X.C1297560jlH;
import X.C455710HnC;
import X.C819630Vyo;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IFreeFlowMemberService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class MAFreeFlowComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public int a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFreeFlowComponent";
    }

    @Subscribe(sticky = true)
    public final void makeToastOnMobileDataReceived(C819630Vyo event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("makeToastOnMobileDataReceived() called with: event = [");
        sb.append(event);
        sb.append("], isFreeFlowCard = [");
        event.getClass();
        sb.append(true);
        sb.append(']');
        CrashlyticsWrapper.log(4, "MAFreeFlowComponent", StringBuilderCache.release(sb));
        if (C455710HnC.LIZIZ(getActivity()) && !FreeFlowMemberServiceImpl.LJIJI().LIZLLL()) {
            FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(AppMonitor.INSTANCE.getCurrentActivity(), false);
        }
    }

    @Subscribe
    public final void onNetworkChanged(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkChanged() called with: event = [");
        sb.append(event);
        sb.append("], networkType = [");
        sb.append(event.LIZ);
        sb.append(']');
        CrashlyticsWrapper.log(4, "MAFreeFlowComponent", StringBuilderCache.release(sb));
        IFreeFlowMemberService iFreeFlowMemberServiceLJIJI = FreeFlowMemberServiceImpl.LJIJI();
        if (iFreeFlowMemberServiceLJIJI.LJ(event.LIZ, this.a, iFreeFlowMemberServiceLJIJI.LJIILJJIL())) {
            FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(AppMonitor.INSTANCE.getCurrentActivity(), true);
        }
        this.a = event.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBus.getDefault().register(this);
        } else if (i == 102) {
            EventBus.getDefault().unregister(this);
        }
    }
}
