package com.bytedance.minigame.merge.appbase.service.protocol.device.manager;

import android.content.ClipData;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public interface IClipboardManager {
    void getClipboardData(SimpleDataFetchListener<String> simpleDataFetchListener, Function1<? super ClipData, Boolean> function1);

    void registerClipboardContentChangeListener(Function1<? super String, Unit> function1, boolean z);

    void setClipboardData(String str, SimpleOperateListener simpleOperateListener);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void getClipboardData$default(IClipboardManager iClipboardManager, SimpleDataFetchListener simpleDataFetchListener, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                iClipboardManager.getClipboardData(simpleDataFetchListener, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getClipboardData");
        }
    }
}
