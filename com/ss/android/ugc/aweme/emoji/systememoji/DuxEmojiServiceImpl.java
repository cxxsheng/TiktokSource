package com.ss.android.ugc.aweme.emoji.systememoji;

import X.C1743150vLy;
import X.C1743930vNE;
import X.C404880FnP;
import android.text.Editable;
import android.widget.TextView;
import com.bytedance.dux.api.IDuxEmojiService;
import com.bytedance.dux.utils.EmojiLoadCallbackImpl;
import com.bytedance.dux.utils.ReplaceStrategy;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DuxEmojiServiceImpl implements IDuxEmojiService {
    public static volatile DuxEmojiServiceImpl LIZ;

    public static DuxEmojiServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (DuxEmojiServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuxEmojiServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final boolean LIZIZ() {
        return C404880FnP.LIZIZ;
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final boolean LJ() {
        SystemEmojiResManager systemEmojiResManager = SystemEmojiResManager.LJ;
        return SystemEmojiResManager.LJ.LIZLLL;
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final Editable.Factory LJFF() {
        List watchers = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(watchers, "watchers");
        return new C1743930vNE(watchers);
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final void LIZJ(EmojiLoadCallbackImpl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SystemEmojiResManager systemEmojiResManager = SystemEmojiResManager.LJ;
        systemEmojiResManager.getClass();
        systemEmojiResManager.LIZJ.remove(callback);
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final void LIZLLL(EmojiLoadCallbackImpl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SystemEmojiResManager systemEmojiResManager = SystemEmojiResManager.LJ;
        systemEmojiResManager.getClass();
        systemEmojiResManager.LIZJ.add(callback);
    }

    @Override // com.bytedance.dux.api.IDuxEmojiService
    public final CharSequence LIZ(TextView textView, CharSequence charSequence) {
        Set<Character> set = C1743150vLy.LIZ;
        if (textView != null && charSequence != null && charSequence.length() > 0) {
            return C1743150vLy.LJ(textView.getContext(), charSequence, C404880FnP.LIZJ, ReplaceStrategy.SYSTEM_EMOJI, textView);
        }
        return charSequence;
    }
}
