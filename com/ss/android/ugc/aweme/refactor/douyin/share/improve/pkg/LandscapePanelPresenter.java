package com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg;

import X.AbstractC1069060doj;
import X.C03HZ;
import X.C1065070diI;
import X.C1069070dok;
import X.C689430QuI;
import X.C782320Ufj;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class LandscapePanelPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        RelativeLayout relativeLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        DialogFragment dialogFragment;
        C782320Ufj c782320Ufj;
        MutableLiveData<Boolean> mutableLiveData;
        SharePackage sharePackageLIZIZ;
        Bundle extras;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        getView().setClickable(true);
        C1069070dok c1069070dok = (C1069070dok) qModel;
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null && (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) != null && (extras = sharePackageLIZIZ.getExtras()) != null) {
            extras.putInt("dialog_ui_mode", ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey());
        }
        View view = c1069070dok.g;
        if (view != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        } else {
            relativeLayout = null;
        }
        AbstractC1069060doj abstractC1069060doj2 = c1069070dok.l;
        if (abstractC1069060doj2 != null && (dialogFragment = abstractC1069060doj2.LIZLLL) != null && (c782320Ufj = (C782320Ufj) C1065070diI.LIZ((C1069070dok) qModel, C782320Ufj.class, null)) != null && (mutableLiveData = c782320Ufj.b) != null) {
            mutableLiveData.observe(dialogFragment, new C03HZ(new ALambdaS908S0100000_24(relativeLayout, 584)));
        }
        View view2 = c1069070dok.g;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x4__res_0x7f0a9d66)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.width = C689430QuI.LIZ(375);
        }
    }
}
