package com.ss.android.ugc.aweme.services.composer.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.base.User;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TextDsl extends Text implements Slab {
    public TextDsl() {
        super(null, null, new ArrayList());
    }

    public final TextExtra hashtagMarker(Function1<? super TextExtraDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextExtraDsl textExtraDsl = new TextExtraDsl();
        TextExtraType textExtraType = TextExtraType.TextExtraTypeHashTag;
        textExtraDsl.setType(textExtraType);
        init.invoke(textExtraDsl);
        if (textExtraDsl.getType() == textExtraType) {
            String hashtag = textExtraDsl.getHashtag();
            if (hashtag != null && hashtag.length() != 0) {
                textExtraDsl.setUser(null);
                getExtra().add(textExtraDsl);
                return textExtraDsl;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid hashtag: ");
            sb.append(textExtraDsl.getHashtag());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid type: ");
        sb2.append(textExtraDsl.getType());
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    public final TextExtra mentionMarker(Function1<? super MentionTextExtraDsl, Unit> init) {
        String userId;
        Intrinsics.checkNotNullParameter(init, "init");
        MentionTextExtraDsl mentionTextExtraDsl = new MentionTextExtraDsl();
        TextExtraType textExtraType = TextExtraType.TextExtraTypeUser;
        mentionTextExtraDsl.setType(textExtraType);
        init.invoke(mentionTextExtraDsl);
        if (mentionTextExtraDsl.getType() == textExtraType) {
            User user = mentionTextExtraDsl.getUser();
            if (user != null && (userId = user.getUserId()) != null && userId.length() != 0) {
                mentionTextExtraDsl.setHashtag(null);
                getExtra().add(mentionTextExtraDsl);
                return mentionTextExtraDsl;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid user: ");
            sb.append(mentionTextExtraDsl.getUser());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid type: ");
        sb2.append(mentionTextExtraDsl.getType());
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }
}
