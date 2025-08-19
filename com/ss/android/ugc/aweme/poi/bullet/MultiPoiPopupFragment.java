package com.ss.android.ugc.aweme.poi.bullet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MultiPoiPopupFragment extends AbsPopupFragment {
    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/bullet/MultiPoiPopupFragment";
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MultiPoiPopupFragment";
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, new ALambdaS862S0100000_31(this, 412))) {
            return;
        }
        super.dismiss();
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        AbsPopupDialog absPopupDialog;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if ((dialog instanceof AbsPopupDialog) && (absPopupDialog = (AbsPopupDialog) dialog) != null) {
            absPopupDialog.setCallbackDismiss(new ALambdaS862S0100000_31(this, 414));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, new ALambdaS159S1200000_31(this, manager, str, 16))) {
            return;
        }
        super.show(manager, str);
    }
}
