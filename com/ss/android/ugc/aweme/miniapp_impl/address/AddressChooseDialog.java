package com.ss.android.ugc.aweme.miniapp_impl.address;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.CityModel;
import com.ss.android.ugc.aweme.miniapp_impl.address.a;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AddressChooseDialog extends WindowAdapterDialog implements a.e {
    public a mSelector;

    @Override // com.ss.android.ugc.aweme.miniapp_impl.address.a.e
    public void dialogClose() {
        if (isShowing()) {
            dismiss();
        }
    }

    public boolean isCityEmpty() {
        a aVar = this.mSelector;
        if (aVar == null) {
            return true;
        }
        return CollectionUtils.isEmpty(aVar.LJIILIIL);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        a aVar = this.mSelector;
        if (aVar != null && CollectionUtils.isEmpty(aVar.LJIILIIL)) {
            this.mSelector.LJIIIZ.setVisibility(0);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        super.show();
        DialogLancet.injectIfEnable(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(windowAdapterDialog);
        C1254790ieI.LIZ(windowAdapterDialog);
    }

    public AddressChooseDialog setSelectorAreaPositionListener(a.d dVar) {
        this.mSelector.LJIIL = dVar;
        return this;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(WindowAdapterDialog windowAdapterDialog) {
        Intrinsics.checkNotNull(windowAdapterDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(WindowAdapterDialog windowAdapterDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        } else {
            ModalEventMonitor.record(3, windowAdapterDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(windowAdapterDialog);
        if (windowAdapterDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((windowAdapterDialog instanceof BottomSheetDialog) || (windowAdapterDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (windowAdapterDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(windowAdapterDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(windowAdapterDialog);
    }

    private void init(Context context) {
        setContentView(this.mSelector.LJ);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getActivity());
        attributes.height = (int) UIUtils.dip2Px(context, 420.0f);
        window.setAttributes(attributes);
        window.setGravity(80);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_impl_address_AddressChooseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(windowAdapterDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(windowAdapterDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                c2252541CzJ.LJIIIIZZ(windowAdapterDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(windowAdapterDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(windowAdapterDialog));
        }
    }

    public AddressChooseDialog(Activity activity, ArrayList<CityModel> arrayList) {
        super(activity, R.style.__res_0x7f120689);
        a aVar = new a(activity, arrayList);
        this.mSelector = aVar;
        aVar.LJIIJJI = this;
        init(activity);
    }

    public void updateCities(Context context, ArrayList<CityModel> arrayList) {
        if (this.mSelector == null) {
            this.mSelector = new a(context, arrayList);
        }
        a aVar = this.mSelector;
        aVar.LJIIIZ.setVisibility(8);
        aVar.LJIILIIL = arrayList;
        aVar.LIZ(-1);
    }

    public void setAddress(int i, int i2, int i3) {
        a aVar = this.mSelector;
        if (aVar != null && !CollectionUtils.isEmpty(aVar.LJIILIIL)) {
            Iterator<CityModel> it = aVar.LJIILIIL.iterator();
            while (true) {
                int iIndexOf = -1;
                if (it.hasNext()) {
                    CityModel next = it.next();
                    if (next != null && i == next.getId()) {
                        int iIndexOf2 = aVar.LJIILIIL.indexOf(next);
                        if (iIndexOf2 >= 0) {
                            List<CityModel> children = aVar.LJIILIIL.get(iIndexOf2).getChildren();
                            if (!CollectionUtils.isEmpty(children)) {
                                for (CityModel cityModel : children) {
                                    if (cityModel != null && i2 == cityModel.getId()) {
                                        int iIndexOf3 = children.indexOf(cityModel);
                                        if (iIndexOf3 >= 0) {
                                            List<CityModel> children2 = children.get(iIndexOf3).getChildren();
                                            if (!CollectionUtils.isEmpty(children2)) {
                                                Iterator<CityModel> it2 = children2.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    }
                                                    CityModel next2 = it2.next();
                                                    if (next2 != null && i3 == next2.getId()) {
                                                        iIndexOf = children2.indexOf(next2);
                                                        break;
                                                    }
                                                }
                                            }
                                            aVar.LIZ = iIndexOf2;
                                            aVar.LIZIZ = iIndexOf3;
                                            aVar.LIZJ = iIndexOf;
                                            aVar.LIZ(2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
