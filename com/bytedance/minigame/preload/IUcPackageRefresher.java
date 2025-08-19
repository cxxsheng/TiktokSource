package com.bytedance.minigame.preload;

import X.C472300IXh;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public interface IUcPackageRefresher {

    public static final class DefaultImpls {
    }

    boolean need(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh);

    Chain<Unit> refresh(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh, Function0<Unit> function0, Function0<Unit> function02);
}
