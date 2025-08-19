package com.ss.android.ugc.aweme.im.widget;

import X.C1849320y7D;
import X.C1866710yZG;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes37.dex */
public final class MonitorScrollListener extends RecyclerView.OnScrollListener {
    public final RecyclerView.OnScrollListener a;
    public final String b;
    public final String c;

    public MonitorScrollListener(RecyclerView.OnScrollListener originListener) {
        Intrinsics.checkNotNullParameter(originListener, "originListener");
        this.a = originListener;
        this.b = "";
        this.c = "";
        if (!ImAbChatRoomScrollOptimizeV1.LIZ()) {
            Throwable th = new Throwable();
            try {
                String fileName = th.getStackTrace()[2].getFileName();
                Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
                this.b = fileName;
                String methodName = th.getStackTrace()[2].getMethodName();
                Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
                this.c = methodName;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.mon30", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (ImAbChatRoomScrollOptimizeV1.LIZ()) {
            List<Long> list = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.CHAT_LIST_SCROLL_OBSERVE, new ALambdaS129S0201000_41(this, recyclerView, i, 8), null);
        } else {
            this.a.onScrollStateChanged(recyclerView, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(final RecyclerView recyclerView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (ImAbChatRoomScrollOptimizeV1.LIZ()) {
            List<Long> list = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.CHAT_LIST_SCROLL_OBSERVE, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.widget.MonitorScrollListener.onScrolled.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    MonitorScrollListener.this.a.onScrolled(recyclerView, i, i2);
                    return Unit.INSTANCE;
                }
            }, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a.onScrolled(recyclerView, i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        String str = this.b;
        String str2 = this.c;
        if (Random.Default.nextInt(1000) <= 0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(jCurrentTimeMillis2, "duration");
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
            c1849320y7D.LJJIFFI("method", str2);
            C1866710yZG.LJFF("im_scroll_monitor", c1849320y7D.builder());
        }
    }
}
