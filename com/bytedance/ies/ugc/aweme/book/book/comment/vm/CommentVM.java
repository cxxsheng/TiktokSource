package com.bytedance.ies.ugc.aweme.book.book.comment.vm;

import X.C10FV;
import X.C395500FVx;
import android.widget.EditText;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.book.book.comment.utils.EmojiInputViewImpl;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentVM extends C10FV {
    public final MutableLiveData<Pair<Boolean, Boolean>> b = new MutableLiveData<>();
    public boolean c;
    public final C395500FVx<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<CharSequence> f;
    public long g;
    public final MutableLiveData<Boolean> h;
    public EmojiInputViewImpl i;
    public final MutableLiveData<Boolean> j;

    public CommentVM() {
        new C395500FVx();
        this.d = new C395500FVx<>();
        Boolean bool = Boolean.FALSE;
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>();
        this.h = new MutableLiveData<>(bool);
        this.j = new MutableLiveData<>();
    }

    public final IBaseEmojiView Yk1(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        EmojiInputViewImpl emojiInputViewImpl = this.i;
        if (emojiInputViewImpl != null) {
            return emojiInputViewImpl;
        }
        EmojiInputViewImpl emojiInputViewImpl2 = new EmojiInputViewImpl(editText, new ALambdaS922S0100000_38(this, 23));
        this.i = emojiInputViewImpl2;
        return emojiInputViewImpl2;
    }
}
