package com.tt.miniapphost.bcauth;

import X.C488940Izh;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS18S2400000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class BCAuthHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public static final class Companion {
    }

    public BCAuthHelper(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final boolean shouldApplyBCAuth(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        SchemaInfo schemeInfo = this.appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && schemeInfo.getSandboxMode()) {
            return false;
        }
        return Intrinsics.areEqual(C488940Izh.LIZ(this.appContext, apiName), "logic_change");
    }

    public final void checkBCAuthForOpenId(String apiName, String str, final Function1<? super String, Unit> onSuccess, Function0<Unit> onAwemeIdIsNull, Function0<Unit> onAwemeIdNotExist, Function0<Unit> onAwemeIdNotSupport, Function1<? super ApiCallbackData, Unit> onCommonError) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onAwemeIdIsNull, "onAwemeIdIsNull");
        Intrinsics.checkNotNullParameter(onAwemeIdNotExist, "onAwemeIdNotExist");
        Intrinsics.checkNotNullParameter(onAwemeIdNotSupport, "onAwemeIdNotSupport");
        Intrinsics.checkNotNullParameter(onCommonError, "onCommonError");
        chekBCAuth(apiName, str, false, new Function4<String, String, Boolean, String, Unit>() { // from class: com.tt.miniapphost.bcauth.BCAuthHelper.checkBCAuthForOpenId.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, Boolean bool, String str4) {
                bool.booleanValue();
                onSuccess.invoke(str4);
                return Unit.INSTANCE;
            }
        }, onAwemeIdIsNull, onAwemeIdNotExist, onAwemeIdNotSupport, onCommonError, AFLambdaS307S0000000_11.get$arr$(650), AFLambdaS364S0000000_11.get$arr$(93));
    }

    public final void checkBCAuthForUidWithoutSuffixBackup(String apiName, String str, final Function2<? super String, ? super String, Unit> onSuccess, Function0<Unit> onAwemeIdIsNull, Function0<Unit> onAwemeIdNotExist, Function0<Unit> onAwemeIdNotSupport, Function1<? super ApiCallbackData, Unit> onCommonError) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onAwemeIdIsNull, "onAwemeIdIsNull");
        Intrinsics.checkNotNullParameter(onAwemeIdNotExist, "onAwemeIdNotExist");
        Intrinsics.checkNotNullParameter(onAwemeIdNotSupport, "onAwemeIdNotSupport");
        Intrinsics.checkNotNullParameter(onCommonError, "onCommonError");
        chekBCAuth(apiName, str, false, new Function4<String, String, Boolean, String, Unit>() { // from class: com.tt.miniapphost.bcauth.BCAuthHelper.checkBCAuthForUidWithoutSuffixBackup.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, Boolean bool, String str4) {
                bool.booleanValue();
                onSuccess.invoke(str2, str3);
                return Unit.INSTANCE;
            }
        }, onAwemeIdIsNull, onAwemeIdNotExist, onAwemeIdNotSupport, onCommonError, AFLambdaS307S0000000_11.get$arr$(650), AFLambdaS364S0000000_11.get$arr$(93));
    }

    public final void checkBCAuthForUidWithSuffixBackup(final String apiName, final String str, final Function4<? super String, ? super String, ? super Boolean, ? super String, Unit> onSuccess, Function0<Unit> onBackupUidIsNull, Function1<? super String, Unit> onBackupGetUidFail, Function0<Unit> onAwemeIdIsNull, Function0<Unit> onAwemeIdNotExist, Function0<Unit> onAwemeIdNotSupport, final Function1<? super ApiCallbackData, Unit> onCommonError) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onBackupUidIsNull, "onBackupUidIsNull");
        Intrinsics.checkNotNullParameter(onBackupGetUidFail, "onBackupGetUidFail");
        Intrinsics.checkNotNullParameter(onAwemeIdIsNull, "onAwemeIdIsNull");
        Intrinsics.checkNotNullParameter(onAwemeIdNotExist, "onAwemeIdNotExist");
        Intrinsics.checkNotNullParameter(onAwemeIdNotSupport, "onAwemeIdNotSupport");
        Intrinsics.checkNotNullParameter(onCommonError, "onCommonError");
        chekBCAuth(apiName, str, true, new Function4<String, String, Boolean, String, Unit>() { // from class: com.tt.miniapphost.bcauth.BCAuthHelper.checkBCAuthForUidWithSuffixBackup.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, Boolean bool, String str4) {
                String str5 = str2;
                String str6 = str3;
                boolean zBooleanValue = bool.booleanValue();
                String str7 = str4;
                if (str5 != null && !StringsKt__StringsKt.isBlank(str5) && str6 != null && !StringsKt__StringsKt.isBlank(str6) && !Intrinsics.areEqual(str5, "0")) {
                    onSuccess.invoke(str5, str6, Boolean.valueOf(zBooleanValue), str7);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("obtain data fail, applySuffixMeta:true, awemeId:");
                    sb.append(str);
                    BdpLogger.e("BCAuthHelper", StringBuilderCache.release(sb));
                    onCommonError.invoke(CallbackDataHelper.buildInternalError(apiName, "query user info fail"));
                }
                return Unit.INSTANCE;
            }
        }, onAwemeIdIsNull, onAwemeIdNotExist, onAwemeIdNotSupport, onCommonError, onBackupUidIsNull, onBackupGetUidFail);
    }

    private final void chekBCAuth(String str, String str2, boolean z, final Function4<? super String, ? super String, ? super Boolean, ? super String, Unit> function4, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function1<? super ApiCallbackData, Unit> function1, final Function0<Unit> function04, final Function1<? super String, Unit> function12) {
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            new BusinessCustomerAuthRequester(this.appContext).queryBCRelation(str, str2).map(new ALambdaS18S2400000_11(str, str2, (String) function4, (Function4<? super String, ? super String, ? super Boolean, ? super String, Unit>) function02, function03, (Function0<Unit>) function1, (Function1<? super ApiCallbackData, Unit>) 2)).start();
            return;
        }
        if (Intrinsics.areEqual(C488940Izh.LIZ(this.appContext, str), "logic_change")) {
            function0.invoke();
        } else if (z) {
            ((AwemeService) this.appContext.getService(AwemeService.class)).getFollowAwemeModel(new AwemeCallback() { // from class: com.tt.miniapphost.bcauth.BCAuthHelper.chekBCAuth.3
                @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeCallback
                public void onFailure(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    function12.invoke(msg);
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeCallback
                public void onSuccess(FollowAwemeModel awemeModel) {
                    Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                    if ((StringsKt__StringsKt.isBlank(awemeModel.getUid()) || Intrinsics.areEqual("0", awemeModel.getUid())) && StringsKt__StringsKt.isBlank(awemeModel.getSecUid())) {
                        function04.invoke();
                    } else {
                        function4.invoke(awemeModel.getUid(), awemeModel.getSecUid(), Boolean.valueOf(awemeModel.getHasFollowedCallback()), null);
                    }
                }
            });
        } else {
            function4.invoke(null, null, Boolean.FALSE, null);
        }
    }
}
