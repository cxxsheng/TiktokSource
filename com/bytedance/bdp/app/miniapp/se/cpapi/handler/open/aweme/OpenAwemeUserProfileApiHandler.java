package com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme;

import X.AbstractC1805070wxq;
import X.C1805080wxr;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.OpenAwemeUserProfileApiHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenAwemeUserProfileApiHandler extends AbstractC1805070wxq {
    public final IApiRuntime LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAwemeUserProfileApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = sandboxAppApiRuntime;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 111));
    }

    @Override // X.AbstractC1805070wxq
    public final void LIZ(C1805080wxr paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((AwemeService) this.LIZJ.getValue()).hasAwemeDepend()) {
            callbackFeatureNotSupport();
            return;
        }
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new BCAuthHelper(context).checkBCAuthForUidWithSuffixBackup(getApiName(), paramParser.LIZ, new Function4<String, String, Boolean, String, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.OpenAwemeUserProfileApiHandler$handleApi$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Boolean bool, String str3) {
                String uid = str;
                String secUid = str2;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                final OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = this.this$0;
                if (!((AwemeService) openAwemeUserProfileApiHandler.LIZJ.getValue()).hasLogin()) {
                    openAwemeUserProfileApiHandler.callbackHostNotLoginError();
                } else {
                    Activity currentActivity = openAwemeUserProfileApiHandler.LIZ.getCurrentActivity();
                    if (currentActivity == null) {
                        openAwemeUserProfileApiHandler.callbackInternalError("activity is null");
                    } else {
                        ((AwemeService) openAwemeUserProfileApiHandler.LIZJ.getValue()).openAwemeUserProfile(currentActivity, uid, secUid, openAwemeUserProfileApiHandler.LIZ.getAppInfo().getAppId(), zBooleanValue, new FollowAwemeCallback() { // from class: X.0wxp
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
                            public final void onFollowAwemeResult(Boolean bool2) {
                                if (bool2 != null) {
                                    OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler2 = openAwemeUserProfileApiHandler;
                                    C1805090wxs c1805090wxs = new C1805090wxs();
                                    c1805090wxs.LIZ.put("hasFollowed", bool2);
                                    openAwemeUserProfileApiHandler2.callbackOk(c1805090wxs.LIZ);
                                    return;
                                }
                                openAwemeUserProfileApiHandler.callbackOk();
                            }

                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
                            public final void onFailure(int i, String str4) {
                                if (i == -2) {
                                    openAwemeUserProfileApiHandler.callbackFeatureNotSupport();
                                    return;
                                }
                                OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler2 = openAwemeUserProfileApiHandler;
                                if (str4 == null) {
                                    str4 = "unknown";
                                }
                                openAwemeUserProfileApiHandler2.callbackFailure(str4);
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS866S0100000_35(this, 108), new ALambdaS919S0100000_35(this, 100), new ALambdaS866S0100000_35(this, 109), new ALambdaS866S0100000_35(this, 110), new ALambdaS842S0100000_11(this, 218), new ALambdaS919S0100000_35(this, 101));
    }
}
