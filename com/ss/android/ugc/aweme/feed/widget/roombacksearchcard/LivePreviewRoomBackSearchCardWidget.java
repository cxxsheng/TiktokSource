package com.ss.android.ugc.aweme.feed.widget.roombacksearchcard;

import X.AbstractC925730a5Y;
import X.C1EWF;
import X.C460350Hug;
import X.C776400UQx;
import X.C913390Zle;
import X.C915890Zpg;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C917770Zsi;
import X.C920120ZwV;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C925330a4u;
import X.C925390a50;
import X.C925440a55;
import X.C925450a56;
import X.C927030a7e;
import X.InterfaceC1616790s4A;
import X.InterfaceC916960ZrP;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.GridLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.experiment.LivePreviewDialogOpt;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LivePreviewRoomBackSearchCardWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public static final String v = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public Room o;
    public Aweme p;
    public ViewGroup q;
    public boolean r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10197t = true;
    public C925450a56 u;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewRoomBackSearchCardWidget";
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
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onStartPreview");
        xi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onViewHolderUnSelect");
        ui();
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        return new C916570Zqm(PreviewDialogPriority.SREARCH_CARD_WIDGET, CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class}), null, null);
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
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
            unRecyclableData.LJIJ = false;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        ViewGroup viewGroup;
        super.Wh();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onLoad true");
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.xfw);
        } else {
            viewGroup = null;
        }
        this.q = viewGroup;
        Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 564), 214));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        Room room;
        super.gi();
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onViewHolderSelect");
        Aweme aweme = this.p;
        if (aweme != null && aweme.isLive() && (room = this.o) != null) {
            long roomId = room.getRoomId();
            ArrayList arrayList = (ArrayList) C927030a7e.LIZJ;
            if (!arrayList.contains(Long.valueOf(roomId))) {
                arrayList.add(Long.valueOf(roomId));
            }
        }
        xi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "unBind");
        this.p = null;
        this.o = null;
        PitayaCoreFactory.getCore(v).removeMessageHandler("ecom_live_search_refresh");
        this.r = false;
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "unregisterPitaya");
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        ui();
        this.u = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        PitayaCoreFactory.getCore(v).removeMessageHandler("ecom_live_search_refresh");
        this.r = false;
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "unregisterPitaya");
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void ui() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideSearchCard 是否可见 ");
        ViewGroup viewGroup = this.q;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", StringBuilderCache.release(sb));
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "隐藏开始");
            if (!LivePreviewDialogOpt.LIZ()) {
                wi(false);
                ViewGroup viewGroup3 = this.q;
                if (viewGroup3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                }
                ViewGroup viewGroup4 = this.q;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
                C922050Zzc unRecyclableData = getUnRecyclableData();
                if (unRecyclableData != null) {
                    unRecyclableData.LJIIL = Boolean.FALSE;
                }
            } else {
                C925390a50.LIZ(this);
            }
        }
        this.f10197t = true;
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        String str;
        boolean z;
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            Context context = this.context;
            if (context != null) {
                C925330a4u c925330a4u = new C925330a4u(context, new ALambdaS853S0100000_22(this, 735));
                Room room = this.o;
                C925450a56 c925450a56 = this.u;
                VHPreviewContext previewContext = Eh();
                Intrinsics.checkNotNullParameter(previewContext, "previewContext");
                c925330a4u.d = room;
                if (c925450a56 == null || (str = c925450a56.LJIILL) == null) {
                    str = "";
                }
                if (str.equals("4")) {
                    if (previewContext.b1) {
                        C925330a4u.LIZJ(c925450a56, previewContext);
                        C925330a4u.LIZ(c925450a56, previewContext);
                    }
                    Context context2 = c925330a4u.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Pair pairLIZIZ = C917770Zsi.LIZIZ(context2);
                    int i = 0;
                    do {
                        if (previewContext.b1) {
                            C925330a4u.LIZIZ(c925450a56, previewContext, i);
                        }
                        Context context3 = c925330a4u.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C925440a55 c925440a55 = new C925440a55(context3, room, c925450a56, previewContext, i);
                        if (i != 1 && i != 3) {
                            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                            layoutParams.topMargin = C915890Zpg.LIZIZ(8);
                            layoutParams.width = ((Number) pairLIZIZ.getFirst()).intValue();
                            layoutParams.height = ((Number) pairLIZIZ.getSecond()).intValue();
                            c925330a4u.a.addView(c925440a55, layoutParams);
                        } else {
                            GridLayout.LayoutParams layoutParams2 = new GridLayout.LayoutParams();
                            layoutParams2.leftMargin = C915890Zpg.LIZIZ(8);
                            layoutParams2.topMargin = C915890Zpg.LIZIZ(8);
                            layoutParams2.width = ((Number) pairLIZIZ.getFirst()).intValue();
                            layoutParams2.height = ((Number) pairLIZIZ.getSecond()).intValue();
                            c925330a4u.a.addView(c925440a55, layoutParams2);
                        }
                        i++;
                    } while (i < 4);
                    previewContext.b1 = false;
                } else if (str.equals("2")) {
                    if (previewContext.b1) {
                        C925330a4u.LIZJ(c925450a56, previewContext);
                        C925330a4u.LIZ(c925450a56, previewContext);
                    }
                    Context context4 = c925330a4u.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    Pair pairLIZIZ2 = C917770Zsi.LIZIZ(context4);
                    int i2 = 0;
                    while (true) {
                        if (previewContext.b1) {
                            C925330a4u.LIZIZ(c925450a56, previewContext, i2);
                        }
                        Context context5 = c925330a4u.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        C925440a55 c925440a552 = new C925440a55(context5, room, c925450a56, previewContext, i2);
                        if (i2 == 1) {
                            GridLayout.LayoutParams layoutParams3 = new GridLayout.LayoutParams();
                            layoutParams3.leftMargin = C915890Zpg.LIZIZ(10);
                            layoutParams3.topMargin = C915890Zpg.LIZIZ(8);
                            layoutParams3.width = ((Number) pairLIZIZ2.getFirst()).intValue();
                            layoutParams3.height = ((Number) pairLIZIZ2.getSecond()).intValue();
                            c925330a4u.a.addView(c925440a552, layoutParams3);
                            break;
                        }
                        GridLayout.LayoutParams layoutParams4 = new GridLayout.LayoutParams();
                        layoutParams4.topMargin = C915890Zpg.LIZIZ(8);
                        layoutParams4.width = ((Number) pairLIZIZ2.getFirst()).intValue();
                        layoutParams4.height = ((Number) pairLIZIZ2.getSecond()).intValue();
                        c925330a4u.a.addView(c925440a552, layoutParams4);
                        i2++;
                        if (i2 >= 2) {
                            break;
                        }
                    }
                    previewContext.b1 = false;
                } else if (str.equals(ProfileManager.VERSION)) {
                    if (previewContext.b1) {
                        C925330a4u.LIZJ(c925450a56, previewContext);
                    }
                    if (previewContext.b1) {
                        C925330a4u.LIZ(c925450a56, previewContext);
                        z = false;
                        C925330a4u.LIZIZ(c925450a56, previewContext, 0);
                    } else {
                        z = false;
                    }
                    previewContext.b1 = z;
                    Context context6 = c925330a4u.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    C913390Zle.LIZJ(context6);
                    Pair pair = new Pair(Integer.valueOf(LiveScreenUtils.LIZLLL(context6) - (C915890Zpg.LIZIZ(16) * 2)), Integer.valueOf(C915890Zpg.LIZIZ(48)));
                    Context context7 = c925330a4u.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    C925440a55 c925440a553 = new C925440a55(context7, room, c925450a56, previewContext, 0);
                    GridLayout.LayoutParams layoutParams5 = new GridLayout.LayoutParams();
                    layoutParams5.topMargin = C915890Zpg.LIZIZ(8);
                    layoutParams5.width = ((Number) pair.getFirst()).intValue();
                    layoutParams5.height = ((Number) pair.getSecond()).intValue();
                    c925330a4u.a.addView(c925440a553, layoutParams5);
                }
                ViewGroup viewGroup2 = this.q;
                if (viewGroup2 != null) {
                    TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0a4s
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "展示成功了");
                            ViewGroup viewGroup3 = this.a.q;
                            if (viewGroup3 != null) {
                                viewGroup3.setVisibility(0);
                            }
                        }
                    });
                }
                c925330a4u.getScrollTextView();
                C922050Zzc unRecyclableData = getUnRecyclableData();
                if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
                    unRecyclableData.LJIJ = true;
                }
                viewGroup.addView(c925330a4u);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xi() {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.LivePreviewRoomBackSearchCardWidget.xi():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onHolderResume");
        xi();
    }

    public final void wi(boolean z) {
        C920120ZwV c920120ZwV;
        InterfaceC1616790s4A<C776400UQx> interfaceC1616790s4AUl1;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC1616790s4AUl1 = c920120ZwV.ul1()) != null) {
            interfaceC1616790s4AUl1.LIZ(new C776400UQx(z, 0L));
        }
    }

    public static void vi(JSONObject jSONObject) {
        Object jSONObject2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("room_id", jSONObject.optString("room_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("after_feed_params");
        if (jSONObjectOptJSONObject == null || (jSONObject2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
            jSONObject2 = new JSONObject();
        }
        eventMapBuilderNewBuilder.appendParam("after_feed_params", jSONObject2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pitaya_query_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.LivePreviewRoomBackSearchCardWidget", "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.LivePreviewRoomBackSearchCardWidget", "mobStartRequest", "(Lorg/json/JSONObject;)V", "0");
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
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", StringBuilderCache.release(sb));
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.p = aweme;
        this.o = room;
        C927030a7e.LIZLLL = room.getRoomId();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onHolderPause");
        if (this.d != null) {
            if (Eh().b1) {
                C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onHolderPause searchPreviewGeneralMobControl");
                ui();
                return;
            }
            return;
        }
        C1EWF.LIZIZ(4, "LivePreviewRoomBackSearchCardWidget", "onHolderPause 未初始化");
        ui();
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        if (C460350Hug.LIZ(AppContextManager.INSTANCE.getApplicationContext()) || !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        Object[] objArr = (Object[]) LiveSearchBottomBarSetting.LIZIZ.getValue();
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        if (!ArraysKt___ArraysKt.contains((String[]) objArr, str) || !((String) LivePreviewSearchStyleExploreSetting.LIZ.getValue()).equals("search_room_back_card")) {
            return false;
        }
        return true;
    }
}
