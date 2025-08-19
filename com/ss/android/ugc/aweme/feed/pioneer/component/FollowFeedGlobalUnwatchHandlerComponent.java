package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C140P;
import X.C140W;
import X.C19470910zo;
import X.C20219013xB;
import X.C556160Lkp;
import X.C566360M3b;
import X.InterfaceC20137713k4;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedGlobalUnwatchHandlerComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedGlobalUnwatchHandlerComponent extends AbsFollowPageComponent implements C140W<String>, Observer<FollowStatus> {
    public static final /* synthetic */ Collection e;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 110));

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedGlobalUnwatchHandlerComponent";
    }

    @Override // X.C140W
    public final void LJJIII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String userId;
        C140P c140p;
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        FollowFeedDataContextImpl dataContext;
        FollowStatus t2 = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2.getFollowStatus() == 0 && (userId = t2.getUserId()) != null && (c140p = (C140P) this.d.getValue()) != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (dataContext = interfaceC20137713k4GZ0.getDataContext()) != null) {
            dataContext.LIZIZ(userId);
        }
    }

    @Override // X.C140W
    public final void LJJIL(String str, Collection<C19470910zo<String>> collection) {
        C566360M3b.LIZ(str, collection);
    }

    @Override // X.C140W
    public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str) {
        C566360M3b.LIZIZ(watchedScene, str);
    }

    @Override // X.C140W
    public final void LJJLIIIJLJLI(String str, Collection<C19470910zo<String>> collection) {
        C566360M3b.LIZJ(str, collection);
    }

    @Override // X.C140W
    public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, final C19470910zo<String> item) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(item, "item");
        if (scene == IUnwatchStateMachine.WatchedScene.HomePageFollow) {
            return;
        }
        C20219013xB.LIZ("on_other_pages_shown", scene.getTag(), item.LIZ, null, null);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.13k3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC20137713k4 interfaceC20137713k4GZ0;
                C20206113v6 c20206113v6LIZJ;
                C20234613zh c20234613zhLIZIZ;
                String aid;
                InterfaceC20137713k4 interfaceC20137713k4GZ02;
                FollowFeedDataContextImpl dataContext;
                C140P c140p;
                InterfaceC20137713k4 interfaceC20137713k4GZ03;
                FollowFeedDataContextImpl dataContext2;
                if (C20137313k0.LIZIZ) {
                    if (C20137313k0.LIZ == 2 && (c140p = (C140P) this.a.d.getValue()) != null && (interfaceC20137713k4GZ03 = c140p.gZ0()) != null && (dataContext2 = interfaceC20137713k4GZ03.getDataContext()) != null) {
                        dataContext2.LJIIJ(item.LIZ);
                    }
                    C140P c140p2 = (C140P) this.a.d.getValue();
                    if (c140p2 != null && (interfaceC20137713k4GZ0 = c140p2.gZ0()) != null && (c20206113v6LIZJ = interfaceC20137713k4GZ0.LIZJ()) != null && (c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ()) != null) {
                        C19470910zo<String> c19470910zo = item;
                        FollowFeedGlobalUnwatchHandlerComponent followFeedGlobalUnwatchHandlerComponent = this.a;
                        Aweme currentAweme = c20234613zhLIZIZ.getCurrentAweme();
                        if (currentAweme != null) {
                            aid = currentAweme.getAid();
                        } else {
                            aid = null;
                        }
                        int curIndex = c20234613zhLIZIZ.getCurIndex();
                        if (StringUtilsKt.isNonNullOrEmpty(aid) && curIndex >= 0) {
                            C2127808Fd c2127808Fd = new C2127808Fd();
                            c2127808Fd.LIZ.LIZ = 1;
                            c2127808Fd.LIZIZ(c19470910zo.LIZ);
                            DeleteParams deleteParams = c2127808Fd.LIZ;
                            deleteParams.LIZJ = curIndex;
                            deleteParams.LIZLLL = aid;
                            deleteParams.LIZIZ = 4;
                            DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
                            C140P c140p3 = (C140P) followFeedGlobalUnwatchHandlerComponent.d.getValue();
                            if (c140p3 != null && (interfaceC20137713k4GZ02 = c140p3.gZ0()) != null && (dataContext = interfaceC20137713k4GZ02.getDataContext()) != null) {
                                Intrinsics.checkNotNull(deleteParamsLIZ);
                                dataContext.LIZ(deleteParamsLIZ);
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        LifecycleOwner viewLifecycleOwner;
        if (i == 101) {
            Fragment fragment = this.b;
            if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
                FollowFeedGlobalUnwatchStateMachine.b.LIZ(viewLifecycleOwner, this);
            }
            C556160Lkp.LIZ.LJJIII(this);
            return;
        }
        if (i == 102) {
            C556160Lkp.LIZ.LIZIZ(this);
        }
    }
}
