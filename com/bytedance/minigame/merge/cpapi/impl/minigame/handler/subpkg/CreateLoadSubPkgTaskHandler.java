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
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskApiHandler;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS78S0301000_11;
import kotlin.jvm.internal.ALambdaS82S0301000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class CreateLoadSubPkgTaskHandler extends AbsCreateLoadSubPackageTaskApiHandler {
    public static final Companion Companion = new Companion();
    public static final String TAG = "createLoadSubPackageTask";
    public static final Object PARALLEL_LOCK = new Object();
    public static final AtomicInteger mTaskIdCalculator = new AtomicInteger(0);

    public static final class Companion {
        public final String getTAG() {
            return CreateLoadSubPkgTaskHandler.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateLoadSubPkgTaskHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskApiHandler
    public ApiCallbackData handleApi(AbsCreateLoadSubPackageTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (TextUtils.isEmpty(paramParser.name)) {
            ApiCallbackData apiCallbackDataCallbackInvalidParams = callbackInvalidParams();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataCallbackInvalidParams, "callbackInvalidParams()");
            return apiCallbackDataCallbackInvalidParams;
        }
        Application applicationContext = getContext().getApplicationContext();
        SchemaInfo schemeInfo = getContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            ApiCallbackData apiCallbackDataCallbackPkgNotFound = callbackPkgNotFound();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataCallbackPkgNotFound, "callbackPkgNotFound()");
            return apiCallbackDataCallbackPkgNotFound;
        }
        int andIncrement = mTaskIdCalculator.getAndIncrement();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(PARALLEL_LOCK, 5);
        chainCreate.join(new ALambdaS587S0200000_11(applicationContext, schemeInfo, BuildConfig.VERSION_CODE)).join(new ALambdaS78S0301000_11(paramParser, andIncrement, apiInvokeInfo, this, 2)).join(AFLambdaS424S0000000_11.get$arr$(119)).certain(new ALambdaS82S0301000_11(andIncrement, apiInvokeInfo, this, paramParser, 2)).start();
        AbsCreateLoadSubPackageTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateLoadSubPackageTaskApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.loadTaskId(Integer.valueOf(andIncrement));
        return buildOkResult(callbackParamBuilderCreate.build());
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
