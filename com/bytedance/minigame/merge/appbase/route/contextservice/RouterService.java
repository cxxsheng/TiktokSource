package com.bytedance.minigame.merge.appbase.route.contextservice;

import android.app.Activity;
import android.net.Uri;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class RouterService extends ContextService<BdpAppContext> {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static final class OpenMiniAppEntity {
        public final boolean forceColdBoot;
        public final boolean isOpenMiniGame;
        public final boolean killCurrentProcess;
        public final String schema;
        public final int toolbarStyle;

        public final boolean getForceColdBoot() {
            return this.forceColdBoot;
        }

        public final boolean getKillCurrentProcess() {
            return this.killCurrentProcess;
        }

        public final String getSchema() {
            return this.schema;
        }

        public final int getToolbarStyle() {
            return this.toolbarStyle;
        }

        public final boolean isOpenMiniGame() {
            return this.isOpenMiniGame;
        }

        public OpenMiniAppEntity(String schema, boolean z, boolean z2, boolean z3, int i) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            this.schema = schema;
            this.isOpenMiniGame = z;
            this.killCurrentProcess = z2;
            this.forceColdBoot = z3;
            this.toolbarStyle = i;
        }
    }

    public static final class OpenSchemaEntity {
        public final int delayTime;
        public final boolean ignoreMultiJump;
        public final boolean inCurrentTask;
        public final boolean needTurnToPortrait;
        public final boolean openInPost;
        public final Uri uri;
        public final boolean withoutMiddleActivity;

        public final int getDelayTime() {
            return this.delayTime;
        }

        public final boolean getIgnoreMultiJump() {
            return this.ignoreMultiJump;
        }

        public final boolean getInCurrentTask() {
            return this.inCurrentTask;
        }

        public final boolean getNeedTurnToPortrait() {
            return this.needTurnToPortrait;
        }

        public final boolean getOpenInPost() {
            return this.openInPost;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final boolean getWithoutMiddleActivity() {
            return this.withoutMiddleActivity;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OpenSchemaEntity(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Uri uri2 = Uri.parse(uri);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(uri)");
            this(uri2, false, false, false, false, false, LivePhotoEditExperiments.DEFAULT);
        }

        public OpenSchemaEntity(Uri uri, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.inCurrentTask = z;
            this.ignoreMultiJump = z2;
            this.needTurnToPortrait = z3;
            this.withoutMiddleActivity = z4;
            this.openInPost = z5;
            this.delayTime = i;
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
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(currentActivity, openMiniAppEntity.getSchema(), new ALambdaS948S0100000_11(this, 281));
        }
    }

    public void openSchema(OpenSchemaEntity openSchemaEntity, ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        Intrinsics.checkNotNullParameter(openSchemaEntity, "openSchemaEntity");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(currentActivity, openSchemaEntity.getUri().buildUpon().toString(), new ALambdaS948S0100000_11(extendOperateListener, (ExtendOperateListener<OpenSchemaError>) 282));
        }
    }
}
