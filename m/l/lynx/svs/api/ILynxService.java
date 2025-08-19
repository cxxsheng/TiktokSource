package m.l.lynx.svs.api;

import android.app.Application;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.List;

/* loaded from: classes19.dex */
public interface ILynxService {

    /* loaded from: classes26.dex */
    public interface OnLynxInitialized {
        void onFailed(Throwable th);

        void onSuccess();
    }

    boolean LIZ();

    void LIZIZ(Application application, OnLynxInitialized onLynxInitialized);

    void LIZJ();

    List<Object> getBehaviors(ContextProviderFactory contextProviderFactory);

    List<Object> getLynxBehaviors();

    boolean isPluginLoaded();

    void onLynxViewCreated(Object obj);

    void warmClass();
}
