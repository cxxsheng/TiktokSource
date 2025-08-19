package com.ss.android.ugc.aweme.feed.widget.activities.comment;

import X.AbstractC915910Zpi;
import X.C0BH7;
import X.C0XNL;
import X.C915900Zph;
import X.C924100a2v;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesCommentView extends C0BH7 {
    public final View b;
    public final CommentFlipper c;
    public final Lazy d;
    public final Lazy e;

    public final CommentFlipper getCommentFlipper() {
        return this.c;
    }

    public final View getContainerView() {
        return this.b;
    }

    private final AnimationSet getDefaultSlideInAnim() {
        return (AnimationSet) this.d.getValue();
    }

    private final AnimationSet getDefaultSlideOutAnim() {
        return (AnimationSet) this.e.getValue();
    }

    @Override // X.C0BH7, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.act18.com4.PreviewActivitiesCommentView", "com_ss_android_ugc_aweme_feed_widget_activities_comment_PreviewActivitiesCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewActivitiesCommentView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2255, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d_i_res_0x7f0a202c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (CommentFlipper) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(565));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(566));
    }

    public final void LIZJ(AbstractC915910Zpi newCommentData) {
        ImageModel icon;
        boolean z;
        Intrinsics.checkNotNullParameter(newCommentData, "newCommentData");
        CommentFlipper commentFlipper = this.c;
        PreviewPromotionSyncData previewPromotionSyncData = getPreviewPromotionSyncData();
        if (previewPromotionSyncData != null) {
            icon = previewPromotionSyncData.getIcon();
        } else {
            icon = null;
        }
        commentFlipper.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNextCommentView  ");
        if (commentFlipper.getHideCommentView() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (commentFlipper.getHideCommentView() == null) {
            Context context = commentFlipper.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C915900Zph c915900Zph = new C915900Zph(context);
            c915900Zph.LIZ(icon, newCommentData);
            commentFlipper.LIZ(c915900Zph);
        } else {
            C915900Zph hideCommentView = commentFlipper.getHideCommentView();
            if (hideCommentView != null) {
                hideCommentView.LIZ(icon, newCommentData);
            }
        }
        commentFlipper.showNext();
    }

    @Override // X.C0BH7
    public final void LIZ(PreviewPromotionSyncData previewPromotionSyncData) {
        LinkedList<AbstractC915910Zpi> hotCommentList;
        AbstractC915910Zpi abstractC915910Zpi;
        boolean z;
        AnimationSet defaultSlideInAnim;
        AnimationSet defaultSlideOutAnim;
        this.a = previewPromotionSyncData;
        if (previewPromotionSyncData != null && (hotCommentList = previewPromotionSyncData.getHotCommentList()) != null && (abstractC915910Zpi = (AbstractC915910Zpi) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(hotCommentList)) != null) {
            CommentFlipper commentFlipper = this.c;
            ImageModel icon = previewPromotionSyncData.getIcon();
            if (ABManager.getInstance().getBooleanValue(true, "live_preview_hot_comment_anim_exp", 31744, false)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !C924100a2v.LIZIZ) {
                defaultSlideInAnim = getDefaultSlideInAnim();
            } else {
                defaultSlideInAnim = null;
            }
            if (!ABManager.getInstance().getBooleanValue(true, "live_preview_hot_comment_anim_exp", 31744, false) && !C924100a2v.LIZIZ) {
                defaultSlideOutAnim = getDefaultSlideOutAnim();
            } else {
                defaultSlideOutAnim = null;
            }
            commentFlipper.getClass();
            RemoveViewLancet.addHookInfoIfEnabled(commentFlipper);
            commentFlipper.removeAllViews();
            commentFlipper.a.clear();
            commentFlipper.setOutAnimation(null);
            commentFlipper.setInAnimation(null);
            Context context = commentFlipper.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C915900Zph c915900Zph = new C915900Zph(context);
            c915900Zph.LIZ(icon, abstractC915910Zpi);
            commentFlipper.LIZ(c915900Zph);
            if (commentFlipper.getInAnimation() == null) {
                commentFlipper.setInAnimation(defaultSlideInAnim);
            }
            if (commentFlipper.getOutAnimation() == null) {
                commentFlipper.setOutAnimation(defaultSlideOutAnim);
            }
        }
    }
}
