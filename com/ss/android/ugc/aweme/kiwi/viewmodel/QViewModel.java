package com.ss.android.ugc.aweme.kiwi.viewmodel;

import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class QViewModel extends ViewModel {
    public final Map<String, Object> mBagOfTags = new HashMap();
    public volatile boolean mCleared;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.mCleared = true;
        synchronized (this.mBagOfTags) {
            Iterator<Object> it = this.mBagOfTags.values().iterator();
            while (it.hasNext()) {
                close(it.next());
            }
        }
    }

    private final void close(Object obj) throws IOException {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.vie1.qvi", "clo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public <T> T getTag(String key) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.mBagOfTags) {
            t2 = (T) this.mBagOfTags.get(key);
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T setTagIfAbsent(String key, T t2) throws IOException {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.mBagOfTags) {
            obj = this.mBagOfTags.get(key);
            if (obj == 0) {
                Map<String, Object> map = this.mBagOfTags;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Any");
                map.put(key, t2);
            }
        }
        if (obj != 0) {
            t2 = obj;
        }
        if (this.mCleared) {
            close(t2);
        }
        return t2;
    }
}
