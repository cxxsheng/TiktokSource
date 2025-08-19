package com.ss.android.ugc.aweme.emoji.xemoji.model;

import X.C1740710vI2;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AiEmoji {
    public static final String LJIIL;
    public final Emoji LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public String LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1740710vI2.LIZJ()));
        sb.append("/ai_emoji");
        LJIIL = StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIL);
        sb.append('/');
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strRelease;
    }

    public final String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('_');
        sb.append(this.LIZ.getId());
        sb.append('_');
        if (str == null) {
            str = this.LIZ.getDisplayName();
        }
        sb.append(str);
        sb.append('_');
        sb.append(this.LIZJ);
        sb.append('_');
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append('/');
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("compile_");
        sb2.append(LIZ(str));
        sb.append(StringBuilderCache.release(sb2));
        return StringBuilderCache.release(sb);
    }

    public AiEmoji(Emoji emoji, String aiEmojiCreationId, String str) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(aiEmojiCreationId, "aiEmojiCreationId");
        this.LIZ = emoji;
        this.LIZIZ = aiEmojiCreationId;
        this.LIZJ = str;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 93));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 94));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 95));
    }
}
