package com.dragon.reader.lib.support.navigation;

import X.C2215561Bgl;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;

/* loaded from: classes43.dex */
public interface IRedirectProcessor {
    public static final C2215561Bgl LIZ = C2215561Bgl.LIZJ;

    IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list);

    boolean isRedirectTargetPage(IDragonPage iDragonPage);
}
