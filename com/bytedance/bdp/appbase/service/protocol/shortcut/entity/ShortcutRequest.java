package com.bytedance.bdp.appbase.service.protocol.shortcut.entity;

import X.C614702Le;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ShortcutRequest {
    public final int LIZ;
    public final ShortcutEntity LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final List<C614702Le> LJFF;

    public int getRequestCaller() {
        return this.LIZ;
    }

    public ShortcutEntity getShortcutEntity() {
        return this.LIZIZ;
    }

    public boolean isShowGuideDialog() {
        return this.LIZJ;
    }

    public ShortcutRequest(int i, ShortcutEntity shortcutEntity) {
        this.LIZJ = true;
        this.LJFF = new ArrayList();
        this.LIZ = i;
        this.LIZIZ = shortcutEntity;
    }

    public ShortcutRequest(ShortcutEntity shortcutEntity, List list) {
        this.LIZJ = true;
        this.LJFF = new ArrayList();
        this.LIZ = 1;
        this.LIZIZ = shortcutEntity;
        this.LJFF = list;
    }
}
