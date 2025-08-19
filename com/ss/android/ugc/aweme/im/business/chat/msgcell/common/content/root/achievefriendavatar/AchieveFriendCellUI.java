package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.C016V;
import X.C03WC;
import X.C05I4;
import X.C0MXR;
import X.C1745320vPT;
import X.C20433614qh;
import X.C405620Fob;
import Y.AConsumerS121S0100000_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImAvatarImageView2;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AchieveFriendCellUI extends AbsCellUI<AchieveFriendAvatarState> {
    public float animateX;
    public boolean animated;
    public LottieAnimationView animationBgView;
    public ImAvatarImageView2 avatar1;
    public ImAvatarImageView2 avatar2;
    public ViewGroup avatarContainer;
    public DmtTextView msgSubTips;
    public DmtTextView msgTips;
    public final Lazy wallpaperHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 454));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.me_;
    }

    private final ChatWallpaperHelper getWallpaperHelper() {
        return (ChatWallpaperHelper) this.wallpaperHelper$delegate.getValue();
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(ReadStateCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    private final void adaptBgChangeNewStyle() {
        Context context = getCellView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setAvatarBorderColor(R.color.__res_0x7f060116, context, this.avatar1);
        Context context2 = getCellView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setAvatarBorderColor(R.color.__res_0x7f060116, context2, this.avatar2);
        DmtTextView dmtTextView = this.msgTips;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getCellView().getContext(), R.color.TextPrimary));
        }
        DmtTextView dmtTextView2 = this.msgSubTips;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getCellView().getContext(), R.color.__res_0x7f060198));
        }
    }

    public final AnimatorSet executeAvatarAnimation() {
        final float f = this.animateX;
        final float f2 = -f;
        AnimatorSet animatorSet = new AnimatorSet();
        ImAvatarImageView2 imAvatarImageView2 = this.avatar1;
        if (imAvatarImageView2 != null) {
            imAvatarImageView2.setLayerType(2, null);
        }
        ImAvatarImageView2 imAvatarImageView22 = this.avatar2;
        if (imAvatarImageView22 != null) {
            imAvatarImageView22.setLayerType(2, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0uT6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("executeAvatarAnimation: ");
                sb.append(it.getAnimatedValue());
                IMLog.e("AchieveFriendCellHolder", StringBuilderCache.release(sb));
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                ImAvatarImageView2 imAvatarImageView23 = this.a.avatar1;
                if (imAvatarImageView23 != null) {
                    imAvatarImageView23.setAlpha(fFloatValue);
                }
                ImAvatarImageView2 imAvatarImageView24 = this.a.avatar2;
                if (imAvatarImageView24 != null) {
                    imAvatarImageView24.setAlpha(fFloatValue);
                }
                ImAvatarImageView2 imAvatarImageView25 = this.a.avatar1;
                if (imAvatarImageView25 != null) {
                    float f3 = f2;
                    imAvatarImageView25.setTranslationX(f3 + ((0.0f - f3) * fFloatValue));
                }
                ImAvatarImageView2 imAvatarImageView26 = this.a.avatar2;
                if (imAvatarImageView26 != null) {
                    float f4 = f;
                    imAvatarImageView26.setTranslationX(f4 + (fFloatValue * (0.0f - f4)));
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uT8
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ float b = 0.0f;
            public final /* synthetic */ float c = 0.0f;
            public final /* synthetic */ float d = 0.0f;
            public final /* synthetic */ float e = 0.0f;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.onEnd(this.d, this.e);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.onEnd(this.b, this.c);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new SpringInterpolator(0.5f));
        valueAnimatorOfFloat.setDuration(800L);
        animatorSet.playTogether(valueAnimatorOfFloat);
        return animatorSet;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        C0MXR<?> c0mxr;
        Message message;
        super.onAttachedToWindow();
        if (C016V.LIZ() && !this.animated) {
            this.animated = true;
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (c0mxr = cellInteractLIZ.b) != null && (message = c0mxr.LIZ) != null) {
                Long lValueOf = Long.valueOf(message.getMsgId());
                Long lValueOf2 = Long.valueOf(message.getConversationShortId());
                if (lValueOf != null && lValueOf2 != null) {
                    Disposable disposableSubscribe = ChatRoomApiUtil.setMessageExt(new C405620Fob("new_friend_dual_avatar_show", lValueOf, lValueOf2)).subscribeOn(Schedulers.io()).retry(3L).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(165), 49), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(166), 49));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C03WC.LIZIZ(disposableSubscribe, ViewTreeLifecycleOwner.get(getMMyView()));
                }
                if (message != null) {
                    Map<String, String> localExt = message.getLocalExt();
                    if (localExt != null) {
                        localExt.put("a:has_dual_avatar_show", ProfileManager.VERSION);
                    }
                    C1745320vPT.LIZ().getClass();
                    C20433614qh.LJIIZILJ().LLLIILIL(message, false, false);
                }
            }
            ImAvatarImageView2 imAvatarImageView2 = this.avatar1;
            if (imAvatarImageView2 != null) {
                imAvatarImageView2.setAlpha(0.0f);
            }
            ImAvatarImageView2 imAvatarImageView22 = this.avatar2;
            if (imAvatarImageView22 != null) {
                imAvatarImageView22.setAlpha(0.0f);
            }
            TimonTransmit.android_view_View_post(getMMyView(), new Runnable() { // from class: X.0uT7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnimatorSet animatorSetExecuteAvatarAnimation = this.a.executeAvatarAnimation();
                    if (animatorSetExecuteAvatarAnimation != null) {
                        PlatformAbility.LIZIZ.getMoment().LJJJJLI(this.a.animationBgView, animatorSetExecuteAvatarAnimation);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void adaptBgChange() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper r0 = r4.getWallpaperHelper()
            if (r0 == 0) goto L121
            boolean r1 = r0.LIZLLL()
            r0 = 1
            if (r1 != r0) goto L121
        Ld:
            java.lang.String r1 = "AchieveFriendCellHolder"
            r2 = 2131100613(0x7f0603c5, float:1.7813612E38)
            java.lang.String r3 = "getContext(...)"
            if (r0 == 0) goto L9f
            java.lang.String r0 = "setAvatarBorder:1 "
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            boolean r0 = X.C016V.LIZ()
            if (r0 == 0) goto L41
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.exview.ImAvatarImageView2 r0 = r4.avatar1
            r4.setAvatarBorderColor(r2, r1, r0)
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.exview.ImAvatarImageView2 r0 = r4.avatar2
            r4.setAvatarBorderColor(r2, r1, r0)
        L41:
            boolean r0 = X.C1722330uoO.LIZ
            if (r0 == 0) goto L72
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.msgTips
            if (r2 == 0) goto L5b
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        L5b:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.msgSubTips
            if (r2 == 0) goto L71
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131099798(0x7f060096, float:1.781196E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        L71:
            return
        L72:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.msgTips
            if (r2 == 0) goto L88
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131100047(0x7f06018f, float:1.7812464E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        L88:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.msgSubTips
            if (r2 == 0) goto L71
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131100049(0x7f060191, float:1.7812468E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            return
        L9f:
            java.lang.String r0 = "setAvatarBorder: 2"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            boolean r0 = X.C016V.LIZ()
            if (r0 == 0) goto Ld0
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 != 0) goto Lfd
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.exview.ImAvatarImageView2 r0 = r4.avatar1
            r4.setAvatarBorderColor(r2, r1, r0)
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.exview.ImAvatarImageView2 r0 = r4.avatar2
            r4.setAvatarBorderColor(r2, r1, r0)
        Ld0:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.msgTips
            if (r2 == 0) goto Le6
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131100034(0x7f060182, float:1.7812438E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        Le6:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.msgSubTips
            if (r2 == 0) goto L71
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131100056(0x7f060198, float:1.7812483E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            return
        Lfd:
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.exview.ImAvatarImageView2 r0 = r4.avatar1
            r2 = 2131103590(0x7f060f66, float:1.781965E38)
            r4.setAvatarBorderColor(r2, r1, r0)
            android.view.View r0 = r4.getCellView()
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.exview.ImAvatarImageView2 r0 = r4.avatar2
            r4.setAvatarBorderColor(r2, r1, r0)
            goto Ld0
        L121:
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendCellUI.adaptBgChange():void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.avatar1 = (ImAvatarImageView2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bcl);
        this.avatar2 = (ImAvatarImageView2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bcm);
        this.msgTips = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rmx);
        this.msgSubTips = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rmt);
        this.animationBgView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.axf);
        this.avatarContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.avatar_container);
    }

    private final void updateCardLayout(AchieveFriendAvatarState achieveFriendAvatarState) {
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        BaseContent baseContentLJJIJL;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        ViewGroup.LayoutParams layoutParams = null;
        if (cellInteractLIZ != null && (baseContentLJJIJL = cellInteractLIZ.LJJIJL()) != null) {
            numValueOf = Integer.valueOf(baseContentLJJIJL.getType());
        } else {
            numValueOf = null;
        }
        Context context = getMMyView().getContext();
        int i = 0;
        if (achieveFriendAvatarState.getNewStyle()) {
            View mMyView = getMMyView();
            Intrinsics.checkNotNull(context);
            mMyView.setPadding(0, ZoomUtils.LJI(context, 12), 0, ZoomUtils.LJI(context, 16));
            ViewGroup viewGroup = this.avatarContainer;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams4.height = ZoomUtils.LJI(context, 72);
                marginLayoutParams4.width = ZoomUtils.LJI(context, 250);
            }
            LottieAnimationView lottieAnimationView = this.animationBgView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            IMViewExtKt.setTopMargin(this.msgTips, ZoomUtils.LJI(context, 2));
            DmtTextView dmtTextView = this.msgSubTips;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            adaptNewAvatar(this.avatar1, ZoomUtils.LJI(context, 52), -ZoomUtils.LJI(context, 16));
            adaptNewAvatar(this.avatar2, ZoomUtils.LJI(context, 52), ZoomUtils.LJI(context, 16));
            this.animateX = ZoomUtils.LJI(context, 48);
            return;
        }
        if (C016V.LIZ() && numValueOf != null && numValueOf.intValue() == 235) {
            View mMyView2 = getMMyView();
            Intrinsics.checkNotNull(context);
            mMyView2.setPadding(0, ZoomUtils.LJI(context, 16), 0, ZoomUtils.LJI(context, 36));
            ViewGroup viewGroup2 = this.avatarContainer;
            if (viewGroup2 != null) {
                layoutParams = viewGroup2.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams3.height = ZoomUtils.LJI(context, 100);
                marginLayoutParams3.width = -1;
            }
            LottieAnimationView lottieAnimationView2 = this.animationBgView;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(0);
            }
            IMViewExtKt.setTopMargin(this.msgTips, ZoomUtils.LJI(context, 8));
            DmtTextView dmtTextView2 = this.msgSubTips;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            adaptNewAvatar(this.avatar1, ZoomUtils.LJI(context, 72), -ZoomUtils.LJI(context, 28));
            adaptNewAvatar(this.avatar2, ZoomUtils.LJI(context, 72), ZoomUtils.LJI(context, 28));
            this.animateX = ZoomUtils.LJI(context, 28);
            return;
        }
        if (C016V.LIZ() && numValueOf != null && numValueOf.intValue() == 229) {
            View mMyView3 = getMMyView();
            Intrinsics.checkNotNull(context);
            mMyView3.setPadding(0, ZoomUtils.LJI(context, 42), 0, ZoomUtils.LJI(context, 36));
            ViewGroup viewGroup3 = this.avatarContainer;
            if (viewGroup3 != null) {
                layoutParams = viewGroup3.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.height = ZoomUtils.LJI(context, 100);
                marginLayoutParams2.width = -1;
            }
            LottieAnimationView lottieAnimationView3 = this.animationBgView;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(0);
            }
            IMViewExtKt.setTopMargin(this.msgTips, ZoomUtils.LJI(context, 8));
            DmtTextView dmtTextView3 = this.msgSubTips;
            if (dmtTextView3 != null) {
                CharSequence subTips = achieveFriendAvatarState.getSubTips();
                if (subTips == null || subTips.length() <= 0) {
                    i = 8;
                }
                dmtTextView3.setVisibility(i);
            }
            adaptNewAvatar(this.avatar1, ZoomUtils.LJI(context, 72), -ZoomUtils.LJI(context, 28));
            adaptNewAvatar(this.avatar2, ZoomUtils.LJI(context, 72), ZoomUtils.LJI(context, 28));
            this.animateX = ZoomUtils.LJI(context, 28);
            return;
        }
        View mMyView4 = getMMyView();
        Intrinsics.checkNotNull(context);
        mMyView4.setPadding(0, ZoomUtils.LJI(context, 42), 0, ZoomUtils.LJI(context, 36));
        ViewGroup viewGroup4 = this.avatarContainer;
        if (viewGroup4 != null) {
            layoutParams = viewGroup4.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = ZoomUtils.LJI(context, 100);
            marginLayoutParams.width = -1;
        }
        LottieAnimationView lottieAnimationView4 = this.animationBgView;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setVisibility(0);
        }
        IMViewExtKt.setTopMargin(this.msgTips, ZoomUtils.LJI(context, 8));
        DmtTextView dmtTextView4 = this.msgSubTips;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(0);
        }
        adaptNewAvatar(this.avatar1, ZoomUtils.LJI(context, 72), -ZoomUtils.LJI(context, 24));
        adaptNewAvatar(this.avatar2, ZoomUtils.LJI(context, 72), ZoomUtils.LJI(context, 24));
        ImAvatarImageView2 imAvatarImageView2 = this.avatar2;
        if (imAvatarImageView2 != null) {
            float fLJI = ZoomUtils.LJI(context, -12);
            float fLJI2 = ZoomUtils.LJI(context, 36);
            float fLJI3 = ZoomUtils.LJI(context, 39);
            if (!imAvatarImageView2.f13803t) {
                imAvatarImageView2.f13803t = true;
                imAvatarImageView2.u = fLJI;
                imAvatarImageView2.v = fLJI2;
                imAvatarImageView2.w = fLJI3;
            }
        }
        this.animateX = 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d193a, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final Unit onEnd(float f, float f2) {
        ImAvatarImageView2 imAvatarImageView2 = this.avatar1;
        if (imAvatarImageView2 != null) {
            imAvatarImageView2.setAlpha(1.0f);
        }
        ImAvatarImageView2 imAvatarImageView22 = this.avatar2;
        if (imAvatarImageView22 != null) {
            imAvatarImageView22.setAlpha(1.0f);
        }
        ImAvatarImageView2 imAvatarImageView23 = this.avatar1;
        if (imAvatarImageView23 != null) {
            imAvatarImageView23.setTranslationX(f);
        }
        ImAvatarImageView2 imAvatarImageView24 = this.avatar2;
        if (imAvatarImageView24 != null) {
            imAvatarImageView24.setTranslationX(f2);
        }
        ImAvatarImageView2 imAvatarImageView25 = this.avatar1;
        if (imAvatarImageView25 != null) {
            imAvatarImageView25.setLayerType(0, null);
        }
        ImAvatarImageView2 imAvatarImageView26 = this.avatar2;
        if (imAvatarImageView26 == null) {
            return null;
        }
        imAvatarImageView26.setLayerType(0, null);
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AchieveFriendAvatarState) c05i4, i, (List<? extends Object>) list);
    }

    private final void setAvatarBorderColor(int i, Context context, AvatarImageView avatarImageView) {
        GenericDraweeHierarchy hierarchy;
        if (avatarImageView != null && (hierarchy = avatarImageView.getHierarchy()) != null && hierarchy.getRoundingParams() != null) {
            try {
                RoundingParams roundingParams = avatarImageView.getHierarchy().getRoundingParams();
                if (roundingParams != null) {
                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.achievefriendavatar.AchieveFriendCellUI", "setAvatarBorderColor", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL("AchieveFriendCellHolder", "setAvatarBorder: ", e);
            }
        }
    }

    private final void adaptNewAvatar(AvatarImageView avatarImageView, int i, int i2) {
        GenericDraweeHierarchy hierarchy;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (avatarImageView != null && (hierarchy = avatarImageView.getHierarchy()) != null && hierarchy.getRoundingParams() != null) {
            avatarImageView.getHierarchy().setFadeDuration(0);
            RoundingParams roundingParams = avatarImageView.getHierarchy().getRoundingParams();
            if (roundingParams != null) {
                Intrinsics.checkNotNullExpressionValue(avatarImageView.getContext(), "getContext(...)");
                roundingParams.setBorderWidth(ZoomUtils.LJI(r1, 2));
            }
            RoundingParams roundingParams2 = avatarImageView.getHierarchy().getRoundingParams();
            if (roundingParams2 != null) {
                Intrinsics.checkNotNullExpressionValue(avatarImageView.getContext(), "getContext(...)");
                roundingParams2.setPadding(ZoomUtils.LJI(r1, 1));
            }
            ViewGroup.LayoutParams layoutParams = avatarImageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = i;
                marginLayoutParams.height = i;
                marginLayoutParams.setMarginStart(i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarState r10, int r11, java.util.List<? extends java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarState, int, java.util.List):void");
    }
}
