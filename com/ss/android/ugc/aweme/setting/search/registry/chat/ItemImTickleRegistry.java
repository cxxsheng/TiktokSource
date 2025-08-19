package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import X.C03BS;
import X.C1727590uws;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemImTickleRegistry extends AbstractC769302si {
    public static volatile ItemImTickleRegistry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static ItemImTickleRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemImTickleRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemImTickleRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public ItemImTickleRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d03);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "item_im_tickle";
        this.LJ = title;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        IMProxy.get().getTickleService().getClass();
        return C1727590uws.LIZ.LJFF();
    }
}
