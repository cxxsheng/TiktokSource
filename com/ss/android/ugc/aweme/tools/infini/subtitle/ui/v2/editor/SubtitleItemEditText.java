package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor;

import X.C0XNL;
import X.InterfaceC1372360lhv;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleItemEditText;
import defpackage.v2;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class SubtitleItemEditText extends AppCompatEditText {
    public boolean a;
    public UtteranceWithWords b;
    public InterfaceC1372360lhv c;
    public boolean d;

    public final void setEnableSplit(boolean z) {
        this.d = z;
    }

    public final void setTextChangeListener(InterfaceC1372360lhv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public final void setData(UtteranceWithWords line) {
        Intrinsics.checkNotNullParameter(line, "line");
        this.b = line;
        setText(line.getText());
        setSelection(line.getText().length());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.ed.SubtitleItemEditText", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_editor_SubtitleItemEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubtitleItemEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(Editable editable, int i) {
        int selectionStart = getSelectionStart();
        UtteranceWithWords utteranceWithWords = this.b;
        if (utteranceWithWords == null || Intrinsics.areEqual(utteranceWithWords.getText(), editable.toString())) {
            return;
        }
        UtteranceWithWords utteranceWithWords2 = this.b;
        if (utteranceWithWords2 != null) {
            utteranceWithWords2.setText(editable.toString());
        }
        UtteranceWithWords utteranceWithWords3 = this.b;
        if (utteranceWithWords3 != null) {
            if (i >= selectionStart) {
                Intrinsics.checkNotNull(utteranceWithWords3);
                int i2 = i - selectionStart;
                ArrayList<Highlight> highlight = utteranceWithWords3.getHighlight();
                if (highlight != null) {
                    ListIterator<Highlight> listIterator = highlight.listIterator(highlight.size());
                    Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
                    while (listIterator.hasPrevious()) {
                        Highlight highlightPrevious = listIterator.previous();
                        Intrinsics.checkNotNullExpressionValue(highlightPrevious, "previous(...)");
                        Highlight highlight2 = highlightPrevious;
                        if (highlight2.getStartIndex() >= i) {
                            highlight2.setStartIndex(highlight2.getStartIndex() - i2);
                        } else if (highlight2.getStartIndex() + highlight2.getLength() <= i && highlight2.getStartIndex() >= i - i2) {
                            listIterator.remove();
                        } else if (highlight2.getStartIndex() < i && highlight2.getStartIndex() + highlight2.getLength() >= i) {
                            String text = highlight2.getText();
                            int startIndex = (i - highlight2.getStartIndex()) - 1;
                            Intrinsics.checkNotNullParameter(text, "<this>");
                            StringBuilder sb = new StringBuilder(text);
                            sb.delete(startIndex, i2 + startIndex);
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            highlight2.setText(string);
                            highlight2.setLength(highlight2.getText().length());
                        }
                    }
                }
            } else {
                Intrinsics.checkNotNull(utteranceWithWords3);
                String strSubstring = String.valueOf(getText()).substring(i, selectionStart);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                ArrayList<Highlight> highlight3 = utteranceWithWords3.getHighlight();
                if (highlight3 != null) {
                    ListIterator<Highlight> listIterator2 = highlight3.listIterator(highlight3.size());
                    Intrinsics.checkNotNullExpressionValue(listIterator2, "listIterator(...)");
                    while (listIterator2.hasPrevious()) {
                        Highlight highlightPrevious2 = listIterator2.previous();
                        Intrinsics.checkNotNullExpressionValue(highlightPrevious2, "previous(...)");
                        Highlight highlight4 = highlightPrevious2;
                        if (highlight4.getStartIndex() >= i) {
                            highlight4.setStartIndex(highlight4.getStartIndex() + strSubstring.length());
                        } else if (highlight4.getStartIndex() < i && highlight4.getStartIndex() + highlight4.getLength() > i) {
                            highlight4.setLength(highlight4.getLength() + strSubstring.length());
                            String strSubstring2 = utteranceWithWords3.getText().substring(highlight4.getStartIndex(), highlight4.getStartIndex() + highlight4.getLength());
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            highlight4.setText(strSubstring2);
                        }
                    }
                }
            }
        }
        InterfaceC1372360lhv interfaceC1372360lhv = this.c;
        if (interfaceC1372360lhv != null) {
            UtteranceWithWords utteranceWithWords4 = this.b;
            Intrinsics.checkNotNull(utteranceWithWords4);
            interfaceC1372360lhv.LIZ(utteranceWithWords4);
        }
        setSelection(selectionStart);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleItemEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setLongClickable(false);
        addTextChangedListener(new TextWatcher() { // from class: X.0lhy
            public int a;
            public boolean b;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                SubtitleItemEditText subtitleItemEditText = this.c;
                if (!subtitleItemEditText.a && editable != null) {
                    if (this.b && subtitleItemEditText.d) {
                        InterfaceC1372360lhv interfaceC1372360lhv = subtitleItemEditText.c;
                        if (interfaceC1372360lhv != null) {
                            interfaceC1372360lhv.LIZIZ(subtitleItemEditText.getSelectionStart());
                            return;
                        }
                        return;
                    }
                    if (editable.length() > ABManager.getInstance().getIntValue(true, "subtitle_max_chars_for_single_line", 31744, 100)) {
                        editable.delete(ABManager.getInstance().getIntValue(true, "subtitle_max_chars_for_single_line", 31744, 100), editable.length());
                        return;
                    }
                    try {
                        SubtitleItemEditText subtitleItemEditText2 = this.c;
                        subtitleItemEditText2.a = true;
                        subtitleItemEditText2.LIZ(editable, this.a);
                    } finally {
                        this.c.a = false;
                    }
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (!this.c.a) {
                    if (charSequence != null) {
                        charSequence.toString();
                    }
                    this.a = this.c.getSelectionStart();
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                String string;
                CharSequence charSequenceSubSequence;
                if (i4 > i3) {
                    if (charSequence == null || (charSequenceSubSequence = charSequence.subSequence(i2, i4 + i2)) == null || (string = charSequenceSubSequence.toString()) == null) {
                        string = "";
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "\n", false, 2, (Object) null)) {
                        this.b = true;
                        return;
                    } else {
                        this.b = false;
                        return;
                    }
                }
                this.b = false;
            }
        });
    }
}
