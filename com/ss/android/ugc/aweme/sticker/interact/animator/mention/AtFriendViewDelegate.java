package com.ss.android.ugc.aweme.sticker.interact.animator.mention;

import X.C0XNL;
import X.C1383800m0N;
import X.C1383820m0P;
import X.C1385020m2L;
import X.C2046407tD;
import X.InterfaceC1385050m2O;
import X.InterfaceC1385060m2P;
import X.InterfaceC1385080m2R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AtFriendViewDelegate extends FrameLayout implements InterfaceC1385050m2O {
    public final boolean a;
    public C1385020m2L b;

    public final void LIZIZ() {
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.LIZJ();
    }

    private final View getAtFriendView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1385020m2L c1385020m2L = new C1385020m2L(context, this.a);
        this.b = c1385020m2L;
        return c1385020m2L;
    }

    public final void LIZJ() {
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        C1383820m0P c1383820m0P = c1385020m2L.i;
        c1383820m0P.getClass();
        c1383820m0P.f = String.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC1385050m2O
    public void setSelectedUser(User user) {
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.setSelectedUser(user);
    }

    @Override // X.InterfaceC1385050m2O
    public void setUseDarkStyle(boolean z) {
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.setUseDarkStyle(z);
    }

    public final void LJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.getClass();
        C1383800m0N c1383800m0N = c1385020m2L.h;
        c1383800m0N.getClass();
        c1383800m0N.g = enterFrom;
    }

    @Override // X.InterfaceC1385050m2O
    public void setAtFriendViewCallback(InterfaceC1385060m2P callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.setAtFriendViewCallback(callback);
    }

    @Override // X.InterfaceC1385050m2O
    public void setOnMentionShowListener(InterfaceC1385080m2R onMentionCanShowListener) {
        Intrinsics.checkNotNullParameter(onMentionCanShowListener, "onMentionCanShowListener");
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.setOnMentionShowListener(onMentionCanShowListener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.AtFriendViewDelegate", "com_ss_android_ugc_aweme_sticker_interact_animator_mention_AtFriendViewDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AtFriendViewDelegate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZLLL(User user, String str) {
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        c1385020m2L.setSelectedUser(user);
        if (str != null) {
            C1383820m0P c1383820m0P = c1385020m2L.i;
            c1383820m0P.getClass();
            c1383820m0P.c = str;
            if (!TextUtils.isEmpty(str)) {
                if (c1385020m2L.getMSummonFriendSearchPresenter().LIZIZ == 0) {
                    c1385020m2L.getMSummonFriendSearchPresenter().LIZIZ = c1385020m2L;
                }
                c1385020m2L.LIZLLL(0);
                if (c1385020m2L.i.b != null && (!r0.isEmpty())) {
                    c1385020m2L.i.b = CollectionsKt__CollectionsKt.emptyList();
                }
                if (c1385020m2L.i.a != null && (!r0.isEmpty())) {
                    c1385020m2L.i.a = CollectionsKt__CollectionsKt.emptyList();
                }
                c1385020m2L.i.notifyDataSetChanged();
                ((LinkedHashMap) C2046407tD.LIZ).clear();
                List<? extends SummonFriendItem> list = c1385020m2L.i.b;
                AtFriendsViewModel atFriendsViewModel = c1385020m2L.c;
                atFriendsViewModel.getClass();
                atFriendsViewModel.LIZIZ = str;
                c1385020m2L.getMSummonFriendSearchPresenter().LIZ(Boolean.TRUE, str, list);
                return;
            }
            c1385020m2L.LIZJ();
        }
    }

    public final void LIZ(String str, String str2, TrackingContext trackingContext) {
        C1385020m2L c1385020m2L = this.b;
        if (c1385020m2L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            c1385020m2L = null;
        }
        C1383800m0N c1383800m0N = c1385020m2L.h;
        c1383800m0N.e = str;
        c1383800m0N.f = str2;
        c1383800m0N.d = trackingContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtFriendViewDelegate(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        addView(getAtFriendView());
    }
}
