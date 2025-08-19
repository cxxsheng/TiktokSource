package com.bytedance.dux.api;

import android.text.Editable;
import android.widget.TextView;
import com.bytedance.dux.utils.EmojiLoadCallbackImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DuxEmojiServiceDefault implements IDuxEmojiService {
    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final CharSequence LIZ(TextView textView, CharSequence charSequence) {
        return charSequence;
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final void LIZJ(EmojiLoadCallbackImpl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final void LIZLLL(EmojiLoadCallbackImpl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final boolean LJ() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final Editable.Factory LJFF() {
        return null;
    }
}
