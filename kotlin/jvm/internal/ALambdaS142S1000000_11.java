package kotlin.jvm.internal;

import X.C483820IrR;
import X.C483960Irf;
import X.RunnableC475870Iec;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsworker.PathNonsupport;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.preload.ChainPreloader;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.process.manager.base.BindProcessInfo;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.share.ScreenShotShareManager;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS142S1000000_11 extends Lambda implements Function2 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1000000_11(String str, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return MiniAppSources.getFileDao(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getMainPkgInfoDepend()).loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0)).loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0)).loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached().loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return MiniAppFileManager.syncExtractFile(fileDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return PluginFileManager.LJII(fileDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PluginFileDao pluginFileDao = PluginSources.LIZJ.get(aLambdaS142S1000000_11.s0);
        if (pluginFileDao == null) {
            return null;
        }
        if (BdpTrace.ENABLE) {
            BdpTrace.appendTrace("return result from fileDao cache", null);
        }
        return pluginFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao pluginFileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pluginFileDao != null) {
            PluginSources.LIZJ.put(aLambdaS142S1000000_11.s0, pluginFileDao);
            return pluginFileDao;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao it = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        PluginSources.LIZJ.put(aLambdaS142S1000000_11.s0, it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data != 0) {
            HostProcessBridge.addMiniAppToFavoriteMiniAppList(aLambdaS142S1000000_11.s0);
            InnerHostProcessBridge.addToFavoriteSet(aLambdaS142S1000000_11.s0);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached().loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data != 0) {
            HostProcessBridge.removeMiniAppFromFavoriteMiniAppList(aLambdaS142S1000000_11.s0);
            InnerHostProcessBridge.removeFromFavoriteSet(aLambdaS142S1000000_11.s0);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data != 0) {
            HostProcessBridge.removeMiniAppFromFavoriteMiniAppList(aLambdaS142S1000000_11.s0);
            InnerHostProcessBridge.removeFromFavoriteSet(aLambdaS142S1000000_11.s0);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.loadAppConfig(aLambdaS142S1000000_11.s0).map(new ALambdaS948S0100000_11(fileDao, 233));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.asyncSdkInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.asyncSdkInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.asyncSdkInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(UnityWebGLResLoader.TAG, "prepare Resource success,");
        return aLambdaS142S1000000_11.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(UnityWebGLResLoader.TAG, "prepare Resource success,");
        return aLambdaS142S1000000_11.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return MiniAppFileManager.syncExtractFile(it, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return MiniAppFileManager.syncExtractFile(fileDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.loadAppConfig(aLambdaS142S1000000_11.s0).map(new ALambdaS948S0100000_11(fileDao, 474));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0)).loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return MiniAppFileManager.syncExtractFile(fileDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0)).loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached().loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BindProcessInfo info = (BindProcessInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(info, "info");
        PreloadRecordUtil.setRecordProcessId(aLambdaS142S1000000_11.s0, info.processId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.asyncSdkInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.cloudInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.asyncSdkInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPreloadTimelineUtil.asyncSdkInitSuc(aLambdaS142S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return Boolean.valueOf(LiveCastController.INSTANCE.isLiveCasting(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return PluginFileManager.LJII(fileDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PkgReader it = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.checkDirectoryOfPkgSync(aLambdaS142S1000000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao pluginDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pluginDao, "pluginDao");
        return PluginSources.LIZ(pluginDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao pluginDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pluginDao, "pluginDao");
        return PluginSources.LIZIZ(pluginDao, aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.getPkgReaderAndCached(fileDao.getMainPkgInfoDepend()).loadFileData(aLambdaS142S1000000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        List listEmptyList;
        Flow asList = (Flow) obj;
        AppConfig it = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(it, "it");
        PathConfig pathConfig = it.getPathConfig(aLambdaS142S1000000_11.s0);
        if (pathConfig == null || (listEmptyList = (List) pathConfig.LJIIJ.getValue()) == null) {
            listEmptyList = Collections.emptyList();
        }
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "it.getPathConfig(path)?.…tions.emptyList<String>()");
        return listEmptyList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data != 0) {
            final String str = aLambdaS142S1000000_11.s0;
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Ieb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C485620IuL.LIZLLL().handleMiniAppToFavoriteMiniAppList(str, 0);
                }
            });
            C483820IrR.LIZIZ().addToFavoriteSet(aLambdaS142S1000000_11.s0);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data != 0) {
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC475870Iec(aLambdaS142S1000000_11.s0));
            C483820IrR.LIZIZ().removeFromFavoriteSet(aLambdaS142S1000000_11.s0);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data != 0) {
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC475870Iec(aLambdaS142S1000000_11.s0));
            C483820IrR.LIZIZ().removeFromFavoriteSet(aLambdaS142S1000000_11.s0);
        }
        return param;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = fileDao.getPkgInfoDependByPageUrl(aLambdaS142S1000000_11.s0);
        ArrayList arrayList = new ArrayList();
        for (MiniAppPkgInfo miniAppPkgInfo : pkgInfoDependByPageUrl) {
            arrayList.add(fileDao.getPkgReaderAndCached(miniAppPkgInfo));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppSettingsHelper.updateSettings("init_main_process", true, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_app_init_on_main"));
        ScreenShotShareManager.INSTANCE.init(aLambdaS142S1000000_11.s0);
        ChainPreloader.preload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((AppConfig) it.getSecond()).isPagePathValid(aLambdaS142S1000000_11.s0)) {
            return null;
        }
        return new C483960Irf(1007, "not found plugin path!");
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) throws PathNonsupport {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        if (appConfig.LJFF(aLambdaS142S1000000_11.s0)) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path:");
        sb.append(aLambdaS142S1000000_11.s0);
        sb.append(" not support prelaunch");
        throw new PathNonsupport(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        List list;
        Flow append = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        PathConfig pathConfig = appConfig.getPathConfig(aLambdaS142S1000000_11.s0);
        if (pathConfig == null || (list = (List) pathConfig.LJIIJ.getValue()) == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        byte[][] result = (byte[][]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        byte[] bArr = result[0];
        if (bArr != null) {
            String str = new String(bArr, Charsets.UTF_8);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String pluginName = aLambdaS142S1000000_11.s0;
            Intrinsics.checkNotNullParameter(pluginName, "pluginName");
            AppConfig appConfig = new AppConfig(new JSONObject(str), null, pluginName, null);
            appConfig.LIZJ = jCurrentTimeMillis;
            appConfig.LIZLLL = System.currentTimeMillis();
            return appConfig;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadXPluginAppConfig:");
        sb.append(aLambdaS142S1000000_11.s0);
        sb.append(" reading plugin.config.json failed!");
        throw new Event(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS142S1000000_11 aLambdaS142S1000000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AppConfig it = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        String entryPath = aLambdaS142S1000000_11.s0;
        if (TextUtils.isEmpty(entryPath) && !TextUtils.isEmpty(it.getEntryPath())) {
            entryPath = it.getEntryPath();
        }
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) join.get("_file_dao_");
        join.put("_page_path_", entryPath);
        it.getPathConfig(entryPath);
        ArrayList arrayList = new ArrayList();
        if (miniAppFileDao != null) {
            MiniAppPkgInfo[] pkgInfoDependByPageUrl = miniAppFileDao.getPkgInfoDependByPageUrl(entryPath);
            for (MiniAppPkgInfo miniAppPkgInfo : pkgInfoDependByPageUrl) {
                arrayList.add(miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo));
            }
            MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
            if (miniAppMetaInfo.mixType == 2) {
                List<MiniAppPkgInfo> pkgList = miniAppMetaInfo.getPkgList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : pkgList) {
                    if (ArraysKt___ArraysKt.contains(NormalGameRuntimeCache.LIZIZ, ((MiniAppPkgInfo) obj3).root)) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(miniAppFileDao.getPkgReaderAndCached((MiniAppPkgInfo) it2.next()));
                }
                arrayList.addAll(arrayList3);
            }
        }
        return Chain.Companion.simple(arrayList);
    }
}
