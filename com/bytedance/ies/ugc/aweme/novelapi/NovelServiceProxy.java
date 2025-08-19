package com.bytedance.ies.ugc.aweme.novelapi;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class NovelServiceProxy {
    public static INovelService LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(75));

    public static INovelService LIZ() {
        boolean zCheckPluginInstalled = OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("m.l.novel");
        ALog.i("NOVEL", "getRealNovelService novel plugin cur installed=" + zCheckPluginInstalled);
        INovelService iNovelService = null;
        if (!zCheckPluginInstalled) {
            ALog.d("NOVEL", "novel plugin not install");
        } else {
            if (LIZ == null) {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ugc.aweme.novel.NovelServiceImpl").newInstance();
                    if (objNewInstance instanceof INovelService) {
                        iNovelService = (INovelService) objNewInstance;
                    }
                    LIZ = iNovelService;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.nov1.nov12", "grea1novser", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.d("NOVEL", "create novel service failed error = " + e);
                }
            }
            INovelService iNovelService2 = LIZ;
            if (iNovelService2 != null) {
                iNovelService2.init(AppContextManager.INSTANCE.getApplicationContext());
            }
            INovelService iNovelService3 = LIZ;
            if (iNovelService3 != null) {
                return iNovelService3;
            }
        }
        return (NovelServiceDummyImpl) LIZIZ.getValue();
    }
}
