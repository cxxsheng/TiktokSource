package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.bytedance.android.xrsdk.api.ab.IXrtcAbService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChatManagerRegistry extends C03BO {
    public static volatile ChatManagerRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ChatManagerRegistry LJI() {
        if (LJFF == null) {
            synchronized (ChatManagerRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ChatManagerRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return !IMProxy.get().isImReduction();
    }

    public ChatManagerRegistry() {
        int i;
        Hive.INSTANCE.getClass();
        IXrtcAbService iXrtcAbService = (IXrtcAbService) Hive.LIZIZ(IXrtcAbService.class);
        if (iXrtcAbService != null && iXrtcAbService.LIZ()) {
            i = R.string.__res_0x7f117b75;
        } else {
            i = R.string.__res_0x7f117b81;
        }
        String title = C03BS.LIZ(i);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "chat_manager";
        this.LIZLLL = title;
        this.LJ = "//setting/chat";
    }
}
