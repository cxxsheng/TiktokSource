package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress;

import X.C1025120cfr;
import X.C1669600tRL;
import X.C1669610tRM;
import X.C1669620tRN;
import X.InterfaceC1312030k8c;
import Y.ATListenerS635S0100000_29;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter;
import com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class MomentLongPressBasePresenter extends MomentSyncPresenter {
    public static final /* synthetic */ int B = 0;
    public final C1669610tRM A;
    public final LegacyParams n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public View r;
    public LongPressLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final int f8931t;
    public boolean u;
    public final C1669600tRL v;
    public final ATListenerS635S0100000_29 w;
    public final Lazy x;
    public final Lazy y;
    public final C1669620tRN z;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
    }

    public void b0(float f, float f2) {
    }

    public void c0() {
    }

    public View.OnTouchListener a0() {
        return this.w;
    }

    public final View Z() {
        if (this.o == R.id.pr2) {
            BaseFeedPlayerView feedPlayerView = this.d.getFeedPlayerAbility().getFeedPlayerView();
            if (feedPlayerView != null) {
                return feedPlayerView.getVideoView();
            }
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), this.o);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.s = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p23);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        LongPressLayout longPressLayout = this.s;
        if (longPressLayout != null) {
            longPressLayout.setListener(this.v);
        }
        LongPressLayout longPressLayout2 = this.s;
        if (longPressLayout2 != null) {
            longPressLayout2.setTapListener(this.n.LIZ);
        }
        LongPressLayout longPressLayout3 = this.s;
        if (longPressLayout3 != null) {
            longPressLayout3.setHighPriorityLongPressIntercept(this.A);
        }
        LongPressLayout longPressLayout4 = this.s;
        if (longPressLayout4 != null) {
            longPressLayout4.setOnLongPressFastSpeedListener((OnLongPressInterceptListener) this.x.getValue());
        }
        LongPressLayout longPressLayout5 = this.s;
        if (longPressLayout5 != null) {
            longPressLayout5.setOnLongPressSeekBarListener((OnLongPressInterceptListener) this.y.getValue());
        }
        LongPressLayout longPressLayout6 = this.s;
        if (longPressLayout6 != null) {
            longPressLayout6.setInterceptListener(this.z);
        }
        LongPressLayout longPressLayout7 = this.s;
        if (longPressLayout7 != null) {
            longPressLayout7.setOnUpListener(a0());
        }
        LongPressLayout longPressLayout8 = this.s;
        if (longPressLayout8 != null) {
            longPressLayout8.setTimeInterval(this.f8931t);
        }
        if (this.r == null) {
            this.r = Z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tRN] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tRM] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tRL] */
    public MomentLongPressBasePresenter(LegacyParams legacyParams, int i, boolean z, boolean z2) {
        super(0);
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.n = legacyParams;
        this.o = i;
        this.p = z;
        this.q = z2;
        this.f8931t = 300;
        this.v = new InterfaceC1312030k8c() { // from class: X.0tRL
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                MomentLongPressBasePresenter momentLongPressBasePresenter = this.LIZ;
                momentLongPressBasePresenter.u = true;
                Rect rect = new Rect();
                if (momentLongPressBasePresenter.r == null) {
                    momentLongPressBasePresenter.r = momentLongPressBasePresenter.Z();
                }
                View view = momentLongPressBasePresenter.r;
                int iLJIIJJI = 0;
                if (view != null && view.getGlobalVisibleRect(rect)) {
                    int i2 = (int) f;
                    int i3 = (int) f2;
                    if (momentLongPressBasePresenter.q) {
                        iLJIIJJI = C14HE.LJIIJJI();
                    }
                    if (rect.contains(i2, i3 + iLJIIJJI)) {
                        momentLongPressBasePresenter.b0(f, f2);
                        return;
                    }
                }
                if (!momentLongPressBasePresenter.p) {
                    return;
                }
                C1671330tU8 c1671330tU8 = C1671330tU8.LIZ;
                Context context = momentLongPressBasePresenter.getQContext().context();
                VideoItemParams videoItemParams = momentLongPressBasePresenter.d;
                Fragment fragment = videoItemParams.fragment;
                C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
                String eventType = videoItemParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                C1671340tU9 c1671340tU9 = new C1671340tU9(context, fragment, c1025120cfr, eventType, momentLongPressBasePresenter.d.LJJ(), "MomentLongPressBasePresenter", momentLongPressBasePresenter.d.LJI(), momentLongPressBasePresenter.d.getAweme(), f, f2, null, 9376);
                c1671330tU8.getClass();
                C1671330tU8.LIZ(c1671340tU9);
            }
        };
        this.w = new ATListenerS635S0100000_29(this, 3);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 181));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(91));
        this.z = new OnLongPressInterceptListener() { // from class: X.0tRN
            @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
            public final boolean onLongPressIntercept(float f, float f2) {
                return true;
            }
        };
        this.A = new OnLongPressInterceptListener() { // from class: X.0tRM
            @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
            public final boolean onLongPressIntercept(float f, float f2) {
                return false;
            }
        };
    }
}
