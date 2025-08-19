package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget;

import X.C0XNL;
import X.C1044620dBJ;
import X.C19324110c8;
import X.InterfaceC564700Lyb;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationAvatarLayout extends FrameLayout {
    public C19324110c8 a;
    public RelationItemViewMobParams b;
    public InterfaceC564700Lyb c;
    public final AvatarImageWithVerify d;
    public final SmartCircleImageView e;
    public final ImageView f;

    public final ImageView getIvActiveStatus() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getLayoutRightToParentLeftDistance() {
        /*
            r3 = this;
            X.10c8 r0 = r3.a
            if (r0 == 0) goto L3b
            int r0 = r0.LIZLLL
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L3b
            int r2 = r1.intValue()
        L14:
            X.10c8 r0 = r3.a
            if (r0 == 0) goto L2a
            int r0 = r0.LIZJ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L2a
            int r0 = r1.intValue()
        L28:
            int r2 = r2 + r0
            return r2
        L2a:
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131167635(0x7f070993, float:1.794955E38)
            float r0 = r1.getDimension(r0)
            int r0 = (int) r0
            goto L28
        L3b:
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131167634(0x7f070992, float:1.7949547E38)
            float r0 = r1.getDimension(r0)
            int r2 = (int) r0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationAvatarLayout.getLayoutRightToParentLeftDistance():int");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.RelationAvatarLayout", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_widget_RelationAvatarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        AvatarImageWithVerify avatarImageWithVerify = this.d;
        if (avatarImageWithVerify != null) {
            UrlModel avatarThumb = user.avatar168x168;
            if (avatarThumb == null) {
                avatarThumb = user.getAvatarThumb();
            }
            avatarImageWithVerify.LJI(new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()), new DummyImageDisplayListener() { // from class: X.10c9
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    String str;
                    C19345510fa c19345510fa = C19345510fa.LIZIZ;
                    RelationItemViewMobParams relationItemViewMobParams = this.LIZIZ.b;
                    if (relationItemViewMobParams != null) {
                        str = relationItemViewMobParams.LIZ;
                    } else {
                        str = null;
                    }
                    c19345510fa.LIZ(str, false);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    String str;
                    C19345510fa c19345510fa = C19345510fa.LIZIZ;
                    RelationItemViewMobParams relationItemViewMobParams = this.LIZIZ.b;
                    if (relationItemViewMobParams != null) {
                        str = relationItemViewMobParams.LIZ;
                    } else {
                        str = null;
                    }
                    c19345510fa.LIZ(str, true);
                }
            }, false);
        }
        SmartCircleImageView smartCircleImageView = this.e;
        if (smartCircleImageView != null) {
            if (user.nowIcon == 0) {
                smartCircleImageView.setVisibility(8);
                return;
            }
            smartCircleImageView.setVisibility(0);
            if (TiktokSkinHelper.isNightMode()) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0829c9);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartCircleImageView);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0829c8);
            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad2.into(smartCircleImageView);
            lightenImageRequestBuilderLoad2.display();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationAvatarLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cac, this, true);
        this.d = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.e = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfw);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ns__res_0x7f0a5c7f);
    }

    public final void LIZIZ(RelationItemViewMobParams mobParams, C19324110c8 config, InterfaceC564700Lyb clickListener) {
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.b = mobParams;
        this.a = config;
        this.c = clickListener;
        int i5 = config.LJFF;
        if (i5 > 0) {
            ImageView imageView = this.f;
            if (imageView != null) {
                C1044620dBJ.LJJJZ(imageView, i5);
            }
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                C1044620dBJ.LJJJLL(imageView2, i5);
            }
            C19324110c8 c19324110c8 = this.a;
            if (c19324110c8 != null) {
                i4 = c19324110c8.LJI;
            } else {
                i4 = 0;
            }
            ImageView imageView3 = this.f;
            if (imageView3 != null) {
                imageView3.setPadding(i4, i4, i4, i4);
            }
        }
        C19324110c8 c19324110c82 = this.a;
        if (c19324110c82 != null && (i3 = c19324110c82.LIZJ) > 0) {
            getLayoutParams().width = i3;
            getLayoutParams().height = i3;
            requestLayout();
        }
        C19324110c8 c19324110c83 = this.a;
        if (c19324110c83 != null && (i2 = c19324110c83.LIZLLL) > 0) {
            ViewExtensionFunctionsKt.setMarginCompat(this, i2, -1, -1, -1);
        }
        C19324110c8 c19324110c84 = this.a;
        if (c19324110c84 != null && (i = c19324110c84.LJ) > 0) {
            AvatarImageWithVerify avatarImageWithVerify = this.d;
            avatarImageWithVerify.getLayoutParams().width = i;
            avatarImageWithVerify.getLayoutParams().height = i;
            avatarImageWithVerify.requestLayout();
        }
        AvatarImageWithVerify avatarImageWithVerify2 = this.d;
        if (avatarImageWithVerify2 != null) {
            avatarImageWithVerify2.LJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify2, new ACListenerS50S0100000_13(this, 232));
        }
    }
}
