package com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel;

import X.AbstractC1069060doj;
import X.AbstractC1082920eB5;
import X.C1065070diI;
import X.C1069070dok;
import X.C1081220e8L;
import X.C782320Ufj;
import X.C865303Jo;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS73S0100000_36;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LandscapeTitlePresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DialogFragment dialogFragment;
        C782320Ufj c782320Ufj;
        MutableLiveData<Boolean> mutableLiveData;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof C1081220e8L)) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5b);
        if (textView != null) {
            C1081220e8L c1081220e8L = (C1081220e8L) qModel2;
            if (c1081220e8L.s.length() > 0) {
                textView.setText(c1081220e8L.s);
            }
        }
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        SharePackage sharePackageLIZIZ = null;
        if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (c782320Ufj = (C782320Ufj) C1065070diI.LIZ((C1069070dok) qModel, C782320Ufj.class, null)) != null && (mutableLiveData = c782320Ufj.a) != null) {
            mutableLiveData.observe(dialogFragment, new C865303Jo(new ALambdaS908S0100000_24(textView, 638)));
        }
        AbstractC1069060doj abstractC1069060doj2 = c1069070dok.l;
        boolean z = abstractC1069060doj2 instanceof AbstractC1082920eB5;
        if (abstractC1069060doj2 != null) {
            sharePackageLIZIZ = abstractC1069060doj2.LIZIZ();
        }
        if (IMProxy.get().getExperimentService().LJJLIIIJJI()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dr__res_0x7f0a1cb2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS73S0100000_36(sharePackageLIZIZ, 72));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.et_search_kw);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._39o_res_0x7f0ac3fb);
            if (IMProxy.get().getExperimentService().LJJJLZIJ()) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                ViewExtensionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                ViewExtensionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            } else if (IMProxy.get().getExperimentService().LLIIZ()) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                ViewExtensionKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                ViewExtensionKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bj2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && ((C1081220e8L) qModel2).r) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS25S0300000_24(qModel, sharePackageLIZIZ, this, 34));
        }
    }
}
