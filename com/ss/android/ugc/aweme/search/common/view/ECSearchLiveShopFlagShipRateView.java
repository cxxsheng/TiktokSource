package com.ss.android.ugc.aweme.search.common.view;

import X.C0XNL;
import X.C2226908hE;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.LiveInnerShopInfo;
import com.ss.android.ugc.aweme.discover.model.TagInfo;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class ECSearchLiveShopFlagShipRateView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final DuxImageView getCharacterFenImgView() {
        return (DuxImageView) this.d.getValue();
    }

    private final DuxTextView getScoreTextView() {
        return (DuxTextView) this.c.getValue();
    }

    public final SmartImageView getScoreBgDraweeView() {
        return (SmartImageView) this.b.getValue();
    }

    public final SmartImageView getShopTagDraweeView() {
        return (SmartImageView) this.a.getValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.ecs61", "com_ss_android_ugc_aweme_search_common_view_ECSearchLiveShopFlagShipRateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(LiveInnerShopInfo liveInnerShopInfo) {
        TagInfo flagshipTag = liveInnerShopInfo.getFlagshipTag();
        if (flagshipTag != null) {
            D1(flagshipTag.getIcon(), getShopTagDraweeView());
            H1(flagshipTag.getWidth(), flagshipTag.getHeight(), new ALambdaS958S0100000_21(this, 47));
        } else {
            getShopTagDraweeView().setVisibility(8);
        }
        TagInfo scoreTag = liveInnerShopInfo.getScoreTag();
        if (scoreTag != null) {
            D1(scoreTag.getIcon(), getScoreBgDraweeView());
            H1(scoreTag.getWidth(), scoreTag.getHeight(), new ALambdaS958S0100000_21(this, 48));
        }
        DuxTextView scoreTextView = getScoreTextView();
        String score = liveInnerShopInfo.getScore();
        if (score != null && AnchorV3ParamKt.isNotNullOrEmpty(score)) {
            String score2 = liveInnerShopInfo.getScore();
            if (score2 == null) {
                score2 = "";
            }
            scoreTextView.setText(score2);
            scoreTextView.setTextSize(1, 14.0f);
            scoreTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c08645"));
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(scoreTextView.getContext().getAssets(), "font/DINNextLTPro-BoldItalic.ttf");
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
                scoreTextView.setTypeface(typefaceCreateFromAsset);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.ecs61", "birep8i", "java/lang/Exception", ProfileManager.VERSION);
            }
            getCharacterFenImgView().setVisibility(0);
            return;
        }
        scoreTextView.setText("暂无评分");
        scoreTextView.setTypeface(Typeface.DEFAULT);
        scoreTextView.setTextSize(1, 10.0f);
        scoreTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        getCharacterFenImgView().setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECSearchLiveShopFlagShipRateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(String str, SmartImageView smartImageView) {
        if (smartImageView != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(str, CollectionsKt__CollectionsJVMKt.listOf(str)));
            lightenImageRequestBuilderLoad.callerId("ECSearchLiveShopCardViewHolder");
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void H1(Integer num, Integer num2, Function2<? super Integer, ? super Integer, Unit> function2) {
        int iIntValue = 0;
        if (num2 != null && num2.intValue() != 0) {
            float fIntValue = 16.0f / num2.intValue();
            if (num != null) {
                iIntValue = num.intValue();
            }
            function2.invoke(Integer.valueOf(UnitExtKt.getDp2px(fIntValue * iIntValue)), Integer.valueOf(UnitExtKt.getDp2px(16.0f)));
            return;
        }
        function2.invoke(0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchLiveShopFlagShipRateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 889));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 887));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 888));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 886));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0e38, this);
    }
}
