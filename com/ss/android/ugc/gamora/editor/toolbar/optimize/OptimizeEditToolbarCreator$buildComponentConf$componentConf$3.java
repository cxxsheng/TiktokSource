package com.ss.android.ugc.gamora.editor.toolbar.optimize;

import X.C0RDW;
import X.C3176014x;
import X.C721840SDb;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class OptimizeEditToolbarCreator$buildComponentConf$componentConf$3 extends FunctionReferenceImpl implements Function1<C0RDW, Boolean> {
    public OptimizeEditToolbarCreator$buildComponentConf$componentConf$3(Object obj) {
        super(1, obj, C721840SDb.class, "enabledBySettings", "enabledBySettings(Lcom/ss/android/ugc/aweme/toolbar/ToolbarLocalPosition;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(C0RDW p0) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (C3176014x.LIZ()) {
            zContains = p0.getExperiment().LIZ();
        } else {
            List listLIZ = OptimizeEditSettingsList.LIZ();
            if (listLIZ == null) {
                zContains = true;
            } else {
                zContains = listLIZ.contains(p0.getConfName());
            }
        }
        return Boolean.valueOf(zContains);
    }
}
