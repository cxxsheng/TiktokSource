package com.ss.android.ugc.aweme.album.preload;

import X.AbstractC673860QOn;
import X.C0QLV;
import X.C673850QOm;
import X.InterfaceC1017790cU2;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.performance.PreCreateViewManager;
import com.ss.android.ugc.aweme.album.settings.AlbumInflateViewOptimize;
import com.ss.android.ugc.aweme.album.settings.OpenOptimizeCreateAlbumView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreLoadCreateChooseVideoItemViewTask implements ITask, ByteXGenericLifecycleObserver {
    public final Activity a;
    public final Lifecycle b;
    public volatile boolean c;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.c = true;
        HashMap<Integer, List<View>> map = PreCreateViewManager.LIZ;
        synchronized (map) {
            map.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        AbstractC673860QOn abstractC673860QOn;
        ComponentCallbacks2 componentCallbacks2 = this.a;
        if (componentCallbacks2 instanceof C0QLV) {
            InterfaceC1017790cU2 inflater = ((C0QLV) componentCallbacks2).getInflater();
            if ((inflater instanceof AbstractC673860QOn) && (abstractC673860QOn = (AbstractC673860QOn) inflater) != null) {
                C673850QOm c673850QOmLJ = abstractC673860QOn.LJ();
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2e4f, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d201d, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d1d18, 3);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d1ee5, 1);
                if (((Boolean) AlbumInflateViewOptimize.LIZ.getValue()).booleanValue()) {
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d449e, 3);
                }
                c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
            }
        }
        if (this.c) {
            HashMap<Integer, List<View>> map = PreCreateViewManager.LIZ;
            synchronized (map) {
                map.clear();
            }
        } else {
            int iIntValue = ((Number) OpenOptimizeCreateAlbumView.LIZ.getValue()).intValue();
            if (iIntValue != 0) {
                System.currentTimeMillis();
                HashMap<Integer, List<View>> map2 = PreCreateViewManager.LIZ;
                PreCreateViewManager.LIZ(this.a, iIntValue);
            }
            ThreadUtilsKt.runOnMainThread(new ALambdaS847S0100000_16(this, 194));
        }
    }

    public PreLoadCreateChooseVideoItemViewTask(Activity activity, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = activity;
        this.b = lifecycle;
        ThreadUtilsKt.runOnMainThread(new ALambdaS847S0100000_16(this, 193));
    }
}
