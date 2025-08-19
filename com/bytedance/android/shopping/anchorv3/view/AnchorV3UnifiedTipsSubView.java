package com.bytedance.android.shopping.anchorv3.view;

import X.C05QX;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class AnchorV3UnifiedTipsSubView extends LinearLayout {
    public final TextView a;
    public final LinearLayout b;
    public final View c;
    public final ImageView d;
    public boolean e;
    public boolean f;

    static {
        new Object() { // from class: X.05QW
        };
    }

    public final void LIZIZ() {
        if (!this.e) {
            this.b.setVisibility(0);
            setExpandedStatus(true);
            this.d.setImageResource(R.drawable.__res_0x7f083253);
        } else {
            this.b.setVisibility(8);
            setExpandedStatus(false);
            if (this.f) {
                this.d.setImageResource(R.drawable.__res_0x7f083254);
            } else {
                this.d.setImageResource(R.drawable.__res_0x7f083252);
            }
        }
    }

    private final void setExpandedStatus(boolean z) {
        this.e = z;
    }

    /* loaded from: classes22.dex */
    public static final class NoUnderlineSpan extends UnderlineSpan {
        @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setUnderlineText(false);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3UnifiedTipsSubView", "com_bytedance_android_shopping_anchorv3_view_AnchorV3UnifiedTipsSubView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV3UnifiedTipsSubView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cba, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.are);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.04ml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1242004ml.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1242004ml viewOnClickListenerC1242004ml, View view) {
                String simpleName;
                viewOnClickListenerC1242004ml.a.LIZIZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1242004ml.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3UnifiedTipsSubView$1", "com_bytedance_android_shopping_anchorv3_view_AnchorV3UnifiedTipsSubView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C05QX item, boolean z) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(item, "item");
        this.a.setText(item.LIZLLL());
        this.f = z;
        View view = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(item.LIZLLL());
        sb.append("按钮");
        view.setContentDescription(StringBuilderCache.release(sb));
        List<String> listLIZ = item.LIZ();
        int i = 2;
        boolean z2 = false;
        View.OnClickListener onClickListener = null;
        if (listLIZ != null) {
            textView = null;
            for (String str : listLIZ) {
                textView = new TextView(getContext());
                textView.setTextColor(ResUtilKt.getColor(R.color.TextReverse3));
                textView.setTextSize(i, 12.0f);
                textView.setLineSpacing(2.0f, 1.3f);
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                    marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                }
                marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(4);
                marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
                HashMap<String, String> mapLIZJ = item.LIZJ();
                if (mapLIZJ != null && !mapLIZJ.isEmpty() && str != null && str.length() != 0) {
                    SpannableString spannableString = new SpannableString(str);
                    for (final Map.Entry<String, String> entry : mapLIZJ.entrySet()) {
                        if (StringsKt__StringsKt.contains$default(str, entry.getKey(), z2, i, onClickListener)) {
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(str, entry.getKey(), z2 ? 1 : 0, z2, 6, (Object) null);
                            int length = entry.getKey().length() + iIndexOf$default;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05QY
                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    ECRouterService.INSTANCE.openSchema(this.a.getContext(), entry.getValue());
                                }
                            }, iIndexOf$default, length, 33);
                            ResourceHelper.Companion companion = ResourceHelper.Companion;
                            Context context = getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(companion.getColor(context, R.color.__res_0x7f06103a)), iIndexOf$default, length, 33);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new NoUnderlineSpan(), iIndexOf$default, length, 33);
                        }
                        i = 2;
                        z2 = false;
                        onClickListener = null;
                    }
                    str = spannableString;
                }
                textView.setText(str);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                this.b.addView(textView);
                i = 2;
                onClickListener = null;
            }
        } else {
            textView = null;
        }
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        }
        if (Intrinsics.areEqual(item.LIZIZ(), Boolean.TRUE)) {
            LIZIZ();
        }
        if (item.LJ() == 1) {
            this.b.setVisibility(0);
            setExpandedStatus(true);
            this.d.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, onClickListener);
        }
        this.c.setPadding(0, C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12));
        if (z) {
            this.c.setPadding(0, C357840Dtj.LIZIZ(16), 0, C357840Dtj.LIZIZ(16));
            this.a.setTextSize(2, 14.0f);
        } else {
            this.a.setTextSize(2, 15.0f);
        }
    }
}
