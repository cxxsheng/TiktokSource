package com.bytedance.android.shopping.feed.widget.inflowcardtitle;

import X.C051U;
import X.C0D55;
import X.C0XNL;
import X.C337190D3q;
import X.C337470D4s;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class InFlowCardTitleView extends FrameLayout {
    public final TextView a;
    public int b;
    public final View c;
    public Disposable d;

    public void setTitleTextSize(float f) {
        float f2 = C0D55.LIZ;
        C0D55.LIZJ(this.a, 2, f);
    }

    public void setTitleTextStyle(int i) {
        TextView textView = this.a;
        if (textView != null) {
            C337470D4s.LJFF(textView, textView.getPaint(), i);
        }
    }

    public static boolean LIZIZ(ECUrlModel eCUrlModel) {
        List<String> urlList;
        if (eCUrlModel.getUri() != null || ((urlList = eCUrlModel.getUrlList()) != null && !urlList.isEmpty())) {
            return true;
        }
        return false;
    }

    public void setTitleTextColor(int i) {
        TextView textView = this.a;
        if (textView != null) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getColor(context, i));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.inflowcardtitle.InFlowCardTitleView", "com_bytedance_android_shopping_feed_widget_inflowcardtitle_InFlowCardTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFlowCardTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408de});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.b = typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ddd, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ddd, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        textView.setMaxLines(this.b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        textView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.TextReverse));
        C0D55.LIZJ(textView, 2, 17.0f);
        C0D55.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    public final void LIZ(String str, ECUrlModel eCUrlModel, PromotionProductBannerStruct promotionProductBannerStruct, final boolean z, final C051U c051u) {
        int height;
        int height2;
        ECUrlModel icon;
        ECUrlModel icon2;
        ECUrlModel icon3;
        ArrayList arrayList = new ArrayList();
        if (eCUrlModel != null && LIZIZ(eCUrlModel)) {
            arrayList.add(eCUrlModel);
        }
        if (promotionProductBannerStruct != null && (icon2 = promotionProductBannerStruct.getIcon()) != null && LIZIZ(icon2) && (icon3 = promotionProductBannerStruct.getIcon()) != null) {
            arrayList.add(icon3);
        }
        int i = 16;
        if (eCUrlModel != null) {
            height = eCUrlModel.getHeight();
        } else {
            height = 16;
        }
        if (promotionProductBannerStruct != null && (icon = promotionProductBannerStruct.getIcon()) != null) {
            height2 = icon.getHeight();
        } else {
            height2 = 16;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(height, height2);
        if (iCoerceAtLeast > 0) {
            i = iCoerceAtLeast;
        }
        Disposable disposableBuildPicturesTextSpan = SpanUtil.INSTANCE.buildPicturesTextSpan(arrayList, str, 4.0f, (int) C0D55.LIZ(i), this.a, Float.valueOf(4.0f));
        if (disposableBuildPicturesTextSpan != null) {
            this.d = disposableBuildPicturesTextSpan;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.051T
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051T.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051T c051t, View view) {
                C051U c051u2;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051t.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.inflowcardtitle.InFlowCardTitleView$bind$3", "com_bytedance_android_shopping_feed_widget_inflowcardtitle_InFlowCardTitleView$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (z && (c051u2 = c051u) != null) {
                    c051u2.LIZ();
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
