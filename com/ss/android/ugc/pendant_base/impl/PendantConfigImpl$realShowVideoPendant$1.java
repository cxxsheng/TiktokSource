package com.ss.android.ugc.pendant_base.impl;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantConfigImpl$realShowVideoPendant$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PendantConfigImpl a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ Function0<String> c;
    public final /* synthetic */ IGoldBoosterService d;

    public PendantConfigImpl$realShowVideoPendant$1(ViewGroup viewGroup, IGoldBoosterService iGoldBoosterService, PendantConfigImpl pendantConfigImpl, Function0 function0) {
        this.a = pendantConfigImpl;
        this.b = viewGroup;
        this.c = function0;
        this.d = iGoldBoosterService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final PendantConfigImpl pendantConfigImpl = this.a;
        final ViewGroup viewGroup = this.b;
        Function0<String> function0 = this.c;
        final IGoldBoosterService iGoldBoosterService = this.d;
        pendantConfigImpl.showVideoPendantWithDefaultConfig(viewGroup, function0, new Function2<ViewGroup, View, Unit>() { // from class: com.ss.android.ugc.pendant_base.impl.PendantConfigImpl$realShowVideoPendant$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup2, View view) {
                final ViewGroup container = viewGroup2;
                final View view2 = view;
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(view2, "view");
                PendantConfigImpl pendantConfigImpl2 = pendantConfigImpl;
                final ViewGroup viewGroup3 = viewGroup;
                final IGoldBoosterService iGoldBoosterService2 = iGoldBoosterService;
                pendantConfigImpl2.getClass();
                ALog.d("PendantConfigImpl", "sub thread trigger pendant view preCreate end");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03o1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (container.getParent() == null && view2.getParent() == null) {
                            container.addView(view2, -2, -2);
                            viewGroup3.addView(container, -1, -1);
                            ALog.d("PendantConfigImpl", "main thread trigger pendant view preCreate end");
                            iGoldBoosterService2.startRunningNormalTask();
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error container exception:");
                        sb.append(container.getContext());
                        sb.append(", error view exception:");
                        sb.append(view2.getContext());
                        ALog.d("PendantConfigImpl", StringBuilderCache.release(sb));
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
