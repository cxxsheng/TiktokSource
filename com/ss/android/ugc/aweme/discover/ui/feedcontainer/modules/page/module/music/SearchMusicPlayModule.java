package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.music;

import X.AbstractC786980UnF;
import X.C0Z4H;
import X.C0ZHL;
import X.C0ZHW;
import X.C897090Z1c;
import X.C897110Z1e;
import X.C898510Z6o;
import X.InterfaceC2194661Ao9;
import Y.AObjectS141S0100000_1;
import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchMusicPlayModule extends BaseModule {
    public MusicPlayHelper d;
    public C897110Z1e e;
    public SearchStateViewModel f;
    public C0Z4H<C898510Z6o> g;
    public C0ZHW h;
    public CachalotFeedViewModule i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 692));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 693));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        MusicPlayHelper musicPlayHelper = this.d;
        if (musicPlayHelper != null) {
            musicPlayHelper.sl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        MusicPlayHelper musicPlayHelper = this.d;
        if (musicPlayHelper != null) {
            musicPlayHelper.g.LJIJI = Boolean.FALSE;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        MusicPlayHelper musicPlayHelper = this.d;
        if (musicPlayHelper != null) {
            musicPlayHelper.ml1();
        }
        MusicPlayHelper musicPlayHelper2 = this.d;
        if (musicPlayHelper2 != null) {
            musicPlayHelper2.g.LJIJI = Boolean.TRUE;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        ViewGroup viewGroup;
        ViewParent parent = ((View) this.k.getValue()).getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.k.getValue());
        }
        MusicPlayHelper musicPlayHelper = this.d;
        if (musicPlayHelper != null) {
            musicPlayHelper.rl1((AbstractC786980UnF) this.j.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        MusicPlayHelper musicPlayHelper;
        if (!z && (musicPlayHelper = this.d) != null) {
            musicPlayHelper.sl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.d = (MusicPlayHelper) ViewModelProviders.of(moduleContext.LIZJ).get(MusicPlayHelper.class);
        C897110Z1e c897110Z1e = (C897110Z1e) ViewModelProviders.of(moduleContext.LIZJ).get(C897110Z1e.class);
        FragmentActivity owner = moduleContext.LIZJ;
        AObjectS141S0100000_1 aObjectS141S0100000_1 = new AObjectS141S0100000_1(this, 20);
        c897110Z1e.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        c897110Z1e.b.observe(owner, aObjectS141S0100000_1);
        this.e = c897110Z1e;
        this.f = SearchStateViewModel.Yk1(moduleContext.LIZJ);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        this.g = (C0Z4H) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0ZHW) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0ZHW)) {
            next2 = null;
        }
        this.h = (C0ZHW) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof CachalotFeedViewModule)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof CachalotFeedViewModule) {
            obj = next3;
        }
        this.i = (CachalotFeedViewModule) obj;
        C0Z4H<C898510Z6o> c0z4h = this.g;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 287));
        }
        SearchStateViewModel searchStateViewModel = this.f;
        if (searchStateViewModel != null && (mutableLiveData = searchStateViewModel.searchState) != null) {
            Fragment fragment = moduleContext.LIZIZ;
            SearchObserver searchObserver = new SearchObserver();
            searchObserver.LIZ(new SearchStateListener() { // from class: X.0Ypd
                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void LIZIZ() {
                    SearchStateListener.CC.$default$onPageHidden(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void onPageResume() {
                    SearchStateListener.CC.$default$onPageResume(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final void LIZ(boolean z) {
                    MusicPlayHelper musicPlayHelper;
                    if (!z && (musicPlayHelper = this.LIZ.d) != null) {
                        musicPlayHelper.sl1();
                    }
                }
            });
            mutableLiveData.observe(fragment, searchObserver);
        }
        MusicPlayHelper musicPlayHelper = this.d;
        if (musicPlayHelper != null) {
            AbstractC786980UnF observer = (AbstractC786980UnF) this.j.getValue();
            Intrinsics.checkNotNullParameter(observer, "observer");
            musicPlayHelper.b.observeForever(observer, false);
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onMinibarEvent(C897090Z1c event) {
        FragmentActivity fragmentActivity;
        long jLongValue;
        AbsLunaMinibarView absLunaMinibarView;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        Long lValueOf;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2;
        Long lValueOf2;
        WeakReference<AbsLunaMinibarView> weakReference;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && event.LIZIZ == fragmentActivity.hashCode()) {
            C897110Z1e c897110Z1e = this.e;
            if (c897110Z1e != null && event.LIZ == c897110Z1e.isShow()) {
                return;
            }
            AbsLunaMinibarView absLunaMinibarView2 = null;
            if (event.LIZ) {
                C897110Z1e c897110Z1e2 = this.e;
                if (c897110Z1e2 != null) {
                    c897110Z1e2.Yk1((ViewGroup) this.k.getValue());
                }
                MusicPlayHelper musicPlayHelper = this.d;
                if (musicPlayHelper != null) {
                    C897110Z1e c897110Z1e3 = this.e;
                    if (c897110Z1e3 != null && (weakReference = c897110Z1e3.a) != null) {
                        absLunaMinibarView2 = weakReference.get();
                    }
                    musicPlayHelper.Zk1(absLunaMinibarView2);
                }
                C897110Z1e c897110Z1e4 = this.e;
                if (c897110Z1e4 != null) {
                    c897110Z1e4.show();
                }
                C897110Z1e c897110Z1e5 = this.e;
                if (c897110Z1e5 != null) {
                    MusicPlayHelper musicPlayHelper2 = this.d;
                    long jLongValue2 = 0;
                    if (musicPlayHelper2 != null && (interfaceC2194661Ao9LJ2 = musicPlayHelper2.g.LJ()) != null && (lValueOf2 = Long.valueOf(interfaceC2194661Ao9LJ2.getCurrentPlaybackTime())) != null) {
                        jLongValue = lValueOf2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    MusicPlayHelper musicPlayHelper3 = this.d;
                    if (musicPlayHelper3 != null && (interfaceC2194661Ao9LJ = musicPlayHelper3.g.LJ()) != null && (lValueOf = Long.valueOf(interfaceC2194661Ao9LJ.getDuration())) != null) {
                        jLongValue2 = lValueOf.longValue();
                    }
                    WeakReference<AbsLunaMinibarView> weakReference2 = c897110Z1e5.a;
                    if (weakReference2 != null && (absLunaMinibarView = weakReference2.get()) != null) {
                        absLunaMinibarView.updatePlaybackTime(jLongValue, jLongValue2);
                        return;
                    }
                    return;
                }
                return;
            }
            MusicPlayHelper musicPlayHelper4 = this.d;
            if (musicPlayHelper4 != null) {
                musicPlayHelper4.Zk1(null);
            }
            C897110Z1e c897110Z1e6 = this.e;
            if (c897110Z1e6 == null) {
                return;
            }
            c897110Z1e6.hide();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        ViewParent parent = ((View) this.k.getValue()).getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.k.getValue());
        }
        C0ZHW c0zhw = this.h;
        if (c0zhw != null) {
            c0zhw.I0((View) this.k.getValue());
        }
    }
}
