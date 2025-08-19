package com.ss.android.ugc.aweme.feed.widget.enterguidearea;

import X.AbstractC925730a5Y;
import X.C0ZO6;
import X.C0ZVG;
import X.C1EWF;
import X.C916910ZrK;
import X.C917530ZsK;
import X.C917550ZsM;
import X.C920120ZwV;
import X.C924510a3a;
import X.C924540a3d;
import X.InterfaceC1616790s4A;
import X.InterfaceC912590ZkM;
import X.InterfaceC917520ZsJ;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewOHROptExp;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewStuckOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LiveAutoEnterGuideHandler;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LivePreviewGuideWidgetV2 extends AbstractC925730a5Y {
    public static final LayoutInflater r;
    public Aweme o;
    public InterfaceC917520ZsJ p;
    public final List<InterfaceC917520ZsJ> q = new ArrayList();

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewGuideWidgetV2";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o_y_res_0x7f0a6594;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LIZ;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.unbind();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.LIZJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.LIZIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void bi() {
        super.bi();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.LIZLLL();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ci() {
        super.ci();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.LIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.LJFF();
        }
    }

    static {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!(applicationContext instanceof Context)) {
            applicationContext = null;
        }
        r = LayoutInflater.from(applicationContext);
    }

    public LivePreviewGuideWidgetV2() {
        if (((C917550ZsM) LivePreviewStuckOpt.LIZIZ.getValue()).LIZ()) {
            int i = C924510a3a.A;
            C924540a3d.LIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.unload();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ArrayList arrayList = (ArrayList) this.q;
        arrayList.add(new LivePluginEnterGuideHandler(Eh(), this.containerView, new LivePreviewGuideWidgetV2$registerLiveGuideHandlers$1$1(this)));
        arrayList.add(new LiveAutoEnterGuideHandler(Eh(), (C0ZVG) Nh(C0ZVG.class), this.containerView, (C916910ZrK) Nh(C916910ZrK.class), new ALambdaS906S0100000_22(this, 501)));
        final VHPreviewContext vHPreviewContextEh = Eh();
        final C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        final ViewGroup viewGroup2 = this.containerView;
        arrayList.add(new AbsLiveGuideHandler(vHPreviewContextEh, c0zvg, viewGroup2) { // from class: X.0ZsL
            @Override // X.InterfaceC917520ZsJ
            public final boolean LJII(Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC917520ZsJ
            public final String tag() {
                return "DefaultLiveGuideHandler";
            }

            @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler, X.InterfaceC917520ZsJ
            public final void LJI(Aweme data, C922050Zzc c922050Zzc) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                super.LJI(data, c922050Zzc);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(vHPreviewContextEh, c0zvg, viewGroup2);
                Intrinsics.checkNotNullParameter(vHPreviewContextEh, "previewContext");
            }

            @Override // com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.AbsLiveGuideHandler
            public final InterfaceC920560ZxD LJIIL(Aweme data, Context context, ViewGroup viewGroup3) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (context == null) {
                    return null;
                }
                return new C924510a3a(0, context, null, viewGroup3, this.LIZ);
            }
        });
        Iterator it = ((ArrayList) this.q).iterator();
        while (it.hasNext()) {
            ((InterfaceC917520ZsJ) it.next()).onLoad();
        }
        Disposable disposableSubscribe2 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 499), 183));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        C0ZVG c0zvg2 = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg2 != null && (interfaceC1616790s4ABl1 = c0zvg2.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, LivePhotoEditExperiments.DEFAULT), 183))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        Room roomLIZ;
        InterfaceC912590ZkM featureManager;
        String str;
        int iIntValue;
        Aweme aweme = this.o;
        boolean z = true;
        boolean z2 = false;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.isGameRoom() == 1 && ((C917530ZsK) LivePreviewOHROptExp.LIZIZ.getValue()).LIZ()) {
            Lazy lazy = LivePreviewOHROptExp.LIZIZ;
            if (((C917530ZsK) lazy.getValue()).LIZIZ()) {
                Lazy lazy2 = ServiceCache.LIZ;
                IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
                if (iFeatureService != null) {
                    featureManager = iFeatureService.getFeatureManager();
                } else {
                    featureManager = null;
                }
                if (((C917530ZsK) lazy.getValue()).LIZLLL()) {
                    str = "solaria_features_cl_ai_ohr_habit";
                } else {
                    str = "solaria_features_cl_ai_ohr";
                }
                if (featureManager != null) {
                    iIntValue = ((Number) featureManager.getFeature(str, 0)).intValue();
                } else {
                    iIntValue = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOHRValue() #getFeature = ");
                sb.append(iIntValue);
                sb.append(", using habit ohr = ");
                sb.append(((C917530ZsK) lazy.getValue()).LIZLLL());
                ALog.i("LivePreviewOHROptExp", StringBuilderCache.release(sb));
                if (iIntValue == 0) {
                    iIntValue = Keva.getRepo("aweme_live_preview_ohr").getInt("last_ohr_prediction", 0);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getOHRValue() #getLastPrediction= ");
                    sb2.append(iIntValue);
                    ALog.i("LivePreviewOHROptExp", StringBuilderCache.release(sb2));
                } else {
                    Keva.getRepo("aweme_live_preview_ohr").storeInt("last_ohr_prediction", iIntValue);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getOHRValue() #storeLastPrediction= ");
                    sb3.append(iIntValue);
                    ALog.i("LivePreviewOHROptExp", StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getOHRValue() = ");
                sb4.append(iIntValue);
                ALog.i("LivePreviewOHROptExp", StringBuilderCache.release(sb4));
                if (iIntValue != 1) {
                    z = false;
                }
                z2 = z;
            }
        }
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        if (livePreviewInteractConfig.getEnable() && !livePreviewInteractConfig.LIZJ()) {
            if (z2) {
                return R.layout.__res_0x7f0d223b;
            }
            return R.layout.__res_0x7f0d223a;
        }
        if (z2) {
            return R.layout.__res_0x7f0d2239;
        }
        return R.layout.__res_0x7f0d2238;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.onHolderPause();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        InterfaceC917520ZsJ interfaceC917520ZsJ = this.p;
        if (interfaceC917520ZsJ != null) {
            interfaceC917520ZsJ.onHolderResume();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.o = aweme;
        if (room == null) {
            return;
        }
        Iterator it = ((ArrayList) this.q).iterator();
        while (it.hasNext()) {
            InterfaceC917520ZsJ interfaceC917520ZsJ = (InterfaceC917520ZsJ) it.next();
            if (interfaceC917520ZsJ.LJII(this.o)) {
                Aweme aweme2 = this.o;
                if (aweme2 != null) {
                    interfaceC917520ZsJ.LJI(aweme2, getUnRecyclableData());
                }
                C1EWF.LIZIZ(4, "LivePreviewGuideWidgetV2", interfaceC917520ZsJ.tag());
                this.p = interfaceC917520ZsJ;
                return;
            }
        }
    }
}
