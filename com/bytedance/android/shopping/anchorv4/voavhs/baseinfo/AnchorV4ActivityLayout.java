package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0D27;
import X.C0XNL;
import X.C323840Cfz;
import X.C337620D5h;
import X.C347140DcT;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.LocalImage;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4ActivityLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4PriceViewContainer;
import com.bytedance.android.shopping.anchorv4.widgets.CountDownLayout;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class AnchorV4ActivityLayout extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener, ActionHubAccessor {
    public Map<Integer, View> a;
    public ActivityVO b;
    public InterfaceC319430CXi c;
    public final QUIManager d;
    public AnchorV4RuleUIModule e;
    public FragmentActivity f;
    public AnchorV4ActivityGroupPresenter g;
    public AnchorV4VM h;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return null;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        AnchorV4VM anchorV4VM = this.h;
        if (anchorV4VM != null) {
            anchorV4VM.Zl1(false);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        LIZLLL(this.b);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.c = hub;
    }

    public static boolean LIZJ(ActivityTime activityTime) {
        if (activityTime == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long startTime = activityTime.getStartTime();
        if (jCurrentTimeMillis > activityTime.getEndTime() || startTime > jCurrentTimeMillis) {
            return false;
        }
        return true;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJ(ActivityVO activityVO) {
        ActivityTime activityTime;
        ActivityTime activityTime2 = null;
        if (activityVO != null) {
            activityTime = activityVO.getActivityTime();
        } else {
            activityTime = null;
        }
        if (LIZJ(activityTime)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zfb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            CountDownLayout countDownLayout = (CountDownLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zfb);
            if (countDownLayout != null) {
                if (activityVO != null) {
                    activityTime2 = activityVO.getActivityTime();
                }
                countDownLayout.LIZIZ(activityTime2);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zfb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.bas45.AnchorV4ActivityLayout", "com_bytedance_android_shopping_anchorv4_voavhs_baseinfo_AnchorV4ActivityLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(ActivityVO activityVO) {
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        if (activityVO == null) {
            return;
        }
        if (activityVO.getActivityIconImage() == null) {
            LIZ(R.id.wk).setVisibility(8);
        } else if (activityVO.getActivityTime() == null && activityVO.getActivityHintText() == null) {
            LIZ(R.id.wk).setVisibility(0);
            ViewGroup.LayoutParams layoutParams3 = LIZ(R.id.wk).getLayoutParams();
            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.wk), layoutParams2);
            }
        } else {
            LIZ(R.id.wk).setVisibility(0);
            ViewGroup.LayoutParams layoutParams4 = LIZ(R.id.wk).getLayoutParams();
            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.topToTop = 0;
                layoutParams.topToBottom = R.id.w1;
                layoutParams.bottomToBottom = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.wk), layoutParams);
            }
        }
        if (activityVO.getActivityTime() == null) {
            LIZ(R.id.w1).setVisibility(8);
        } else {
            LIZ(R.id.w1).setVisibility(0);
        }
        if (activityVO.getActivityHintText() != null) {
            LIZ(R.id.w7).setVisibility(0);
            if (ECAppInfoService.INSTANCE.fontLargeScale()) {
                FontStyle fontStyle = activityVO.getActivityHintText().getFontStyle();
                if (fontStyle != null) {
                    fontStyle.setLine(2);
                }
                ((TextView) LIZ(R.id.w7)).setMaxWidth(((ScreenUtils.getScreenWidth(getContext()) - C357840Dtj.LIZIZ(24)) / 2) - C357840Dtj.LIZIZ(12));
                ((TextView) LIZ(R.id.w7)).setGravity(8388613);
            }
            ((TextElementView) LIZ(R.id.w7)).LJIJJ(activityVO.getActivityHintText());
            View viewLIZ = LIZ(R.id.w2);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(8);
            }
        } else if (LIZJ(activityVO.getActivityTime())) {
            LIZ(R.id.w7).setVisibility(8);
            View viewLIZ2 = LIZ(R.id.w2);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
            CountDownLayout countDownLayout = (CountDownLayout) LIZ(R.id.w2);
            if (countDownLayout != null) {
                countDownLayout.LIZIZ(activityVO.getActivityTime());
            }
        } else {
            View viewLIZ3 = LIZ(R.id.w2);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(8);
            }
        }
        LJ(activityVO);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4ActivityLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = new QUIManager();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d33f9, this);
    }

    public final void LIZIZ(ActivityVO activityVO, FragmentActivity activity, AnchorV4VM viewModel) {
        ECUrlModel remote;
        FragmentActivity fragmentActivity;
        String strTakeIfNotEmpty;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ECUrlModel logoBackground;
        List<View> children;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        List<View> children2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewLIZ = LIZ(R.id.f_);
        if (viewLIZ != null && (children2 = ViewKt.getChildren(viewLIZ)) != null) {
            for (View view : children2) {
                if (!Intrinsics.areEqual(view, LIZ(R.id.w4)) && !Intrinsics.areEqual(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aqr))) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                }
            }
        }
        this.b = activityVO;
        this.f = activity;
        this.h = viewModel;
        viewModel.Hl1(this);
        if (activityVO != null && C323840Cfz.LIZ(activityVO)) {
            setVisibility(0);
            ImageModel activityBgUrl = activityVO.getActivityBgUrl();
            if (activityBgUrl != null) {
                remote = activityBgUrl.getRemote();
            } else {
                remote = null;
            }
            if (remote != null) {
                ECFrescoHelper.loadBitmapSynchronized(activityVO.getActivityBgUrl().getRemote(), -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.0CeB
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                    public final void accept(Object obj) {
                        final Bitmap bitmap = (Bitmap) obj;
                        final AnchorV4ActivityLayout anchorV4ActivityLayout = this.LIZ;
                        TimonTransmit.android_view_View_post(anchorV4ActivityLayout, new Runnable() { // from class: X.0CeY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                anchorV4ActivityLayout.LIZ(R.id.f_).setBackground(new BitmapDrawable(anchorV4ActivityLayout.getContext().getResources(), bitmap));
                            }
                        });
                    }
                });
            } else {
                ImageModel activityBgUrl2 = activityVO.getActivityBgUrl();
                if (activityBgUrl2 != null && activityBgUrl2.getLocal() != null) {
                    View viewLIZ2 = LIZ(R.id.f_);
                    LocalImage local = activityVO.getActivityBgUrl().getLocal();
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    viewLIZ2.setBackground(ImageExtensionsKt.LIZIZ(local, context));
                }
            }
            ImageExtensionsKt.LIZLLL((SimpleDraweeView) LIZ(R.id.wk), activityVO.getActivityIconImage(), null);
            LIZLLL(activityVO);
            TimonTransmit.android_view_View_post(LIZ(R.id.w1), new Runnable() { // from class: X.0Cdk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams3;
                    ConstraintLayout.LayoutParams layoutParams4;
                    if (ECAppInfoService.INSTANCE.fontLargeScale()) {
                        ((AnchorV4PriceViewContainer) this.a.LIZ(R.id.ws)).setMaxWidth((ScreenUtils.getScreenWidth(this.a.getContext()) - C357840Dtj.LIZIZ(32)) - this.a.LIZ(R.id.w1).getMeasuredWidth());
                        ViewGroup.LayoutParams layoutParams5 = this.a.LIZ(R.id.ws).getLayoutParams();
                        if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                            layoutParams4.topToBottom = R.id.wu;
                        }
                        View viewLIZ3 = this.a.LIZ(R.id.wk);
                        ViewGroup.LayoutParams layoutParams6 = viewLIZ3.getLayoutParams();
                        if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                            marginLayoutParams3.topMargin = C357840Dtj.LIZIZ(9);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ3, marginLayoutParams3);
                        }
                    }
                }
            });
            TextElement priceDesc = activityVO.getPriceDesc();
            if (priceDesc != null && C337620D5h.LIZJ(priceDesc.getText())) {
                ((TextElementView) LIZ(R.id.wt)).LJIJJ(priceDesc);
                LIZ(R.id.wt).setVisibility(0);
            } else {
                LIZ(R.id.wt).setVisibility(8);
            }
            TextElement sales = activityVO.getSales();
            if (sales != null) {
                ((TextElementView) LIZ(R.id.wz)).LJIJJ(sales);
                LIZ(R.id.wz).setVisibility(0);
            } else {
                LIZ(R.id.wz).setVisibility(8);
            }
            LIZ(R.id.wz).setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(109)));
            ((PriceElementView) LIZ(R.id.wr)).LJIJJ(activityVO.getPrice());
            ViewGroup.LayoutParams layoutParams4 = LIZ(R.id.wr).getLayoutParams();
            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                if (activityVO.getDiscountPrice() == null) {
                    marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(6);
                } else {
                    marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(8);
                }
            }
            if (activityVO.getDepositPrice() != null) {
                ((PriceElementView) LIZ(R.id.wf)).LJIJJ(activityVO.getDepositPrice());
                ((PriceView) LIZ(R.id.wf)).updatePrice((AnchorV4ActivityLayout$bind$11) new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4ActivityLayout$bind$11
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder) {
                        PriceBuilder it = priceBuilder;
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.setPrefixAlignOffset(0.25f);
                        it.setSuffixAlignOffset(0.25f);
                        return Unit.INSTANCE;
                    }
                });
                LIZ(R.id.wf).setVisibility(0);
            } else {
                LIZ(R.id.wf).setVisibility(8);
            }
            if (activityVO.getDiscountPrice() != null) {
                LIZ(R.id.wh).setVisibility(0);
                ((PriceElementView) LIZ(R.id.wh)).LJIJJ(activityVO.getDiscountPrice());
                ((PriceView) LIZ(R.id.wh)).updatePrice((AnchorV4ActivityLayout$bind$12) new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4ActivityLayout$bind$12
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder) {
                        PriceBuilder it = priceBuilder;
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.setPrefixAlignOffset(0.25f);
                        it.setSuffixAlignOffset(0.25f);
                        return Unit.INSTANCE;
                    }
                });
                if (activityVO.getDiscountPrice().getBgType() == 1) {
                    LIZ(R.id.wh).setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(106)));
                }
                if (activityVO.getDiscountPrice().getBgType() == 0) {
                    View viewLIZ3 = LIZ(R.id.wh);
                    ViewGroup.LayoutParams layoutParams5 = viewLIZ3.getLayoutParams();
                    if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                        marginLayoutParams.setMarginStart(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ3, marginLayoutParams);
                    }
                }
            } else {
                LIZ(R.id.wh).setVisibility(8);
            }
            if (activityVO.getMarketPrice() != null) {
                LIZ(R.id.wp).setVisibility(0);
                ((PriceElementView) LIZ(R.id.wp)).LJIJJ(activityVO.getMarketPrice());
                ((PriceView) LIZ(R.id.wp)).updatePrice(AFLambdaS359S0000000_7.get$arr$(107));
            } else {
                LIZ(R.id.wp).setVisibility(8);
            }
            if (this.g == null) {
                this.g = new AnchorV4ActivityGroupPresenter(activity);
            }
            AnchorV4ActivityGroupPresenter anchorV4ActivityGroupPresenter = this.g;
            Intrinsics.checkNotNull(anchorV4ActivityGroupPresenter);
            ActivityVO activityVO2 = this.b;
            CommonMeta commonMetaBl1 = viewModel.bl1();
            if (activityVO2 != null) {
                if (!Intrinsics.areEqual(activityVO2, anchorV4ActivityGroupPresenter.b)) {
                    ((C0D27) anchorV4ActivityGroupPresenter.a.getValue()).b.setValue(new GroupInfo(0L, CollectionsKt__CollectionsKt.emptyList(), activityVO2.getJoined(), activityVO2.getGroupSize(), activityVO2.getPercent(), activityVO2.getSkuMinPrice(), activityVO2.getSkuMaxPrice(), activityVO2.getGroupId(), "", null));
                }
            } else {
                ((C0D27) anchorV4ActivityGroupPresenter.a.getValue()).b.setValue(null);
            }
            ((C0D27) anchorV4ActivityGroupPresenter.a.getValue()).c.setValue(commonMetaBl1);
            anchorV4ActivityGroupPresenter.b = activityVO2;
            AnchorV4ActivityGroupPresenter anchorV4ActivityGroupPresenter2 = this.g;
            Intrinsics.checkNotNull(anchorV4ActivityGroupPresenter2);
            viewModel.vm1(anchorV4ActivityGroupPresenter2);
            long jLongValue = 0;
            if (activityVO.getGroupId() == 0) {
                LIZ(R.id.j91).setVisibility(8);
            } else {
                LIZ(R.id.j91).setVisibility(0);
                if (this.e == null && (fragmentActivity = this.f) != null) {
                    Intrinsics.checkNotNull(fragmentActivity);
                    AnchorV4RuleUIModule anchorV4RuleUIModule = new AnchorV4RuleUIModule(fragmentActivity, this.h);
                    this.e = anchorV4RuleUIModule;
                    QUIManager qUIManager = this.d;
                    Intrinsics.checkNotNull(anchorV4RuleUIModule);
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    qUIManager.init(anchorV4RuleUIModule, context2);
                    this.d.bind(AnchorV4RuleUIModule.class, null);
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j91)).addView(this.d.rootView());
                }
            }
            PromotionSubsidizedActivity subsidy = activityVO.getSubsidy();
            if (subsidy != null) {
                View viewLIZ4 = LIZ(R.id.f_);
                if (viewLIZ4 != null) {
                    viewLIZ4.setBackground(null);
                }
                View viewLIZ5 = LIZ(R.id.f_);
                if (viewLIZ5 != null && (children = ViewKt.getChildren(viewLIZ5)) != null) {
                    Iterator<T> it = children.iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setVisibility(8);
                    }
                }
                ViewStub viewStub = (ViewStub) LIZ(R.id.w4);
                if (viewStub != null) {
                    viewStub.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aqr);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ap7);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ap4);
                if (activityVO.getSales() != null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    }
                    if (textView != null) {
                        textView.setVisibility(0);
                        textView.setText(activityVO.getSales().getText());
                    }
                } else {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                }
                LJ(activityVO);
                GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aqp);
                if (genericDraweeView != null && (logoBackground = subsidy.getLogoBackground()) != null) {
                    ViewGroup.LayoutParams layoutParams6 = genericDraweeView.getLayoutParams();
                    if (layoutParams6 != null) {
                        layoutParams6.width = C357840Dtj.LIZIZ(Integer.valueOf(logoBackground.getWidth()));
                        layoutParams6.height = C357840Dtj.LIZIZ(Integer.valueOf(logoBackground.getHeight()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams6);
                    }
                    ECFrescoHelper.bindImage(genericDraweeView, logoBackground);
                }
                GenericDraweeView genericDraweeView2 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ap8);
                if (genericDraweeView2 != null) {
                    ECFrescoHelper.bindImage(genericDraweeView2, subsidy.getBeltBackground());
                }
                GenericDraweeView genericDraweeView3 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ap6);
                if (genericDraweeView3 != null) {
                    ECUrlModel sellPriceIcon = subsidy.getSellPriceIcon();
                    if (sellPriceIcon != null && (layoutParams3 = genericDraweeView3.getLayoutParams()) != null) {
                        layoutParams3.width = C357840Dtj.LIZIZ(Integer.valueOf(sellPriceIcon.getWidth()));
                        layoutParams3.height = C357840Dtj.LIZIZ(Integer.valueOf(sellPriceIcon.getHeight()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView3, layoutParams3);
                    }
                    ECFrescoHelper.bindImage(genericDraweeView3, subsidy.getSellPriceIcon());
                }
                com.bytedance.android.ec.core.widget.PriceView priceView = (com.bytedance.android.ec.core.widget.PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ap5);
                if (priceView != null) {
                    Long sellPrice = subsidy.getSellPrice();
                    if (sellPrice != null) {
                        jLongValue = sellPrice.longValue();
                    }
                    priceView.setPriceText(C347140DcT.LJ(jLongValue));
                    if (subsidy.getSellPrice() != null && subsidy.getMaxSellPrice() != null && !Intrinsics.areEqual(subsidy.getMaxSellPrice(), subsidy.getSellPrice())) {
                        priceView.setExtraText(getResources().getString(R.string.__res_0x7f11193c));
                    } else {
                        priceView.setExtraText("");
                    }
                    ECUrlModel logoBackground2 = subsidy.getLogoBackground();
                    if (logoBackground2 != null) {
                        int width = logoBackground2.getWidth();
                        Long sellPrice2 = subsidy.getSellPrice();
                        if (sellPrice2 != null) {
                            if (sellPrice2.longValue() / 100 > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                ViewGroup.LayoutParams layoutParams7 = priceView.getLayoutParams();
                                if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams7) != null) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
                                    layoutParams2.startToStart = 0;
                                    layoutParams2.endToEnd = 0;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(priceView, layoutParams2);
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams8 = priceView.getLayoutParams();
                                if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams8) != null) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = C357840Dtj.LIZIZ(12);
                                    layoutParams.startToStart = 0;
                                    layoutParams.endToEnd = -1;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(priceView, layoutParams);
                                }
                            }
                        }
                        priceView.setMaxWidth(C357840Dtj.LIZIZ(Integer.valueOf(width)) - C357840Dtj.LIZIZ(18));
                    }
                }
                if (C337620D5h.LIZJ(subsidy.getSubsidizedPriceDesc())) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ard);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ard);
                    if (textView2 != null) {
                        textView2.setText(subsidy.getSubsidizedPriceDesc());
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ard);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                    }
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aqz);
                String marketPriceDesc = subsidy.getMarketPriceDesc();
                if (marketPriceDesc != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(marketPriceDesc)) != null) {
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                        textView3.setText(strTakeIfNotEmpty);
                        return;
                    }
                    return;
                }
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    return;
                }
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aqr);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                return;
            }
            return;
        }
        setVisibility(8);
    }
}
