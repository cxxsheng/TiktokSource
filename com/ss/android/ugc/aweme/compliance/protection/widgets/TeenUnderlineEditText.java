package com.ss.android.ugc.aweme.compliance.protection.widgets;

import X.C0XNL;
import Y.ATListenerS626S0100000_20;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class TeenUnderlineEditText extends AppCompatEditText implements Runnable {
    public CallbackRunnable _d_p;
    public float a;
    public int b;
    public float c;
    public int d;
    public float e;
    public float f;
    public int g;
    public int h;
    public int i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f9255m;
    public float n;
    public int o;
    public boolean p;
    public Drawable q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9256t;
    public final Lazy u;
    public final Lazy v;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InputShowType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InputShowType[] $VALUES;
        public static final InputShowType CIRCLE;
        public static final InputShowType ORIGINAL;
        public static final InputShowType STAR;
        public final int value;

        public static EnumEntries<InputShowType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static InputShowType[] values() {
            return (InputShowType[]) $VALUES.clone();
        }

        static {
            InputShowType inputShowType = new InputShowType("CIRCLE", 0, 0);
            CIRCLE = inputShowType;
            InputShowType inputShowType2 = new InputShowType("ORIGINAL", 1, 1);
            ORIGINAL = inputShowType2;
            InputShowType inputShowType3 = new InputShowType("STAR", 2, 2);
            STAR = inputShowType3;
            InputShowType[] inputShowTypeArr = {inputShowType, inputShowType2, inputShowType3};
            $VALUES = inputShowTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(inputShowTypeArr);
        }

        public static InputShowType valueOf(String str) {
            return (InputShowType) Enum.valueOf(InputShowType.class, str);
        }

        public InputShowType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    private final Paint getCirclePaint() {
        return (Paint) this.v.getValue();
    }

    private final Paint getLinePaint() {
        return (Paint) this.f9256t.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.u.getValue();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        if (this.s && this.r == 0) {
            Drawable drawable = this.q;
            if (drawable != null) {
                if (this.p) {
                    i = 0;
                } else {
                    i = 255;
                }
                drawable.setAlpha(i);
            }
            this.p = !this.p;
            TimonTransmit.android_view_View_postDelayed(this, this, 500L);
        }
    }

    public final int LIZIZ(int i) {
        return (int) ((getContext().getResources().getDisplayMetrics().density * i) + 0.5d);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.TeenUnderlineEditText", "com_ss_android_ugc_aweme_compliance_protection_widgets_TeenUnderlineEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        String string;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i2 = this.h;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Paint linePaint = getLinePaint();
            Editable text = getText();
            if (text != null && text.length() == i4) {
                i = this.d;
            } else {
                i = this.b;
            }
            linePaint.setColor(i);
            float f = this.f;
            float f2 = (this.e + f) * i4;
            float f3 = f2 + f;
            float strokeWidth = this.a - (getLinePaint().getStrokeWidth() / 2);
            Editable text2 = getText();
            if (text2 != null && text2.length() == i4 && this.l && this.s) {
                Drawable drawable = this.q;
                if (drawable != null) {
                    int i5 = this.o;
                    drawable.setBounds((int) f2, i5, (int) (this.n + f2), (int) (this.a - i5));
                }
                Drawable drawable2 = this.q;
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
            }
            canvas.drawLine(f2, strokeWidth, f3, strokeWidth, getLinePaint());
        }
        Editable text3 = getText();
        if (text3 == null || (string = text3.toString()) == null) {
            string = "";
        }
        ArrayList arrayList = new ArrayList(string.length());
        int i6 = 0;
        while (i3 < string.length()) {
            char cCharAt = string.charAt(i3);
            int i7 = i6 + 1;
            int i8 = this.i;
            if (i8 == InputShowType.CIRCLE.getValue()) {
                float f4 = this.f;
                float f5 = 2;
                canvas.drawCircle(((this.e + f4) * i6) + (f4 / f5), this.a / f5, this.j, getCirclePaint());
            } else if (i8 == InputShowType.STAR.getValue()) {
                LIZ(i6, canvas, "*");
            } else if (i8 == InputShowType.ORIGINAL.getValue()) {
                LIZ(i6, canvas, String.valueOf(cCharAt));
            }
            arrayList.add(Unit.INSTANCE);
            i3++;
            i6 = i7;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenUnderlineEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        this.r = i;
        if (i == 0) {
            run();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        float f = this.e;
        this.f = (measuredWidth - (f * (r1 - 1))) / this.h;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.s = z;
        if (z) {
            run();
        }
    }

    public final void LIZ(int i, Canvas canvas, String str) {
        float f;
        Rect rect = new Rect();
        getTextPaint().getTextBounds(str, 0, str.length(), rect);
        float fWidth = rect.width();
        float fHeight = rect.height();
        float f2 = this.f;
        float f3 = 2;
        float fLIZIZ = (((this.e + f2) * i) + ((f2 - fWidth) / f3)) - LIZIZ(1);
        if (!Intrinsics.areEqual(str, "*")) {
            float f4 = this.a;
            f = f4 - ((f4 - fHeight) / f3);
        } else {
            float f5 = this.a;
            f = (f5 - ((f5 - fHeight) / f3)) + getTextPaint().getFontMetrics().descent;
        }
        canvas.drawText(str, fLIZIZ, f, getTextPaint());
        if (this.k) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawRect(fLIZIZ + LIZIZ(1), (this.a - fHeight) / f3, fLIZIZ + LIZIZ(1) + fWidth, ((this.a - fHeight) / f3) + fHeight, paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenUnderlineEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = true;
        this.r = 4;
        this.f9256t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 311));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 312));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 310));
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04036c, R.attr.__res_0x7f040433, R.attr.__res_0x7f04049a, R.attr.__res_0x7f04049c, R.attr.__res_0x7f04049d, R.attr.__res_0x7f04051a, R.attr.__res_0x7f040719, R.attr.__res_0x7f040867, R.attr.__res_0x7f040868, R.attr.__res_0x7f040869, R.attr.__res_0x7f04086a, R.attr.__res_0x7f040996, R.attr.__res_0x7f040c39}, i, 0);
        this.b = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        this.c = typedArrayObtainStyledAttributes.getDimension(8, LIZIZ(1));
        this.e = typedArrayObtainStyledAttributes.getDimension(10, LIZIZ(10));
        this.d = typedArrayObtainStyledAttributes.getColor(9, this.b);
        this.g = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        this.j = typedArrayObtainStyledAttributes.getDimension(0, getTextSize() / 3.0f);
        this.h = typedArrayObtainStyledAttributes.getInt(11, 4);
        this.i = typedArrayObtainStyledAttributes.getInt(6, InputShowType.CIRCLE.getValue());
        this.l = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f9255m = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        this.n = typedArrayObtainStyledAttributes.getDimension(4, LIZIZ(2));
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, LIZIZ(6));
        this.k = typedArrayObtainStyledAttributes.getBoolean(5, true);
        typedArrayObtainStyledAttributes.recycle();
        setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.h)});
        setFocusableInTouchMode(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS626S0100000_20(this, 8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.050j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13250050j.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13250050j viewOnLongClickListenerC13250050j, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13250050j.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.TeenUnderlineEditText$initView$2", "com_ss_android_ugc_aweme_compliance_protection_widgets_TeenUnderlineEditText$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13250050j.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        if (this.l) {
            this.q = new ColorDrawable(this.f9255m);
        }
    }
}
