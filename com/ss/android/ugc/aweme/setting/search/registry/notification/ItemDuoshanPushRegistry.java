package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC762002rX;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemDuoshanPushRegistry extends AbstractC762002rX {
    public static volatile ItemDuoshanPushRegistry LJFF;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemDuoshanPushRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemDuoshanPushRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemDuoshanPushRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC762002rX, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZJ;
    }

    public ItemDuoshanPushRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117c64);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "duoshan25_push";
        this.LIZJ = title;
        this.LIZLLL = "duoshan25_push";
        this.LJ = "";
    }
}
