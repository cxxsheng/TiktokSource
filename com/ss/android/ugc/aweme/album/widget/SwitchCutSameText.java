package com.ss.android.ugc.aweme.album.widget;

import X.C0XNL;
import X.C1883160yzn;
import X.C703150RbK;
import X.C739390Ssg;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS85S0400000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class SwitchCutSameText extends DmtTextView {
    public SwitchCutSameText() {
        throw null;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.SwitchCutSameText", "com_ss_android_ugc_aweme_album_widget_SwitchCutSameText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SwitchCutSameText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public final void LJIL(final String templateId, final int i, final int i2, final String templateName, final String lastGroupId, final String creationId, final String enterFrom, final Function0<Boolean> function0, final Function0<Unit> function02, final Function1<? super Intent, Unit> function1, final Function0<Unit> function03) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        Intrinsics.checkNotNullParameter(lastGroupId, "lastGroupId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        final String string = getContext().getResources().getString(R.string.__res_0x7f11051d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.album.widget.SwitchCutSameText$bindCutSameTemplateName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                spannableStringBuilder.append((CharSequence) it);
                spannableStringBuilder.append((CharSequence) string);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")), 0, it.length(), 33);
                this.setMovementMethod(LinkMovementMethod.getInstance());
                final Function0<Boolean> function04 = function0;
                final Function0<Unit> function05 = function02;
                final SwitchCutSameText switchCutSameText = this;
                final Function1<Intent, Unit> function13 = function1;
                final String str2 = enterFrom;
                final Function0<Unit> function06 = function03;
                final String str3 = templateId;
                final int i3 = i;
                final int i4 = i2;
                final String str4 = lastGroupId;
                final String str5 = creationId;
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.ss.android.ugc.aweme.album.widget.SwitchCutSameText$bindCutSameTemplateName$1$clickSpan$1
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
                        ds.setUnderlineText(false);
                        ds.setTypeface(Typeface.DEFAULT_BOLD);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Function0<Boolean> function07 = function04;
                        if (function07 != null && !function07.invoke().booleanValue()) {
                            return;
                        }
                        Function0<Unit> function08 = function05;
                        if (function08 != null) {
                            function08.invoke();
                        }
                        Context context = switchCutSameText.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final Activity activityLIZJ = C703150RbK.LIZJ(context);
                        final Function1<Intent, Unit> function14 = function13;
                        String str6 = str2;
                        final Function0<Unit> function09 = function06;
                        final SwitchCutSameText switchCutSameText2 = switchCutSameText;
                        final String str7 = str3;
                        final int i5 = i3;
                        final int i6 = i4;
                        final String str8 = str4;
                        final String str9 = str5;
                        if (activityLIZJ == null) {
                            if (function14 != null) {
                                function14.invoke(null);
                                return;
                            }
                            return;
                        }
                        CreativeMonitorExperiment.LJII("click_use_same_template", new ALambdaS60S1000000_9(str6, 4));
                        if (!NetworkUtils.isNetworkAvailable(activityLIZJ)) {
                            CreativeStyleToastFactory.LIZJ(activityLIZJ, C739390Ssg.LIZJ(R.string.__res_0x7f11853d));
                            return;
                        }
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                        String string2 = activityLIZJ.getString(R.string.__res_0x7f118ab7);
                        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                        c1883160yzn.LIZJ = string2;
                        c1883160yzn.LJ = new DialogInterface.OnDismissListener() { // from class: X.0GUQ
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                Function0<Unit> function010;
                                booleanRef.element = true;
                                if (!booleanRef2.element && (function010 = function09) != null) {
                                    function010.invoke();
                                }
                            }
                        };
                        final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLIZJ, 1515, creativeStyleProgressBuilder);
                        interfaceC679930QeyLIZ.show();
                        IExternalService.Companion.asyncSpi(null).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.album.widget.SwitchCutSameText$bindCutSameTemplateName$1$clickSpan$1$onClick$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                                IExternalService execute = iExternalService;
                                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                                Context context2 = switchCutSameText2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                final Ref.BooleanRef booleanRef3 = booleanRef2;
                                final Activity activity = activityLIZJ;
                                final Ref.BooleanRef booleanRef4 = booleanRef;
                                final InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                                final Function1<Intent, Unit> function15 = function14;
                                final String str10 = str7;
                                final int i7 = i5;
                                final int i8 = i6;
                                final String str11 = str8;
                                final String str12 = str9;
                                execute.asyncService(context2, "switch_cut_same", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.album.widget.SwitchCutSameText$bindCutSameTemplateName$1$clickSpan$1$onClick$1$2.1
                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onDismiss() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onOK() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onFailed() {
                                        booleanRef3.element = true;
                                        if (!activity.isFinishing() && !booleanRef4.element) {
                                            interfaceC679930Qey.dismiss();
                                            Function1<Intent, Unit> function16 = function15;
                                            if (function16 != null) {
                                                function16.invoke(null);
                                            }
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onLoad(AsyncAVService service, long j) {
                                        Intrinsics.checkNotNullParameter(service, "service");
                                        if (!activity.isFinishing() && !booleanRef4.element) {
                                            service.uiService().recordService().getCutSameIntent(activity, str10, i7, i8, str11, str12, new ALambdaS85S0400000_4(booleanRef3, booleanRef4, (Ref.BooleanRef) interfaceC679930Qey, (InterfaceC679930Qey) function15, (Function1<? super Intent, Unit>) 0), new ALambdaS85S0400000_4(booleanRef3, booleanRef4, (Ref.BooleanRef) interfaceC679930Qey, (InterfaceC679930Qey) function15, (Function1<? super Intent, Unit>) 1));
                                        }
                                    }
                                });
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }, it.length(), it.length() + string.length(), 33);
                this.setText(spannableStringBuilder);
                return Unit.INSTANCE;
            }
        };
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.05ZE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                int iMeasureText;
                int iMeasureText2;
                String string2 = this.a.getContext().getResources().getString(R.string.__res_0x7f11051c);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string2);
                sb.append(templateName);
                sb.append((char) 12290);
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                TextPaint paint = this.a.getPaint();
                if (paint != null) {
                    iMeasureText = (int) paint.measureText(strRelease);
                } else {
                    iMeasureText = 0;
                }
                float width = this.a.getWidth();
                if (iMeasureText <= width) {
                    Function1<String, Unit> function13 = function12;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(string2);
                    sb2.append(templateName);
                    sb2.append((char) 12290);
                    function13.invoke(StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string2);
                sb3.append(templateName);
                String strRelease2 = StringBuilderCache.release(sb3);
                while (strRelease2.length() > 0) {
                    TextPaint paint2 = this.a.getPaint();
                    if (paint2 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease2);
                        sb4.append("...");
                        sb4.append(string);
                        iMeasureText2 = (int) paint2.measureText(StringBuilderCache.release(sb4));
                    } else {
                        iMeasureText2 = 0;
                    }
                    if (iMeasureText2 <= width) {
                        Function1<String, Unit> function14 = function12;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease2);
                        sb5.append("...");
                        function14.invoke(StringBuilderCache.release(sb5));
                        return;
                    }
                    strRelease2 = strRelease2.substring(0, strRelease2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strRelease2, "substring(...)");
                }
            }
        });
    }
}
