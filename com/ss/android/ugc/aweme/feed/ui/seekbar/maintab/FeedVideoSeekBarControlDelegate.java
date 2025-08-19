package com.ss.android.ugc.aweme.feed.ui.seekbar.maintab;

import X.C03C9;
import X.C09DU;
import X.C1277010jE8;
import X.C1671620tUb;
import X.C1679660thZ;
import X.C1681480tkV;
import X.C1681560tkd;
import X.C1681570tke;
import X.C217900ly;
import X.C800620VMb;
import X.C818850VxY;
import Y.AObserverS397S0200000_33;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.nunki.SeekBarInitDegradeAB;
import com.ss.android.ugc.aweme.nunki.SeekBarInitDegradeForAllAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class FeedVideoSeekBarControlDelegate {
    public final C1671620tUb LIZ;
    public VideoSeekBarControlV1 LIZIZ;
    public C1679660thZ LIZJ;
    public C1681480tkV LIZLLL;

    public final void LIZIZ() {
        boolean z = C217900ly.LIZ;
        if (C217900ly.LIZ) {
            EventBusWrapper.unregister(this);
        }
        VideoSeekBarControlV1 videoSeekBarControlV1 = this.LIZIZ;
        if (videoSeekBarControlV1 != null) {
            videoSeekBarControlV1.onDestroy();
        }
    }

    @Subscribe
    public final void onFullFeedFragmentLifeCycleEvent(C1679660thZ event) {
        boolean z;
        String eventType;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullFeedFragmentLifeCycleEvent,seekBarControlV1 = ");
        if (this.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", event = ");
        IBaseListFragmentPanel iBaseListFragmentPanel = event.LIZJ;
        String canonicalName = null;
        if (iBaseListFragmentPanel != null) {
            eventType = iBaseListFragmentPanel.getEventType();
        } else {
            eventType = null;
        }
        sb.append(eventType);
        sb.append(',');
        sb.append(event.LIZ);
        sb.append(',');
        IBaseListFragmentPanel iBaseListFragmentPanel2 = event.LIZJ;
        if (iBaseListFragmentPanel2 != null) {
            canonicalName = iBaseListFragmentPanel2.getClass().getCanonicalName();
        }
        sb.append(canonicalName);
        StringBuilderCache.release(sb);
        this.LIZJ = event;
        VideoSeekBarControlV1 videoSeekBarControlV1 = this.LIZIZ;
        if (videoSeekBarControlV1 != null) {
            videoSeekBarControlV1.onFullFeedFragmentLifeCycleEvent(event);
        }
    }

    @Subscribe(sticky = true)
    public final void onFullFeedVideoChangeEvent(C1681480tkV event) {
        boolean z;
        VideoSeekBarControlV1 videoSeekBarControlV1;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullFeedVideoChangeEvent, seekBarControlV1 = ");
        if (this.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", event = et:");
        sb.append(event.LIZIZ);
        sb.append(",aid:");
        Aweme aweme = event.LIZ;
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", panel:");
        sb.append(event.LIZLLL.getClass().getCanonicalName());
        StringBuilderCache.release(sb);
        C1679660thZ c1679660thZ = this.LIZJ;
        if (c1679660thZ == null || Intrinsics.areEqual(event.LIZLLL, c1679660thZ.LIZJ)) {
            this.LIZLLL = event;
        }
        if (this.LIZIZ != null && (videoSeekBarControlV1 = this.LIZIZ) != null) {
            videoSeekBarControlV1.onFullFeedVideoChangeEvent(event);
        }
    }

    public FeedVideoSeekBarControlDelegate(C1671620tUb p) throws Throwable {
        FragmentActivity fragmentActivityAsFragmentActivity;
        C09DU c09duLIZ;
        Intrinsics.checkNotNullParameter(p, "p");
        this.LIZ = p;
        if (((Boolean) SeekBarInitDegradeForAllAB.LIZ.getValue()).booleanValue()) {
            BizDegradeStrategy.LIZLLL("seekbar_delegate_init", new ALambdaS864S0100000_33(this, 448));
        } else if (((Boolean) SeekBarInitDegradeAB.LIZ.getValue()).booleanValue()) {
            ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(this, 449);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                if (!C800620VMb.LIZ()) {
                    aLambdaS864S0100000_33.invoke();
                } else {
                    C1277010jE8.LIZLLL(aLambdaS864S0100000_33, new ALambdaS209S1100000_33("seekbar_delegate_init", aLambdaS864S0100000_33, 17));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS864S0100000_33.invoke();
            }
        } else {
            LIZ(false);
        }
        if (C217900ly.LIZ) {
            Context context = p.LIZ.getContext();
            if (context != null && (fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context)) != null && (c09duLIZ = C03C9.LIZ(fragmentActivityAsFragmentActivity)) != null) {
                c09duLIZ.a.observe(fragmentActivityAsFragmentActivity, new AObserverS397S0200000_33(this, c09duLIZ, 8), true);
            }
            EventBusWrapper.register(this);
        }
    }

    public final void LIZ(boolean z) {
        VideoSeekBarControlV1 videoSeekBarControlV1;
        String str;
        String aid;
        IBaseListFragmentPanel iBaseListFragmentPanel;
        Aweme aweme;
        String eventType;
        Integer numValueOf;
        String canonicalName;
        IBaseListFragmentPanel iBaseListFragmentPanel2;
        IBaseListFragmentPanel iBaseListFragmentPanel3;
        if (this.LIZIZ == null) {
            if (C217900ly.LIZ) {
                this.LIZIZ = new C1681570tke(this.LIZ);
                String canonicalName2 = null;
                if (this.LIZJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lifeCycleEvent != null, event = ");
                    C1679660thZ c1679660thZ = this.LIZJ;
                    if (c1679660thZ != null && (iBaseListFragmentPanel3 = c1679660thZ.LIZJ) != null) {
                        eventType = iBaseListFragmentPanel3.getEventType();
                    } else {
                        eventType = null;
                    }
                    sb.append(eventType);
                    sb.append(',');
                    C1679660thZ c1679660thZ2 = this.LIZJ;
                    if (c1679660thZ2 != null) {
                        numValueOf = Integer.valueOf(c1679660thZ2.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(',');
                    C1679660thZ c1679660thZ3 = this.LIZJ;
                    if (c1679660thZ3 != null && (iBaseListFragmentPanel2 = c1679660thZ3.LIZJ) != null) {
                        canonicalName = iBaseListFragmentPanel2.getClass().getCanonicalName();
                    } else {
                        canonicalName = null;
                    }
                    sb.append(canonicalName);
                    StringBuilderCache.release(sb);
                    VideoSeekBarControlV1 videoSeekBarControlV12 = this.LIZIZ;
                    if (videoSeekBarControlV12 != null) {
                        C1679660thZ c1679660thZ4 = this.LIZJ;
                        Intrinsics.checkNotNull(c1679660thZ4);
                        videoSeekBarControlV12.onFullFeedFragmentLifeCycleEvent(c1679660thZ4);
                    }
                }
                if (this.LIZLLL != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("videoChangeEvent != null, event = et:");
                    C1681480tkV c1681480tkV = this.LIZLLL;
                    if (c1681480tkV != null) {
                        str = c1681480tkV.LIZIZ;
                    } else {
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append(",aid:");
                    C1681480tkV c1681480tkV2 = this.LIZLLL;
                    if (c1681480tkV2 != null && (aweme = c1681480tkV2.LIZ) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb2.append(aid);
                    sb2.append(", panel:");
                    C1681480tkV c1681480tkV3 = this.LIZLLL;
                    if (c1681480tkV3 != null && (iBaseListFragmentPanel = c1681480tkV3.LIZLLL) != null) {
                        canonicalName2 = iBaseListFragmentPanel.getClass().getCanonicalName();
                    }
                    sb2.append(canonicalName2);
                    StringBuilderCache.release(sb2);
                    VideoSeekBarControlV1 videoSeekBarControlV13 = this.LIZIZ;
                    if (videoSeekBarControlV13 != null) {
                        C1681480tkV c1681480tkV4 = this.LIZLLL;
                        Intrinsics.checkNotNull(c1681480tkV4);
                        videoSeekBarControlV13.onFullFeedVideoChangeEvent(c1681480tkV4);
                    }
                }
            } else {
                this.LIZIZ = new C1681560tkd(this.LIZ);
            }
            if (z && (videoSeekBarControlV1 = this.LIZIZ) != null) {
                videoSeekBarControlV1.LJJJI(true);
            }
        }
    }
}
