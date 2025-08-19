package com.ss.android.ugc.aweme.views;

import X.AbstractC1218450hhg;
import X.C0XNL;
import X.C1210990hVe;
import X.C1220550hl4;
import X.C21586619Th;
import X.InterfaceC1065380din;
import X.InterfaceC1220540hl3;
import X.InterfaceC21586719Ti;
import X.InterfaceC21586819Tj;
import X.InterfaceC819010Vxo;
import X.InterfaceC861590XkI;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.experiment.InterceptDescClickSpanForLvideoSplitLine;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import defpackage.v2;
import java.util.List;

/* loaded from: classes40.dex */
public class MentionTextView extends C1210990hVe {
    public static final /* synthetic */ int q = 0;
    public boolean b;
    public InterfaceC1220540hl3 c;
    public InterfaceC819010Vxo d;
    public int e;
    public float f;
    public int g;
    public SpannableString h;
    public boolean i;
    public boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13686m;
    public boolean n;
    public int o;
    public int p;

    public void setOnSpanLongClickListener(InterfaceC21586719Ti interfaceC21586719Ti) {
    }

    public void setOnSpanShowListener(InterfaceC21586819Tj interfaceC21586819Tj) {
    }

    public InterfaceC1220540hl3 getOnSpanClickListener() {
        return this.c;
    }

    public int getPreMeasuredHeight() {
        return this.p;
    }

    public int getPreMeasuredWidth() {
        return this.o;
    }

    public int getSpanColor() {
        return this.g;
    }

    public float getSpanSize() {
        return this.f;
    }

    public int getSpanStyle() {
        return this.e;
    }

    public SpannableString getSpannableString() {
        return this.h;
    }

    public InterfaceC1065380din getCustomSpanBuilder() {
        return new C21586619Th(this);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public CharSequence getText() {
        try {
            return super.getText();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men23", "gte", "java/lang/Exception", ProfileManager.VERSION);
            return super.getText();
        }
    }

    public final void init() {
        this.b = false;
        this.e = 0;
        this.f = getTextSize();
        this.g = getCurrentTextColor();
        setHighlightColor(0);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setCanScroll(boolean z) {
        this.i = z;
    }

    public void setIsHashTagClickable(boolean z) {
        this.n = z;
    }

    public void setIsHashTagEnhance(boolean z) {
        this.f13686m = z;
    }

    public void setOnSpanClickListener(InterfaceC1220540hl3 interfaceC1220540hl3) {
        this.c = interfaceC1220540hl3;
    }

    public void setOnSpanTouchListener(InterfaceC819010Vxo interfaceC819010Vxo) {
        this.d = interfaceC819010Vxo;
    }

    public void setShowUnderline(boolean z) {
        this.b = z;
    }

    public void setSpanColor(int i) {
        this.k = i;
    }

    public void setSpanSize(float f) {
        this.f = f;
    }

    public void setSpanStyle(int i) {
        this.e = i;
    }

    public MentionTextView(Context context) {
        super(context);
        this.i = true;
        this.j = true;
        this.f13686m = true;
        this.n = true;
        init();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.i && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.i && super.canScrollVertically(i)) {
            return true;
        }
        return false;
    }

    public void setMaxSize(int i) {
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
    }

    @Override // X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men23", "com_ss_android_ugc_aweme_views_MentionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJIFFI(List<TextExtraStruct> list, InterfaceC861590XkI interfaceC861590XkI) {
        CharSequence charSequenceLJJII = LJJII(getText(), list, interfaceC861590XkI, getCustomSpanBuilder());
        if (charSequenceLJJII instanceof SpannableString) {
            SpannableString spannableString = (SpannableString) charSequenceLJJII;
            this.h = spannableString;
            setText(spannableString);
        }
    }

    public MentionTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = true;
        this.j = true;
        this.f13686m = true;
        this.n = true;
        init();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        try {
            int i4 = this.p;
            if (i4 > 0 && (i3 = this.o) > 0) {
                setMeasuredDimension(i3, i4);
            } else {
                super.onMeasure(i, i2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men23", "omea", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof IllegalArgumentException) {
                super.onMeasure(i, i2);
            } else {
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    public MentionTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = true;
        this.j = true;
        this.f13686m = true;
        this.n = true;
        init();
    }

    public final void LJJI(int i, int i2, Object obj) {
        int length;
        SpannableString spannableString = this.h;
        if (spannableString != null && i <= (length = spannableString.length()) && i2 <= length && i <= i2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(this.h, obj, i, i2, 33);
            setText(this.h);
        }
    }

    public static CharSequence LJJII(CharSequence charSequence, List<TextExtraStruct> list, InterfaceC861590XkI interfaceC861590XkI, InterfaceC1065380din interfaceC1065380din) throws Resources.NotFoundException {
        int start;
        int end;
        if (charSequence == null || list == null || list.isEmpty()) {
            return charSequence;
        }
        SpannableString spannableString = new SpannableString(charSequence);
        if (TextUtils.isEmpty(spannableString.toString())) {
            return spannableString;
        }
        int length = spannableString.length();
        for (final TextExtraStruct textExtraStruct : list) {
            if (textExtraStruct != null && (interfaceC861590XkI == null || !interfaceC861590XkI.LIZ(textExtraStruct))) {
                if (textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() >= 0) {
                    if (textExtraStruct.getStart() < 0) {
                        start = 0;
                    } else {
                        start = textExtraStruct.getStart();
                    }
                    if (textExtraStruct.getEnd() > length) {
                        end = length;
                    } else {
                        end = textExtraStruct.getEnd();
                    }
                    if (end > start && textExtraStruct.getType() != 7 && textExtraStruct.getType() != 8 && textExtraStruct.getType() != 11) {
                        if (textExtraStruct.getType() == 65281) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textExtraStruct.getCustomSpan(), start, end, 33);
                        } else if (textExtraStruct.getType() != 4) {
                            if (textExtraStruct.getType() == 65282) {
                                final int color = textExtraStruct.getColor();
                                C21586619Th c21586619Th = (C21586619Th) interfaceC1065380din;
                                c21586619Th.getClass();
                                final MentionTextView mentionTextView = c21586619Th.LIZ;
                                final InterfaceC1220540hl3 interfaceC1220540hl3 = mentionTextView.c;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC1218450hhg(interfaceC1220540hl3, textExtraStruct, color) { // from class: X.0hl2
                                    public final InterfaceC1220540hl3 b;
                                    public final TextExtraStruct c;
                                    public final int d;
                                    public final boolean e;

                                    @Override // X.AbstractC1218450hhg, X.InterfaceC1218460hhh
                                    public final TextExtraStruct LIZ() {
                                        return this.c;
                                    }

                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View view) {
                                        InterfaceC1220540hl3 interfaceC1220540hl32;
                                        if (!NoDoubleClickUtils.isDoubleClick(view) && (interfaceC1220540hl32 = this.b) != null) {
                                            interfaceC1220540hl32.onClick(view, this.c);
                                        }
                                    }

                                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                    public final void updateDrawState(TextPaint textPaint) {
                                        int iArgb = this.d;
                                        if (iArgb == 0) {
                                            iArgb = textPaint.linkColor;
                                        }
                                        if (this.a) {
                                            this.f.getClass();
                                            iArgb = Color.argb(Math.round(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                                        }
                                        textPaint.setColor(iArgb);
                                        textPaint.setUnderlineText(this.f.b);
                                        textPaint.setFakeBoldText(this.e);
                                    }

                                    {
                                        this.b = interfaceC1220540hl3;
                                        this.c = textExtraStruct;
                                        this.d = color;
                                        this.e = textExtraStruct.isBoldText();
                                    }
                                }, start, end, 33);
                            } else if (textExtraStruct.getType() == 65286) {
                                final int color2 = textExtraStruct.getColor();
                                C21586619Th c21586619Th2 = (C21586619Th) interfaceC1065380din;
                                c21586619Th2.getClass();
                                final MentionTextView mentionTextView2 = c21586619Th2.LIZ;
                                final InterfaceC1220540hl3 interfaceC1220540hl32 = mentionTextView2.c;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC1218450hhg(interfaceC1220540hl32, textExtraStruct, color2) { // from class: X.0hl2
                                    public final InterfaceC1220540hl3 b;
                                    public final TextExtraStruct c;
                                    public final int d;
                                    public final boolean e;

                                    @Override // X.AbstractC1218450hhg, X.InterfaceC1218460hhh
                                    public final TextExtraStruct LIZ() {
                                        return this.c;
                                    }

                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View view) {
                                        InterfaceC1220540hl3 interfaceC1220540hl322;
                                        if (!NoDoubleClickUtils.isDoubleClick(view) && (interfaceC1220540hl322 = this.b) != null) {
                                            interfaceC1220540hl322.onClick(view, this.c);
                                        }
                                    }

                                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                    public final void updateDrawState(TextPaint textPaint) {
                                        int iArgb = this.d;
                                        if (iArgb == 0) {
                                            iArgb = textPaint.linkColor;
                                        }
                                        if (this.a) {
                                            this.f.getClass();
                                            iArgb = Color.argb(Math.round(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                                        }
                                        textPaint.setColor(iArgb);
                                        textPaint.setUnderlineText(this.f.b);
                                        textPaint.setFakeBoldText(this.e);
                                    }

                                    {
                                        this.b = interfaceC1220540hl32;
                                        this.c = textExtraStruct;
                                        this.d = color2;
                                        this.e = textExtraStruct.isBoldText();
                                    }
                                }, start, end, 33);
                            } else if (textExtraStruct.getType() == 65285) {
                                Object customSpan = textExtraStruct.getCustomSpan();
                                int i = start + 1;
                                if (i > end) {
                                    i = end;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, customSpan, start, i, 33);
                                C21586619Th c21586619Th3 = (C21586619Th) interfaceC1065380din;
                                c21586619Th3.getClass();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(c21586619Th3.LIZ.e), start, end, 33);
                                if (customSpan instanceof InterfaceC819010Vxo) {
                                    MentionTextView mentionTextView3 = c21586619Th3.LIZ;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1220550hl4(mentionTextView3, mentionTextView3.c, textExtraStruct, mentionTextView3.g, (InterfaceC819010Vxo) customSpan), start, end, 33);
                                }
                            } else if (textExtraStruct.getType() == 5) {
                                if (!textExtraStruct.isHideSearchWords()) {
                                    Object customSpan2 = textExtraStruct.getCustomSpan();
                                    if (customSpan2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, customSpan2, start, end, 33);
                                    }
                                    if (textExtraStruct.isClickable()) {
                                        C21586619Th c21586619Th4 = (C21586619Th) interfaceC1065380din;
                                        c21586619Th4.getClass();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(c21586619Th4.LIZ.e), start, end, 33);
                                        if (customSpan2 instanceof InterfaceC819010Vxo) {
                                            MentionTextView mentionTextView4 = c21586619Th4.LIZ;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1220550hl4(mentionTextView4, mentionTextView4.c, textExtraStruct, mentionTextView4.g, (InterfaceC819010Vxo) customSpan2), start, end, 33);
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c21586619Th4.LIZ(textExtraStruct), start, end, 33);
                                        }
                                    }
                                }
                            } else if (textExtraStruct.getType() == 14 && textExtraStruct.getSubtype() == 9) {
                                C21586619Th c21586619Th5 = (C21586619Th) interfaceC1065380din;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c21586619Th5.LIZ.getResources(), R.color.__res_0x7f0601f2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c21586619Th5.LIZ(textExtraStruct), start, end, 33);
                            } else if (textExtraStruct.getType() == 14) {
                                Object customSpan3 = textExtraStruct.getCustomSpan();
                                if (customSpan3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, customSpan3, start, end, 33);
                                    if (textExtraStruct.isClickable()) {
                                        if (customSpan3 instanceof InterfaceC819010Vxo) {
                                            C21586619Th c21586619Th6 = (C21586619Th) interfaceC1065380din;
                                            c21586619Th6.getClass();
                                            MentionTextView mentionTextView5 = c21586619Th6.LIZ;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1220550hl4(mentionTextView5, mentionTextView5.c, textExtraStruct, mentionTextView5.g, (InterfaceC819010Vxo) customSpan3), start, end, 33);
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, ((C21586619Th) interfaceC1065380din).LIZ(textExtraStruct), start, end, 33);
                                        }
                                    }
                                }
                            } else if (textExtraStruct.getType() == 65289) {
                                C21586619Th c21586619Th7 = (C21586619Th) interfaceC1065380din;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c21586619Th7.LIZ(textExtraStruct), start, end, 33);
                                int i2 = end - 3;
                                if (i2 >= 0) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c21586619Th7.LIZ.getResources(), R.color.TextPrimary)), i2, end, 33);
                                }
                                if (i2 >= start) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(c21586619Th7.LIZ.e), start, i2, 33);
                                }
                            } else if (textExtraStruct.getType() == 12) {
                                ((C21586619Th) interfaceC1065380din).LIZ.getTextSize();
                            } else {
                                C21586619Th c21586619Th8 = (C21586619Th) interfaceC1065380din;
                                if (textExtraStruct.getType() == 2) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c21586619Th8.LIZ.getResources(), R.color.TextPrimary);
                                } else if (textExtraStruct.getType() != 0 && textExtraStruct.getType() != 1) {
                                    if (textExtraStruct.getType() == 3) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c21586619Th8.LIZ.getResources(), R.color.TextPrimary);
                                    }
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c21586619Th8.LIZ.getResources(), R.color.__res_0x7f0601f2);
                                }
                                if (!((Boolean) InterceptDescClickSpanForLvideoSplitLine.LIZ.getValue()).booleanValue() || textExtraStruct.getType() != 20) {
                                    if (textExtraStruct.getType() != 1 || c21586619Th8.LIZ.n) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c21586619Th8.LIZ(textExtraStruct), start, end, 33);
                                    }
                                    if (textExtraStruct.getType() == 3) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), start, end, 33);
                                    } else if ((textExtraStruct.getType() != 1 || c21586619Th8.LIZ.f13686m) && c21586619Th8.LIZ.j) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(c21586619Th8.LIZ.e), start, end, 33);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) c21586619Th8.LIZ.f), start, end, 33);
                                }
                            }
                        }
                    }
                }
            }
        }
        ((C21586619Th) interfaceC1065380din).LIZ.getClass();
        return spannableString;
    }
}
