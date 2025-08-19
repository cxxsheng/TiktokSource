package com.ss.android.ugc.aweme.feed.widget.interactwidget;

import X.AbstractC925730a5Y;
import X.C0XNL;
import X.C917290Zrw;
import X.C917390Zs6;
import X.C920120ZwV;
import X.C922050Zzc;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.api.LiveDislikeApi;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class PreviewInteractDislikeWidget extends AbstractC925730a5Y {
    public PreviewInteractView o;
    public Disposable p;
    public Disposable q;
    public Aweme r;
    public final LiveDislikeApi s;

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.uh0;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIILLIIL;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        C917290Zrw.LIZ(true, this.r, Eh(), "livesdk_preview_stream_dislike_icon_show", null);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.containerView.setVisibility(8);
        this.r = null;
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public PreviewInteractDislikeWidget() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        BusinessComponentServiceUtils.getLiveAllService().getClass();
        sb.append(Live.getLiveDomain());
        this.s = (LiveDislikeApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(LiveDislikeApi.class);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        PublishSubject publishSubjectOnEvent;
        super.Wh();
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1 = Eh().Zk1();
        if (interfaceC1616790s4AZk1 != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null) {
            publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 530), 199));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        this.q = Eh().fl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 531), 199));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(final Room room) {
        PreviewInteractView previewInteractView;
        TextView interactText;
        int i;
        C920120ZwV c920120ZwV;
        this.containerView.setVisibility(0);
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.r = aweme;
        ViewGroup viewGroup = this.containerView;
        if ((viewGroup instanceof PreviewInteractView) && (previewInteractView = (PreviewInteractView) viewGroup) != null) {
            this.o = previewInteractView;
            SmartImageView interactIcon = previewInteractView.getInteractIcon();
            if (interactIcon != null) {
                Context context = this.context;
                LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
                if (PreviewInteractGroupWidget.p.LIZJ()) {
                    i = R.drawable.__res_0x7f0828e3;
                } else {
                    i = R.drawable.__res_0x7f0828e2;
                }
                interactIcon.setImageDrawable(ContextCompat.getDrawable(context, i));
            }
            PreviewInteractView previewInteractView2 = this.o;
            if (previewInteractView2 != null && (interactText = previewInteractView2.getInteractText()) != null) {
                interactText.setText("不喜欢");
            }
            PreviewInteractView previewInteractView3 = this.o;
            if (previewInteractView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(previewInteractView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractDislikeWidget$onBind$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, PreviewInteractDislikeWidget$onBind$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(PreviewInteractDislikeWidget$onBind$1 previewInteractDislikeWidget$onBind$1, View view) {
                        long roomId;
                        long jLongValue;
                        String requestId;
                        Long l;
                        C922050Zzc unRecyclableData = previewInteractDislikeWidget$onBind$1.a.getUnRecyclableData();
                        if (unRecyclableData != null) {
                            unRecyclableData.LJIILLIIL = true;
                        }
                        PreviewInteractDislikeWidget previewInteractDislikeWidget = previewInteractDislikeWidget$onBind$1.a;
                        LiveDislikeApi liveDislikeApi = previewInteractDislikeWidget.s;
                        Room room2 = room;
                        if (room2 != null) {
                            roomId = room2.getRoomId();
                        } else {
                            roomId = 0;
                        }
                        Aweme aweme2 = previewInteractDislikeWidget$onBind$1.a.r;
                        if (aweme2 != null && (l = aweme2.authorUserId) != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Room room3 = room;
                        String simpleName = null;
                        if (room3 == null || (requestId = room3.getRequestId()) == null) {
                            requestId = "";
                        }
                        previewInteractDislikeWidget.p = liveDislikeApi.dislikeLiveRoom(roomId, jLongValue, requestId, "", previewInteractDislikeWidget$onBind$1.a.Eh().j, "live_cell", 1, C917390Zs6.LIZ, 0L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(previewInteractDislikeWidget$onBind$1.a, 528), 199), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(previewInteractDislikeWidget$onBind$1.a, 529), 199));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(previewInteractDislikeWidget$onBind$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.interactwidget.PreviewInteractDislikeWidget$onBind$1", "com_ss_android_ugc_aweme_feed_widget_interactwidget_PreviewInteractDislikeWidget$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
    }
}
