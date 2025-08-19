package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C039G;
import X.C0O4K;
import X.C1DZD;
import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC19307810Yv;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class PostRemoveStoryComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection g;
    public boolean e;
    public String f = "";

    static {
        ArrayList arrayList = new ArrayList(3);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostRemoveStoryComponent";
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 58) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                this.e = true;
                String aid = ((Aweme) obj).getAid();
                Intrinsics.checkNotNull(aid);
                this.f = aid;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZD c1dzdPy;
        if (i == 101) {
            EventBus.getDefault().register(this);
            return;
        }
        if (i == 102) {
            EventBus.getDefault().unregister(this);
            return;
        }
        if (i == 103 && this.e && !TextUtils.isEmpty(this.f)) {
            Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(this.f);
            InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
            if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
                AbsPostAwemeModel absPostAwemeModelOT = c1dzdPy.oT();
                String userId = c1dzdPy.getUserId();
                if (absPostAwemeModelOT != null) {
                    absPostAwemeModelOT.LJIILL(awemeLJIIJJI, userId);
                    absPostAwemeModelOT.LJIJJ(awemeLJIIJJI, null, "");
                    this.f = "";
                    this.e = false;
                }
            }
        }
    }
}
