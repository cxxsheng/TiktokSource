package com.ss.android.ugc.aweme.backflow.views;

import X.C0XNL;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.backflow.views.ReportTextViewNewStyle;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.command.Schema;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ReportTextViewNewStyle extends DmtTextView {
    public Dialog a;
    public String b;
    public String c;
    public String d;
    public Schema e;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.vie3.ReportTextViewNewStyle", "com_ss_android_ugc_aweme_backflow_views_ReportTextViewNewStyle_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportTextViewNewStyle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportTextViewNewStyle(final Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f0859e6);
        drawable.setBounds(0, 0, DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(12));
        setCompoundDrawables(null, null, drawable, null);
        setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent));
        SpannableString spannableString = new SpannableString(context.getString(R.string.__res_0x7f11800d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0LuN
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                String str = this.b;
                String str2 = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mType");
                    str = null;
                }
                eventMapBuilder.appendParam("token_form", str);
                String str3 = this.c;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTag");
                    str3 = null;
                }
                eventMapBuilder.appendParam("token_type", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("report_entrance_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.views.ReportTextViewNewStyle", "com.ss.android.ugc.aweme.backflow.views.ReportTextViewNewStyle$clickSpan$1", "onClick", "(Landroid/view/View;)V", "0");
                ReportTextViewNewStyle reportTextViewNewStyle = this;
                Schema schema = reportTextViewNewStyle.e;
                if (schema != null) {
                    String str4 = reportTextViewNewStyle.c;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTag");
                        str4 = null;
                    }
                    String str5 = reportTextViewNewStyle.b;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mType");
                        str5 = null;
                    }
                    C1350530l8i.LIZIZ("report", schema, str4, str5, null, "report");
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                    DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f116154)).show();
                    return;
                }
                ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
                Context context2 = context;
                String str6 = this.b;
                if (str6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mType");
                    str6 = null;
                }
                String str7 = this.c;
                if (str7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTag");
                    str7 = null;
                }
                String str8 = this.d;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCommand");
                } else {
                    str2 = str8;
                }
                final ReportTextViewNewStyle reportTextViewNewStyle2 = this;
                iCommandServiceLIZJ.LJIIL(context2, str6, str7, str2, new InterfaceC562640LvH() { // from class: X.0LuP
                    @Override // X.InterfaceC562640LvH
                    public final void onFinish() {
                        Dialog dialog = reportTextViewNewStyle2.a;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                });
            }
        }, 10, 14, 17);
        setMovementMethod(LinkMovementMethod.getInstance());
        setText(spannableString);
    }

    public static void LJIL(ReportTextViewNewStyle reportTextViewNewStyle, Dialog dialog, String type, String tag, String command) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        reportTextViewNewStyle.a = dialog;
        reportTextViewNewStyle.b = type;
        reportTextViewNewStyle.c = tag;
        reportTextViewNewStyle.d = command;
        reportTextViewNewStyle.e = null;
    }
}
