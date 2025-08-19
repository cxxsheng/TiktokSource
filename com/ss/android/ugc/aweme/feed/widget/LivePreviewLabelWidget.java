package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C1637570sbg;
import X.C1794806tj;
import X.C908190ZdG;
import X.C916520Zqh;
import X.C920700ZxR;
import X.C921650Zyy;
import X.C922050Zzc;
import X.C922240Zzv;
import X.C922300a01;
import X.C922370a08;
import X.C945080aal;
import X.InterfaceC1616790s4A;
import X.InterfaceC921980ZzV;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import Y.AOSubscribeS25S2100000_22;
import Y.AOSubscribeS87S1100000_22;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ProfilePicSpliceLabel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SpliceLabel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.LivePreviewFansRedPacketExp;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.FansRedPacketLogUtils;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public class LivePreviewLabelWidget extends AbstractC925730a5Y {
    public GroupedAvatars A;
    public DmtTextView B;
    public ViewGroup C;
    public DuxTextView D;
    public DuxTextView E;
    public DuxTextView F;
    public String G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10161J;
    public boolean K;
    public boolean L;
    public final int M = 1;
    public final int N = 2;

    /* renamed from: O, reason: collision with root package name */
    public Disposable f10162O;
    public Aweme o;
    public Room p;
    public FrameLayout q;
    public SmartImageView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f10163t;
    public SmartImageView u;
    public DmtTextView v;
    public FrameLayout w;
    public SmartImageView x;
    public DmtTextView y;
    public ViewGroup z;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewLabelWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.uiv;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LIZIZ;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C916520Zqh.LIZ) {
            return R.layout.__res_0x7f0d2226;
        }
        return R.layout.__res_0x7f0d2225;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        if (this.K || this.f10161J) {
            Ai();
            this.K = false;
            this.f10161J = false;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void bi() {
        ViewGroup viewGroup;
        super.bi();
        if (LiveFeedHWLayerOpt.LJ() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(0, null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ci() {
        ViewGroup viewGroup;
        super.ci();
        if (LiveFeedHWLayerOpt.LJ() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(2, null);
        }
    }

    public final void zi() {
        FrameLayout frameLayout = this.f10163t;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, null);
        }
        FrameLayout frameLayout2 = this.f10163t;
        if (frameLayout2 != null) {
            frameLayout2.setClickable(false);
        }
        C922370a08.LIZ("set mFirstLabelContainer onclick null, set isClickable false");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            frameLayout.setAlpha(1.0f);
        }
        FrameLayout frameLayout2 = this.f10163t;
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(1.0f);
        }
        FrameLayout frameLayout3 = this.w;
        if (frameLayout3 != null) {
            frameLayout3.setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.z;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        EventBusWrapper.unregister(this);
        this.K = false;
        this.f10161J = false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void ti() {
        Disposable disposable;
        EventBusWrapper.unregister(this);
        this.K = false;
        this.f10161J = false;
        Disposable disposable2 = this.f10162O;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f10162O) != null) {
            disposable.dispose();
        }
        if (this.L) {
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(12.0f);
                dmtTextView.setTypeface(Typeface.create(dmtTextView.getTypeface(), 0), 0);
            }
            this.L = false;
        }
    }

    public final boolean xi() {
        LabelInfo labelInfo;
        Room room = this.p;
        if (room != null && (labelInfo = room.dynamicLabel) != null) {
            long labelType = labelInfo.getLabelType();
            ILabelInfo.Companion.getClass();
            if (labelType == ILabelInfo.Companion.LJ && LivePreviewFansRedPacketExp.LIZ().LIZLLL() && LivePreviewFansRedPacketExp.LIZ().LIZ(FansRedPacketLogUtils.TeaSourceType.WINDOW_ICON)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Ai() {
        LabelInfo labelInfo;
        String str;
        String idString;
        Object objValueOf;
        C920700ZxR c920700ZxR;
        HashMap<String, String> map;
        String requestId;
        User owner;
        Room room = this.p;
        if (room != null && (labelInfo = room.assistLabel) != null) {
            long labelType = labelInfo.getLabelType();
            ILabelInfo.Companion.getClass();
            if (labelType == ILabelInfo.Companion.LJIIJJI) {
                if (!this.H) {
                    this.I = true;
                    return;
                }
                this.I = false;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                VHPreviewContext vHPreviewContextEh = Eh();
                String str2 = "";
                if (vHPreviewContextEh == null || (str = vHPreviewContextEh.j) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
                eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                Room room2 = this.p;
                if (room2 == null || (owner = room2.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                eventMapBuilderNewBuilder.appendParam("anchor_id", idString);
                Room room3 = this.p;
                if (room3 == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Long.valueOf(room3.getId());
                }
                eventMapBuilderNewBuilder.appendParam("room_id", objValueOf);
                Aweme aweme = this.o;
                if (aweme != null && (requestId = aweme.getRequestId()) != null) {
                    str2 = requestId;
                }
                eventMapBuilderNewBuilder.appendParam("request_id", str2);
                eventMapBuilderNewBuilder.appendParam("action_type", "show");
                C922050Zzc unRecyclableData = getUnRecyclableData();
                if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (map = c920700ZxR.LJIJJLI) != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_real_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget", "logGamePromoteAssistlabelRealShow", "()V", "0");
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        String ownerUserIdString;
        LabelInfo labelInfo;
        ViewGroup viewGroup;
        super.gi();
        Long lValueOf = null;
        if (LiveFeedHWLayerOpt.LJ() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(0, null);
        }
        Room room = this.p;
        if (room != null && (labelInfo = room.assistLabel) != null) {
            long labelType = labelInfo.getLabelType();
            ILabelInfo.Companion.getClass();
            if (labelType == ILabelInfo.Companion.LIZLLL) {
                Aweme aweme = this.o;
                String str = Eh().j;
                if (aweme != null) {
                    LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                    if (str != null) {
                        liveLogParamLJFF.LIZ = str;
                    }
                    liveLogParamLJFF.LIZIZ = "live_cell";
                    liveLogParamLJFF.LIZJ("follow_status", liveLogParamLJFF.LJ("is_fans"));
                    liveLogParamLJFF.LJ = "click";
                    C921650Zyy.LIZ.LIZIZ("livesdk_preview_joint_show", liveLogParamLJFF);
                }
            }
        }
        if (UIUtils.isViewVisible(this.z)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_live", 1);
            Room room2 = this.p;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getRoomId());
            }
            eventMapBuilderNewBuilder.appendParam("group_id", lValueOf);
            Room room3 = this.p;
            if (room3 == null || (ownerUserIdString = room3.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", ownerUserIdString);
            eventMapBuilderNewBuilder.appendParam("enter_from", Eh().j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_watching_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget", "onViewHolderSelect", "()V", "0");
        }
        EventBusWrapper.register(this);
        this.K = false;
        Fragment fragment = Eh().z;
        if (fragment != null && fragment.isResumed()) {
            Ai();
        } else {
            this.f10161J = true;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Wh() {
        FrameLayout frameLayout;
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        FrameLayout frameLayout2;
        SmartImageView smartImageView2;
        DmtTextView dmtTextView2;
        FrameLayout frameLayout3;
        SmartImageView smartImageView3;
        DmtTextView dmtTextView3;
        ViewGroup viewGroup;
        GroupedAvatars groupedAvatars;
        DmtTextView dmtTextView4;
        ViewGroup viewGroup2;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        ViewGroup viewGroup3 = this.containerView;
        DuxTextView duxTextView3 = null;
        if (viewGroup3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.o1k);
        } else {
            frameLayout = null;
        }
        this.q = frameLayout;
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.o1m);
        } else {
            smartImageView = null;
        }
        this.r = smartImageView;
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.o1l);
        } else {
            dmtTextView = null;
        }
        this.s = dmtTextView;
        ViewGroup viewGroup6 = this.containerView;
        if (viewGroup6 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.o5__res_0x7f0a64d8);
        } else {
            frameLayout2 = null;
        }
        this.f10163t = frameLayout2;
        ViewGroup viewGroup7 = this.containerView;
        if (viewGroup7 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.o5_);
        } else {
            smartImageView2 = null;
        }
        this.u = smartImageView2;
        ViewGroup viewGroup8 = this.containerView;
        if (viewGroup8 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.o59);
        } else {
            dmtTextView2 = null;
        }
        this.v = dmtTextView2;
        ViewGroup viewGroup9 = this.containerView;
        if (viewGroup9 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.o34);
        } else {
            frameLayout3 = null;
        }
        this.w = frameLayout3;
        ViewGroup viewGroup10 = this.containerView;
        if (viewGroup10 != null) {
            smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.o33);
        } else {
            smartImageView3 = null;
        }
        this.x = smartImageView3;
        ViewGroup viewGroup11 = this.containerView;
        if (viewGroup11 != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.o35);
        } else {
            dmtTextView3 = null;
        }
        this.y = dmtTextView3;
        ViewGroup viewGroup12 = this.containerView;
        if (viewGroup12 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.vlu);
        } else {
            viewGroup = null;
        }
        this.z = viewGroup;
        ViewGroup viewGroup13 = this.containerView;
        if (viewGroup13 != null) {
            groupedAvatars = (GroupedAvatars) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.vlt);
        } else {
            groupedAvatars = null;
        }
        this.A = groupedAvatars;
        ViewGroup viewGroup14 = this.containerView;
        if (viewGroup14 != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id.vlv);
        } else {
            dmtTextView4 = null;
        }
        this.B = dmtTextView4;
        ViewGroup viewGroup15 = this.containerView;
        if (viewGroup15 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id.hdk);
        } else {
            viewGroup2 = null;
        }
        this.C = viewGroup2;
        ViewGroup viewGroup16 = this.containerView;
        if (viewGroup16 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup16, R.id.hdl);
        } else {
            duxTextView = null;
        }
        this.D = duxTextView;
        ViewGroup viewGroup17 = this.containerView;
        if (viewGroup17 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup17, R.id.hdj);
        } else {
            duxTextView2 = null;
        }
        this.E = duxTextView2;
        ViewGroup viewGroup18 = this.containerView;
        if (viewGroup18 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup18, R.id.hdm);
        }
        this.F = duxTextView3;
        Disposable disposableSubscribe2 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 422), BalanceExecutionNormalLow.ID));
        if (disposableSubscribe2 != null) {
            autoDispose(disposableSubscribe2);
        }
        C908190ZdG c908190ZdG = (C908190ZdG) Nh(C908190ZdG.class);
        if (c908190ZdG != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c908190ZdG.c.LIZ(c908190ZdG, C908190ZdG.l[1])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS889S0100000_5(this, 217), BalanceExecutionNormalLow.ID))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0235 A[Catch: all -> 0x023f, TryCatch #2 {all -> 0x023f, blocks: (B:138:0x018f, B:140:0x0193, B:143:0x019a, B:145:0x01c9, B:147:0x01d2, B:149:0x01db, B:151:0x01df, B:152:0x01e2, B:154:0x01e6, B:155:0x01e9, B:157:0x01ed, B:158:0x01f0, B:160:0x01f4, B:161:0x01f7, B:163:0x0200, B:165:0x0204, B:166:0x020b, B:168:0x020f, B:169:0x0216, B:171:0x0225, B:172:0x0231, B:173:0x0235, B:175:0x0239), top: B:285:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ui() {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget.ui():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        this.K = true;
    }

    public void Ci(boolean z) {
        if (!z) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    @Subscribe
    public final void onRecommendToFriends(C922240Zzv event) {
        LabelInfo labelInfo;
        Room room;
        LabelInfo labelInfo2;
        ProfilePicSpliceLabel profilePicSpliceLabel;
        List<ILabelProfileItem> profileList;
        IAccountUserService iAccountUserServiceUserService;
        com.ss.android.ugc.aweme.profile.model.User curUser;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 1) {
            return;
        }
        long j = event.LIZIZ;
        Long l = Eh().b;
        if (l != null && j == l.longValue()) {
            LabelInfo labelInfo3 = null;
            if (event.LIZJ) {
                wi(null);
                return;
            }
            if (!UIUtils.isViewVisible(this.z)) {
                return;
            }
            Room room2 = this.p;
            int i = 0;
            if (room2 == null || (labelInfo = room2.assistLabel) == null) {
                return;
            }
            long displayType = labelInfo.getDisplayType();
            ILabelInfo.Companion.getClass();
            if (displayType != ILabelInfo.Companion.LJII || (room = this.p) == null || (labelInfo2 = room.assistLabel) == null || (profilePicSpliceLabel = labelInfo2.getProfilePicSpliceLabel()) == null || (profileList = profilePicSpliceLabel.getProfileList()) == null || (iAccountUserServiceUserService = AccountProxyService.userService()) == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (uid = curUser.getUid()) == null) {
                return;
            }
            Iterator<T> it = profileList.iterator();
            int i2 = -1;
            while (it.hasNext()) {
                int i3 = i + 1;
                if (TextUtils.equals(String.valueOf(((ILabelProfileItem) it.next()).getUserId()), uid)) {
                    i2 = i;
                }
                i = i3;
            }
            if (i2 == -1) {
                return;
            }
            profileList.remove(i2);
            Room room3 = this.p;
            if (room3 != null) {
                labelInfo3 = room3.assistLabel;
            }
            wi(labelInfo3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Zzx] */
    @Subscribe
    public final void onShowLivePromptDialog(C922300a01 event) {
        Room room;
        String ownerUserIdString;
        Aweme aweme;
        com.ss.android.ugc.aweme.profile.model.User author;
        FragmentManager fragmentManager;
        com.ss.android.ugc.aweme.profile.model.User author2;
        Intrinsics.checkNotNullParameter(event, "event");
        long j = event.LIZ;
        long roomId = 0;
        if (j != 0 && (room = this.p) != null && j == room.getRoomId()) {
            Room room2 = this.p;
            String str = "0";
            if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            Room room3 = this.p;
            if (room3 != null) {
                roomId = room3.getRoomId();
            }
            String str2 = Eh().j;
            Aweme aweme2 = this.o;
            if ((aweme2 != null && (author2 = aweme2.getAuthor()) != null && author2.getFollowStatus() == 1) || ((aweme = this.o) != null && (author = aweme.getAuthor()) != null && author.getFollowStatus() == 2)) {
                str = ProfileManager.VERSION;
            }
            String str3 = Eh().o;
            if (str3 == null) {
                str3 = "";
            }
            C1794806tj c1794806tj = new C1794806tj(ownerUserIdString, roomId, str2, "live_cell", str, str3);
            final Context context = this.context;
            Fragment fragment = Eh().z;
            if (fragment != null) {
                fragmentManager = fragment.getFragmentManager();
            } else {
                fragmentManager = null;
            }
            final long j2 = event.LIZ;
            final ?? r0 = new ILiveRecommendToFriendsCallback() { // from class: X.0Zzx
                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                public final void onFailed() {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f115396).show();
                }

                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                public final void onSuccess(long j3) {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f115397).show();
                    InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
                    if (interfaceC922270ZzyLIZ != null) {
                        interfaceC922270ZzyLIZ.LIZJ(j2);
                    }
                    EventBusWrapper.post(new C922240Zzv(1L, j2, true));
                }
            };
            ILiveRecommendToFriendsDialogListener iLiveRecommendToFriendsDialogListener = new ILiveRecommendToFriendsDialogListener() { // from class: X.0Zzu
                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener
                public final void onDismiss() {
                }

                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener
                public final void onShow() {
                }

                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener
                public final void onConfirm() {
                    new C922250Zzw().recommendRoom(j2, true, r0);
                }
            };
            RecommendLivePromptDialog.Companion.getClass();
            if (fragmentManager != null) {
                RecommendLivePromptDialog recommendLivePromptDialog = new RecommendLivePromptDialog();
                recommendLivePromptDialog.params = c1794806tj;
                recommendLivePromptDialog.listener = iLiveRecommendToFriendsDialogListener;
                recommendLivePromptDialog.showNow(fragmentManager, "ShareFansPromptDialog");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r9) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wi(com.bytedance.android.livesdkapi.depend.model.live.LabelInfo r20) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget.wi(com.bytedance.android.livesdkapi.depend.model.live.LabelInfo):void");
    }

    public final void vi(final LabelInfo labelInfo, final DmtTextView dmtTextView, final SmartImageView smartImageView) {
        Long lValueOf;
        String textColor;
        ImageModel background;
        List<String> list;
        String str;
        LabelInfo labelInfo2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind dynamic label: type ");
        Room room = this.p;
        List<String> list2 = null;
        if (room != null && (labelInfo2 = room.dynamicLabel) != null) {
            lValueOf = Long.valueOf(labelInfo2.getLabelType());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C922370a08.LIZ(StringBuilderCache.release(sb));
        if (dmtTextView == null || smartImageView == null) {
            return;
        }
        if (labelInfo == null) {
            dmtTextView.setVisibility(8);
            smartImageView.setVisibility(8);
            return;
        }
        final Context context = this.context;
        if (context == null) {
            return;
        }
        if (labelInfo.getLabelType() == ILabelInfo.Companion.getTYPE_PAID_LIVE_ASSIST() && (str = this.G) != null) {
            if (str.length() > 0) {
                smartImageView.setVisibility(8);
                dmtTextView.setVisibility(0);
                dmtTextView.setCompoundDrawables(null, null, null, null);
                dmtTextView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0842f5));
                dmtTextView.setTextColor(-1);
                dmtTextView.setText(str);
                return;
            }
            dmtTextView.setVisibility(8);
            return;
        }
        if (LivePreviewFansRedPacketExp.LIZ().LIZLLL() && xi()) {
            Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zz4
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "LivePreviewLabelWidget_FansRedPacketLabel";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    LabelInfo labelInfo3;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Room room2 = this.LIZ.p;
                    if (room2 != null && (labelInfo3 = room2.dynamicLabel) != null) {
                        long labelType = labelInfo3.getLabelType();
                        ILabelInfo.Companion.getClass();
                        if (labelType != ILabelInfo.Companion.LJ || params.containsKey("redpack_source")) {
                            return;
                        }
                        List<String> list3 = C909400ZfD.LIZ;
                        Bundle bundle = new Bundle();
                        FragmentBundleDataDelegateKt.put(bundle, "redpack_source", FansRedPacketLogUtils.LIZ(this.LIZ.p));
                        C909400ZfD.LIZ(params, bundle);
                    }
                }
            });
            C922370a08.LIZ("set mFirstLabelContainer onclick");
            FrameLayout frameLayout = this.f10163t;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS59S0100000_22(this, 32));
            }
        } else {
            zi();
        }
        long displayType = labelInfo.getDisplayType();
        if (displayType == ILabelInfo.Companion.LJI) {
            dmtTextView.setVisibility(8);
            smartImageView.setVisibility(0);
            ImageModel wholeLabel = labelInfo.getWholeLabel();
            if (wholeLabel != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(wholeLabel.mUrls));
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.05jz
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        if (imageInfo != null) {
                            SmartImageView smartImageView2 = smartImageView;
                            ViewGroup.LayoutParams layoutParams = smartImageView2.getLayoutParams();
                            layoutParams.width = (int) (layoutParams.height * (imageInfo.getWidth() / imageInfo.getHeight()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (displayType != ILabelInfo.Companion.LJFF) {
            return;
        }
        smartImageView.setVisibility(8);
        dmtTextView.setVisibility(8);
        dmtTextView.setCompoundDrawables(null, null, null, null);
        dmtTextView.setBackground(null);
        SpliceLabel spliceLabel = labelInfo.getSpliceLabel();
        if (spliceLabel != null) {
            textColor = spliceLabel.getTextColor();
        } else {
            textColor = null;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor));
        SpliceLabel spliceLabel2 = labelInfo.getSpliceLabel();
        if (spliceLabel2 != null) {
            if (spliceLabel2.getTextSize() > 0) {
                dmtTextView.setTextSize(spliceLabel2.getTextSize());
                this.L = true;
            }
            Typeface typeface = dmtTextView.getTypeface();
            if (spliceLabel2.getBold() == 2 && spliceLabel2.getItalic() == 2) {
                dmtTextView.setTypeface(typeface, 3);
                this.L = true;
            } else if (spliceLabel2.getBold() == 2) {
                dmtTextView.setTypeface(typeface, 1);
                this.L = true;
            } else if (spliceLabel2.getItalic() == 2) {
                dmtTextView.setTypeface(typeface, 2);
                this.L = true;
            }
        }
        SpliceLabel spliceLabel3 = labelInfo.getSpliceLabel();
        if (spliceLabel3 != null) {
            background = spliceLabel3.getBackground();
        } else {
            background = null;
        }
        if (background != null) {
            list = background.mUrls;
        } else {
            list = null;
        }
        Lighten.load(new BaseImageUrlModel(list)).loadBitmap(new DummyImageLoadListener() { // from class: X.0a4C
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                dmtTextView.setVisibility(8);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                String text;
                dmtTextView.setVisibility(0);
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmap);
                Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
                roundedBitmapDrawableCreate.setCornerRadius(C915890Zpg.LIZ(4));
                dmtTextView.setBackgroundDrawable(roundedBitmapDrawableCreate);
                DmtTextView dmtTextView2 = dmtTextView;
                SpliceLabel spliceLabel4 = labelInfo.getSpliceLabel();
                if (spliceLabel4 != null) {
                    text = spliceLabel4.getText();
                } else {
                    text = null;
                }
                dmtTextView2.setText(text);
            }
        });
        final SpliceLabel spliceLabel4 = labelInfo.getSpliceLabel();
        if (spliceLabel4 == null || spliceLabel4.getIcon() == null) {
            return;
        }
        ImageModel icon = spliceLabel4.getIcon();
        if (icon != null) {
            list2 = icon.mUrls;
        }
        Lighten.load(new BaseImageUrlModel(list2)).loadBitmap(new DummyImageLoadListener() { // from class: X.0MOZ
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmap);
                Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
                int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
                int width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * iDip2Px);
                if (spliceLabel4.getIconHeight() > 0) {
                    iDip2Px = (int) UIUtils.dip2Px(context, spliceLabel4.getIconHeight());
                }
                if (spliceLabel4.getIconWidth() > 0) {
                    width = (int) UIUtils.dip2Px(context, spliceLabel4.getIconWidth());
                }
                if (spliceLabel4.getIconRadius() > 0) {
                    roundedBitmapDrawableCreate.setCornerRadius(UIUtils.dip2Px(context, spliceLabel4.getIconRadius()));
                }
                roundedBitmapDrawableCreate.setBounds(0, 0, width, iDip2Px);
                dmtTextView.setCompoundDrawables(roundedBitmapDrawableCreate, null, null, null);
            }
        });
    }

    public final Disposable yi(Context context, String str, String str2, String str3, Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit> function5) {
        if (context == null) {
            Boolean bool = Boolean.FALSE;
            function5.invoke(str, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
            return null;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS87S1100000_22(context, str, 5));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS25S2100000_22(context, str3, str2, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(86);
        Observable observableCombineLatest = Observable.combineLatest(observableCreate, observableCreate2, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0Zzs
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                this.LIZ = aFLambdaS435S0000000_22;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableCombineLatest.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS134S1100000_8((Function5) function5, (Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit>) str, (String) 3), BalanceExecutionNormalLow.ID), new AConsumerS109S0100000_22((Function1) new ALambdaS134S1100000_8((Function5) function5, (Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit>) str, (String) 4), BalanceExecutionNormalLow.ID));
    }
}
