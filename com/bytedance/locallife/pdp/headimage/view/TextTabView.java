package com.bytedance.locallife.pdp.headimage.view;

import X.C08NU;
import X.C0XNL;
import X.C1906080zal;
import X.C2181008Zp;
import X.C2182508a4;
import X.C2193208bn;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class TextTabView extends RoundLinearLayout {
    public final HorizontalScrollView b;
    public final LinearLayout c;
    public final View d;
    public final DuxTextView e;
    public final LinkedHashMap<C2193208bn, DuxTextView> f;
    public C08NU g;
    public int h;

    public final void setOnTabSelectListener(C08NU c08nu) {
        this.g = c08nu;
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.TextTabView", "com_bytedance_locallife_pdp_headimage_view_TextTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCurrentIndex(int i) {
        DuxTextView duxTextView = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append('/');
        sb.append(this.h);
        duxTextView.setText(StringBuilderCache.release(sb));
        Set<Map.Entry<C2193208bn, DuxTextView>> setEntrySet = this.f.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "tabTextMap.entries");
        boolean z = false;
        for (Map.Entry entry : CollectionsKt___CollectionsKt.reversed(setEntrySet)) {
            if (i >= ((C2193208bn) entry.getKey()).LIZ() && !z) {
                ((TextView) entry.getValue()).setSelected(true);
                z = true;
            } else {
                ((TextView) entry.getValue()).setSelected(false);
            }
        }
    }

    public final void setVO(C2181008Zp vo) {
        int size;
        int iRoundToInt;
        int iLIZIZ;
        float fMeasureText;
        Intrinsics.checkNotNullParameter(vo, "vo");
        List<C2193208bn> listLIZ = vo.LIZ();
        if (listLIZ != null) {
            size = listLIZ.size();
        } else {
            size = 0;
        }
        if (size <= 1) {
            this.c.setVisibility(8);
            this.d.setVisibility(8);
            this.h = vo.LIZIZ();
            setCurrentIndex(0);
            return;
        }
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        this.f.clear();
        List<C2193208bn> listLIZ2 = vo.LIZ();
        if (listLIZ2 != null) {
            iRoundToInt = 0;
            int i = 0;
            for (Object obj : listLIZ2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2193208bn c2193208bn = (C2193208bn) obj;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                duxTextView.setTextColor(ContextCompat.getColorStateList(duxTextView.getContext(), R.color.__res_0x7f0611a4));
                duxTextView.setText(c2193208bn.LIZIZ());
                C2182508a4.LJ(duxTextView, 10.0f);
                C2182508a4.LJFF(duxTextView, LivePhotoEditExperiments.DEFAULT);
                duxTextView.setPadding(C1906080zal.LIZIZ(8), 0, C1906080zal.LIZIZ(8), 0);
                iRoundToInt += MathKt__MathJVMKt.roundToInt(duxTextView.getPaint().measureText(c2193208bn.LIZIZ())) + C1906080zal.LIZIZ(16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS18S0200000_4(this, c2193208bn, 66));
                duxTextView.setBackgroundResource(R.drawable.__res_0x7f08428e);
                this.c.addView(duxTextView);
                this.f.put(c2193208bn, duxTextView);
                i = i2;
            }
        } else {
            iRoundToInt = 0;
        }
        HorizontalScrollView horizontalScrollView = this.b;
        ViewGroup.LayoutParams layoutParams = horizontalScrollView.getLayoutParams();
        if (iRoundToInt > C1906080zal.LIZIZ(165)) {
            iLIZIZ = C1906080zal.LIZIZ(165);
        } else {
            iLIZIZ = iRoundToInt;
        }
        layoutParams.width = iLIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(horizontalScrollView, layoutParams);
        LinearLayout linearLayout = this.c;
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        layoutParams2.width = iRoundToInt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        this.h = vo.LIZIZ();
        DuxTextView duxTextView2 = this.e;
        ViewGroup.LayoutParams layoutParams3 = duxTextView2.getLayoutParams();
        TextPaint paint = this.e.getPaint();
        if (paint != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.h);
            sb.append('/');
            sb.append(this.h);
            fMeasureText = paint.measureText(StringBuilderCache.release(sb));
        } else {
            fMeasureText = 0.0f;
        }
        layoutParams3.width = MathKt__MathJVMKt.roundToInt(fMeasureText) + 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams3);
        setCurrentIndex(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTabView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new LinkedHashMap<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21a4, this, true);
        setOrientation(0);
        setGravity(16);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sr_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.scroll_view)");
        this.b = (HorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wzd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.scroll_view_container)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_t_res_0x7f0a852c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.split_line)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.count_text)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = duxTextView;
        C2182508a4.LJ(duxTextView, 10.0f);
    }
}
