package com.ss.android.ugc.aweme.search.intermediate;

import X.C1169710gR4;
import X.C1181130gjU;
import X.C1532150pre;
import X.InterfaceC1169700gR3;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PoiLifeSearchIntermediateLynxHelper implements InterfaceC1169700gR3 {
    public static final PoiLifeSearchIntermediateLynxHelper LIZ = new PoiLifeSearchIntermediateLynxHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(770));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(769));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
    public static C1169710gR4 LJ;
    public static volatile boolean LJFF;

    @Override // X.InterfaceC1169700gR3
    public final C1169710gR4 LIZIZ() {
        return LJ;
    }

    @Override // X.InterfaceC1169700gR3
    public final void LIZ() {
        Object objCreateFailure;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String absolutePath;
        String str;
        String str2;
        if (!LJFF) {
            LJFF = true;
            BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
            try {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.int7.poi139", "butembun", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) != null && (str = (String) LIZJ.getValue()) != null && (str2 = (String) LIZLLL.getValue()) != null) {
                File file = new File(absolutePath, "offlineX");
                String strLIZ = C1532150pre.LJ.LIZ();
                String channelPath = ResLoadUtils.getChannelPath(file, strLIZ, str);
                C1169710gR4 c1169710gR4 = LJ;
                if (c1169710gR4 == null || !Intrinsics.areEqual(channelPath, c1169710gR4.LIZIZ)) {
                    File file2 = new File(channelPath + '/' + str2);
                    if (file2.exists() && !file2.isDirectory()) {
                        TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(FilesKt__FileReadWriteKt.readBytes(file2));
                        String strValueOf = String.valueOf(ResLoadUtils.getLatestChannelVersion(file, strLIZ, str));
                        if (templateBundleFromTemplate.isValid()) {
                            Intrinsics.checkNotNull(templateBundleFromTemplate);
                            Intrinsics.checkNotNull(channelPath);
                            LJ = new C1169710gR4(templateBundleFromTemplate, channelPath, strValueOf);
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("action_type", "decode_error");
                            jSONObject.put("error_msg", templateBundleFromTemplate.getErrorMessage());
                            jSONObject.put("page_type", "poi");
                            jSONObject.put("fe_type", "android");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_transfer", jSONObject, "com.ss.android.ugc.aweme.search.intermediate.PoiLifeSearchIntermediateLynxHelper", "com.ss.android.ugc.aweme.search.intermediate.PoiLifeSearchIntermediateLynxHelper", "buildTemplateBundle", "()V", "0");
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1181130gjU.LIZIZ("SearchTransfer", "buildTemplateBundle failed", thM1869exceptionOrNullimpl);
                }
            }
            LJFF = false;
        }
    }
}
