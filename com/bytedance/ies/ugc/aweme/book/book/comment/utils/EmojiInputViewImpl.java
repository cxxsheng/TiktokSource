package com.bytedance.ies.ugc.aweme.book.book.comment.utils;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EmojiInputViewImpl implements IBaseEmojiView {
    public final EditText LIZ;
    public final Function1<CharSequence, Unit> LIZIZ;
    public final Lazy LIZJ;

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ String getTextFromEditText() {
        return IBaseEmojiView.CC.$default$getTextFromEditText(this);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void inputEmojiClick(String str, String str2) {
        IBaseEmojiView.CC.$default$inputEmojiClick(this, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ boolean isEditInputEmpty() {
        return IBaseEmojiView.CC.$default$isEditInputEmpty(this);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onBigEmojiShow(int i, BaseEmoji baseEmoji, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void onEmojiPanelShow(IEmojiType iEmojiType) {
        IBaseEmojiView.CC.$default$onEmojiPanelShow(this, iEmojiType);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void onTabSelected(boolean z, int i) {
        IBaseEmojiView.CC.$default$onTabSelected(this, z, i);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void searchGif() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void searchGifWithWord(String str, int i, String str2) {
        IBaseEmojiView.CC.$default$searchGifWithWord(this, str, i, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendMsg() {
        Function1<CharSequence, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            Editable text = this.LIZ.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            function1.invoke(text);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onKeyCode(int i) {
        if (i == 67) {
            KeyEvent keyEvent = new KeyEvent(0, 67);
            Object value = this.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((InputConnection) value).sendKeyEvent(keyEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EmojiInputViewImpl(EditText editText, Function1<? super CharSequence, Unit> function1) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.LIZ = editText;
        this.LIZIZ = function1;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 5));
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void inputEmoji(String str, int i) {
        if (str == null) {
            return;
        }
        int selectionStart = this.LIZ.getSelectionStart();
        int selectionEnd = this.LIZ.getSelectionEnd();
        int iMax = Math.max(0, selectionStart);
        int iMax2 = Math.max(0, selectionEnd);
        if (iMax == iMax2) {
            this.LIZ.getText().insert(iMax, str);
        } else {
            try {
                this.LIZ.getText().replace(iMax, iMax2, str);
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.com4.ut.emo12", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            }
        }
        int length = iMax + str.length();
        if (length >= this.LIZ.length()) {
            EditText editText = this.LIZ;
            editText.setSelection(editText.length());
        } else {
            this.LIZ.setSelection(length);
        }
    }
}
