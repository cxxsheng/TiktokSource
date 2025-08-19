package kotlin.jvm.internal;

import X.C472890IZo;
import X.C472940IZt;
import X.C478390Iig;
import X.C478400Iih;
import android.content.SharedPreferences;
import android.widget.LinearLayout;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.SubPackageItem;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandler;
import com.tt.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.report.usability.communication.ExtendInfoMessenger;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public class ALambdaS78S0301000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS78S0301000_11 aLambdaS78S0301000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        final AbsCreateLoadSubPackageTaskApiHandler.ParamParser paramParser = (AbsCreateLoadSubPackageTaskApiHandler.ParamParser) aLambdaS78S0301000_11.l1;
        final int i = aLambdaS78S0301000_11.i3;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS78S0301000_11.l0;
        final CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler = (CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2;
        join.put("__PkgLoadProcessCallback", new PkgLoadProcessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandler$handleApi$2$1
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback
            public void progress(long j, long j2, PkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate = OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder.create();
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.state("progressUpdate");
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.name(paramParser.name);
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.progress(Integer.valueOf(Math.max(0, (int) Math.min(100.0f, (j2 / j) * 100))));
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.totalBytesWritten(Long.valueOf(j2));
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.totalBytesExpectedToWrite(Long.valueOf(j));
                onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.loadTaskId(Integer.valueOf(i));
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onLoadSubPackageTaskStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
                apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(createLoadSubPkgTaskHandler.getCurrentApiRuntime(), "onLoadSubPackageTaskStateChange", bdpCpApiInvokeParamBuild).build());
            }
        });
        return fileDao.loadAppConfig("").map(new ALambdaS331S0300000_11((CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2, (AbsCreateLoadSubPackageTaskApiHandler.ParamParser) aLambdaS78S0301000_11.l1, fileDao, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS78S0301000_11 aLambdaS78S0301000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((ExtendInfoMessenger) aLambdaS78S0301000_11.l2).pageLatches.put(Integer.valueOf(aLambdaS78S0301000_11.i3), new ExtendInfoMessenger.BlankErrorLatch((AbsentValue) aLambdaS78S0301000_11.l0, (AbsentValue) aLambdaS78S0301000_11.l1));
        ((ExtendInfoMessenger) aLambdaS78S0301000_11.l2).fetchMessageFromWebView(aLambdaS78S0301000_11.i3);
        ((ExtendInfoMessenger) aLambdaS78S0301000_11.l2).fetchMessageFromJsc(aLambdaS78S0301000_11.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0301000_11 aLambdaS78S0301000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        final C472940IZt c472940IZt = (C472940IZt) aLambdaS78S0301000_11.l1;
        final int i = aLambdaS78S0301000_11.i3;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS78S0301000_11.l0;
        final com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler = (com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2;
        join.put("__PkgLoadProcessCallback", new PkgLoadProcessCallback() { // from class: X.0IaL
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback
            public final void progress(long j, long j2, PkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                C473230IaM c473230IaM = new C473230IaM();
                c473230IaM.LIZ.put("state", "progressUpdate");
                c473230IaM.LIZ.put("name", c472940IZt.LIZIZ);
                c473230IaM.LIZ.put("progress", Integer.valueOf(Math.max(0, (int) Math.min(100.0f, (j2 / j) * 100))));
                c473230IaM.LIZ.put("totalBytesWritten", Long.valueOf(j2));
                c473230IaM.LIZ.put("totalBytesExpectedToWrite", Long.valueOf(j));
                c473230IaM.LIZ.put("loadTaskId", Integer.valueOf(i));
                apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(createLoadSubPkgTaskHandler.getCurrentApiRuntime(), "onLoadSubPackageTaskStateChange", new BdpCpApiInvokeParam(c473230IaM.LIZ)).build());
            }
        });
        return fileDao.loadAppConfig("").map(new ALambdaS78S0301000_11((com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2, (C472940IZt) aLambdaS78S0301000_11.l1, fileDao, aLambdaS78S0301000_11.i3, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0301000_11 aLambdaS78S0301000_11, Object obj, Object obj2) throws CancelEvent {
        String strRelease;
        Flow map = (Flow) obj;
        AppConfig it = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler = (com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2;
        String str = ((C472940IZt) aLambdaS78S0301000_11.l1).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.name");
        createLoadSubPkgTaskHandler.getClass();
        boolean z = true;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("createLoadSubPackageTask", "matchRootRaw", str);
        }
        if (str.length() != 0) {
            z = false;
        }
        String root = null;
        if (!z) {
            List<SubPackageItem> subPackageConfigList = it.getSubPackageConfigList();
            Iterator<T> it2 = subPackageConfigList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    SubPackageItem subPackageItem = (SubPackageItem) it2.next();
                    if (Intrinsics.areEqual(str, subPackageItem.getName())) {
                        root = subPackageItem.getRoot();
                        break;
                    }
                } else {
                    if (StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
                        strRelease = str;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append('/');
                        strRelease = StringBuilderCache.release(sb);
                    }
                    for (SubPackageItem subPackageItem2 : subPackageConfigList) {
                        if (Intrinsics.areEqual(str, subPackageItem2.getRoot()) || Intrinsics.areEqual(strRelease, subPackageItem2.getRoot())) {
                            root = subPackageItem2.getRoot();
                            break;
                        }
                    }
                }
            }
        }
        if (root != null) {
            for (MiniAppPkgInfo miniAppPkgInfo : ((MiniAppFileDao) aLambdaS78S0301000_11.l0).getPkgInfoDependByPageUrl(root)) {
                if (Intrinsics.areEqual(miniAppPkgInfo.root, root)) {
                    com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler2 = (com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2;
                    C472890IZo c472890IZo = new C472890IZo();
                    c472890IZo.LIZ.put("loadTaskId", Integer.valueOf(aLambdaS78S0301000_11.i3));
                    createLoadSubPkgTaskHandler2.callbackOk(c472890IZo.LIZ);
                    return ((MiniAppFileDao) aLambdaS78S0301000_11.l0).getPkgReaderAndCached(miniAppPkgInfo);
                }
            }
            ((com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2).LIZ();
            throw new CancelEvent("not_found");
        }
        ((com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler) aLambdaS78S0301000_11.l2).LIZ();
        throw new CancelEvent("not_found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS78S0301000_11 aLambdaS78S0301000_11, Object obj, Object obj2) {
        C478400Iih c478400Iih;
        SharedPreferences.Editor editorEdit;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478390Iig c478390Iig = (C478390Iig) param.data;
        if (c478390Iig != null) {
            c478400Iih = c478390Iig.LIZ;
        } else {
            c478400Iih = null;
        }
        boolean z = false;
        if (c478400Iih != null) {
            if (c478400Iih.LIZ != 0) {
                SharedPreferences sp = ((PermissionSettingActivity) aLambdaS78S0301000_11.l2).getSp();
                if (sp != null && (editorEdit = sp.edit()) != null) {
                    if (c478400Iih.LIZ == 1) {
                        z = true;
                    }
                    SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean("lifeService.address", z);
                    if (editorPutBoolean != null) {
                        editorPutBoolean.commit();
                    }
                }
                BdpPool.postMain(new ALambdaS60S0301000_11((PermissionSettingActivity) aLambdaS78S0301000_11.l2, (LinearLayout) aLambdaS78S0301000_11.l1, (PermissionSettingActivity.Companion.PermissionData) aLambdaS78S0301000_11.l0, aLambdaS78S0301000_11.i3, 5));
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("query address auth info fail, errMsg:");
            sb.append(param.errInfo.msg);
            sb.append(", errCode:");
            sb.append(param.errInfo.errCode);
            BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0301000_11(com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler, C472940IZt c472940IZt, MiniAppFileDao miniAppFileDao, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = createLoadSubPkgTaskHandler;
        this.l1 = c472940IZt;
        this.l0 = miniAppFileDao;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS78S0301000_11(ExtendInfoMessenger extendInfoMessenger, ExtendInfoMessenger extendInfoMessenger2, int i, AbsentValue<Unit> absentValue, AbsentValue<Unit> absentValue2) {
        super(2);
        this.$t = absentValue2;
        this.l2 = extendInfoMessenger;
        this.i3 = extendInfoMessenger2;
        this.l0 = i;
        this.l1 = absentValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0301000_11(PermissionSettingActivity permissionSettingActivity, LinearLayout linearLayout, PermissionSettingActivity.Companion.PermissionData permissionData, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l2 = permissionSettingActivity;
        this.l1 = linearLayout;
        this.l0 = permissionData;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0301000_11(C472940IZt c472940IZt, int i, ApiInvokeInfo apiInvokeInfo, com.bytedance.bdp.app.interactgame.biz.api.CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = c472940IZt;
        this.i3 = i;
        this.l0 = apiInvokeInfo;
        this.l2 = createLoadSubPkgTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0301000_11(AbsCreateLoadSubPackageTaskApiHandler.ParamParser paramParser, int i, ApiInvokeInfo apiInvokeInfo, CreateLoadSubPkgTaskHandler createLoadSubPkgTaskHandler, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = paramParser;
        this.i3 = i;
        this.l0 = apiInvokeInfo;
        this.l2 = createLoadSubPkgTaskHandler;
    }
}
