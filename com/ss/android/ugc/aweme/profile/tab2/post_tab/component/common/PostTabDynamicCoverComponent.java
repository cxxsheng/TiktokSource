package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C039G;
import X.C0O4K;
import X.C10T4;
import X.C1332540kfh;
import X.C19275810Mn;
import X.C19451010wb;
import X.C1DZD;
import X.C1DZF;
import X.C21629519e6;
import X.C2262241DZr;
import X.InterfaceC19307810Yv;
import X.InterfaceC2248511Cso;
import Y.AContinuationS0S0220000_48;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.android.ugc.aweme.setting.ProfileFixCoverFlashOptExperiment;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class PostTabDynamicCoverComponent extends AbsTabComponent implements InterfaceC2248511Cso {
    public static final /* synthetic */ Collection g;
    public final Set<String> e = new LinkedHashSet();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));

    static {
        ArrayList arrayList = new ArrayList(8);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(106, 0, TabPageState.PAGE_CHANGED, false, "onPageChanged"));
        arrayList.add(new C0O4K(107, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(108, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabDynamicCoverComponent";
    }

    public final void LJIIJ() {
        C1DZD c1dzdPy;
        C1332540kfh c1332540kfhLJJJJ;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && (c1332540kfhLJJJJ = c1dzdPy.LJJJJ()) != null) {
            c1332540kfhLJJJJ.LIZIZ();
        }
    }

    @Subscribe
    public final void onDynamicEvent(C10T4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0) {
            S11(true, false);
        } else {
            LJIIJ();
        }
    }

    @Subscribe
    public final void onUpdatePostTabEvent(C19451010wb event) {
        C1DZD c1dzdPy;
        PostAwemeAdapter awemeAdapter;
        Collection<Aweme> collection;
        Video video;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3) {
            InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
            if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && (awemeAdapter = c1dzdPy.getAwemeAdapter()) != null && (collection = awemeAdapter.mItems) != null) {
                for (Aweme aweme : collection) {
                    if (C21629519e6.LJJJJLL(aweme) && (video = aweme.getVideo()) != null) {
                        video.setUseStaticCover(!event.LIZIZ);
                    }
                }
            }
            if (event.LIZIZ) {
                ((C1DZF) this.f.getValue()).clearData();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b A[PHI: r1 r2 r3
      0x012b: PHI (r1v5 boolean) = (r1v2 boolean), (r1v6 boolean) binds: [B:88:0x0174, B:69:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r2v5 X.1DZD) = (r2v2 X.1DZD), (r2v6 X.1DZD) binds: [B:88:0x0174, B:69:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r3v3 boolean) = (r3v1 boolean), (r3v4 boolean) binds: [B:88:0x0174, B:69:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0173 A[PHI: r2 r3
      0x0173: PHI (r2v2 X.1DZD) = (r2v1 X.1DZD), (r2v7 X.1DZD) binds: [B:85:0x0170, B:66:0x011f] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r3v1 boolean) = (r3v0 boolean), (r3v5 boolean) binds: [B:85:0x0170, B:66:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC869940Xxl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final androidx.recyclerview.widget.RecyclerView.ViewHolder r18) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabDynamicCoverComponent.LJFF(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2248511Cso
    public final void S11(boolean z, boolean z2) {
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        T tLJJJJ = 0;
        if (interfaceC19307810Yv != null) {
            c1dzdPy = interfaceC19307810Yv.py();
        } else {
            c1dzdPy = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (c1dzdPy != null) {
            tLJJJJ = c1dzdPy.LJJJJ();
        }
        objectRef.element = tLJJJJ;
        Task.delay(100L).continueWith(new AContinuationS0S0220000_48(this, objectRef, z, z2, 2), Task.UI_THREAD_EXECUTOR);
    }

    public static void LJIIIZ(Aweme aweme, ShowVideoMetricsEvent showVideoMetricsEvent) {
        String strLJ;
        String str;
        VideoControl videoControl;
        AwemeStatus status;
        AwemeStatus.ReviewResult reviewResult;
        String string;
        AwemeStatus status2;
        AwemeStatus.ReviewResult reviewResult2;
        AwemeStatus.ReviewResult.ExtraEntity extraEntity;
        String str2 = "";
        if (aweme == null || (status2 = aweme.getStatus()) == null || (reviewResult2 = status2.getReviewResult()) == null || (extraEntity = reviewResult2.getExtraEntity()) == null || (strLJ = extraEntity.LJ()) == null) {
            strLJ = "";
        }
        showVideoMetricsEvent.LIZLLL("reason_brief", strLJ);
        if (aweme != null && (status = aweme.getStatus()) != null && (reviewResult = status.getReviewResult()) != null && (string = Integer.valueOf(reviewResult.getReviewStatus()).toString()) != null) {
            str2 = string;
        }
        showVideoMetricsEvent.LIZLLL("review_status", str2);
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        showVideoMetricsEvent.LIZLLL("is_scheduled", str);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        Fragment fragment;
        Context context;
        if (i == 101) {
            EventBus.getDefault().register(this);
            return;
        }
        boolean zLIZ = true;
        if (i == 102) {
            Fragment fragment2 = this.b;
            if (fragment2 != null && fragment2.getUserVisibleHint()) {
                S11(false, true);
                return;
            }
            return;
        }
        if (i == 103) {
            Fragment fragment3 = this.b;
            if (fragment3 != null && fragment3.getUserVisibleHint()) {
                LJIIJ();
                return;
            }
            return;
        }
        if (i == 104) {
            Fragment fragment4 = this.b;
            if (fragment4 != null && fragment4.getUserVisibleHint()) {
                LJIIJ();
                return;
            }
            return;
        }
        if (i == 105) {
            EventBus.getDefault().unregister(this);
            this.e.clear();
            ((C1DZF) this.f.getValue()).clearData();
            return;
        }
        Context context2 = null;
        if (i == 106) {
            Fragment fragment5 = this.b;
            if (fragment5 != null && fragment5.getUserVisibleHint()) {
                Fragment fragment6 = this.b;
                if (fragment6 != null) {
                    context2 = fragment6.getContext();
                }
                if (DynamicCoverSettings.shouldUseDynamicCover(context2) && NetworkStateManager.getInstance().LIZ()) {
                    S11(false, false);
                    return;
                }
            }
            LJIIJ();
            return;
        }
        if (i == 107) {
            if ((c039g instanceof C19275810Mn) && c039g != null) {
                if (Intrinsics.areEqual(((C19275810Mn) c039g).LIZ, Boolean.TRUE)) {
                    if (ProfileFixCoverFlashOptExperiment.isOptOpened && (fragment = this.b) != null && (context = fragment.getContext()) != null) {
                        zLIZ = C2262241DZr.LIZ(context);
                    }
                    S11(zLIZ, false);
                    return;
                }
                LJIIJ();
                return;
            }
            return;
        }
        if (i == 108) {
            this.e.clear();
            ((C1DZF) this.f.getValue()).clearData();
        }
    }
}
