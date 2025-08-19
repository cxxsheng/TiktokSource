package com.ss.android.ugc.aweme.national_task_impl.presenter;

import X.C0LMZ;
import X.C1801670wsM;
import X.C19E6;
import X.C19X1;
import X.C19X2;
import X.C19X3;
import X.C21594919Wm;
import X.C21595419Wr;
import X.C21595519Ws;
import X.C21595819Wv;
import X.C21596019Wx;
import Y.ACallableS137S0200000_44;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.aweme.video.IPlayerInfoProvider;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MissionVideoVisitPresenter implements C0LMZ, C19X2, ByteXGenericLifecycleObserver {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final Lazy e;
    public long f;
    public int g;
    public final C21595519Ws h;
    public final C21595819Wv i;

    @Override // X.C0LMZ
    public final void LIZ() {
        this.g = 0;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0LMZ
    public final void LIZLLL() {
        C21595519Ws c21595519Ws = this.h;
        if (c21595519Ws == null || c21595519Ws.d) {
            return;
        }
        c21595519Ws.LIZ();
    }

    @Override // X.C0LMZ
    public final void LJ() {
        C21595519Ws c21595519Ws = this.h;
        if (c21595519Ws != null && c21595519Ws.d) {
            return;
        }
        C21594919Wm.LIZJ();
    }

    @Override // X.C0LMZ
    public final void onActivityPause() {
        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
        C21595419Wr.LJFF.decrementAndGet();
        C21595519Ws c21595519Ws = this.h;
        if (c21595519Ws != null) {
            c21595519Ws.f = false;
            c21595519Ws.g = null;
        }
    }

    @Override // X.C0LMZ
    public final void onActivityResume() {
        C21596019Wx c21596019Wx = C21595419Wr.LIZ;
        C21595419Wr.LJFF.incrementAndGet();
        C21595519Ws c21595519Ws = this.h;
        if (c21595519Ws != null) {
            c21595519Ws.f = true;
            c21595519Ws.g = this.i;
        }
    }

    @Override // X.C19X2
    public void onDispatchTouchEvent(C19X1 ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C21595519Ws c21595519Ws = this.h;
        if (c21595519Ws != null) {
            c21595519Ws.onDispatchTouchEvent(ev);
        }
    }

    @Override // X.C0LMZ
    public final void LIZIZ(String itemId) {
        C1801670wsM c1801670wsMLIZLLL;
        int watchedDuration;
        String str;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.g++;
        if (Intrinsics.areEqual(this.a, "profile") && !this.c) {
            long duration = ((IPlayerInfoProvider) this.e.getValue()).getDuration();
            if (duration <= 0 || (c1801670wsMLIZLLL = C21595419Wr.LIZLLL("550")) == null) {
                return;
            }
            ISimPlayer iSimPlayerLLIIJLIL = ((IPlayerManager) this.e.getValue()).LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                watchedDuration = videoInfoProvider.getWatchedDuration();
                if (watchedDuration < 0) {
                    String str2 = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hit video player error, ");
                    sb.append(watchedDuration);
                    sb.append("， ");
                    sb.append(duration);
                    AdALogHelper.LIZJ(str2, StringBuilderCache.release(sb));
                }
            } else {
                watchedDuration = 0;
            }
            if ((watchedDuration * 1.0f) / duration >= 0.9f || watchedDuration < 0) {
                String str3 = this.d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportVideoFinishEvent, ");
                sb2.append(itemId);
                AdALogHelper.LIZJ(str3, StringBuilderCache.release(sb2));
                LightMissionNetApi.LightMissionApi lightMissionApi = LightMissionNetApi.LIZ;
                C21596019Wx c21596019Wx = C21595419Wr.LIZ;
                if (c21596019Wx != null) {
                    str = c21596019Wx.LIZ;
                } else {
                    str = null;
                }
                String str4 = "";
                if (str == null) {
                    str = "";
                }
                String str5 = c1801670wsMLIZLLL.LIZIZ;
                if (str5 != null) {
                    str4 = str5;
                }
                Task.callInBackground(new ACallableS137S0200000_44(new C19E6(1, str, str4, this.b, itemId, null, Integer.valueOf(c1801670wsMLIZLLL.LIZJ)), null, 10));
            }
        }
    }

    @Override // X.C0LMZ
    public final void LIZJ(String str, String str2) {
        if (this.f <= 0 || System.currentTimeMillis() - this.f > 500) {
            C21595519Ws c21595519Ws = this.h;
            if (c21595519Ws != null && c21595519Ws.d) {
                return;
            }
            this.f = System.currentTimeMillis();
            C21594919Wm.LIZ();
            if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str, str2)) {
                LJ();
                this.g = 0;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.19Wv, X.19X3] */
    public MissionVideoVisitPresenter(String sourcePageType, String businessId, boolean z) {
        Intrinsics.checkNotNullParameter(sourcePageType, "sourcePageType");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.a = sourcePageType;
        this.b = businessId;
        this.c = z;
        this.d = "MissionVideoVisitPresenter";
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(431));
        ?? r2 = new C19X3() { // from class: X.19Wv
            @Override // X.C19X3
            public final int LIZ() {
                return this.LIZ.g;
            }

            @Override // X.C19X3
            public final boolean isPaused() {
                ISimPlayer.IPlayState playState;
                ISimPlayer iSimPlayerLLIIJLIL = ((IPlayerManager) this.LIZ.e.getValue()).LLIIJLIL();
                if (iSimPlayerLLIIJLIL != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null) {
                    return playState.isPaused();
                }
                return false;
            }
        };
        this.i = r2;
        C21595519Ws c21595519Ws = C21595419Wr.LJ;
        this.h = c21595519Ws;
        if (c21595519Ws != null) {
            c21595519Ws.f = true;
            c21595519Ws.g = r2;
        }
    }
}
