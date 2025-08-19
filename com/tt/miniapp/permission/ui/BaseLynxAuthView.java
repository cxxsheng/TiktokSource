package com.tt.miniapp.permission.ui;

import android.app.Activity;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.lynx.model.ShowLevel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class BaseLynxAuthView extends BaseAuthView {
    public static final Companion Companion = new Companion();
    public static final Lazy<BdpBulletService> bulletService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(268));
    public String lynxAuthViewContainerId;
    public final AtomicBoolean subscriberCallback;

    public static final BdpBulletService getBulletService() {
        return Companion.getBulletService();
    }

    public abstract String generateSchema();

    public abstract String getTag();

    public final String getLynxAuthViewContainerId() {
        return this.lynxAuthViewContainerId;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getBulletService$annotations() {
        }

        public final BdpBulletService getBulletService() {
            BdpBulletService value = BaseLynxAuthView.bulletService$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-bulletService>(...)");
            return value;
        }
    }

    private final void registerLynxDialogAction() {
        getBulletService().registerDynamicContainerEvent("auth_dialog_action", new EventSubscriber() { // from class: com.tt.miniapp.permission.ui.BaseLynxAuthView.registerLynxDialogAction.1
            @Override // com.tt.miniapp.lynx.EventSubscriber
            public void onReceiveEvent(String eventName, Map<String, ? extends Object> map) {
                Object obj;
                String nameId;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (Intrinsics.areEqual(eventName, "auth_dialog_action") && map != null && (obj = map.get("permission")) != null) {
                    BdpPermission bdpPermission = BaseLynxAuthView.this.property.permissionInfo.get(0).bdpPermission;
                    if (bdpPermission != null) {
                        nameId = bdpPermission.getNameId();
                    } else {
                        nameId = null;
                    }
                    if (obj.equals(nameId)) {
                        BaseLynxAuthView.this.subscriberCallback.getAndSet(true);
                        Object obj2 = map.get("auth_action");
                        if (Intrinsics.areEqual(obj2, (Object) 1)) {
                            AppAuthResultListener mResultListener = BaseLynxAuthView.this.getMResultListener();
                            if (mResultListener != null) {
                                List<AppAuthResultListener.PermissionEntity> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(BaseLynxAuthView.this.property.permissionInfo.get(0).permissionKey, true));
                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                                    sandboxJsonObject.put(entry.getKey(), entry.getValue());
                                }
                                mResultListener.onGranted(listListOf, sandboxJsonObject);
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(obj2, (Object) 0)) {
                            AppAuthResultListener mResultListener2 = BaseLynxAuthView.this.getMResultListener();
                            if (mResultListener2 != null) {
                                List<AppAuthResultListener.PermissionEntity> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(BaseLynxAuthView.this.property.permissionInfo.get(0).permissionKey, false));
                                SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                                for (Map.Entry<String, ? extends Object> entry2 : map.entrySet()) {
                                    sandboxJsonObject2.put(entry2.getKey(), entry2.getValue());
                                }
                                mResultListener2.onDenied(listListOf2, sandboxJsonObject2);
                                return;
                            }
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unknown auth_action, ");
                        sb.append(map);
                        BdpLogger.e("BaseAuthView", StringBuilderCache.release(sb));
                        AppAuthResultListener mResultListener3 = BaseLynxAuthView.this.getMResultListener();
                        if (mResultListener3 != null) {
                            List<AppAuthResultListener.PermissionEntity> listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(BaseLynxAuthView.this.property.permissionInfo.get(0).permissionKey, false));
                            SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject();
                            for (Map.Entry<String, ? extends Object> entry3 : map.entrySet()) {
                                sandboxJsonObject3.put(entry3.getKey(), entry3.getValue());
                            }
                            mResultListener3.onDenied(listListOf3, sandboxJsonObject3);
                        }
                    }
                }
            }
        });
    }

    public final void close() {
        String str = this.lynxAuthViewContainerId;
        if (str != null) {
            getBulletService().closeMiniAppDynamicContainer(str);
        }
    }

    public final void open() {
        registerLynxDialogAction();
        getBulletService().openMiniAppDynamicContainer(this.appContext, new StartUpParam(getTag(), ContainerType.LYNX_POPUP.getValue(), ShowLevel.PAGE.getValue(), generateSchema(), null, null, false), new IBulletLifecycleListener() { // from class: com.tt.miniapp.permission.ui.BaseLynxAuthView.open.1
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onOpen() {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d(BaseLynxAuthView.this.getTag(), "onOpen");
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                if (DebugUtil.DEBUG) {
                    BdpLogger.d(BaseLynxAuthView.this.getTag(), "onLoadSuccess");
                }
                BaseLynxAuthView.this.setLynxAuthViewContainerId(containerId);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onClose(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                if (DebugUtil.DEBUG) {
                    BdpLogger.d(BaseLynxAuthView.this.getTag(), "onClose");
                }
                BaseLynxAuthView.this.setLynxAuthViewContainerId(null);
                BdpPool.postLogic(PageSessionHandleDelay.DEFAULT, new ALambdaS866S0100000_35(BaseLynxAuthView.this, 424));
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                String tag = BaseLynxAuthView.this.getTag();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFailed, errMsg:");
                sb.append(msg);
                BdpLogger.e(tag, StringBuilderCache.release(sb));
                AppAuthResultListener mResultListener = BaseLynxAuthView.this.getMResultListener();
                if (mResultListener != null) {
                    mResultListener.onError(msg);
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                String tag = BaseLynxAuthView.this.getTag();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFailed, errMsg:");
                sb.append(throwable.getMessage());
                BdpLogger.e(tag, StringBuilderCache.release(sb));
                AppAuthResultListener mResultListener = BaseLynxAuthView.this.getMResultListener();
                if (mResultListener != null) {
                    mResultListener.onError(throwable.getMessage());
                }
            }
        });
    }

    @Override // com.tt.miniapp.permission.ui.BaseAuthView
    public void setAllow() {
        String nameId;
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "eventName", "auth_dialog_action");
        BdpPermission bdpPermission = this.property.permissionInfo.get(0).bdpPermission;
        if (bdpPermission != null) {
            nameId = bdpPermission.getNameId();
        } else {
            nameId = null;
        }
        companion.safePutObj(jSONObject, "permission", nameId);
        companion.safePutObj(jSONObject, "auth_action", 1);
        sendMessageToLynx(jSONObject);
    }

    @Override // com.tt.miniapp.permission.ui.BaseAuthView
    public void setCancel() {
        String nameId;
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "eventName", "auth_dialog_action");
        BdpPermission bdpPermission = this.property.permissionInfo.get(0).bdpPermission;
        if (bdpPermission != null) {
            nameId = bdpPermission.getNameId();
        } else {
            nameId = null;
        }
        companion.safePutObj(jSONObject, "permission", nameId);
        companion.safePutObj(jSONObject, "auth_action", 0);
        sendMessageToLynx(jSONObject);
    }

    public final void setLynxAuthViewContainerId(String str) {
        this.lynxAuthViewContainerId = str;
    }

    private final void sendMessageToLynx(JSONObject jSONObject) {
        getBulletService().publishBulletEvent(true, "ma_publish_to_lynx_event", jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLynxAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.subscriberCallback = new AtomicBoolean(false);
    }
}
