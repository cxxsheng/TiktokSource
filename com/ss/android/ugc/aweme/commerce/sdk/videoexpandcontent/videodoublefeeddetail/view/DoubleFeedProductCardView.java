package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view;

import X.C047S;
import X.C0DOK;
import X.C0XNL;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1392005Qd;
import X.C1894460zI1;
import X.C1EEM;
import X.C618600O7z;
import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStoreEntryStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SquareImageView;
import com.ss.android.ugc.aweme.commerce.sdk.extensions.GoodPriceInfoVO;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductFeedbackView;
import com.ss.android.ugc.aweme.commerce.sdk.widget.PriceView;
import com.ss.android.ugc.aweme.commerce.sdk.widget.RoundedLinearLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DoubleFeedProductCardView extends FrameLayout {
    public final FrameLayout a;
    public final SquareImageView b;
    public final TextView c;
    public final TextView d;
    public final PriceView e;
    public final RoundedLinearLayout f;
    public final PriceView g;
    public final TextView h;
    public final TextView i;
    public final WidthConstraintLinearLayout j;
    public final LinearLayout k;
    public final ECDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f9119m;
    public final DoubleFeedProductFeedbackView n;
    public Promotion o;
    public Integer p;
    public DoubleFeedViewModel q;
    public int r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f9120t;
    public PromotionProductStoreEntryStruct u;
    public CommonCard v;

    private final void setRecommendReason(String str) {
        int i;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            if (C1027390cjW.LIZ(str)) {
                i = 0;
            } else {
                i = 8;
            }
            textView2.setVisibility(i);
        }
    }

    private final void setImage(ECUrlModel eCUrlModel) {
        String firstUrl;
        SquareImageView squareImageView;
        int width;
        if (eCUrlModel != null) {
            firstUrl = eCUrlModel.getFirstUrl();
        } else {
            firstUrl = null;
        }
        if (C1027390cjW.LIZ(firstUrl) && (squareImageView = this.b) != null) {
            C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
            C0DOK.LIZ(c1894460zI1).setCallerContext(squareImageView, "ec_goods_feed", "glass_product_card");
            IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(c1894460zI1);
            int height = -1;
            if (eCUrlModel != null) {
                width = eCUrlModel.getWidth();
                height = eCUrlModel.getHeight();
            } else {
                width = -1;
            }
            iECHostFrescoServiceLIZ.bindImage((SimpleDraweeView) squareImageView, eCUrlModel, width, height);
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedProductCardView", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setPrice(GoodPriceInfoVO goodPriceInfoVO) {
        if (goodPriceInfoVO != null) {
            if (goodPriceInfoVO.getPricePreText() != null) {
                TextView textView = this.i;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.i;
                if (textView2 != null) {
                    textView2.setText(goodPriceInfoVO.getPricePreText());
                }
            } else {
                TextView textView3 = this.i;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            }
            PriceView priceView = this.e;
            if (priceView != null) {
                priceView.updatePrice(new ALambdaS480S0200000_7(this, goodPriceInfoVO, BuildConfig.VERSION_CODE));
                return;
            }
            return;
        }
        PriceView priceView2 = this.e;
        if (priceView2 == null) {
            return;
        }
        priceView2.updatePrice(AFLambdaS359S0000000_7.get$arr$(325));
    }

    private final void setSales(Long l) {
        if (l != null && l.longValue() != 0) {
            TextView textView = this.h;
            if (textView != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(C1392005Qd.LIZIZ(context, R.string.__res_0x7f111894, l));
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setText((CharSequence) null);
        }
        TextView textView4 = this.h;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }

    private final void setShopEntranceInfo(PromotionProductStoreEntryStruct promotionProductStoreEntryStruct) {
        String firstUrl;
        this.u = promotionProductStoreEntryStruct;
        if (promotionProductStoreEntryStruct == null) {
            View view = this.s;
            if (view != null) {
                view.setVisibility(8);
            }
            LinearLayout linearLayout = this.k;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        ECUrlModel shopLogo = promotionProductStoreEntryStruct.getShopLogo();
        if (shopLogo != null) {
            firstUrl = shopLogo.getFirstUrl();
        } else {
            firstUrl = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(firstUrl);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        ECDraweeView eCDraweeView = this.l;
        if (eCDraweeView != null) {
            eCDraweeView.setController(abstractDraweeControllerBuild);
        }
        TextView textView = this.f9119m;
        if (textView != null) {
            textView.setText(promotionProductStoreEntryStruct.getShopName());
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.k;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        C1EEM.LJI(getContext(), "show_store_entrance", this.q, this.o, promotionProductStoreEntryStruct.getShopAuthorId());
    }

    public final void LIZ(String str) {
        if (str != null && this.r != 3) {
            TextView textView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, C047S.LIZ(4), 0);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0811b2));
            textView.setText(str);
            textView.setVisibility(0);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setTextColor(C1392005Qd.LIZ(context2, R.color.__res_0x7f060857));
            textView.setTextSize(1, 10.0f);
            WidthConstraintLinearLayout widthConstraintLinearLayout = this.j;
            if (widthConstraintLinearLayout != null) {
                widthConstraintLinearLayout.addView(textView, layoutParams);
            }
            this.r++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedProductCardView(Context context) throws Exception {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1027220cjF.LIZIZ().getViewByAsyncInflater(context, R.layout.__res_0x7f0d0d1d, this, true) == null) {
            C618600O7z.LIZ(context, R.layout.__res_0x7f0d0d1d, this, true);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyj);
        this.a = frameLayout;
        this.b = (SquareImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyf);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyq);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyl);
        this.e = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyg);
        this.f = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyd);
        this.g = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyc);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyk);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyh);
        this.j = (WidthConstraintLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyi);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyn);
        this.k = linearLayout;
        this.l = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyo);
        this.f9119m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gym);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b2a);
        this.n = (DoubleFeedProductFeedbackView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gye);
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS20S0200000_7(context, this, 42));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, new View.OnLongClickListener() { // from class: X.08Q3
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08Q3.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08Q3 c08q3, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08q3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedProductCardView$2", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedProductCardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    DoubleFeedProductCardView doubleFeedProductCardView = c08q3.a;
                    DoubleFeedProductFeedbackView doubleFeedProductFeedbackView = doubleFeedProductCardView.n;
                    if (doubleFeedProductFeedbackView != null) {
                        doubleFeedProductFeedbackView.LIZIZ(doubleFeedProductCardView, true);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS20S0200000_7(context, this, 43));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x042d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard r24, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel r25, java.lang.Integer r26, androidx.recyclerview.widget.RecyclerView r27, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, io.reactivex.disposables.CompositeDisposable r30) {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView.LIZIZ(com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel, java.lang.Integer, androidx.recyclerview.widget.RecyclerView, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter, kotlin.jvm.functions.Function0, io.reactivex.disposables.CompositeDisposable):void");
    }
}
