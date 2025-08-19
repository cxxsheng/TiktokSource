package com.ss.android.ugc.aweme.c2page.common.c2_image.store;

import X.C0G9N;
import X.C534790KrS;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class C2DiskCacheHandler implements C0G9N {
    @Override // X.C0G9N
    public final Deferred<C2CustomDiskCacheEvent> LIZIZ(String scene, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(list, "list");
        return BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C2DiskCacheHandler$storeCustomDisk$1(scene, list, null), 3, null);
    }

    @Override // X.C0G9N
    public final UrlModel LIZ(Aweme data, String scene, String tag) {
        User author;
        UrlModel avatarThumb;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C2ImageDiskCacheOpt.LIZ.getClass();
        String strLIZLLL = null;
        if (C2ImageDiskCacheOpt.LIZIZ(scene) && C2ImageDiskCacheOpt.LIZ(tag)) {
            if (Intrinsics.areEqual(tag, "cover")) {
                Video video = data.getVideo();
                if (video != null && (cover = video.getCover()) != null) {
                    String strLIZJ = C534790KrS.LIZJ(data);
                    if (strLIZJ != null) {
                        strLIZLLL = C534790KrS.LIZLLL(strLIZJ, scene);
                    }
                    C534790KrS.LIZ(cover, strLIZLLL);
                    return cover;
                }
            } else if (Intrinsics.areEqual(tag, "avatar") && (author = data.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null) {
                String strLIZIZ = C534790KrS.LIZIZ(data);
                if (strLIZIZ != null) {
                    strLIZLLL = C534790KrS.LIZLLL(strLIZIZ, scene);
                }
                C534790KrS.LIZ(avatarThumb, strLIZLLL);
                return avatarThumb;
            }
        }
        return null;
    }
}
