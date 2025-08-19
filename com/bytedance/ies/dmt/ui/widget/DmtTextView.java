package com.bytedance.ies.dmt.ui.widget;

import X.C0XNK;
import X.C0XNL;
import X.C1077710e2g;
import X.C1CRK;
import X.C1CRL;
import X.C840910Ws2;
import X.InterfaceC1351560lAN;
import Y.ARunnableS383S0100000_47;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Trace;
import android.text.InputFilter;
import android.text.PrecomputedText;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.utils.EmojiTextViewHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class DmtTextView extends AppCompatTextView {
    public static InterfaceC1351560lAN crashMonitor;
    public static C1CRK setTextMonitor;
    public static C1CRL setTextOptimizer;
    public AtomicBoolean isDirty;
    public EmojiTextViewHelper mEmojiViewHelper;
    public float maxAlpha;
    public AtomicBoolean needSkipFirst;
    public Runnable onDrawCheck;
    public Runnable postCheck;
    public long postCheckDelay;
    public CharSequence realText;
    public CharSequence tempText;

    public static void setCrashMonitor(InterfaceC1351560lAN interfaceC1351560lAN) {
    }

    public boolean com_bytedance_ies_dmt_ui_widget_DmtTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void onMonitorCrash(CharSequence charSequence) {
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        return com_bytedance_ies_dmt_ui_widget_DmtTextView_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_dmt_ui_widget_DmtTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean skipHook() {
        return false;
    }

    private EmojiTextViewHelper getEmojiViewHelper() {
        initEmojiViewHelper();
        return this.mEmojiViewHelper;
    }

    private void onSkipSetText() {
        C1CRK c1crk = setTextMonitor;
        if (c1crk != null) {
            c1crk.LJIIIIZZ();
        }
    }

    public boolean enableParseEmoji() {
        return getEmojiViewHelper().LIZIZ;
    }

    private boolean enableSetTextOpt() {
        C1CRL c1crl = setTextOptimizer;
        if (c1crl == null) {
            return false;
        }
        return c1crl.enable();
    }

    private void initEmojiViewHelper() {
        if (this.mEmojiViewHelper == null) {
            this.mEmojiViewHelper = new EmojiTextViewHelper(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDraw$1() {
        AtomicBoolean atomicBoolean = this.isDirty;
        if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
            updateTextInternal("onDraw");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setText$0() {
        AtomicBoolean atomicBoolean = this.isDirty;
        if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
            updateTextInternal("postCheck");
        }
    }

    public boolean com_bytedance_ies_dmt_ui_widget_DmtTextView__onPreDraw$___twin___() {
        long jNanoTime = System.nanoTime();
        boolean zOnPreDraw = super.onPreDraw();
        onPreDrawCost(System.nanoTime() - jNanoTime);
        return zOnPreDraw;
    }

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        try {
            return super.createAccessibilityNodeInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt1", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public CharSequence getText() {
        if (!skipHook() && enableSetTextOpt()) {
            if (this.realText == null) {
                this.realText = super.getText();
            }
            return this.realText;
        }
        return super.getText();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt1", "per1loncl", "java/lang/Exception", ProfileManager.VERSION);
            onMonitorCrash(getText());
            return false;
        }
    }

    public static void setSetTextMonitor(C1CRK c1crk) {
        setTextMonitor = c1crk;
    }

    public static void setSetTextOptimizer(C1CRL c1crl) {
        setTextOptimizer = c1crl;
    }

    public DmtTextView(Context context) {
        this(context, null);
    }

    private void onDrawCost(long j) {
        C1CRK c1crk = setTextMonitor;
        if (c1crk != null) {
            c1crk.LIZIZ(j);
        }
    }

    private void onMeasureCost(long j) {
        C1CRK c1crk = setTextMonitor;
        if (c1crk != null) {
            c1crk.LIZ(j);
        }
    }

    private void onPreDrawCost(long j) {
        C1CRK c1crk = setTextMonitor;
        if (c1crk != null) {
            c1crk.LJI(j);
        }
    }

    private void onSetTextEnd(long j) {
        C1CRK c1crk = setTextMonitor;
        if (c1crk != null) {
            c1crk.LIZJ(j);
        }
    }

    private void onUpdateText(String str) {
        C1CRK c1crk = setTextMonitor;
        if (c1crk != null) {
            c1crk.LJ(str);
        }
    }

    public void setEnableParseEmoji(boolean z) {
        getEmojiViewHelper().LIZJ(z);
    }

    public void setFontType(String str) {
        synchronized (C840910Ws2.LIZJ()) {
        }
    }

    private void updateTextInternal(String str) {
        setText(getText());
        onUpdateText(str);
    }

    public void setAlphaMax(float f) {
        this.maxAlpha = f;
        float alpha = getAlpha();
        float f2 = this.maxAlpha;
        if (alpha > f2) {
            setAlpha(f2);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        float f2 = this.maxAlpha;
        if (f2 > 0.0f && f > f2) {
            super.setAlpha(f2);
        } else {
            super.setAlpha(f);
        }
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter[] inputFilterArrLIZIZ = getEmojiViewHelper().LIZIZ(inputFilterArr);
        if (inputFilterArrLIZIZ != null && inputFilterArrLIZIZ.length != 0) {
            super.setFilters(inputFilterArrLIZIZ);
        } else {
            super.setFilters(inputFilterArr);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        long jNanoTime = System.nanoTime();
        super.onDraw(canvas);
        if (!skipHook() && enableSetTextOpt()) {
            if (this.onDrawCheck == null) {
                this.onDrawCheck = new ARunnableS383S0100000_47(this, 1);
            }
            C1CRL c1crl = setTextOptimizer;
            if (c1crl != null) {
                c1crl.LJFF().post(this.onDrawCheck);
            } else {
                TimonTransmit.android_view_View_post(this, this.onDrawCheck);
            }
            onDrawCost(System.nanoTime() - jNanoTime);
            return;
        }
        onDrawCost(System.nanoTime() - jNanoTime);
    }

    public static boolean com_bytedance_ies_dmt_ui_widget_DmtTextView_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(DmtTextView dmtTextView) {
        boolean zCom_bytedance_ies_dmt_ui_widget_DmtTextView__onPreDraw$___twin___ = dmtTextView.com_bytedance_ies_dmt_ui_widget_DmtTextView__onPreDraw$___twin___();
        if (!zCom_bytedance_ies_dmt_ui_widget_DmtTextView__onPreDraw$___twin___) {
            String strCheckClassName = OnPreDrawLancet.checkClassName(dmtTextView.getClass().getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("predraw false ");
            sb.append(strCheckClassName);
            Trace.beginSection(StringBuilderCache.release(sb));
            OnPreDrawLancet.cancelCount++;
            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("predraw false ");
            sb2.append(strCheckClassName);
            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                OnPreDrawLancet.cancelCount = 0;
                int i = OnPreDrawLancet.reportCount;
                OnPreDrawLancet.reportCount = i + 1;
                if (i % ReportExperiment.MASK_REPORT == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OnPreDrawLancet ");
                    sb3.append(strCheckClassName);
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                }
            }
            Trace.endSection();
            return zCom_bytedance_ies_dmt_ui_widget_DmtTextView__onPreDraw$___twin___;
        }
        OnPreDrawLancet.cancelCount = 0;
        return zCom_bytedance_ies_dmt_ui_widget_DmtTextView__onPreDraw$___twin___;
    }

    public void init(AttributeSet attributeSet, int i) {
        C840910Ws2.LIZJ().LIZIZ(this, attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        long jNanoTime = System.nanoTime();
        super.onMeasure(i, i2);
        onMeasureCost(System.nanoTime() - jNanoTime);
    }

    public DmtTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.maxAlpha = 1.0f;
        init(attributeSet, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        try {
            super.onVisibilityChanged(view, i);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt1", "ovis1cha1", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean com_bytedance_ies_dmt_ui_widget_DmtTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DmtTextView dmtTextView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dmtTextView.com_bytedance_ies_dmt_ui_widget_DmtTextView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dmtTextView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt1", "com_bytedance_ies_dmt_ui_widget_DmtTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void originSetText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt1", "orisete", "java/lang/Exception", ProfileManager.VERSION);
            if ((e instanceof IllegalArgumentException) && Build.VERSION.SDK_INT >= 28 && (charSequence instanceof PrecomputedText)) {
                super.setText(new SpannableString(charSequence), bufferType);
            }
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!skipHook() && enableSetTextOpt()) {
            this.realText = charSequence;
            if (this.needSkipFirst == null) {
                this.needSkipFirst = new AtomicBoolean(true);
            }
            if (this.needSkipFirst.get() && !TextUtils.isEmpty(charSequence)) {
                this.needSkipFirst.set(false);
                originSetText(charSequence, bufferType);
                return;
            }
            long jNanoTime = System.nanoTime();
            if (TextUtils.isEmpty(charSequence) || charSequence.equals(this.tempText) || (bufferType != null && bufferType.equals(TextView.BufferType.EDITABLE))) {
                originSetText(charSequence, bufferType);
                onSetTextEnd(System.nanoTime() - jNanoTime);
                return;
            }
            this.tempText = charSequence;
            AtomicBoolean atomicBoolean = this.isDirty;
            if (atomicBoolean == null) {
                this.isDirty = new AtomicBoolean(true);
            } else {
                atomicBoolean.set(true);
            }
            if (this.postCheck == null) {
                this.postCheck = new ARunnableS383S0100000_47(this, 0);
                C1CRL c1crl = setTextOptimizer;
                if (c1crl != null) {
                    this.postCheckDelay = c1crl.LIZLLL();
                }
            }
            C1CRL c1crl2 = setTextOptimizer;
            if (c1crl2 != null) {
                QmiHandler.removeCallbacks2(c1crl2.LJFF(), this.postCheck);
                setTextOptimizer.LJFF().postDelayed(this.postCheck, this.postCheckDelay);
            } else {
                TimonTransmit.android_view_View_removeCallbacks(this, this.postCheck);
                TimonTransmit.android_view_View_postDelayed(this, this.postCheck, this.postCheckDelay);
            }
            onSkipSetText();
            return;
        }
        long jNanoTime2 = System.nanoTime();
        originSetText(charSequence, bufferType);
        onSetTextEnd(System.nanoTime() - jNanoTime2);
    }

    public DmtTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maxAlpha = 1.0f;
        init(attributeSet, i);
    }
}
