package com.ss.android.ugc.aweme.views.mention;

import X.C0XNL;
import X.C1065410diq;
import X.C1071010drs;
import X.InterfaceC1065630djC;
import X.InterfaceC1065640djD;
import Y.AComparatorS805S0100000_24;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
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
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class MentionEditText extends DmtEditText {
    public static final /* synthetic */ int o = 0;
    public Runnable e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public C1065410diq k;
    public List<C1065410diq> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<TextWatcher> f13687m;
    public View.OnKeyListener n;

    public void setAppendingMention(boolean z) {
    }

    public void setDeletingMention(boolean z) {
    }

    public void setOnMentionInputListener(InterfaceC1065630djC interfaceC1065630djC) {
    }

    public void setOnMentionStateChangedListener(InterfaceC1065640djD interfaceC1065640djD) {
    }

    public void setRemovingMention(boolean z) {
    }

    public int getMentionTextColor() {
        return this.f;
    }

    public int getMentionTextTypeface() {
        return this.h;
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

    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.f13687m).iterator();
        while (it.hasNext()) {
            super.addTextChangedListener((TextWatcher) it.next());
        }
    }

    public final void LIZLLL() {
        Iterator it = ((ArrayList) this.f13687m).iterator();
        while (it.hasNext()) {
            super.removeTextChangedListener((TextWatcher) it.next());
        }
    }

    public MentionSpan[] getMentionText() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class);
            Arrays.sort(mentionSpanArr, new AComparatorS805S0100000_24(text, 1));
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
        public static final Parcelable.Creator<MentionSpan> CREATOR = new Parcelable.Creator<MentionSpan>() { // from class: X.0dru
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

        public MentionSpan(C1071010drs c1071010drs) {
            super(c1071010drs.LIZ);
            this.e = "";
            this.f = 0;
            this.g = "";
            this.a = c1071010drs.LIZJ;
            this.b = c1071010drs.LIZIZ;
            this.c = c1071010drs.LIZLLL;
            this.g = c1071010drs.LJFF;
            TextExtraStruct textExtraStruct = c1071010drs.LJII;
            if (textExtraStruct == null) {
                TextExtraStruct textExtraStruct2 = new TextExtraStruct();
                this.d = textExtraStruct2;
                textExtraStruct2.setUserId(c1071010drs.LIZJ);
                textExtraStruct2.setType(c1071010drs.LIZLLL);
                textExtraStruct2.setAtUserType(c1071010drs.LJ);
                textExtraStruct2.setSecUid(c1071010drs.LIZJ);
                textExtraStruct2.setUserUserFollowStatus(c1071010drs.LJI);
                return;
            }
            this.d = textExtraStruct;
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

        @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeInt(this.c);
            parcel.writeParcelable(this.d, i);
            parcel.writeString(this.g);
        }
    }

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
        int[] iArr = {0};
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            for (MentionSpan mentionSpan : getMentionText()) {
                if (mentionSpan.c == iArr[0]) {
                    mentionSpan.d.setStart(text.getSpanStart(mentionSpan));
                    mentionSpan.d.setEnd(text.getSpanEnd(mentionSpan));
                    arrayList.add(mentionSpan.d);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* loaded from: classes27.dex */
    public static class MentionSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<MentionSavedState> CREATOR = new Parcelable.Creator<MentionSavedState>() { // from class: X.0s6N
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState[] newArray(int i) {
                return new MentionEditText.MentionSavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState createFromParcel(Parcel parcel) {
                try {
                    return new MentionEditText.MentionSavedState(parcel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men2.MentionEditText$MentionSavedState$1", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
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

    public void setAction(Runnable runnable) {
        this.e = runnable;
    }

    public void setHandlingMentionHint(boolean z) {
        this.i = z;
    }

    public void setMentionTextColor(int i) {
        this.f = i;
    }

    public void setMentionTextTypeface(int i) {
        this.h = i;
    }

    public void setStarAtlasMentionTextColor(int i) {
        this.g = i;
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        this.n = onKeyListener;
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        super.addTextChangedListener(textWatcher);
        List<TextWatcher> list = this.f13687m;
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
        return new InputConnectionWrapper(inputConnectionOnCreateInputConnection, this) { // from class: X.0dj9
            public final MentionEditText LIZ;

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean sendKeyEvent(KeyEvent keyEvent) {
                int i;
                MentionEditText mentionEditText = this.LIZIZ;
                View.OnKeyListener onKeyListener = mentionEditText.n;
                if (onKeyListener != null) {
                    return onKeyListener.onKey(mentionEditText, keyEvent.getKeyCode(), keyEvent);
                }
                if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67) {
                    int selectionStart = this.LIZ.getSelectionStart();
                    C1065410diq c1065410diqLIZJ = this.LIZIZ.LIZJ(selectionStart, this.LIZ.getSelectionEnd());
                    if (c1065410diqLIZJ == null) {
                        this.LIZIZ.j = false;
                        return super.sendKeyEvent(keyEvent);
                    }
                    MentionEditText mentionEditText2 = this.LIZIZ;
                    if (!mentionEditText2.j && selectionStart != (i = c1065410diqLIZJ.LIZ)) {
                        mentionEditText2.j = true;
                        mentionEditText2.k = c1065410diqLIZJ;
                        if (Build.VERSION.SDK_INT >= 25) {
                            setSelection(i, c1065410diqLIZJ.LIZIZ);
                            return true;
                        }
                        setSelection(c1065410diqLIZJ.LIZIZ, i);
                        return true;
                    }
                    mentionEditText2.j = false;
                    boolean zSendKeyEvent = super.sendKeyEvent(keyEvent);
                    MentionEditText mentionEditText3 = this.LIZIZ;
                    int i2 = c1065410diqLIZJ.LIZ;
                    int i3 = c1065410diqLIZJ.LIZIZ;
                    MentionEditText.MentionSpan[] mentionText = mentionEditText3.getMentionText();
                    if (mentionText != null) {
                        for (int i4 = 0; i4 < mentionText.length && (mentionText[i4].d.getStart() != i2 || mentionText[i4].d.getEnd() != i3); i4++) {
                        }
                    }
                    this.LIZIZ.getClass();
                    return zSendKeyEvent;
                }
                return super.sendKeyEvent(keyEvent);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                try {
                    return super.commitText(charSequence, i);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men2.men11", "com11te", "java/lang/NullPointerException", ProfileManager.VERSION);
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
                            C1065410diq c1065410diqLIZJ = this.LIZIZ.LIZJ(i5, i6);
                            if (c1065410diqLIZJ != null && (mentionSpanArr = (MentionEditText.MentionSpan[]) text.getSpans(c1065410diqLIZJ.LIZ, c1065410diqLIZJ.LIZIZ, MentionEditText.MentionSpan.class)) != null && mentionSpanArr.length > 0) {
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
        List<TextWatcher> list = this.f13687m;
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

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men2.men7", "com_ss_android_ugc_aweme_views_mention_MentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTextExtraList(List<TextExtraStruct> list) {
        Editable text;
        int i;
        this.j = false;
        List<C1065410diq> list2 = this.l;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        if (list != null && !list.isEmpty() && (text = getText()) != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct.isStarAtlasTag()) {
                    i = this.g;
                } else {
                    i = this.f;
                }
                if (textExtraStruct.getType() == 0 || textExtraStruct.getType() == 9 || textExtraStruct.getType() == 10) {
                    if (textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                        MentionSpan mentionSpan = new MentionSpan(new C1071010drs(i, text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getType(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid(), textExtraStruct.getUserFollowStatus(), textExtraStruct));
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
                        ((ArrayList) this.l).add(new C1065410diq(textExtraStruct.getStart(), textExtraStruct.getEnd()));
                    }
                }
            }
        }
    }

    public final C1065410diq LIZJ(int i, int i2) {
        List<C1065410diq> list = this.l;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1065410diq c1065410diq = (C1065410diq) it.next();
            if (c1065410diq.LIZ <= i && c1065410diq.LIZIZ >= i2) {
                return c1065410diq;
            }
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men2.men7", "sete", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.e == null) {
            this.e = new Runnable(this) { // from class: X.0QW9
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
        if (getText().length() > 0 && !this.i) {
            TimonTransmit.android_view_View_post(this, this.e);
        }
    }

    public MentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13687m = new ArrayList();
        new HashSet();
        this.l = new ArrayList(5);
        this.f = -65536;
        addTextChangedListener(new TextWatcher() { // from class: X.0djB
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

    @Override // android.widget.TextView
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
        C1065410diq c1065410diq = this.k;
        if (c1065410diq != null) {
            int i3 = c1065410diq.LIZ;
            if (i3 != i || c1065410diq.LIZIZ != i2) {
                if (i3 == i2 && c1065410diq.LIZIZ == i) {
                    return;
                }
            } else {
                return;
            }
        }
        C1065410diq c1065410diqLIZJ = LIZJ(i, i2);
        if (c1065410diqLIZJ != null && c1065410diqLIZJ.LIZIZ == i2) {
            this.j = false;
        }
        List<C1065410diq> list = this.l;
        if (list != null) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                C1065410diq c1065410diq2 = (C1065410diq) it2.next();
                int i4 = c1065410diq2.LIZ;
                if ((i > i4 && i < c1065410diq2.LIZIZ) || (i2 > i4 && i2 < c1065410diq2.LIZIZ)) {
                    try {
                        if (i == i2) {
                            int i5 = c1065410diq2.LIZ;
                            int i6 = c1065410diq2.LIZIZ;
                            if ((i - i5) - (i6 - i) >= 0) {
                                i5 = i6;
                            }
                            setSelection(i5);
                            return;
                        }
                        int i7 = c1065410diq2.LIZIZ;
                        if (i2 < i7) {
                            setSelection(i, i7);
                        }
                        int i8 = c1065410diq2.LIZ;
                        if (i > i8) {
                            setSelection(i8, i2);
                            return;
                        }
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.men2.men7", "osel3cha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
            }
        }
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.j = false;
        List<C1065410diq> list = this.l;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            for (MentionSpan mentionSpan : getMentionText()) {
                int spanStart = text.getSpanStart(mentionSpan);
                int spanEnd = text.getSpanEnd(mentionSpan);
                C1065410diq c1065410diq = new C1065410diq(spanStart, spanEnd);
                if (!TextUtils.equals(text.subSequence(spanStart, spanEnd).toString(), mentionSpan.b)) {
                    text.removeSpan(mentionSpan);
                } else if (mentionSpan.c == 0) {
                    ((ArrayList) this.l).add(c1065410diq);
                }
            }
        }
    }
}
