package com.ss.android.ugc.aweme.forward.view;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class EmojiPanelView implements IBaseEmojiView {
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
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onKeyCode(int i) {
        if (i == 67) {
            KeyEvent keyEvent = new KeyEvent(0, 67);
            InputConnection inputConnection = (InputConnection) this.LIZJ.getValue();
            if (inputConnection != null) {
                inputConnection.sendKeyEvent(keyEvent);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EmojiPanelView(EditText editText, Function1<? super CharSequence, Unit> sendListener) {
        Intrinsics.checkNotNullParameter(sendListener, "sendListener");
        this.LIZ = editText;
        this.LIZIZ = sendListener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 566));
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void inputEmoji(String emojiText, int i) {
        Context context;
        int lineHeight;
        EditText editText;
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_method", "share_to_story");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_chat_emoji", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.view.EmojiPanelView", "com.ss.android.ugc.aweme.forward.view.EmojiPanelView", "mobClickChatEmoji", "()V", "0");
        EditText editText2 = this.LIZ;
        if (editText2 != null) {
            context = editText2.getContext();
        } else {
            context = null;
        }
        EditText editText3 = this.LIZ;
        if (editText3 != null) {
            lineHeight = editText3.getLineHeight();
        } else {
            lineHeight = 0;
        }
        CharSequence charSequenceConvertToEmojiSpan = EmojiViewHelper.convertToEmojiSpan(context, emojiText, lineHeight);
        if (AccountProxyService.userService().isLogin() && (editText = this.LIZ) != null) {
            int selectionStart = editText.getSelectionStart();
            int selectionEnd = this.LIZ.getSelectionEnd();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, selectionStart);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(0, selectionEnd);
            if (iCoerceAtLeast == iCoerceAtLeast2) {
                this.LIZ.getText().insert(iCoerceAtLeast, charSequenceConvertToEmojiSpan);
            } else {
                try {
                    this.LIZ.getText().replace(iCoerceAtLeast, iCoerceAtLeast2, charSequenceConvertToEmojiSpan);
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.v.emo17", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                }
            }
            int length = iCoerceAtLeast + charSequenceConvertToEmojiSpan.length();
            if (length >= this.LIZ.length()) {
                EditText editText4 = this.LIZ;
                editText4.setSelection(editText4.length());
            } else {
                this.LIZ.setSelection(length);
            }
        }
    }
}
