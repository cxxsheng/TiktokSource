package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C1621630sBy;
import X.C286290B3w;
import X.C946830ada;
import X.C952260amL;
import Y.ARunnableS344S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LIVE_DRAWER_COVER_STYLE;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveHashTagInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class LiveCoverOptView extends FrameLayout {
    public static final /* synthetic */ int r = 0;
    public HSImageView a;
    public HSImageView b;
    public HSImageView c;
    public TextView d;
    public HSImageView e;
    public HSImageView f;
    public ViewGroup g;
    public TextView h;
    public TextView i;
    public ViewGroup j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f6940m;
    public ViewGroup n;
    public int o;
    public boolean p;
    public ARunnableS344S0100000_6 q;

    public String getFrom() {
        return "";
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d3c9c;
    }

    public int getStyle() {
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public int getDrawCoverStyle() {
        return LIVE_DRAWER_COVER_STYLE.INSTANCE.getValue().intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.q);
        this.q = null;
    }

    public final void LIZ() {
        float f;
        HSImageView hSImageView = this.f;
        int iLIZJ = C1621630sBy.LIZJ(16.0f);
        int iLIZJ2 = C1621630sBy.LIZJ(16.0f);
        if (hSImageView != null) {
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            layoutParams.width = iLIZJ;
            layoutParams.height = iLIZJ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
        }
        if (getLayoutId() == R.layout.__res_0x7f0d3c9c) {
            f = 10.0f;
        } else {
            f = 12.0f;
        }
        TextView textView = this.d;
        int iLIZJ3 = C1621630sBy.LIZJ(14.0f);
        if (textView != null) {
            textView.setTextSize(1, f);
            LIZIZ(iLIZJ3, textView);
        }
        TextView textView2 = this.k;
        int iLIZJ4 = C1621630sBy.LIZJ(17.0f);
        if (textView2 != null) {
            textView2.setTextSize(1, 12.0f);
            LIZIZ(iLIZJ4, textView2);
        }
        LIZIZ(C1621630sBy.LIZJ(16.0f), this.a);
        TextView textView3 = this.i;
        int iLIZJ5 = C1621630sBy.LIZJ(17.0f);
        if (textView3 != null) {
            textView3.setTextSize(1, 12.0f);
            LIZIZ(iLIZJ5, textView3);
        }
        LIZIZ(C1621630sBy.LIZJ(16.0f), this.b);
        LIZIZ(C1621630sBy.LIZJ(16.0f), this.c);
        HSImageView hSImageView2 = this.e;
        int iLIZJ6 = C1621630sBy.LIZJ(10.0f);
        int iLIZJ7 = C1621630sBy.LIZJ(10.0f);
        if (hSImageView2 != null) {
            ViewGroup.LayoutParams layoutParams2 = hSImageView2.getLayoutParams();
            layoutParams2.width = iLIZJ6;
            layoutParams2.height = iLIZJ7;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams2);
        }
    }

    public void LIZLLL(boolean z) {
        int i;
        TextView textView = this.i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(textView, i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.LiveCoverOptView", "com_bytedance_android_livesdk_widget_LiveCoverOptView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(IRoom iRoom) {
        String contentTag;
        UIUtils.setViewVisibility(this.j, 0);
        if (iRoom.getOperationLabel() != null) {
            UIUtils.setViewVisibility(this.a, 0);
            IImageModel operationLabel = iRoom.getOperationLabel();
            TransmitHandler transmitHandler = ImageLoader.LIZ;
            C286290B3w c286290B3w = new C286290B3w(operationLabel);
            c286290B3w.LJ = new ImageLoadListenerAdapter() { // from class: X.0B3q
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.a.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.a, layoutParams);
                }
            };
            c286290B3w.LIZ(this.a);
        } else {
            UIUtils.setViewVisibility(this.a, 8);
        }
        IBaseUser owner = iRoom.getOwner();
        String title = iRoom.getTitle();
        if (owner instanceof IBaseUser) {
            if (EnterpriseVerifyTagHelper.INSTANCE.handleVerifyTag(this.e, owner)) {
                ViewGroup viewGroup = this.g;
                if (viewGroup != null) {
                    TimonTransmit.android_view_View_post(viewGroup, new ARunnableS344S0100000_6(this, 16));
                }
            } else {
                TextView textView = this.d;
                if (textView != null) {
                    textView.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
                    this.d.setMaxEms(8);
                }
            }
        }
        this.o = 1;
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.c, 8);
        if (this.p && getDrawCoverStyle() == 2) {
            UIUtils.setViewVisibility(this.g, 8);
        } else {
            UIUtils.setViewVisibility(this.g, 0);
        }
        UIUtils.setViewVisibility(this.h, 8);
        if (getDrawCoverStyle() != 0 && this.p) {
            UIUtils.setViewVisibility(this.f, 8);
        }
        if (owner != null) {
            User user = (User) owner;
            RoomAuthStatus roomAuthStatus = (RoomAuthStatus) iRoom.getRoomAuthStatus();
            ImageUtil.LJIIL(this.f, user.getAvatarThumbByRoomAuth(roomAuthStatus));
            String realNickNameByRoomAuth = user.getRealNickNameByRoomAuth(roomAuthStatus);
            if (owner.getFollowInfo() != null && !TextUtils.isEmpty(owner.getFollowInfo().getRemarkName())) {
                realNickNameByRoomAuth = owner.getFollowInfo().getRemarkName();
            }
            this.d.setText(realNickNameByRoomAuth);
        } else {
            UIUtils.setViewVisibility(this.g, 8);
        }
        if (iRoom.getContentLabel() != null) {
            IImageModel contentLabel = iRoom.getContentLabel();
            TransmitHandler transmitHandler2 = ImageLoader.LIZ;
            C286290B3w c286290B3w2 = new C286290B3w(contentLabel);
            c286290B3w2.LJ = new ImageLoadListenerAdapter() { // from class: X.0B3r
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.b.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.b, layoutParams);
                }
            };
            c286290B3w2.LIZ(this.b);
        } else {
            UIUtils.setViewVisibility(this.b, 8);
        }
        if (TextUtils.isEmpty(title)) {
            title = getContext().getString(R.string.__res_0x7f11a0b6);
        }
        ILiveHashTagInfo liveHashTagInfo = iRoom.getLiveHashTagInfo();
        if (liveHashTagInfo != null) {
            contentTag = liveHashTagInfo.getName();
        } else {
            contentTag = iRoom.getContentTag();
        }
        if (!TextUtils.isEmpty(contentTag)) {
            this.k.setText(C952260amL.LIZIZ("%s#%s", title, contentTag));
        } else {
            this.k.setText(title);
        }
        if (C946830ada.LIZJ()) {
            this.i.setText(C946830ada.LIZ(iRoom));
            if (C946830ada.LJ(iRoom)) {
                LIZLLL(false);
            } else {
                LIZLLL(true);
            }
        } else {
            this.i.setText(C946830ada.LIZLLL(iRoom));
            this.i.setVisibility(0);
        }
        this.l.setVisibility(8);
        this.d.setMaxEms(8);
        this.f6940m.setVisibility(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.g.getLayoutParams();
        marginLayoutParams.bottomMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, marginLayoutParams);
        TimonTransmit.android_view_View_post(this, this.q);
    }

    public LiveCoverOptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void LIZIZ(int i, View view) {
        if (view == null) {
            return;
        }
        int i2 = view.getLayoutParams().width;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public LiveCoverOptView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.q = new ARunnableS344S0100000_6(this, 17);
        FrameLayout.inflate(getContext(), getLayoutId(), this);
        if (!TextUtils.isEmpty(getFrom()) && getFrom().equals("draw")) {
            this.p = true;
        }
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o8__res_0x7f0a6552);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o3e);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o3f);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o86);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._33e_res_0x7f0ac2ff);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lkm);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o1t);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o73);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o1p);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o3v);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lwb);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o23);
        this.f6940m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o1o);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o3o);
    }
}
