package com.ss.android.ugc.aweme.emoji.base;

import android.view.View;
import java.util.Map;

/* loaded from: classes29.dex */
public interface IBaseEmojiView {

    /* renamed from: com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView$-CC, reason: invalid class name */
    /* loaded from: classes18.dex */
    public final /* synthetic */ class CC {
        public static String $default$getTextFromEditText(IBaseEmojiView iBaseEmojiView) {
            return "";
        }

        public static void $default$inputEmojiClick(IBaseEmojiView iBaseEmojiView, String str, String str2) {
        }

        public static boolean $default$isEditInputEmpty(IBaseEmojiView iBaseEmojiView) {
            return false;
        }

        public static void $default$onEmojiPanelShow(IBaseEmojiView iBaseEmojiView, IEmojiType iEmojiType) {
        }

        public static void $default$onTabSelected(IBaseEmojiView iBaseEmojiView, boolean z, int i) {
        }

        public static void $default$searchGifWithWord(IBaseEmojiView iBaseEmojiView, String str, int i, String str2) {
        }
    }

    String getTextFromEditText();

    void inputEmoji(String str, int i);

    void inputEmojiClick(String str, String str2);

    boolean isEditInputEmpty();

    void onBigEmojiShow(int i, BaseEmoji baseEmoji, int i2, int i3);

    void onEmojiPanelShow(IEmojiType iEmojiType);

    void onKeyCode(int i);

    void onTabSelected(boolean z, int i);

    void searchGif();

    void searchGifWithWord(String str, int i, String str2);

    void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, Object> map);

    void sendMsg();
}
