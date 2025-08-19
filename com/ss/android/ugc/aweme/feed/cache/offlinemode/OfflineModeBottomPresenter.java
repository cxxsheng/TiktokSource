package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.C1297560jlH;
import X.C20166313og;
import X.C20187213s3;
import X.C20188513sG;
import X.C513830Jyk;
import X.InterfaceC20188013sB;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS77S0100000_40;
import Y.AConsumerS127S0100000_40;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.experiment.OfflineModeParamsExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class OfflineModeBottomPresenter extends DetailFeedQPresenter<FeedParam> {
    public Button a;
    public TextView b;
    public TextView c;
    public OfflineModeSettingDialog d;
    public final Lazy<C20188513sG> e;
    public boolean f;
    public RelativeLayout g;
    public RelativeLayout h;
    public C1297560jlH i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.d = null;
        OfflineKevaUtils.LJIILLIIL(false);
        EventBusWrapper.unregister(this);
        if (OfflineReportEvent.LJJLIIIJILLIZJL > 3 && C20187213s3.LJIILIIL == 1) {
            OfflineReportEvent.LJIILLIIL();
            C20187213s3.LJIILIIL = 0;
        }
    }

    public final void T() {
        OfflineModeSettingDialog offlineModeSettingDialog;
        if (OfflineModeCacheVideoManager.LIZ().LJ() && OfflineKevaUtils.LIZLLL() != 0 && (offlineModeSettingDialog = this.d) != null) {
            offlineModeSettingDialog.updateLayoutView(OfflineModeCacheVideoManager.LIZ().LJIJI(), true);
        }
        OfflineModeSettingDialog offlineModeSettingDialog2 = this.d;
        if (offlineModeSettingDialog2 != null) {
            offlineModeSettingDialog2.updateMemoryInfo(OfflineKevaUtils.LJ());
        }
        OfflineModeSettingDialog offlineModeSettingDialog3 = this.d;
        if (offlineModeSettingDialog3 != null) {
            offlineModeSettingDialog3.updateBtnCacheView();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineModeBottomPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(detailFeedContext, 105));
    }

    @Subscribe
    public final void onNetStateChangeEvent(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 0) {
            return;
        }
        C1297560jlH c1297560jlH = this.i;
        if (c1297560jlH != null && c1297560jlH.LIZ == i) {
            return;
        }
        this.i = event;
        if (NetworkStateManager.getInstance().LIZ()) {
            OfflineKevaUtils.LJIILLIIL(true);
        } else {
            OfflineKevaUtils.LJIILLIIL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (qModel == null) {
            return;
        }
        if (this.a == null) {
            IDetailFeedContext<FeedParam> detailFeedContext = getDetailFeedContext();
            this.a = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.elc);
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3xq_res_0x7f0ac21a);
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.erf);
            this.g = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.epz);
            this.h = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zwj);
            Button button = this.a;
            if (button != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS77S0100000_40(this, 4));
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(OfflineModeCacheVideoManager.LIZ().getUpdateTime());
            }
            if (OfflineModeParamsExp.LIZ().LIZIZ == 1) {
                TextView textView2 = this.b;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                TextView textView3 = this.c;
                if (textView3 != null) {
                    textView3.setText("正在使用离线模式，看视频不消耗流量");
                }
            }
            this.e.getValue().b.setValue(Integer.valueOf(OfflineKevaUtils.LIZLLL()));
            this.e.getValue().c.setValue(Boolean.valueOf(C20166313og.LIZ()));
            T();
            OfflineModeCacheVideoManager.LIZ().LJJI();
            this.e.getValue().b.observe(detailFeedContext.getActivity(), new C513830Jyk(AFLambdaS398S0000000_40.get$arr$(34)));
            this.e.getValue().a.observe(detailFeedContext.getActivity(), new C513830Jyk(AFLambdaS398S0000000_40.get$arr$(35)));
            this.e.getValue().d.observe(detailFeedContext.getActivity(), new C513830Jyk(new ALambdaS924S0100000_40(this, 66)));
            this.e.getValue().c.observe(detailFeedContext.getActivity(), new C513830Jyk(AFLambdaS398S0000000_40.get$arr$(36)));
            OfflineModeCacheVideoManager.LIZ().LJIILL(detailFeedContext.getActivity(), new InterfaceC20188013sB() { // from class: X.13sH
                @Override // X.InterfaceC20188013sB
                public final void LIZ(int i) {
                    long cacheSize;
                    OfflineModeSettingDialog offlineModeSettingDialog;
                    try {
                        if (OfflineModeCacheVideoManager.LIZ().LJ() && OfflineKevaUtils.LIZLLL() != 0 && (offlineModeSettingDialog = this.LIZ.d) != null) {
                            offlineModeSettingDialog.updateLayoutView(i, true);
                        }
                        if (OfflineModeCacheVideoManager.LIZ().getCacheSize() == 0 && OfflineKevaUtils.LJ() > 0) {
                            cacheSize = OfflineKevaUtils.LJ();
                        } else {
                            cacheSize = OfflineModeCacheVideoManager.LIZ().getCacheSize();
                        }
                        OfflineModeSettingDialog offlineModeSettingDialog2 = this.LIZ.d;
                        if (offlineModeSettingDialog2 != null) {
                            offlineModeSettingDialog2.updateMemoryInfo(cacheSize);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.OfflineModeBottomPresenter$initView$6", "onOnCache", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            RelativeLayout relativeLayout = this.h;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS57S0100000_20(detailFeedContext, 94));
            }
            this.e.getValue().e.observe(detailFeedContext.getActivity(), new C513830Jyk(new ALambdaS924S0100000_40(this, 67)));
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS378S0000000_20.get$arr$(92), 24));
        }
        EventBusWrapper.register(this);
    }
}
