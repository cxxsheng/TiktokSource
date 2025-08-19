package com.ss.android.ugc.aweme.sticker.interact.animator.mention;

import X.C0QW8;
import X.C0XNL;
import X.C1611760rw3;
import X.C1611820rw9;
import X.InterfaceC1611780rw5;
import Y.AComparatorS812S0100000_32;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class MentionEditText extends TextStickerEditText implements IAVMentionEditText {
    public C0QW8 A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public C1611760rw3 F;
    public List<C1611760rw3> G;
    public InterfaceC1611780rw5 H;
    public final List<TextWatcher> I;

    /* renamed from: J, reason: collision with root package name */
    public final Set<String> f12780J;
    public View.OnKeyListener K;

    public void LJIIJ(MentionSpan mentionSpan, C1611760rw3 c1611760rw3) {
    }

    public int getMentionTextTypeface() {
        return this.D;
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

    public final void LJIIIIZZ() {
        Iterator it = ((ArrayList) this.I).iterator();
        while (it.hasNext()) {
            super.addTextChangedListener((TextWatcher) it.next());
        }
    }

    public final void LJIIJJI() {
        Iterator it = ((ArrayList) this.I).iterator();
        while (it.hasNext()) {
            super.removeTextChangedListener((TextWatcher) it.next());
        }
    }

    public MentionSpan[] getMentionText() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class);
            Arrays.sort(mentionSpanArr, new AComparatorS812S0100000_32(text, 16));
            return mentionSpanArr;
        }
        return null;
    }

    public ArrayList<TextExtraStruct> getTextExtraStructList() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            for (MentionSpan mentionSpan : getMentionText()) {
                if (mentionSpan.c == 0) {
                    mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                    mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                    arrayList.add(mentionSpan.d);
                }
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

    public static class MentionSpan extends UnderlineSpan {
        public static final Parcelable.Creator<MentionSpan> CREATOR = new Parcelable.Creator<MentionSpan>() { // from class: X.0rwA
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

        @Override // android.text.style.UnderlineSpan, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.text.style.UnderlineSpan, android.text.ParcelableSpan
        public final int getSpanTypeId() {
            return 0;
        }

        @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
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

        public MentionSpan(C1611820rw9 c1611820rw9) {
            this.e = "";
            this.g = "";
            this.a = c1611820rw9.LIZJ;
            this.b = c1611820rw9.LIZIZ;
            this.c = c1611820rw9.LIZLLL;
            this.g = c1611820rw9.LJFF;
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            this.d = textExtraStruct;
            textExtraStruct.setUserId(c1611820rw9.LIZJ);
            textExtraStruct.setType(c1611820rw9.LIZLLL);
            textExtraStruct.setAtUserType(c1611820rw9.LJ);
            textExtraStruct.setSecUid(c1611820rw9.LIZJ);
            textExtraStruct.setUserUserFollowStatus(c1611820rw9.LJI);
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

        @Override // android.text.style.UnderlineSpan, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeInt(this.c);
            parcel.writeParcelable(this.d, i);
            parcel.writeString(this.g);
        }

        public MentionSpan(String str, String str2, int i, String str3, String str4) {
            this.e = "";
            this.g = "";
            this.a = str2;
            this.b = str;
            this.c = i;
            this.g = str4;
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            this.d = textExtraStruct;
            textExtraStruct.setUserId(str2);
            textExtraStruct.setType(i);
            textExtraStruct.setAtUserType(str3);
            textExtraStruct.setSecUid(str4);
        }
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

    public static class MentionSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<MentionSavedState> CREATOR = new Parcelable.Creator<MentionSavedState>() { // from class: X.0s6L
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState[] newArray(int i) {
                return new MentionEditText.MentionSavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState createFromParcel(Parcel parcel) {
                try {
                    return new MentionEditText.MentionSavedState(parcel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.MentionEditText$MentionSavedState$1", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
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
        this.B = i;
    }

    public void setMentionTextTypeface(int i) {
        this.D = i;
    }

    public void setOnMentionInputListener(InterfaceC1611780rw5 interfaceC1611780rw5) {
        this.H = interfaceC1611780rw5;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public void setStarAtlasMentionTextColor(int i) {
        this.C = i;
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        this.K = onKeyListener;
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        super.addTextChangedListener(textWatcher);
        List<TextWatcher> list = this.I;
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
        return new InputConnectionWrapper(inputConnectionOnCreateInputConnection, this) { // from class: X.0rw2
            public final MentionEditText LIZ;

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean sendKeyEvent(KeyEvent keyEvent) {
                int i;
                MentionEditText mentionEditText = this.LIZIZ;
                View.OnKeyListener onKeyListener = mentionEditText.K;
                if (onKeyListener != null) {
                    return onKeyListener.onKey(mentionEditText, keyEvent.getKeyCode(), keyEvent);
                }
                if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67) {
                    int selectionStart = this.LIZ.getSelectionStart();
                    C1611760rw3 c1611760rw3LJIIIZ = this.LIZIZ.LJIIIZ(selectionStart, this.LIZ.getSelectionEnd());
                    if (c1611760rw3LJIIIZ == null) {
                        this.LIZIZ.E = false;
                        return super.sendKeyEvent(keyEvent);
                    }
                    MentionEditText mentionEditText2 = this.LIZIZ;
                    if (!mentionEditText2.E && selectionStart != (i = c1611760rw3LJIIIZ.LIZ)) {
                        mentionEditText2.E = true;
                        mentionEditText2.F = c1611760rw3LJIIIZ;
                        if (Build.VERSION.SDK_INT >= 25) {
                            setSelection(i, c1611760rw3LJIIIZ.LIZIZ);
                            return true;
                        }
                        setSelection(c1611760rw3LJIIIZ.LIZIZ, i);
                        return true;
                    }
                    mentionEditText2.E = false;
                    return super.sendKeyEvent(keyEvent);
                }
                return super.sendKeyEvent(keyEvent);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                try {
                    return super.commitText(charSequence, i);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.men11", "com11te", "java/lang/NullPointerException", ProfileManager.VERSION);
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
                            C1611760rw3 c1611760rw3LJIIIZ = this.LIZIZ.LJIIIZ(i5, i6);
                            if (c1611760rw3LJIIIZ != null && (mentionSpanArr = (MentionEditText.MentionSpan[]) text.getSpans(c1611760rw3LJIIIZ.LIZ, c1611760rw3LJIIIZ.LIZIZ, MentionEditText.MentionSpan.class)) != null && mentionSpanArr.length > 0) {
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
        List<TextWatcher> list = this.I;
        if (list != null && textWatcher != null) {
            ((ArrayList) list).remove(textWatcher);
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

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, X.C764090TrQ, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.men7", "com_ss_android_ugc_aweme_sticker_interact_animator_mention_MentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908320 || i == 16908321) {
            int length = getText().length();
            int i2 = 0;
            if (isFocused()) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                length = Math.max(0, Math.max(selectionStart, selectionEnd));
                i2 = iMax;
            }
            getText().subSequence(i2, length).toString();
        }
        return super.onTextContextMenuItem(i);
    }

    public void setTextExtraList(List<TextExtraStruct> list) {
        Editable text;
        int i;
        this.E = false;
        List<C1611760rw3> list2 = this.G;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        if (list != null && !list.isEmpty() && (text = getText()) != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct.isStarAtlasTag()) {
                    i = this.C;
                } else {
                    i = this.B;
                }
                if (textExtraStruct.getType() == 0 && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() >= 0) {
                    MentionSpan mentionSpan = new MentionSpan(new C1611820rw9(i, textExtraStruct.getType(), textExtraStruct.getUserFollowStatus(), text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid()));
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
                    ((ArrayList) this.G).add(new C1611760rw3(textExtraStruct.getStart(), textExtraStruct.getEnd()));
                }
            }
        }
    }

    public final C1611760rw3 LJIIIZ(int i, int i2) {
        List<C1611760rw3> list = this.G;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1611760rw3 c1611760rw3 = (C1611760rw3) it.next();
            if (c1611760rw3.LIZ <= i && c1611760rw3.LIZIZ >= i2) {
                return c1611760rw3;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0QW8] */
    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.men7", "sete", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.A == null) {
            this.A = new Runnable(this) { // from class: X.0QW8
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
            TimonTransmit.android_view_View_post(this, this.A);
        }
    }

    public MentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = new ArrayList();
        this.f12780J = new HashSet();
        this.G = new ArrayList(5);
        this.B = -65536;
        addTextChangedListener(new TextWatcher() { // from class: X.0rw4
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                InterfaceC1611780rw5 interfaceC1611780rw5;
                if (i3 == 1 && !TextUtils.isEmpty(charSequence) && '@' == charSequence.toString().charAt(i) && (interfaceC1611780rw5 = this.a.H) != null) {
                    interfaceC1611780rw5.LIZ();
                }
            }
        });
        Context context2 = getContext();
        if (context2 != null && context2.getResources().getConfiguration().getLayoutDirection() == 1) {
            setTextAlignment(5);
            setGravity(getGravity() | 8388611);
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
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
        C1611760rw3 c1611760rw3 = this.F;
        if (c1611760rw3 != null) {
            int i3 = c1611760rw3.LIZ;
            if (i3 != i || c1611760rw3.LIZIZ != i2) {
                if (i3 == i2 && c1611760rw3.LIZIZ == i) {
                    return;
                }
            } else {
                return;
            }
        }
        C1611760rw3 c1611760rw3LJIIIZ = LJIIIZ(i, i2);
        if (c1611760rw3LJIIIZ != null && c1611760rw3LJIIIZ.LIZIZ == i2) {
            this.E = false;
        }
        List<C1611760rw3> list = this.G;
        if (list != null) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                C1611760rw3 c1611760rw32 = (C1611760rw3) it2.next();
                int i4 = c1611760rw32.LIZ;
                if ((i > i4 && i < c1611760rw32.LIZIZ) || (i2 > i4 && i2 < c1611760rw32.LIZIZ)) {
                    try {
                        if (i == i2) {
                            int i5 = c1611760rw32.LIZ;
                            int i6 = c1611760rw32.LIZIZ;
                            if ((i - i5) - (i6 - i) >= 0) {
                                i5 = i6;
                            }
                            setSelection(i5);
                            return;
                        }
                        int i7 = c1611760rw32.LIZIZ;
                        if (i2 < i7) {
                            setSelection(i, i7);
                        }
                        int i8 = c1611760rw32.LIZ;
                        if (i > i8) {
                            setSelection(i8, i2);
                            return;
                        }
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.men7", "osel3cha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.E = false;
        List<C1611760rw3> list = this.G;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            for (MentionSpan mentionSpan : getMentionText()) {
                int spanStart = text.getSpanStart(mentionSpan);
                int spanEnd = text.getSpanEnd(mentionSpan);
                C1611760rw3 c1611760rw3 = new C1611760rw3(spanStart, spanEnd);
                if (!TextUtils.equals(text.subSequence(spanStart, spanEnd).toString(), mentionSpan.b)) {
                    text.removeSpan(mentionSpan);
                } else {
                    if (mentionSpan.c == 0) {
                        ((ArrayList) this.G).add(c1611760rw3);
                    }
                    LJIIJ(mentionSpan, c1611760rw3);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVMentionEditText
    public final boolean addMentionText(int i, String str, String str2, String str3, boolean z) {
        int selectionStart;
        String str4;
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
            MentionSpan mentionSpan = new MentionSpan(spannableString.toString(), str2, i, "", str3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, mentionSpan, 0, spannableString.length(), 33);
            if (this.D != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(this.D), 0, spannableString.length(), 33);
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
                    int i2 = selectionStart - 1;
                    if (TextUtils.equals(text.subSequence(i2, selectionStart), str4)) {
                        text.delete(i2, selectionStart);
                        length2--;
                        selectionStart = i2;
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
