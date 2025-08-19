package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759802rB;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.ImCustomBlockExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemChatBlockWordsRegistry extends AbstractC759802rB {
    public static volatile ItemChatBlockWordsRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemChatBlockWordsRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemChatBlockWordsRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemChatBlockWordsRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC759902rC, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return ImCustomBlockExp.LIZ();
    }

    public ItemChatBlockWordsRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b7f);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_chat_block_words";
        this.LIZLLL = title;
    }
}
