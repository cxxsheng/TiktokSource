package com.im.platform.aweme.editor;

import com.ss.android.ugc.aweme.im.service.service.IExternalVideoEditorConfigService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* loaded from: classes5.dex */
public final class ImVideoEditorConfigService implements IExternalVideoEditorConfigService {
    public static volatile ImVideoEditorConfigService LIZ;

    public static ImVideoEditorConfigService LIZIZ() {
        if (LIZ == null) {
            synchronized (ImVideoEditorConfigService.class) {
                if (LIZ == null) {
                    LIZ = new ImVideoEditorConfigService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalVideoEditorConfigService
    public final void LIZ() {
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9((Function1) new ALambdaS896S0100000_12(this, 91), 30));
    }
}
