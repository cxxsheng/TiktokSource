package com.bytedance.bdp.appbase.service.protocol.forebackground;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ForeBackgroundService extends ContextService<BdpAppContext> {

    /* loaded from: classes3.dex */
    public static class DefaultForeBackgroundListener implements ForeBackgroundListener {
        @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
        public void onBackground() {
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
        public void onBackgroundOverLimitTime() {
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
        public void onForeground() {
        }
    }

    public interface ForeBackgroundListener {
        void onBackground();

        void onBackgroundOverLimitTime();

        void onForeground();
    }

    public void enterForeground() {
    }

    public abstract boolean isBackground();

    public boolean isBackgroundOrGoingBackground() {
        return false;
    }

    public abstract boolean isStayBackgroundOverLimitTime();

    public void pauseBackgroundOverLimitTimeStrategy() {
    }

    public abstract void registerForeBackgroundListener(ForeBackgroundListener foreBackgroundListener);

    public void resumeBackgroundOverLimitTimeStrategy() {
    }

    public void setGoingBackground(boolean z) {
    }

    public void triggerActivityOnStop() {
    }

    public void unregisterAllForeBackgroundListener() {
    }

    public void unregisterForeBackgroundListener(ForeBackgroundListener foreBackgroundListener) {
        Intrinsics.checkNotNullParameter(foreBackgroundListener, "foreBackgroundListener");
    }

    public int[] enterBackground() {
        int[] iArr = new int[2];
        int i = 0;
        do {
            iArr[i] = 0;
            i++;
        } while (i < 2);
        return iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeBackgroundService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
