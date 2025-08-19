package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.SubPackageItem;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskSyncApiHandler;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class CreateLoadSubPkgTaskHandlerSync extends AbsCreateLoadSubPackageTaskSyncApiHandler {
    public static final Companion Companion = new Companion();
    public static final String TAG = "createLoadSubPackageTask";
    public static final Object PARALLEL_LOCK = new Object();
    public static final AtomicInteger mTaskIdCalculator = new AtomicInteger(0);

    public static final class Companion {
        public final String getTAG() {
            return CreateLoadSubPkgTaskHandlerSync.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateLoadSubPkgTaskHandlerSync(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskSyncApiHandler
    public ApiCallbackData handleApi(AbsCreateLoadSubPackageTaskSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (TextUtils.isEmpty(paramParser.name)) {
            ApiCallbackData apiCallbackDataBuildInvalidParams = buildInvalidParams();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidParams, "buildInvalidParams()");
            return apiCallbackDataBuildInvalidParams;
        }
        Application applicationContext = getContext().getApplicationContext();
        SchemaInfo schemeInfo = getContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            ApiCallbackData apiCallbackDataBuildPkgNotFound = buildPkgNotFound();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPkgNotFound, "buildPkgNotFound()");
            return apiCallbackDataBuildPkgNotFound;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(PARALLEL_LOCK, 5);
        ApiCallbackData apiCallbackData = (ApiCallbackData) chainCreate.join(new ALambdaS587S0200000_11(applicationContext, schemeInfo, 122)).join(new ALambdaS587S0200000_11(this, paramParser, 123)).join(AFLambdaS424S0000000_11.get$arr$(120)).certain(new ALambdaS998S0100000_11(this, 16)).start().get("result");
        if (apiCallbackData == null) {
            ApiCallbackData apiCallbackDataBuildInvalidParams2 = buildInvalidParams();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidParams2, "buildInvalidParams()");
            return apiCallbackDataBuildInvalidParams2;
        }
        return apiCallbackData;
    }

    public final String matchRoot(String str, AppConfig appConfig) {
        String strRelease;
        boolean z = true;
        if (DebugUtil.DEBUG) {
            BdpLogger.d(TAG, "matchRootRaw", str);
        }
        if (str.length() != 0) {
            z = false;
        }
        if (z) {
            return null;
        }
        List<SubPackageItem> subPackageConfigList = appConfig.getSubPackageConfigList();
        for (SubPackageItem subPackageItem : subPackageConfigList) {
            if (Intrinsics.areEqual(str, subPackageItem.getName())) {
                return subPackageItem.getRoot();
            }
        }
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
                return subPackageItem2.getRoot();
            }
        }
        return null;
    }
}
