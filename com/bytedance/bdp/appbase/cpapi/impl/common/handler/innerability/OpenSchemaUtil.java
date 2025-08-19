package com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.utils.EventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OpenSchemaUtil {
    public static final OpenSchemaUtil LIZ = new OpenSchemaUtil();

    public interface OpenSchemaCallback {
        void onCommonError(ExtendOperateResult<OpenSchemaError> extendOperateResult);

        void onHostCannotOpenSchema(String str);

        void onInvalidAppId();

        void onInvalidSchemaHost();

        void onSucceed();

        void onUnknownError(String str);
    }

    @JvmStatic
    public static final void openSchema(BdpAppContext context, OpenSchemaParam schemaParam, final OpenSchemaCallback callback) {
        JSONObject jSONObject;
        String schema;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaParam, "schemaParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String schema2 = schemaParam.LIZ;
        PermissionService permissionService = (PermissionService) context.getService(PermissionService.class);
        if (schemaParam.LJII && !permissionService.isSafeDomain("schema_host", schemaParam.LIZ)) {
            callback.onInvalidSchemaHost();
            return;
        }
        RouterService routerService = (RouterService) context.getService(RouterService.class);
        Uri uri = Uri.parse(schema2);
        String host = uri.getHost();
        boolean zEquals = TextUtils.equals("microapp", host);
        boolean zEquals2 = TextUtils.equals("microgame", host);
        if (!zEquals && !zEquals2) {
            ((ExitReasonService) context.getService(ExitReasonService.class)).setExitReason(ExitReason.API, schemaParam.LIZIZ);
            routerService.openSchema(new RouterService.OpenSchemaEntity(uri, schemaParam.LJFF, schemaParam.LJI), new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izs
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() {
                    callback.onSucceed();
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    callback.onCommonError(operateResult);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum r3, ExtendOperateResult operateResult) {
                    OpenSchemaError failType = (OpenSchemaError) r3;
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    if (C487770Ixo.LIZ[failType.ordinal()] == 1) {
                        OpenSchemaUtil.OpenSchemaCallback openSchemaCallback = callback;
                        String errMsg = operateResult.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        openSchemaCallback.onHostCannotOpenSchema(errMsg);
                        return;
                    }
                    callback.onUnknownError("onBusinessError");
                }
            });
            return;
        }
        if (schemaParam.LJII && !permissionService.isSafeDomain("appids", schema2)) {
            callback.onInvalidAppId();
            return;
        }
        if (zEquals) {
            SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema2);
            String appId = null;
            if (schemaInfo != null) {
                appId = schemaInfo.getAppId();
            }
            EventHelper.reportMpClickMpShow(appId);
            LIZ.getClass();
            if (schemaInfo != null && (schema2 = schemaInfo.toSchema()) != null && schema2.length() != 0) {
                if (schemaInfo == null || (jSONObject = schemaInfo.getBdpLog()) == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("entrance_form", "in_mp");
                jSONObject.put("enter_from_merge", "in_mp");
                jSONObject.put("enter_position", "in_mp");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(schema2);
                builder.bdpLog(jSONObject);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    schema2 = schema;
                }
            } else {
                schema2 = "";
            }
        }
        ((ExitReasonService) context.getService(ExitReasonService.class)).setExitReason(ExitReason.API, schemaParam.LIZIZ);
        routerService.openMiniApp(new RouterService.OpenMiniAppEntity(schema2, zEquals2, schemaParam.LIZJ, schemaParam.LIZLLL, schemaParam.LJ));
        callback.onSucceed();
    }

    public static final class OpenSchemaParam {
        public final String LIZ;
        public final String LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;
        public final int LJ;
        public final boolean LJFF;
        public final boolean LJI;
        public final boolean LJII;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OpenSchemaParam(String schema, String exitReason) {
            this(schema, exitReason, false, (boolean) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), 252);
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OpenSchemaParam(String schema, String exitReason, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            this(schema, exitReason, z, z2, i, z3, z4, 128);
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        }

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OpenSchemaParam) {
                return CheckNpe.checkEqual(((OpenSchemaParam) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("OpenSchemaUtil$OpenSchemaParam:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public OpenSchemaParam(String schema, String exitReason, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(exitReason, "exitReason");
            this.LIZ = schema;
            this.LIZIZ = exitReason;
            this.LIZJ = z;
            this.LIZLLL = z2;
            this.LJ = i;
            this.LJFF = z3;
            this.LJI = z4;
            this.LJII = z5;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ OpenSchemaParam(String str, String str2, boolean z, boolean z2, int i, boolean z3, boolean z4, int i2) {
            boolean z5 = z4;
            boolean z6 = z3;
            boolean z7 = z2;
            boolean z8 = z;
            int i3 = i;
            this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z8, (i2 & 8) != 0 ? false : z7, (i2 & 32) != 0 ? true : z6, (i2 & 16) != 0 ? 0 : i3, (i2 & 64) != 0 ? false : z5, false);
        }
    }
}
