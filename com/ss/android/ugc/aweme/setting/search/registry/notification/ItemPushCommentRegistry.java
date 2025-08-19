package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushCommentRegistry extends AbstractC777402u1 {
    public static volatile ItemPushCommentRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemPushCommentRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushCommentRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushCommentRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemPushCommentRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f11726e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_push_comment";
        this.LIZJ = "comment_push";
        this.LIZLLL = title;
    }
}
