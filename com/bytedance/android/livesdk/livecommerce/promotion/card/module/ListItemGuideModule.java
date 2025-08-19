package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0XNL;
import X.C1886380z4z;
import X.C612440NtP;
import X.C621580OJl;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.response.action.ECShowPromotionCardGuide;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ListItemGuideModule extends ECDraweeView {
    public LivePromotionCardArgs a;
    public Function0<Unit> b;
    public C621580OJl c;
    public final Lazy d;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final Runnable getHideRunnable() {
        return (Runnable) this.d.getValue();
    }

    public final void setArgument(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
    }

    public final void LJIIL(boolean z) {
        C621580OJl c621580OJl;
        LivePromotionCardArgs livePromotionCardArgs;
        PromotionListEventActionImpl promotionListEventActionImpl;
        String strAppendIndexIfInList;
        TimonTransmit.android_view_View_removeCallbacks(this, getHideRunnable());
        if (getVisibility() == 0 && (c621580OJl = this.c) != null && (livePromotionCardArgs = this.a) != null && (promotionListEventActionImpl = livePromotionCardArgs.LJII) != null) {
            PromotionParams promotionParams = c621580OJl.b;
            LivePromotionCardArgument.BtmInfo btmInfo = livePromotionCardArgs.getBtmInfo();
            if (btmInfo != null) {
                strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemGuideModule$hideGuide$1$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((LivePromotionCardArgument.BtmInfo) obj).getGuideModuleBtm();
                    }
                }, c621580OJl.a.getIronIndex());
            } else {
                strAppendIndexIfInList = null;
            }
            promotionListEventActionImpl.LJI(true, promotionParams, z, strAppendIndexIfInList);
        }
        setVisibility(8);
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemGuideModule", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemGuideModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListItemGuideModule(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJI(C621580OJl promotionParams, Function0<Unit> clearGuideData) {
        String bizName;
        PromotionListEventActionImpl promotionListEventActionImpl;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(clearGuideData, "clearGuideData");
        this.c = promotionParams;
        this.b = clearGuideData;
        ECShowPromotionCardGuide eCShowPromotionCardGuide = promotionParams.a.getClientData().LJ;
        String strAppendIndexIfInList = null;
        if (eCShowPromotionCardGuide != null) {
            bizName = eCShowPromotionCardGuide.getBizName();
        } else {
            bizName = null;
        }
        if (bizName != null && eCShowPromotionCardGuide.getUrl() != null && getVisibility() != 0) {
            LivePromotionCardArgs livePromotionCardArgs = this.a;
            if (livePromotionCardArgs != null && (promotionListEventActionImpl = livePromotionCardArgs.LJII) != null) {
                PromotionParams promotionParams2 = promotionParams.b;
                LivePromotionCardArgument.BtmInfo btmInfo = livePromotionCardArgs.getBtmInfo();
                if (btmInfo != null) {
                    strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemGuideModule$bindData$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((LivePromotionCardArgument.BtmInfo) obj).getGuideModuleBtm();
                        }
                    }, promotionParams.a.getIronIndex());
                }
                promotionListEventActionImpl.LJI(false, promotionParams2, false, strAppendIndexIfInList);
            }
            setVisibility(0);
            String url = eCShowPromotionCardGuide.getUrl();
            C1886380z4z.LJII.getClass();
            ImageHelper.LJ(this, url, C612440NtP.LIZIZ("ec_live_promotion_list_guide_image"), null, null, 120);
            TimonTransmit.android_view_View_postDelayed(this, getHideRunnable(), eCShowPromotionCardGuide.getShowTime());
            return;
        }
        LJIIL(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemGuideModule(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, BuildConfig.VERSION_CODE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2((Object) this, 815));
        setAutoPlayAnimation(true);
    }
}
