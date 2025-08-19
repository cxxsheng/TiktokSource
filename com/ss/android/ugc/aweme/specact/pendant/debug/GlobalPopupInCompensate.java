package com.ss.android.ugc.aweme.specact.pendant.debug;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class GlobalPopupInCompensate implements UgDebugTextInfoViewProvider {
    public static volatile GlobalPopupInCompensate LIZ;

    public static GlobalPopupInCompensate LIZ() {
        if (LIZ == null) {
            synchronized (GlobalPopupInCompensate.class) {
                if (LIZ == null) {
                    LIZ = new GlobalPopupInCompensate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "全局弹窗是否处于补偿中";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "global_popup";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String infoText() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否在弹窗补偿中：");
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        Disposable disposable = GlobalPopupManager.LJFF;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        return StringBuilderCache.release(sb);
    }
}
