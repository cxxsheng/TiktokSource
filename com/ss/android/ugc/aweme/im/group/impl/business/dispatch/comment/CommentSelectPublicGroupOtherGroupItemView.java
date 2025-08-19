package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment;

import X.C0XNL;
import X.C1056600dUd;
import X.C1830460xcn;
import X.C1835430xko;
import X.C1838770xqC;
import Y.ACListenerS48S0200000_36;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class CommentSelectPublicGroupOtherGroupItemView extends ConstraintLayout {
    public C1056600dUd a;
    public final ViewGroup b;
    public final DuxTextView c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentSelectPublicGroupOtherGroupItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C1056600dUd getP() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f A[PHI: r2
      0x001f: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:14:0x001d, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1() {
        /*
            r4 = this;
            boolean r0 = r4.g
            if (r0 == 0) goto L5
            return
        L5:
            boolean r0 = r4.f
            if (r0 == 0) goto L2b
            boolean r0 = r4.e
            if (r0 == 0) goto L2b
            r0 = 1
            r4.g = r0
            java.lang.String r0 = X.C1848800y6N.LIZ
            X.0dUd r0 = r4.a
            java.lang.String r3 = ""
            if (r0 == 0) goto L1c
            java.lang.String r2 = r0.LIZ
            if (r2 != 0) goto L1f
        L1c:
            r2 = r3
            if (r0 == 0) goto L24
        L1f:
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L24
            r3 = r0
        L24:
            java.lang.String r1 = "show"
            java.lang.String r0 = r4.d
            X.C1848800y6N.LJJLJLI(r2, r3, r1, r0)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView.D1():void");
    }

    public final void setP(C1056600dUd c1056600dUd) {
        this.a = c1056600dUd;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.com4.CommentSelectPublicGroupOtherGroupItemView", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_comment_CommentSelectPublicGroupOtherGroupItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onRefreshEvent(C1830460xcn c1830460xcn) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = null;
        if (c1830460xcn != null) {
            str = c1830460xcn.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, RefreshFrom.CREATE_GROUP.getValue())) {
            if (c1830460xcn != null) {
                str2 = c1830460xcn.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, RefreshFrom.EXIT_GROUP.getValue())) {
                if (c1830460xcn != null) {
                    str3 = c1830460xcn.LIZ;
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, RefreshFrom.DISSOLVE_GROUP.getValue())) {
                    if (c1830460xcn != null) {
                        str4 = c1830460xcn.LIZ;
                    } else {
                        str4 = null;
                    }
                    if (!Intrinsics.areEqual(str4, RefreshFrom.CREATE_FANS_GROUP.getValue())) {
                        if (c1830460xcn != null) {
                            str5 = c1830460xcn.LIZ;
                        } else {
                            str5 = null;
                        }
                        if (!Intrinsics.areEqual(str5, RefreshFrom.CREATE_INTEREST_GROUP.getValue())) {
                            if (c1830460xcn != null) {
                                str6 = c1830460xcn.LIZ;
                            }
                            if (!Intrinsics.areEqual(str6, RefreshFrom.SOCIAL_TO_PUBLIC.getValue())) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        MapModeKtxKt.runOnUiThread(this, 1000L, new ALambdaS867S0100000_36(this, 315));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CommentSelectPublicGroupOtherGroupItemView(Context context, AttributeSet attributeSet, C1056600dUd c1056600dUd, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        c1056600dUd = (i & 8) != 0 ? null : c1056600dUd;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = c1056600dUd;
        this.d = "";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a05, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.count);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        viewGroup.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS48S0200000_36(this, context, 8));
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LJII(new ALambdaS920S0100000_36(this, 179));
    }
}
