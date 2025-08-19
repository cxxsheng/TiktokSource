package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C857320XdP;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAB;

/* loaded from: classes12.dex */
public final class FeedPauseModeEntryRegistry extends AbstractC761502rS {
    public static volatile FeedPauseModeEntryRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static FeedPauseModeEntryRegistry LJI() {
        if (LJ == null) {
            synchronized (FeedPauseModeEntryRegistry.class) {
                if (LJ == null) {
                    LJ = new FeedPauseModeEntryRegistry();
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

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FeedPauseModeEntryRegistry() throws android.content.res.Resources.NotFoundException {
        /*
            r2 = this;
            X.0XdP r0 = X.C857320XdP.LIZ
            r0.getClass()
            X.0XdS r1 = X.C857320XdP.LIZLLL
            if (r1 == 0) goto L12
            java.util.HashMap<java.lang.String, X.0XdS> r0 = X.C857350XdS.LJFF
            r0 = 0
            java.lang.String r1 = r1.LIZ(r0)
            if (r1 != 0) goto L14
        L12:
            java.lang.String r1 = ""
        L14:
            java.lang.String r0 = "show_pause_mode_setting_switch"
            r2.<init>()
            r2.LIZJ = r0
            r2.LIZLLL = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.search.registry.common.FeedPauseModeEntryRegistry.<init>():void");
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (FeedPauseModeAB.LIZ()) {
            C857320XdP.LIZ.getClass();
            if (C857320XdP.LIZLLL != null) {
                return true;
            }
            return false;
        }
        return false;
    }
}
