package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class MaxLinesEllipsizeEndTextView extends MentionTextView {
    public static final /* synthetic */ int H = 0;
    public Runnable A;
    public boolean B;
    public float C;
    public boolean D;
    public int E;
    public int F;
    public boolean G;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13685t;
    public ImageSpan u;
    public Function0<Unit> v;
    public Function1<? super SpannableStringBuilder, Unit> w;
    public boolean x;
    public boolean y;
    public CharSequence z;

    @Override // com.ss.android.ugc.aweme.views.MentionTextView
    public void setMaxSize(int i) {
    }

    public final int getDefaultEndTextLength() {
        return this.F;
    }

    public final int getEndClickableColor() {
        return this.E;
    }

    public final ImageSpan getEndImageSpan() {
        return this.u;
    }

    public final String getEndText() {
        return this.s;
    }

    public final boolean getFixLastLineSpanPos() {
        return this.G;
    }

    public final boolean getForceAddMore() {
        return this.B;
    }

    public final Function0<Unit> getMEndTextCallBack() {
        return this.v;
    }

    public final boolean getMisLongDesc() {
        return this.f13685t;
    }

    public final Function1<SpannableStringBuilder, Unit> getOnEllipsized() {
        return this.w;
    }

    public final boolean getOptLineBreak() {
        return this.x;
    }

    public final boolean getOptLineBreakForPunctuation() {
        return this.y;
    }

    public final CharSequence getOriginText() {
        return this.z;
    }

    public final Runnable getPostSetText() {
        return this.A;
    }

    public final float getTextViewWidth() {
        return this.C;
    }

    public final boolean getUseMeasureWidth() {
        return this.D;
    }

    public final void LJJIIZ() {
        final int i = this.r;
        if (this.x && this.C >= 0.0f) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.A);
            Runnable runnable = new Runnable() { // from class: X.0YRJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!Intrinsics.areEqual(this, this.a.getPostSetText())) {
                        return;
                    }
                    this.a.setPostSetText(null);
                    MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = this.a;
                    CharSequence originText = maxLinesEllipsizeEndTextView.getOriginText();
                    if (originText == null) {
                        originText = "";
                    }
                    maxLinesEllipsizeEndTextView.setText(maxLinesEllipsizeEndTextView.LJJIII(originText));
                    this.a.r = i;
                }
            };
            this.A = runnable;
            TimonTransmit.android_view_View_post(this, runnable);
            return;
        }
        CharSequence text = getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        setText(LJJIII(text));
        this.r = i;
    }

    public final void setDefaultEndTextLength(int i) {
        this.F = i;
    }

    public final void setEndClickableColor(int i) {
        this.E = i;
    }

    public final void setEndImageSpan(ImageSpan imageSpan) {
        this.u = imageSpan;
    }

    public final void setEndText(String str) {
        this.s = str;
    }

    public final void setFixLastLineSpanPos(boolean z) {
        this.G = z;
    }

    public final void setForceAddMore(boolean z) {
        this.B = z;
    }

    public final void setMEndTextCallBack(Function0<Unit> function0) {
        this.v = function0;
    }

    public final void setMisLongDesc(boolean z) {
        this.f13685t = z;
    }

    public final void setOnEllipsized(Function1<? super SpannableStringBuilder, Unit> function1) {
        this.w = function1;
    }

    public final void setOptLineBreak(boolean z) {
        this.x = z;
    }

    public final void setOptLineBreakForPunctuation(boolean z) {
        this.y = z;
    }

    public final void setOriginText(CharSequence charSequence) {
        this.z = charSequence;
    }

    public final void setPostSetText(Runnable runnable) {
        this.A = runnable;
    }

    public final void setTextViewWidth(float f) {
        this.C = f;
    }

    public final void setUseMeasureWidth(boolean z) {
        this.D = z;
    }

    public final void setClickEndTextCallBack(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.v = callBack;
    }

    public MaxLinesEllipsizeEndTextView(Context context) {
        super(context);
        this.r = -1;
        this.C = -1.0f;
        this.E = R.color.__res_0x7f0601f2;
        this.F = 3;
    }

    public final void LJJIIJZLJL(int i) {
        this.D = false;
        this.w = null;
        this.s = null;
        this.u = null;
        this.f13685t = false;
        setMaxLines(i);
        this.F = 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1216904ii.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1216904ii viewOnClickListenerC1216904ii, View view) {
                String simpleName;
                viewOnClickListenerC1216904ii.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1216904ii.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.MaxLinesEllipsizeEndTextView$reset$1", "com_ss_android_ugc_aweme_views_MaxLinesEllipsizeEndTextView$reset$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
    }

    @Override // com.ss.android.ugc.aweme.views.MentionTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.max1", "com_ss_android_ugc_aweme_views_MaxLinesEllipsizeEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x012c, code lost:
    
        if (r11.charAt(r8 - 1) == '\n') goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012e, code lost:
    
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0130, code lost:
    
        if (r8 <= 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x013b, code lost:
    
        if (r11.charAt(r8 - 1) == 65279) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013d, code lost:
    
        r6 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0145, code lost:
    
        if (r11.charAt(r6) != 8230) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0147, code lost:
    
        r8 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0213, code lost:
    
        if (r11.charAt(r6 - 1) == '\n') goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0215, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0217, code lost:
    
        if (r6 <= 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0222, code lost:
    
        if (r11.charAt(r6 - 1) == 65279) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0224, code lost:
    
        r5 = r6 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x022c, code lost:
    
        if (r11.charAt(r5) != 8230) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x022e, code lost:
    
        r6 = r5;
     */
    /* JADX WARN: Path cross not found for [B:44:0x012e, B:46:0x0132], limit reached: 105 */
    /* JADX WARN: Path cross not found for [B:89:0x0215, B:91:0x0219], limit reached: 105 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0240  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x013b -> B:44:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0222 -> B:89:0x0215). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence LJJIII(java.lang.CharSequence r21) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView.LJJIII(java.lang.CharSequence):java.lang.CharSequence");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.r = -1;
        this.z = charSequence;
    }

    public MaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = -1;
        this.C = -1.0f;
        this.E = R.color.__res_0x7f0601f2;
        this.F = 3;
    }

    @Override // com.ss.android.ugc.aweme.views.MentionTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
            if (this.r < 0) {
                Layout layout = getLayout();
                if (layout.getLineCount() > getMaxLines()) {
                    this.f13685t = true;
                    this.r = layout.getLineVisibleEnd(getMaxLines() - 1);
                    LJJIIZ();
                } else if (layout.getLineCount() >= 1 && this.B) {
                    this.f13685t = true;
                    this.r = layout.getLineVisibleEnd(layout.getLineCount() - 1);
                    LJJIIZ();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.max1", "omea", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public MaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = -1;
        this.C = -1.0f;
        this.E = R.color.__res_0x7f0601f2;
        this.F = 3;
    }

    public final int LJJIIJ(CharSequence charSequence, int i, int i2, float f) {
        if (!this.y) {
            return new StaticLayout(charSequence, i, i2, getPaint(), (int) f, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineEnd(0);
        }
        return getPaint().breakText(charSequence, i, i2, true, f, null) + i;
    }
}
