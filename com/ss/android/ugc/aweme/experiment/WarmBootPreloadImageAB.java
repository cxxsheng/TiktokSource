package com.ss.android.ugc.aweme.experiment;

import X.C1665180tKD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("warm_boot_preload_image_ab")
/* loaded from: classes17.dex */
public final class WarmBootPreloadImageAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(472));

    public static void LIZ(List list) {
        UrlModel avatarThumb;
        Music music;
        User author;
        if (((Boolean) LIZ.getValue()).booleanValue() && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                UrlModel coverThumb = null;
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    avatarThumb = author.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                C1665180tKD.LIZIZ(avatarThumb, "avatar");
                if (aweme != null && (music = aweme.getMusic()) != null) {
                    coverThumb = music.getCoverThumb();
                }
                C1665180tKD.LIZIZ(coverThumb, "music");
            }
        }
    }
}
