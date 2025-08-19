package kotlinx.coroutines.android;

import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.List;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.MainDispatcherFactory;

/* loaded from: classes6.dex */
public final class AndroidDispatcherFactory implements MainDispatcherFactory {
    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public int getLoadPriority() {
        return 1073741823;
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public MainCoroutineDispatcher createDispatcher(List<? extends MainDispatcherFactory> list) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
            return new HandlerContext(HandlerDispatcherKt.asHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
