package com.bytedance.android.shopping.inflow.detail.viewholder.info;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C08N1;
import X.C0XNL;
import X.C1886380z4z;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.CountDown;
import com.bytedance.android.ec.model.response.anchorv3.ElementBlock;
import com.bytedance.android.ec.model.response.anchorv3.MarketingBanner;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class MarketingBannerLayout extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener {
    public static final C1886380z4z e = new C1886380z4z("ec_goods_feed", "ec_goods_feed_default");
    public final LinearLayout a;
    public final LinearLayout b;
    public C08N1 c;
    public final ECDraweeView d;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
        ECLogService.INSTANCE.tag("marketing_card").i("countdown on start");
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown uiCountDown = companion.getCountDown(context, j, false);
        C08N1 c08n1 = this.c;
        if (c08n1 != null) {
            Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
            c08n1.b.setText(uiCountDown.getHourString());
            c08n1.c.setText(uiCountDown.getMinuteString());
            c08n1.d.setText(uiCountDown.getSecondString());
        }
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf6.de.vie.inf7.MarketingBannerLayout", "com_bytedance_android_shopping_inflow_detail_viewholder_info_MarketingBannerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketingBannerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d6d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.on6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v___res_0x7f0a91ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.StringBuilder] */
    public final void LIZ(final MarketingBanner marketingBanner, final boolean z) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(marketingBanner, "marketingBanner");
        this.c = null;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new StringBuilder("");
        List<ElementBlock> leftContent = marketingBanner.getLeftContent();
        if (leftContent != null) {
            Iterator<T> it = leftContent.iterator();
            while (it.hasNext()) {
                String text = ((ElementBlock) it.next()).getText();
                if (text != null) {
                    ?? r0 = (StringBuilder) objectRef.element;
                    r0.append(text);
                    objectRef.element = r0;
                }
            }
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        String string = ((StringBuilder) objectRef.element).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Integer type = marketingBanner.getType();
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIZ(context, true, z, string, iIntValue);
        ImageHelper.LJ(this.d, marketingBanner.getBgImgUrl(), e, null, null, 120);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DJz
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                int iIntValue2;
                Intrinsics.checkNotNullParameter(v, "v");
                if (StringUtilKt.isNotNullOrEmpty(marketingBanner.getJumpUrl())) {
                    ECRouterService.INSTANCE.openSchema(v.getContext(), marketingBanner.getJumpUrl());
                    FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                    Context context2 = this.getContext();
                    String string2 = objectRef.element.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    Integer type2 = marketingBanner.getType();
                    if (type2 != null) {
                        iIntValue2 = type2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    boolean z2 = z;
                    feedProductEventTracker2.getClass();
                    FeedProductEventTracker.LJJIL(context2, true, z2, string2, iIntValue2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 3);
            }
        });
        this.d.setCornerRadius(C357840Dtj.LIZIZ(4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        List<ElementBlock> leftContent2 = marketingBanner.getLeftContent();
        if (leftContent2 != null) {
            Iterator<T> it2 = leftContent2.iterator();
            while (it2.hasNext()) {
                LIZIZ((ElementBlock) it2.next(), this.a);
            }
        }
        List<ElementBlock> rightContent = marketingBanner.getRightContent();
        if (rightContent != null) {
            Iterator<T> it3 = rightContent.iterator();
            while (it3.hasNext()) {
                LIZIZ((ElementBlock) it3.next(), this.b);
            }
        }
        C08N1 c08n1 = this.c;
        if (c08n1 != null) {
            ActivityCountDownTimer.Companion.getInstance().startCountDown(System.currentTimeMillis() / 1000, c08n1.getEndTime(), this, null);
        }
    }

    public final void LIZIZ(ElementBlock elementBlock, LinearLayout linearLayout) {
        int width;
        int height;
        View view;
        Number numberValueOf;
        Number numberValueOf2;
        Long lValueOf;
        View view2 = new View(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int type = elementBlock.getType();
        if (type != 1) {
            if (type != 2) {
                if (type != 3) {
                    if (type != 4) {
                        view = view2;
                        if (type == 5) {
                            CountDown countDown = elementBlock.getCountDown();
                            if (countDown != null) {
                                lValueOf = Long.valueOf(countDown.getEndTime());
                            } else {
                                lValueOf = null;
                            }
                            Context context = getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C08N1 c08n1 = new C08N1(lValueOf, context);
                            this.c = c08n1;
                            view = c08n1;
                        }
                    } else {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
                        ECUrlModel image = elementBlock.getImage();
                        if (image != null) {
                            numberValueOf = Integer.valueOf(image.getWidth());
                        } else {
                            numberValueOf = Double.valueOf(5.25d);
                        }
                        marginLayoutParams.width = C357840Dtj.LIZIZ(numberValueOf);
                        ECUrlModel image2 = elementBlock.getImage();
                        if (image2 != null) {
                            numberValueOf2 = Integer.valueOf(image2.getHeight());
                        } else {
                            numberValueOf2 = Double.valueOf(9.5d);
                        }
                        marginLayoutParams.height = C357840Dtj.LIZIZ(numberValueOf2);
                        ImageHelper.LIZIZ(eCDraweeView, elementBlock.getImage(), e, null, null, null, null);
                        view = eCDraweeView;
                    }
                } else {
                    View view3 = new View(getContext());
                    marginLayoutParams.width = C357840Dtj.LIZIZ(Long.valueOf(elementBlock.getBlankWidth()));
                    view = view3;
                }
            } else {
                TextView textView = new TextView(getContext());
                textView.setText(elementBlock.getText());
                textView.setTextSize(12.0f);
                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                String textColor = elementBlock.getTextColor();
                eCColorUtils.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(textColor);
                view = textView;
                if (numLIZIZ != null) {
                    textView.setTextColor(numLIZIZ.intValue());
                    view = textView;
                }
            }
        } else {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ECDraweeView eCDraweeView2 = new ECDraweeView(context3, null, 0);
            ECUrlModel avatars = elementBlock.getAvatars();
            if (avatars != null) {
                width = avatars.getWidth();
            } else {
                width = 38;
            }
            marginLayoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(width));
            ECUrlModel avatars2 = elementBlock.getAvatars();
            if (avatars2 != null) {
                height = avatars2.getHeight();
            } else {
                height = 14;
            }
            marginLayoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(height));
            ImageHelper.LIZIZ(eCDraweeView2, elementBlock.getAvatars(), e, null, null, null, null);
            view = eCDraweeView2;
        }
        linearLayout.addView(view, marginLayoutParams);
    }
}
