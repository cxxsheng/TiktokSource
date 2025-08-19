package com.tt.miniapp.modal;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.modal.ActionSheetV2;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class ShowActionSheetHelper {
    public static final ShowActionSheetHelper INSTANCE = new ShowActionSheetHelper();

    public final BaseOperateResult show(final BdpAppContext appContext, String json, final String[] strArray, final String str, final String str2, final BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(strArray, "strArray");
        Intrinsics.checkNotNullParameter(bdpShowActionSheetCallback, "bdpShowActionSheetCallback");
        final Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity == null) {
            return BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity");
        }
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.tt.miniapp.modal.ShowActionSheetHelper.show.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, com.tt.miniapp.modal.ActionSheetV2] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                FrameLayout dialogContainer = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getDialogContainer();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ActionSheetV2.Builder builder = new ActionSheetV2.Builder(currentActivity, dialogContainer);
                String[] strArr = strArray;
                String str3 = str;
                String str4 = str2;
                Activity activity = currentActivity;
                builder.setItems(strArr);
                if (str3 != null) {
                    builder.setItemTextColor(str3);
                }
                if (str4 != null) {
                    builder.setTitle(str4);
                }
                builder.setCancelText(activity.getString(R.string.__res_0x7f110c74));
                final BdpShowActionSheetCallback bdpShowActionSheetCallback2 = bdpShowActionSheetCallback;
                final BdpAppContext bdpAppContext = appContext;
                builder.setListener(new ActionSheetV2.ActionSheetListener() { // from class: com.tt.miniapp.modal.ShowActionSheetHelper.show.1.2
                    @Override // com.tt.miniapp.modal.ActionSheetV2.ActionSheetListener
                    public void onCancel() {
                        DialogV2 dialogV2 = objectRef.element;
                        if (dialogV2 != null) {
                            ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(bdpAppContext.getAppInfo().getAppId());
                            if (modelAndActionSheetStackObtain != null) {
                                modelAndActionSheetStackObtain.remove(dialogV2);
                            }
                        }
                        bdpShowActionSheetCallback2.onItemClick(-1);
                    }

                    @Override // com.tt.miniapp.modal.ActionSheetV2.ActionSheetListener
                    public void onItemClick(int i) {
                        DialogV2 dialogV2 = objectRef.element;
                        if (dialogV2 != null) {
                            ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(bdpAppContext.getAppInfo().getAppId());
                            if (modelAndActionSheetStackObtain != null) {
                                modelAndActionSheetStackObtain.remove(dialogV2);
                            }
                        }
                        bdpShowActionSheetCallback2.onItemClick(i);
                    }
                });
                objectRef.element = builder.build();
                ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(appContext.getAppInfo().getAppId());
                if (modelAndActionSheetStackObtain != null) {
                    modelAndActionSheetStackObtain.prepare(appContext, dialogContainer, (DialogV2) objectRef.element);
                }
                ((DialogV2) objectRef.element).show();
                return Unit.INSTANCE;
            }
        });
        return BaseOperateResult.Companion.createOK();
    }
}
