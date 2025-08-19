package com.bytedance.minigame.merge.app.miniapp.core;

import O.O;
import X.C486560Ivr;
import X.C486570Ivs;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletIpcProviderImpl;
import com.bytedance.minigame.merge.appbase.account.AccountInfoIpcProviderImpl;
import com.bytedance.minigame.merge.appbase.base.event.CallHostEventImpl;
import com.bytedance.minigame.merge.appbase.base.info.CallHostInfoImpl;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProviderImpl;
import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl;
import com.minigame.merge.miniapphost.hostmethod.BdpHostMethodIpcProviderImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppIpc {
    public static final MiniAppIpc INSTANCE = new MiniAppIpc();
    public static final AtomicBoolean hasInitMain = new AtomicBoolean(false);

    public final boolean checkProcessCommunicationPermission() {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hostApplication.getPackageName());
        sb.append(".miniapp.PROCESS_COMMUNICATION");
        if (hostApplication.checkCallingOrSelfPermission(StringBuilderCache.release(sb)) == 0) {
            return true;
        }
        return false;
    }

    public final String getProcessCommunicationPermission() {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (!checkProcessCommunicationPermission()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hostApplication.getPackageName());
        sb.append(".miniapp.PROCESS_COMMUNICATION");
        return StringBuilderCache.release(sb);
    }

    private final List<IpcInterface> getCustomAndFlavorObjects() {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("all = \nMainInnerIpcProviderImpl \nMainCustomIpcProviderImpl \nAccountInfoIpcProviderImpl \nCallHostInfoImpl \nCallHostEventImpl \nBdpHostMethodIpcProviderImpl \nBdpBulletIpcProviderImpl \n");
        arrayList.add(new MainInnerIpcProviderImpl());
        arrayList.add(new MainCustomIpcProviderImpl());
        arrayList.add(new AccountInfoIpcProviderImpl());
        arrayList.add(new CallHostInfoImpl());
        arrayList.add(new CallHostEventImpl());
        arrayList.add(new BdpHostMethodIpcProviderImpl());
        arrayList.add(new BdpBulletIpcProviderImpl());
        Object objCreateObjFromClassName = createObjFromClassName("com.minigame.merge.miniapphost.ad.ipc.AdIpcProviderImpl");
        if (objCreateObjFromClassName instanceof IpcInterface) {
            arrayList.add(objCreateObjFromClassName);
            sb.append("adIpcProviderImpl \n");
        }
        Object objCreateObjFromClassName2 = createObjFromClassName("com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProviderImpl");
        if (objCreateObjFromClassName2 instanceof IpcInterface) {
            arrayList.add(objCreateObjFromClassName2);
            sb.append("gameIpcProviderImpl \n");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("advance register ipcProvider list ");
        sb2.append((Object) sb);
        sb2.append(", actualSize = ");
        sb2.append(arrayList.size());
        BdpLogger.i("MGL_MiniAppIpc", StringBuilderCache.release(sb2));
        return arrayList;
    }

    private final Object createObjFromClassName(String str) {
        String strC = O.C("create new instance of class '", str, "' catch error");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.min49", "cobjfclana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("MGL_MiniAppIpc", strC, e);
            return null;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.m.co.min49", "cobjfclana", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            BdpLogger.e("MGL_MiniAppIpc", strC, e2);
            return null;
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.mi.me.ap.m.co.min49", "cobjfclana", "java/lang/InstantiationException", ProfileManager.VERSION);
            BdpLogger.e("MGL_MiniAppIpc", strC, e3);
            return null;
        }
    }

    public final void init(boolean z, Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        registerIpc(z, application);
    }

    private final void registerIpc(boolean z, Context context) {
        if (!hasInitMain.compareAndSet(false, true)) {
            return;
        }
        if (z) {
            Intent intent = new Intent();
            intent.setClassName(context.getPackageName(), MainDefaultIpcService.class.getName());
            intent.setPackage(context.getPackageName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
        }
        List<IpcInterface> customAndFlavorObjects = getCustomAndFlavorObjects();
        if (z) {
            BdpLogger.i("MGL_MiniAppIpc", " registerIpc bdpIpcService.registerToHolder ");
            BaseInvCallerUtil.getIpcDelegate().registerToHolder(customAndFlavorObjects);
        } else {
            final C486570Ivs c486570Ivs = C486560Ivr.LIZ;
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniAppIpc.registerIpc.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c486570Ivs.LIZIZ.bind();
                }
            });
        }
    }
}
