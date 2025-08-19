package com.ss.android.ugc.aweme.feed.multi_device_resume;

import X.C0LO7;
import X.C1025120cfr;
import X.C12E9;
import X.C1679440thD;
import X.C1679480thH;
import X.C1679510thK;
import X.C1690660tzJ;
import X.C1D7C;
import X.C287560B8t;
import X.InterfaceC1658790t9u;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668680tPr;
import X.InterfaceC2264641Ddj;
import X.InterfaceC861103Hy;
import Y.AConsumerS120S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multi_device_resume.MultiDeviceResumeComponent;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeAutoSetting;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumeLongConnClient;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceLogParams;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiCastScanExperiment;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeComponent extends IExtendBusinessFeedComponent<InterfaceC861103Hy, InterfaceC1658790t9u> {
    public static final /* synthetic */ int v = 0;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f9916m;
    public C1679440thD n;
    public C1679440thD o;
    public boolean p;
    public boolean q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9917t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MultiDeviceResumeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC861103Hy> LJL() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC1658790t9u> LJLIL() {
        return InterfaceC1658790t9u.class;
    }

    public final void LJLL() {
        QPlayVM qPlayVM;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && fragmentP.getActivity() != null && (qPlayVM = (QPlayVM) this.f9917t.getValue()) != null) {
            qPlayVM.c.observe(fragmentP, (Observer) this.s.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.f9916m;
        if (disposable != null) {
            disposable.dispose();
            this.f9916m = null;
        }
        if (!C1D7C.LJ()) {
            MultiDeviceResumePostman.LIZ.getClass();
            MultiDeviceResumeLongConnClient multiDeviceResumeLongConnClient = (MultiDeviceResumeLongConnClient) MultiDeviceResumePostman.LJ.getValue();
            multiDeviceResumeLongConnClient.getClass();
            WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
            wsServiceManager.getWsChannelBridgeService().unRegisterConnectStateListener((C12E9) multiDeviceResumeLongConnClient.LIZLLL.getValue());
            wsServiceManager.getWsChannelBridgeService().unregisterDataReceiveListener((PsmIdentifier) multiDeviceResumeLongConnClient.LIZJ.getValue(), (WsDataReceiveListener) multiDeviceResumeLongConnClient.LJ.getValue());
            try {
                CoroutineScope coroutineScope = MultiDeviceResumePostman.LJFF;
                if (coroutineScope != null) {
                    CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                }
                MultiDeviceResumePostman.LJFF = null;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.n.mul62", "stowor", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            MultiDeviceResumePostman.LIZ.getClass();
            MultiDeviceResumePostman.LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        if (((Boolean) MultiCastScanExperiment.LIZIZ.getValue()).booleanValue()) {
            C287560B8t.a.getClass();
            if (C287560B8t.e) {
                C287560B8t.d.setValue(Boolean.TRUE);
            }
        }
        if (this.p) {
            this.p = false;
            if (MultiDeviceResumeExperiment.LIZJ().LJIL() == 1) {
                MultiDeviceResumePostman multiDeviceResumePostman = MultiDeviceResumePostman.LIZ;
                multiDeviceResumePostman.getClass();
                MultiDeviceResumePostman.LIZIZ = System.currentTimeMillis();
                multiDeviceResumePostman.LIZ();
            }
        }
    }

    public final boolean LJLJL() {
        int iIntValue;
        int iIntValue2;
        int awemeType;
        Integer numValueOf;
        Lazy lazy = MultiDeviceResumeUtils.LIZ;
        if (!MultiDeviceResumeUtils.LIZ(getCurrentAweme())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("contentSatisfyCondition: !awemeCondition, aweme type: ");
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                numValueOf = Integer.valueOf(currentAweme.getAwemeType());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            return false;
        }
        List<Integer> excludeAwemeType = MultiDeviceResumeAutoSetting.getExcludeAwemeType();
        if (excludeAwemeType != null) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                awemeType = currentAweme2.getAwemeType();
            } else {
                awemeType = 0;
            }
            if (excludeAwemeType.contains(Integer.valueOf(awemeType))) {
                return false;
            }
        }
        long jLIZIZ = MultiDeviceResumeUtils.LIZIZ(this.a.feedPlayerContext().LJIIJ());
        long duration = this.a.feedPlayerContext().LJIIJ().getDuration() / 1000;
        int iLJIILJJIL = this.a.feedPlayerContext().LJIIJ().LJIILJJIL();
        long j = duration - jLIZIZ;
        if (MultiDeviceResumeAutoSetting.isEnableAutoPlay()) {
            try {
                if (jLIZIZ < MultiDeviceResumeAutoSetting.getProgress()) {
                    return false;
                }
                for (Map<String, Integer> map : MultiDeviceResumeAutoSetting.getDurationCategory()) {
                    Integer num = map.get("upper_bound");
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (duration < iIntValue) {
                        Integer num2 = map.get("left_time");
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        if (j <= iIntValue2) {
                            return false;
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.mul99", "canautplopt", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        if (iLJIILJJIL != 0 || jLIZIZ < MultiDeviceResumeExperiment.LIZJ().LJIJJ() || j < MultiDeviceResumeExperiment.LIZJ().LJIJJLI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.q = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.q = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
        C1679510thK.LJFF = MultiDeviceResumeNewExperiment.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) throws JSONException {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.q = true;
        if (MultiDeviceResumeNewExperiment.LIZJ() && MultiDeviceResumeNewExperiment.LIZ()) {
            C1679440thD c1679440thD = this.o;
            if (c1679440thD != null && (awemeLIZIZ = c1679440thD.LIZIZ()) != null) {
                LJLJJLL(awemeLIZIZ, c1679440thD.LJIIIIZZ(), c1679440thD.LIZ(), c1679440thD.LJIILIIL, c1679440thD.LJI());
            }
            this.o = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceResumeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.r = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 331));
        this.s = FeedDescExternalKt.LIZLLL(new ALambdaS558S0200000_33(this, feedContext, 26));
        this.f9917t = FeedDescExternalKt.LIZLLL(new ALambdaS832S0100000_1(feedContext, 204));
        Lazy lazyLIZLLL = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 330));
        this.u = lazyLIZLLL;
        if (C1D7C.LJ() && MultiDeviceResumeNewExperiment.LIZJ()) {
            MultiDeviceResumePostman multiDeviceResumePostman = MultiDeviceResumePostman.LIZ;
            MultiDeviceResumeComponent$mdrMessageReceiver$2$1 multiDeviceResumeComponent$mdrMessageReceiver$2$1 = (MultiDeviceResumeComponent$mdrMessageReceiver$2$1) lazyLIZLLL.getValue();
            multiDeviceResumePostman.getClass();
            MultiDeviceResumePostman.LIZJ = multiDeviceResumeComponent$mdrMessageReceiver$2$1;
            multiDeviceResumePostman.LIZLLL();
        }
        C1679510thK.LJFF = MultiDeviceResumeNewExperiment.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) throws JSONException {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        C1679440thD c1679440thD = this.o;
        if (c1679440thD != null && (awemeLIZIZ = c1679440thD.LIZIZ()) != null) {
            LJLJJLL(awemeLIZIZ, c1679440thD.LJIIIIZZ(), c1679440thD.LIZ(), c1679440thD.LJIILIIL, c1679440thD.LJI());
        }
        this.o = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!C1D7C.LJ()) {
            MultiDeviceResumePostman multiDeviceResumePostman = MultiDeviceResumePostman.LIZ;
            MultiDeviceResumeComponent$mdrMessageReceiver$2$1 multiDeviceResumeComponent$mdrMessageReceiver$2$1 = (MultiDeviceResumeComponent$mdrMessageReceiver$2$1) this.u.getValue();
            multiDeviceResumePostman.getClass();
            MultiDeviceResumePostman.LIZJ = multiDeviceResumeComponent$mdrMessageReceiver$2$1;
            multiDeviceResumePostman.LIZLLL();
        }
        this.q = true;
        if (this.f9916m == null) {
            this.f9916m = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 273), 40), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(335), 40));
        }
    }

    public final void LJLJJLL(final Aweme aweme, boolean z, final int i, final String str, final Integer num) throws JSONException {
        boolean zIsAnyDialogShowing;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        IFeedViewHolder currentViewHolder;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        View view;
        long jLJFF;
        Intent intent;
        Bundle extras;
        Context context = getContext();
        String string = null;
        if (context == null) {
            zIsAnyDialogShowing = false;
        } else {
            zIsAnyDialogShowing = DialogShowingManager.Companion.getInstance(context).isAnyDialogShowing(true);
        }
        if (zIsAnyDialogShowing) {
            ALog.e("MDRComponent", "consumeResumeTask failure because of dialogShowing");
            C1679480thH.LJIJ(10, num, "consumeResumeTask failure because of dialogShowin", str);
            return;
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0tNV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1667220tNV.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1667220tNV viewOnClickListenerC1667220tNV, View view2) throws JSONException {
                Integer numValueOf;
                Integer numValueOf2;
                Activity topActivity;
                Iterator<T> it = this.LJLJI().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1658790t9u) it.next()).LJJII();
                }
                MultiDeviceResumeComponent multiDeviceResumeComponent = this;
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNull(view2);
                int i2 = i;
                String str2 = str;
                Integer num2 = num;
                C083V c083vLJIIJ = multiDeviceResumeComponent.a.feedDataContext().LJIIJ(aweme2.getAid(), "none");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("consumeResumeTask: deleteByAid: ");
                String simpleName = null;
                if (c083vLJIIJ != null) {
                    numValueOf = Integer.valueOf(c083vLJIIJ.LIZJ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                multiDeviceResumeComponent.LJLL();
                int currentPosition = multiDeviceResumeComponent.a.feedDataContext().getCurrentPosition();
                InsertResult insertResultLJIIJJI = multiDeviceResumeComponent.a.feedDataContext().LJIIJJI("multi_devices", aweme2, currentPosition);
                if (insertResultLJIIJJI == null || insertResultLJIIJJI.getStatusCode() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insert fail status code = ");
                    if (insertResultLJIIJJI != null) {
                        numValueOf2 = Integer.valueOf(insertResultLJIIJJI.getStatusCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb2.append(numValueOf2);
                    sb2.append(" now is same = ");
                    sb2.append(Intrinsics.areEqual(multiDeviceResumeComponent.a.feedDataContext().getItem(currentPosition), aweme2));
                    C1679480thH.LJIJ(13, num2, StringBuilderCache.release(sb2), str2);
                }
                if (Intrinsics.areEqual(multiDeviceResumeComponent.a.feedDataContext().getItem(currentPosition), aweme2)) {
                    multiDeviceResumeComponent.a.feedViewPagerContext().LJIILJJIL(currentPosition);
                    Lazy lazy = MultiDeviceResumeUtils.LIZ;
                    Context context2 = view2.getContext();
                    if (!(context2 instanceof Activity) || (topActivity = (Activity) context2) == null) {
                        topActivity = ActivityStack.getTopActivity();
                    }
                    MultiDeviceResumeUtils.LJFF(i2, topActivity);
                    if (i2 == 1) {
                        C1679480thH.LIZ(num2, str2, aweme2.getAid());
                    }
                    ALog.i("MDRComponent", "consumeResumeTask: insert success");
                } else {
                    C1679480thH.LJIJ(14, num2, "move fail", str2);
                    QPlayVM qPlayVM = (QPlayVM) multiDeviceResumeComponent.f9917t.getValue();
                    if (qPlayVM != null) {
                        qPlayVM.c.removeObserver((Observer) multiDeviceResumeComponent.s.getValue());
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(viewOnClickListenerC1667220tNV.toString());
                        sb3.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mul7.MultiDeviceResumeComponent$consumeResumeTask$onResumeClick$1", "com_ss_android_ugc_aweme_feed_multi_device_resume_MultiDeviceResumeComponent$consumeResumeTask$onResumeClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        if (C1D7C.LJ()) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null && (intent = topActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("refer");
            }
            if (Intrinsics.areEqual(string, "multicast") && (this.a instanceof InterfaceC1668680tPr)) {
                LJLL();
                int currentPosition = this.a.feedDataContext().getCurrentPosition();
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                Intrinsics.checkNotNull(interfaceC1659530tB6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.IDetailFragmentPanel");
                InterfaceC2264641Ddj interfaceC2264641Ddj = (InterfaceC2264641Ddj) interfaceC1659530tB6;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                interfaceC2264641Ddj.E71(new C0LO7(CollectionsKt__CollectionsJVMKt.listOf(aid)));
                InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
                Intrinsics.checkNotNull(interfaceC1659530tB62, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.IDetailFragmentPanel");
                if (((InterfaceC2264641Ddj) interfaceC1659530tB62).gA(currentPosition, CollectionsKt__CollectionsJVMKt.listOf(aweme))) {
                    if (Intrinsics.areEqual(this.a.feedDataContext().getItem(currentPosition), aweme)) {
                        this.a.feedViewPagerContext().LJIILJJIL(currentPosition);
                        Lazy lazy = MultiDeviceResumeUtils.LIZ;
                        MultiDeviceResumeUtils.LJFF(i, ActivityStack.getTopActivity());
                        C1679440thD c1679440thD = this.n;
                        if (c1679440thD != null) {
                            jLJFF = c1679440thD.LJFF();
                        } else {
                            jLJFF = 0;
                        }
                        int iLJFF = FeedDescExternalKt.LJFF(((jLJFF * 1000.0f) / this.a.feedPlayerContext().LJIIJ().getDuration()) * 100);
                        if (1 <= iLJFF && iLJFF < 100) {
                            this.a.feedPlayerContext().seek(aweme, iLJFF + 0.0f);
                        }
                        if (i == 1) {
                            C1679480thH.LIZ(num, str, aweme.getAid());
                        }
                        ALog.i("MDRComponent", "consumeResumeTask: insert success");
                        return;
                    }
                    C1679480thH.LJIJ(14, num, "move fail", str);
                    return;
                }
                C1679480thH.LJIJ(14, num, "move fail", str);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk568863://item_slide?enter_from=homepage_hot&refer=multicast&url=%2Faweme%2Fv2%2Fmedium%2Fchannel%2Ffeed%2F&offset=0&item_id=");
            sb.append(aweme.getAid());
            sb.append("&item_list=");
            sb.append(aweme.getAid());
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), StringBuilderCache.release(sb));
            smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0tOG
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    long jLJFF2;
                    int iIntValue;
                    MultiDeviceLogParams.LIZIZ = true;
                    C1679440thD c1679440thD2 = this.n;
                    if (c1679440thD2 != null) {
                        jLJFF2 = c1679440thD2.LJFF();
                    } else {
                        jLJFF2 = 0;
                    }
                    Integer num2 = aweme.duration;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int iLJFF2 = FeedDescExternalKt.LJFF(((jLJFF2 * 1000.0f) / iIntValue) * 100);
                    if (1 <= iLJFF2 && iLJFF2 < 100) {
                        this.a.feedPlayerContext().seek(aweme, iLJFF2 + 0.0f);
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "MultiDeviceResumeComponent$handleInsertTask4JX$1_onSuccess_mHandler");
                    final int i2 = i;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0tNW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lazy lazy2 = MultiDeviceResumeUtils.LIZ;
                            MultiDeviceResumeUtils.LJFF(i2, ActivityStack.getTopActivity());
                        }
                    }, 1000L);
                    C1679480thH.LIZ(num, str, null);
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str2) throws JSONException {
                    C1679480thH.LJIIJ(str2, "on Intercept");
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str2) throws JSONException {
                    C1679480thH.LJIIJ(str2, "on Missed");
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str2, String str3) throws JSONException {
                    C1679480thH.LJIIJ(str2, str3);
                }
            });
            smartRouteBuildRoute.open();
            return;
        }
        if (z) {
            Fragment fragment = getFragment();
            if (fragment == null || (view = fragment.getView()) == null) {
                return;
            }
            onClickListener.onClick(view);
            return;
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (currentViewHolder2 == null || (videoItemParams = currentViewHolder2.getVideoItemParams()) == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || c1025120cfr.getActivity() == null || (currentViewHolder = getCurrentViewHolder()) == null || (feedVM = currentViewHolder.getFeedVM()) == null || (qLiveData = feedVM.b) == null) {
            return;
        }
        qLiveData.observe(c1025120cfr, (Observer) this.r.getValue());
    }
}
