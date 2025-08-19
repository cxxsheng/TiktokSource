package com.tt.miniapp.util;

import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ViewAttachObserver {
    public static final ViewAttachObserver INSTANCE = new ViewAttachObserver();

    public final void observe(final MiniAppContext appContext, View view, final String type) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.tt.miniapp.util.ViewAttachObserver.observe.1
            public Integer taskId;

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(final View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                final MiniAppContext miniAppContext = appContext;
                final String str = type;
                this.taskId = Integer.valueOf(BdpPool.postMain(5000L, new Runnable() { // from class: com.tt.miniapp.util.ViewAttachObserver$observe$1$onViewAttachedToWindow$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (v.isAttachedToWindow()) {
                            Event.Builder builder = Event.builder("mp_loading_view_over_time", miniAppContext, null, null);
                            final String str2 = str;
                            builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.util.ViewAttachObserver$observe$1$onViewAttachedToWindow$1.1
                                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                                public void lazyParams() {
                                    kv("type", str2);
                                }
                            });
                            builder.flush();
                        }
                    }
                }));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Integer num = this.taskId;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue());
                }
            }
        });
    }
}
