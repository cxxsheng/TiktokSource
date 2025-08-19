package com.bytedance.scene;

import X.C2273811DsW;
import X.InterfaceC2273601DsB;
import X.InterfaceC2273741DsP;
import X.InterfaceC2273751DsQ;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.exceptions.OnSaveInstanceStateMethodMissingException;

/* loaded from: classes46.dex */
public final class SceneLifecycleManager<T extends Scene & InterfaceC2273751DsQ> {
    public T LIZ;
    public SceneLifecycleManagerState LIZIZ = SceneLifecycleManagerState.NONE;
    public boolean LIZJ;
    public InterfaceC2273741DsP LIZLLL;
    public boolean LJ;

    public enum SceneLifecycleManagerState {
        NONE,
        ACTIVITY_CREATED,
        START,
        RESUME,
        PAUSE,
        STOP
    }

    public final void LIZJ() {
        if (this.LIZIZ == SceneLifecycleManagerState.RESUME) {
            this.LIZIZ = SceneLifecycleManagerState.PAUSE;
            this.LIZ.dispatchPause();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onResume() first, current state ");
            sb.append(this.LIZIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public final void LIZLLL() {
        SceneLifecycleManagerState sceneLifecycleManagerState = this.LIZIZ;
        if (sceneLifecycleManagerState != SceneLifecycleManagerState.START && sceneLifecycleManagerState != SceneLifecycleManagerState.PAUSE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onStart() or onPause() first, current state ");
            sb.append(this.LIZIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.LIZIZ = SceneLifecycleManagerState.RESUME;
        this.LIZ.dispatchResume();
        this.LJ = false;
    }

    public final void LJ() {
        SceneLifecycleManagerState sceneLifecycleManagerState = this.LIZIZ;
        if (sceneLifecycleManagerState != SceneLifecycleManagerState.ACTIVITY_CREATED && sceneLifecycleManagerState != SceneLifecycleManagerState.STOP) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onActivityCreated() or onStop() first, current state ");
            sb.append(this.LIZIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.LIZIZ = SceneLifecycleManagerState.START;
        this.LIZ.dispatchStart();
        this.LJ = false;
    }

    public final void LJFF() {
        SceneLifecycleManagerState sceneLifecycleManagerState = this.LIZIZ;
        if (sceneLifecycleManagerState != SceneLifecycleManagerState.PAUSE && sceneLifecycleManagerState != SceneLifecycleManagerState.START) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onPause() or onStart() first, current state ");
            sb.append(this.LIZIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.LIZIZ = SceneLifecycleManagerState.STOP;
        this.LIZ.dispatchStop();
    }

    public final void LIZIZ() {
        SceneLifecycleManagerState sceneLifecycleManagerState = this.LIZIZ;
        if (sceneLifecycleManagerState != SceneLifecycleManagerState.STOP && sceneLifecycleManagerState != SceneLifecycleManagerState.ACTIVITY_CREATED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onStop() or onActivityCreated() first, current state ");
            sb.append(this.LIZIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.LIZIZ = SceneLifecycleManagerState.NONE;
        this.LIZ.dispatchDestroyView();
        this.LIZ.dispatchDestroy();
        this.LIZ.dispatchDetachScene();
        Activity activityRequireActivity = this.LIZ.requireActivity();
        this.LIZ.dispatchDetachActivity();
        this.LIZ.setRootScopeFactory(null);
        InterfaceC2273741DsP interfaceC2273741DsP = this.LIZLLL;
        if (interfaceC2273741DsP != null) {
            if (this.LIZJ) {
                if (!this.LJ) {
                    interfaceC2273741DsP.onClear();
                } else if (activityRequireActivity.isFinishing()) {
                    this.LIZLLL.onClear();
                }
            }
            this.LIZLLL = null;
        }
        this.LIZ = null;
    }

    public final void LIZ(Activity activity, ViewGroup viewGroup, T t2, InterfaceC2273601DsB interfaceC2273601DsB, InterfaceC2273741DsP interfaceC2273741DsP, boolean z, Bundle bundle) {
        InterfaceC2273741DsP interfaceC2273741DsP2;
        if (this.LIZIZ == SceneLifecycleManagerState.NONE) {
            C2273811DsW.LJI(activity, "activity can't be null");
            C2273811DsW.LJI(viewGroup, "viewGroup can't be null");
            C2273811DsW.LJI(t2, "scene can't be null");
            C2273811DsW.LJI(interfaceC2273601DsB, "rootScopeFactory can't be null");
            State state = t2.getState();
            State state2 = State.NONE;
            if (state == state2) {
                this.LIZJ = z;
                if (!z && bundle != null) {
                    throw new IllegalArgumentException("savedInstanceState should be null when not support restore");
                }
                this.LIZLLL = interfaceC2273741DsP;
                this.LIZIZ = SceneLifecycleManagerState.ACTIVITY_CREATED;
                this.LJ = false;
                this.LIZ = t2;
                if (!z) {
                    t2.disableSupportRestore();
                }
                this.LIZ.setRootScopeFactory(interfaceC2273601DsB);
                this.LIZ.dispatchAttachActivity(activity);
                this.LIZ.dispatchAttachScene(null);
                if (bundle != null && (((interfaceC2273741DsP2 = this.LIZLLL) == null || (bundle = interfaceC2273741DsP2.LIZIZ(bundle)) != null) && !bundle.getBoolean("SceneLifecycleManager_onSaveInstanceState_TAG"))) {
                    throw new OnSaveInstanceStateMethodMissingException("savedInstanceState argument is not null, but previous onSaveInstanceState() is missing");
                }
                this.LIZ.dispatchCreate(bundle);
                this.LIZ.dispatchCreateView(bundle, viewGroup);
                viewGroup.addView(this.LIZ.requireView(), new ViewGroup.LayoutParams(-1, -1));
                this.LIZ.dispatchActivityCreated(bundle);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scene state must be ");
            sb.append(state2.name);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invoke onDestroyView() first, current state ");
        sb2.append(this.LIZIZ.toString());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }
}
