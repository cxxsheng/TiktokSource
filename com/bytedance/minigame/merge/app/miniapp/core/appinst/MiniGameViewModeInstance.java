package com.bytedance.minigame.merge.app.miniapp.core.appinst;

import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameViewModeInstance extends MiniAppInstance {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameViewModeInstance(String launchId, SchemaInfo schemaInfo, BdpStartUpParam startUpParam) {
        super(launchId, schemaInfo, startUpParam);
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
    }
}
