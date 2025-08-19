package com.ss.android.ugc.aweme.familiar.friends_story.ui.widget;

import X.C0XNL;
import X.C1025330cgC;
import X.C10K4;
import X.C118D;
import X.C119X;
import X.C119Z;
import X.C1D5F;
import X.C1FJ4;
import X.C2227308hI;
import X.C986103ma;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.notice.exp.FamiliarNoticeNewStoryConfigSettings;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public abstract class NewFriendNoticeView extends FrameLayout {
    public DuxTextView a;
    public DuxAvatar b;
    public DuxImageView c;
    public DuxBadgeView d;
    public ViewGroup e;
    public C118D f;
    public boolean g;
    public boolean h;

    public abstract void LIZ(boolean z);

    public abstract void LIZLLL();

    public abstract void LJ();

    public final DuxAvatar getAvatarView() {
        return this.b;
    }

    public final DuxBadgeView getBadgeView() {
        return this.d;
    }

    public final C118D getConfig() {
        return this.f;
    }

    public final ViewGroup getContainerView() {
        return this.e;
    }

    public final boolean getHasInitStyle() {
        return this.g;
    }

    public final DuxImageView getIconView() {
        return this.c;
    }

    public final DuxTextView getTextView() {
        return this.a;
    }

    public final void LJFF() {
        DuxBadgeView duxBadgeView;
        String strLIZIZ;
        DuxImageView duxImageView = this.c;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        DuxAvatar duxAvatar = this.b;
        if (duxAvatar != null) {
            duxAvatar.setVisibility(8);
        }
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setTypeface(Typeface.defaultFromStyle(0));
        }
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            C1025330cgC c1025330cgCLIZIZ = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZIZ();
            if (c1025330cgCLIZIZ == null || (strLIZIZ = c1025330cgCLIZIZ.LIZIZ()) == null) {
                strLIZIZ = "我的朋友";
            }
            duxTextView2.setText(strLIZIZ);
        }
        if (C119X.LIZ() && (duxBadgeView = this.d) != null) {
            duxBadgeView.setVisibility(8);
        }
    }

    public final void setAvatarView(DuxAvatar duxAvatar) {
        this.b = duxAvatar;
    }

    public final void setBadgeView(DuxBadgeView duxBadgeView) {
        this.d = duxBadgeView;
    }

    public final void setConfig(C118D c118d) {
        this.f = c118d;
    }

    public final void setContainerView(ViewGroup viewGroup) {
        this.e = viewGroup;
    }

    public final void setHasInitStyle(boolean z) {
        this.g = z;
    }

    public final void setIconView(DuxImageView duxImageView) {
        this.c = duxImageView;
    }

    public final void setTextView(DuxTextView duxTextView) {
        this.a = duxTextView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.ui.w.NewFriendNoticeView", "com_ss_android_ugc_aweme_familiar_friends_story_ui_widget_NewFriendNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(C118D config) {
        String strLIZJ;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = config;
        if (!this.g) {
            this.g = true;
            LIZ(config.LIZ);
        } else if (C119X.LIZ()) {
            boolean z = this.h;
            boolean z2 = config.LIZ;
            if (z != z2) {
                LIZ(z2);
            }
        }
        boolean z3 = config.LIZ;
        this.h = z3;
        if (z3) {
            C986103ma.LIZ("NewFriendNoticeView", "show avatar");
            C119Z c119z = C119Z.LIZ;
            int iLJII = C119Z.LJII();
            if (iLJII <= 0) {
                C986103ma.LIZ("NewFriendNoticeView", "没有朋友通知时,avatar 降级为 icon");
                LJFF();
                return;
            }
            UrlModel urlModelLJI = C119Z.LJI();
            DuxImageView duxImageView = this.c;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            DuxAvatar duxAvatar = this.b;
            if (duxAvatar != null) {
                duxAvatar.setVisibility(0);
            }
            if (urlModelLJI == null) {
                LIZLLL();
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJI));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.119V
                    public boolean a;

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        this.b.LIZLLL();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        DuxAvatar avatarView;
                        if (bitmap != null && (avatarView = this.b.getAvatarView()) != null) {
                            avatarView.setAvatar(bitmap);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onProgress(float f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onProgress ");
                        sb.append(f);
                        C986103ma.LIZ("NewFriendNoticeView", StringBuilderCache.release(sb));
                        super.onProgress(f);
                        if (!this.a) {
                            this.b.LJ();
                            this.a = true;
                        }
                    }
                });
            }
            DuxTextView duxTextView = this.a;
            if (duxTextView != null) {
                duxTextView.setTypeface(Typeface.defaultFromStyle(1));
            }
            if (C119X.LIZ()) {
                DuxBadgeView duxBadgeView = this.d;
                if (duxBadgeView != null) {
                    duxBadgeView.setText(String.valueOf(iLJII));
                }
                DuxBadgeView duxBadgeView2 = this.d;
                if (duxBadgeView2 != null) {
                    duxBadgeView2.setVisibility(0);
                }
                DuxTextView duxTextView2 = this.a;
                if (duxTextView2 == null) {
                    return;
                }
                C1025330cgC c1025330cgCLIZIZ = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZIZ();
                if (c1025330cgCLIZIZ == null || (strLIZLLL = c1025330cgCLIZIZ.LIZLLL()) == null) {
                    strLIZLLL = "新朋友通知";
                }
                duxTextView2.setText(strLIZLLL);
                return;
            }
            DuxTextView duxTextView3 = this.a;
            if (duxTextView3 == null) {
                return;
            }
            C1025330cgC c1025330cgCLIZIZ2 = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZIZ();
            if (c1025330cgCLIZIZ2 == null || (strLIZJ = c1025330cgCLIZIZ2.LIZJ()) == null) {
                strLIZJ = "%d 个朋友申请";
            }
            String str = String.format(strLIZJ, Arrays.copyOf(new Object[]{Integer.valueOf(iLJII)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            duxTextView3.setText(str);
            return;
        }
        C986103ma.LIZ("NewFriendNoticeView", "show icon");
        LJFF();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewFriendNoticeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LIZIZ(int i, String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_type", "mate_message");
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("new_mate_cnt", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mate_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView", "com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView", "mobNewFriendNoticeView$familiar_tab_release", "(Ljava/lang/String;I)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewFriendNoticeView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1091, this, true);
        DuxAvatar duxAvatar = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r47);
        if (duxAvatar != null) {
            duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_24);
            duxAvatar.setAvatarInset(UnitUtils.dp2px(0.5d));
            duxAvatar.getBackgroundImageView().setImageResource(R.drawable.__res_0x7f081d22);
        } else {
            duxAvatar = null;
        }
        this.b = duxAvatar;
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r4_);
        this.c = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r4__res_0x7f0a7786);
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r48);
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        c1fj4.s4(duxBadgeView);
        duxBadgeView.setHorizontalPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.Z3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.d = duxBadgeView;
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r49);
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS511S0200000_38(context, this, 28));
    }

    public static void LIZJ(DuxAvatar duxAvatar, int i, double d, double d2, double d3, double d4, DuxAvatar.AvatarSize avatarSize) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(duxAvatar, "<this>");
        Intrinsics.checkNotNullParameter(avatarSize, "avatarSize");
        duxAvatar.getBackgroundImageView().setColorFilter(i);
        duxAvatar.setAvatarSize(avatarSize);
        ViewGroup.LayoutParams layoutParams = duxAvatar.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(UnitUtils.dp2px(d));
            marginLayoutParams.topMargin = UnitUtils.dp2px(d2);
            marginLayoutParams.setMarginEnd(UnitUtils.dp2px(d3));
            marginLayoutParams.bottomMargin = UnitUtils.dp2px(d4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxAvatar, marginLayoutParams);
        }
    }
}
