package com.ss.android.ugc.aweme.welfare;

import X.C1104190ejO;
import X.C1106510en8;
import X.InterfaceC1102410egW;
import X.InterfaceC1104090ejE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskLifecycleHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WelfareSunlightViewDelegate implements InterfaceC1104090ejE {
    public static final C1104190ejO Companion = new Object() { // from class: X.0ejO
    };

    @Override // X.InterfaceC1104090ejE
    public void onTriggerDateUpdate(Object obj) {
    }

    @Override // X.InterfaceC1104090ejE
    public void onEnterScene() {
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "delegate enter scene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onExitScene() {
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "delegate exit create");
    }

    @Override // X.InterfaceC1104090ejE
    public void onFinish() {
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "delegate finish");
    }

    @Override // X.InterfaceC1104090ejE
    public void onPause() {
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "delegate pause");
    }

    @Override // X.InterfaceC1104090ejE
    public void onStart() {
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "delegate start");
    }

    @Override // X.InterfaceC1104090ejE
    public void onCreate(final InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "delegate create");
        if (task.LIZJ()) {
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0eil
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "from cache make error");
                    VideoTaskLifecycleHelper videoTaskLifecycleHelper = VideoTaskLifecycleHelper.LIZ;
                    InterfaceC1102410egW interfaceC1102410egW = task;
                    videoTaskLifecycleHelper.getClass();
                    VideoTaskLifecycleHelper.LIZ(interfaceC1102410egW, "not need cache");
                }
            });
        }
    }

    @Override // X.InterfaceC1104090ejE
    public void onUpdateProgress(final long j, final long j2) {
        CampaignLogger.INSTANCE.i("WelfareSunlightBottomManager", "progress update");
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.welfare.WelfareSunlightViewDelegate.onUpdateProgress.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long j3 = j;
                long j4 = j2;
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("passTime: ");
                sb.append(j3);
                sb.append(" , totalTime: ");
                sb.append(j4);
                campaignLogger.i("WelfareTaskManager", StringBuilderCache.release(sb));
                long j5 = 1000;
                int i = (int) ((WelfareSunlightTaskManager.LJI * (j4 / j5)) + ((j4 - j3) / j5));
                if (i != WelfareSunlightTaskManager.LJ) {
                    WelfareSunlightTaskManager.LJ = i;
                    C1106510en8 c1106510en8 = WelfareSunlightTaskManager.LIZIZ.get("WelfareSunlightBottomView");
                    if (c1106510en8 != null) {
                        c1106510en8.LJJIII(WelfareSunlightTaskManager.LJ, "watch_time");
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
