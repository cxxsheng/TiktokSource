package com.ss.android.ugc.aweme.feed.widget.interactwidget;

import X.AbstractC925730a5Y;
import X.C917290Zrw;
import X.C917320Zrz;
import X.C917410Zs8;
import X.C920120ZwV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1608920rrT;
import X.InterfaceC1616790s4A;
import X.InterfaceC917340Zs1;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.live.base.model.message.ILikeMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes16.dex */
public final class PreviewInteractLikeWidget extends AbstractC925730a5Y implements OnMessageListener {
    public static final List<String> z = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/like_animation_00005_iSpt.webp", "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/like_animation_00005_iSpt.webp", "https://lf5-webcastcdn-tos.douyinstatic.com/obj/live-android/like_animation_00005_iSpt.webp"});
    public ViewGroup o;
    public ViewGroup p;
    public SmartImageView q;
    public SmartImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10188t;
    public Disposable u;
    public Aweme v;
    public Disposable w;
    public final C917320Zrz x = new InterfaceC1608920rrT() { // from class: X.0Zrz
        @Override // X.InterfaceC1608920rrT
        public final int[] a5() {
            int[] iArr = new int[2];
            ViewGroup viewGroup = this.LIZ.p;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
            }
            return iArr;
        }

        @Override // X.InterfaceC1608920rrT
        public final Integer getViewWidth() {
            ViewGroup viewGroup = this.LIZ.p;
            if (viewGroup != null) {
                return Integer.valueOf(viewGroup.getWidth());
            }
            return null;
        }
    };
    public C917410Zs8 y;

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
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
        return R.id.ui4;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIILJJIL;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        if (PreviewInteractGroupWidget.p.LIZJ()) {
            return R.layout.__res_0x7f0d225e;
        }
        return R.layout.__res_0x7f0d225d;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        C917290Zrw.LIZ(true, this.v, Eh(), "livesdk_preview_stream_like_icon_show", null);
    }

    public final boolean vi() {
        IRoom liveRoom;
        Room room;
        RoomAuthStatus roomAuthStatus;
        Aweme aweme = this.v;
        if (aweme == null || (liveRoom = aweme.getLiveRoom()) == null || (room = AwemeUtilsKt.toRoom(liveRoom)) == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || roomAuthStatus.enableDigg) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        this.u = Eh().fl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 535), 202));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.containerView.setVisibility(8);
        getClass();
        getMergeContext().al1().setValue(null);
        String wsMethod = MessageType.LIKE_MESSAGE.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
        pi(wsMethod, this);
        String wsMethod2 = MessageType.ROOM_AUTH_INTERVENTION_MESSAGE.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod2, "<get-wsMethod>(...)");
        pi(wsMethod2, this);
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.w = null;
        this.v = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        DraweeController controller;
        AbstractDraweeController abstractDraweeController;
        super.unLoad();
        C917410Zs8 c917410Zs8 = this.y;
        if (c917410Zs8 != null) {
            SmartImageView smartImageView = this.q;
            if (smartImageView != null) {
                controller = smartImageView.getController();
            } else {
                controller = null;
            }
            if ((controller instanceof AbstractDraweeController) && (abstractDraweeController = (AbstractDraweeController) controller) != null) {
                abstractDraweeController.removeControllerListener(c917410Zs8);
            }
        }
        this.y = null;
        Disposable disposable = this.f10188t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f10188t = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        TextView textView;
        DraweeController controller;
        PublishSubject publishSubjectOnEvent;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        this.o = viewGroup;
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ui6);
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ui5);
        } else {
            smartImageView = null;
        }
        this.q = smartImageView;
        ViewGroup viewGroup3 = this.o;
        if (viewGroup3 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.ui7);
        } else {
            smartImageView2 = null;
        }
        this.r = smartImageView2;
        ViewGroup viewGroup4 = this.o;
        if (viewGroup4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.ui8);
        } else {
            textView = null;
        }
        this.s = textView;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((String) CollectionsKt___CollectionsKt.random(z, Random.Default));
        SmartImageView smartImageView3 = this.q;
        if (smartImageView3 != null) {
            controller = smartImageView3.getController();
        } else {
            controller = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        C917410Zs8 c917410Zs8 = new C917410Zs8(null, null);
        abstractDraweeControllerBuild.addControllerListener(c917410Zs8);
        this.y = c917410Zs8;
        SmartImageView smartImageView4 = this.q;
        if (smartImageView4 != null) {
            smartImageView4.setController(abstractDraweeControllerBuild);
        }
        this.f10188t = Eh().fl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 533), 202));
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1 = Eh().Zk1();
        if (interfaceC1616790s4AZk1 != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null) {
            publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 534), 202));
        }
    }

    public final void ui(int i) {
        ViewGroup viewGroup;
        if ((i != 0 || !vi()) && (viewGroup = this.containerView) != null) {
            viewGroup.setVisibility(i);
        }
    }

    public final void wi(long j) {
        String chineseDisplayCountDownRounding;
        if (this.s == null) {
            return;
        }
        if (j == 0) {
            Context context = this.context;
            if (context != null) {
                chineseDisplayCountDownRounding = context.getString(R.string.__res_0x7f1151f9);
            } else {
                chineseDisplayCountDownRounding = null;
            }
        } else {
            chineseDisplayCountDownRounding = CountDisplayUtil.getChineseDisplayCountDownRounding(j);
        }
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(chineseDisplayCountDownRounding);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        long j;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.v = aweme;
        if (!PreviewInteractGroupWidget.p.LIZJ() || Eh().fl1().getValue().intValue() == 0) {
            this.containerView.setVisibility(0);
        }
        SmartImageView smartImageView = this.r;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        SmartImageView smartImageView2 = this.q;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(4);
        }
        if (room != null) {
            j = room.diggCount;
        } else {
            j = 0;
        }
        wi(j);
        getMergeContext().al1().setValue(this.x);
        String wsMethod = MessageType.LIKE_MESSAGE.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
        Jg(wsMethod, this);
        String wsMethod2 = MessageType.ROOM_AUTH_INTERVENTION_MESSAGE.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod2, "<get-wsMethod>(...)");
        Jg(wsMethod2, this);
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS59S0100000_22(this, 39));
        }
        MergeDataContext mergeContext = getMergeContext();
        this.w = ((InterfaceC1162204Zt) mergeContext.v.LIZ(mergeContext, MergeDataContext.y[5])).onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room, 104), 202));
        if (vi()) {
            ui(8);
        } else {
            ui(0);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IRoom liveRoom;
        Room room;
        RoomAuthStatus roomAuthStatus;
        boolean z2;
        Room room2;
        long j;
        IRoom liveRoom2;
        if (iMessage instanceof ILikeMessage) {
            if (vi()) {
                return;
            }
            long total = ((ILikeMessage) iMessage).getTotal();
            Aweme aweme = this.v;
            Long lValueOf = null;
            if (aweme != null && (liveRoom2 = aweme.getLiveRoom()) != null) {
                room2 = AwemeUtilsKt.toRoom(liveRoom2);
            } else {
                room2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentDigg = ");
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.diggCount);
            }
            sb.append(lValueOf);
            sb.append(", serverDiggCount = ");
            sb.append(total);
            sb.append(", isInLive = ");
            sb.append(getMergeContext().l);
            ALogger.i("preview_digg", StringBuilderCache.release(sb));
            if (room2 != null) {
                if (room2.diggCount >= total && !getMergeContext().l) {
                    return;
                }
                room2.diggCount = total;
                j = room2.diggCount;
            } else {
                j = 0;
            }
            wi(j);
            return;
        }
        if (iMessage instanceof InterfaceC917340Zs1) {
            InterfaceC917340Zs1 interfaceC917340Zs1 = (InterfaceC917340Zs1) iMessage;
            if (Intrinsics.areEqual(interfaceC917340Zs1.getName(), "room_auth_digg")) {
                long status = interfaceC917340Zs1.getStatus();
                Aweme aweme2 = this.v;
                if (aweme2 != null && (liveRoom = aweme2.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null) {
                    if (((int) status) != 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    roomAuthStatus.enableDigg = z2;
                    if (z2) {
                        ui(0);
                    } else {
                        ui(8);
                    }
                }
            }
        }
    }
}
