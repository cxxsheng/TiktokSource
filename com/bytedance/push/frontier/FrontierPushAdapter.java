package com.bytedance.push.frontier;

import X.C0HAY;
import X.C0HZ3;
import X.C0HZS;
import X.C449430Hd4;
import X.C449470Hd8;
import X.InterfaceC449160Hcd;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.push.third.PushChannelHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public class FrontierPushAdapter implements C0HZS {
    public static int FRONTIER_PUSH = -1;

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        return true;
    }

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getFrontierPush() {
        if (FRONTIER_PUSH == -1) {
            FRONTIER_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(FrontierPushAdapter.class.getName());
        }
        return FRONTIER_PUSH;
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        C449430Hd4 c449430Hd4LIZ = C449430Hd4.LIZ(context);
        c449430Hd4LIZ.LJ = false;
        if (c449430Hd4LIZ.LIZ.get() != null) {
            c449430Hd4LIZ.LIZ.get().LIZ();
        }
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        if (i != getFrontierPush()) {
            return false;
        }
        C449430Hd4 c449430Hd4LIZ = C449430Hd4.LIZ(context);
        c449430Hd4LIZ.getClass();
        c449430Hd4LIZ.LIZJ = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getFrontierMode();
        InterfaceC449160Hcd frontierService = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getFrontierService();
        if (frontierService != null) {
            AtomicReference<InterfaceC449160Hcd> atomicReference = c449430Hd4LIZ.LIZ;
            while (!atomicReference.compareAndSet(null, frontierService) && atomicReference.get() == null) {
            }
        }
        FrontierStrategy frontierStrategy = c449430Hd4LIZ.LIZJ;
        if (frontierStrategy == FrontierStrategy.STRATEGY_NOT_USE) {
            return false;
        }
        if ((frontierStrategy != FrontierStrategy.STRATEGY_USE_HOST || c449430Hd4LIZ.LIZ.get() == null) && c449430Hd4LIZ.LIZJ != FrontierStrategy.STRATEGY_USE_SDK) {
            return false;
        }
        return true;
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        C449430Hd4 c449430Hd4LIZ = C449430Hd4.LIZ(context);
        c449430Hd4LIZ.getClass();
        String sessionId = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getSessionId();
        if (!TextUtils.isEmpty(sessionId)) {
            c449430Hd4LIZ.LIZLLL = sessionId;
        }
        if (c449430Hd4LIZ.LIZJ == FrontierStrategy.STRATEGY_USE_SDK) {
            AtomicReference<InterfaceC449160Hcd> atomicReference = c449430Hd4LIZ.LIZ;
            Context context2 = c449430Hd4LIZ.LIZIZ;
            String str = c449430Hd4LIZ.LIZLLL;
            if (C449470Hd8.LJ == null) {
                synchronized (C449470Hd8.class) {
                    if (C449470Hd8.LJ == null) {
                        C449470Hd8.LJ = new C449470Hd8(context2, str);
                    }
                }
            }
            atomicReference.set(C449470Hd8.LJ);
        }
        InterfaceC449160Hcd interfaceC449160Hcd = c449430Hd4LIZ.LIZ.get();
        if (interfaceC449160Hcd != null) {
            c449430Hd4LIZ.LJ = true;
            interfaceC449160Hcd.LIZIZ(c449430Hd4LIZ);
            C0HZ3.LJIIZILJ().LJIILL(i);
            return;
        }
        C0HZ3.LJIIZILJ().LJIJ(i, 104, GeckoXAdapter.INVALID_BUCKET_ID, "register frontier push failed");
    }
}
