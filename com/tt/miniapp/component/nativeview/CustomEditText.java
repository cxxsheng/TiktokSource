package com.tt.miniapp.component.nativeview;

import X.C0XNL;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.view.TextChangedAdapter;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.ComponentConfig;
import defpackage.v2;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public abstract class CustomEditText extends AppCompatEditText {
    public static final Companion Companion = new Companion();
    public static final InputFilter[] NO_FILTERS = new InputFilter[0];
    public float actionDownX;
    public float actionDownY;
    public int cacheSelectionEnd;
    public int cacheSelectionStart;
    public String cacheValue;
    public long createTimeMillis;
    public int cursor;
    public int focusTimes;
    public FontStyle fontStyle;
    public FontStyle hintFontStyle;
    public long lastEditTime;
    public boolean notConsumeMove;
    public boolean userChange;
    public int valueChangeTimes;

    public boolean com_tt_miniapp_component_nativeview_CustomEditText__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void onConfirmClick();

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_CustomEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void syncChangeToJs();

    public static final class Companion {
        public final InputFilter[] getNO_FILTERS() {
            return CustomEditText.NO_FILTERS;
        }
    }

    /* loaded from: classes47.dex */
    public static final class FontStyle {
        public boolean fontBold;
        public float fontSize;

        private Object[] getObjects() {
            return new Object[]{Float.valueOf(this.fontSize), Boolean.valueOf(this.fontBold)};
        }

        public final FontStyle copy(float f, boolean z) {
            return new FontStyle(f, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FontStyle) {
                return CheckNpe.checkEqual(((FontStyle) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CustomEditText$FontStyle:%s,%s", getObjects());
        }

        public final boolean getFontBold() {
            return this.fontBold;
        }

        public final float getFontSize() {
            return this.fontSize;
        }

        public FontStyle() {
            this(18.0f, false);
        }

        public final void setFontBold(boolean z) {
            this.fontBold = z;
        }

        public final void setFontSize(float f) {
            this.fontSize = f;
        }

        public FontStyle(float f, boolean z) {
            this.fontSize = f;
            this.fontBold = z;
        }
    }

    public final long getCreateTimeMillis() {
        return this.createTimeMillis;
    }

    public final int getFocusTimes() {
        return this.focusTimes;
    }

    public final FontStyle getFontStyle() {
        return this.fontStyle;
    }

    public final FontStyle getHintFontStyle() {
        return this.hintFontStyle;
    }

    public final int getValueChangeTimes() {
        return this.valueChangeTimes;
    }

    public final int getDuration() {
        return (int) ((System.currentTimeMillis() - this.createTimeMillis) / 1000);
    }

    public final void postCancelEvent() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
    }

    private final boolean isEditing() {
        boolean z;
        if (hasFocus() && System.currentTimeMillis() - this.lastEditTime < 100) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEditing: ");
        sb.append(z);
        BdpLogger.d("CustomEditText", StringBuilderCache.release(sb));
        return z;
    }

    public final void requestFocusWithSelection() {
        int length;
        Editable text = getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        int i = this.cacheSelectionEnd;
        int i2 = this.cacheSelectionStart;
        if (i2 >= 0 && i2 <= i && i <= length) {
            super.setSelection(i2, i);
        } else {
            int i3 = this.cursor;
            if (i3 >= 0 && i3 < length) {
                super.setSelection(i3);
            } else {
                super.setSelection(length);
            }
        }
        requestFocus();
    }

    public final void setCreateTimeMillis(long j) {
        this.createTimeMillis = j;
    }

    public final void setFocusTimes(int i) {
        this.focusTimes = i;
    }

    @Override // android.widget.EditText
    public void setSelection(int i) {
        this.cursor = i;
    }

    public final void setSelectionEnd(int i) {
        this.cacheSelectionEnd = i;
    }

    public final void setSelectionStart(int i) {
        this.cacheSelectionStart = i;
    }

    public final void setValueChangeTimes(int i) {
        this.valueChangeTimes = i;
    }

    public final void setFontStyle(FontStyle fontStyle) {
        Intrinsics.checkNotNullParameter(fontStyle, "<set-?>");
        this.fontStyle = fontStyle;
    }

    public final void setHintFontStyle(FontStyle fontStyle) {
        Intrinsics.checkNotNullParameter(fontStyle, "<set-?>");
        this.hintFontStyle = fontStyle;
    }

    public final void setMaxLength(int i) {
        if (i > 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
            setText(getText());
        } else {
            setFilters(NO_FILTERS);
        }
    }

    public final void debounceSetValue(final boolean z) {
        int length;
        if (isEditing()) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.CustomEditText.debounceSetValue.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CustomEditText.this.debounceSetValue(z);
                }
            }, 100L);
            return;
        }
        String str = this.cacheValue;
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(getText()))) {
            this.userChange = z;
            setText(str);
            Editable text = getText();
            if (text != null) {
                length = text.length();
            } else {
                length = 0;
            }
            super.setSelection(length);
        }
        this.cacheValue = null;
    }

    public final void scrollToVisibleAreaIfNeed(BaseWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Rect rect = new Rect();
        getLocalVisibleRect(rect);
        int i = rect.top;
        if (i < 0) {
            webView.scrollBy(0, i);
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this, iArr);
        int measuredHeight = (iArr[1] + getMeasuredHeight()) - UIUtils.getDeviceHeight(getContext());
        if (measuredHeight <= 0) {
            return;
        }
        webView.scrollBy(0, measuredHeight);
    }

    public void setFontStyle(boolean z) {
        float fontSize;
        if (z) {
            getPaint().setFakeBoldText(this.hintFontStyle.getFontBold());
            fontSize = this.hintFontStyle.getFontSize();
        } else {
            getPaint().setFakeBoldText(this.fontStyle.getFontBold());
            fontSize = this.fontStyle.getFontSize();
        }
        setTextSize(fontSize);
    }

    public final int setTextAline(String textAlign) {
        Intrinsics.checkNotNullParameter(textAlign, "textAlign");
        if (TextUtils.equals(textAlign, "center")) {
            return 1;
        }
        if (!TextUtils.equals(textAlign, "left")) {
            if (!TextUtils.equals(textAlign, "right")) {
                if (LocaleManager.getInst().isRTL()) {
                    setTextDirection(4);
                    setLayoutDirection(1);
                } else {
                    return 8388611;
                }
            }
            return 8388613;
        }
        return 8388611;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEditText(AbsoluteLayout absoluteLayout) {
        super(absoluteLayout.getContext());
        Intrinsics.checkNotNullParameter(absoluteLayout, "absoluteLayout");
        this.fontStyle = new FontStyle(18.0f, false);
        this.hintFontStyle = new FontStyle(18.0f, false);
        this.cursor = -1;
        this.cacheSelectionStart = -1;
        this.cacheSelectionEnd = -1;
        this.userChange = true;
        this.lastEditTime = -1L;
        this.createTimeMillis = System.currentTimeMillis();
        absoluteLayout.setFocusable(true);
        absoluteLayout.setFocusableInTouchMode(true);
        setFocusableInTouchMode(true);
        addTextChangedListener(new TextChangedAdapter() { // from class: com.tt.miniapp.component.nativeview.CustomEditText.1
            @Override // com.tt.miniapp.view.TextChangedAdapter, android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                if (!this.textChanged && ComponentConfig.Companion.getDisableComponentApiOptimize()) {
                    return;
                }
                CustomEditText customEditText = CustomEditText.this;
                customEditText.setValueChangeTimes(customEditText.getValueChangeTimes() + 1);
                customEditText.getValueChangeTimes();
                CustomEditText customEditText2 = CustomEditText.this;
                if (TextUtils.isEmpty(s) && !TextUtils.isEmpty(CustomEditText.this.getHint())) {
                    z = true;
                } else {
                    z = false;
                }
                customEditText2.setFontStyle(z);
                CustomEditText customEditText3 = CustomEditText.this;
                if (customEditText3.userChange) {
                    customEditText3.lastEditTime = System.currentTimeMillis();
                    CustomEditText.this.syncChangeToJs();
                } else {
                    customEditText3.userChange = true;
                }
            }
        });
        setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tt.miniapp.component.nativeview.CustomEditText.2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                    return false;
                }
                CustomEditText.this.onConfirmClick();
                return true;
            }
        });
    }

    public final boolean checkHasConsumedMove(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                this.actionDownX = motionEvent.getX();
                this.actionDownY = motionEvent.getY();
            } else if (motionEvent.getAction() == 2) {
                if (Math.abs(motionEvent.getX() - this.actionDownX) >= 50.0f || Math.abs(motionEvent.getY() - this.actionDownY) >= 50.0f) {
                    this.notConsumeMove = true;
                }
            } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.notConsumeMove) {
                this.notConsumeMove = false;
                return false;
            }
        }
        return !this.notConsumeMove;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateImeOptions(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "confirmType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -934396624: goto L14;
                case -906336856: goto L1e;
                case 3304: goto L28;
                case 3089282: goto L32;
                case 3377907: goto L3c;
                case 3526536: goto L46;
                default: goto Lc;
            }
        Lc:
            int r0 = r1.getImeOptions()
        L10:
            r1.setImeOptions(r0)
            return
        L14:
            java.lang.String r0 = "return"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 0
            goto L10
        L1e:
            java.lang.String r0 = "search"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 3
            goto L10
        L28:
            java.lang.String r0 = "go"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 2
            goto L10
        L32:
            java.lang.String r0 = "done"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 6
            goto L10
        L3c:
            java.lang.String r0 = "next"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 5
            goto L10
        L46:
            java.lang.String r0 = "send"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 4
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.CustomEditText.updateImeOptions(java.lang.String):void");
    }

    @Override // android.widget.EditText
    public void setSelection(int i, int i2) {
        this.cacheSelectionStart = i;
        this.cacheSelectionEnd = i2;
    }

    public static boolean com_tt_miniapp_component_nativeview_CustomEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CustomEditText customEditText, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(customEditText.com_tt_miniapp_component_nativeview_CustomEditText__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, customEditText);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.CustomEditText", "com_tt_miniapp_component_nativeview_CustomEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            super.setSelection(0);
        }
    }

    public final void setInputValue(String str, Integer num, boolean z) {
        int length;
        int length2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInputValue: value=");
        sb.append(str);
        sb.append(", cursor=");
        sb.append(num);
        sb.append(", userChange=");
        sb.append(z);
        BdpLogger.d("CustomEditText", StringBuilderCache.release(sb));
        if (str != null && !Intrinsics.areEqual(str, String.valueOf(getText()))) {
            if (ComponentConfig.Companion.getEnableDebounce()) {
                if (this.cacheValue == null) {
                    this.cacheValue = str;
                    debounceSetValue(z);
                } else {
                    this.cacheValue = str;
                }
            } else {
                this.userChange = z;
                setText(str);
                Editable text = getText();
                if (text != null) {
                    length2 = text.length();
                } else {
                    length2 = 0;
                }
                super.setSelection(length2);
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            Editable text2 = getText();
            if (text2 != null) {
                length = text2.length();
            } else {
                length = 0;
            }
            if (iIntValue >= 0 && iIntValue < length) {
                super.setSelection(num.intValue());
            }
        }
    }

    public static /* synthetic */ void setInputValue$default(CustomEditText customEditText, String str, Integer num, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = true;
            }
            customEditText.setInputValue(str, num, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInputValue");
    }
}
