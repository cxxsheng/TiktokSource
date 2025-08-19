package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.C1219660hjd;
import X.C1219720hjj;
import X.C1227850hwq;
import X.C1I11;
import X.InterfaceC1297170jke;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.ai.basecore.component.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiDownloadHelper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiWebShareQrCodeParams;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes20.dex */
public final class SearchAiDownloadHelper {
    public final Activity LIZ;
    public final SearchAiShareQrChannelModel LIZIZ;
    public SharePackage LIZJ;
    public Job LIZLLL;
    public DoubleBallLoadingDialog LJ;
    public final C1219720hjj LJFF;
    public C1219660hjd LJI;
    public ViewGroup LJII;
    public final Observer<C1I11> LJIIIIZZ;

    public final void LIZ() {
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(this.LIZ, new DialogInterface.OnCancelListener() { // from class: X.0hkD
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Job job = this.a.LIZLLL;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.a.LJFF.LIZIZ();
            }
        });
        doubleBallLoadingDialog.setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
        this.LJ = doubleBallLoadingDialog;
        String strInvoke = this.LIZIZ.x.invoke();
        SearchAiShareQrChannelModel searchAiShareQrChannelModel = this.LIZIZ;
        this.LIZLLL = searchAiShareQrChannelModel.y.LIZ(this.LIZ, strInvoke, searchAiShareQrChannelModel.A, false, new ALambdaS910S0100000_26(this, 277));
    }

    public SearchAiDownloadHelper(FragmentActivity activity, SearchAiShareQrChannelModel channelModel, LinkDefaultSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channelModel, "channelModel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = activity;
        this.LIZIZ = channelModel;
        this.LIZJ = sharePackage;
        this.LJFF = new C1219720hjj();
        InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0hkC
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                SearchAiDownloadHelper searchAiDownloadHelper;
                C1219660hjd c1219660hjd;
                ViewGroup viewGroup;
                C1219720hjj c1219720hjj;
                Job job;
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                SearchAiDownloadHelper searchAiDownloadHelper2 = this.LIZ;
                Job job2 = searchAiDownloadHelper2.LIZLLL;
                if (job2 != null && !job2.isCancelled() && (job = searchAiDownloadHelper2.LIZLLL) != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                DoubleBallLoadingDialog doubleBallLoadingDialog = searchAiDownloadHelper2.LJ;
                if (doubleBallLoadingDialog != null && !doubleBallLoadingDialog.isCancel()) {
                    searchAiDownloadHelper2.LJFF.LIZIZ();
                }
                SearchAiWebShareQrCodeParams.Companion.getClass();
                if (SearchAiWebShareQrCodeParams.mayRedoScreenShot == 1 && (c1219660hjd = (searchAiDownloadHelper = this.LIZ).LJI) != null && (viewGroup = searchAiDownloadHelper.LJII) != null && (c1219720hjj = searchAiDownloadHelper.LJFF) != null) {
                    c1219720hjj.LIZ(viewGroup, c1219660hjd, new C1219670hje(false, null, null, 31), new ALambdaS963S0100000_26(searchAiDownloadHelper, 30), new ALambdaS963S0100000_26(searchAiDownloadHelper, 31));
                }
            }
        };
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        C1227850hwq c1227850hwq = new C1227850hwq(activity);
        duxWindowAdaptManager.getClass();
        this.LJIIIIZZ = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
    }
}
