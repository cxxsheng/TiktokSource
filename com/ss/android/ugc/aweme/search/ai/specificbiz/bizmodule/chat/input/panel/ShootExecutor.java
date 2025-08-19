package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel;

import X.C229100nm;
import Y.ACListenerS540S0100000_12;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShootExecutor {
    public final FragmentActivity LIZ;
    public final ActivityResultLauncher<Intent> LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Bitmap LJ;

    public final void LIZ() {
        final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(this, 294);
        boolean z = C229100nm.LIZ;
        if (C229100nm.LIZ) {
            aLambdaS843S0100000_12.invoke();
        } else {
            if (PermissionUtils.checkCameraPermission(this.LIZ) == 0) {
                aLambdaS843S0100000_12.invoke();
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this.LIZ, TokenCert.Companion.with("bpea-search_ai_camera_to_upload"));
            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0L32
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z2, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z2) {
                        aLambdaS843S0100000_12.invoke();
                        return;
                    }
                    DmtDialog.Builder builder = new DmtDialog.Builder(this.LIZ);
                    builder.setMessage(R.string.__res_0x7f1177e0);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                    builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS540S0100000_12(this, 30));
                    builder.create().showDefaultDialog();
                }
            });
        }
    }

    public ShootExecutor(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult = new ActivityResultContracts$StartActivityForResult();
        ActivityResultCallback activityResultCallback = new ActivityResultCallback() { // from class: X.0Kwm
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(activityResult);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(ActivityResult activityResult) {
                SearchAIInputEditBar searchAIInputEditBar;
                SearchAIInputEditBar searchAIInputEditBar2;
                SearchAIInputEditBar searchAIInputEditBar3;
                if (activityResult.getResultCode() == -1) {
                    ShootExecutor shootExecutor = this.LIZ;
                    shootExecutor.getClass();
                    SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(shootExecutor.LIZ);
                    if (searchAiViewModelLIZ != null && (searchAIInputEditBar3 = searchAiViewModelLIZ.E) != null) {
                        searchAIInputEditBar3.LJJIFFI(shootExecutor.LIZLLL);
                    }
                    String str = shootExecutor.LIZJ;
                    if (str == null) {
                        str = "";
                    }
                    shootExecutor.LJ = C1218180hhF.LJII(Uri.parse(str));
                    SearchAiViewModel searchAiViewModelLIZ2 = C517580KBl.LIZ(shootExecutor.LIZ);
                    if (searchAiViewModelLIZ2 != null && (searchAIInputEditBar2 = searchAiViewModelLIZ2.E) != null) {
                        searchAIInputEditBar2.LJJ(shootExecutor.LJ);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "ai_chat");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_record_pic", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_input_panel_ShootExecutor$1_fork_by_transmit_onActivityResult", "(Landroidx/activity/result/ActivityResult;)V", "0");
                    return;
                }
                if (activityResult.getResultCode() != 0) {
                    return;
                }
                ShootExecutor shootExecutor2 = this.LIZ;
                shootExecutor2.getClass();
                SearchAiViewModel searchAiViewModelLIZ3 = C517580KBl.LIZ(shootExecutor2.LIZ);
                if (searchAiViewModelLIZ3 == null || (searchAIInputEditBar = searchAiViewModelLIZ3.E) == null) {
                    return;
                }
                searchAIInputEditBar.LJIILL.clearFocus();
            }
        };
        CallbackContextCarrier.captureAndSet(activityResultCallback);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = activity.registerForActivityResult(activityResultContracts$StartActivityForResult, activityResultCallback);
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.LIZIZ = activityResultLauncherRegisterForActivityResult;
    }
}
