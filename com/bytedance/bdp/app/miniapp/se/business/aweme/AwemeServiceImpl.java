package com.bytedance.bdp.app.miniapp.se.business.aweme;

import X.C489090Izw;
import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeMainIpcProvider;
import com.bytedance.bdp.app.miniapp.se.business.im.GetPlatformIMSchemaRequester;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.AwemeUserRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OpenAwemeUserProfileCallback;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS93S1200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AwemeServiceImpl extends AwemeService {
    public static final C489090Izw Companion = new Object() { // from class: X.0Izw
    };
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public AwemeFollowDialog followDialog;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public String getHostClientSessionId() {
        return ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public boolean hasAwemeDepend() {
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null && bdpAwemeService.hasAwemeImpl()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public boolean hasLogin() {
        return ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().isLogin;
    }

    public final int getAwemeFollowDialogMaxShowNumber() {
        JSONObject jSONObject = (JSONObject) this.b.getValue();
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("popup_max_show_number");
        }
        if (jSONObjectOptJSONObject == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(SequencesKt__SequencesKt.sequenceOf(Integer.valueOf(jSONObjectOptJSONObject.optInt(getAppContext().getAppInfo().getAppId(), -1)), Integer.valueOf(jSONObjectOptJSONObject.optInt("default", -1))), AFLambdaS353S0000000_1.get$arr$(23));
        if (!(true ^ SequencesKt___SequencesKt.none(sequenceFilter)) || sequenceFilter == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return ((Number) SequencesKt___SequencesKt.first(sequenceFilter)).intValue();
    }

    public final int getAwemeFollowDialogTodayShowCount() {
        Long longOrNull;
        Integer intOrNull;
        if (this.b.getValue() == null) {
            return 0;
        }
        String userId = ((AccountService) getAppContext().getService(AccountService.class)).getHostAppUserInfoFromMainProcess().getUserId();
        if (userId == null) {
            userId = "";
        }
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-followDialogShowCountSp>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_dialog_show_count_");
        sb.append(userId);
        String string = ((SharedPreferences) value).getString(StringBuilderCache.release(sb), "");
        if (string == null || string.length() == 0 || string == null) {
            return 0;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"#"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2 || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(0))) == null || !DateUtils.isToday(longOrNull.longValue()) || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1))) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 203));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(162));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, ReportExperiment.MASK_REPORT));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public void getFollowAwemeModel(final AwemeCallback awemeCallback) {
        SuffixMetaServiceInterface suffixMetaServiceInterface = (SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class);
        SuffixMetaEntity orNull = suffixMetaServiceInterface.getOrNull(true);
        if (orNull != null) {
            String str = orNull.awemeUserId;
            Intrinsics.checkNotNullExpressionValue(str, "suffixMetaEntity.awemeUserId");
            String str2 = orNull.awemeSecUserId;
            Intrinsics.checkNotNullExpressionValue(str2, "suffixMetaEntity.awemeSecUserId");
            FollowAwemeModel followAwemeModel = new FollowAwemeModel(str, str2, orNull.awemeAllowFollowCallback);
            if (awemeCallback != null) {
                awemeCallback.onSuccess(followAwemeModel);
                return;
            }
            return;
        }
        suffixMetaServiceInterface.getRemoteImmediately(new SuffixMetaServiceInterface.SuffixMetaListener() { // from class: X.0Izv
            @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
            public final void onError(String str3) {
                AwemeCallback awemeCallback2 = awemeCallback;
                if (awemeCallback2 != null) {
                    if (str3 == null) {
                        str3 = "unknown";
                    }
                    awemeCallback2.onFailure(str3);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0022 A[PHI: r1
              0x0022: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:8:0x000c, B:12:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.tt.miniapp.service.suffixmeta.SuffixMetaEntity r5) {
                /*
                    r4 = this;
                    com.bytedance.bdp.appbase.service.protocol.aweme.FollowAwemeModel r3 = new com.bytedance.bdp.appbase.service.protocol.aweme.FollowAwemeModel
                    r2 = 0
                    if (r5 == 0) goto L7
                    java.lang.String r2 = r5.awemeUserId
                L7:
                    java.lang.String r1 = ""
                    if (r2 != 0) goto Lc
                    r2 = r1
                Lc:
                    if (r5 == 0) goto L22
                    java.lang.String r0 = r5.awemeSecUserId
                    if (r0 == 0) goto L13
                    r1 = r0
                L13:
                    if (r5 == 0) goto L22
                    boolean r0 = r5.awemeAllowFollowCallback
                L17:
                    r3.<init>(r2, r1, r0)
                    com.bytedance.bdp.appbase.service.protocol.aweme.AwemeCallback r0 = r1
                    if (r0 == 0) goto L21
                    r0.onSuccess(r3)
                L21:
                    return
                L22:
                    r0 = 0
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C489080Izv.onSuccess(com.tt.miniapp.service.suffixmeta.SuffixMetaEntity):void");
            }
        });
    }

    public final void markAwemeFollowDialogShown(int i) {
        if (this.b.getValue() == null) {
            return;
        }
        String userId = ((AccountService) getAppContext().getService(AccountService.class)).getHostAppUserInfoFromMainProcess().getUserId();
        if (userId == null) {
            userId = "";
        }
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-followDialogShowCountSp>(...)");
        SharedPreferences.Editor editorEdit = ((SharedPreferences) value).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_dialog_show_count_");
        sb.append(userId);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append('#');
        sb2.append(i);
        editorEdit.putString(strRelease, StringBuilderCache.release(sb2)).apply();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public void openAwemeContact(String str, final AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener) {
        String strOptString;
        if (!((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).supportOpenPlatformIMContainer()) {
            if (getPlatformIMSchemaListener != null) {
                getPlatformIMSchemaListener.onFail(1, "feature is not supported in app");
                return;
            }
            return;
        }
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_customer_service_opt");
        if (settingJson != null && settingJson.optInt("enable_opt", 0) == 1) {
            JSONObject settingJson2 = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_customer_service_opt");
            if (settingJson2 != null) {
                strOptString = settingJson2.optString("schema", "aweme://lynxview_popup/?channel=life_governance_inlet_components&bundle=contact_popup%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&dynamic=1&use_gecko_first=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Faweme%2Flife%2Fgovernance%2Flife_governance_inlet_components%2Fcontact_popup%2Ftemplate.js&popup_enter_type=bottom&mask_bg_color=00000050&page_entrance=MiniProgramOrderDetailPermanent\"");
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                RouterService routerService = (RouterService) getAppContext().getService(RouterService.class);
                Uri uri = Uri.parse(strOptString).buildUpon().appendQueryParameter("mini_program_id", getAppContext().getAppInfo().getAppId()).appendQueryParameter("life_order_id", str).build();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                routerService.openSchema(new RouterService.OpenSchemaEntity(uri, false, true), new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izp
                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onSuccess() {
                        AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener2 = getPlatformIMSchemaListener;
                        if (getPlatformIMSchemaListener2 != null) {
                            getPlatformIMSchemaListener2.onSuccess(null);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener2 = getPlatformIMSchemaListener;
                        if (getPlatformIMSchemaListener2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openSchema fail, ");
                            sb.append(operateResult.getErrMsg());
                            getPlatformIMSchemaListener2.onFail(3, StringBuilderCache.release(sb));
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener2 = getPlatformIMSchemaListener;
                        if (getPlatformIMSchemaListener2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openSchema fail, ");
                            sb.append(failType);
                            sb.append(", ");
                            sb.append(operateResult.getErrMsg());
                            getPlatformIMSchemaListener2.onFail(2, StringBuilderCache.release(sb));
                        }
                    }
                });
                return;
            }
            if (getPlatformIMSchemaListener == null) {
                return;
            }
            getPlatformIMSchemaListener.onFail(2, "schema is empty");
            return;
        }
        new GetPlatformIMSchemaRequester(getAppContext()).LIZIZ(str, "group_buy", new AwemeService.GetPlatformIMSchemaListener() { // from class: X.0Izr
            @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService.GetPlatformIMSchemaListener
            public final void onSuccess(String str2) {
                if (!TextUtils.isEmpty(str2)) {
                    RouterService routerService2 = (RouterService) this.LIZ.getAppContext().getService(RouterService.class);
                    Uri uri2 = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(uri2, "uri");
                    RouterService.OpenSchemaEntity openSchemaEntity = new RouterService.OpenSchemaEntity(uri2, false, true);
                    final AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener2 = getPlatformIMSchemaListener;
                    routerService2.openSchema(openSchemaEntity, new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izq
                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onSuccess() {
                            AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener3 = getPlatformIMSchemaListener2;
                            if (getPlatformIMSchemaListener3 != null) {
                                getPlatformIMSchemaListener3.onSuccess(null);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener3 = getPlatformIMSchemaListener2;
                            if (getPlatformIMSchemaListener3 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("openSchema fail, ");
                                sb.append(operateResult.getErrMsg());
                                getPlatformIMSchemaListener3.onFail(3, StringBuilderCache.release(sb));
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener3 = getPlatformIMSchemaListener2;
                            if (getPlatformIMSchemaListener3 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("openSchema fail, ");
                                sb.append(failType);
                                sb.append(", ");
                                sb.append(operateResult.getErrMsg());
                                getPlatformIMSchemaListener3.onFail(2, StringBuilderCache.release(sb));
                            }
                        }
                    });
                    return;
                }
                AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener3 = getPlatformIMSchemaListener;
                if (getPlatformIMSchemaListener3 == null) {
                    return;
                }
                getPlatformIMSchemaListener3.onFail(2, "schema is empty");
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService.GetPlatformIMSchemaListener
            public final void onFail(int i, String str2) {
                AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener2 = getPlatformIMSchemaListener;
                if (getPlatformIMSchemaListener2 != null) {
                    getPlatformIMSchemaListener2.onFail(i, str2);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public void followAwemeAccountDirectly(Activity activity, String uid, String secUid, FollowAwemeCallback followAwemeCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        InnerEventHelper.mpAwemeFollowTrigger(getAppContext(), uid);
        queryAwemeUserInfo(null, uid, secUid, new ALambdaS234S0300000_11(this, followAwemeCallback, activity, 3), new ALambdaS140S1200000_11(followAwemeCallback, this, uid, 2), new ALambdaS93S1200000_11(followAwemeCallback, this, uid, 0));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public void openAwemeUserProfile(Activity activity, final String uid, final String secUid, String str, final boolean z, final FollowAwemeCallback followAwemeCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null) {
            bdpAwemeService.openAwemeUserProfile(activity, uid, secUid, false, z, new OpenAwemeUserProfileCallback() { // from class: X.0Izx
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OpenAwemeUserProfileCallback
                public final void onSuccess() {
                    if (z) {
                        final String str2 = uid;
                        final String str3 = secUid;
                        final FollowAwemeCallback followAwemeCallback2 = followAwemeCallback;
                        final AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeMainIpcProvider.class);
                        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.bdp.app.miniapp.se.business.aweme.HostProcessBridgeFlavor$1
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ int b = 2;

                            @Override // java.lang.Runnable
                            public final void run() {
                                awemeMainIpcProvider.awemeFollow(this.b, str2, str3, new IpcBaseCallback<Bundle>() { // from class: com.bytedance.bdp.app.miniapp.se.business.aweme.HostProcessBridgeFlavor$1.1
                                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                                    public void onResponse(int i, String str4, Bundle bundle) {
                                        if (i == 100) {
                                            FollowAwemeCallback followAwemeCallback3 = followAwemeCallback2;
                                            if (followAwemeCallback3 != null && bundle != null) {
                                                followAwemeCallback3.onFollowAwemeResult(Boolean.valueOf(bundle.getBoolean("followAwemeState")));
                                                return;
                                            }
                                            return;
                                        }
                                        if (i == 103) {
                                            FollowAwemeCallback followAwemeCallback4 = followAwemeCallback2;
                                            if (followAwemeCallback4 == null || bundle == null) {
                                                return;
                                            }
                                            followAwemeCallback4.onFailure(bundle.getInt("followAwemeCode"), bundle.getString("followAwemeMSG"));
                                            return;
                                        }
                                        followAwemeCallback2.onFailure(-1, "ipc fail");
                                    }
                                });
                            }
                        });
                        return;
                    }
                    FollowAwemeCallback followAwemeCallback3 = followAwemeCallback;
                    if (followAwemeCallback3 == null) {
                        return;
                    }
                    followAwemeCallback3.onFollowAwemeResult(null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OpenAwemeUserProfileCallback
                public final void onFailure(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    FollowAwemeCallback followAwemeCallback2 = followAwemeCallback;
                    if (followAwemeCallback2 != null) {
                        followAwemeCallback2.onFailure(i, msg);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService
    public void queryAwemeUserInfo(String str, String str2, String str3, Function1<? super AwemeUserInfoModel, Unit> onSuccess, Function0<Unit> onAwemeUserNotFound, Function1<? super BaseOperateResult, Unit> onCommonFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onAwemeUserNotFound, "onAwemeUserNotFound");
        Intrinsics.checkNotNullParameter(onCommonFail, "onCommonFail");
        ((AwemeUserRequester) this.a.getValue()).LIZIZ(str, str2, str3, onSuccess, onAwemeUserNotFound, onCommonFail);
    }
}
