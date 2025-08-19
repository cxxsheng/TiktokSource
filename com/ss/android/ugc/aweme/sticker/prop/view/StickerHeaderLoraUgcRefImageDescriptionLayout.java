package com.ss.android.ugc.aweme.sticker.prop.view;

import X.C0XNL;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class StickerHeaderLoraUgcRefImageDescriptionLayout extends LinearLayout {
    public static final int g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public final LinearLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final TextView f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerHeaderLoraUgcRefImageDescriptionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setClickListenerForEditBtn(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, clickListener, 1098));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.v.StickerHeaderLoraUgcRefImageDescriptionLayout", "com_ss_android_ugc_aweme_sticker_prop_view_StickerHeaderLoraUgcRefImageDescriptionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StickerHeaderLoraUgcRefImageDescriptionLayout(Context context, AttributeSet attributeSet, int i2) {
        float f;
        int i3;
        AttributeSet attributeSet2 = (i2 & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet2, 0);
        setOrientation(1);
        if (!TiktokSkinHelper.isNightMode()) {
            f = 0.6f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
        if (!TiktokSkinHelper.isNightMode()) {
            i3 = R.color.__res_0x7f06126c;
        } else {
            i3 = R.color.__res_0x7f06126d;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setVisibility(4);
        TextView textView = new TextView(context);
        textView.setGravity(16);
        textView.setTextSize(12.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060192));
        textView.setMaxLines(1);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setLineSpacing(0.0f, 1.0f);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            textView.setLineHeight(g);
        }
        this.c = textView;
        int i5 = h;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, i5);
        layoutParams.gravity = 16;
        layoutParams.weight = 1.0f;
        linearLayout.addView(textView, layoutParams);
        this.a = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(4);
        TextView textView2 = new TextView(context);
        textView2.setGravity(16);
        textView2.setTextSize(13.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        textView2.setMaxLines(1);
        textView2.setIncludeFontPadding(false);
        textView2.setSingleLine(true);
        textView2.setLineSpacing(0.0f, 1.0f);
        if (i4 >= 29) {
            textView2.setLineHeight(g);
        }
        textView2.setText(context.getString(R.string.__res_0x7f110485));
        this.d = textView2;
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        view.setAlpha(0.5f);
        this.e = view;
        TextView textView3 = new TextView(context);
        textView3.setGravity(16);
        textView3.setTextSize(13.0f);
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        textView3.setMaxLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setIncludeFontPadding(false);
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0823c5, 0);
        textView3.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        textView3.setLineSpacing(0.0f, 1.0f);
        if (i4 >= 29) {
            textView3.setLineHeight(g);
        }
        this.f = textView3;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, i5);
        layoutParams2.gravity = 16;
        linearLayout2.addView(textView2, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(j, k);
        layoutParams3.gravity = 16;
        int i6 = i;
        layoutParams3.setMarginStart(i6);
        layoutParams3.setMarginEnd(i6);
        linearLayout2.addView(view, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, i5);
        layoutParams4.gravity = 16;
        layoutParams4.weight = 1.0f;
        linearLayout2.addView(textView3, layoutParams4);
        this.b = linearLayout2;
        addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
    }

    public final void LIZ(List<String> keywords, boolean z, boolean z2) {
        boolean z3;
        IABTestService iABTestServiceAbTestService;
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(keywords, "，", null, null, 0, null, null, 62, null);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iABTestServiceAbTestService = iExternalService.abTestService()) != null && iABTestServiceAbTestService.AigcUgcKeyWordsNewFormatExp()) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i2 = R.string.__res_0x7f110485;
        if (z) {
            IMExtKt.LJI(this.a);
            IMExtKt.LJJ(this.b);
            if (strJoinToString$default.length() > 0 && z2) {
                IMExtKt.LJJ(this.d);
                IMExtKt.LJJ(this.e);
                this.d.setText(getContext().getString(R.string.__res_0x7f110486));
                this.f.setText(strJoinToString$default);
                if (z3) {
                    IMExtKt.LJI(this.d);
                    IMExtKt.LJI(this.e);
                    return;
                }
                return;
            }
            if (strJoinToString$default.length() > 0) {
                IMExtKt.LJJ(this.d);
                IMExtKt.LJJ(this.e);
                this.d.setText(getContext().getString(R.string.__res_0x7f110483));
                this.f.setText(strJoinToString$default);
                if (!z3) {
                    return;
                }
                IMExtKt.LJI(this.d);
                IMExtKt.LJI(this.e);
                return;
            }
            if (z2) {
                IMExtKt.LJJ(this.d);
                IMExtKt.LJI(this.e);
                TextView textView = this.d;
                Context context = getContext();
                if (z3) {
                    i2 = R.string.__res_0x7f110488;
                }
                textView.setText(context.getString(i2));
                this.d.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0823c5, 0);
                this.d.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                IMExtKt.LJI(this.f);
                return;
            }
            IMExtKt.LJI(this.b);
            return;
        }
        IMExtKt.LJJ(this.a);
        IMExtKt.LJJ(this.b);
        IMExtKt.LJI(this.d);
        IMExtKt.LJI(this.e);
        if (strJoinToString$default.length() > 0 && z2) {
            IMExtKt.LJJ(this.c);
            this.c.setText(getContext().getString(R.string.__res_0x7f110486));
            this.f.setText(strJoinToString$default);
        } else if (strJoinToString$default.length() > 0) {
            IMExtKt.LJJ(this.c);
            this.c.setText(getContext().getString(R.string.__res_0x7f110483));
            this.f.setText(strJoinToString$default);
        } else if (z2) {
            IMExtKt.LJI(this.c);
            this.f.setText(getContext().getString(R.string.__res_0x7f110485));
            IMExtKt.LJJ(this.f);
        } else {
            IMExtKt.LJI(this.a);
            IMExtKt.LJI(this.b);
        }
    }
}
