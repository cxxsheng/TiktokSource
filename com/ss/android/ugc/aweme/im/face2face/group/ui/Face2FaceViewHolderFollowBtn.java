package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.rebranding.NiceWidthTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fLightInteractionsViewModel;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FaceViewHolderFollowBtn extends FollowUserBtn {
    public int j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f10584m;
    public int n;

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getLayout() {
        return R.layout.__res_0x7f0d12f5;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getUnFollowBgResId() {
        return R.drawable.__res_0x7f0841e6;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getUnFollowTextColorResId() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public void setFollowButtonStyle(int i) {
    }

    public final int getClickedBgResIdInject() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getFollowedTextColorResId() {
        return this.f10584m;
    }

    public final int getFollowedTextColorResIdInject() {
        return this.f10584m;
    }

    public final int getMFollowRequestStatus() {
        return this.j;
    }

    private final F2fLightInteractionsViewModel getLightInteractionVM() {
        return (F2fLightInteractionsViewModel) this.k.getValue();
    }

    public final void setClickedBgResIdInject(int i) {
        this.n = i;
    }

    public final void setFollowedTextColorResIdInject(int i) {
        this.f10584m = i;
    }

    public final void setInGroup(boolean z) {
        this.l = z;
    }

    public final void setMFollowRequestStatus(int i) {
        this.j = i;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.Face2FaceViewHolderFollowBtn", "com_ss_android_ugc_aweme_im_face2face_group_ui_Face2FaceViewHolderFollowBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Face2FaceViewHolderFollowBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 419));
        this.f10584m = R.color.__res_0x7f060095;
        this.n = R.drawable.__res_0x7f0820cc;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        setVisibility(0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            setFollowButtonStyle(-1);
                            LJ(i, i2, this.j);
                            if (this.j == 1) {
                                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getUnFollowTextColorResId()));
                                this.a.setBackground(getResources().getDrawable(getUnFollowBgResId()));
                            } else {
                                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                                this.a.setBackground(getResources().getDrawable(this.n));
                            }
                        }
                    } else {
                        setVisibility(8);
                    }
                } else {
                    setFollowButtonStyle(-1);
                    LJ(i, i2, this.j);
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                    this.a.setBackground(getResources().getDrawable(this.n));
                }
            } else {
                setFollowButtonStyle(-1);
                LJ(i, i2, this.j);
                if (this.j == 1 && i2 == 0) {
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getUnFollowTextColorResId()));
                    this.a.setBackground(getResources().getDrawable(getUnFollowBgResId()));
                } else {
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                    this.a.setBackground(getResources().getDrawable(this.n));
                }
            }
        } else {
            setFollowButtonStyle(-1);
            LJ(i, i2, this.j);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getUnFollowTextColorResId()));
            this.a.setBackground(getResources().getDrawable(getUnFollowBgResId()));
        }
        this.b = i;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public final void LIZJ(Context context, AttributeSet attributeSet, int i) {
        super.LIZJ(context, attributeSet, i);
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            niceWidthTextView.a = null;
        }
        RoundCornerFrameLayout roundCornerFrameLayout = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wby);
        if (roundCornerFrameLayout != null) {
            roundCornerFrameLayout.setRadius(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe A[PHI: r0
      0x00fe: PHI (r0v36 java.lang.String) = (r0v35 java.lang.String), (r0v40 java.lang.String) binds: [B:46:0x00fb, B:38:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r8, int r9, int r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.face2face.group.ui.Face2FaceViewHolderFollowBtn.LJ(int, int, int):void");
    }
}
