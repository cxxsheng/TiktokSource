package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.AbstractC1069060doj;
import X.AbstractC1069140dor;
import X.AbstractC1082920eB5;
import X.C1069070dok;
import X.C1084170eD6;
import X.C1210230hUQ;
import X.C1219660hjd;
import X.C1219670hje;
import X.C1219720hjj;
import X.C1227850hwq;
import X.C1I11;
import X.InterfaceC1297170jke;
import X.InterfaceC1428105bg;
import android.content.DialogInterface;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.basecore.component.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.AiShareInfoPresenter;
import com.ss.android.ugc.aweme.share.QrCodeChannelPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes20.dex */
public final class SearchAiShareQrChannelPresenter extends QrCodeChannelPresenter {
    public Job e;
    public C1219720hjj f;
    public DoubleBallLoadingDialog g;
    public SearchAiShareQrChannelModel h;
    public C1219660hjd j;
    public ViewGroup k;

    /* renamed from: m, reason: collision with root package name */
    public Observer<C1I11> f12008m;
    public String i = "";
    public final SearchAiShareQrChannelPresenter$onWindowSizeChangedListener$1 l = new InterfaceC1297170jke() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelPresenter$onWindowSizeChangedListener$1
        @Override // X.InterfaceC1297170jke
        public final void onChange(C1I11 windowSizeUpdate) {
            boolean z;
            ViewGroup viewGroup;
            C1219720hjj c1219720hjj;
            Map<String, String> map;
            C1219720hjj c1219720hjj2;
            Job job;
            Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
            SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter = this.LIZ;
            Job job2 = searchAiShareQrChannelPresenter.e;
            if (job2 != null && !job2.isCancelled()) {
                z = true;
            } else {
                z = false;
            }
            PageFinder pageFinder = null;
            if (z && (job = searchAiShareQrChannelPresenter.e) != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            DoubleBallLoadingDialog doubleBallLoadingDialog = searchAiShareQrChannelPresenter.g;
            if (doubleBallLoadingDialog != null && !doubleBallLoadingDialog.isCancel() && (c1219720hjj2 = searchAiShareQrChannelPresenter.f) != null) {
                c1219720hjj2.LIZIZ();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            if (SearchAiWebShareQrCodeParams.mayRedoScreenShot == 1) {
                SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter2 = this.LIZ;
                ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(searchAiShareQrChannelPresenter2, 529);
                C1219660hjd c1219660hjd = searchAiShareQrChannelPresenter2.j;
                if (c1219660hjd != null && (viewGroup = searchAiShareQrChannelPresenter2.k) != null && (c1219720hjj = searchAiShareQrChannelPresenter2.f) != null) {
                    ALambdaS602S0200000_26 aLambdaS602S0200000_26 = new ALambdaS602S0200000_26(searchAiShareQrChannelPresenter2, (SearchAiShareQrChannelPresenter) aLambdaS857S0100000_26, (Function0<Boolean>) 7);
                    ALambdaS963S0100000_26 aLambdaS963S0100000_26 = new ALambdaS963S0100000_26(searchAiShareQrChannelPresenter2, 33);
                    SearchAiShareQrChannelModel searchAiShareQrChannelModel = searchAiShareQrChannelPresenter2.h;
                    if (searchAiShareQrChannelModel != null) {
                        map = searchAiShareQrChannelModel.B;
                        pageFinder = searchAiShareQrChannelModel.C;
                    } else {
                        map = null;
                    }
                    c1219720hjj.LIZ(viewGroup, c1219660hjd, new C1219670hje(false, map, pageFinder, 7), aLambdaS602S0200000_26, aLambdaS963S0100000_26);
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1219720hjj c1219720hjj = this.f;
        if (c1219720hjj != null) {
            c1219720hjj.release();
        }
        this.f12008m = null;
        this.e = null;
        this.g = null;
        DuxWindowAdaptManager.INSTANCE.getClass();
    }

    @Override // com.ss.android.ugc.aweme.share.QrCodeChannelPresenter, X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof SearchAiShareQrChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        this.f = new C1219720hjj();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type android.app.Activity");
        C1227850hwq c1227850hwq = new C1227850hwq(fragmentActivityActivity);
        SearchAiShareQrChannelPresenter$onWindowSizeChangedListener$1 searchAiShareQrChannelPresenter$onWindowSizeChangedListener$1 = this.l;
        duxWindowAdaptManager.getClass();
        this.f12008m = DuxWindowAdaptManager.LJ(c1227850hwq, true, searchAiShareQrChannelPresenter$onWindowSizeChangedListener$1);
        C1210230hUQ c1210230hUQ = ((SearchAiShareQrChannelModel) qModel2).D;
        if (c1210230hUQ != null) {
            ((ArrayList) c1210230hUQ.LIZ).add(new ALambdaS857S0100000_26(this, 527));
        }
        k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelPresenter.onBind.2
            @Override // X.InterfaceC1428105bg
            public final void LIZ() {
                String strInvoke;
                AiShareInfoPresenter aiShareInfoPresenter;
                Function0<String> function0;
                AbstractC1082920eB5 abstractC1082920eB5;
                C1084170eD6 c1084170eD6;
                SearchAiShareQrChannelModel searchAiShareQrChannelModel;
                final SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter = SearchAiShareQrChannelPresenter.this;
                ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(searchAiShareQrChannelPresenter, 528);
                AbstractC1069140dor abstractC1069140dorZ = searchAiShareQrChannelPresenter.Z();
                Job jobLIZ = null;
                Map<String, String> map = null;
                jobLIZ = null;
                if ((abstractC1069140dorZ instanceof SearchAiShareQrChannelModel) && (searchAiShareQrChannelModel = (SearchAiShareQrChannelModel) abstractC1069140dorZ) != null) {
                    searchAiShareQrChannelPresenter.h = searchAiShareQrChannelModel;
                }
                if (searchAiShareQrChannelPresenter.h == null) {
                    AbstractC1069060doj abstractC1069060doj = searchAiShareQrChannelPresenter.a0().l;
                    if ((abstractC1069060doj instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj) != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
                        c1084170eD6.LIZ(searchAiShareQrChannelPresenter.d, false);
                        return;
                    }
                    return;
                }
                DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(searchAiShareQrChannelPresenter.Z().getActivity(), new DialogInterface.OnCancelListener() { // from class: X.0hkF
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        Job job = searchAiShareQrChannelPresenter.e;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        C1219720hjj c1219720hjj = searchAiShareQrChannelPresenter.f;
                        if (c1219720hjj != null) {
                            c1219720hjj.LIZIZ();
                        }
                    }
                });
                doubleBallLoadingDialog.setCanceledOnTouchOutside(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                searchAiShareQrChannelPresenter.g = doubleBallLoadingDialog;
                SearchAiShareQrChannelModel searchAiShareQrChannelModel2 = searchAiShareQrChannelPresenter.h;
                if (searchAiShareQrChannelModel2 == null || (function0 = searchAiShareQrChannelModel2.x) == null || (strInvoke = function0.invoke()) == null) {
                    strInvoke = "";
                }
                searchAiShareQrChannelPresenter.i = strInvoke;
                SearchAiShareQrChannelModel searchAiShareQrChannelModel3 = searchAiShareQrChannelPresenter.h;
                if (searchAiShareQrChannelModel3 != null && (aiShareInfoPresenter = searchAiShareQrChannelModel3.y) != null) {
                    FragmentActivity activity = searchAiShareQrChannelPresenter.Z().getActivity();
                    String str = searchAiShareQrChannelPresenter.i;
                    Intrinsics.checkNotNull(str);
                    SearchAiShareQrChannelModel searchAiShareQrChannelModel4 = searchAiShareQrChannelPresenter.h;
                    if (searchAiShareQrChannelModel4 != null) {
                        map = searchAiShareQrChannelModel4.A;
                    }
                    jobLIZ = aiShareInfoPresenter.LIZ(activity, str, map, false, new ALambdaS499S0200000_26(searchAiShareQrChannelPresenter, (SearchAiShareQrChannelPresenter) aLambdaS857S0100000_26, (Function0<Boolean>) 46));
                }
                searchAiShareQrChannelPresenter.e = jobLIZ;
            }
        });
    }
}
