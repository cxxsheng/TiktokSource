package com.bytedance.android.livesdk.schema;

import X.C1409070mf8;
import X.C1449250nhw;
import X.C672700QKb;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livepreview.OpenLiveTakePageParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.OpenLiveTakePageSchemaModel;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenLiveTakePageActionHandler implements IBaseSchemaHandler<OpenLiveTakePageSchemaModel> {
    public static final C1449250nhw Companion = new Object() { // from class: X.0nhw
    };

    private final boolean isQuickStartPlay(String str) {
        return !TextUtils.isEmpty(str);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_live");
        }
        return false;
    }

    private final OpenLiveTakePageParams convertModelToParams(OpenLiveTakePageSchemaModel openLiveTakePageSchemaModel) {
        Boolean recordTabOnly;
        String refer;
        String previousPage;
        String shootWay;
        Boolean banShowClearDialog;
        Boolean enableInitCameraEarly;
        String sourceParams = null;
        if (openLiveTakePageSchemaModel != null) {
            sourceParams = openLiveTakePageSchemaModel.getSourceParams();
            recordTabOnly = openLiveTakePageSchemaModel.getRecordTabOnly();
            refer = openLiveTakePageSchemaModel.getRefer();
            previousPage = openLiveTakePageSchemaModel.getPreviousPage();
            shootWay = openLiveTakePageSchemaModel.getShootWay();
            banShowClearDialog = openLiveTakePageSchemaModel.getBanShowClearDialog();
            enableInitCameraEarly = openLiveTakePageSchemaModel.getEnableInitCameraEarly();
        } else {
            recordTabOnly = null;
            refer = null;
            previousPage = null;
            shootWay = null;
            banShowClearDialog = null;
            enableInitCameraEarly = null;
        }
        return new OpenLiveTakePageParams(sourceParams, recordTabOnly, refer, previousPage, shootWay, banShowClearDialog, enableInitCameraEarly, 64);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, OpenLiveTakePageSchemaModel openLiveTakePageSchemaModel) {
        String str;
        boolean z;
        ALogger.i("OpenLiveTakePageActionHandler", "open live take page, " + openLiveTakePageSchemaModel);
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("OpenLiveTakePageActionHandler");
        }
        OpenLiveTakePageParams openLiveTakePageParamsConvertModelToParams = convertModelToParams(openLiveTakePageSchemaModel);
        try {
            Boolean boolLIZ = C672700QKb.LIZ();
            Boolean boolLIZ2 = C1409070mf8.LIZ();
            Boolean value = new SSettingKey<Boolean>() { // from class: X.0mf9
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
            if (boolLIZ.booleanValue()) {
                String str2 = null;
                if (openLiveTakePageParamsConvertModelToParams == null) {
                    str = null;
                } else {
                    str = openLiveTakePageParamsConvertModelToParams.LIZ;
                }
                if (!TextUtils.isEmpty(str)) {
                    if (openLiveTakePageParamsConvertModelToParams != null) {
                        str2 = openLiveTakePageParamsConvertModelToParams.LIZ;
                    }
                    JSONObject jSONObject = new JSONObject(str2);
                    String strOptString = jSONObject.optString("enter_from");
                    String strOptString2 = jSONObject.optString("quick_live_source");
                    if (boolLIZ2.booleanValue()) {
                        Intrinsics.checkNotNull(strOptString2);
                        if (isQuickStartPlay(strOptString2)) {
                            if (!value.booleanValue()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            openLiveTakePageParamsConvertModelToParams.LIZIZ = Boolean.valueOf(z);
                            openLiveTakePageParamsConvertModelToParams.LJI = Boolean.TRUE;
                        }
                    }
                    if (Intrinsics.areEqual("anchor_center_golive", strOptString)) {
                        openLiveTakePageParamsConvertModelToParams.LIZIZ = Boolean.TRUE;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.ope145", "h", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("OpenLiveTakePageActionHandler", "parse source error.");
        }
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.openLiveTakePage(context, openLiveTakePageParamsConvertModelToParams);
        }
        return true;
    }
}
