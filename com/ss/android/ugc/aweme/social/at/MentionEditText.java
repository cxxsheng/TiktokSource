package com.ss.android.ugc.aweme.social.at;

import X.C0XNL;
import X.C1042130d7I;
import X.C1065410diq;
import X.C1071000drr;
import X.C2217808fl;
import X.InterfaceC1064270dh0;
import Y.AComparatorS791S0100000_4;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class MentionEditText extends DmtEditText {
    public Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public C1065410diq k;
    public InterfaceC1064270dh0 l;

    /* renamed from: m, reason: collision with root package name */
    public List<C1065410diq> f12702m;
    public List<TextWatcher> n;
    public View.OnKeyListener o;

    public final Runnable getAction() {
        return this.e;
    }

    public final boolean getEnableSetCursorEndAfterTextChange() {
        return this.i;
    }

    public final boolean getHandlingMentionHint() {
        return this.h;
    }

    public final C1065410diq getLastSelectedRange() {
        return this.k;
    }

    public final boolean getMIsSelected() {
        return this.j;
    }

    public final int getMStarAtlasMentionTextColor() {
        return this.g;
    }

    public final int getMentionTextColor() {
        return this.f;
    }

    public final InterfaceC1064270dh0 getOnMentionInputListener() {
        return this.l;
    }

    public final List<TextWatcher> getTextWatcherList() {
        return this.n;
    }

    public final List<TextExtraStruct> getCompatTextExtraStructList() {
        return getTextExtraStructList();
    }

    public ArrayList<TextExtraStruct> getTextExtraStructList() {
        return LJ(0);
    }

    public final MentionSpan[] getMentionText() {
        Editable text = getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class);
            Arrays.sort(mentionSpanArr, new AComparatorS791S0100000_4(new ALambdaS961S0100000_24(text, 71), 5));
            return mentionSpanArr;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        MentionSavedState mentionSavedState = new MentionSavedState(super.onSaveInstanceState());
        mentionSavedState.a = String.valueOf(getText());
        mentionSavedState.b = Math.max(getSelectionEnd(), 0);
        mentionSavedState.c = getCompatTextExtraStructList();
        return mentionSavedState;
    }

    public static final class MentionSpan extends ForegroundColorSpan {
        public static final Parcelable.Creator<MentionSpan> CREATOR = new Parcelable.Creator<MentionSpan>() { // from class: X.0drt
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSpan[] newArray(int i) {
                return new MentionEditText.MentionSpan[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSpan createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new MentionEditText.MentionSpan(source);
            }
        };
        public final String a;
        public String b;
        public final int c;
        public TextExtraStruct d;
        public String e;
        public int f;
        public String g;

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

        public final void setStruct(TextExtraStruct textExtraStruct) {
            this.d = textExtraStruct;
        }

        public final void setText(String str) {
            this.b = str;
        }

        public MentionSpan(int i) {
            super(i);
            this.e = "";
            this.g = "";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MentionSpan(C1071000drr param) {
            super(param.LIZ);
            Intrinsics.checkNotNullParameter(param, "param");
            this.e = "";
            this.a = param.LIZJ;
            this.b = param.LIZIZ;
            this.c = param.LIZLLL;
            String str = param.LJFF;
            this.g = str;
            TextExtraStruct textExtraStruct = this.d;
            if (textExtraStruct != null) {
                textExtraStruct.setSecUid(str);
            }
            TextExtraStruct textExtraStruct2 = param.LJII;
            if (textExtraStruct2 == null) {
                TextExtraStruct textExtraStruct3 = new TextExtraStruct();
                this.d = textExtraStruct3;
                textExtraStruct3.setUserId(param.LIZJ);
                TextExtraStruct textExtraStruct4 = this.d;
                if (textExtraStruct4 != null) {
                    textExtraStruct4.setType(param.LIZLLL);
                }
                TextExtraStruct textExtraStruct5 = this.d;
                if (textExtraStruct5 != null) {
                    textExtraStruct5.setAtUserType(param.LJ);
                }
                TextExtraStruct textExtraStruct6 = this.d;
                if (textExtraStruct6 != null) {
                    textExtraStruct6.setSecUid(param.LIZJ);
                }
                TextExtraStruct textExtraStruct7 = this.d;
                if (textExtraStruct7 != null) {
                    textExtraStruct7.setUserUserFollowStatus(param.LJI);
                    return;
                }
                return;
            }
            this.d = textExtraStruct2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(MentionSpan.class, obj.getClass())) {
                return false;
            }
            MentionSpan mentionSpan = (MentionSpan) obj;
            if (this.c != mentionSpan.c || this.f != mentionSpan.f) {
                return false;
            }
            String str = this.a;
            if (str != null) {
                if (!Intrinsics.areEqual(str, mentionSpan.a)) {
                    return false;
                }
            } else if (mentionSpan.a != null) {
                return false;
            }
            String str2 = this.b;
            if (str2 != null) {
                if (!Intrinsics.areEqual(str2, mentionSpan.b)) {
                    return false;
                }
            } else if (mentionSpan.b != null) {
                return false;
            }
            TextExtraStruct textExtraStruct = this.d;
            if (textExtraStruct != null) {
                if (!Intrinsics.areEqual(textExtraStruct, mentionSpan.d)) {
                    return false;
                }
            } else if (mentionSpan.d != null) {
                return false;
            }
            String str3 = this.e;
            if (str3 != null) {
                if (!Intrinsics.areEqual(str3, mentionSpan.e)) {
                    return false;
                }
            } else if (mentionSpan.e != null) {
                return false;
            }
            String str4 = this.g;
            String str5 = mentionSpan.g;
            if (str4 != null) {
                return Intrinsics.areEqual(str4, str5);
            }
            if (str5 == null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MentionSpan(Parcel in) {
            super(in);
            Intrinsics.checkNotNullParameter(in, "in");
            this.e = "";
            this.g = "";
            this.a = in.readString();
            this.b = in.readString();
            this.c = in.readInt();
            this.d = (TextExtraStruct) in.readParcelable(TextExtraStruct.class.getClassLoader());
            String string = in.readString();
            this.g = string;
            TextExtraStruct textExtraStruct = this.d;
            if (textExtraStruct != null) {
                textExtraStruct.setSecUid(string);
            }
        }

        @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a);
            dest.writeString(this.b);
            dest.writeInt(this.c);
            dest.writeParcelable(this.d, i);
            dest.writeString(this.g);
        }

        @Deprecated(message = "新加参数请使用下面👇的构造方法")
        public MentionSpan(int i, String str, String str2, int i2, String str3, String str4) {
            super(i);
            this.e = "";
            this.a = str2;
            this.b = str;
            this.c = i2;
            this.g = str4;
            TextExtraStruct textExtraStruct = this.d;
            if (textExtraStruct != null) {
                textExtraStruct.setSecUid(str4);
            }
            TextExtraStruct textExtraStruct2 = new TextExtraStruct();
            this.d = textExtraStruct2;
            textExtraStruct2.setUserId(str2);
            TextExtraStruct textExtraStruct3 = this.d;
            if (textExtraStruct3 != null) {
                textExtraStruct3.setType(i2);
            }
            TextExtraStruct textExtraStruct4 = this.d;
            if (textExtraStruct4 != null) {
                textExtraStruct4.setAtUserType(str3);
            }
            TextExtraStruct textExtraStruct5 = this.d;
            if (textExtraStruct5 != null) {
                textExtraStruct5.setSecUid(str4);
            }
        }
    }

    public final ArrayList<TextExtraStruct> getStarAtlasExtraList() {
        Editable text = getText();
        MentionSpan[] mentionText = getMentionText();
        if (text != null && !TextUtils.isEmpty(text.toString()) && mentionText != null) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            Iterator it = ArrayIteratorKt.iterator(mentionText);
            while (it.hasNext()) {
                MentionSpan mentionSpan = (MentionSpan) it.next();
                TextExtraStruct textExtraStruct = mentionSpan.d;
                if (textExtraStruct != null && textExtraStruct.isStarAtlasTag()) {
                    TextExtraStruct textExtraStruct2 = mentionSpan.d;
                    if (textExtraStruct2 != null) {
                        textExtraStruct2.setStart(text.getSpanStart(mentionSpan));
                    }
                    TextExtraStruct textExtraStruct3 = mentionSpan.d;
                    if (textExtraStruct3 != null) {
                        textExtraStruct3.setEnd(text.getSpanEnd(mentionSpan));
                    }
                    TextExtraStruct textExtraStruct4 = mentionSpan.d;
                    if (textExtraStruct4 == null) {
                        textExtraStruct4 = new TextExtraStruct();
                    }
                    arrayList.add(textExtraStruct4);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* loaded from: classes27.dex */
    public static final class MentionSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<MentionSavedState> CREATOR = new Parcelable.Creator<MentionSavedState>() { // from class: X.0s6O
            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState[] newArray(int i) {
                return new MentionEditText.MentionSavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MentionEditText.MentionSavedState createFromParcel(Parcel in) {
                Intrinsics.checkNotNullParameter(in, "in");
                try {
                    return new MentionEditText.MentionSavedState(in);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.MentionEditText$MentionSavedState$Companion$CREATOR$1", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        };
        public String a;
        public int b;
        public List<? extends TextExtraStruct> c;

        public MentionSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public MentionSavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.b = parcel.readInt();
            Bundle bundle = parcel.readBundle(MentionSavedState.class.getClassLoader());
            if (bundle != null) {
                this.c = bundle.getParcelableArrayList("text_extra_struct");
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, i);
            out.writeString(this.a);
            out.writeInt(this.b);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("text_extra_struct", (ArrayList) this.c);
            out.writeBundle(bundle);
        }
    }

    public final void setAction(Runnable runnable) {
        this.e = runnable;
    }

    public final void setEnableSetCursorEndAfterTextChange(boolean z) {
        this.i = z;
    }

    public final void setHandlingMentionHint(boolean z) {
        this.h = z;
    }

    public final void setLastSelectedRange(C1065410diq c1065410diq) {
        this.k = c1065410diq;
    }

    public final void setMIsSelected(boolean z) {
        this.j = z;
    }

    public final void setMStarAtlasMentionTextColor(int i) {
        this.g = i;
    }

    public final void setMentionTextColor(int i) {
        this.f = i;
    }

    public final void setOnMentionInputListener(InterfaceC1064270dh0 interfaceC1064270dh0) {
        this.l = interfaceC1064270dh0;
    }

    public final void setTextWatcherList(List<TextWatcher> list) {
        this.n = list;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        super.addTextChangedListener(watcher);
        List<TextWatcher> list = this.n;
        if (list != null) {
            list.add(watcher);
        }
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        super.removeTextChangedListener(watcher);
        List<TextWatcher> list = this.n;
        if (list != null) {
            list.remove(watcher);
        }
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.o = l;
        super.setOnKeyListener(l);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkNotNullParameter(outAttrs, "outAttrs");
        final InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        return new InputConnectionWrapper(this, inputConnectionOnCreateInputConnection, this) { // from class: X.0dir
            public final MentionEditText LIZ;
            public final /* synthetic */ MentionEditText LIZIZ;

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean sendKeyEvent(KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                View.OnKeyListener onKeyListener = this.LIZIZ.o;
                if (onKeyListener != null) {
                    Intrinsics.checkNotNull(onKeyListener);
                    return onKeyListener.onKey(this.LIZIZ, event.getKeyCode(), event);
                }
                if (event.getAction() == 0 && event.getKeyCode() == 67) {
                    int selectionStart = this.LIZ.getSelectionStart();
                    C1065410diq c1065410diqLIZLLL = this.LIZIZ.LIZLLL(selectionStart, this.LIZ.getSelectionEnd());
                    if (c1065410diqLIZLLL == null) {
                        this.LIZIZ.setMIsSelected(false);
                        return super.sendKeyEvent(event);
                    }
                    if (!this.LIZIZ.getMIsSelected() && selectionStart != c1065410diqLIZLLL.LIZ) {
                        this.LIZIZ.setMIsSelected(true);
                        this.LIZIZ.setLastSelectedRange(c1065410diqLIZLLL);
                        if (Build.VERSION.SDK_INT >= 25) {
                            setSelection(c1065410diqLIZLLL.LIZ, c1065410diqLIZLLL.LIZIZ);
                            return true;
                        }
                        setSelection(c1065410diqLIZLLL.LIZIZ, c1065410diqLIZLLL.LIZ);
                        return true;
                    }
                    this.LIZIZ.setMIsSelected(false);
                    return super.sendKeyEvent(event);
                }
                return super.sendKeyEvent(event);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                boolean zCommitText = true;
                if (charSequence == null) {
                    return true;
                }
                try {
                    zCommitText = super.commitText(charSequence, i);
                    return zCommitText;
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.men11", "com11te", "java/lang/NullPointerException", ProfileManager.VERSION);
                    return zCommitText;
                }
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i, int i2) {
                MentionEditText.MentionSpan[] mentionSpanArr;
                if (i == 1) {
                    if (i2 == 0) {
                        Editable text = this.LIZIZ.getText();
                        if (text != null && text.length() > 0) {
                            MentionEditText mentionEditText = this.LIZIZ;
                            mentionEditText.getClass();
                            int length = text.length();
                            int iMax = Math.max(mentionEditText.getSelectionStart() - i, 0);
                            int iMin = Math.min(mentionEditText.getSelectionEnd(), length);
                            Iterator it = ArrayIteratorKt.iterator(text.getSpans(0, length, CharacterStyle.class));
                            int i3 = iMax;
                            int i4 = iMin;
                            boolean z = false;
                            boolean z2 = false;
                            while (it.hasNext()) {
                                CharacterStyle characterStyle = (CharacterStyle) it.next();
                                if (!(characterStyle instanceof MentionEditText.MentionSpan) || ((MentionEditText.MentionSpan) characterStyle).c != 1) {
                                    int spanStart = text.getSpanStart(characterStyle);
                                    int spanEnd = text.getSpanEnd(characterStyle);
                                    if (!z && spanStart <= iMax && spanEnd > iMax) {
                                        z = true;
                                        i3 = spanStart;
                                    }
                                    if (!z2 && spanStart < iMin && spanEnd >= iMin) {
                                        z2 = true;
                                        i4 = spanEnd;
                                    }
                                    if (z && z2) {
                                        break;
                                    }
                                }
                            }
                            if (i3 > i4) {
                                int i5 = i4;
                                i4 = i3;
                                i3 = i5;
                            }
                            C1065410diq c1065410diqLIZLLL = this.LIZIZ.LIZLLL(i3, i4);
                            if (c1065410diqLIZLLL != null && (mentionSpanArr = (MentionEditText.MentionSpan[]) text.getSpans(c1065410diqLIZLLL.LIZ, c1065410diqLIZLLL.LIZIZ, MentionEditText.MentionSpan.class)) != null && mentionSpanArr.length > 0) {
                                if (sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67))) {
                                    return true;
                                }
                                return false;
                            }
                            text.delete(i3, i4);
                        }
                        return false;
                    }
                } else if (i < 0) {
                    int i6 = -i2;
                    i2 = -i;
                    i = i6;
                }
                return super.deleteSurroundingText(i, i2);
            }

            {
                Intrinsics.checkNotNullParameter(this, "editText");
                this.LIZIZ = this;
                this.LIZ = this;
            }
        };
    }

    public final void LIZJ(int i) {
        Editable editableText = getEditableText();
        if (editableText == null) {
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(editableText.getSpans(0, editableText.length(), C1042130d7I.class));
        while (it.hasNext()) {
            C2217808fl c2217808fl = (C2217808fl) it.next();
            C1042130d7I c1042130d7I = new C1042130d7I(Integer.valueOf(i), c2217808fl.c);
            int spanStart = editableText.getSpanStart(c2217808fl);
            int spanEnd = editableText.getSpanEnd(c2217808fl);
            editableText.removeSpan(c2217808fl);
            editableText.setSpan(c1042130d7I, spanStart, spanEnd, 33);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable state) {
        int length;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof MentionSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        MentionSavedState mentionSavedState = (MentionSavedState) state;
        super.onRestoreInstanceState(mentionSavedState.getSuperState());
        setText(mentionSavedState.a);
        int i = mentionSavedState.b;
        Editable text = getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        int iMin = Math.min(i, length);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.men7", "com_ss_android_ugc_aweme_social_at_MentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        String atUserType;
        Editable editableText = getEditableText();
        if (editableText == null) {
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(editableText.getSpans(0, editableText.length(), MentionSpan.class));
        while (it.hasNext()) {
            MentionSpan mentionSpan = (MentionSpan) it.next();
            String str = mentionSpan.b;
            String str2 = mentionSpan.a;
            int i2 = mentionSpan.c;
            TextExtraStruct textExtraStruct = mentionSpan.d;
            if (textExtraStruct != null) {
                atUserType = textExtraStruct.getAtUserType();
            } else {
                atUserType = null;
            }
            MentionSpan mentionSpan2 = new MentionSpan(i, str, str2, i2, atUserType, mentionSpan.g);
            mentionSpan2.setStruct(mentionSpan.d);
            int spanStart = editableText.getSpanStart(mentionSpan);
            int spanEnd = editableText.getSpanEnd(mentionSpan);
            editableText.removeSpan(mentionSpan);
            editableText.setSpan(mentionSpan2, spanStart, spanEnd, 33);
        }
    }

    public final ArrayList<TextExtraStruct> LJ(int... typeList) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        Editable text = getText();
        MentionSpan[] mentionText = getMentionText();
        if (text != null && !TextUtils.isEmpty(text.toString()) && mentionText != null) {
            ArrayList<TextExtraStruct> arrayList = new ArrayList<>();
            Iterator it = ArrayIteratorKt.iterator(mentionText);
            while (it.hasNext()) {
                MentionSpan mentionSpan = (MentionSpan) it.next();
                int length = typeList.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (mentionSpan.c == typeList[i]) {
                            TextExtraStruct textExtraStruct = mentionSpan.d;
                            if (textExtraStruct != null) {
                                textExtraStruct.setStart(text.getSpanStart(mentionSpan));
                            }
                            TextExtraStruct textExtraStruct2 = mentionSpan.d;
                            if (textExtraStruct2 != null) {
                                textExtraStruct2.setEnd(text.getSpanEnd(mentionSpan));
                            }
                            TextExtraStruct textExtraStruct3 = mentionSpan.d;
                            if (textExtraStruct3 == null) {
                                textExtraStruct3 = new TextExtraStruct();
                            }
                            arrayList.add(textExtraStruct3);
                        } else {
                            i++;
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public final void LJFF(String str) {
        MentionSpan[] mentionText = getMentionText();
        if (mentionText != null && !TextUtils.isEmpty(str)) {
            int length = mentionText.length;
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals(str, mentionText[i].a)) {
                    TextExtraStruct textExtraStruct = mentionText[i].d;
                    Intrinsics.checkNotNull(textExtraStruct);
                    int end = textExtraStruct.getEnd();
                    int i2 = end + 1;
                    if (i2 <= getEditableText().length() && ' ' == getEditableText().charAt(end)) {
                        end = i2;
                    }
                    if (end >= getEditableText().length() + 1) {
                        end = getEditableText().length();
                    }
                    Editable editableText = getEditableText();
                    TextExtraStruct textExtraStruct2 = mentionText[i].d;
                    Intrinsics.checkNotNull(textExtraStruct2);
                    editableText.delete(textExtraStruct2.getStart(), end);
                    return;
                }
            }
        }
    }

    public void setTextExtraList(List<? extends TextExtraStruct> list) {
        Editable text;
        int i;
        this.j = false;
        List<C1065410diq> list2 = this.f12702m;
        if (list2 != null) {
            Intrinsics.checkNotNull(list2);
            ((ArrayList) list2).clear();
        } else {
            this.f12702m = new ArrayList(5);
        }
        if (list != null && !list.isEmpty() && (text = getText()) != null && !TextUtils.isEmpty(text.toString())) {
            int length = text.length();
            for (TextExtraStruct textExtraStruct : list) {
                if (textExtraStruct != null) {
                    if (textExtraStruct.isStarAtlasTag()) {
                        i = this.g;
                    } else {
                        i = this.f;
                    }
                    if (textExtraStruct.getType() == 0 || textExtraStruct.getType() == 9 || textExtraStruct.getType() == 10) {
                        if (textExtraStruct.getStart() <= length && textExtraStruct.getEnd() <= length && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                            MentionSpan mentionSpan = new MentionSpan(new C1071000drr(i, text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getType(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid(), textExtraStruct.getUserFollowStatus(), textExtraStruct));
                            boolean zIsStarAtlasTag = textExtraStruct.isStarAtlasTag();
                            TextExtraStruct textExtraStruct2 = mentionSpan.d;
                            if (textExtraStruct2 != null) {
                                textExtraStruct2.setStarAtlasTag(zIsStarAtlasTag);
                            }
                            if (!TextUtils.isEmpty(textExtraStruct.getAwemeId())) {
                                String awemeId = textExtraStruct.getAwemeId();
                                mentionSpan.e = awemeId;
                                TextExtraStruct textExtraStruct3 = mentionSpan.d;
                                if (textExtraStruct3 != null) {
                                    textExtraStruct3.setAwemeId(awemeId);
                                }
                            }
                            int subtype = textExtraStruct.getSubtype();
                            mentionSpan.f = subtype;
                            TextExtraStruct textExtraStruct4 = mentionSpan.d;
                            if (textExtraStruct4 != null) {
                                textExtraStruct4.setSubType(subtype);
                            }
                            text.setSpan(mentionSpan, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                            C1065410diq c1065410diq = new C1065410diq(textExtraStruct.getStart(), textExtraStruct.getEnd());
                            List<C1065410diq> list3 = this.f12702m;
                            Intrinsics.checkNotNull(list3);
                            ((ArrayList) list3).add(c1065410diq);
                        }
                    }
                }
            }
        }
    }

    public final C1065410diq LIZLLL(int i, int i2) {
        List<C1065410diq> list = this.f12702m;
        if (list == null) {
            return null;
        }
        Intrinsics.checkNotNull(list);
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
    public final void setText(CharSequence text, TextView.BufferType type) {
        Editable text2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            super.setText(text, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.men7", "sete", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.e == null) {
            this.e = new Runnable(this) { // from class: X.0dI3
                public CallbackRunnable _d_p;
                public final WeakReference<MentionEditText> a;

                @Override // java.lang.Runnable
                public final void run() {
                    int length;
                    MentionEditText mentionEditText = this.a.get();
                    if (mentionEditText != null) {
                        Editable text3 = mentionEditText.getText();
                        if (text3 != null) {
                            length = text3.length();
                        } else {
                            length = 0;
                        }
                        mentionEditText.setSelection(length);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "editText");
                    this.a = new WeakReference<>(this);
                }
            };
        }
        if (this.i && (text2 = getText()) != null && text2.length() > 0 && !this.h) {
            TimonTransmit.android_view_View_post(this, this.e);
        }
    }

    public MentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = true;
        this.n = new ArrayList();
        this.f12702m = new ArrayList(5);
        this.f = -65536;
        addTextChangedListener(new TextWatcher() { // from class: X.0dip
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "editable");
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                if (i3 == 1 && !TextUtils.isEmpty(charSequence) && '@' == charSequence.toString().charAt(i) && this.a.getOnMentionInputListener() != null) {
                    InterfaceC1064270dh0 onMentionInputListener = this.a.getOnMentionInputListener();
                    Intrinsics.checkNotNull(onMentionInputListener);
                    onMentionInputListener.LIZ();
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
    public void onSelectionChanged(int i, int i2) {
        int length;
        int length2;
        super.onSelectionChanged(i, i2);
        if (getStarAtlasExtraList() != null && getText() != null && !TextUtils.isEmpty(getText())) {
            ArrayList<TextExtraStruct> starAtlasExtraList = getStarAtlasExtraList();
            Intrinsics.checkNotNull(starAtlasExtraList);
            Iterator<TextExtraStruct> it = starAtlasExtraList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                TextExtraStruct next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                TextExtraStruct textExtraStruct = next;
                if (i < textExtraStruct.getEnd() + 1) {
                    length = textExtraStruct.getEnd() + 1;
                } else {
                    length = i;
                }
                if (i2 < textExtraStruct.getEnd() + 1) {
                    length2 = textExtraStruct.getEnd() + 1;
                } else {
                    length2 = i2;
                }
                Editable text = getText();
                Intrinsics.checkNotNull(text);
                if (length > text.length()) {
                    Editable text2 = getText();
                    Intrinsics.checkNotNull(text2);
                    length = text2.length();
                }
                Editable text3 = getText();
                Intrinsics.checkNotNull(text3);
                if (length2 > text3.length()) {
                    Editable text4 = getText();
                    Intrinsics.checkNotNull(text4);
                    length2 = text4.length();
                }
                setSelection(length, length2);
            }
        }
        C1065410diq c1065410diq = this.k;
        if (c1065410diq != null) {
            Intrinsics.checkNotNull(c1065410diq);
            int i3 = c1065410diq.LIZ;
            if (i3 != i || c1065410diq.LIZIZ != i2) {
                if (i3 == i2 && c1065410diq.LIZIZ == i) {
                    return;
                }
            } else {
                return;
            }
        }
        C1065410diq c1065410diqLIZLLL = LIZLLL(i, i2);
        if (c1065410diqLIZLLL != null && c1065410diqLIZLLL.LIZIZ == i2) {
            this.j = false;
        }
        List<C1065410diq> list = this.f12702m;
        if (list != null) {
            Intrinsics.checkNotNull(list);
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.men7", "osel3cha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        }
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence text, int i, int i2, int i3) {
        MentionSpan[] mentionText;
        Intrinsics.checkNotNullParameter(text, "text");
        this.j = false;
        List<C1065410diq> list = this.f12702m;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            list.clear();
        } else {
            this.f12702m = new ArrayList(5);
        }
        Editable text2 = getText();
        if (text2 != null && !TextUtils.isEmpty(text2.toString()) && (mentionText = getMentionText()) != null) {
            for (MentionSpan mentionSpan : mentionText) {
                int spanStart = text2.getSpanStart(mentionSpan);
                int spanEnd = text2.getSpanEnd(mentionSpan);
                C1065410diq c1065410diq = new C1065410diq(spanStart, spanEnd);
                if (!TextUtils.equals(text2.subSequence(spanStart, spanEnd).toString(), mentionSpan.b)) {
                    text2.removeSpan(mentionSpan);
                } else if (mentionSpan.c == 0) {
                    List<C1065410diq> list2 = this.f12702m;
                    Intrinsics.checkNotNull(list2);
                    list2.add(c1065410diq);
                }
            }
        }
    }
}
