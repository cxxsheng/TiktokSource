package com.bytedance.android.livesdkapi.floatview;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;

/* loaded from: classes16.dex */
public interface IInnerFloatWindowManager extends IService {
    boolean LJJJJLI();

    boolean LLJJI();

    boolean LLLLIIL();

    void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void dismissFloatWindow(long j, String str, boolean z);

    boolean floatWindowIsShowing();

    void hideFloatWindow();

    void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void showFloatWindow();

    public static final class DefaultImpls {
        public static /* synthetic */ void dismissFloatWindow$default(IInnerFloatWindowManager iInnerFloatWindowManager, long j, String str, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    j = 0;
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                if ((i & 4) != 0) {
                    z = true;
                }
                iInnerFloatWindowManager.dismissFloatWindow(j, str, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissFloatWindow");
        }
    }
}
