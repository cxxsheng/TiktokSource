package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides;

import X.AbstractC1078480e3v;
import X.C1078470e3u;
import X.C1665740tL7;
import X.C1668510tPa;
import X.C1965607gB;
import X.C986903mi;
import X.RunnableC1668480tPX;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class Story2SlidesMobPresenter extends AbstractC1078480e3v {
    public FrameLayout n;
    public C1668510tPa o;
    public C1665740tL7 p;
    public boolean q;
    public RunnableC1668480tPX r;
    public long s = -1;

    @Override // X.AbstractC1078480e3v
    public final boolean W() {
        return true;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void photosPlayFinishEvent(C1965607gB event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind and aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", position = ");
        sb.append(this.g.LIZ());
        sb.append(", presenter hashcode = ");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        this.q = false;
        View view = this.e;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.r);
        }
    }

    public final boolean X(String str) {
        String aid;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk4);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        String aid;
        super.T(c1078470e3u);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind and aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", position = ");
        sb.append(this.g.LIZ());
        sb.append(", presenter hashcode = ");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.o = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
        this.p = (C1665740tL7) ViewModelProviders.of(fragment).get(C1665740tL7.class);
    }

    public final void Y(boolean z) {
        String aid;
        String requestId;
        if (this.q || this.j == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendVideoPlayFinishEvent and aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", byNewStrategy = ");
        sb.append(z);
        sb.append(", position = ");
        sb.append(this.g.LIZ());
        sb.append(", presenter hashcode = ");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        this.q = true;
        VideoPlayFinishEvent videoPlayFinishEvent = new VideoPlayFinishEvent();
        Aweme aweme2 = this.j;
        if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
            requestId = "";
        }
        videoPlayFinishEvent.LJLJJLL = requestId;
        String str = this.g.g;
        if (str == null) {
            str = "homepage_familiar";
        }
        videoPlayFinishEvent.LIZJ = str;
        videoPlayFinishEvent.LJJJJJ(this.j);
        videoPlayFinishEvent.LJIJJ(this.g.j, new String[0]);
        videoPlayFinishEvent.post();
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1665740tL7 c1665740tL7 = this.p;
        if (c1665740tL7 != null && (mutableLiveData6 = c1665740tL7.p) != null) {
            mutableLiveData6.observe(fragment, new C986903mi(new ALambdaS917S0100000_33(this, 221)));
        }
        C1668510tPa c1668510tPa = this.o;
        if (c1668510tPa != null && (mutableLiveData5 = c1668510tPa.B) != null) {
            mutableLiveData5.observe(fragment, new C986903mi(new ALambdaS917S0100000_33(this, 222)));
        }
        C1665740tL7 c1665740tL72 = this.p;
        if (c1665740tL72 != null && (mutableLiveData4 = c1665740tL72.n) != null) {
            mutableLiveData4.observe(fragment, new C986903mi(new ALambdaS917S0100000_33(this, 223)));
        }
        C1668510tPa c1668510tPa2 = this.o;
        if (c1668510tPa2 != null && (mutableLiveData3 = c1668510tPa2.u) != null) {
            mutableLiveData3.observe(fragment, new C986903mi(new ALambdaS917S0100000_33(this, 224)));
        }
        C1668510tPa c1668510tPa3 = this.o;
        if (c1668510tPa3 != null && (mutableLiveData2 = c1668510tPa3.y) != null) {
            mutableLiveData2.observe(fragment, new C986903mi(new ALambdaS917S0100000_33(this, 225)));
        }
        C1668510tPa c1668510tPa4 = this.o;
        if (c1668510tPa4 != null && (mutableLiveData = c1668510tPa4.z) != null) {
            mutableLiveData.observe(fragment, new C986903mi(new ALambdaS917S0100000_33(this, 226)));
        }
    }
}
