package com.ss.android.ugc.aweme.component;

import X.C039G;
import X.C0O4K;
import X.C1302560jtL;
import X.C455710HnC;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class MFFreeFlowComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(102, 0, State.ON_SET_USER_VISIBLE_HINT, false, "setUserVisibleHint"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFFreeFlowComponent";
    }

    @Subscribe
    public final void setShouldShowFreeFlowToastHere(C1302560jtL event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        this.a = true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (!FreeFlowMemberServiceImpl.LJIJI().LIZLLL() && this.a) {
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                if (C455710HnC.LIZIZ(application)) {
                    synchronized (FreeMemberManager.a) {
                        z2 = FreeMemberManager.b;
                    }
                    if (z2) {
                        FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(getActivity(), false);
                        this.a = false;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102 && bundle != null && bundle.getBoolean("isVisibleToUser") && this.a && !FreeFlowMemberServiceImpl.LJIJI().LIZLLL()) {
            Application application2 = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
            if (C455710HnC.LIZIZ(application2) && FreeMemberManager.a.LJ()) {
                FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(getActivity(), false);
                this.a = false;
            }
        }
    }
}
