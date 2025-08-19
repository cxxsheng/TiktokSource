package com.bytedance.android.livesdk.widget;

import X.C1438100nPx;
import X.C1449620niX;
import X.C1449630niY;
import X.C2359291HGy;
import X.C2570009vT;
import X.InterfaceC1442760nXT;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TextCorrectionEditText extends AppCompatEditText {
    public C1438100nPx a;
    public boolean b;
    public boolean c;
    public boolean d;
    public InterfaceC1442760nXT e;
    public String f;
    public String g;
    public C1449620niX h;

    public final boolean getAdjustSize() {
        return this.d;
    }

    public final boolean getAutomaticChanged() {
        return this.b;
    }

    public final String getCurrentUserId() {
        return this.g;
    }

    public final InterfaceC1442760nXT getListener() {
        return this.e;
    }

    public final String getLiveType() {
        return this.f;
    }

    public final boolean getPopDown() {
        return this.c;
    }

    public final void setAdjustSize(boolean z) {
        this.d = z;
    }

    public final void setAutomaticChanged(boolean z) {
        this.b = z;
    }

    public final void setCurrentUserId(String str) {
        this.g = str;
    }

    public final void setListener(InterfaceC1442760nXT interfaceC1442760nXT) {
        this.e = interfaceC1442760nXT;
    }

    public final void setLiveType(String str) {
        this.f = str;
    }

    public final void setPopDown(boolean z) {
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0niX, android.text.TextWatcher] */
    public final void LIZ(List<C2570009vT> list) {
        List<String> list2;
        final Editable text = getText();
        if (text != null) {
            if (this.h == null) {
                ?? r0 = new TextWatcher() { // from class: X.0niX
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                    }

                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                        C1449630niY[] c1449630niYArr;
                        Editable text2 = this.a.getText();
                        if (text2 != null) {
                            Editable editable = text;
                            TextCorrectionEditText textCorrectionEditText = this.a;
                            if (i2 == 1 && i3 == 0 && i <= editable.length() && (c1449630niYArr = (C1449630niY[]) text2.getSpans(0, i, C1449630niY.class)) != null && c1449630niYArr.length != 0) {
                                Iterator it = ArrayIteratorKt.iterator(c1449630niYArr);
                                while (it.hasNext()) {
                                    C1449630niY c1449630niY = (C1449630niY) it.next();
                                    if (text2.getSpanEnd(c1449630niY) == i) {
                                        textCorrectionEditText.LIZIZ("delete", c1449630niY.c, c1449630niY.d);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                };
                this.h = r0;
                addTextChangedListener(r0);
            }
            Iterator it = ArrayIteratorKt.iterator(text.getSpans(0, length(), C1449630niY.class));
            while (it.hasNext()) {
                text.removeSpan(it.next());
            }
            if (list != null && !list.isEmpty()) {
                for (C2570009vT c2570009vT : list) {
                    if (c2570009vT != null && c2570009vT.a <= text.length() - 1 && c2570009vT.b != null && (list2 = c2570009vT.c) != null && !list2.isEmpty()) {
                        int i = c2570009vT.a;
                        String str = c2570009vT.b;
                        Intrinsics.checkNotNull(str);
                        String string = text.subSequence(i, str.length() + i).toString();
                        if (Intrinsics.areEqual(string, c2570009vT.b)) {
                            C1449630niY c1449630niY = new C1449630niY(this, c2570009vT);
                            c1449630niY.c = string;
                            List<String> list3 = c2570009vT.c;
                            Intrinsics.checkNotNull(list3);
                            c1449630niY.d = list3.get(0);
                            int i2 = c2570009vT.a;
                            text.setSpan(c1449630niY, i2, string.length() + i2, 33);
                        }
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = this.f;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("live_type", str2);
                String str4 = this.g;
                if (str4 != null) {
                    str3 = str4;
                }
                linkedHashMap.put("anchor_id", str3);
                C2359291HGy.LIZLLL().sendLog("livesdk_text_error_show", linkedHashMap, new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0nX4 r0 = X.C1442510nX4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L22
            boolean r0 = super.onTouchEvent(r7)
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto La3
            boolean r5 = r0.booleanValue()
            goto L84
        L22:
            int r4 = r7.getAction()
            r3 = 1
            if (r4 == 0) goto L30
            if (r4 == r3) goto L30
        L2b:
            boolean r0 = super.onTouchEvent(r7)
            goto L17
        L30:
            float r0 = r7.getX()
            int r5 = (int) r0
            float r0 = r7.getY()
            int r1 = (int) r0
            int r0 = r6.getTotalPaddingLeft()
            int r5 = r5 - r0
            int r0 = r6.getTotalPaddingTop()
            int r1 = r1 - r0
            int r0 = r6.getScrollX()
            int r5 = r5 + r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            int r1 = r1 + r0
            android.text.Layout r2 = r6.getLayout()
            int r1 = r2.getLineForVertical(r1)
            float r0 = (float) r5
            int r2 = r2.getOffsetForHorizontal(r1, r0)
            android.text.Editable r0 = r6.getText()
            if (r0 != 0) goto L66
            boolean r0 = super.onTouchEvent(r7)
            goto L17
        L66:
            android.text.Editable r1 = r6.getText()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Class<android.text.style.ClickableSpan> r0 = android.text.style.ClickableSpan.class
            java.lang.Object[] r2 = r1.getSpans(r2, r2, r0)
            android.text.style.ClickableSpan[] r2 = (android.text.style.ClickableSpan[]) r2
            if (r2 == 0) goto L2b
            int r1 = r2.length
            r0 = 0
            if (r1 == 0) goto L2b
            if (r4 != r3) goto L82
            r0 = r2[r0]
            r0.onClick(r6)
        L82:
            r0 = 1
            goto L17
        L84:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L96
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto La2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L96
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto La2
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L96
            return r5
        L96:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.w.TextCorrectionEditText"
            java.lang.String r0 = "com_bytedance_android_livesdk_widget_TextCorrectionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La2:
            return r5
        La3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.TextCorrectionEditText.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextCorrectionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
    }

    public final void LIZIZ(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str4 = this.f;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("live_type", str4);
        String str5 = this.g;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("anchor_id", str5);
        linkedHashMap.put("text_action_type", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("typo_word", str2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("cue_word", str3);
        C2359291HGy.LIZLLL().sendLog("livesdk_text_error_floating_layer_action", linkedHashMap, new Object[0]);
    }
}
