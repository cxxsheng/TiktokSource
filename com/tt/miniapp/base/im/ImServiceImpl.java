package com.tt.miniapp.base.im;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.GroupInfoCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonNull;
import com.tt.miniapp.util.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ImServiceImpl extends ImService {
    public static final Companion Companion = new Companion();
    public static final CopyOnWriteArrayList<Object> cacheContactDataList = new CopyOnWriteArrayList<>();

    public static final class Companion {
    }

    /* loaded from: classes52.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.i.ImServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ba.i.ImServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.im.ImService
    public List<Object> getRecentContactCache() {
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get cache recent contact, size = ");
            sb.append(cacheContactDataList.size());
            BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
        }
        return CollectionsKt___CollectionsKt.toList(cacheContactDataList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.im.ImService
    public boolean joinChatGroup(JoinChatGroupCallback joinChatGroupCallback) {
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService == null) {
            return false;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        String appId = getAppContext().getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId);
        return bdpAwemeService.joinChatGroup(currentActivity, appId, false, joinChatGroupCallback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.im.ImService
    public void loadRecentContact(final Function1<? super List<? extends Object>, Unit> onSuccess, final Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).loadRecentContact(new Function1<List<?>, Unit>() { // from class: com.tt.miniapp.base.im.ImServiceImpl.loadRecentContact.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<?> list) {
                List<?> it = list;
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load recent contact success,  size = ");
                    sb.append(it.size());
                    BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
                }
                CopyOnWriteArrayList<Object> copyOnWriteArrayList = ImServiceImpl.cacheContactDataList;
                copyOnWriteArrayList.clear();
                copyOnWriteArrayList.addAll(it);
                Function1<List<? extends Object>, Unit> function1 = onSuccess;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                function1.invoke(CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt___CollectionsKt.toList(it)));
                return Unit.INSTANCE;
            }
        }, new Function1<String, Unit>() { // from class: com.tt.miniapp.base.im.ImServiceImpl.loadRecentContact.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load recent contact fail,  errMsg:");
                    sb.append(it);
                    BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
                }
                Function1<String, Unit> function1 = onFail;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                function1.invoke(it);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                cacheContactDataList.clear();
                return;
            }
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.tt.miniapp.base.im.ImServiceImpl.stateChanged.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ImServiceImpl.this.loadRecentContact((C04161) new Function1<List<? extends Object>, Unit>() { // from class: com.tt.miniapp.base.im.ImServiceImpl.stateChanged.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Object> list) {
                        List<? extends Object> it = list;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload recent contact success, size: ");
                            sb.append(it.size());
                            BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                }, (AnonymousClass2) new Function1<String, Unit>() { // from class: com.tt.miniapp.base.im.ImServiceImpl.stateChanged.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String it = str;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload recent contact fail, errMsg: ");
                            sb.append(it);
                            BdpLogger.e("ImServiceImpl", StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.im.ImService
    public boolean getChatGroupInfo(String conversationId, GroupInfoCallback callback, BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService == null) {
            return false;
        }
        return bdpAwemeService.getChatGroupInfo(conversationId, callback, userInfo);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.im.ImService
    public boolean joinConversation(String conversationId, JoinConversationCallback callback, BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService == null) {
            return false;
        }
        HashMap map = new HashMap();
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        map.put(Constants.APP_ID, appId);
        map.put("device_id", hostInfo.getDeviceId(getAppContext().getAppInfo().getAppId()));
        map.put("channel", hostInfo.getChannel());
        map.put("device_platform", hostInfo.getDevicePlatform());
        map.put("device_type", Build.MODEL);
        map.put("os_version", hostInfo.getOsVersion());
        map.put("version_code", hostInfo.getVersionCode());
        map.put("conversation_short_id", conversationId);
        map.put("host_id", hostInfo.getAppId());
        map.put("host_secret", "7Uj9KFMVja83WdDx9UqFVVmyASvJ2HGSGCnz7eQRQjryIxY665jo2g");
        return bdpAwemeService.joinConversation(map, callback, getAppContext().getCurrentActivity(), userInfo);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.im.ImService
    public void openAuthorizePrivateMessageSchema(String clientKey, String openId, String enterFrom, int i) {
        String json;
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        try {
            json = GsonUtil.INSTANCE.toJson(ImServiceHelper.INSTANCE.getImAuthAttMob(getAppContext()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.i.ImServiceImpl", "openAuthorizePrivateMessageSchema", "java/lang/Exception", ProfileManager.VERSION);
            json = GsonUtil.INSTANCE.toJson(JsonNull.INSTANCE);
        }
        String string = Uri.parse("aweme://openplatform/im/message/auth").buildUpon().appendQueryParameter("client_key", clientKey).appendQueryParameter("open_id", openId).appendQueryParameter("enter_from", enterFrom).appendQueryParameter("show_fail_toast", ProfileManager.VERSION).appendQueryParameter("need_activity", ProfileManager.VERSION).appendQueryParameter("finish_type", "0").appendQueryParameter("mob", json).toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(\"aweme://openplatf…)\n            .toString()");
        RouterService routerService = (RouterService) getAppContext().getService(RouterService.class);
        Uri uri = Uri.parse(string);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
        routerService.openSchema(new RouterService.OpenSchemaEntity(uri, true, true), new ExtendOperateListener<OpenSchemaError>() { // from class: com.tt.miniapp.base.im.ImServiceImpl.openAuthorizePrivateMessageSchema.1
            public void onBusinessError(OpenSchemaError failType, ExtendOperateResult<OpenSchemaError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onSuccess() {
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                onBusinessError((OpenSchemaError) r1, (ExtendOperateResult<OpenSchemaError>) extendOperateResult);
            }
        });
    }
}
