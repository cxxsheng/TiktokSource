package kotlin.jvm.internal;

import X.C1303560jux;
import X.C1303600jv1;
import X.C1303610jv2;
import X.C1319580kKn;
import X.C1319820kLB;
import X.C1320460kMD;
import X.C1325550kUQ;
import X.C1325660kUb;
import X.C1653010t0a;
import X.C20037113Li;
import X.RunnableC780560Uct;
import android.app.Activity;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.FirstFrameAnimationDelayTime;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotSwitchWithRefreshPresenter;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget$getBaseVideoItemView$1;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS204S1100000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(HotSpotDetailActivity hotSpotDetailActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotSpotDetailActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(TeenMainPageFragment teenMainPageFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenMainPageFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        DuxToast.showText((Activity) aLambdaS204S1100000_28.l1, aLambdaS204S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        ((BaseCollectView) aLambdaS204S1100000_28.l1).rootView().setContentDescription(aLambdaS204S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        ((TeenDiggWidget$getBaseVideoItemView$1) aLambdaS204S1100000_28.l1).LJIILLIIL(aLambdaS204S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        C1303560jux c1303560jux = ((C1303600jv1) aLambdaS204S1100000_28.l1).e;
        if (c1303560jux != null) {
            C1303560jux.al1(c1303560jux, aLambdaS204S1100000_28.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        DuxToast.showText((Activity) aLambdaS204S1100000_28.l1, aLambdaS204S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        C1325550kUQ.LIZ((Activity) aLambdaS204S1100000_28.l1, aLambdaS204S1100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        TextView textView = ((BaseCollectView) aLambdaS204S1100000_28.l1).textView();
        if (textView != null) {
            textView.setText(aLambdaS204S1100000_28.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        C1303610jv2 c1303610jv2 = ((TeenMainPageFragment) aLambdaS204S1100000_28.l1).p;
        if (c1303610jv2 != null) {
            c1303610jv2.Zk1(aLambdaS204S1100000_28.s0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        return (C1319580kKn) ViewModelProviders.of((HotSpotDetailActivity) aLambdaS204S1100000_28.l1).get(aLambdaS204S1100000_28.s0, C1319580kKn.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        BdpHostMethodService bdpHostMethodService = (BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class);
        if (bdpHostMethodService != null) {
            bdpHostMethodService.dispatchHostEvent(aLambdaS204S1100000_28.s0, (JSONObject) aLambdaS204S1100000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        if (!((FeedMusicCoverPresenterNew) aLambdaS204S1100000_28.l1).A && !C20037113Li.LIZIZ().LJIIIIZZ) {
            final FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = (FeedMusicCoverPresenterNew) aLambdaS204S1100000_28.l1;
            feedMusicCoverPresenterNew.A = true;
            C1653010t0a c1653010t0a = C1653010t0a.LIZ;
            final String str = aLambdaS204S1100000_28.s0;
            c1653010t0a.LIZIZ(new RunnableC780560Uct(new Runnable() { // from class: X.0l4G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedMusicCoverPresenterNew.LJJJJZ(str);
                }
            }, false));
            return 0;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        HotSpotDetailPageFragment hotSpotDetailPageFragment;
        HotSpotMainViewModel hotSpotMainViewModel = ((HotSpotSwitchWithRefreshPresenter) aLambdaS204S1100000_28.l1).a;
        HotSpotParam hotSpotParamTW = null;
        if (hotSpotMainViewModel != null) {
            String str = aLambdaS204S1100000_28.s0;
            Intrinsics.checkNotNull(str);
            HotSpotMainViewModel.nl1(hotSpotMainViewModel, str, null);
        }
        C1319820kLB c1319820kLB = ((HotSpotSwitchWithRefreshPresenter) aLambdaS204S1100000_28.l1).b;
        if (c1319820kLB != null && (hotSpotDetailPageFragment = c1319820kLB.a) != null) {
            hotSpotParamTW = hotSpotDetailPageFragment.tW();
        }
        C1320460kMD.LIZ(hotSpotParamTW);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        if (Intrinsics.areEqual((Boolean) aLambdaS204S1100000_28.l1, Boolean.TRUE)) {
            Map map = (Map) ((ConcurrentHashMap) AirCompressManager.LJIILJJIL).get(aLambdaS204S1100000_28.s0);
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    ((IAirCompressListener) ((Map.Entry) it.next()).getValue()).onAirCompressFailed();
                }
            }
        } else {
            List list = (List) ((LinkedHashMap) AirCompressManager.LJIILIIL).get(aLambdaS204S1100000_28.s0);
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((IAirCompressListener) it2.next()).onAirCompressFailed();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        if (FYPAnimationDelayExperiment.LIZIZ() && !FYPAnimationDelayExperiment.LIZJ) {
            ((FeedAnimDelayHelper) aLambdaS204S1100000_28.l1).LIZJ = true;
        } else if (FirstFrameAnimationDelayTime.LIZ() != 0) {
            FeedAnimDelayHelper feedAnimDelayHelper = (FeedAnimDelayHelper) aLambdaS204S1100000_28.l1;
            feedAnimDelayHelper.LIZJ = false;
            String str = aLambdaS204S1100000_28.s0;
            if (str == null) {
                str = "";
            }
            feedAnimDelayHelper.LIZLLL = str;
            if (FirstFrameAnimationDelayTime.LIZ() > 0) {
                final FeedAnimDelayHelper feedAnimDelayHelper2 = (FeedAnimDelayHelper) aLambdaS204S1100000_28.l1;
                feedAnimDelayHelper2.LIZ.postDelayed(new Runnable() { // from class: X.0jr4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedAnimDelayHelper feedAnimDelayHelper3 = feedAnimDelayHelper2;
                        feedAnimDelayHelper3.LIZJ = true;
                        Iterator it = ((LinkedHashMap) feedAnimDelayHelper3.LIZIZ).values().iterator();
                        while (it.hasNext()) {
                            ((Runnable) it.next()).run();
                        }
                        ((LinkedHashMap) feedAnimDelayHelper2.LIZIZ).clear();
                    }
                }, FirstFrameAnimationDelayTime.LIZ());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS204S1100000_28 aLambdaS204S1100000_28) {
        Activity context = (Activity) aLambdaS204S1100000_28.l1;
        String pkgName = aLambdaS204S1100000_28.s0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        C1325550kUQ.LIZ = pkgName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeDownload: ");
        sb.append(pkgName);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        Integer numLIZJ = C1325660kUb.LIZJ(context, pkgName);
        if (numLIZJ != null) {
            int iIntValue = numLIZJ.intValue();
            if (Downloader.getInstance(context).canResume(iIntValue)) {
                Downloader.getInstance(context).resume(iIntValue);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("canResume false: ");
                sb2.append(pkgName);
                CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(TeenDiggWidget$getBaseVideoItemView$1 teenDiggWidget$getBaseVideoItemView$1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenDiggWidget$getBaseVideoItemView$1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(C1303600jv1 c1303600jv1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1303600jv1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(HotSpotSwitchWithRefreshPresenter hotSpotSwitchWithRefreshPresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotSpotSwitchWithRefreshPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(FeedMusicCoverPresenterNew feedMusicCoverPresenterNew, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedMusicCoverPresenterNew;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(Boolean bool, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bool;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(BaseCollectView baseCollectView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseCollectView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S1100000_28(FeedAnimDelayHelper feedAnimDelayHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedAnimDelayHelper;
        this.s0 = str;
    }
}
