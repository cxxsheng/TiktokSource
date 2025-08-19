package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import X.C0YYS;
import X.C2227308hI;
import X.C840820Wrt;
import X.InterfaceC880170YYa;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ForceDayNight;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.decoupling.service.PadBaseAbilityServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import defpackage.v2;

/* loaded from: classes15.dex */
public class AvatarImageWithVerify extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final InterfaceC880170YYa[] f8666m = {new C0YYS(), new InterfaceC880170YYa() { // from class: X.0YYW
        @Override // X.InterfaceC880170YYa
        public final void LIZJ(AvatarImageWithVerify avatarImageWithVerify) {
            avatarImageWithVerify.e.setVisibility(8);
        }

        @Override // X.InterfaceC880170YYa
        public final void LIZ(AvatarImageWithVerify avatarImageWithVerify, boolean z) {
            avatarImageWithVerify.e.setVisibility(0);
        }

        @Override // X.InterfaceC880170YYa
        public final boolean LIZIZ(AvatarImageWithVerify avatarImageWithVerify, UserVerify userVerify) {
            return !TextUtils.isEmpty(userVerify.getEnterpriseVerifyReason());
        }
    }, new InterfaceC880170YYa() { // from class: X.0YYZ
        @Override // X.InterfaceC880170YYa
        public final void LIZJ(AvatarImageWithVerify avatarImageWithVerify) {
            avatarImageWithVerify.d.setVisibility(8);
        }

        @Override // X.InterfaceC880170YYa
        public final void LIZ(AvatarImageWithVerify avatarImageWithVerify, boolean z) {
            avatarImageWithVerify.d.setVisibility(0);
        }

        @Override // X.InterfaceC880170YYa
        public final boolean LIZIZ(AvatarImageWithVerify avatarImageWithVerify, UserVerify userVerify) {
            if (userVerify.getVerificationType() != null && userVerify.getVerificationType().intValue() == 2) {
                return true;
            }
            return false;
        }
    }, new InterfaceC880170YYa() { // from class: X.0YYT
        @Override // X.InterfaceC880170YYa
        public final void LIZJ(AvatarImageWithVerify avatarImageWithVerify) {
            avatarImageWithVerify.f.setVisibility(8);
        }

        @Override // X.InterfaceC880170YYa
        public final void LIZ(AvatarImageWithVerify avatarImageWithVerify, boolean z) {
            if (z) {
                avatarImageWithVerify.f.setImageDrawable(avatarImageWithVerify.getResources().getDrawable(R.drawable.__res_0x7f0831de));
            }
            avatarImageWithVerify.f.setVisibility(0);
        }

        @Override // X.InterfaceC880170YYa
        public final boolean LIZIZ(AvatarImageWithVerify avatarImageWithVerify, UserVerify userVerify) {
            if (userVerify.getVerificationType() != null && userVerify.getVerificationType().intValue() == 3) {
                return true;
            }
            return false;
        }
    }, new InterfaceC880170YYa() { // from class: X.0YYU
        @Override // X.InterfaceC880170YYa
        public final void LIZJ(AvatarImageWithVerify avatarImageWithVerify) {
            avatarImageWithVerify.b.setVisibility(8);
        }

        @Override // X.InterfaceC880170YYa
        public final void LIZ(AvatarImageWithVerify avatarImageWithVerify, boolean z) {
            avatarImageWithVerify.b.setVisibility(0);
        }

        @Override // X.InterfaceC880170YYa
        public final boolean LIZIZ(AvatarImageWithVerify avatarImageWithVerify, UserVerify userVerify) {
            if (userVerify == null) {
                return false;
            }
            return !TextUtils.isEmpty(userVerify.getCustomVerify());
        }
    }, new InterfaceC880170YYa() { // from class: X.0YYV
        @Override // X.InterfaceC880170YYa
        public final void LIZJ(AvatarImageWithVerify avatarImageWithVerify) {
            avatarImageWithVerify.c.setVisibility(8);
        }

        @Override // X.InterfaceC880170YYa
        public final void LIZ(AvatarImageWithVerify avatarImageWithVerify, boolean z) {
            avatarImageWithVerify.c.setVisibility(0);
        }

        @Override // X.InterfaceC880170YYa
        public final boolean LIZIZ(AvatarImageWithVerify avatarImageWithVerify, UserVerify userVerify) {
            String customVerify;
            if (TextUtils.isEmpty(userVerify.getCustomVerify())) {
                customVerify = userVerify.getWeiboVerify();
            } else {
                customVerify = userVerify.getCustomVerify();
            }
            return !TextUtils.isEmpty(customVerify);
        }
    }};
    public SmartAvatarImageView a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public ImageView f;
    public ImageView g;
    public UserVerify h;
    public int i;
    public final int j;
    public int[] k;
    public ForceDayNight l;

    public AvatarImageWithVerify() {
        throw null;
    }

    public int getVerifyIconMarginEnd() {
        return -this.j;
    }

    public SmartAvatarImageView getAvatarImageView() {
        return this.a;
    }

    public int getVerifyIconSize() {
        return this.i;
    }

    public FrameLayout.LayoutParams getAvatarLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void LIZJ() {
        InterfaceC880170YYa[] interfaceC880170YYaArr = f8666m;
        int i = 0;
        do {
            interfaceC880170YYaArr[i].LIZJ(this);
            i++;
        } while (i < 6);
    }

    public void LIZ() {
        addView(this.a, getAvatarLayoutParams());
        addView(this.b, LIZIZ(getVerifyIconSize()));
        addView(this.c, LIZIZ(getVerifyIconSize()));
        addView(this.d, LIZIZ(getVerifyIconSize()));
        addView(this.e, LIZIZ(getVerifyIconSize()));
        addView(this.f, LIZIZ(getVerifyIconSize()));
        addView(this.g, LIZIZ(getVerifyIconSize()));
    }

    public final void LJ() {
        setPlaceHolder(R.color.__res_0x7f060040);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0600f2);
        float fDip2Px = UIUtils.dip2Px(getContext(), 0.5f);
        if (this.a.getHierarchy().getRoundingParams() != null) {
            this.a.getHierarchy().getRoundingParams().setBorderColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            this.a.getHierarchy().getRoundingParams().setBorderWidth(fDip2Px);
        }
        setFailureImage(R.drawable.ic_img_signin_defaultavatar);
    }

    public void LIZLLL() {
        this.a = new SmartAvatarImageView(getContext());
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        try {
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0831de));
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.ava1", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.b.setVisibility(8);
        ImageView imageView2 = new ImageView(getContext());
        this.c = imageView2;
        try {
            imageView2.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0831de));
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.ava1", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        this.c.setVisibility(8);
        ImageView imageView3 = new ImageView(getContext());
        this.d = imageView3;
        try {
            imageView3.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0831dd));
        } catch (Resources.NotFoundException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.ui.ava1", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        this.d.setVisibility(8);
        ImageView imageView4 = new ImageView(getContext());
        this.e = imageView4;
        try {
            imageView4.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0831db));
        } catch (Resources.NotFoundException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ba.ui.ava1", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        this.e.setVisibility(8);
        ImageView imageView5 = new ImageView(getContext());
        this.f = imageView5;
        try {
            imageView5.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0831dc));
        } catch (Resources.NotFoundException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ba.ui.ava1", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        this.f.setVisibility(8);
        ImageView imageView6 = new ImageView(getContext());
        this.g = imageView6;
        imageView6.setVisibility(8);
    }

    public void setRequestImgSize(int[] iArr) {
        this.k = iArr;
    }

    public void setUserData(UserVerify userVerify) {
        LJI(userVerify, null, false);
    }

    private void setFailureImage(int i) {
        this.a.getHierarchy().setFailureImage(i, ScalingUtils.ScaleType.CENTER_CROP);
    }

    public void setPlaceHolder(int i) {
        this.a.getHierarchy().setPlaceholderImage(i, ScalingUtils.ScaleType.CENTER_CROP);
    }

    public FrameLayout.LayoutParams LIZIZ(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 8388693;
        layoutParams.setMarginEnd(getVerifyIconMarginEnd());
        return layoutParams;
    }

    public final void LJFF(UrlModel urlModel) {
        setUserData(new UserVerify(urlModel, null, null, 1, null, null));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.ava1", "com_ss_android_ugc_aweme_base_ui_AvatarImageWithVerify_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setUserContentDescription(User user) {
        if (user != null) {
            StringBuilder sb = new StringBuilder("");
            if (!TextUtils.isEmpty(user.getNickname())) {
                sb.append(user.getNickname());
                int followerStatus = user.getFollowerStatus();
                if (followerStatus != 0) {
                    if (followerStatus != 1) {
                        if (followerStatus == 2) {
                            sb.append("双关好友");
                        }
                    } else {
                        sb.append("单关好友");
                    }
                } else {
                    sb.append("陌生用户");
                }
                setContentDescription(sb);
            }
        }
    }

    public void setVerifyIconSize(int i) {
        this.i = i;
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.getLayoutParams().width = this.i;
            this.f.getLayoutParams().height = this.i;
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.getLayoutParams().width = this.i;
            this.e.getLayoutParams().height = this.i;
        }
        ImageView imageView3 = this.d;
        if (imageView3 != null) {
            imageView3.getLayoutParams().width = this.i;
            this.d.getLayoutParams().height = this.i;
        }
        ImageView imageView4 = this.c;
        if (imageView4 != null) {
            imageView4.getLayoutParams().width = this.i;
            this.c.getLayoutParams().height = this.i;
        }
        ImageView imageView5 = this.b;
        if (imageView5 != null) {
            imageView5.getLayoutParams().width = this.i;
            this.b.getLayoutParams().height = this.i;
        }
        ImageView imageView6 = this.g;
        if (imageView6 != null) {
            imageView6.getLayoutParams().width = this.i;
            this.g.getLayoutParams().height = this.i;
        }
    }

    public AvatarImageWithVerify(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setUserData(UserVerify userVerify, boolean z) {
        LJI(userVerify, null, z);
    }

    public AvatarImageWithVerify(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = (int) UIUtils.dip2Px(C840820Wrt.LIZJ(), 16.0f);
        this.j = (int) UIUtils.dip2Px(C840820Wrt.LIZJ(), 2.0f);
        this.l = ForceDayNight.NONE;
        LIZLLL();
        LIZ();
    }

    public final void LJI(UserVerify userVerify, DummyImageDisplayListener dummyImageDisplayListener, boolean z) {
        if (userVerify != null && userVerify.equals(this.h)) {
            return;
        }
        int i = 0;
        if (!PadBaseAbilityServiceImpl.LIZJ().isInPadLandscapeMode()) {
            setClipChildren(false);
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).setClipChildren(false);
            }
        }
        this.h = userVerify;
        InterfaceC880170YYa[] interfaceC880170YYaArr = f8666m;
        if (userVerify == null) {
            this.a.setController(null);
            do {
                interfaceC880170YYaArr[i].LIZJ(this);
                i++;
            } while (i < 6);
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(userVerify.getAvatarThumb()));
        int[] iArr = this.k;
        if (iArr != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArr);
        }
        lightenImageRequestBuilderLoad.into(this.a);
        lightenImageRequestBuilderLoad.callerId("Avatar");
        lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
        if (userVerify.getUserCertInfo() != null) {
            if (new C0YYS().LIZIZ(this, userVerify)) {
                this.g.setVisibility(0);
                return;
            } else {
                this.g.setVisibility(8);
                return;
            }
        }
        boolean z2 = false;
        do {
            InterfaceC880170YYa interfaceC880170YYa = interfaceC880170YYaArr[i];
            if (!z2 && interfaceC880170YYa.LIZIZ(this, userVerify)) {
                interfaceC880170YYa.LIZ(this, z);
                z2 = true;
            } else {
                interfaceC880170YYa.LIZJ(this);
            }
            i++;
        } while (i < 6);
    }
}
