package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated;

import X.C05BW;
import X.C0XNL;
import X.C734270SkQ;
import X.C734370Ska;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public final class SimpleTextStickerView extends TextView {
    public C734270SkQ a;

    public final C734270SkQ getConfig() {
        return this.a;
    }

    private final String getEllipsizedText() {
        boolean z;
        CharSequence text = getText();
        if (text != null && text.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || getLayout() == null) {
            return "";
        }
        String strSubstring = getText().toString().substring(0, getText().length() - getLayout().getEllipsisCount(getMaxLines() - 1));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void setConfig(C734270SkQ c734270SkQ) {
        this.a = c734270SkQ;
    }

    public static String LIZ(C734270SkQ c734270SkQ) {
        List<String> list = c734270SkQ.LIZJ;
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "\n", "", false, 4, (Object) null), " ", "", false, 4, (Object) null);
    }

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.SimpleTextStickerView", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_updated_SimpleTextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C734270SkQ c734270SkQ = this.a;
        if (c734270SkQ != null && c734270SkQ.LIZLLL == 4 && !c734270SkQ.LJFF) {
            String strLIZ = LIZ(c734270SkQ);
            String ellipsizedText = getEllipsizedText();
            if (!Intrinsics.areEqual(ellipsizedText, strLIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ellipsizedText);
                sb.append("...");
                ellipsizedText = StringBuilderCache.release(sb);
            }
            int color = getPaint().getColor();
            getPaint().setColor(C734370Ska.LIZ(color));
            Paint.Style style = getPaint().getStyle();
            getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            Paint.Cap strokeCap = getPaint().getStrokeCap();
            getPaint().setStrokeCap(Paint.Cap.ROUND);
            Paint.Join strokeJoin = getPaint().getStrokeJoin();
            getPaint().setStrokeJoin(Paint.Join.ROUND);
            float strokeWidth = getPaint().getStrokeWidth();
            getPaint().setStrokeWidth(C05BW.LIZ(3.0f));
            canvas.drawText(ellipsizedText, 0.0f, getBaseline(), getPaint());
            getPaint().setColor(color);
            getPaint().setStyle(style);
            getPaint().setStrokeCap(strokeCap);
            getPaint().setStrokeJoin(strokeJoin);
            getPaint().setStrokeWidth(strokeWidth);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleTextStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
