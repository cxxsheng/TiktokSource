package com.ss.android.ugc.aweme.services.composer.camera;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.camera.ToolsBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ToolsBarDsl extends ToolsBar implements Slab {
    public ToolsBarDsl() {
        super(new ArrayList(), new ArrayList());
    }

    public final List<String> allowList(Function1<? super List<String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        List<String> allowList = getAllowList();
        allowList.clear();
        init.invoke(allowList);
        return allowList;
    }

    public final List<String> blockList(Function1<? super List<String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        List<String> blockList = getBlockList();
        blockList.clear();
        init.invoke(blockList);
        return blockList;
    }
}
