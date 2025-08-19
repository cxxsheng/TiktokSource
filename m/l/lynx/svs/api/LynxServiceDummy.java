package m.l.lynx.svs.api;

import android.app.Application;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;

/* loaded from: classes26.dex */
public final class LynxServiceDummy implements ILynxService {
    @Override // m.l.lynx.svs.api.ILynxService
    public final boolean LIZ() {
        return false;
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void LIZJ() {
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final boolean isPluginLoaded() {
        return false;
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void onLynxViewCreated(Object obj) {
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void warmClass() {
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final List<Object> getLynxBehaviors() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final List<Object> getBehaviors(ContextProviderFactory contextProviderFactory) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void LIZIZ(Application application, ILynxService.OnLynxInitialized onLynxInitialized) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (onLynxInitialized != null) {
            onLynxInitialized.onFailed(new RuntimeException("service is not ready"));
        }
    }
}
