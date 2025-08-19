package com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard;

import X.AbstractC925730a5Y;
import X.C1052803xL;
import X.C13308052p;
import X.C1EWF;
import X.C460350Hug;
import X.C915890Zpg;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C920120ZwV;
import X.C925340a4v;
import X.C925350a4w;
import X.C925390a50;
import X.InterfaceC916960ZrP;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiments.ECLivePreviewPromotionCardSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardWidget;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ECUrlModel;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS57S0201000_2;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LivePreviewRoomBackPromotionCardWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public static final String w = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public Room o;
    public Aweme p;
    public ViewGroup q;
    public boolean r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10196t;
    public boolean u = true;
    public C925340a4v v;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewRoomBackPromotionCardWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.xfx;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onStartPreview");
        wi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onViewHolderSelect");
        wi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onViewHolderUnSelect");
        ui();
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        return new C916570Zqm(PreviewDialogPriority.INSTANT_CARD_WIDGET, CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class}), null, null);
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        ViewGroup viewGroup;
        super.Wh();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onLoad true");
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.xfw);
        } else {
            viewGroup = null;
        }
        this.q = viewGroup;
        this.f10196t = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 563), 213));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "unBind");
        this.p = null;
        this.o = null;
        PitayaCoreFactory.getCore(w).removeMessageHandler("instant_live_refresh");
        this.r = false;
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "unregisterPitaya");
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f10196t;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f10196t = null;
        ui();
        this.v = null;
    }

    public final void ui() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePromotionCard 是否可见 ");
        ViewGroup viewGroup = this.q;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", StringBuilderCache.release(sb));
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "隐藏开始");
            C925390a50.LIZ(this);
        }
        this.u = true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        PitayaCoreFactory.getCore(w).removeMessageHandler("instant_live_refresh");
        this.r = false;
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "unregisterPitaya");
        Disposable disposable = this.f10196t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f10196t = null;
        Disposable disposable2 = this.s;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.03xL, android.view.View, java.lang.Object] */
    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            Context context = this.context;
            if (context != null) {
                final C13308052p c13308052p = new C13308052p(context, new LivePreviewRoomBackPromotionCardWidget$showDialogAction$1$1$1(this), new LivePreviewRoomBackPromotionCardWidget$showDialogAction$1$1$2(this), new ALambdaS853S0100000_22(this, 734));
                C925340a4v c925340a4v = this.v;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c13308052p.c);
                if (c925340a4v != null) {
                    String strLIZLLL = c925340a4v.LIZLLL();
                    if (strLIZLLL != null) {
                        c13308052p.e.setText(strLIZLLL);
                    }
                    String strLIZIZ = c925340a4v.LIZIZ();
                    if (strLIZIZ != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ)));
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into(c13308052p.f);
                        lightenImageRequestBuilderLoad.display();
                    }
                    List<C925350a4w> listLIZJ = c925340a4v.LIZJ();
                    if (listLIZJ != null) {
                        c13308052p.c.setColumnCount(Math.min(listLIZJ.size(), 2));
                        c13308052p.c.setRowCount(Math.max((int) Math.ceil((listLIZJ.size() * 1.0d) / c13308052p.c.getColumnCount()), 1));
                        final int i = 0;
                        final int i2 = 0;
                        for (Object obj : listLIZJ) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            final C925350a4w previewProduct = (C925350a4w) obj;
                            int columnCount = i2 / c13308052p.c.getColumnCount();
                            int columnCount2 = i2 % c13308052p.c.getColumnCount();
                            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(GridLayout.spec(columnCount, 1.0f), GridLayout.spec(columnCount2, 1.0f));
                            if (columnCount2 == 0) {
                                iLIZIZ = 0;
                            } else {
                                iLIZIZ = C915890Zpg.LIZIZ(4);
                            }
                            if (columnCount == 0) {
                                iLIZIZ2 = 0;
                            } else {
                                iLIZIZ2 = C915890Zpg.LIZIZ(4);
                            }
                            if (columnCount2 == c13308052p.c.getColumnCount() - 1) {
                                iLIZIZ3 = 0;
                            } else {
                                iLIZIZ3 = C915890Zpg.LIZIZ(4);
                            }
                            if (columnCount == c13308052p.c.getRowCount() - 1) {
                                iLIZIZ4 = 0;
                            } else {
                                iLIZIZ4 = C915890Zpg.LIZIZ(4);
                            }
                            layoutParams.setMargins(iLIZIZ, iLIZIZ2, iLIZIZ3, iLIZIZ4);
                            GridLayout gridLayout = c13308052p.c;
                            final Context context2 = c13308052p.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            List<String> urlList = null;
                            final Object[] objArr = 0 == true ? 1 : 0;
                            ?? r3 = new ConstraintLayout(context2, objArr, i) { // from class: X.03xL
                                @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.roomback.promotioncard.ECRoomBackPromotionSubCardView", "com_ss_android_ugc_aweme_feed_widget_roomback_promotioncard_ECRoomBackPromotionSubCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context2, objArr, i);
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                    ViewGroup.inflate(context2, R.layout.__res_0x7f0d2275, this);
                                    setBackgroundResource(R.drawable.__res_0x7f0842ff);
                                }
                            };
                            ALambdaS57S0201000_2 aLambdaS57S0201000_2 = new ALambdaS57S0201000_2(c13308052p, i2, (C1052803xL) r3, 1);
                            Intrinsics.checkNotNullParameter(previewProduct, "previewProduct");
                            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, R.id.zcc);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, R.id.zce);
                            ECUrlModel eCUrlModelLIZJ = previewProduct.LIZJ();
                            if (eCUrlModelLIZJ != null) {
                                urlList = eCUrlModelLIZJ.getUrlList();
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(urlList));
                            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                            lightenImageRequestBuilderLoad2.into(smartImageView);
                            lightenImageRequestBuilderLoad2.display();
                            String strLJ = previewProduct.LJ();
                            if (strLJ == null) {
                                strLJ = "";
                            }
                            textView.setText(strLJ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, new ACListenerS4S0300000_2(r3, previewProduct, aLambdaS57S0201000_2, 92));
                            gridLayout.addView((View) r3, layoutParams);
                            TimonTransmit.android_view_View_post(c13308052p.c, new Runnable() { // from class: X.05Qf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Function3<C925350a4w, String, PageFinder, Unit> function3 = c13308052p.a;
                                    C925350a4w c925350a4w = previewProduct;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("c7235.d15416_i");
                                    sb.append(i2 + 1);
                                    String strRelease = StringBuilderCache.release(sb);
                                    PageFinder pageFinderVia = PageFinder.via((View) c13308052p);
                                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                    function3.invoke(c925350a4w, strRelease, pageFinderVia);
                                }
                            });
                            i2 = i3;
                            i = 0;
                        }
                    }
                }
                TimonTransmit.android_view_View_post(c13308052p, new Runnable() { // from class: X.0a4x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "展示成功了");
                        ViewGroup viewGroup2 = this.a.q;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        LivePreviewRoomBackPromotionCardWidget livePreviewRoomBackPromotionCardWidget = this.a;
                        PageFinder pageFinderVia = PageFinder.via((View) c13308052p);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        livePreviewRoomBackPromotionCardWidget.getClass();
                        livePreviewRoomBackPromotionCardWidget.vi("livesdk_pre_instant_show", new JSONObject(), "c7235.d0", pageFinderVia);
                    }
                });
                viewGroup.addView(c13308052p);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wi() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardWidget.wi():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onHolderResume");
        wi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        if (room == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind  ");
        sb.append(hashCode());
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", StringBuilderCache.release(sb));
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.p = aweme;
        this.o = room;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onHolderPause");
        if (this.d != null) {
            if (Eh().b1) {
                C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onHolderPause searchPreviewGeneralMobControl");
                ui();
                return;
            }
            return;
        }
        C1EWF.LIZIZ(4, "LivePreviewRoomBackPromotionCardWidget", "onHolderPause 未初始化");
        ui();
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        if (((Boolean) ECLivePreviewPromotionCardSetting.LIZ.getValue()).booleanValue() && !C460350Hug.LIZ(AppContextManager.INSTANCE.getApplicationContext()) && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }

    public final void vi(String str, JSONObject jSONObject, String str2, PageFinder pageFinder) throws JSONException {
        String aid;
        String str3;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ecom_group_type", "live");
        jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        Aweme aweme = this.p;
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject2.put("group_id", aid);
        Room room = this.o;
        if (room != null) {
            LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
            VHPreviewContext vHPreviewContextEh = Eh();
            if (vHPreviewContextEh == null || (str3 = vHPreviewContextEh.j) == null) {
                str3 = "";
            }
            liveLogParamFromRoom.LIZ = str3;
            liveLogParamFromRoom.LIZIZ = "live_cell";
            liveLogParamFromRoom.LJ = "click";
            Aweme aweme2 = this.p;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            }
            liveLogParamFromRoom.LJFF = requestId;
            jSONObject2.put("enter_from_merge", liveLogParamFromRoom.LIZ);
            jSONObject2.put("enter_method", liveLogParamFromRoom.LIZIZ);
            jSONObject2.put("action_type", liveLogParamFromRoom.LJ);
            jSONObject2.put("anchor_id", liveLogParamFromRoom.LIZLLL);
            jSONObject2.put("room_id", liveLogParamFromRoom.LIZJ);
            jSONObject2.put("request_id", liveLogParamFromRoom.LJFF);
        }
        ExtKt.merge(jSONObject2, jSONObject, true);
        for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(str2, pageFinder).entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject2, "com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardWidget", "com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardWidget", "logEvent", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Lcom/bytedance/android/btm/api/model/PageFinder;)V", "0");
    }
}
