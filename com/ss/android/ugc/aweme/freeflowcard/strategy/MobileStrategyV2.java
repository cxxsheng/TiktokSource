package com.ss.android.ugc.aweme.freeflowcard.strategy;

import X.C1140840fgV;
import X.C19897812mT;
import X.C1G1J;
import X.C2329781G1l;
import X.C459680Htb;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.FreeFlowToast.experiment.FreeFlowToastConfig;
import com.ss.android.ugc.aweme.experiment.ColdBootOptV3;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.experiment.Wifi2MobileToastRemoveExp;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager;
import com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.ui.FlowToastOpt;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class MobileStrategyV2 implements IPlayStrategy {
    public static final MobileStrategyV2 LIZ;
    public static final String LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile Boolean LJ;

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean canHandle() {
        return LIZJ();
    }

    static {
        MobileStrategyV2 mobileStrategyV2 = new MobileStrategyV2();
        LIZ = mobileStrategyV2;
        LIZIZ = "no_wifi_toast";
        EventBusWrapper.register(mobileStrategyV2);
    }

    public static boolean LIZJ() {
        boolean z;
        if (NetworkStateManager.getInstance().LIZ() && !NetworkStateManager.getInstance().LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (LJ == null) {
            LJ = Boolean.valueOf(z);
        }
        return z;
    }

    public static void LIZLLL() {
        String str;
        final String str2;
        Drawable background;
        boolean z;
        boolean z2;
        FreeMemberManager freeMemberManager = FreeMemberManager.a;
        C2329781G1l c2329781G1l = FreeMemberManager.j;
        if (c2329781G1l == null || (str = c2329781G1l.LJFF.LJII) == null) {
            str = FreeMemberManager.d;
        }
        C2329781G1l c2329781G1l2 = FreeMemberManager.j;
        if (c2329781G1l2 == null || (str2 = c2329781G1l2.LJFF.LJJI) == null) {
            str2 = FreeMemberManager.e;
        }
        final Context context = AppMonitor.INSTANCE.getCurrentActivity();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.1BNY
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(ds.linkColor);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                widget.invalidate();
                final Context context2 = context;
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.1F9N
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        Context context3 = context2;
                        eventMapBuilder.appendParam("page_name", "plan_toast");
                        eventMapBuilder.appendParam("access", NetworkUtils.getNetworkAccessType(context3));
                        eventMapBuilder.appendParam("carrier", C444850HPs.LIZLLL(context3));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("tap", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2", "com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2$showOrderFreeMobileDataToast$gotoOrderFlowClickableSpan$1$onClick$1", "run", "()V", "0");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("no_wifi_byte_free", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", C1140840fgV.LIZ()))), "com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastReporter", "com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastReporter", "reportNoWifiToastClick", "()V", ProfileManager.VERSION);
                    }
                });
                Intent intentBuildIntent = SmartRouter.buildRoute(context, "//deeplink/handler").buildIntent();
                intentBuildIntent.setFlags(268435456);
                intentBuildIntent.setData(Uri.parse(str2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentBuildIntent);
            }
        };
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (ToastOpt.LIZ()) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Secondary));
            Lazy lazy = FlowToastOpt.LIZ;
            if (((Number) lazy.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f113312));
                sb.append((char) 65292);
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                spannableStringBuilder.append((CharSequence) strRelease);
                spannableStringBuilder.setSpan(clickableSpan, strRelease.length() - str.length(), strRelease.length(), 33);
                spannableStringBuilder.setSpan(foregroundColorSpan, strRelease.length() - str.length(), strRelease.length(), 33);
            } else {
                if (((Number) lazy.getValue()).intValue() == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(context.getString(R.string.__res_0x7f113312));
                    sb2.append((char) 65292);
                    sb2.append(str);
                    sb2.append(' ');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    spannableStringBuilder.append((CharSequence) strRelease2);
                    spannableStringBuilder.setSpan(clickableSpan, (strRelease2.length() - str.length()) - 1, strRelease2.length() - 1, 33);
                    spannableStringBuilder.setSpan(foregroundColorSpan, (strRelease2.length() - str.length()) - 1, strRelease2.length() - 1, 33);
                    final Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08209b);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d));
                        spannableStringBuilder.setSpan(new ImageSpan(drawable) { // from class: X.08ak
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(drawable);
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Rect bounds = getDrawable().getBounds();
                                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                                if (fontMetricsInt != null) {
                                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                                    int i3 = fontMetricsInt2.descent;
                                    int i4 = fontMetricsInt2.ascent;
                                    int i5 = i4 + ((i3 - i4) / 2);
                                    int i6 = (bounds.bottom - bounds.top) / 2;
                                    int i7 = i5 - i6;
                                    fontMetricsInt.ascent = i7;
                                    fontMetricsInt.top = i7;
                                    int i8 = i5 + i6;
                                    fontMetricsInt.bottom = i8;
                                    fontMetricsInt.descent = i8;
                                }
                                return bounds.right;
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Drawable drawable2 = getDrawable();
                                canvas.save();
                                int i6 = paint.getFontMetricsInt().descent;
                                canvas.translate(f, ((i4 + i6) - ((i6 - r0.ascent) / 2)) - ((drawable2.getBounds().bottom - drawable2.getBounds().top) / 2));
                                drawable2.draw(canvas);
                                canvas.restore();
                            }
                        }, strRelease2.length() - 1, strRelease2.length(), 18);
                    }
                } else if (((Number) lazy.getValue()).intValue() == 3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(context.getString(R.string.__res_0x7f113312));
                    sb3.append("  ");
                    String strRelease3 = StringBuilderCache.release(sb3);
                    spannableStringBuilder.append((CharSequence) strRelease3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(' ');
                    sb4.append(str);
                    sb4.append(' ');
                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb4));
                    spannableStringBuilder.setSpan(clickableSpan, (spannableStringBuilder.length() - str.length()) - 1, spannableStringBuilder.length() - 1, 33);
                    spannableStringBuilder.setSpan(foregroundColorSpan, (spannableStringBuilder.length() - str.length()) - 1, spannableStringBuilder.length() - 1, 33);
                    final Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08209c);
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, UnitUtils.dp2px(1.0d), UnitUtils.dp2px(14.0d));
                        spannableStringBuilder.setSpan(new ImageSpan(drawable2) { // from class: X.08ak
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(drawable2);
                                Intrinsics.checkNotNullParameter(drawable2, "drawable");
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Rect bounds = getDrawable().getBounds();
                                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                                if (fontMetricsInt != null) {
                                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                                    int i3 = fontMetricsInt2.descent;
                                    int i4 = fontMetricsInt2.ascent;
                                    int i5 = i4 + ((i3 - i4) / 2);
                                    int i6 = (bounds.bottom - bounds.top) / 2;
                                    int i7 = i5 - i6;
                                    fontMetricsInt.ascent = i7;
                                    fontMetricsInt.top = i7;
                                    int i8 = i5 + i6;
                                    fontMetricsInt.bottom = i8;
                                    fontMetricsInt.descent = i8;
                                }
                                return bounds.right;
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Drawable drawable22 = getDrawable();
                                canvas.save();
                                int i6 = paint.getFontMetricsInt().descent;
                                canvas.translate(f, ((i4 + i6) - ((i6 - r0.ascent) / 2)) - ((drawable22.getBounds().bottom - drawable22.getBounds().top) / 2));
                                drawable22.draw(canvas);
                                canvas.restore();
                            }
                        }, strRelease3.length() - 1, strRelease3.length(), 18);
                    }
                    final Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08209b);
                    if (drawable3 != null) {
                        drawable3.setBounds(0, 0, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d));
                        spannableStringBuilder.setSpan(new ImageSpan(drawable3) { // from class: X.08ak
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(drawable3);
                                Intrinsics.checkNotNullParameter(drawable3, "drawable");
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Rect bounds = getDrawable().getBounds();
                                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                                if (fontMetricsInt != null) {
                                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                                    int i3 = fontMetricsInt2.descent;
                                    int i4 = fontMetricsInt2.ascent;
                                    int i5 = i4 + ((i3 - i4) / 2);
                                    int i6 = (bounds.bottom - bounds.top) / 2;
                                    int i7 = i5 - i6;
                                    fontMetricsInt.ascent = i7;
                                    fontMetricsInt.top = i7;
                                    int i8 = i5 + i6;
                                    fontMetricsInt.bottom = i8;
                                    fontMetricsInt.descent = i8;
                                }
                                return bounds.right;
                            }

                            @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                Drawable drawable22 = getDrawable();
                                canvas.save();
                                int i6 = paint.getFontMetricsInt().descent;
                                canvas.translate(f, ((i4 + i6) - ((i6 - r0.ascent) / 2)) - ((drawable22.getBounds().bottom - drawable22.getBounds().top) / 2));
                                drawable22.draw(canvas);
                                canvas.restore();
                            }
                        }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
                    }
                }
            }
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(context.getString(R.string.__res_0x7f113312));
            sb5.append('\n');
            sb5.append(str);
            sb5.append(' ');
            String strRelease4 = StringBuilderCache.release(sb5);
            spannableStringBuilder.append((CharSequence) strRelease4);
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
            spannableStringBuilder.setSpan(clickableSpan, (strRelease4.length() - str.length()) - 1, strRelease4.length() - 1, 33);
            spannableStringBuilder.setSpan(foregroundColorSpan2, (strRelease4.length() - str.length()) - 1, strRelease4.length() - 1, 33);
            final Drawable drawable4 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08209d);
            if (drawable4 != null) {
                drawable4.setBounds(0, 0, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d));
                spannableStringBuilder.setSpan(new ImageSpan(drawable4) { // from class: X.08ak
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable4);
                        Intrinsics.checkNotNullParameter(drawable4, "drawable");
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Rect bounds = getDrawable().getBounds();
                        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                        if (fontMetricsInt != null) {
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            int i3 = fontMetricsInt2.descent;
                            int i4 = fontMetricsInt2.ascent;
                            int i5 = i4 + ((i3 - i4) / 2);
                            int i6 = (bounds.bottom - bounds.top) / 2;
                            int i7 = i5 - i6;
                            fontMetricsInt.ascent = i7;
                            fontMetricsInt.top = i7;
                            int i8 = i5 + i6;
                            fontMetricsInt.bottom = i8;
                            fontMetricsInt.descent = i8;
                        }
                        return bounds.right;
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Drawable drawable22 = getDrawable();
                        canvas.save();
                        int i6 = paint.getFontMetricsInt().descent;
                        canvas.translate(f, ((i4 + i6) - ((i6 - r0.ascent) / 2)) - ((drawable22.getBounds().bottom - drawable22.getBounds().top) / 2));
                        drawable22.draw(canvas);
                        canvas.restore();
                    }
                }, strRelease4.length() - 1, strRelease4.length(), 18);
            }
        }
        ALambdaS545S0200000_20 aLambdaS545S0200000_20 = new ALambdaS545S0200000_20(context, spannableStringBuilder, 61);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ToastOpt.LIZ()) {
            PopupToast popupToast = new PopupToast(context, null);
            popupToast.allowClickable();
            float f = ToastOpt.LIZJ;
            View view = popupToast.LJIIIIZZ;
            if (view != null && (background = view.getBackground()) != null && (background instanceof GradientDrawable)) {
                ((GradientDrawable) background).setCornerRadius(f);
            }
            popupToast.setShowOffset(0, ToastOpt.LIZIZ);
            popupToast.LJIILL = 0;
            PopupToast.LIZJ(popupToast, spannableStringBuilder, 0, 48, 6);
        } else {
            aLambdaS545S0200000_20.invoke();
        }
        C1140840fgV.LIZJ(true);
    }

    @Subscribe(priority = 1)
    public final void onNetworkChanged(C459680Htb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zLIZJ = LIZJ();
        if (zLIZJ && (!ColdBootOptV3.LIZ(4) || !Intrinsics.areEqual(LJ, Boolean.TRUE))) {
            LIZJ = false;
        }
        LJ = Boolean.valueOf(zLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean shouldPlay(boolean z) {
        String str;
        final C19897812mT c19897812mT;
        List list;
        CrashlyticsWrapper.log(4, "MobileStrategyV2", "shouldPlay() called with: mHasShowToast = " + LIZJ + ", FreeFlowStrategy.sJustJudge = " + FreeFlowStrategy.LIZJ + ", isSplashAd = " + z + ", mShowingSplashAd = " + LIZLLL);
        if (!LIZJ && !FreeFlowStrategy.LIZJ && !z && !LIZLLL) {
            IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (iMainServiceCreateIMainServicebyMonsterPlugin.isSplashAdActivity(appMonitor.getCurrentActivity())) {
                return true;
            }
            LIZJ = true;
            FreeMemberManager freeMemberManager = FreeMemberManager.a;
            C2329781G1l c2329781G1l = FreeMemberManager.j;
            if (c2329781G1l == null || (str = c2329781G1l.LJFF.LJJ) == null) {
                str = FreeMemberManager.c;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryGetFreeFlowExperimentData() called, experimentData = [");
            sb.append(str);
            sb.append(']');
            CrashlyticsWrapper.log(4, "FreeMemberManager", StringBuilderCache.release(sb));
            if (str.length() != 0 && (list = GsonUtil.toList(str, C19897812mT[].class)) != null && !list.isEmpty()) {
                c19897812mT = (C19897812mT) CollectionsKt___CollectionsKt.first(list);
            } else {
                c19897812mT = null;
            }
            CrashlyticsWrapper.log(4, "MobileStrategyV2", "Get freeFlowExperiment data " + c19897812mT);
            FreeFlowToastConfig freeFlowToastConfig = (FreeFlowToastConfig) ABManager.getInstance().getValueSafely(true, "free_flow_toast_v2_config", 31744, FreeFlowToastConfig.class, null);
            if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && c19897812mT != null && c19897812mT.LIZ() == 2) {
                if (freeFlowToastConfig == null) {
                    LIZLLL();
                } else if (freeFlowToastConfig.LIZJ() != null) {
                    Lazy<Gson> lazy = FreeFlowToastConfig.LJ;
                    if (C1G1J.LIZIZ("KEY_ORDER_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", freeFlowToastConfig.LIZJ())) {
                        LIZLLL();
                        C1G1J.LIZLLL("KEY_ORDER_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD");
                    }
                }
            } else if (freeFlowToastConfig == null) {
                Context currentActivity = appMonitor.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                if (!((Boolean) Wifi2MobileToastRemoveExp.LIZ.getValue()).booleanValue() || (!FreeFlowStrategy.LIZIZ.equals("personal_homepage") && !FreeFlowStrategy.LIZIZ.equals("chat") && !FreeFlowStrategy.LIZIZ.equals("homepage_familiar") && !FreeFlowStrategy.LIZIZ.equals("others_homepage"))) {
                    ToastOpt.LIZJ(R.string.__res_0x7f115dd0, new ALambdaS941S0100000_4(currentActivity, 50), currentActivity);
                    C1140840fgV.LIZJ(false);
                }
            } else if (freeFlowToastConfig.LIZLLL() != null) {
                Lazy<Gson> lazy2 = FreeFlowToastConfig.LJ;
                if (C1G1J.LIZIZ("KEY_WARN_NON_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", freeFlowToastConfig.LIZLLL())) {
                    Context currentActivity2 = appMonitor.getCurrentActivity();
                    if (currentActivity2 == null) {
                        currentActivity2 = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    String strLIZJ = freeFlowToastConfig.LIZLLL().LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = currentActivity2.getString(R.string.__res_0x7f115dd0);
                        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getString(...)");
                    }
                    DmtToast.makeNeutralToast(currentActivity2, strLIZJ).show();
                    C1G1J.LIZLLL("KEY_WARN_NON_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD");
                    C1140840fgV.LIZJ(false);
                }
            }
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.12mV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    C19897812mT c19897812mT2 = c19897812mT;
                    MobileStrategyV2.LIZ.getClass();
                    if (c19897812mT2 != null && c19897812mT2.LIZ() == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    eventMapBuilder.appendParam("if_with_entrance", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("plan_toast_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2", "com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2$shouldPlay$1", "run", "()V", "0");
                }
            });
            String str2 = LIZIZ;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", FreeFlowStrategy.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2", "com.ss.android.ugc.aweme.freeflowcard.strategy.MobileStrategyV2", "shouldPlay", "(Z)Z", "0");
            freeMemberManager.LIZ("popups");
        }
        return true;
    }
}
