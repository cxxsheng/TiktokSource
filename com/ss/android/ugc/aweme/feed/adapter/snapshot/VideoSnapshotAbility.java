package com.ss.android.ugc.aweme.feed.adapter.snapshot;

import X.InterfaceC21587719Ts;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.VideoSnapshotExp;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoSnapshotAbility {
    public static boolean LJII = true;
    public final Fragment LIZ;
    public final String LIZIZ;
    public final AbstractFeedAdapter LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final List<Runnable> LJI;

    public final void LIZ(int i) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            int i2 = this.LIZLLL;
            if (i2 == i) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append(":  ");
            sb.append(i);
            Log.d("XXCP", StringBuilderCache.release(sb));
            this.LIZLLL = i;
            if (i2 == 2) {
                Iterator<Runnable> it = this.LJI.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                ((ArrayList) this.LJI).clear();
                this.LIZJ.notifyDataSetChanged();
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tYR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tYX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C2399771IqC.e) {
                                    OnUIPlayListener onUIPlayListener = C2399771IqC.c;
                                    if (onUIPlayListener != null) {
                                        Iterator it2 = ((ArrayList) C2399771IqC.b).iterator();
                                        while (it2.hasNext()) {
                                            ((InterfaceC1674070tYY) it2.next()).onEvent(onUIPlayListener);
                                        }
                                    }
                                    ((ArrayList) C2399771IqC.b).clear();
                                    C2399771IqC.e = true;
                                    if (onUIPlayListener != null) {
                                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).setOnUIPlayListener(onUIPlayListener);
                                    }
                                }
                                VideoSnapshotExp.LIZIZ = null;
                            }
                        });
                    }
                });
            }
            if (i == 2) {
                View view = this.LIZJ.K;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.VerticalViewPager");
                ((VerticalViewPager) view).LJIIJJI(new InterfaceC21587719Ts() { // from class: X.0tYO
                    @Override // X.InterfaceC21587719Ts
                    public final void onTouch(MotionEvent motionEvent) {
                        VideoSnapshotAbility videoSnapshotAbility = this.a;
                        if (videoSnapshotAbility.LIZLLL == 2) {
                            videoSnapshotAbility.LIZ(1);
                        }
                    }
                });
                return;
            }
            return;
        }
        "must be call in main thread".toString();
        throw new IllegalArgumentException("must be call in main thread");
    }

    public VideoSnapshotAbility(Fragment fragment, String eventType, AbstractFeedAdapter adapter) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = fragment;
        this.LIZIZ = eventType;
        this.LIZJ = adapter;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(220));
        this.LJI = new ArrayList();
    }
}
