package com.bytedance.im.core.search.split;

import X.InterfaceC559720LqZ;
import android.os.Handler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.FTSSearchModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FtsMsgUpdateHelper extends FtsSplitBaseDao {
    public final ConcurrentHashMap<String, String> a;
    public final Lazy b;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void i3() {
        if (this.a.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fts trigger msgs ");
            sb.append(this.a.size());
            logi(StringBuilderCache.release(sb));
            ((InterfaceC559720LqZ) getInstance(FTSSearchModel.class)).LLLLLZIL(null);
            this.a.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsMsgUpdateHelper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 95));
    }

    public final void h3(Message message) {
        Handler handler;
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.a.size() > 10) {
            logi("fts trigger insert ArriveMAX");
            i3();
            Handler handler2 = (Handler) this.b.getValue();
            if (handler2 != null) {
                QmiHandler.removeMessages2(handler2, 1);
                return;
            }
            return;
        }
        this.a.put(message.getUuid(), "");
        Handler handler3 = (Handler) this.b.getValue();
        if (handler3 == null || QmiHandler.hasMessages2(handler3, 1) || (handler = (Handler) this.b.getValue()) == null) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }
}
