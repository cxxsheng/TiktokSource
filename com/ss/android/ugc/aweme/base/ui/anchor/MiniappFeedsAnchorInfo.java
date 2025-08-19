package com.ss.android.ugc.aweme.base.ui.anchor;

import O.O;
import X.AnonymousClass1980;
import X.C1014680cP1;
import X.C1075300dyn;
import X.C1550040qKV;
import X.C19818112Zc;
import X.C788130Up6;
import X.C941070aUI;
import X.InterfaceC1678570tfo;
import X.InterfaceC1682730tmW;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppAnchorSubtitle;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MiniappFeedsAnchorInfo extends BaseFeedsAnchor {
    public MiniAppAnchorSubtitle A;
    public Animator B;
    public long C;
    public C1075300dyn D;
    public int E;
    public final Activity x;
    public final String y;
    public final VideoItemParams z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        C941070aUI.LIZLLL(this.x, this.l, this.y);
        LJJIIJZLJL();
    }

    public final String LJJII() {
        Fragment fragment;
        Integer numValueOf;
        if (Intrinsics.areEqual(this.y, "homepage_square")) {
            VideoItemParams videoItemParams = this.z;
            Aweme aweme = this.l;
            if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && fragment.isAdded()) {
                C788130Up6.LIZ.getClass();
                InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1678570tfo.class, fragment);
                if (interfaceC1682730tmW != null && (numValueOf = Integer.valueOf(interfaceC1682730tmW.q11(aweme))) != null && numValueOf.intValue() == 0) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
            return "0";
        }
        return "0";
    }

    public final String LJJIII() {
        String name;
        AnchorInfo anchorInfo;
        String extra;
        MicroAppInfo microAppInfo;
        Aweme aweme = this.l;
        if (aweme != null && (microAppInfo = aweme.getMicroAppInfo()) != null) {
            name = microAppInfo.getName();
        } else {
            name = null;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            JSONObject jSONObjectLIZ = C1014680cP1.LIZ(extra);
            if (jSONObjectLIZ == null) {
                jSONObjectLIZ = new JSONObject();
            }
            String strOptString = jSONObjectLIZ.optString("original_name");
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
        }
        return name;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        String subtitleFirst;
        String subtitleLast;
        super.LJ();
        Animator animator = this.B;
        if (animator != null) {
            animator.cancel();
            this.B = null;
        }
        if (this.A != null) {
            DmtTextView dmtTextView = this.h;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setText("");
            }
            LJJI(false);
        }
        C1075300dyn c1075300dyn = this.D;
        if (c1075300dyn != null) {
            MiniAppAnchorSubtitle miniAppAnchorSubtitle = this.A;
            if (miniAppAnchorSubtitle != null) {
                subtitleFirst = miniAppAnchorSubtitle.getSubtitleFirst();
            } else {
                subtitleFirst = null;
            }
            MiniAppAnchorSubtitle miniAppAnchorSubtitle2 = this.A;
            if (miniAppAnchorSubtitle2 != null) {
                subtitleLast = miniAppAnchorSubtitle2.getSubtitleLast();
            } else {
                subtitleLast = null;
            }
            c1075300dyn.LIZ(TuplesKt.to(subtitleFirst, subtitleLast), "anchor_break", "anchor_break", "feed_anchor_ad", this.C, null);
        }
        C1075300dyn c1075300dyn2 = this.D;
        if (c1075300dyn2 != null) {
            c1075300dyn2.LJFF = 0L;
        }
        this.C = 0L;
        RemoteImageView remoteImageView = this.c;
        Intrinsics.checkNotNull(remoteImageView, "null cannot be cast to non-null type android.widget.ImageView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, null);
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            r10 = this;
            java.lang.String r0 = "mp_show"
            java.util.Map r1 = r10.LJJIFFI()
            java.lang.String r2 = "com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo"
            java.lang.String r3 = "com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo"
            java.lang.String r4 = "reportMpShow"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.l
            if (r0 == 0) goto L64
            boolean r1 = r0.isAd()
            r0 = 1
            if (r1 != r0) goto L64
        L1e:
            r4 = 0
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r3 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.l
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            java.lang.String r1 = "draw_ad"
            java.lang.String r0 = "othershow"
            X.12Zc r2 = r3.LJ(r1, r2, r0, r4)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_mp"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        L3d:
            X.0dyn r2 = r10.D
            if (r2 == 0) goto L61
            com.ss.android.ugc.aweme.miniapp_api.model.MiniAppAnchorSubtitle r0 = r10.A
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getSubtitleFirst()
        L49:
            com.ss.android.ugc.aweme.miniapp_api.model.MiniAppAnchorSubtitle r0 = r10.A
            if (r0 == 0) goto L51
            java.lang.String r4 = r0.getSubtitleLast()
        L51:
            kotlin.Pair r3 = kotlin.TuplesKt.to(r1, r4)
            java.lang.String r4 = "anchor_entrance_show"
            java.lang.String r5 = "anchor_ad_entrance_show"
            java.lang.String r6 = "feed_anchor_ad"
            long r7 = r10.C
            r9 = 0
            r2.LIZ(r3, r4, r5, r6, r7, r9)
        L61:
            return
        L62:
            r1 = r4
            goto L49
        L64:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo.LJJIIJZLJL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r10 = this;
            r4 = r10
            super.LIZLLL()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r4.C = r0
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r1 = r4.v
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene.COMMENT
            if (r1 == r0) goto L61
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene.FEED_LAYER_MASK
            if (r1 == r0) goto L61
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene.RELATED_VIDEO
            if (r1 == r0) goto L61
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            boolean r0 = X.C21629519e6.LJJJLIIL(r0)
            if (r0 != 0) goto La1
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r3 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            long r5 = r3.LJIIJ(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.l
            r0 = 700(0x2bc, double:3.46E-321)
            long r0 = r3.getSlidesPhotoScrollAnimationDuration(r2, r0)
            long r5 = r5 + r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            if (r0 == 0) goto L8f
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L8f
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L8f
            int r0 = r1.intValue()
            if (r0 == 0) goto L8f
            int r0 = r1.intValue()
        L55:
            long r0 = (long) r0
            long r5 = r5 * r0
        L57:
            int r3 = r4.E
            long r1 = (long) r3
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L80
            r4.LJJIIZI()
        L61:
            android.view.ViewGroup r2 = r4.a
            boolean r0 = r2 instanceof android.view.View.OnClickListener
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r4.c
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.ImageView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View$OnClickListener r2 = (android.view.View.OnClickListener) r2
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r2)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r2)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.h
            if (r0 == 0) goto L7f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r2)
        L7f:
            return
        L80:
            X.19KY r7 = new X.19KY
            r7.<init>()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r4.registerTask(r5, r7, r8, r9)
            goto L61
        L8f:
            r0 = 1
            goto L55
        L91:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.l
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto La1
            int r0 = r0.getDuration()
            long r5 = (long) r0
            goto L57
        La1:
            r5 = 0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo.LIZLLL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJJIFFI() {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo.LJJIFFI():java.util.Map");
    }

    public final void LJJIIZI() {
        int height;
        final int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.A == null) {
            return;
        }
        Animator animator = this.B;
        if (animator != null) {
            animator.cancel();
            this.B = null;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() == 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(0, 0);
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
        final int i2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, height + UtilityKotlinExtentionsKt.getDpInt(15));
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 2));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.19KX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i2);
            }
        });
        final DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(0.0f);
        }
        MiniAppAnchorSubtitle miniAppAnchorSubtitle = this.A;
        if (miniAppAnchorSubtitle != null) {
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                Intrinsics.checkNotNull(miniAppAnchorSubtitle);
                new StringBuilder();
                String strC = O.C(miniAppAnchorSubtitle.getSubtitleFirst(), "·", miniAppAnchorSubtitle.getSubtitleLast());
                Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                dmtTextView2.setText(strC);
            }
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
            }
            LJJI(true);
        }
        if (dmtTextView != null && (layoutParams = dmtTextView.getLayoutParams()) != null) {
            i = layoutParams.height;
        } else {
            i = -2;
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, UtilityKotlinExtentionsKt.getDpInt(15));
        valueAnimatorOfInt2.setDuration(350L);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1((Object) dmtTextView, 97));
        Intrinsics.checkNotNull(valueAnimatorOfInt2);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.0Ll9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                View view = dmtTextView;
                if (view != null) {
                    C1044620dBJ.LJJJLL(view, i);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setStartDelay(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) dmtTextView, 96));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03h6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                View view = dmtTextView;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt).with(valueAnimatorOfInt2).with(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.19KU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                String subtitleFirst;
                Intrinsics.checkNotNullParameter(animator2, "animator");
                MiniappFeedsAnchorInfo miniappFeedsAnchorInfo = this.a;
                String subtitleLast = null;
                miniappFeedsAnchorInfo.B = null;
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_video_second_info_show", miniappFeedsAnchorInfo.LJJIFFI(), "com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo", "reportDoubleLineShow", "()V", "0");
                C1075300dyn c1075300dyn = miniappFeedsAnchorInfo.D;
                if (c1075300dyn != null) {
                    MiniAppAnchorSubtitle miniAppAnchorSubtitle2 = miniappFeedsAnchorInfo.A;
                    if (miniAppAnchorSubtitle2 != null) {
                        subtitleFirst = miniAppAnchorSubtitle2.getSubtitleFirst();
                    } else {
                        subtitleFirst = null;
                    }
                    MiniAppAnchorSubtitle miniAppAnchorSubtitle3 = miniappFeedsAnchorInfo.A;
                    if (miniAppAnchorSubtitle3 != null) {
                        subtitleLast = miniAppAnchorSubtitle3.getSubtitleLast();
                    }
                    c1075300dyn.LIZ(TuplesKt.to(subtitleFirst, subtitleLast), "anchor_second_line_show", "othershow", "second_text", miniappFeedsAnchorInfo.C, null);
                }
            }
        });
        this.B = animatorSet;
        animatorSet.start();
    }

    public final void LJJI(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (z) {
                f = -4;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 0;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            if (z) {
                f2 = 4;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f2 = 0;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, marginLayoutParams);
            }
        }
        if (z) {
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setMaxLines(1);
            }
            DmtTextView dmtTextView4 = this.h;
            if (dmtTextView4 != null) {
                dmtTextView4.setEllipsize(TextUtils.TruncateAt.END);
                return;
            }
            return;
        }
        DmtTextView dmtTextView5 = this.h;
        if (dmtTextView5 != null) {
            dmtTextView5.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
        DmtTextView dmtTextView6 = this.h;
        if (dmtTextView6 == null) {
            return;
        }
        dmtTextView6.setEllipsize(null);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String subtitleFirst;
        String subtitleLast;
        Integer numValueOf;
        C941070aUI.LIZJ(this.x, this.l, this.y);
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(this.l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", LJJIFFI(), "com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
        String str = null;
        if (zLJJJJL) {
            AnonymousClass1980.LJJIIZ(this.x, this.l, "draw_ad", null);
        }
        Aweme aweme = this.l;
        if (aweme != null && aweme.isAd()) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(this.l), "click", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
        C1075300dyn c1075300dyn = this.D;
        if (c1075300dyn != null) {
            MiniAppAnchorSubtitle miniAppAnchorSubtitle = this.A;
            if (miniAppAnchorSubtitle != null) {
                subtitleFirst = miniAppAnchorSubtitle.getSubtitleFirst();
            } else {
                subtitleFirst = null;
            }
            MiniAppAnchorSubtitle miniAppAnchorSubtitle2 = this.A;
            if (miniAppAnchorSubtitle2 != null) {
                subtitleLast = miniAppAnchorSubtitle2.getSubtitleLast();
            } else {
                subtitleLast = null;
            }
            Pair<String, String> pair = TuplesKt.to(subtitleFirst, subtitleLast);
            long j = this.C;
            if (num != null) {
                if (num.intValue() == this.c.getId()) {
                    str = "icon";
                } else {
                    if (num.intValue() == this.f.getId()) {
                        str = MiPushMessage.KEY_TITLE;
                    } else {
                        DmtTextView dmtTextView = this.h;
                        if (dmtTextView != null) {
                            numValueOf = Integer.valueOf(dmtTextView.getId());
                        } else {
                            numValueOf = null;
                        }
                        if (Intrinsics.areEqual(num, numValueOf)) {
                            str = "second_text";
                        }
                    }
                }
            }
            c1075300dyn.LIZ(pair, "anchor_entrance_click", "anchor_ad_entrance_click", "feed_anchor_ad", j, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0348  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo.onClick(android.view.View):void");
    }

    public static final boolean LJJIIJ(MiniappFeedsAnchorInfo miniappFeedsAnchorInfo, SchemaInfo.Builder builder) {
        Object objOpt;
        miniappFeedsAnchorInfo.getClass();
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            JSONObject jsonObjectCustomField = schemaInfoBuild.getJsonObjectCustomField("launch_config");
            if (jsonObjectCustomField == null) {
                jsonObjectCustomField = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("xscreen_config");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            objOpt = jSONObjectOptJSONObject.opt("rate");
        } else {
            objOpt = null;
        }
        if (Intrinsics.areEqual(objOpt, (Object) 0) || Intrinsics.areEqual(objOpt, (Object) 1) || objOpt == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0105  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(org.json.JSONObject r10, com.ss.android.ugc.aweme.feed.model.Aweme r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.MiniappFeedsAnchorInfo.LJIILLIIL(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJJIIZ(SchemaInfo.Builder builder, String str, Object obj) throws JSONException {
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            JSONObject jsonObjectCustomField = schemaInfoBuild.getJsonObjectCustomField("launch_config");
            if (jsonObjectCustomField == null) {
                jsonObjectCustomField = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("xscreen_config");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            C1550040qKV.LIZ(str, obj, jSONObjectOptJSONObject);
            jsonObjectCustomField.put("xscreen_config", jSONObjectOptJSONObject);
            builder.customField("launch_config", jsonObjectCustomField);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniappFeedsAnchorInfo(ViewGroup parent, Activity activity, String str, VideoItemParams videoItemParams) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = videoItemParams;
        this.E = 3000;
        if (TextUtils.isEmpty(str)) {
            this.y = "video_page";
        }
    }
}
