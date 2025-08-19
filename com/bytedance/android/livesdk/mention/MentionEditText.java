package com.bytedance.android.livesdk.mention;

import X.C0QW6;
import X.C0XNL;
import X.C1584090rDQ;
import X.C1603670rj0;
import X.C1611740rw1;
import X.InterfaceC1163750gHS;
import Y.AComparatorS812S0100000_32;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.expression.MentionSpan;
import com.bytedance.android.livesdk.interactivity.api.expression.TextExtraStruct;
import com.bytedance.android.livesdk.mention.MentionEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class MentionEditText extends C1603670rj0 {
    public C0QW6 e;
    public int f;
    public boolean g;
    public C1611740rw1 h;
    public List<C1611740rw1> i;
    public final List<TextWatcher> j;
    public View.OnKeyListener k;

    private void setClip(String str) {
    }

    public void setOnMentionInputListener(InterfaceC1163750gHS interfaceC1163750gHS) {
    }

    public int getMentionTextTypeface() {
        return this.f;
    }

    public List<TextExtraStruct> getCompatTextExtraStructList() {
        return getTextExtraStructList();
    }

    public int getMentionTextCount() {
        MentionSpan[] mentionText = getMentionText();
        if (mentionText == null) {
            return 0;
        }
        return mentionText.length;
    }

    public MentionSpan[] getMentionText() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class);
            Arrays.sort(mentionSpanArr, new AComparatorS812S0100000_32(text, 17));
            return mentionSpanArr;
        }
        return null;
    }

    public ArrayList<TextExtraStruct> getTextExtraStructList() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            for (MentionSpan mentionSpan : getMentionText()) {
                mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                arrayList.add(mentionSpan.d);
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        MentionSavedState mentionSavedState = new MentionSavedState(super.onSaveInstanceState());
        mentionSavedState.a = getText().toString();
        mentionSavedState.b = Math.max(getSelectionEnd(), 0);
        mentionSavedState.c = getCompatTextExtraStructList();
        return mentionSavedState;
    }

    public static class MentionSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<MentionSavedState> CREATOR = new Parcelable.Creator<MentionSavedState>() { // from class: X.0s6K
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState[] newArray(int i) {
                return new MentionEditText.MentionSavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState createFromParcel(Parcel parcel) {
                try {
                    return new MentionEditText.MentionSavedState(parcel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.men2.MentionEditText$MentionSavedState$1", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        };
        public String a;
        public int b;
        public List<TextExtraStruct> c;

        public MentionSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public MentionSavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.b = parcel.readInt();
            Bundle bundle = parcel.readBundle(getClass().getClassLoader());
            if (bundle != null) {
                this.c = bundle.getParcelableArrayList("text_extra_struct");
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("text_extra_struct", (ArrayList) this.c);
            parcel.writeBundle(bundle);
        }
    }

    public void setMentionTextTypeface(int i) {
        this.f = i;
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        this.k = onKeyListener;
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        super.addTextChangedListener(textWatcher);
        List<TextWatcher> list = this.j;
        if (list != null && textWatcher != null) {
            list.add(textWatcher);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        final InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        return new InputConnectionWrapper(inputConnectionOnCreateInputConnection, this) { // from class: X.0rw0
            public final MentionEditText LIZ;

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean sendKeyEvent(KeyEvent keyEvent) {
                int i;
                MentionEditText mentionEditText = this.LIZIZ;
                View.OnKeyListener onKeyListener = mentionEditText.k;
                if (onKeyListener != null && onKeyListener.onKey(mentionEditText, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67) {
                    int selectionStart = this.LIZ.getSelectionStart();
                    C1611740rw1 c1611740rw1LIZIZ = this.LIZIZ.LIZIZ(selectionStart, this.LIZ.getSelectionEnd());
                    if (c1611740rw1LIZIZ == null) {
                        this.LIZIZ.g = false;
                        return super.sendKeyEvent(keyEvent);
                    }
                    MentionEditText mentionEditText2 = this.LIZIZ;
                    if (!mentionEditText2.g && selectionStart != (i = c1611740rw1LIZIZ.LIZ)) {
                        mentionEditText2.g = true;
                        mentionEditText2.h = c1611740rw1LIZIZ;
                        if (Build.VERSION.SDK_INT >= 25) {
                            setSelection(i, c1611740rw1LIZIZ.LIZIZ);
                            return true;
                        }
                        setSelection(c1611740rw1LIZIZ.LIZIZ, i);
                        return true;
                    }
                    mentionEditText2.g = false;
                    return super.sendKeyEvent(keyEvent);
                }
                return super.sendKeyEvent(keyEvent);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                try {
                    return super.commitText(charSequence, i);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.men2.men11", "com11te", "java/lang/NullPointerException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return true;
                }
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i, int i2) {
                MentionSpan[] mentionSpanArr;
                int i3 = i2;
                if (i == 1) {
                    if (i3 == 0) {
                        Editable text = this.LIZIZ.getText();
                        if (text != null && text.length() > 0) {
                            MentionEditText mentionEditText = this.LIZIZ;
                            mentionEditText.getClass();
                            int length = text.length();
                            int iMax = Math.max(mentionEditText.getSelectionStart() - i, 0);
                            int iMin = Math.min(mentionEditText.getSelectionEnd(), length);
                            int i4 = iMax;
                            int i5 = iMin;
                            boolean z = false;
                            boolean z2 = false;
                            for (CharacterStyle characterStyle : (CharacterStyle[]) text.getSpans(0, length, CharacterStyle.class)) {
                                int spanStart = text.getSpanStart(characterStyle);
                                int spanEnd = text.getSpanEnd(characterStyle);
                                if (!z && spanStart <= iMax && spanEnd > iMax) {
                                    z = true;
                                    i4 = spanStart;
                                }
                                if (!z2 && spanStart < iMin && spanEnd >= iMin) {
                                    z2 = true;
                                    i5 = spanEnd;
                                }
                                if (z && z2) {
                                    break;
                                }
                            }
                            if (i4 > i5) {
                                int i6 = i5;
                                i5 = i4;
                                i4 = i6;
                            }
                            C1611740rw1 c1611740rw1LIZIZ = this.LIZIZ.LIZIZ(i4, i5);
                            if (c1611740rw1LIZIZ != null && (mentionSpanArr = (MentionSpan[]) text.getSpans(c1611740rw1LIZIZ.LIZ, c1611740rw1LIZIZ.LIZIZ, MentionSpan.class)) != null && mentionSpanArr.length > 0) {
                                if (sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67))) {
                                    return true;
                                }
                                return false;
                            }
                            text.delete(i4, i5);
                        }
                        return false;
                    }
                } else if (i < 0) {
                    int i7 = -i3;
                    i3 = -i;
                    i = i7;
                }
                return super.deleteSurroundingText(i, i3);
            }

            {
                this.LIZ = this;
            }
        };
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        super.removeTextChangedListener(textWatcher);
        List<TextWatcher> list = this.j;
        if (list != null && textWatcher != null) {
            ((ArrayList) list).remove(textWatcher);
        }
    }

    public void setTextWithoutAutoSelectLast(String str) {
        try {
            super.setText(str, TextView.BufferType.EDITABLE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.men2.men7", "setTextWithoutAutoSelectLast", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public MentionEditText(Context context) {
        super(context);
        this.j = new ArrayList();
        this.i = new ArrayList(5);
        addTextChangedListener(new TextWatcher() { // from class: X.0gHR
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (i3 == 1 && !TextUtils.isEmpty(charSequence) && '@' == charSequence.toString().charAt(i)) {
                    this.a.getClass();
                }
            }
        });
        Context context2 = getContext();
        if (context2 != null && context2.getResources().getConfiguration().getLayoutDirection() == 1) {
            setTextAlignment(5);
            setGravity(getGravity() | 8388611);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof MentionSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        MentionSavedState mentionSavedState = (MentionSavedState) parcelable;
        super.onRestoreInstanceState(mentionSavedState.getSuperState());
        setText(mentionSavedState.a);
        int iMin = Math.min(mentionSavedState.b, getText().length());
        if (iMin >= 0) {
            setSelection(iMin);
        }
        setTextExtraList(mentionSavedState.c);
    }

    @Override // X.C1603670rj0, com.bytedance.android.live.core.widget.GradientEditText, com.bytedance.android.live.core.widget.LiveEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.men2.men7", "com_bytedance_android_livesdk_mention_MentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1603670rj0, androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        String string;
        if (i != 16908320 && i != 16908321) {
            string = "";
        } else {
            int length = getText().length();
            int i2 = 0;
            if (isFocused()) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                length = Math.max(0, Math.max(selectionStart, selectionEnd));
                i2 = iMax;
            }
            string = getText().subSequence(i2, length).toString();
        }
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
        if (i == 16908320 || i == 16908321) {
            setClip(string);
        }
        return zOnTextContextMenuItem;
    }

    public void setTextExtraList(List<TextExtraStruct> list) {
        Editable text;
        this.g = false;
        List<C1611740rw1> list2 = this.i;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        if (list != null && !list.isEmpty() && (text = getText()) != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() >= 0) {
                    text.setSpan(new MentionSpan(new C1584090rDQ(textExtraStruct.getColor(), text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getWebcastUid(), textExtraStruct.getUser(), false)), textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                    ((ArrayList) this.i).add(new C1611740rw1(textExtraStruct.getStart(), textExtraStruct.getEnd()));
                }
            }
        }
    }

    public final C1611740rw1 LIZIZ(int i, int i2) {
        List<C1611740rw1> list = this.i;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1611740rw1 c1611740rw1 = (C1611740rw1) it.next();
            if (c1611740rw1.LIZ <= i && c1611740rw1.LIZIZ >= i2) {
                return c1611740rw1;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0QW6] */
    @Override // X.C1603670rj0, android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.men2.men7", "sete", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.e == null) {
            this.e = new Runnable(this) { // from class: X.0QW6
                public CallbackRunnable _d_p;
                public final WeakReference<MentionEditText> a;

                @Override // java.lang.Runnable
                public final void run() {
                    MentionEditText mentionEditText = this.a.get();
                    if (mentionEditText != null) {
                        mentionEditText.setSelection(mentionEditText.getText().length());
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                }
            };
        }
        if (getText().length() > 0) {
            TimonTransmit.android_view_View_post(this, this.e);
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        C1611740rw1 c1611740rw1 = this.h;
        if (c1611740rw1 != null) {
            int i3 = c1611740rw1.LIZ;
            if (i3 != i || c1611740rw1.LIZIZ != i2) {
                if (i3 == i2 && c1611740rw1.LIZIZ == i) {
                    return;
                }
            } else {
                return;
            }
        }
        C1611740rw1 c1611740rw1LIZIZ = LIZIZ(i, i2);
        if (c1611740rw1LIZIZ != null && c1611740rw1LIZIZ.LIZIZ == i2) {
            this.g = false;
        }
        List<C1611740rw1> list = this.i;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1611740rw1 c1611740rw12 = (C1611740rw1) it.next();
                int i4 = c1611740rw12.LIZ;
                if ((i > i4 && i < c1611740rw12.LIZIZ) || (i2 > i4 && i2 < c1611740rw12.LIZIZ)) {
                    try {
                        if (i == i2) {
                            int i5 = c1611740rw12.LIZ;
                            int i6 = c1611740rw12.LIZIZ;
                            if ((i - i5) - (i6 - i) >= 0) {
                                i5 = i6;
                            }
                            setSelection(i5);
                            return;
                        }
                        int i7 = c1611740rw12.LIZIZ;
                        if (i2 < i7) {
                            setSelection(i, i7);
                        }
                        int i8 = c1611740rw12.LIZ;
                        if (i > i8) {
                            setSelection(i8, i2);
                            return;
                        }
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.men2.men7", "osel3cha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
            }
        }
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.g = false;
        List<C1611740rw1> list = this.i;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            for (MentionSpan mentionSpan : getMentionText()) {
                int spanStart = text.getSpanStart(mentionSpan);
                int spanEnd = text.getSpanEnd(mentionSpan);
                C1611740rw1 c1611740rw1 = new C1611740rw1(spanStart, spanEnd);
                if (!TextUtils.equals(text.subSequence(spanStart, spanEnd).toString(), mentionSpan.c)) {
                    text.removeSpan(mentionSpan);
                } else {
                    ((ArrayList) this.i).add(c1611740rw1);
                }
            }
        }
    }
}
