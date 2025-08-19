package com.bytedance.scene.navigation;

import X.AbstractC1382300lxx;
import X.AbstractC2275091Dua;
import X.C1049303wm;
import X.C14U5;
import X.C14U6;
import X.C1896990zM6;
import X.C1CSR;
import X.C20342614c1;
import X.C2268861DkX;
import X.C2268891Dka;
import X.C2268911Dkc;
import X.C2273811DsW;
import X.C2274671Dtu;
import X.C2274761Du3;
import X.C2274781Du5;
import X.C2275051DuW;
import X.C2275441Dv9;
import X.C2275451DvA;
import X.C2275461DvB;
import X.C287810B9s;
import X.C673800QOh;
import X.InterfaceC2273751DsQ;
import X.InterfaceC2274691Dtw;
import X.InterfaceC2274701Dtx;
import X.InterfaceC2274891DuG;
import X.InterfaceC2276231DwQ;
import X.InterfaceC682800Qjb;
import X.InterfaceC709770Rm0;
import X.RunnableC2274161Dt5;
import X.ViewOnApplyWindowInsetsListenerC2275331Duy;
import X.ViewTreeObserverOnWindowFocusChangeListenerC2274821Du9;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.collection.RenamedLruCache;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.SceneGlobalConfig;
import com.bytedance.scene.State;
import com.bytedance.scene.logger.Logger;
import com.bytedance.scene.logger.LoggerManager;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.utlity.SceneInstanceUtility;
import com.bytedance.scene.utlity.SceneInternalException;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public final class NavigationScene extends Scene implements InterfaceC682800Qjb, InterfaceC2273751DsQ, InterfaceC2274891DuG {
    public boolean a = true;
    public InterfaceC709770Rm0 b;
    public C2274671Dtu c;
    public InterfaceC2274691Dtw d;
    public FrameLayout e;
    public C1049303wm f;
    public final TransmitHandler g;
    public AbstractC2275091Dua h;
    public boolean i;
    public final RenamedLruCache<Class<? extends Scene>, AbstractC1382300lxx> j;
    public final List<InterfaceC682800Qjb> k;
    public final List<C2268911Dkc<InterfaceC2274701Dtx, Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public C14U6 f8109m;
    public final RunnableC2274161Dt5 n;
    public final boolean o;
    public boolean p;
    public ViewTreeObserverOnWindowFocusChangeListenerC2274821Du9 q;

    /* loaded from: classes37.dex */
    public enum TranslucentOption {
        TO_TRANSLUCENT,
        FROM_TRANSLUCENT
    }

    @Override // X.InterfaceC2273751DsQ
    public final void disableSupportRestore() {
        this.a = false;
    }

    @Override // com.bytedance.scene.Scene
    public final boolean isViewOwnedByOutside() {
        return false;
    }

    @Override // X.InterfaceC2273751DsQ
    public final boolean isSupportRestore() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onAttach() {
        super.onAttach();
    }

    public final void LLJLLIL() {
        requireActivity().onBackPressed();
    }

    @Override // X.InterfaceC2273751DsQ
    public final List<Scene> getSceneList() {
        return this.d.LJJIIZ();
    }

    public final Scene LLJZIJLIL() {
        InterfaceC2274691Dtw interfaceC2274691Dtw = this.d;
        if (interfaceC2274691Dtw == null) {
            return null;
        }
        return interfaceC2274691Dtw.getCurrentScene();
    }

    public final void LLLII() {
        Scene currentScene = this.d.getCurrentScene();
        if (currentScene != null) {
            C1896990zM6.LIZ(currentScene.getView());
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchDestroy() {
        if (isSeparateCreateFromCreateView()) {
            LLJJL(State.NONE);
        }
        super.dispatchDestroy();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchDestroyView() {
        if (isSeparateCreateFromCreateView()) {
            LLJJL(State.CREATED);
        }
        super.dispatchDestroyView();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchPause() {
        LLJLIL(State.STARTED);
        super.dispatchPause();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchResume() {
        super.dispatchResume();
        LLJLIL(State.RESUMED);
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchStart() {
        super.dispatchStart();
        LLJLIL(State.STARTED);
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchStop() {
        LLJLIL(State.ACTIVITY_CREATED);
        super.dispatchStop();
    }

    @Override // com.bytedance.scene.Scene
    public final Context onGetSceneContext() {
        if (this.c.LJIIIIZZ) {
            return requireActivity();
        }
        return super.onGetSceneContext();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        this.d.LJIIZILJ();
    }

    public final AbstractC2275091Dua LLL() {
        if (this.h == null && !this.i) {
            this.h = new C1CSR();
        }
        return this.h;
    }

    public final void LLLIIL() {
        C20342614c1.LIZ();
        if (!C2273811DsW.LJ(getActivity())) {
            return;
        }
        LLLII();
        this.d.pop();
    }

    @Override // com.bytedance.scene.Scene
    public final LayoutInflater onGetLayoutInflater() {
        if (this.c.LJIIIIZZ) {
            return requireActivity().getLayoutInflater().cloneInContext(requireSceneContext());
        }
        return super.onGetLayoutInflater();
    }

    public final ViewGroup LLJLLL() {
        boolean z;
        if (this.f == null) {
            if (this.c.LJIIIZ) {
                FrameLayout frameLayout = (FrameLayout) getView();
                Context contextRequireSceneContext = requireSceneContext();
                C2274671Dtu c2274671Dtu = this.c;
                if (!c2274671Dtu.LJIIJ && !c2274671Dtu.LJIILIIL) {
                    z = false;
                } else {
                    z = true;
                }
                this.f = LLJJIJIIJIL(contextRequireSceneContext, frameLayout, z);
            } else {
                throw new IllegalStateException("Animation Container is null");
            }
        }
        return this.f;
    }

    public final C2274671Dtu LLLFF() {
        C2274671Dtu c2274671Dtu = this.c;
        if (c2274671Dtu != null) {
            return c2274671Dtu;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavigationSceneOptions is null, current NavigationScene state ");
        sb.append(getState().getName());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Du9] */
    public final void LLLIIIIL() {
        if (this.c.LJIIJJI && !this.p && getView() != null) {
            this.p = true;
            this.q = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.1Du9
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    this.a.d.onWindowFocusChanged(z);
                }
            };
            getView().getViewTreeObserver().addOnWindowFocusChangeListener(this.q);
        }
    }

    public final boolean onBackPressed() {
        C20342614c1.LIZ();
        if (!C2273811DsW.LJ(getActivity())) {
            return false;
        }
        if (!this.d.LJJIIJ()) {
            if (!this.d.LJIJJ()) {
                return false;
            }
            LLLIIL();
        }
        return true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C14U6 c14u6 = this.f8109m;
        if (c14u6 != null) {
            C14U5 c14u5 = c14u6.LIZJ;
            ArrayList<Runnable> arrayList = C2274781Du5.LIZIZ;
            synchronized (arrayList) {
                arrayList.remove(c14u5);
                if (arrayList.isEmpty()) {
                    C2274781Du5.LIZ = null;
                }
            }
            QmiHandler.removeCallbacks2(this.g, this.n);
        }
        if (!isSeparateCreateFromCreateView()) {
            LLJJL(State.NONE);
        }
        super.onDestroyView();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Dt5] */
    public NavigationScene() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NavigationScene_<init>_mHandler");
        this.g = transmitHandler;
        this.h = null;
        this.i = false;
        new ArrayList();
        this.j = new RenamedLruCache<>(3);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.n = new Runnable() { // from class: X.1Dt5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NavigationScene navigationScene = this.a;
                navigationScene.getClass();
                C20342614c1.LIZ();
                navigationScene.d.LJJII();
            }
        };
        this.o = SceneGlobalConfig.LIZIZ;
        this.p = false;
        this.q = null;
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchCreate(Bundle bundle) {
        super.dispatchCreate(bundle);
    }

    @Override // X.InterfaceC2274891DuG
    public final String LJIIJJI(String str) {
        return this.d.LJIIJJI(str);
    }

    @Override // X.InterfaceC2274891DuG
    public final void LJIILIIL(String str) {
        this.d.LJIILIIL(str);
    }

    public final void LLJJL(State state) {
        this.d.LJIJ(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJJJIL(AbstractC1382300lxx abstractC1382300lxx) {
        this.j.put(abstractC1382300lxx.getClass(), abstractC1382300lxx);
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchActivityCreated(Bundle bundle) {
        super.dispatchActivityCreated(bundle);
        this.d.LJJIIJZLJL();
    }

    public final void LLJLIL(State state) {
        if (getState().value >= State.VIEW_CREATED.value) {
            this.d.LJJ(state);
            return;
        }
        throw new IllegalArgumentException("dispatchCurrentChildState can only call when state is VIEW_CREATED, ACTIVITY_CREATED, STARTED, RESUMED");
    }

    public final void LLLIILIL(C673800QOh c673800QOh) {
        C20342614c1.LIZ();
        if (!C2273811DsW.LJ(getActivity())) {
            return;
        }
        LLLII();
        this.d.LJJI(c673800QOh);
    }

    public final void remove(Scene scene) {
        C20342614c1.LIZ();
        if (!C2273811DsW.LJ(getActivity())) {
            return;
        }
        if (this.d.getCurrentScene() == scene) {
            LLLII();
        }
        this.d.LJJIFFI(scene);
    }

    public final void LLLIZZ(boolean z) {
        if (this.c.LJIILIIL) {
            Logger logger = LoggerManager.getInstance().LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NavigationScene");
            sb.append(" ");
            sb.append("optimizedViewLayer don't support requestDisableTouchEvent");
            logger.v("Scene Framework", StringBuilderCache.release(sb));
            return;
        }
        ((C287810B9s) getView()).setTouchEnabled(!z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchAttachScene(Scene scene) {
        super.dispatchAttachScene(scene);
        if (scene != 0) {
            if (scene instanceof InterfaceC2273751DsQ) {
                if (!((InterfaceC2273751DsQ) scene).isSupportRestore()) {
                    this.a = false;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown parent Scene type ");
                sb.append(scene.getClass());
                throw new SceneInternalException(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!bundle.containsKey("bd-scene-navigation:support_restore")) {
            bundle.putBoolean("bd-scene-navigation:support_restore", this.a);
            if (this.a) {
                this.d.LJIILL(bundle);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("outState already contains key bd-scene-navigation:support_restore");
    }

    public final void unregisterChildSceneLifecycleCallbacks(InterfaceC2274701Dtx interfaceC2274701Dtx) {
        C20342614c1.LIZ();
        int size = ((ArrayList) this.l).size();
        for (int i = 0; i < size; i++) {
            if (((C2268911Dkc) ((ArrayList) this.l).get(i)).LIZ == interfaceC2274701Dtx) {
                Object obj = ((ArrayList) this.l).get(i);
                if (obj != null) {
                    ((ArrayList) this.l).remove(obj);
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC2273751DsQ
    public final String getSceneDebugInfo(Scene scene) {
        String str = null;
        if (scene.getParentScene() == null) {
            return null;
        }
        if (scene.getParentScene() == this) {
            Lifecycle.State currentState = scene.getLifecycle().getCurrentState();
            if (currentState == Lifecycle.State.RESUMED) {
                str = "resumed";
            } else if (currentState == Lifecycle.State.STARTED) {
                str = "paused";
            } else if (currentState == Lifecycle.State.CREATED) {
                str = "stopped";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status: ");
            sb.append(str);
            sb.append(" ");
            return StringBuilderCache.release(sb);
        }
        throw new IllegalArgumentException("Scene parent is incorrect");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onActivityCreated(r6)
            if (r6 == 0) goto L2b
            boolean r0 = r5.a
            if (r0 == 0) goto L2b
            X.1Dtw r3 = r5.d
            android.app.Activity r2 = r5.requireActivity()
            X.0Rm0 r1 = r5.b
            com.bytedance.scene.State r0 = com.bytedance.scene.State.ACTIVITY_CREATED
            r3.LJIL(r2, r6, r1, r0)
        L16:
            com.bytedance.scene.Scene r0 = r5.getParentScene()
            if (r0 == 0) goto L2a
            com.bytedance.scene.navigation.NavigationScene r1 = X.C682030QiM.LIZ(r5)
            if (r1 == 0) goto L2a
            X.1Dtn r0 = new X.1Dtn
            r0.<init>()
            r1.LLJJJ(r5, r0)
        L2a:
            return
        L2b:
            X.1Dtu r0 = r5.c
            java.lang.String r4 = r0.LIZ
            android.os.Bundle r2 = r0.LIZIZ
            X.0Rm0 r0 = r5.b
            if (r0 == 0) goto L53
            android.app.Activity r0 = r5.requireActivity()
            java.lang.ClassLoader r1 = r0.getClassLoader()
            X.0Rm0 r0 = r5.b
            com.bytedance.scene.Scene r3 = r0.LIZ(r1, r4, r2)
            if (r3 == 0) goto L53
            com.bytedance.scene.Scene r0 = r3.getParentScene()
            if (r0 == 0) goto L5b
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "SceneComponentFactory instantiateScene return Scene already has a parent"
            r1.<init>(r0)
            throw r1
        L53:
            android.app.Activity r0 = r5.requireActivity()
            com.bytedance.scene.Scene r3 = com.bytedance.scene.utlity.SceneInstanceUtility.LIZIZ(r0, r2, r4)
        L5b:
            X.1Dtu r0 = r5.c
            boolean r0 = r0.LJI
            if (r0 == 0) goto L73
            X.1Dtw r2 = r5.d
            X.1DkX r1 = new X.1DkX
            r1.<init>()
            r0 = 0
            r1.LJ = r0
            X.1Dka r0 = r1.LIZ()
            r2.LJJIJIIJI(r3, r0)
            goto L16
        L73:
            X.1Dtw r1 = r5.d
            X.1DkX r0 = new X.1DkX
            r0.<init>()
            X.1Dka r0 = r0.LIZ()
            r1.LJJIJIIJI(r3, r0)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.scene.navigation.NavigationScene.onActivityCreated(android.os.Bundle):void");
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.14U7] */
    @Override // com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String string = arguments.getString("extra_rootScene");
            if (string != null) {
                C2274671Dtu c2274671Dtu = new C2274671Dtu(string, arguments.getBundle("extra_rootScene_arguments"));
                c2274671Dtu.LIZJ = arguments.getBoolean("extra_drawWindowBackground");
                c2274671Dtu.LIZLLL = arguments.getBoolean("extra_fixSceneBackground_enabled");
                c2274671Dtu.LJ = arguments.getInt("extra_sceneBackground");
                c2274671Dtu.LJFF = arguments.getBoolean("extra_onlyRestoreVisibleScene");
                c2274671Dtu.LJI = arguments.getBoolean("extra_usePostInLifecycle");
                c2274671Dtu.LJII = arguments.getFloat("extra_autoRecycleInvisibleScenesThreshold");
                c2274671Dtu.LJIIIIZZ = arguments.getBoolean("extra_useActivityContextAndLayoutInflater", false);
                c2274671Dtu.LJIIIZ = arguments.getBoolean("extra_lazyLoadNavigationSceneUnnecessaryView", false);
                c2274671Dtu.LJIIJ = arguments.getBoolean("extra_mergeNavigationSceneView", false);
                c2274671Dtu.LJIIJJI = arguments.getBoolean("extra_useWindowFocusChangedDispatch", false);
                c2274671Dtu.LJIIL = arguments.getBoolean("extra_reduceColdStartCallStack", false);
                c2274671Dtu.LJIILIIL = arguments.getBoolean("extra_optimizedViewLayer", false);
                c2274671Dtu.LJIILJJIL = arguments.getBoolean("extra_reuseOutsideView", false);
                this.c = c2274671Dtu;
                if (!c2274671Dtu.LJI && !isSeparateCreateFromCreateView()) {
                    if (this.c.LJFF) {
                        this.d = new C2275451DvA(this);
                    } else {
                        this.d = new C2275441Dv9(this);
                    }
                } else {
                    this.d = new C2275461DvB(this);
                }
                if (bundle != null && !bundle.getBoolean("bd-scene-navigation:support_restore", this.a)) {
                    this.a = false;
                }
                float f = this.c.LJII;
                if (f > 0.0f && f < 1.0f) {
                    C14U6 c14u6 = new C14U6(f, new Runnable() { // from class: X.14U7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NavigationScene navigationScene = this.a;
                            navigationScene.g.post(navigationScene.n);
                        }
                    });
                    this.f8109m = c14u6;
                    C14U5 c14u5 = c14u6.LIZJ;
                    ArrayList<Runnable> arrayList = C2274781Du5.LIZIZ;
                    synchronized (arrayList) {
                        arrayList.add(c14u5);
                        if (C2274781Du5.LIZ == null) {
                            C2274781Du5.LIZ = new WeakReference<>(new C2274761Du3());
                        }
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("root scene class name cant be null");
        }
        throw new IllegalArgumentException("NavigationScene need NavigationSceneOptions bundle");
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchCreateView(Bundle bundle, ViewGroup viewGroup) {
        super.dispatchCreateView(bundle, viewGroup);
    }

    public final void LLLILZ(Class cls, C2275051DuW c2275051DuW) {
        C20342614c1.LIZ();
        if (!C2273811DsW.LJ(getActivity())) {
            return;
        }
        LLLII();
        this.d.LJJIIZI(cls, c2275051DuW);
    }

    public final void registerChildSceneLifecycleCallbacks(InterfaceC2274701Dtx interfaceC2274701Dtx, boolean z) {
        C20342614c1.LIZ();
        ((ArrayList) this.l).add(new C2268911Dkc(interfaceC2274701Dtx, Boolean.valueOf(z)));
    }

    public final void LLJJIJIL(final LifecycleOwner lifecycleOwner, final InterfaceC682800Qjb interfaceC682800Qjb) {
        C20342614c1.LIZ();
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        ((ArrayList) this.k).add(interfaceC682800Qjb);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0QiL
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                lifecycleOwner.getLifecycle().removeObserver(this);
                ((ArrayList) this.c.k).remove(interfaceC682800Qjb);
            }
        });
    }

    public final void LLJJJ(final LifecycleOwner lifecycleOwner, final InterfaceC2276231DwQ interfaceC2276231DwQ) {
        C20342614c1.LIZ();
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.d.LJIILJJIL(lifecycleOwner, interfaceC2276231DwQ);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0RTK
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                lifecycleOwner.getLifecycle().removeObserver(this);
                this.c.d.LJIILLIIL(interfaceC2276231DwQ);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIIJ(scene);
                }
            }
        }
        super.dispatchOnPreSceneDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreScenePaused(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILL(scene);
                }
            }
        }
        super.dispatchOnPreScenePaused(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneResumed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJ(scene);
                }
            }
        }
        super.dispatchOnPreSceneResumed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneStarted(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIZILJ(scene);
                }
            }
        }
        super.dispatchOnPreSceneStarted(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneStopped(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIIJZLJL(scene);
                }
            }
        }
        super.dispatchOnPreSceneStopped(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneViewDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIIZ(scene);
                }
            }
        }
        super.dispatchOnPreSceneViewDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIFFI(scene);
                }
            }
        }
        super.dispatchOnSceneDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnScenePaused(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJFF(scene);
                }
            }
        }
        super.dispatchOnScenePaused(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneResumed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZ(scene);
                }
            }
        }
        super.dispatchOnSceneResumed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneStarted(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIJ(scene);
                }
            }
        }
        super.dispatchOnSceneStarted(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneStopped(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJ(scene);
                }
            }
        }
        super.dispatchOnSceneStopped(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneViewDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJI(scene);
                }
            }
        }
        super.dispatchOnSceneViewDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILJJIL();
                }
            }
        }
        super.dispatchOnSuperSceneDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperScenePaused(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJ();
                }
            }
        }
        super.dispatchOnSuperScenePaused(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneResumed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJII();
                }
            }
        }
        super.dispatchOnSuperSceneResumed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneStarted(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJI();
                }
            }
        }
        super.dispatchOnSuperSceneStarted(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneStopped(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZIZ();
                }
            }
        }
        super.dispatchOnSuperSceneStopped(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneViewDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILLIIL();
                }
            }
        }
        super.dispatchOnSuperSceneViewDestroyed(scene, z);
    }

    public final void LLLILZLLLI(Scene scene, C2268891Dka c2268891Dka) {
        C20342614c1.LIZ();
        if (!C2273811DsW.LJ(getActivity())) {
            return;
        }
        if (scene.getParentScene() != null) {
            if (scene.getParentScene() == this) {
                throw new IllegalArgumentException("Scene is already pushed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scene already has a parent, parent ");
            sb.append(scene.getParentScene());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (this.a && scene.isSceneRestoreEnabled() && !SceneInstanceUtility.LIZJ(scene)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Scene ");
            sb2.append(scene.getClass().getName());
            sb2.append(" must be a public class or public static class, and have only one parameterless constructor to be properly recreated from instance state.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        if (c2268891Dka == null) {
            c2268891Dka = new C2268861DkX().LIZ();
        }
        LLLII();
        this.d.LJJIJIIJI(scene, c2268891Dka);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.03wm, android.view.View] */
    public static C1049303wm LLJJIJIIJIL(final Context context, FrameLayout frameLayout, boolean z) {
        int i;
        ?? r3 = new FrameLayout(context) { // from class: X.03wm
            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sce.v.AnimationContainerLayout", "com_bytedance_scene_view_AnimationContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        r3.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2275331Duy());
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        frameLayout.addView((View) r3, i, new FrameLayout.LayoutParams(-1, -1));
        return r3;
    }

    @Override // X.InterfaceC682800Qjb
    public final void LJZL(Scene scene, Scene scene2, boolean z) {
        Iterator it = new ArrayList(this.k).iterator();
        while (it.hasNext()) {
            ((InterfaceC682800Qjb) it.next()).LJZL(scene, scene2, z);
        }
    }

    public final void LLLILZJ(Class<? extends Scene> cls, Bundle bundle, C2268891Dka c2268891Dka) {
        AbstractC1382300lxx abstractC1382300lxxLIZ;
        if (AbstractC1382300lxx.class.isAssignableFrom(cls) && (abstractC1382300lxxLIZ = this.j.get(cls)) != null) {
            if (bundle != null) {
                abstractC1382300lxxLIZ.setArguments(bundle);
            }
        } else {
            abstractC1382300lxxLIZ = SceneInstanceUtility.LIZ(cls, bundle);
        }
        LLLILZLLLI(abstractC1382300lxxLIZ, c2268891Dka);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILIIL(scene);
                }
            }
        }
        super.dispatchOnPreSceneActivityCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJI(scene);
                }
            }
        }
        super.dispatchOnPreSceneCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZJ();
                }
            }
        }
        super.dispatchOnPreSceneSaveInstanceState(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnPreSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJII(scene);
                }
            }
        }
        super.dispatchOnPreSceneViewCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJJ(scene);
                }
            }
        }
        super.dispatchOnSceneActivityCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIII(scene);
                }
            }
        }
        super.dispatchOnSceneCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIIIZZ();
                }
            }
        }
        super.dispatchOnSceneSaveInstanceState(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIL(scene);
                }
            }
        }
        super.dispatchOnSceneViewCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIJJI();
                }
            }
        }
        super.dispatchOnSuperSceneActivityCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZLLL();
                }
            }
        }
        super.dispatchOnSuperSceneCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJJLI();
                }
            }
        }
        super.dispatchOnSuperSceneSaveInstanceState(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSuperSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.o || ((ArrayList) this.l).size() != 0)) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIL();
                }
            }
        }
        super.dispatchOnSuperSceneViewCreated(scene, bundle, z);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C2274671Dtu c2274671Dtu = this.c;
        if (!c2274671Dtu.LJIILJJIL) {
            if (c2274671Dtu.LJIILIIL) {
                FrameLayout frameLayout = new FrameLayout(requireSceneContext());
                frameLayout.setSaveFromParentEnabled(false);
                frameLayout.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2275331Duy());
                frameLayout.setId(R.id.rzz);
                SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.scene.navigation.NavigationScene.onCreateView()");
                this.e = frameLayout;
                if (!this.c.LJIIIZ) {
                    this.f = LLJJIJIIJIL(requireSceneContext(), frameLayout, true);
                }
                if (this.c.LIZJ) {
                    ViewCompat.setBackground(frameLayout, C2273811DsW.LIZLLL(requireSceneContext()));
                }
                return frameLayout;
            }
            C287810B9s c287810B9s = new C287810B9s(requireSceneContext());
            c287810B9s.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2275331Duy());
            c287810B9s.setId(R.id.rzz);
            SceneContextHookUtil.setViewInvokePoint(c287810B9s, "com.bytedance.scene.navigation.NavigationScene.onCreateView()");
            if (this.c.LJIIJ) {
                this.e = c287810B9s;
                c287810B9s.setChildrenDrawingOrderEnabled(true);
            } else {
                FrameLayout frameLayout2 = new FrameLayout(requireSceneContext());
                this.e = frameLayout2;
                frameLayout2.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2275331Duy());
                c287810B9s.addView(this.e, new FrameLayout.LayoutParams(-1, -1));
            }
            if (!this.c.LJIIIZ) {
                this.f = LLJJIJIIJIL(requireSceneContext(), c287810B9s, this.c.LJIIJ);
            }
            if (this.c.LIZJ) {
                ViewCompat.setBackground(c287810B9s, C2273811DsW.LIZLLL(requireSceneContext()));
            }
            return c287810B9s;
        }
        throw new IllegalArgumentException("Please invoke setOutsideView at first");
    }
}
