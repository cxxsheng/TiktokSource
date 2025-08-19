package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C2233431CMw;
import X.C2233441CMx;
import X.C764080TrP;
import X.C840910Ws2;
import X.InterfaceC1828400xZT;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.IDuxEmojiService;
import com.bytedance.dux.utils.EmojiEditTextHelper;
import com.bytedance.dux.utils.EmojiLoadCallbackImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DmtEditText extends AppCompatEditText {
    public static C764080TrP d;
    public EmojiEditTextHelper a;
    public InterfaceC1828400xZT b;
    public final ArrayList<View.OnFocusChangeListener> c;

    public DmtEditText() {
        throw null;
    }

    private EmojiEditTextHelper getEmojiViewHelper() {
        if (this.a == null) {
            this.a = new EmojiEditTextHelper(this);
        }
        return this.a;
    }

    public void setTextContextMenuListener(InterfaceC1828400xZT interfaceC1828400xZT) {
        this.b = interfaceC1828400xZT;
    }

    public void setFontType(String str) {
        synchronized (C840910Ws2.LIZJ()) {
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        InterfaceC1828400xZT interfaceC1828400xZT;
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
        if (i == 16908322 && (interfaceC1828400xZT = this.b) != null) {
            interfaceC1828400xZT.LIZ(zOnTextContextMenuItem);
        }
        return zOnTextContextMenuItem;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) throws Exception {
        try {
            return super.onDragEvent(dragEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt13", "odra2e", "java/lang/Exception", ProfileManager.VERSION);
            if (d != null) {
                d.getClass();
                Intrinsics.checkNotNull(e);
                if (EditorAnrCrashFixSwitch.LIZ().getTextEditorDragCrashOpt()) {
                    return false;
                }
                throw e;
            }
            throw e;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt13", "com_bytedance_ies_dmt_ui_widget_DmtEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setEnableParseEmoji(boolean z) {
        IDuxEmojiService iDuxEmojiServiceLIZ;
        IDuxEmojiService iDuxEmojiServiceLIZ2;
        EmojiEditTextHelper emojiViewHelper = getEmojiViewHelper();
        if (emojiViewHelper.LIZIZ != z) {
            EmojiLoadCallbackImpl emojiLoadCallbackImpl = emojiViewHelper.LIZJ;
            if (emojiLoadCallbackImpl != null && (iDuxEmojiServiceLIZ2 = emojiViewHelper.LIZ()) != null) {
                iDuxEmojiServiceLIZ2.LIZJ(emojiLoadCallbackImpl);
            }
            emojiViewHelper.LIZIZ = z;
            if (z && (iDuxEmojiServiceLIZ = emojiViewHelper.LIZ()) != null && iDuxEmojiServiceLIZ.LJ() && emojiViewHelper.LIZ.isAttachedToWindow()) {
                Editable editableText = emojiViewHelper.LIZ.getEditableText();
                int selectionStart = Selection.getSelectionStart(editableText);
                int selectionEnd = Selection.getSelectionEnd(editableText);
                IDuxEmojiService iDuxEmojiServiceLIZ3 = emojiViewHelper.LIZ();
                if (iDuxEmojiServiceLIZ3 != null) {
                    iDuxEmojiServiceLIZ3.LIZ(emojiViewHelper.LIZ, editableText);
                }
                Intrinsics.checkNotNull(editableText);
                C2233441CMx.LIZ(editableText, selectionStart, selectionEnd);
            }
        }
    }

    public DmtEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new ArrayList<>();
        LIZ(attributeSet, 0);
    }

    public final void LIZ(AttributeSet attributeSet, int i) {
        Editable.Factory factoryLJFF;
        C840910Ws2.LIZJ().LIZIZ(this, attributeSet);
        EmojiEditTextHelper emojiViewHelper = getEmojiViewHelper();
        if (attributeSet != null) {
            if (((Boolean) emojiViewHelper.LJ.getValue()).booleanValue()) {
                emojiViewHelper.LIZ.addTextChangedListener((C2233431CMw) emojiViewHelper.LJFF.getValue());
                IDuxEmojiService iDuxEmojiServiceLIZ = emojiViewHelper.LIZ();
                if (iDuxEmojiServiceLIZ != null && (factoryLJFF = iDuxEmojiServiceLIZ.LJFF()) != null) {
                    emojiViewHelper.LIZ.setEditableFactory(factoryLJFF);
                    return;
                }
                return;
            }
            return;
        }
        emojiViewHelper.getClass();
    }

    public DmtEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new ArrayList<>();
        LIZ(attributeSet, i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        Iterator<View.OnFocusChangeListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onFocusChange(this, z);
        }
    }
}
