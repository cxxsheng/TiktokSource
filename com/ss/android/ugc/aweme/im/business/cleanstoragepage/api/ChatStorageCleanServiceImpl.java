package com.ss.android.ugc.aweme.im.business.cleanstoragepage.api;

import X.C1854550yFe;
import X.C568800MCl;
import X.C580650MjE;
import Y.ACallableS390S0100000_2;
import Y.AContinuationS296S0200000_2;
import android.content.Context;
import android.content.Intent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanExp;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanSetting;
import com.ss.android.ugc.aweme.im.abtest.ImCleanStorageTimeoutSetting;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.ALambdaS79S0200100_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class ChatStorageCleanServiceImpl implements IChatStorageService {
    public static volatile ChatStorageCleanServiceImpl LIZJ;
    public C580650MjE LIZIZ;

    public static ChatStorageCleanServiceImpl LJII() {
        if (LIZJ == null) {
            synchronized (ChatStorageCleanServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new ChatStorageCleanServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final C580650MjE LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final String LIZJ() {
        String strLIZIZ = ImChatStorageCleanSetting.LIZIZ().LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final boolean LIZLLL() {
        return ((Boolean) ImChatStorageCleanExp.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final String LJI() {
        String strLIZJ = ImChatStorageCleanSetting.LIZIZ().LIZJ();
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final void LJ() {
        if (((Boolean) ImChatStorageCleanExp.LIZIZ.getValue()).booleanValue()) {
            this.LIZIZ = null;
            System.gc();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final long LIZ() throws InterruptedException {
        if (!((Boolean) ImChatStorageCleanExp.LIZIZ.getValue()).booleanValue()) {
            return 0L;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new C580650MjE();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Ref.LongRef longRef = new Ref.LongRef();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
                IMLog2.LJIIJ(iMModuleTag, "lock init", null);
                if (!C568800MCl.LJFF()) {
                    IMLog2.LJIIJ(iMModuleTag, "start getCanDeleteSize in spi", null);
                    C580650MjE c580650MjE = this.LIZIZ;
                    if (c580650MjE != null) {
                        c580650MjE.LIZ(new ALambdaS31S0100100_2(jCurrentTimeMillis, countDownLatch, 7), new ALambdaS79S0200100_2(longRef, countDownLatch, jCurrentTimeMillis, 1));
                    }
                    countDownLatch.await(((Number) ImCleanStorageTimeoutSetting.LIZIZ.getValue()).longValue(), TimeUnit.MILLISECONDS);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("return size ");
                    sb.append(longRef.element);
                    sb.append(" duration ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return longRef.element;
                }
                IMLog2.LJIIJ(iMModuleTag, "in main thread call", null);
                throw new RuntimeException("getCanDeleteSize can not run main thread");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cleanstoragepage.api.ChatStorageCleanServiceImpl", "firstCalculator", "java/lang/Exception", ProfileManager.VERSION);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                e.getMessage();
                C1854550yFe.LJJJJJL(jCurrentTimeMillis2, 0L, 0L, false);
                IMModuleTag iMModuleTag2 = IMModuleTag.CLEAR_CHAT_STORAGE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCanDeleteSize error ");
                sb2.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                return 0L;
            }
        }
        Ref.LongRef longRef2 = new Ref.LongRef();
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        IMModuleTag iMModuleTag3 = IMModuleTag.CLEAR_CHAT_STORAGE;
        IMLog2.LJIIJ(iMModuleTag3, "do storage size cached", null);
        C580650MjE c580650MjE2 = this.LIZIZ;
        if (c580650MjE2 != null) {
            Task.callInBackground(new ACallableS390S0100000_2(c580650MjE2, 5)).continueWith(new AContinuationS296S0200000_2(new ALambdaS580S0200000_2(longRef2, countDownLatch2, 4), c580650MjE2, 3), Task.UI_THREAD_EXECUTOR);
        }
        countDownLatch2.await();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("totalSize is ");
        sb3.append(longRef2.element);
        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
        return longRef2.element;
    }

    @Override // com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService
    public final void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) ChatCleanStorageActivity.class));
    }
}
