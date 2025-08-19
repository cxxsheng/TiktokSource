package com.bytedance.scene;

import X.C1899920zQp;
import X.C1984507jE;
import X.C1CL5;
import X.C2254401D5n;
import X.C2273611DsC;
import X.C2273811DsW;
import X.C2273901Dsf;
import X.C2274641Dtr;
import X.InterfaceC2273601DsB;
import X.InterfaceC2273621DsD;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.utlity.SceneInternalException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public abstract class Scene implements LifecycleOwner, SavedStateRegistryOwner, ViewModelStoreOwner {
    public static final String SCENE_SERVICE = "scene";
    public Activity mActivity;
    public Bundle mArguments;
    public boolean mCalled;
    public boolean mIsSeparateCreateFromCreateView;
    public LayoutInflater mLayoutInflater;
    public final C1899920zQp mLifecycleRegistry;
    public Scene mParentScene;
    public final List<Runnable> mPendingActionList;
    public InterfaceC2273601DsB mRootScopeFactory = C2273611DsC.LJI;
    public SavedStateRegistryController mSavedStateRegistryController;
    public Context mSceneContext;
    public boolean mSceneRestoreEnabled;
    public C2273611DsC mScope;
    public State mState;
    public final StringBuilder mStateHistoryBuilder;
    public int mThemeResource;
    public View mView;
    public volatile boolean mViewDestroyed;
    public boolean mVisibleDispatched;
    public final boolean validateScopeAndViewModelStoreSceneClassStrategy;

    public final void disableSceneRestore() {
        this.mSceneRestoreEnabled = false;
    }

    public void dispatchDetachScene() {
        this.mParentScene = null;
    }

    public boolean isViewOwnedByOutside() {
        return false;
    }

    public void onAttach() {
        this.mCalled = true;
    }

    public abstract View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public void onDetach() {
        this.mCalled = true;
    }

    public void onVisibleChanged(boolean z) {
    }

    public final Activity getActivity() {
        return this.mActivity;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final Scene getParentScene() {
        return this.mParentScene;
    }

    public final State getState() {
        return this.mState;
    }

    public final int getTheme() {
        return this.mThemeResource;
    }

    public final View getView() {
        return this.mView;
    }

    public final boolean isSceneRestoreEnabled() {
        return this.mSceneRestoreEnabled;
    }

    public final boolean isSeparateCreateFromCreateView() {
        return this.mIsSeparateCreateFromCreateView;
    }

    public final boolean isViewDestroyed() {
        return this.mViewDestroyed;
    }

    public final String getStateHistory() {
        return this.mStateHistoryBuilder.toString();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void onDestroy() {
        this.mCalled = true;
        dispatchOnSuperSceneDestroyed(this, false);
    }

    public void onDestroyView() {
        this.mCalled = true;
        dispatchOnSuperSceneViewDestroyed(this, false);
    }

    public void onPause() {
        this.mCalled = true;
        dispatchOnSuperScenePaused(this, false);
    }

    public void onStart() {
        this.mCalled = true;
        dispatchOnSuperSceneStarted(this, false);
    }

    public final void dispatchVisibleChanged() {
        boolean zIsVisible = isVisible();
        if (zIsVisible == this.mVisibleDispatched) {
            return;
        }
        this.mVisibleDispatched = zIsVisible;
        onVisibleChanged(zIsVisible);
    }

    public final Context getApplicationContext() {
        Activity activity = this.mActivity;
        if (activity == null) {
            return null;
        }
        return activity.getApplicationContext();
    }

    public final String getDebugSceneHierarchy() {
        StringBuilder sb = new StringBuilder();
        C2273811DsW.LIZJ(this, sb, 0);
        return sb.toString();
    }

    public final LayoutInflater getLayoutInflater() {
        if (this.mLayoutInflater == null) {
            this.mLayoutInflater = onGetLayoutInflater();
        }
        return this.mLayoutInflater;
    }

    public final Resources getResources() {
        return requireActivity().getResources();
    }

    public final C2273611DsC getScope() {
        C2273611DsC c2273611DsC = this.mScope;
        if (c2273611DsC != null) {
            return c2273611DsC;
        }
        throw new IllegalStateException("Scope is not created, you can't call before onCreate");
    }

    public boolean isVisible() {
        if (getState().value >= State.STARTED.value) {
            return true;
        }
        return false;
    }

    public void onResume() {
        this.mCalled = true;
        dispatchOnSuperSceneResumed(this, false);
        executePendingActions();
    }

    public void onStop() {
        this.mCalled = true;
        dispatchOnSuperSceneStopped(this, false);
        dispatchVisibleChanged();
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("requireView() should not be called before onCreateView() or after onDestroyView()");
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        SavedStateRegistryController savedStateRegistryController = this.mSavedStateRegistryController;
        if (savedStateRegistryController != null) {
            return savedStateRegistryController.getSavedStateRegistry();
        }
        throw new IllegalStateException("SavedStateRegistry is not created, you can't call before onCreate");
    }

    public final Context getSceneContext() {
        if (this.mActivity == null) {
            return null;
        }
        if (this.mSceneContext == null) {
            this.mSceneContext = onGetSceneContext();
        }
        return this.mSceneContext;
    }

    public LayoutInflater onGetLayoutInflater() {
        if (this.mActivity != null) {
            return new C2254401D5n(requireActivity(), this);
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Scene is attached to the Activity.");
    }

    public Scene() {
        State state = State.NONE;
        this.mState = state;
        this.mStateHistoryBuilder = new StringBuilder(state.name);
        this.mSceneRestoreEnabled = true;
        this.mPendingActionList = new ArrayList();
        this.mCalled = false;
        this.mVisibleDispatched = false;
        this.mLifecycleRegistry = new C1899920zQp(new LifecycleRegistry(this));
        this.mIsSeparateCreateFromCreateView = false;
        this.mViewDestroyed = false;
        this.validateScopeAndViewModelStoreSceneClassStrategy = SceneGlobalConfig.LIZ;
    }

    private void executePendingActions() {
        if (this.mPendingActionList.size() > 0) {
            ArrayList arrayList = new ArrayList(this.mPendingActionList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.mPendingActionList.removeAll(arrayList);
        }
    }

    public void dispatchDestroy() {
        if (this.mIsSeparateCreateFromCreateView) {
            setState(State.NONE);
        }
        this.mCalled = false;
        dispatchOnPreSceneDestroyed(this, false);
        onDestroy();
        if (this.mCalled) {
            dispatchOnSceneDestroyed(this, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onDestroy()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void dispatchPause() {
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        setState(State.STARTED);
        this.mCalled = false;
        dispatchOnPreScenePaused(this, false);
        onPause();
        if (this.mCalled) {
            dispatchOnScenePaused(this, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onPause()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void dispatchResume() {
        this.mCalled = false;
        dispatchOnPreSceneResumed(this, false);
        onResume();
        if (this.mCalled) {
            dispatchOnSceneResumed(this, false);
            setState(State.RESUMED);
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scene ");
            sb.append(this);
            sb.append(" did not call through to super.onResume()");
            throw new SuperNotCalledException(StringBuilderCache.release(sb));
        }
    }

    public void dispatchStart() {
        this.mCalled = false;
        dispatchOnPreSceneStarted(this, false);
        onStart();
        if (this.mCalled) {
            dispatchOnSceneStarted(this, false);
            setState(State.STARTED);
            dispatchVisibleChanged();
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onStart()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void dispatchStop() {
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        setState(State.ACTIVITY_CREATED);
        this.mCalled = false;
        dispatchOnPreSceneStopped(this, false);
        onStop();
        if (this.mCalled) {
            dispatchOnSceneStopped(this, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onStop()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public Context onGetSceneContext() {
        if (this.mActivity != null) {
            if (this.mThemeResource > 0) {
                final Activity activity = this.mActivity;
                final int i = this.mThemeResource;
                return new C1CL5(activity, i) { // from class: X.1CWc
                    @Override // X.C1CL5, android.content.ContextWrapper, android.content.Context
                    public final Object getSystemService(String str) {
                        if (Scene.SCENE_SERVICE.equals(str)) {
                            return this.LJFF;
                        }
                        if ("layout_inflater".equals(str) && this.LJFF.getActivity() != null) {
                            return this.LJFF.getLayoutInflater();
                        }
                        return super.getSystemService(str);
                    }
                };
            }
            final Activity activity2 = this.mActivity;
            final Resources.Theme theme = activity2.getTheme();
            return new C1CL5(activity2, theme) { // from class: X.1CWb
                @Override // X.C1CL5, android.content.ContextWrapper, android.content.Context
                public final Object getSystemService(String str) {
                    if (Scene.SCENE_SERVICE.equals(str)) {
                        return this.LJFF;
                    }
                    if ("layout_inflater".equals(str) && this.LJFF.getActivity() != null) {
                        return this.LJFF.getLayoutInflater();
                    }
                    return super.getSystemService(str);
                }
            };
        }
        throw new IllegalStateException("onGetContextThemeWrapper() cannot be executed until the Scene is attached to the Activity.");
    }

    public final Activity requireActivity() {
        Activity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" not attached to an activity.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Context requireApplicationContext() {
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" not attached to a context.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" does not have any arguments.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Context requireSceneContext() {
        Context sceneContext = getSceneContext();
        if (sceneContext != null) {
            return sceneContext;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" not attached to an activity.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void dispatchDetachActivity() {
        Activity activity = this.mActivity;
        this.mActivity = null;
        this.mSceneContext = null;
        this.mCalled = false;
        onDetach();
        if (this.mCalled) {
            if (!activity.isChangingConfigurations()) {
                C2273611DsC c2273611DsC = this.mScope;
                C2273611DsC c2273611DsC2 = c2273611DsC.LIZ;
                if (c2273611DsC2 != null) {
                    ((HashMap) c2273611DsC2.LIZLLL).remove(c2273611DsC.LIZIZ);
                }
                for (Object obj : ((HashMap) c2273611DsC.LJ).values()) {
                    if (obj instanceof InterfaceC2273621DsD) {
                        ((InterfaceC2273621DsD) obj).onUnRegister();
                    }
                }
                ((HashMap) c2273611DsC.LJ).clear();
                ((HashMap) c2273611DsC.LIZLLL).clear();
            }
            this.mScope = null;
            this.mPendingActionList.clear();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onDetach()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        ViewModelStore viewModelStore;
        synchronized (this) {
            C2273611DsC scope = getScope();
            C2273901Dsf c2273901Dsf = (C2273901Dsf) ((HashMap) scope.LJ).get(C2273901Dsf.class);
            if (c2273901Dsf != null) {
                final Class<? extends Scene> cls = c2273901Dsf.LIZIZ;
                if (this.validateScopeAndViewModelStoreSceneClassStrategy && cls != null && cls != getClass()) {
                    C1984507jE.LIZ(new Runnable() { // from class: X.1Dt7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Scene getViewModelStore() error, ViewModelStoreHolder type mismatch, request ");
                            sb.append(RunnableC2274181Dt7.class.getName());
                            sb.append(" but get ");
                            sb.append(cls.getName());
                            throw new SceneInternalException(StringBuilderCache.release(sb));
                        }
                    });
                }
            } else {
                c2273901Dsf = new C2273901Dsf(new ViewModelStore(), getClass());
                ((HashMap) scope.LJ).put(C2273901Dsf.class, c2273901Dsf);
            }
            viewModelStore = c2273901Dsf.LIZ;
        }
        return viewModelStore;
    }

    public final Scene requireParentScene() {
        Scene parentScene = getParentScene();
        if (parentScene == null) {
            if (getApplicationContext() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Scene ");
                sb.append(this);
                sb.append(" is not attached to any Scene or host");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Scene ");
            sb2.append(this);
            sb2.append(" is root Scene, not a child Scene");
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        return parentScene;
    }

    public String toString() {
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        String simpleName = getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append('}');
        return sb.toString();
    }

    public void dispatchDestroyView() {
        ViewParent parent;
        View view = this.mView;
        if (C2274641Dtr.LIZ == 0) {
            try {
                C2274641Dtr.LIZ = 2;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("cancelTouchTarget", View.class);
                C2274641Dtr.LIZIZ = declaredMethod;
                declaredMethod.setAccessible(true);
                C2274641Dtr.LIZ = 1;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.sce.utlity.ViewRefUtility", "initializeReflectiveMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (C2274641Dtr.LIZ == 1 && (parent = view.getParent()) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2274641Dtr.LIZIZ, parent, new Object[]{view});
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sce.utlity.ViewRefUtility", "cancelViewTouchTargetFromParent", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (InvocationTargetException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.sce.utlity.ViewRefUtility", "cancelViewTouchTargetFromParent", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        this.mViewDestroyed = true;
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        if (this.mIsSeparateCreateFromCreateView) {
            setState(State.CREATED);
        } else {
            setState(State.NONE);
        }
        this.mCalled = false;
        dispatchOnPreSceneViewDestroyed(this, false);
        onDestroyView();
        if (this.mCalled) {
            dispatchOnSceneViewDestroyed(this, false);
            this.mView.cancelPendingInputEvents();
            this.mView = null;
            this.mLayoutInflater = null;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onDestroyView()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public final void setArguments(Bundle bundle) {
        this.mArguments = bundle;
    }

    public final void setRootScopeFactory(InterfaceC2273601DsB interfaceC2273601DsB) {
        this.mRootScopeFactory = interfaceC2273601DsB;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        dispatchOnSuperSceneCreated(this, bundle, false);
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view == null) {
            return null;
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    public final void setSeparateCreateFromCreateView(boolean z) {
        if (this.mActivity == null) {
            this.mIsSeparateCreateFromCreateView = z;
            return;
        }
        throw new IllegalStateException("setSeparateCreateFromCreateView is only allowed to be called before it is attached to an activity");
    }

    public final void executeNowOrScheduleAtNextResume(Runnable runnable) {
        if (getState() == State.RESUMED) {
            runnable.run();
        } else {
            this.mPendingActionList.add(runnable);
        }
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final void setTheme(int i) {
        if (getView() == null) {
            if (this.mThemeResource != i) {
                this.mThemeResource = i;
                Context context = this.mSceneContext;
                if (context != null) {
                    context.setTheme(i);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("setTheme should be invoked before view is created, the best place is in onCreateView method");
    }

    private void dispatchViewStateRestored(Bundle bundle) {
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onViewStateRestored()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void dispatchActivityCreated(Bundle bundle) {
        this.mCalled = false;
        dispatchOnPreSceneActivityCreated(this, bundle, false);
        onActivityCreated(bundle);
        if (this.mCalled) {
            dispatchOnSceneActivityCreated(this, bundle, false);
            if (bundle != null) {
                dispatchViewStateRestored(bundle);
            }
            setState(State.ACTIVITY_CREATED);
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onActivityCreated()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void dispatchAttachScene(Scene scene) {
        if (scene != null) {
            if (scene.isSeparateCreateFromCreateView()) {
                this.mIsSeparateCreateFromCreateView = true;
            } else if (this.mIsSeparateCreateFromCreateView) {
                throw new IllegalStateException("Scene must disable CREATE lifecycle state when it's parent is disabled");
            }
            this.mParentScene = scene;
        }
        this.mCalled = false;
        onAttach();
        if (this.mCalled) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onAttach()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void dispatchSaveInstanceState(Bundle bundle) {
        this.mCalled = false;
        dispatchOnPreSceneSaveInstanceState(this, bundle, false);
        onSaveInstanceState(bundle);
        if (this.mCalled) {
            this.mSavedStateRegistryController.performSave(bundle);
            dispatchOnSceneSaveInstanceState(this, bundle, false);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scene ");
            sb.append(this);
            sb.append(" did not call through to super.onSaveInstanceState()");
            throw new SuperNotCalledException(StringBuilderCache.release(sb));
        }
    }

    public void onActivityCreated(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(requireActivity().getWindow());
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 1024) != 0 || (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 512) != 0) {
            ViewCompat.requestApplyInsets(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        }
        this.mCalled = true;
        dispatchOnSuperSceneActivityCreated(this, bundle, false);
    }

    public void onViewStateRestored(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mCalled = true;
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("bd-scene:views");
        if (sparseParcelableArray != null) {
            this.mView.restoreHierarchyState(sparseParcelableArray);
        }
        int i = bundle.getInt("bd-scene:focusedViewId", -1);
        if (i != -1 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, i)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestFocus();
        }
    }

    private void setState(State state) {
        State state2;
        State state3 = this.mState;
        int i = state.value;
        int i2 = state3.value;
        if (i > i2) {
            if (state3 != State.NONE && i - i2 != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cant setState from ");
                sb.append(state3.name);
                sb.append(" to ");
                sb.append(state.name);
                throw new SceneInternalException(StringBuilderCache.release(sb));
            }
        } else if (i < i2 && ((state3 != (state2 = State.ACTIVITY_CREATED) || state != State.NONE) && ((state3 != state2 || state != State.CREATED) && state != State.NONE && i - i2 != -1))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Cant setState from ");
            sb2.append(state3.name);
            sb2.append(" to ");
            sb2.append(state.name);
            throw new SceneInternalException(StringBuilderCache.release(sb2));
        }
        this.mState = state;
        StringBuilder sb3 = this.mStateHistoryBuilder;
        sb3.append(" - ");
        sb3.append(state.name);
    }

    public void dispatchAttachActivity(Activity activity) {
        this.mActivity = activity;
        if (this.mLifecycleRegistry.getCurrentState() != Lifecycle.State.INITIALIZED) {
            C1899920zQp c1899920zQp = this.mLifecycleRegistry;
            Iterator it = ((ArrayList) c1899920zQp.b).iterator();
            while (it.hasNext()) {
                c1899920zQp.a.removeObserver((LifecycleObserver) it.next());
            }
            c1899920zQp.a.markState(Lifecycle.State.INITIALIZED);
            Iterator it2 = ((ArrayList) c1899920zQp.b).iterator();
            while (it2.hasNext()) {
                c1899920zQp.a.addObserver((LifecycleObserver) it2.next());
            }
        }
        this.mViewDestroyed = false;
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.mCalled = true;
        dispatchOnSuperSceneSaveInstanceState(this, bundle, false);
        if (getArguments() != null) {
            bundle.putBoolean("bd-scene-nav:scene_argument_has", true);
            bundle.putBundle("bd-scene-nav:scene_argument", getArguments());
        } else {
            bundle.putBoolean("bd-scene-nav:scene_argument_has", false);
        }
        bundle.putString("bd-scene:scope_key", this.mScope.LIZIZ);
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.mView.saveHierarchyState(sparseArray);
        bundle.putSparseParcelableArray("bd-scene:views", sparseArray);
        View viewFindFocus = this.mView.findFocus();
        if (viewFindFocus != null && viewFindFocus.getId() != -1) {
            bundle.putInt("bd-scene:focusedViewId", viewFindFocus.getId());
        }
    }

    public final <T extends View> T requireViewById(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), i);
        if (t2 != null) {
            return t2;
        }
        try {
            throw new IllegalArgumentException(" " + getResources().getResourceName(i) + " view not found");
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sce.Scene", "requireViewById", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw new IllegalArgumentException(" " + i + " view not found");
        }
    }

    public void dispatchCreate(Bundle bundle) {
        String strLIZ;
        Scene scene = this.mParentScene;
        if (scene == null) {
            this.mScope = this.mRootScopeFactory.OU();
        } else {
            C2273611DsC scope = scene.getScope();
            scope.getClass();
            if (bundle != null) {
                strLIZ = bundle.getString("bd-scene:scope_key");
            } else {
                strLIZ = null;
            }
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = C2273611DsC.LIZ(this);
            }
            C2273611DsC c2273611DsC = (C2273611DsC) ((HashMap) scope.LIZLLL).get(strLIZ);
            if (c2273611DsC != null) {
                final Class<? extends Scene> cls = c2273611DsC.LIZJ;
                if (scope.LJFF && cls != null && cls != getClass()) {
                    C1984507jE.LIZ(new Runnable() { // from class: X.1Dt6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Scene buildScope() error, Scope type mismatch, request ");
                            sb.append(this.a.getClass().getName());
                            sb.append(" but get ");
                            sb.append(cls.getName());
                            throw new SceneInternalException(StringBuilderCache.release(sb));
                        }
                    });
                }
            } else {
                c2273611DsC = new C2273611DsC(scope, getClass(), strLIZ);
                ((HashMap) scope.LIZLLL).put(strLIZ, c2273611DsC);
            }
            this.mScope = c2273611DsC;
        }
        if (bundle != null && bundle.getBoolean("bd-scene-nav:scene_argument_has")) {
            Bundle bundle2 = bundle.getBundle("bd-scene-nav:scene_argument");
            if (bundle2 != null) {
                bundle2.setClassLoader(getClass().getClassLoader());
                setArguments(bundle2);
            } else {
                throw new IllegalStateException("can't get Scene arguments from savedInstanceState");
            }
        }
        this.mCalled = false;
        SavedStateRegistryController savedStateRegistryControllerCreate = SavedStateRegistryController.create(this);
        this.mSavedStateRegistryController = savedStateRegistryControllerCreate;
        savedStateRegistryControllerCreate.performRestore(bundle);
        dispatchOnPreSceneCreated(this, bundle, false);
        onCreate(bundle);
        if (this.mCalled) {
            dispatchOnSceneCreated(this, bundle, false);
            if (this.mIsSeparateCreateFromCreateView) {
                setState(State.CREATED);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene ");
        sb.append(this);
        sb.append(" did not call through to super.onCreate()");
        throw new SuperNotCalledException(StringBuilderCache.release(sb));
    }

    public void onViewCreated(View view, Bundle bundle) {
        this.mCalled = true;
        dispatchOnSuperSceneViewCreated(this, bundle, false);
    }

    public void dispatchOnPreSceneDestroyed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneDestroyed(scene, z2);
        }
    }

    public void dispatchOnPreScenePaused(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreScenePaused(scene, z2);
        }
    }

    public void dispatchOnPreSceneResumed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneResumed(scene, z2);
        }
    }

    public void dispatchOnPreSceneStarted(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneStarted(scene, z2);
        }
    }

    public void dispatchOnPreSceneStopped(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneStopped(scene, z2);
        }
    }

    public void dispatchOnPreSceneViewDestroyed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneViewDestroyed(scene, z2);
        }
    }

    public void dispatchOnSceneDestroyed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneDestroyed(scene, z2);
        }
    }

    public void dispatchOnScenePaused(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnScenePaused(scene, z2);
        }
    }

    public void dispatchOnSceneResumed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneResumed(scene, z2);
        }
    }

    public void dispatchOnSceneStarted(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneStarted(scene, z2);
        }
    }

    public void dispatchOnSceneStopped(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneStopped(scene, z2);
        }
    }

    public void dispatchOnSceneViewDestroyed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneViewDestroyed(scene, z2);
        }
    }

    public void dispatchOnSuperSceneDestroyed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneDestroyed(scene, z2);
        }
    }

    public void dispatchOnSuperScenePaused(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperScenePaused(scene, z2);
        }
    }

    public void dispatchOnSuperSceneResumed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneResumed(scene, z2);
        }
    }

    public void dispatchOnSuperSceneStarted(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneStarted(scene, z2);
        }
    }

    public void dispatchOnSuperSceneStopped(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneStopped(scene, z2);
        }
    }

    public void dispatchOnSuperSceneViewDestroyed(Scene scene, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneViewDestroyed(scene, z2);
        }
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public void dispatchCreateView(Bundle bundle, ViewGroup viewGroup) {
        if (this.mView == null) {
            View viewOnCreateView = onCreateView(getLayoutInflater(), viewGroup, bundle);
            if (viewOnCreateView != null) {
                if (!isViewOwnedByOutside() && viewOnCreateView.getParent() != null) {
                    throw new IllegalArgumentException("onCreateView returned view already has a parent. You must call removeView() on the view's parent first.");
                }
                viewOnCreateView.getId();
                Context contextRequireSceneContext = requireSceneContext();
                Context context = viewOnCreateView.getContext();
                if (context != contextRequireSceneContext && getTheme() != 0 && context.getSystemService(SCENE_SERVICE) != this) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Scene theme is not 0, but Scene view's context is incorrect, you should use getLayoutInflater() or requireSceneContext() to create view with theme instead, please check Scene ");
                    sb.append(getClass().toString());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                ViewTreeLifecycleOwner.LIZ(viewOnCreateView, this);
                ViewTreeViewModelStoreOwner.LIZ(viewOnCreateView, this);
                ViewTreeSavedStateRegistryOwner.LIZ(viewOnCreateView, this);
                viewOnCreateView.setTag(R.id.cvw, this);
                viewOnCreateView.setSaveFromParentEnabled(false);
                this.mView = viewOnCreateView;
                this.mCalled = false;
                dispatchOnPreSceneViewCreated(this, bundle, false);
                onViewCreated(this.mView, bundle);
                if (this.mCalled) {
                    dispatchOnSceneViewCreated(this, bundle, false);
                    setState(State.VIEW_CREATED);
                    return;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Scene ");
                    sb2.append(this);
                    sb2.append(" did not call through to super.onViewCreated()");
                    throw new SuperNotCalledException(StringBuilderCache.release(sb2));
                }
            }
            throw new IllegalArgumentException("onCreateView cant return null");
        }
        throw new IllegalArgumentException("Scene already call onCreateView");
    }

    public void dispatchOnPreSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneActivityCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnPreSceneCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnPreSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneSaveInstanceState(scene, bundle, z2);
        }
    }

    public void dispatchOnPreSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnPreSceneViewCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneActivityCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnSceneCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneSaveInstanceState(scene, bundle, z2);
        }
    }

    public void dispatchOnSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSceneViewCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnSuperSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneActivityCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnSuperSceneCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneCreated(scene, bundle, z2);
        }
    }

    public void dispatchOnSuperSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneSaveInstanceState(scene, bundle, z2);
        }
    }

    public void dispatchOnSuperSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        boolean z2;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            if (scene == this) {
                z2 = true;
            } else {
                z2 = false;
            }
            parentScene.dispatchOnSuperSceneViewCreated(scene, bundle, z2);
        }
    }
}
