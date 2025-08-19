package kotlin.jvm.internal;

import X.AbstractC21352718aY;
import X.C09CU;
import X.C09CV;
import X.C18Y5;
import X.C2315108vS;
import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.GoodsDisplayTransitAnime;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.MGetCertificateTaskInfoResponse;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ALambdaS22S0500000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0500000_4 aLambdaS22S0500000_4, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aLambdaS22S0500000_4.l3;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) aLambdaS22S0500000_4.l1);
        }
        ViewGroup viewGroup2 = (ViewGroup) aLambdaS22S0500000_4.l3;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, (DuxTextView) aLambdaS22S0500000_4.l0);
        }
        GoodsDisplayTransitAnime goodsDisplayTransitAnime = (GoodsDisplayTransitAnime) aLambdaS22S0500000_4.l4;
        C18Y5 c18y5 = (C18Y5) aLambdaS22S0500000_4.l2;
        goodsDisplayTransitAnime.getClass();
        AbstractC21352718aY.LJI(c18y5, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0500000_4 aLambdaS22S0500000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (((LandscapePiPPresenter) aLambdaS22S0500000_4.l4).b != zBooleanValue) {
            if (((OIPiPService) aLambdaS22S0500000_4.l2).LJJIII(MapsKt__MapsKt.mapOf(TuplesKt.to("is_landscape_status", ProfileManager.VERSION), TuplesKt.to("is_landscape_first", String.valueOf(C2315108vS.LIZJ(Boolean.valueOf(((LandscapeFeedItem) aLambdaS22S0500000_4.l0).isFirst()))))))) {
                ((IPadPIPService) aLambdaS22S0500000_4.l1).LJJIFFI();
                ((LandscapePiPPresenter) aLambdaS22S0500000_4.l4).b = zBooleanValue;
            } else {
                ((LandscapePiPPresenter) aLambdaS22S0500000_4.l4).b = false;
            }
            DuxSwitch switchTail = ((MorePanelCommonItemView) aLambdaS22S0500000_4.l3).getSwitchTail();
            if (switchTail != null) {
                switchTail.setChecked(((LandscapePiPPresenter) aLambdaS22S0500000_4.l4).b);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0500000_4 aLambdaS22S0500000_4, Object obj) {
        List<CertificateTaskStruct> downloadInfos = ((MGetCertificateTaskInfoResponse) obj).getDownloadInfos();
        if (downloadInfos != null && !downloadInfos.isEmpty()) {
            for (CertificateTaskStruct certificateTaskStruct : downloadInfos) {
                if (certificateTaskStruct.getStatus() != 1) {
                    if (certificateTaskStruct.getStatus() == 2) {
                        CertificateTaskViewModel certificateTaskViewModel = (CertificateTaskViewModel) aLambdaS22S0500000_4.l3;
                        certificateTaskViewModel.g.setValue(C09CV.LIZ);
                    }
                    if (certificateTaskStruct.getStatus() == 3) {
                        CertificateTaskViewModel certificateTaskViewModel2 = (CertificateTaskViewModel) aLambdaS22S0500000_4.l3;
                        certificateTaskViewModel2.g.setValue(C09CU.LIZ);
                    }
                    for (CertificateTaskStruct certificateTaskStruct2 : (List) aLambdaS22S0500000_4.l0) {
                        if (Intrinsics.areEqual(certificateTaskStruct2.getDownloadId(), certificateTaskStruct.getDownloadId())) {
                            certificateTaskStruct2.setStatus(certificateTaskStruct.getStatus());
                            certificateTaskStruct2.setFileUrl(certificateTaskStruct.getFileUrl());
                        }
                    }
                }
            }
            ((CertificateTaskViewModel) aLambdaS22S0500000_4.l3).dl1();
            CertificateTaskViewModel certificateTaskViewModel3 = (CertificateTaskViewModel) aLambdaS22S0500000_4.l3;
            if (!certificateTaskViewModel3.h && !((Ref.BooleanRef) aLambdaS22S0500000_4.l1).element) {
                certificateTaskViewModel3.bl1().postDelayed((CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1) aLambdaS22S0500000_4.l4, ((Ref.LongRef) aLambdaS22S0500000_4.l2).element);
            }
        } else {
            QmiHandler.removeCallbacks2(((CertificateTaskViewModel) aLambdaS22S0500000_4.l3).bl1(), (CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1) aLambdaS22S0500000_4.l4);
            ((Ref.BooleanRef) aLambdaS22S0500000_4.l1).element = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0500000_4(LandscapePiPPresenter landscapePiPPresenter, OIPiPService oIPiPService, LandscapeFeedItem landscapeFeedItem, IPadPIPService iPadPIPService, MorePanelCommonItemView morePanelCommonItemView, int i) {
        super(1);
        this.$t = i;
        this.l4 = landscapePiPPresenter;
        this.l2 = oIPiPService;
        this.l0 = landscapeFeedItem;
        this.l1 = iPadPIPService;
        this.l3 = morePanelCommonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0500000_4(ViewGroup viewGroup, View view, DuxTextView duxTextView, GoodsDisplayTransitAnime goodsDisplayTransitAnime, C18Y5 c18y5, int i) {
        super(1);
        this.$t = i;
        this.l3 = viewGroup;
        this.l1 = view;
        this.l0 = duxTextView;
        this.l4 = goodsDisplayTransitAnime;
        this.l2 = c18y5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0500000_4(CertificateTaskViewModel certificateTaskViewModel, CertificateTaskViewModel certificateTaskViewModel2, CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1 certificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1, Ref.BooleanRef booleanRef, List<CertificateTaskStruct> list, Ref.LongRef longRef) {
        super(1);
        this.$t = longRef;
        this.l3 = certificateTaskViewModel;
        this.l4 = certificateTaskViewModel2;
        this.l1 = certificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1;
        this.l0 = booleanRef;
        this.l2 = list;
    }
}
