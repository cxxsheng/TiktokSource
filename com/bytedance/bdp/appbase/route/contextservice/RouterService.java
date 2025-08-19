package com.bytedance.bdp.appbase.route.contextservice;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class RouterService extends ContextService<BdpAppContext> {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static final class OpenMiniAppEntity {
        public final String LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;
        public final int LJ;

        public final boolean getForceColdBoot() {
            return this.LIZLLL;
        }

        public final boolean getKillCurrentProcess() {
            return this.LIZJ;
        }

        public final String getSchema() {
            return this.LIZ;
        }

        public final int getToolbarStyle() {
            return this.LJ;
        }

        public final boolean isOpenMiniGame() {
            return this.LIZIZ;
        }

        public OpenMiniAppEntity(String schema, boolean z, boolean z2, boolean z3, int i) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            this.LIZ = schema;
            this.LIZIZ = z;
            this.LIZJ = z2;
            this.LIZLLL = z3;
            this.LJ = i;
        }
    }

    public static final class OpenSchemaEntity {
        public final Uri LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;

        public final boolean getIgnoreMultiJump() {
            return this.LIZJ;
        }

        public final boolean getInCurrentTask() {
            return this.LIZIZ;
        }

        public final Uri getUri() {
            return this.LIZ;
        }

        public OpenSchemaEntity(Uri uri, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ = uri;
            this.LIZIZ = z;
            this.LIZJ = z2;
        }
    }

    public String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouterService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "RouterService";
    }

    public void openMiniApp(OpenMiniAppEntity openMiniAppEntity) {
        Intrinsics.checkNotNullParameter(openMiniAppEntity, "openMiniAppEntity");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(currentActivity, openMiniAppEntity.getSchema(), getAppContext().getAppInfo().getAppId());
        }
    }

    public void openSchema(OpenSchemaEntity openSchemaEntity, ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        Intrinsics.checkNotNullParameter(openSchemaEntity, "openSchemaEntity");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(currentActivity, openSchemaEntity.getUri().buildUpon().toString(), getAppContext().getAppInfo().getAppId())) {
                if (extendOperateListener != null) {
                    extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
                }
            } else {
                if (extendOperateListener == null) {
                    return;
                }
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            }
        }
    }
}
