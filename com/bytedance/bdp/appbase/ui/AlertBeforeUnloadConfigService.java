package com.bytedance.bdp.appbase.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AlertBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AlertBeforeUnloadConfigService extends ContextService<BdpAppContext> {
    public abstract void clearDialogBeforeUnloadConfig();

    public abstract void setAlertBeforeUnloadConfig(AlertBeforeUnloadConfig alertBeforeUnloadConfig);

    public abstract void setCustomDialogConfig(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, Function2<? super Integer, ? super String, Unit> function2);

    public abstract void tryAlertWhenClickBack(Function0<Unit> function0);

    public abstract void updateCustomDialogData(String str, boolean z, List<CustomDialogContentData> list, Function2<? super Integer, ? super String, Unit> function2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertBeforeUnloadConfigService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
