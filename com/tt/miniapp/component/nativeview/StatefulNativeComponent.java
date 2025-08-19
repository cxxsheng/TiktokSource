package com.tt.miniapp.component.nativeview;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class StatefulNativeComponent extends BaseAppComponent implements ByteXGenericLifecycleObserver {
    public Lifecycle pageLifecycle;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPagePause(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_STOP) {
            onPageStop(lifecycleOwner);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onViewCreated() {
        Lifecycle lifecycle;
        AppbrandSinglePage page = getPage();
        if (page != null) {
            lifecycle = page.getLifecycle();
        } else {
            lifecycle = null;
        }
        this.pageLifecycle = lifecycle;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        Lifecycle lifecycle = this.pageLifecycle;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatefulNativeComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onPageStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }
}
