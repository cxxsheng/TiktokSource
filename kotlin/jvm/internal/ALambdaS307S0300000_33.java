package kotlin.jvm.internal;

import X.AnonymousClass0998;
import X.C0LMC;
import X.C1345490l0a;
import X.C1679380th7;
import X.C1693640u47;
import X.C1693940u4b;
import X.C1694610u5g;
import X.C1697090u9g;
import X.C1699130uCy;
import X.C500540JdJ;
import X.InterfaceC1655406Tl;
import X.InterfaceC1685090tqK;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.lynx.tasm.TemplateData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.FeedBottomLongRelatedBarProvider;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAddCacheVideoModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1;
import com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.AddCacheVideoAction;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerUseAnniexCardExperment;
import com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.popup.PlayletAnnieXCardDialog;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.playlet.pocket.PlayletStatus;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdBottomModule;
import com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletBottomRootModule;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.RelatedVideoStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS307S0300000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(FeedBottomLongRelatedBarProvider feedBottomLongRelatedBarProvider, VideoItemParams videoItemParams, RelatedVideoStruct relatedVideoStruct, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedBottomLongRelatedBarProvider;
        this.l1 = videoItemParams;
        this.l0 = relatedVideoStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(QUIManager qUIManager, QUIModule qUIModule, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = qUIManager;
        this.l1 = qUIModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(QUIManager qUIManager, QUIModule qUIModule, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = qUIManager;
        this.l1 = qUIModule;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS307S0300000_33(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = seriesVideoPlayDetailPageFragment;
        this.l1 = seriesVideoPlayDetailPageFragment2;
        this.l0 = view;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        ((AsyncQUIManager) aLambdaS307S0300000_33.l2).LIZJ((Class) aLambdaS307S0300000_33.l1, (QModel) aLambdaS307S0300000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        ((AsyncQUIManager) aLambdaS307S0300000_33.l2).LIZJ((Class) aLambdaS307S0300000_33.l1, (QModel) aLambdaS307S0300000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        ((AsyncQUIManager) aLambdaS307S0300000_33.l2).LIZJ((Class) aLambdaS307S0300000_33.l1, (QModel) aLambdaS307S0300000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        ((FeedBottomLongRelatedBarProvider) aLambdaS307S0300000_33.l2).LJIIZILJ((VideoItemParams) aLambdaS307S0300000_33.l1, (RelatedVideoStruct) aLambdaS307S0300000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        int i;
        String enterFrom = ((LPPAddCacheVideoModule) aLambdaS307S0300000_33.l2).getEnterFrom();
        if (C1699130uCy.LJIIIIZZ((Aweme) aLambdaS307S0300000_33.l0)) {
            i = 3;
        } else {
            i = 2;
        }
        OfflineReportEvent.LJIILIIL(1, i, enterFrom);
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIJJI((Aweme) aLambdaS307S0300000_33.l0);
        DownLoadUtils.LJIIIZ(DownLoadUtils.LIZ, (Context) aLambdaS307S0300000_33.l1, ((LPPAddCacheVideoModule) aLambdaS307S0300000_33.l2).getEnterFrom(), null, 60);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        int i;
        String str = ((AddCacheVideoAction) aLambdaS307S0300000_33.l2).c;
        if (C1699130uCy.LJIIIIZZ((Aweme) aLambdaS307S0300000_33.l0)) {
            i = 3;
        } else {
            i = 2;
        }
        OfflineReportEvent.LJIILIIL(1, i, str);
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIJJI(((AddCacheVideoAction) aLambdaS307S0300000_33.l2).b);
        DownLoadUtils.LJIIIZ(DownLoadUtils.LIZ, (Context) aLambdaS307S0300000_33.l1, ((AddCacheVideoAction) aLambdaS307S0300000_33.l2).c, null, 60);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        Function0 function0 = (Function0) aLambdaS307S0300000_33.l0;
        if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
            QUIManager qUIManager = (QUIManager) aLambdaS307S0300000_33.l2;
            qUIManager.buildModule((QUIModule) aLambdaS307S0300000_33.l1, qUIManager.getContext());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        boolean z;
        QUIManager qUIManager = (QUIManager) aLambdaS307S0300000_33.l2;
        QUIModule qUIModule = (QUIModule) aLambdaS307S0300000_33.l1;
        QModel qModel = (QModel) aLambdaS307S0300000_33.l0;
        if (qUIManager.getBindInnerOpt() && !((QUIManager) aLambdaS307S0300000_33.l2).getWork().LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        QUIManager.updateVisibility$default(qUIManager, qUIModule, qModel, false, z, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        if (((QUIManager) aLambdaS307S0300000_33.l2).getDEBUG_TRACE()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildModule:");
            sb.append(((QUIModule) aLambdaS307S0300000_33.l1).getClass().getSimpleName());
            Trace.beginSection(StringBuilderCache.release(sb));
        }
        ((QUIManager) aLambdaS307S0300000_33.l2).buildModule((QUIModule) aLambdaS307S0300000_33.l1, (Context) aLambdaS307S0300000_33.l0);
        if (((QUIManager) aLambdaS307S0300000_33.l2).getDEBUG_TRACE()) {
            Trace.endSection();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FragmentActivity activity = ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).getActivity();
        if (activity != null) {
            View view = (View) aLambdaS307S0300000_33.l1;
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tq_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                seriesVideoPlayDetailPageFragment.H3.init((QUIModule) new PlayletBottomRootModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, seriesVideoPlayDetailPageFragment.KV().getDetailFeedContext()), (Context) activity, true);
            } else {
                seriesVideoPlayDetailPageFragment.BW("pocket_bottom_bar");
            }
        } else {
            ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).BW("activity");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS307S0300000_33.l1, R.id.tm6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
            ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).BW("playlet_bottom");
        } else {
            QUIManager qUIManager = ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).C3;
            PlayletAdBottomModule playletAdBottomModule = new PlayletAdBottomModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            Context context = ((View) aLambdaS307S0300000_33.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(playletAdBottomModule, context, (SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2);
        }
        ((Function0) aLambdaS307S0300000_33.l0).invoke();
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment2 = (SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2;
        View view2 = (View) aLambdaS307S0300000_33.l1;
        if (((Boolean) seriesVideoPlayDetailPageFragment2.q4.getValue()).booleanValue() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tm6)) != null) {
            QUIManager qUIManager2 = seriesVideoPlayDetailPageFragment2.o3;
            DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1 defaultFeedBottomModuleWrapper$getEmptyQUIModule$1LJI = DefaultFeedBottomModuleWrapper.LJIIIIZZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Context context2 = seriesVideoPlayDetailPageFragment2.getContext();
            Intrinsics.checkNotNull(context2);
            qUIManager2.init(defaultFeedBottomModuleWrapper$getEmptyQUIModule$1LJI, context2, seriesVideoPlayDetailPageFragment2);
            QUIManager qUIManager3 = seriesVideoPlayDetailPageFragment2.o3;
            DefaultFeedBottomModuleWrapper.LJIIIIZZ().LJII();
            Intrinsics.checkNotNull(null);
            IFeedBottomModuleWrapper iFeedBottomModuleWrapperLJIIIIZZ = DefaultFeedBottomModuleWrapper.LJIIIIZZ();
            C0LMC c0lmc = seriesVideoPlayDetailPageFragment2.u;
            Intrinsics.checkNotNullExpressionValue(c0lmc, "getDetailFragmentPanel(...)");
            seriesVideoPlayDetailPageFragment2.q.getEventType();
            iFeedBottomModuleWrapperLJIIIIZZ.LJ(c0lmc);
            qUIManager3.bind(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS307S0300000_33 aLambdaS307S0300000_33) throws Resources.NotFoundException {
        PlayletStatus playletStatus = (PlayletStatus) aLambdaS307S0300000_33.l0;
        if (playletStatus == PlayletStatus.OFFLINE) {
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2;
            String string = seriesVideoPlayDetailPageFragment.c.getContext().getResources().getString(R.string.__res_0x7f1167d9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            seriesVideoPlayDetailPageFragment.yW(string);
        } else if (playletStatus == PlayletStatus.BLACKLISTED) {
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment2 = (SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2;
            String string2 = seriesVideoPlayDetailPageFragment2.c.getContext().getResources().getString(R.string.__res_0x7f11679e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            seriesVideoPlayDetailPageFragment2.yW(string2);
        }
        ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).c.showError();
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS307S0300000_33.l1, R.id.back_btn)).setImageDrawable(ContextCompat.getDrawable(((View) aLambdaS307S0300000_33.l1).getContext(), R.drawable.__res_0x7f084c2a));
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS307S0300000_33.l1, R.id.ka__res_0x7f0a4648)).setImageDrawable(ContextCompat.getDrawable(((View) aLambdaS307S0300000_33.l1).getContext(), R.drawable.__res_0x7f084c28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS307S0300000_33.l1, R.id.f0v).setVisibility(8);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).l;
        Intrinsics.checkNotNullExpressionValue(feedSwipeRefreshLayout, "access$getMRefreshLayout$p$s-153223032(...)");
        ViewExtensionsKt.setEnable(feedSwipeRefreshLayout, false);
        C1679380th7 c1679380th7 = ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).u.I;
        if (c1679380th7 != null) {
            c1679380th7.LIZ(8, "series offline");
        }
        View view = ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).U;
        if (view != null) {
            view.setVisibility(8);
        }
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment3 = (SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2;
        seriesVideoPlayDetailPageFragment3.b4 = false;
        ImmersionBar immersionBar = seriesVideoPlayDetailPageFragment3.g2;
        if (immersionBar != null) {
            immersionBar.statusBarColor(R.color.white);
            immersionBar.statusBarDarkFont(true);
            immersionBar.init();
        }
        ((SeriesVideoPlayDetailPageFragment) aLambdaS307S0300000_33.l2).hW().hide();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        DoubleBallLoadingDialog doubleBallLoadingDialog;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        PlayletPlayIAAPageTask playletPlayIAAPageTask = (PlayletPlayIAAPageTask) aLambdaS307S0300000_33.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS307S0300000_33.l0;
        Aweme aweme = (Aweme) aLambdaS307S0300000_33.l1;
        if (playletPlayIAAPageTask.LIZ != null && ((doubleBallLoadingDialog = playletPlayIAAPageTask.LJIIJ) == null || !doubleBallLoadingDialog.isShowing())) {
            if (!fragmentActivity.isFinishing()) {
                C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0u4r
                    @Override // X.InterfaceC1655406Tl
                    public final void LIZ() {
                    }
                };
                c1345490l0a.getClass();
                DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(fragmentActivity, cancelType, interfaceC1655406Tl);
                doubleBallLoadingDialogLIZIZ.setNoMessage();
                doubleBallLoadingDialogLIZIZ.setBackgroundEmpty();
                playletPlayIAAPageTask.LJIIJ = doubleBallLoadingDialogLIZIZ;
            }
            HashMap map = new HashMap();
            String aid = null;
            map.putAll(C500540JdJ.LIZIZ.LIZIZ(aweme, null));
            map.putAll(C1694610u5g.LIZIZ.LJII(playletPlayIAAPageTask.LJ));
            map.put("enter_from", playletPlayIAAPageTask.LIZIZ);
            map.put("previous_page", playletPlayIAAPageTask.LIZJ);
            String playletFromGroupId = aweme.getPlayletFromGroupId();
            if (playletFromGroupId == null) {
                playletFromGroupId = playletPlayIAAPageTask.LIZLLL;
            }
            map.put("from_group_id", playletFromGroupId);
            String playSlideMethod = aweme.getPlaySlideMethod();
            if (playSlideMethod == null) {
                playSlideMethod = "";
            }
            map.put("play_video_method", playSlideMethod);
            map.put("ce_paid_entrance", CePaidEntrance.AD_PANEL.getValue());
            map.put("is_landscape_status", "0");
            String aid2 = aweme.getAid();
            Aweme aweme2 = playletPlayIAAPageTask.LJIIJJI;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            if (TextUtils.equals(aid2, aid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(playletPlayIAAPageTask.LIZIZ);
                sb.append('_');
                sb.append(playletPlayIAAPageTask.LJI.hashCode());
                String strRelease = StringBuilderCache.release(sb);
                IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL != null && (interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aweme.getAid(), strRelease)) != null && interfaceC1685090tqKLJI.isActive()) {
                    interfaceC1685090tqKLJI.LJJIII(map, Boolean.FALSE, false, new ALambdaS506S0200000_33(playletPlayIAAPageTask, aweme, 86));
                } else {
                    playletPlayIAAPageTask.LJFF(aweme, fragmentActivity, map);
                }
            } else {
                playletPlayIAAPageTask.LJFF(aweme, fragmentActivity, map);
            }
        }
        PlayletPlayIAAPageTask playletPlayIAAPageTask2 = (PlayletPlayIAAPageTask) aLambdaS307S0300000_33.l2;
        Aweme aweme3 = (Aweme) aLambdaS307S0300000_33.l1;
        C1697090u9g.LJIILJJIL(playletPlayIAAPageTask2.LIZIZ, "ce_iaacontent_freeenter_click", playletPlayIAAPageTask2.LJ(aweme3), aweme3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        AnonymousClass0998 anonymousClass0998;
        RePurchaseVM rePurchaseVM;
        Map<String, Boolean> map;
        Map<String, AnonymousClass0998> map2;
        RePurchaseVM rePurchaseVM2 = (RePurchaseVM) ((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).f11526O.getValue();
        if (rePurchaseVM2 != null && (map2 = rePurchaseVM2.a) != null) {
            anonymousClass0998 = (AnonymousClass0998) ((LinkedHashMap) map2).get(((C1693940u4b) aLambdaS307S0300000_33.l0).LIZIZ);
        } else {
            anonymousClass0998 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1693640u47) aLambdaS307S0300000_33.l1).LIZIZ);
        sb.append('_');
        sb.append(((C1693640u47) aLambdaS307S0300000_33.l1).LJ);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = ((C1693640u47) aLambdaS307S0300000_33.l1).LJIIJ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            if (TextUtils.equals(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).getEventType(), "playlet")) {
                DuxToast.showText(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).LJJLIIJ().getApplicationContext(), "已开启自动解锁本剧");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SeriesPaymentRefreshComponent[");
                sb2.append(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).hashCode());
                sb2.append(']');
                ALog.i(StringBuilderCache.release(sb2), "show toast for auto_unlock");
            }
        } else if (Intrinsics.areEqual(((C1693640u47) aLambdaS307S0300000_33.l1).LJIIIZ, bool2)) {
            DuxToast.showSuccessToast(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).LJJLIIJ().getApplicationContext(), "解锁成功");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SeriesPaymentRefreshComponent[");
            sb3.append(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).hashCode());
            sb3.append(']');
            ALog.i(StringBuilderCache.release(sb3), "show toast for recharge");
        } else if (anonymousClass0998 != null && anonymousClass0998.LIZ && Intrinsics.areEqual(((C1693640u47) aLambdaS307S0300000_33.l1).LJIIIIZZ, bool2) && (rePurchaseVM = (RePurchaseVM) ((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).f11526O.getValue()) != null && (map = rePurchaseVM.k) != null && !map.containsKey(strRelease)) {
            DuxToast.showSuccessToast(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).LJJLIIJ().getApplicationContext(), "支付成功");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SeriesPaymentRefreshComponent[");
            sb4.append(((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).hashCode());
            sb4.append(']');
            ALog.i(StringBuilderCache.release(sb4), "show toast for repurchase");
            ((RePurchaseVM) ((SeriesPaymentRefreshComponent) aLambdaS307S0300000_33.l2).f11526O.getValue()).k.put(strRelease, bool2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS307S0300000_33 aLambdaS307S0300000_33) {
        String string;
        String string2;
        String string3;
        ViewParent parent;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        String aid;
        AnnieXLynxView annieXLynxViewCreateLynxView;
        try {
            PlayletAnnieXCardDialog playletAnnieXCardDialog = (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2;
            if (playletAnnieXCardDialog.annieView == null) {
                FragmentActivity fragmentActivity = playletAnnieXCardDialog.getFragmentActivity();
                if (fragmentActivity != null) {
                    annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, fragmentActivity, (AnnieXLynxModel) aLambdaS307S0300000_33.l0);
                } else {
                    annieXLynxViewCreateLynxView = null;
                }
                playletAnnieXCardDialog.annieView = annieXLynxViewCreateLynxView;
            }
            Intrinsics.areEqual(((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).currentCardType, "iap_ent_bill");
            long jCurrentTimeMillis = System.currentTimeMillis();
            TemplateData globalProps = ((AnnieXLynxModel) aLambdaS307S0300000_33.l0).getGlobalProps();
            if (globalProps != null) {
                globalProps.put("ce_open_time", Long.valueOf(jCurrentTimeMillis));
            }
            AnnieXLynxView annieXLynxView = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).annieView;
            if (annieXLynxView != null) {
                annieXLynxView.markOpenTime((AnnieXLynxModel) aLambdaS307S0300000_33.l0, Long.valueOf(jCurrentTimeMillis));
            }
            AnnieXLynxView annieXLynxView2 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).annieView;
            if (annieXLynxView2 != null) {
                annieXLynxView2.setExtraTiming(MapsKt__MapsKt.hashMapOf(TuplesKt.to("open_time", Long.valueOf(jCurrentTimeMillis))));
            }
            String logTag = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getLogTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAnnieX before loadUrl open_time=");
            sb.append(jCurrentTimeMillis);
            ALog.d(logTag, StringBuilderCache.release(sb));
            if (StringExtKt.isNotNullOrEmpty(((AnnieXLynxModel) aLambdaS307S0300000_33.l0).getUrl())) {
                Aweme aweme = (Aweme) aLambdaS307S0300000_33.l1;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.START_LOAD_URI);
                PlayletAnnieXCardDialog playletAnnieXCardDialog2 = (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2;
                AnnieXLynxView annieXLynxView3 = playletAnnieXCardDialog2.annieView;
                if (annieXLynxView3 != null) {
                    annieXLynxView3.load((AnnieXLynxModel) aLambdaS307S0300000_33.l0, playletAnnieXCardDialog2.createContentProviderFactory(), (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2);
                }
            }
            String logTag2 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getLogTag();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initAnnieX loadUrl ");
            Uri currentUri = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getCurrentUri();
            if (currentUri != null) {
                string3 = currentUri.toString();
            } else {
                string3 = null;
            }
            sb2.append(string3);
            ALog.d(logTag2, StringBuilderCache.release(sb2));
            try {
                FrameLayout frameLayout2 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).annieContainer;
                if (frameLayout2 != null && frameLayout2.getChildCount() > 0 && (frameLayout = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).annieContainer) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                AnnieXLynxView annieXLynxView4 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).annieView;
                if (annieXLynxView4 != null) {
                    parent = annieXLynxView4.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).annieView);
                }
                if (((Number) PlayletInnerUseAnniexCardExperment.LIZIZ.getValue()).intValue() == 1) {
                    EventCenter.registerJsEventSubscriber("pay_panel_visit_recall", (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2);
                    EventCenter.registerJsEventSubscriber("ent_bill_pay_status_change", (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2);
                    EventCenter.registerJsEventSubscriber("annie_ent_bill_panel_close", (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2);
                    ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).hasRegiterFeEventCenter = true;
                }
                PlayletAnnieXCardDialog playletAnnieXCardDialog3 = (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2;
                FrameLayout frameLayout3 = playletAnnieXCardDialog3.annieContainer;
                if (frameLayout3 != null) {
                    frameLayout3.addView(playletAnnieXCardDialog3.annieView, -1, -1);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.PlayletAnnieXCardDialog$initAnnieView$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                String logTag3 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getLogTag();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load Annie View to Parent error,");
                sb3.append(e);
                ALog.e(logTag3, StringBuilderCache.release(sb3));
                PlayletAnnieXCardDialog playletAnnieXCardDialog4 = (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2;
                playletAnnieXCardDialog4.annieView = null;
                playletAnnieXCardDialog4.setViewsState(false, "load Annie View to Parent error");
                Lazy lazy = PaymentTeaPerformance.LIZ;
                PaymentTeaPerformance.LJ(104, ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).currentClientSessionId, String.valueOf(e.getMessage()));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.po.PlayletAnnieXCardDialog$initAnnieView$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String logTag4 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getLogTag();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" initAnnieX loadUrl fail ");
            Uri currentUri2 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getCurrentUri();
            if (currentUri2 != null) {
                string = currentUri2.toString();
            } else {
                string = null;
            }
            sb4.append(string);
            sb4.append(", e:");
            sb4.append(e2);
            ALog.e(logTag4, StringBuilderCache.release(sb4));
            ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getLogTag();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" initAnnieX loadUrl fail ");
            Uri currentUri3 = ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).getCurrentUri();
            if (currentUri3 != null) {
                string2 = currentUri3.toString();
            } else {
                string2 = null;
            }
            sb5.append(string2);
            sb5.append(", e:");
            sb5.append(e2);
            StringBuilderCache.release(sb5);
            PlayletAnnieXCardDialog playletAnnieXCardDialog5 = (PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2;
            playletAnnieXCardDialog5.annieView = null;
            playletAnnieXCardDialog5.setViewsState(false, "initAnnieX loadUrl fail");
            Lazy lazy2 = PaymentTeaPerformance.LIZ;
            PaymentTeaPerformance.LJ(103, ((PlayletAnnieXCardDialog) aLambdaS307S0300000_33.l2).currentClientSessionId, String.valueOf(e2.getMessage()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(LPPAddCacheVideoModule lPPAddCacheVideoModule, Aweme aweme, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = lPPAddCacheVideoModule;
        this.l0 = aweme;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(PlayletPlayIAAPageTask playletPlayIAAPageTask, FragmentActivity fragmentActivity, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = playletPlayIAAPageTask;
        this.l0 = fragmentActivity;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(SeriesPaymentRefreshComponent seriesPaymentRefreshComponent, C1693940u4b c1693940u4b, C1693640u47 c1693640u47, int i) {
        super(0);
        this.$t = i;
        this.l2 = seriesPaymentRefreshComponent;
        this.l0 = c1693940u4b;
        this.l1 = c1693640u47;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS307S0300000_33(AsyncQUIManager asyncQUIManager, AsyncQUIManager asyncQUIManager2, QModel qModel, Class<Object> cls) {
        super(0);
        this.$t = cls;
        this.l2 = asyncQUIManager;
        this.l0 = asyncQUIManager2;
        this.l1 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(PlayletAnnieXCardDialog playletAnnieXCardDialog, AnnieXLynxModel annieXLynxModel, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = playletAnnieXCardDialog;
        this.l0 = annieXLynxModel;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(AddCacheVideoAction addCacheVideoAction, Aweme aweme, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = addCacheVideoAction;
        this.l0 = aweme;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS307S0300000_33(PlayletStatus playletStatus, SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = playletStatus;
        this.l2 = seriesVideoPlayDetailPageFragment;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS307S0300000_33(Function0 function0, Function0<Boolean> function02, QUIManager qUIManager, QUIModule qUIModule) {
        super(0);
        this.$t = qUIModule;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = qUIManager;
    }
}
