package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759802rB;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemChatSmartBlockRegistry extends AbstractC759802rB {
    public static volatile ItemChatSmartBlockRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemChatSmartBlockRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemChatSmartBlockRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemChatSmartBlockRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC759902rC, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemChatSmartBlockRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b8e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_chat_smart_block";
        this.LIZLLL = title;
    }
}
