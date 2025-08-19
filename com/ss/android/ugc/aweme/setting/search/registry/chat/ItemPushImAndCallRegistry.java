package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769402sj;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushImAndCallRegistry extends AbstractC769402sj {
    public static volatile ItemPushImAndCallRegistry LJI;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static ItemPushImAndCallRegistry LJI() {
        if (LJI == null) {
            synchronized (ItemPushImAndCallRegistry.class) {
                if (LJI == null) {
                    LJI = new ItemPushImAndCallRegistry();
                }
            }
        }
        return LJI;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public ItemPushImAndCallRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b76);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_push_im_and_call";
        this.LJ = title;
        this.LJFF = "//setting/chat";
    }
}
