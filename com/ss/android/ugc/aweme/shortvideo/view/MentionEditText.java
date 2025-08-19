package com.ss.android.ugc.aweme.shortvideo.view;

import X.C0QW7;
import X.C0WZI;
import X.C0XNL;
import X.C763430TqM;
import X.C763480TqR;
import X.InterfaceC763500TqT;
import Y.AComparatorS801S0100000_18;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public class MentionEditText extends TouchWatcherDmtEditText implements IAVMentionEditText {
    public C0QW7 l;

    /* renamed from: m, reason: collision with root package name */
    public int f12634m;
    public int n;
    public int o;
    public boolean p;
    public C763430TqM q;
    public List<C763430TqM> r;
    public final List<TextWatcher> s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, Object> f12635t;
    public View.OnKeyListener u;

    public void LJII(MentionSpan mentionSpan, C763430TqM c763430TqM) {
    }

    public void setOnMentionInputListener(InterfaceC763500TqT interfaceC763500TqT) {
    }

    public int getMentionTextTypeface() {
        return this.o;
    }

    public List<TextExtraStruct> getCompatTextExtraStructList() {
        return getTextExtraStructList();
    }

    public Set<String> getExternalHashTagList() {
        return this.f12635t.keySet();
    }

    public int getMentionTextCount() {
        MentionSpan[] mentionText = getMentionText();
        if (mentionText == null) {
            return 0;
        }
        return mentionText.length;
    }

    public final void LIZLLL() {
        Iterator<TextWatcher> it = this.s.iterator();
        while (it.hasNext()) {
            super.addTextChangedListener(it.next());
        }
    }

    public final void LJIIIIZZ() {
        Iterator<TextWatcher> it = this.s.iterator();
        while (it.hasNext()) {
            super.removeTextChangedListener(it.next());
        }
    }

    public final void LJFF() {
        this.r = new ArrayList(5);
        this.f12634m = -65536;
        addTextChangedListener(new TextWatcher() { // from class: X.0TKZ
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
        Context context = getContext();
        if (context != null && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            setTextAlignment(5);
            setGravity(getGravity() | 8388611);
        }
    }

    public MentionSpan[] getMentionText() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class);
            Arrays.sort(mentionSpanArr, new AComparatorS801S0100000_18(text, 0));
            return mentionSpanArr;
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

    public static class MentionSpan extends ForegroundColorSpan {
        public static final Parcelable.Creator<MentionSpan> CREATOR = new Parcelable.Creator<MentionSpan>() { // from class: X.0TqS
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSpan[] newArray(int i) {
                return new MentionEditText.MentionSpan[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSpan createFromParcel(Parcel parcel) {
                return new MentionEditText.MentionSpan(parcel);
            }
        };
        public final String a;
        public final String b;
        public final int c;
        public final TextExtraStruct d;
        public String e;
        public int f;
        public final String g;

        @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final int hashCode() {
            int iHashCode;
            int iHashCode2;
            int iHashCode3;
            int iHashCode4;
            String str = this.a;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i = iHashCode * 31;
            String str2 = this.b;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (((i + iHashCode2) * 31) + this.c) * 31;
            TextExtraStruct textExtraStruct = this.d;
            if (textExtraStruct != null) {
                iHashCode3 = textExtraStruct.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 31;
            String str3 = this.e;
            if (str3 != null) {
                iHashCode4 = str3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (((i3 + iHashCode4) * 31) + this.f) * 31;
            String str4 = this.g;
            if (str4 != null) {
                iHashCode5 = str4.hashCode();
            }
            return i4 + iHashCode5;
        }

        public MentionSpan(Parcel parcel) {
            super(parcel);
            this.e = "";
            this.g = "";
            this.a = parcel.readString();
            this.b = parcel.readString();
            this.c = parcel.readInt();
            this.d = (TextExtraStruct) parcel.readParcelable(TextExtraStruct.class.getClassLoader());
            this.g = parcel.readString();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            MentionSpan mentionSpan = (MentionSpan) obj;
            if (this.c != mentionSpan.c || this.f != mentionSpan.f) {
                return false;
            }
            String str = this.a;
            if (str != null) {
                if (!str.equals(mentionSpan.a)) {
                    return false;
                }
            } else if (mentionSpan.a != null) {
                return false;
            }
            String str2 = this.b;
            if (str2 != null) {
                if (!str2.equals(mentionSpan.b)) {
                    return false;
                }
            } else if (mentionSpan.b != null) {
                return false;
            }
            TextExtraStruct textExtraStruct = this.d;
            if (textExtraStruct != null) {
                if (!textExtraStruct.equals(mentionSpan.d)) {
                    return false;
                }
            } else if (mentionSpan.d != null) {
                return false;
            }
            String str3 = this.e;
            if (str3 != null) {
                if (!str3.equals(mentionSpan.e)) {
                    return false;
                }
            } else if (mentionSpan.e != null) {
                return false;
            }
            String str4 = this.g;
            String str5 = mentionSpan.g;
            if (str4 != null) {
                return str4.equals(str5);
            }
            if (str5 == null) {
                return true;
            }
            return false;
        }

        public MentionSpan(C763480TqR c763480TqR) {
            super(c763480TqR.LIZ);
            this.e = "";
            this.f = 0;
            this.g = "";
            this.a = c763480TqR.LIZJ;
            this.b = c763480TqR.LIZIZ;
            this.c = c763480TqR.LIZLLL;
            this.g = c763480TqR.LJFF;
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            this.d = textExtraStruct;
            textExtraStruct.setUserId(c763480TqR.LIZJ);
            textExtraStruct.setType(c763480TqR.LIZLLL);
            textExtraStruct.setAtUserType(c763480TqR.LJ);
            textExtraStruct.setSecUid(c763480TqR.LIZJ);
            textExtraStruct.setUserUserFollowStatus(c763480TqR.LJI);
        }

        @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeInt(this.c);
            parcel.writeParcelable(this.d, i);
            parcel.writeString(this.g);
        }

        public MentionSpan(int i, String str, String str2, int i2, String str3, String str4) {
            super(i);
            this.e = "";
            this.g = "";
            this.a = str2;
            this.b = str;
            this.c = i2;
            this.g = str4;
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            this.d = textExtraStruct;
            textExtraStruct.setUserId(str2);
            textExtraStruct.setType(i2);
            textExtraStruct.setAtUserType(str3);
            textExtraStruct.setSecUid(str4);
        }
    }

    public final void LJIIIZ() {
        Editable text = getText();
        String string = text.toString();
        int length = string.length();
        int spanStart = 0;
        while (spanStart < length && string.charAt(spanStart) <= ' ') {
            spanStart++;
        }
        MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, spanStart, MentionSpan.class);
        if (mentionSpanArr != null && mentionSpanArr.length > 0) {
            spanStart = text.getSpanStart(mentionSpanArr[0]) - 1;
        }
        int iMax = Math.max(spanStart, 0);
        int i = length;
        while (i > iMax) {
            int i2 = i - 1;
            if (string.charAt(i2) > ' ') {
                break;
            } else {
                i = i2;
            }
        }
        if (iMax < i) {
            int i3 = i + 1;
            if (i3 < length) {
                text.delete(i3, length);
            }
            text.delete(0, iMax);
            return;
        }
        setText("");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public ArrayList<TextExtraStruct> getStarAtlasExtraList() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            for (MentionSpan mentionSpan : getMentionText()) {
                if (mentionSpan.d.isStarAtlasTag()) {
                    mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                    mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                    arrayList.add(mentionSpan.d);
                }
            }
            return arrayList;
        }
        return null;
    }

    public ArrayList<TextExtraStruct> getTextExtraStructList() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            for (MentionSpan mentionSpan : getMentionText()) {
                int i = mentionSpan.c;
                if (i == 0 || i == 12) {
                    mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                    mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                    arrayList.add(mentionSpan.d);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public final void removeStarAtlas() {
        if (getStarAtlasExtraList() != null && getText() != null) {
            Iterator<TextExtraStruct> it = getStarAtlasExtraList().iterator();
            while (it.hasNext()) {
                TextExtraStruct next = it.next();
                if (next.isStarAtlasTag()) {
                    if (getText().charAt(next.getEnd()) == ' ') {
                        setText(getText().replace(next.getStart(), next.getEnd() + 1, ""));
                    } else {
                        setText(getText().replace(next.getStart(), next.getEnd(), ""));
                    }
                }
            }
        }
    }

    /* loaded from: classes27.dex */
    public static class MentionSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<MentionSavedState> CREATOR = new Parcelable.Creator<MentionSavedState>() { // from class: X.0s6M
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState[] newArray(int i) {
                return new MentionEditText.MentionSavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState createFromParcel(Parcel parcel) {
                try {
                    return new MentionEditText.MentionSavedState(parcel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.MentionEditText$MentionSavedState$1", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public void setHint(String str) {
        super.setHint((CharSequence) str);
    }

    public void setMentionTextColor(int i) {
        this.f12634m = i;
    }

    public void setMentionTextTypeface(int i) {
        this.o = i;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public void setStarAtlasMentionTextColor(int i) {
        this.n = i;
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        this.u = onKeyListener;
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        super.addTextChangedListener(textWatcher);
        List<TextWatcher> list = this.s;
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
        return new InputConnectionWrapper(inputConnectionOnCreateInputConnection, this) { // from class: X.0TqW
            public final MentionEditText LIZ;

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean sendKeyEvent(KeyEvent keyEvent) {
                int i;
                MentionEditText mentionEditText = this.LIZIZ;
                View.OnKeyListener onKeyListener = mentionEditText.u;
                if (onKeyListener != null) {
                    return onKeyListener.onKey(mentionEditText, keyEvent.getKeyCode(), keyEvent);
                }
                if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67) {
                    int selectionStart = this.LIZ.getSelectionStart();
                    C763430TqM c763430TqMLJ = this.LIZIZ.LJ(selectionStart, this.LIZ.getSelectionEnd());
                    if (c763430TqMLJ == null) {
                        this.LIZIZ.p = false;
                        return super.sendKeyEvent(keyEvent);
                    }
                    MentionEditText mentionEditText2 = this.LIZIZ;
                    if (!mentionEditText2.p && selectionStart != (i = c763430TqMLJ.LIZ)) {
                        mentionEditText2.p = true;
                        mentionEditText2.q = c763430TqMLJ;
                        if (Build.VERSION.SDK_INT >= 25) {
                            setSelection(i, c763430TqMLJ.LIZIZ);
                            return true;
                        }
                        setSelection(c763430TqMLJ.LIZIZ, i);
                        return true;
                    }
                    mentionEditText2.p = false;
                    return super.sendKeyEvent(keyEvent);
                }
                return super.sendKeyEvent(keyEvent);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                try {
                    return super.commitText(charSequence, i);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.men11", "com11te", "java/lang/NullPointerException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return true;
                }
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i, int i2) {
                MentionEditText.MentionSpan[] mentionSpanArr;
                int i3 = i;
                int i4 = i2;
                if (i3 == 1) {
                    if (i4 == 0) {
                        Editable text = this.LIZIZ.getText();
                        if (text != null && text.length() > 0) {
                            MentionEditText mentionEditText = this.LIZIZ;
                            mentionEditText.getClass();
                            int length = text.length();
                            int iMax = Math.max(mentionEditText.getSelectionStart() - i3, 0);
                            int iMin = Math.min(mentionEditText.getSelectionEnd(), length);
                            int i5 = iMax;
                            int i6 = iMin;
                            boolean z = false;
                            boolean z2 = false;
                            for (CharacterStyle characterStyle : (CharacterStyle[]) text.getSpans(0, length, CharacterStyle.class)) {
                                if (!(characterStyle instanceof MentionEditText.MentionSpan) || ((MentionEditText.MentionSpan) characterStyle).c != 1) {
                                    int spanStart = text.getSpanStart(characterStyle);
                                    int spanEnd = text.getSpanEnd(characterStyle);
                                    if (!z && spanStart <= iMax && spanEnd > iMax) {
                                        z = true;
                                        i5 = spanStart;
                                    }
                                    if (!z2 && spanStart < iMin && spanEnd >= iMin) {
                                        z2 = true;
                                        i6 = spanEnd;
                                    }
                                    if (z && z2) {
                                        break;
                                    }
                                }
                            }
                            if (i5 > i6) {
                                int i7 = i6;
                                i6 = i5;
                                i5 = i7;
                            }
                            C763430TqM c763430TqMLJ = this.LIZIZ.LJ(i5, i6);
                            if (c763430TqMLJ != null && (mentionSpanArr = (MentionEditText.MentionSpan[]) text.getSpans(c763430TqMLJ.LIZ, c763430TqMLJ.LIZIZ, MentionEditText.MentionSpan.class)) != null && mentionSpanArr.length > 0) {
                                if (sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67))) {
                                    return true;
                                }
                                return false;
                            }
                            text.delete(i5, i6);
                        }
                        return false;
                    }
                } else if (i3 < 0) {
                    int i8 = -i4;
                    i4 = -i3;
                    i3 = i8;
                }
                return super.deleteSurroundingText(i3, i4);
            }

            {
                this.LIZ = this;
            }
        };
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        super.removeTextChangedListener(textWatcher);
        List<TextWatcher> list = this.s;
        if (list != null && textWatcher != null) {
            list.remove(textWatcher);
        }
    }

    public void setTextWithoutAutoSelectLast(String str) {
        try {
            super.setText(str, TextView.BufferType.EDITABLE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.men7", "setTextWithoutAutoSelectLast", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public MentionEditText(Context context) {
        super(context);
        this.s = new ArrayList();
        this.f12635t = new HashMap();
        LJFF();
    }

    private void setClip(String text) {
        Object systemService;
        Context context = getContext();
        TokenCert tokenCertLIZ = C0WZI.LIZ("bpea-clipboard_tools_mention_edit_text");
        Intrinsics.checkNotNullParameter(text, "text");
        ClipboardManager clipboardManager = null;
        if (context != null) {
            systemService = context.getSystemService("clipboard");
        } else {
            systemService = null;
        }
        if (systemService instanceof ClipboardManager) {
            clipboardManager = (ClipboardManager) systemService;
        }
        TMClipboardSuiteAbWrapper.setText(clipboardManager, tokenCertLIZ, text);
    }

    public final boolean LJI(String str) {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            for (MentionSpan mentionSpan : getMentionText()) {
                if (TextUtils.equals(mentionSpan.a, str) && mentionSpan.c == 0) {
                    return true;
                }
            }
        }
        return false;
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

    @Override // com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.men7", "com_ss_android_ugc_aweme_shortvideo_view_MentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        int iMax;
        String string;
        if (i != 16908320 && i != 16908321) {
            string = "";
        } else {
            int length = getText().length();
            if (isFocused()) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                length = Math.max(0, Math.max(selectionStart, selectionEnd));
            } else {
                iMax = 0;
            }
            string = getText().subSequence(iMax, length).toString();
        }
        try {
            boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
            if (i == 16908320 || i == 16908321) {
                setClip(string);
            }
            return zOnTextContextMenuItem;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.men7", "otecon5men1it", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public void setTextExtraList(List<TextExtraStruct> list) {
        Editable text;
        int i;
        this.p = false;
        List<C763430TqM> list2 = this.r;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        if (list != null && !list.isEmpty() && (text = getText()) != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct.isStarAtlasTag()) {
                    i = this.n;
                } else {
                    i = this.f12634m;
                }
                if (textExtraStruct.getType() == 0 && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() >= 0) {
                    MentionSpan mentionSpan = new MentionSpan(new C763480TqR(i, textExtraStruct.getType(), textExtraStruct.getUserFollowStatus(), text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid()));
                    mentionSpan.d.setStarAtlasTag(textExtraStruct.isStarAtlasTag());
                    if (!TextUtils.isEmpty(textExtraStruct.getAwemeId())) {
                        String awemeId = textExtraStruct.getAwemeId();
                        mentionSpan.e = awemeId;
                        mentionSpan.d.setAwemeId(awemeId);
                    }
                    int subtype = textExtraStruct.getSubtype();
                    mentionSpan.f = subtype;
                    mentionSpan.d.setSubType(subtype);
                    text.setSpan(mentionSpan, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                    ((ArrayList) this.r).add(new C763430TqM(textExtraStruct.getStart(), textExtraStruct.getEnd()));
                }
            }
        }
    }

    public final void LIZJ(Object obj, String str) {
        this.f12635t.put(str, obj);
    }

    public MentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = new ArrayList();
        this.f12635t = new HashMap();
        LJFF();
    }

    public final C763430TqM LJ(int i, int i2) {
        List<C763430TqM> list = this.r;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C763430TqM c763430TqM = (C763430TqM) it.next();
            if (c763430TqM.LIZ <= i && c763430TqM.LIZIZ >= i2) {
                return c763430TqM;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0QW7] */
    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.men7", "sete", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.l == null) {
            this.l = new Runnable(this) { // from class: X.0QW7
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
            TimonTransmit.android_view_View_post(this, this.l);
        }
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        int length;
        int length2;
        super.onSelectionChanged(i, i2);
        if (getStarAtlasExtraList() != null && !TextUtils.isEmpty(getText())) {
            Iterator<TextExtraStruct> it = getStarAtlasExtraList().iterator();
            while (it.hasNext()) {
                TextExtraStruct next = it.next();
                if (i < next.getEnd() + 1) {
                    length = next.getEnd() + 1;
                } else {
                    length = i;
                }
                if (i2 < next.getEnd() + 1) {
                    length2 = next.getEnd() + 1;
                } else {
                    length2 = i2;
                }
                if (length > getText().length()) {
                    length = getText().length();
                }
                if (length2 > getText().length()) {
                    length2 = getText().length();
                }
                setSelection(length, length2);
            }
        }
        C763430TqM c763430TqM = this.q;
        if (c763430TqM != null) {
            int i3 = c763430TqM.LIZ;
            if (i3 != i || c763430TqM.LIZIZ != i2) {
                if (i3 == i2 && c763430TqM.LIZIZ == i) {
                    return;
                }
            } else {
                return;
            }
        }
        C763430TqM c763430TqMLJ = LJ(i, i2);
        if (c763430TqMLJ != null && c763430TqMLJ.LIZIZ == i2) {
            this.p = false;
        }
        List<C763430TqM> list = this.r;
        if (list != null) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                C763430TqM c763430TqM2 = (C763430TqM) it2.next();
                int i4 = c763430TqM2.LIZ;
                if ((i > i4 && i < c763430TqM2.LIZIZ) || (i2 > i4 && i2 < c763430TqM2.LIZIZ)) {
                    try {
                        if (i == i2) {
                            int i5 = c763430TqM2.LIZ;
                            int i6 = c763430TqM2.LIZIZ;
                            if ((i - i5) - (i6 - i) >= 0) {
                                i5 = i6;
                            }
                            setSelection(i5);
                            return;
                        }
                        int i7 = c763430TqM2.LIZIZ;
                        if (i2 < i7) {
                            setSelection(i, i7);
                        }
                        int i8 = c763430TqM2.LIZ;
                        if (i > i8) {
                            setSelection(i8, i2);
                            return;
                        }
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.men7", "osel3cha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
            }
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.p = false;
        List<C763430TqM> list = this.r;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            for (MentionSpan mentionSpan : getMentionText()) {
                int spanStart = text.getSpanStart(mentionSpan);
                int spanEnd = text.getSpanEnd(mentionSpan);
                C763430TqM c763430TqM = new C763430TqM(spanStart, spanEnd);
                if (!TextUtils.equals(text.subSequence(spanStart, spanEnd).toString(), mentionSpan.b)) {
                    text.removeSpan(mentionSpan);
                } else {
                    int i4 = mentionSpan.c;
                    if (i4 == 0 || i4 == 1 || i4 == 12) {
                        ((ArrayList) this.r).add(c763430TqM);
                    }
                    LJII(mentionSpan, c763430TqM);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public final boolean addMentionText(int i, String str, String str2, String str3, boolean z) {
        int selectionStart;
        String str4;
        int i2;
        int length;
        if (z) {
            selectionStart = 0;
        } else {
            selectionStart = getSelectionStart();
        }
        Editable text = getText();
        if (text != null) {
            if (i == 0) {
                str4 = "@";
            } else if (i == 1) {
                str4 = "#";
            } else {
                str4 = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str4);
            sb.append(str);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            if (z) {
                i2 = this.n;
            } else {
                i2 = this.f12634m;
            }
            MentionSpan mentionSpan = new MentionSpan(i2, spannableString.toString(), str2, i, "", str3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, mentionSpan, 0, spannableString.length(), 33);
            if (this.o != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(this.o), 0, spannableString.length(), 33);
            }
            mentionSpan.d.setStarAtlasTag(z);
            MentionSpan[] mentionText = getMentionText();
            if (z || mentionText == null || !Arrays.asList(mentionText).contains(mentionSpan)) {
                if (TextUtils.isEmpty(text)) {
                    text.insert(0, spannableString);
                    text.append((CharSequence) " ");
                    return true;
                }
                int length2 = text.length();
                if (z) {
                    if (text.length() + spannableString.length() + 1 > 100) {
                        if (spannableString.length() + 1 > text.length()) {
                            length = text.length();
                        } else {
                            length = spannableString.length() + 1;
                        }
                        text.delete(0, length);
                    }
                    text.insert(selectionStart, " ");
                    text.insert(selectionStart, spannableString);
                    return true;
                }
                if (selectionStart > length2 || selectionStart < 0) {
                    return true;
                }
                if (selectionStart > 0) {
                    int i3 = selectionStart - 1;
                    if (TextUtils.equals(text.subSequence(i3, selectionStart), str4)) {
                        text.delete(i3, selectionStart);
                        length2--;
                        selectionStart = i3;
                    }
                }
                int iMin = Math.min(length2, Math.max(0, selectionStart));
                text.insert(iMin, spannableString);
                text.insert(Math.min(iMin + spannableString.length(), text.length()), " ");
                return true;
            }
        }
        return false;
    }
}
