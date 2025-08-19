package com.ss.android.ugc.aweme.profile.tab2.post_tab;

import X.AbstractC19287710Rc;
import X.AbstractC2262411Da8;
import X.C039G;
import X.C0O4K;
import X.C10HR;
import X.C19895612m7;
import X.C1DZD;
import X.C2261961DYp;
import X.C2262361Da3;
import X.InterfaceC19307810Yv;
import X.InterfaceC2262521DaJ;
import X.InterfaceC2262771Dai;
import X.InterfaceC2263481Dbr;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.ProfileLabelRecorder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class PostTabComponent extends AbsTabComponent implements InterfaceC19307810Yv {
    public static final /* synthetic */ Collection f;
    public C2262361Da3 e;

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabComponent";
    }

    @Override // X.InterfaceC19307810Yv
    public final void vf() {
        InterfaceC2263481Dbr interfaceC2263481Dbr = (InterfaceC2263481Dbr) LIZJ(InterfaceC2263481Dbr.class);
        if (interfaceC2263481Dbr != null) {
            interfaceC2263481Dbr.vf();
        }
    }

    public final boolean LJIIIZ() {
        AbstractC19287710Rc abstractC19287710Rc;
        Fragment fragment = this.b;
        if (fragment instanceof PostTabFragment2) {
            abstractC19287710Rc = (AbstractC19287710Rc) fragment;
        } else {
            abstractC19287710Rc = null;
        }
        if (abstractC19287710Rc == null || !abstractC19287710Rc.g) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19307810Yv
    public final void LLLLLZL() {
        PostTabFragment2 postTabFragment2;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        Fragment fragment = this.b;
        if ((fragment instanceof PostTabFragment2) && (postTabFragment2 = (PostTabFragment2) fragment) != null && (interfaceC2262521DaJLJ = postTabFragment2.KV().LJ()) != null) {
            interfaceC2262521DaJLJ.LLLLLZL();
        }
    }

    @Override // X.InterfaceC19307810Yv
    public final C1DZD py() {
        PostTabFragment2 postTabFragment2;
        if (this.e == null) {
            Fragment fragment = this.b;
            if ((fragment instanceof PostTabFragment2) && (postTabFragment2 = (PostTabFragment2) fragment) != null) {
                this.e = new C2262361Da3(postTabFragment2);
            }
        }
        return this.e;
    }

    @Override // X.InterfaceC19307810Yv
    public final Boolean tryRefreshList() {
        AbstractC2262411Da8 abstractC2262411Da8;
        Fragment fragment = this.b;
        if (!(fragment instanceof PostTabFragment2) || (abstractC2262411Da8 = (AbstractC2262411Da8) fragment) == null) {
            return null;
        }
        return Boolean.valueOf(abstractC2262411Da8.tryRefreshList());
    }

    @Override // X.InterfaceC19307810Yv
    public final void zh() {
        PostTabFragment2 postTabFragment2;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        Fragment fragment = this.b;
        if ((fragment instanceof PostTabFragment2) && (postTabFragment2 = (PostTabFragment2) fragment) != null && (interfaceC2262521DaJLJ = postTabFragment2.KV().LJ()) != null) {
            interfaceC2262521DaJLJ.zh();
        }
    }

    @Override // X.InterfaceC19307810Yv
    public final Fragment VW0(Fragment fragment) {
        PostTabFragment2 postTabFragment2;
        Fragment fragment2 = this.b;
        if (!(fragment2 instanceof PostTabFragment2) || (postTabFragment2 = (PostTabFragment2) fragment2) == null) {
            return null;
        }
        return postTabFragment2.VW0(fragment);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void notifyItemRefresh(C19895612m7 event) {
        C2261961DYp c2261961DYpR5;
        PostAwemeAdapter awemeAdapter;
        List<T> list;
        String uid;
        ProfileLabelRecorder.DISMISS_REASON dismiss_reason;
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIIIZ()) {
            InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) LIZJ(InterfaceC2262521DaJ.class);
            if (interfaceC2262521DaJ != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJ.a60()) != null) {
                c2261961DYpR5 = interfaceC2262771DaiA60.R5();
            } else {
                c2261961DYpR5 = null;
            }
            if (c2261961DYpR5 != null) {
                User user = C10HR.LIZ;
                if (user == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                String awemeId = event.LIZ;
                boolean z = event.LIZIZ;
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                if (z) {
                    dismiss_reason = ProfileLabelRecorder.DISMISS_REASON.ONLY_REPORT_BIZ;
                } else {
                    dismiss_reason = ProfileLabelRecorder.DISMISS_REASON.MANUAL;
                }
                ProfileLabelRecorder.LIZ(uid, awemeId, dismiss_reason);
            }
            String awemeId2 = event.LIZ;
            Intrinsics.checkNotNullParameter(awemeId2, "awemeId");
            C1DZD c1dzdPy = py();
            if (c1dzdPy != null && (awemeAdapter = ((C2262361Da3) c1dzdPy).getAwemeAdapter()) != null && (list = awemeAdapter.mItems) != 0) {
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        if (Intrinsics.areEqual(((Aweme) list.get(i)).getAid(), awemeId2)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemChanged, awemeId=[");
                sb.append(awemeId2);
                sb.append("] , pos=[");
                sb.append(i);
                sb.append(']');
                PandaLog.LIZLLL("PostTabComponent", StringBuilderCache.release(sb));
                int iLLLZL = awemeAdapter.LLLZL();
                if (iLLLZL >= 0 && i >= 0) {
                    awemeAdapter.notifyItemChanged(iLLLZL + i);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyItemRefresh, awemeId=[");
            sb2.append(event.LIZ);
            sb2.append(']');
            PandaLog.LIZLLL("PostTabComponent", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC19307810Yv
    public final PostAwemeModel MB(String str, String str2) {
        PostTabFragment2 postTabFragment2;
        Fragment fragment = this.b;
        if (!(fragment instanceof PostTabFragment2) || (postTabFragment2 = (PostTabFragment2) fragment) == null) {
            return null;
        }
        return postTabFragment2.MB(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        if (i == 101) {
            if (LJIIIZ()) {
                EventBus.getDefault().register(this);
            }
        } else if (i == 102 && LJIIIZ()) {
            EventBus.getDefault().unregister(this);
        }
    }
}
