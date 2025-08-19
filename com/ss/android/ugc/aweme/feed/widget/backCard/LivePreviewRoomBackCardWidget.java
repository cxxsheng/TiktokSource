package com.ss.android.ugc.aweme.feed.widget.backCard;

import X.AbstractC925730a5Y;
import X.C0LNJ;
import X.C0W7S;
import X.C0ZVG;
import X.C1308704xW;
import X.C1621630sBy;
import X.C1641306Oa;
import X.C1EWD;
import X.C1EWF;
import X.C779660UbR;
import X.C915890Zpg;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C916790Zr8;
import X.C917770Zsi;
import X.C917780Zsj;
import X.C917790Zsk;
import X.C917800Zsl;
import X.C920120ZwV;
import X.C920700ZxR;
import X.C920890Zxk;
import X.C921650Zyy;
import X.C922050Zzc;
import X.C924990a4M;
import X.C925080a4V;
import X.C925090a4W;
import X.C925110a4Y;
import X.C925120a4Z;
import X.C925130a4a;
import X.C925140a4b;
import X.C925160a4d;
import X.C925270a4o;
import X.C925390a50;
import X.C925450a56;
import X.C927030a7e;
import X.C941030aUE;
import X.InterfaceC1659530tB6;
import X.InterfaceC916960ZrP;
import X.InterfaceC921980ZzV;
import Y.ACListenerS258S0000000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.livesdk.experiment.LivePreviewDialogOpt;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.merge.PreviewViewHolderStatus;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.experiments.LiveBackCardWidgetLeakOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewRoomBackFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.backCard.LivePreviewRoomBackCardWidget;
import com.ss.android.ugc.aweme.feed.widget.backCard.api.LiveRoomBackPreviewCardApi;
import com.ss.android.ugc.aweme.feed.widget.backCard.model.LiveRoomBackPreviewShowKeva;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS21S0001000_4;
import kotlin.jvm.internal.ALambdaS49S0100100_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewRoomBackCardWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public Disposable A;
    public View C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public C0LNJ H;
    public boolean o;
    public Room p;
    public ViewGroup q;
    public C925110a4Y r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10176t;
    public ViewPropertyAnimator u;
    public Aweme v;
    public boolean w;
    public TextView x;
    public boolean z;
    public final C925090a4W y = new Object() { // from class: X.0a4W
        @Subscribe
        public final void onReceived(C0LNR event) {
            String uid;
            User author;
            C925110a4Y c925110a4Y;
            C920700ZxR c920700ZxR;
            Intrinsics.checkNotNullParameter(event, "event");
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceived: e=");
            sb.append(event);
            sb.append(" isNonCardShowing=");
            sb.append(this.LIZ.Di());
            ALog.i(strLIZIZ, StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(event.LIZ, this.LIZ.v)) {
                return;
            }
            LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget = this.LIZ;
            livePreviewRoomBackCardWidget.H = event.LIZIZ;
            if (!livePreviewRoomBackCardWidget.z && livePreviewRoomBackCardWidget.Di()) {
                LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget2 = this.LIZ;
                if (!livePreviewRoomBackCardWidget2.w) {
                    livePreviewRoomBackCardWidget2.yi();
                    return;
                }
                C922050Zzc unRecyclableData = livePreviewRoomBackCardWidget2.getUnRecyclableData();
                if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && c920700ZxR.LJJ != null) {
                    ALog.i(FunctoolsKt.LIZIZ(this), "return for having response already.");
                    return;
                }
                LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget3 = this.LIZ;
                livePreviewRoomBackCardWidget3.z = true;
                livePreviewRoomBackCardWidget3.r = C925130a4a.LIZ.getValue();
                C925110a4Y c925110a4Y2 = this.LIZ.r;
                if (c925110a4Y2 != null) {
                    c925110a4Y2.LJIIL = C1621630sBy.LJJIII(R.string.__res_0x7f1152f4);
                }
                C925110a4Y c925110a4Y3 = this.LIZ.r;
                if (c925110a4Y3 != null && c925110a4Y3.LJIIL() == -1 && (c925110a4Y = this.LIZ.r) != null) {
                    c925110a4Y.LJIILJJIL();
                }
                PreviewCardConditionRecord previewCardConditionRecordCi = this.LIZ.Ci();
                if (previewCardConditionRecordCi != null) {
                    Aweme aweme = this.LIZ.v;
                    if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
                        uid = "0";
                    }
                    previewCardConditionRecordCi.LIZ = uid;
                }
                this.LIZ.Pi(2);
            }
        }
    };
    public final C779660UbR B = (C779660UbR) LivePreviewEndLiveCardExp.LIZIZ.getValue();

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewRoomBackCardWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.we7;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        this.o = true;
    }

    public final String Ai() {
        int iLJIIJJI;
        C925110a4Y c925110a4Y = this.r;
        if (c925110a4Y != null) {
            iLJIIJJI = c925110a4Y.LJIIJJI();
        } else {
            iLJIIJJI = 0;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("strategy", iLJIIJJI));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final PreviewCardConditionRecord Ci() {
        Room room = this.p;
        if (room != null) {
            return C924990a4M.LIZIZ(Long.valueOf(room.getRoomId()));
        }
        return null;
    }

    public final boolean Di() {
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (!(unRecyclableData instanceof C920700ZxR)) {
            unRecyclableData = null;
        }
        if (unRecyclableData == null || unRecyclableData.LIZLLL) {
            return false;
        }
        return true;
    }

    public final boolean Hi() {
        String strLJIIIZ;
        C925110a4Y c925110a4Y = this.r;
        if (c925110a4Y != null) {
            strLJIIIZ = c925110a4Y.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        return Intrinsics.areEqual(strLJIIIZ, "game_live");
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.BACK_ROOM_WIDGET;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class});
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listListOf, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        Long lValueOf;
        super.Zh();
        this.o = false;
        if (Di()) {
            Room room = this.p;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            C924990a4M.LIZ(lValueOf);
        }
    }

    public final boolean Gi() {
        boolean zIsLive;
        User author;
        Aweme aweme = this.v;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            zIsLive = author.isLive();
        } else {
            zIsLive = true;
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEndLive2 = ");
        sb.append(!zIsLive);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        return !zIsLive;
    }

    public final void ui() {
        if (!this.w) {
            return;
        }
        Disposable disposable = this.A;
        if (disposable != null) {
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.A;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.A = null;
                this.E = true;
            } else {
                this.E = false;
            }
        }
        onCountDownEvent(0);
        this.D = false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        String nickname;
        User author;
        super.unLoad();
        ALog.i(FunctoolsKt.LIZIZ(this), "unLoad()");
        EventBusWrapper.unregister(this.y);
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregister for ");
        Aweme aweme = this.v;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        this.D = false;
    }

    public final void Li() {
        C920120ZwV c920120ZwV;
        VideoViewHolderProducerParams videoViewHolderProducerParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        if (Eh().getViewHolderStatus() == PreviewViewHolderStatus.ON_SELECT) {
            VHPreviewContext vHPreviewContextEh = Eh();
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (videoViewHolderProducerParams = c920120ZwV.u2) != null && (interfaceC1659530tB6 = videoViewHolderProducerParams.LIZLLL) != null) {
                if (Intrinsics.areEqual(this.v, interfaceC1659530tB6.feedDataContext().getCurrentItem()) && interfaceC1659530tB6.feedViewPagerContext().LJIILIIL()) {
                    interfaceC1659530tB6.feedViewPagerContext().moveViewPagerToNext(true);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS853S0100000_22(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
                } else {
                    ALog.i(FunctoolsKt.LIZIZ(this), "sendScrollEvent, send failed");
                }
            }
        }
    }

    public final void Mi() {
        String strLJIIIZ;
        C920700ZxR c920700ZxR;
        Room room = this.p;
        if (room != null) {
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_window_aggr_xclick", zi(room));
        }
        C925110a4Y c925110a4Y = this.r;
        Long lValueOf = null;
        if (c925110a4Y != null) {
            strLJIIIZ = c925110a4Y.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ, "end_live") && Gi() && this.w) {
            LivePreviewEndLiveCardExp.LIZLLL = true;
            Li();
            return;
        }
        Ui(false);
        Si();
        C925390a50.LIZIZ(this, false);
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
            unRecyclableData.LIZLLL = false;
        }
        C922050Zzc unRecyclableData2 = getUnRecyclableData();
        if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
            unRecyclableData2.LJIIZILJ = false;
        }
        C922050Zzc unRecyclableData3 = getUnRecyclableData();
        if ((unRecyclableData3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData3) != null) {
            c920700ZxR.LJJ = null;
        }
        Room room2 = this.p;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        C924990a4M.LIZ(lValueOf);
    }

    public final void Oi() {
        C920700ZxR c920700ZxR;
        C917800Zsl c917800Zsl;
        List<Room> listLIZIZ;
        List<String> list;
        C925110a4Y c925110a4Y;
        if (!vi() || ((c925110a4Y = this.r) != null && c925110a4Y.LJ())) {
            C922050Zzc unRecyclableData = getUnRecyclableData();
            if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c917800Zsl = c920700ZxR.LJJ) != null && (listLIZIZ = c917800Zsl.LIZIZ()) != null) {
                for (Room room : listLIZIZ) {
                    if (room != null) {
                        ImageModel cover = room.getCover();
                        if (cover != null) {
                            list = cover.mUrls;
                        } else {
                            list = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
                        lightenImageRequestBuilderLoad.with(this.context);
                        lightenImageRequestBuilderLoad.loadBitmap();
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        long j;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewGroup viewGroup;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (!(unRecyclableData instanceof C920700ZxR)) {
            unRecyclableData = null;
        }
        if (unRecyclableData != null && unRecyclableData.LIZLLL) {
            j = 0;
        } else {
            j = 200;
        }
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 != null) {
            viewGroup2.measure(-2, -2);
        }
        ViewGroup viewGroup3 = this.q;
        if (viewGroup3 != null) {
            viewGroup3.setTranslationY(viewGroup3.getMeasuredHeight());
        }
        ViewGroup viewGroup4 = this.q;
        if (viewGroup4 != null) {
            viewGroup4.setAlpha(0.0f);
        }
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(0);
        }
        C925110a4Y c925110a4Y = this.r;
        if (c925110a4Y != null && c925110a4Y.LIZIZ() && (viewGroup = this.containerView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 2170));
        }
        ViewGroup viewGroup6 = this.q;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(0);
        }
        ViewGroup viewGroup7 = this.q;
        if (viewGroup7 != null && (viewPropertyAnimatorAnimate = viewGroup7.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationY.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(j)) != null) {
            duration.withEndAction(new Runnable() { // from class: X.0a4X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget;
                    Room room;
                    ViewGroup viewGroup8 = this.a.q;
                    if (viewGroup8 != null) {
                        viewGroup8.setTranslationY(0.0f);
                    }
                    LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget2 = this.a;
                    if (livePreviewRoomBackCardWidget2.o) {
                        if (livePreviewRoomBackCardWidget2.Di() && (room = (livePreviewRoomBackCardWidget = this.a).p) != null) {
                            LiveOuterService.LLLLLLIL().LLIIIJ();
                            C921650Zyy.LIZ.LIZIZ("livesdk_live_window_seed_room_show", livePreviewRoomBackCardWidget.zi(room));
                        }
                        this.a.Ki();
                    }
                    C922050Zzc unRecyclableData2 = this.a.getUnRecyclableData();
                    if (!(unRecyclableData2 instanceof C920700ZxR)) {
                        unRecyclableData2 = null;
                    }
                    if (unRecyclableData2 != null) {
                        unRecyclableData2.LIZLLL = true;
                    }
                    C922050Zzc unRecyclableData3 = this.a.getUnRecyclableData();
                    if ((unRecyclableData3 instanceof C920700ZxR) && unRecyclableData3 != null) {
                        unRecyclableData3.LJIIZILJ = true;
                    }
                }
            });
        }
    }

    public final void Qi() {
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendFallbackEventForEndLive, isEndLive=");
        sb.append(Gi());
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        if (Gi() && this.w) {
            if (this.H != null) {
                ALog.i(FunctoolsKt.LIZIZ(this), "post Fallback event ");
                EventBusWrapper.post(new C0LNJ(Eh().j, -1, this.v, "draw"));
            }
            this.H = null;
        }
    }

    public final void Ri() {
        if (this.D) {
            return;
        }
        this.D = true;
        int iLIZJ = this.B.LIZJ();
        onCountDownEvent(iLIZJ);
        this.A = Observable.intervalRange(0L, iLIZJ + 1, 0L, 1L, TimeUnit.SECONDS).map(new AFunctionS455S0100000_22(new ALambdaS21S0001000_4(iLIZJ, 6), 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 471), 173), Functions.LIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    @Override // X.InterfaceC916960ZrP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0() {
        /*
            r3 = this;
            android.view.ViewGroup r0 = r3.q
            if (r0 == 0) goto L46
            android.view.ViewPropertyAnimator r1 = r0.animate()
            if (r1 == 0) goto L46
            android.view.ViewGroup r0 = r3.q
            if (r0 == 0) goto L44
            int r0 = r0.getHeight()
        L12:
            float r0 = (float) r0
            android.view.ViewPropertyAnimator r1 = r1.translationY(r0)
            if (r1 == 0) goto L46
            r0 = 0
            android.view.ViewPropertyAnimator r2 = r1.alpha(r0)
            if (r2 == 0) goto L46
            r0 = 200(0xc8, double:9.9E-322)
            android.view.ViewPropertyAnimator r1 = r2.setDuration(r0)
            if (r1 == 0) goto L46
            X.0Zr7 r0 = new X.0Zr7
            r0.<init>()
            android.view.ViewPropertyAnimator r1 = r1.withEndAction(r0)
            if (r1 == 0) goto L46
            X.0Zr6 r0 = new X.0Zr6
            r0.<init>()
            android.view.ViewPropertyAnimator r0 = r1.setListener(r0)
        L3c:
            r3.u = r0
            if (r0 == 0) goto L43
            r0.start()
        L43:
            return
        L44:
            r0 = 0
            goto L12
        L46:
            r0 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.backCard.LivePreviewRoomBackCardWidget.c0():void");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        C0ZVG c0zvg;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        C920700ZxR c920700ZxR;
        C917800Zsl c917800Zsl;
        ILivePlayerClient iLivePlayerClient2;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        super.gi();
        this.o = true;
        C0ZVG c0zvg2 = (C0ZVG) Nh(C0ZVG.class);
        Boolean value = null;
        if (c0zvg2 != null && (iLivePlayerClient2 = c0zvg2.c) != null && (eventHub2 = iLivePlayerClient2.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null) {
            value = firstFrame2.getValue();
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            this.F = true;
        } else {
            Fragment fragment = Eh().z;
            if (fragment != null && (c0zvg = (C0ZVG) Nh(C0ZVG.class)) != null && (iLivePlayerClient = c0zvg.c) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                firstFrame.observe(fragment, new C1308704xW(new ALambdaS906S0100000_22(this, 472)));
            }
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c917800Zsl = c920700ZxR.LJJ) != null) {
            Ni(c917800Zsl);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        String nickname;
        Fragment fragment;
        C0ZVG c0zvg;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        User author;
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelect name = ");
        Aweme aweme = this.v;
        Long lValueOf = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        super.hi();
        Ui(false);
        this.o = false;
        if (Di()) {
            Room room = this.p;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            C924990a4M.LIZ(lValueOf);
        }
        ui();
        yi();
        if (this.G) {
            LivePreviewEndLiveCardExp.LIZJ = true;
        }
        if (ViewLeakFixV3.LIZ() && (fragment = Eh().z) != null && (c0zvg = (C0ZVG) Nh(C0ZVG.class)) != null && (iLivePlayerClient = c0zvg.c) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            firstFrame.removeObservers(fragment);
        }
    }

    public final boolean xi() {
        int iLJFF;
        if (Gi()) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LiveRoomBackPreviewShowKeva.LIZ();
        if (LiveRoomBackPreviewShowKeva.LIZ() != 0) {
            C925110a4Y c925110a4Y = this.r;
            if (c925110a4Y != null) {
                iLJFF = c925110a4Y.LJFF();
            } else {
                iLJFF = 3;
            }
            if (jCurrentTimeMillis >= UnitUtils.day2Mill(iLJFF)) {
                ((Keva) LiveRoomBackPreviewShowKeva.LIZ.getValue()).storeLong("room_back_preview_show_last_time", 0L);
            }
        }
        if (LiveRoomBackPreviewShowKeva.LIZ() == 0) {
            return true;
        }
        return false;
    }

    public final void yi() {
        if (!Eh().ql1().getValue().booleanValue() && this.w) {
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteEndLivePreview aweme = ");
            sb.append(this.v);
            ALog.i(strLIZIZ, StringBuilderCache.release(sb));
            EventBusWrapper.post(new C0LNJ(Eh().j, -1, this.v, "boost"));
        }
    }

    public final void Ki() {
        Observable<C941030aUE<Object>> observableSubscribeOn;
        Observable<C941030aUE<Object>> observableObserveOn;
        Disposable disposableSubscribe;
        C920700ZxR c920700ZxR;
        C917800Zsl c917800Zsl;
        List<Room> listLIZIZ;
        ArrayList arrayList = new ArrayList();
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c917800Zsl = c920700ZxR.LJJ) != null && (listLIZIZ = c917800Zsl.LIZIZ()) != null) {
            for (Room room : listLIZIZ) {
                if (room != null) {
                    arrayList.add(Long.valueOf(room.getRoomId()));
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZJ(zi(room));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            LiveRoomBackPreviewCardApi.LIZ.getClass();
            Observable<C941030aUE<Object>> observableWriteImpression = C925270a4o.LIZ().writeImpression(1, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            if (observableWriteImpression != null && (observableSubscribeOn = observableWriteImpression.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(191), 173), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(192), 173))) != null) {
                autoDispose(disposableSubscribe);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        User author;
        super.Wh();
        ALog.i(FunctoolsKt.LIZIZ(this), "onLoad()");
        ViewGroup viewGroup2 = this.containerView;
        String nickname = null;
        if (viewGroup2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.we6);
        } else {
            viewGroup = null;
        }
        this.q = viewGroup;
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jn3);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Nh(C1641306Oa.class);
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZrI
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "PreviewRoomBackProcessor";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ViewGroup viewGroup4 = this.LIZ.containerView;
                if (viewGroup4 != null && viewGroup4.getVisibility() == 0) {
                    params.putString("is_background", ProfileManager.VERSION);
                }
                EventBusWrapper.register(this.LIZ);
            }
        });
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_dialog_adapter_opt", 31744, true)) {
            Disposable disposableSubscribe = Eh().il1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 465), 173));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = Eh().hl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 466), 173));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        C779660UbR c779660UbR = LivePreviewEndLiveCardExp.LIZ;
        boolean zLIZ = LivePreviewEndLiveCardExp.LIZ(Eh().j);
        this.w = zLIZ;
        if (zLIZ) {
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" --register for ");
            Aweme aweme = this.v;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                nickname = author.getNickname();
            }
            sb.append(nickname);
            ALog.i(strLIZIZ, StringBuilderCache.release(sb));
            EventBusWrapper.register(this.y);
        }
        Disposable disposableSubscribe3 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 467), 173));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        autoDispose(disposableSubscribe3);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        Long lValueOf;
        Long lValueOf2;
        ALog.i(FunctoolsKt.LIZIZ(this), "unBind()");
        Ui(false);
        this.D = false;
        ViewGroup viewGroup = this.q;
        if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.o = false;
        if (((Boolean) LivePreviewRoomBackFix.LIZ.getValue()).booleanValue()) {
            C922050Zzc unRecyclableData = getUnRecyclableData();
            if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
                unRecyclableData.LIZLLL = false;
            }
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
                unRecyclableData2.LJIIZILJ = false;
            }
            Room room = this.p;
            if (room != null) {
                lValueOf2 = Long.valueOf(room.getId());
            } else {
                lValueOf2 = null;
            }
            C924990a4M.LIZ(lValueOf2);
        } else if (Di()) {
            Room room2 = this.p;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getId());
            } else {
                lValueOf = null;
            }
            C924990a4M.LIZ(lValueOf);
        }
        this.p = null;
        EventBusWrapper.unregister(this);
        if (((Boolean) LiveBackCardWidgetLeakOpt.LIZ.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this.y);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    public final boolean vi() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        PreviewCardConditionRecord previewCardConditionRecordCi;
        C925110a4Y c925110a4Y;
        C920700ZxR c920700ZxR;
        if (Gi()) {
            return true;
        }
        C925110a4Y c925110a4Y2 = this.r;
        if (c925110a4Y2 == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePreviewRoomBackCardWidget");
        sb.append("_checkCondition");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("time:");
        PreviewCardConditionRecord previewCardConditionRecordCi2 = Ci();
        if (previewCardConditionRecordCi2 != null) {
            boolValueOf = Boolean.valueOf(previewCardConditionRecordCi2.LJ);
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        sb2.append(" slide:");
        PreviewCardConditionRecord previewCardConditionRecordCi3 = Ci();
        if (previewCardConditionRecordCi3 != null) {
            boolValueOf2 = Boolean.valueOf(previewCardConditionRecordCi3.getSlideStatus());
        } else {
            boolValueOf2 = null;
        }
        sb2.append(boolValueOf2);
        sb2.append(" drawer:");
        PreviewCardConditionRecord previewCardConditionRecordCi4 = Ci();
        if (previewCardConditionRecordCi4 != null) {
            boolValueOf3 = Boolean.valueOf(previewCardConditionRecordCi4.getDrawerStatus());
        } else {
            boolValueOf3 = null;
        }
        sb2.append(boolValueOf3);
        sb2.append(" frequency:");
        sb2.append(xi());
        sb2.append(" lastShowTime:");
        sb2.append(LiveRoomBackPreviewShowKeva.LIZ());
        sb2.append(" showTimes:");
        sb2.append(((Keva) LiveRoomBackPreviewShowKeva.LIZ.getValue()).getInt("room_back_preview_close_times", 0));
        C1EWD.LIZJ(3, strRelease, StringBuilderCache.release(sb2));
        PreviewCardConditionRecord previewCardConditionRecordCi5 = Ci();
        if (previewCardConditionRecordCi5 != null && previewCardConditionRecordCi5.getSlideStatus() && (c925110a4Y = this.r) != null && c925110a4Y.LIZJ()) {
            C922050Zzc unRecyclableData = getUnRecyclableData();
            if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null) {
                c920700ZxR.LJJ = null;
            }
            return false;
        }
        int iLJIILIIL = c925110a4Y2.LJIILIIL();
        if (iLJIILIIL != 1) {
            if (iLJIILIIL == 2 && (previewCardConditionRecordCi = Ci()) != null && previewCardConditionRecordCi.LJ && xi()) {
                return true;
            }
            return false;
        }
        PreviewCardConditionRecord previewCardConditionRecordCi6 = Ci();
        if (previewCardConditionRecordCi6 != null && previewCardConditionRecordCi6.LJ) {
            return true;
        }
        return false;
    }

    public final void Si() {
        Integer numValueOf;
        Integer numValueOf2;
        C917800Zsl c917800Zsl;
        List<Room> listLIZIZ;
        C925160a4d c925160a4d;
        C925140a4b c925140a4b;
        List<String> listLIZ;
        Observable<C941030aUE<Object>> observableSubscribeOn;
        Observable<C941030aUE<Object>> observableObserveOn;
        Disposable disposableSubscribe;
        C920700ZxR c920700ZxR;
        String string;
        C920700ZxR c920700ZxR2;
        C917800Zsl c917800Zsl2;
        List<Room> list;
        C920700ZxR c920700ZxR3;
        C917800Zsl c917800Zsl3;
        List<Room> list2;
        C920700ZxR c920700ZxR4;
        C917800Zsl c917800Zsl4;
        List<Room> listLIZIZ2;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        C917800Zsl c917800Zsl5 = null;
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR4 = (C920700ZxR) unRecyclableData) != null && (c917800Zsl4 = c920700ZxR4.LJJ) != null && (listLIZIZ2 = c917800Zsl4.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(listLIZIZ2.size());
        } else {
            numValueOf = null;
        }
        C922050Zzc unRecyclableData2 = getUnRecyclableData();
        if ((unRecyclableData2 instanceof C920700ZxR) && (c920700ZxR3 = (C920700ZxR) unRecyclableData2) != null && (c917800Zsl3 = c920700ZxR3.LJJ) != null && (list2 = c917800Zsl3.LJ) != null) {
            numValueOf2 = Integer.valueOf(((ArrayList) list2).size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            C922050Zzc unRecyclableData3 = getUnRecyclableData();
            if (unRecyclableData3 instanceof C920700ZxR) {
                C920700ZxR c920700ZxR5 = (C920700ZxR) unRecyclableData3;
                int i = 0;
                if (c920700ZxR5 != null && (c917800Zsl = c920700ZxR5.LJJ) != null && (listLIZIZ = c917800Zsl.LIZIZ()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZIZ) {
                        C922050Zzc unRecyclableData4 = getUnRecyclableData();
                        if ((unRecyclableData4 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) unRecyclableData4) != null && (c917800Zsl2 = c920700ZxR2.LJJ) != null && (list = c917800Zsl2.LJ) != null && !CollectionsKt___CollectionsKt.contains(list, obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Room room = (Room) next;
                            if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
                                string = "";
                            }
                            sb.append(string);
                            if (i < arrayList.size() - 1) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            i = i2;
                        }
                        String string2 = sb.toString();
                        if (string2 != null) {
                            C922050Zzc unRecyclableData5 = getUnRecyclableData();
                            if ((unRecyclableData5 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData5) != null) {
                                c917800Zsl5 = c920700ZxR.LJJ;
                            }
                            if ((c917800Zsl5 instanceof C925160a4d) && (c925160a4d = (C925160a4d) c917800Zsl5) != null && (c925140a4b = c925160a4d.LJFF) != null && (listLIZ = c925140a4b.LIZ()) != null) {
                                for (String str : listLIZ) {
                                    LiveRoomBackPreviewCardApi.LIZ.getClass();
                                    Observable<C941030aUE<Object>> observableCollectUnreadRequest = C925270a4o.LIZ().collectUnreadRequest(str, string2);
                                    if (observableCollectUnreadRequest != null && (observableSubscribeOn = observableCollectUnreadRequest.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(195), 173), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(196), 173))) != null) {
                                        autoDispose(disposableSubscribe);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Ti(boolean z) {
        int i;
        if (this.w) {
            View view = this.C;
            if (view != null) {
                if (!z) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
            }
            View view2 = this.C;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS258S0000000_2(8));
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        this.p = room;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.v = aweme;
        if (!LivePreviewDialogOpt.LIZ()) {
            Ui(false);
            return;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        C920700ZxR c920700ZxR;
        super.Th(i);
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHolderPauseP(fromType=");
        sb.append(i);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        ui();
        if (this.w) {
            C922050Zzc unRecyclableData = getUnRecyclableData();
            if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null) {
                c920700ZxR.LJJ = null;
            }
        }
    }

    public final boolean Ui(boolean z) {
        if (z) {
            ViewPropertyAnimator viewPropertyAnimator = this.u;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewGroup viewGroup = this.q;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                Ki();
            } else if (C925390a50.LIZJ(this)) {
                ViewGroup viewGroup2 = this.q;
                if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
                    return true;
                }
                P2();
                return true;
            }
            return true;
        }
        ViewGroup viewGroup3 = this.q;
        if (viewGroup3 != null && viewGroup3.getVisibility() == 8) {
            return true;
        }
        C925390a50.LIZ(this);
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHolderResumeP: (fromType=");
        sb.append(i);
        sb.append("), pendingCountDown = ");
        sb.append(this.E);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        if (this.E && this.w && this.B.LIZIZ()) {
            Ri();
            this.E = false;
        }
    }

    public final void onCountDownEvent(int i) {
        TextView textView;
        String strLIZ;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null && unRecyclableData.LIZLLL && (textView = this.x) != null) {
            if (i == 0) {
                strLIZ = C1621630sBy.LJJIII(R.string.__res_0x7f1152f3);
            } else {
                strLIZ = C920890Zxk.LIZ(i);
            }
            textView.setText(strLIZ);
        }
    }

    public final boolean wi(C925160a4d c925160a4d) {
        List<Room> listLIZIZ;
        C925110a4Y c925110a4Y = this.r;
        if (c925110a4Y == null) {
            return false;
        }
        if (c925110a4Y.LJIIL() == 4) {
            List<Room> listLIZIZ2 = c925160a4d.LIZIZ();
            if (listLIZIZ2 == null || listLIZIZ2.size() != 4) {
                return false;
            }
            return true;
        }
        if (c925110a4Y.LJIIL() != 2 || (listLIZIZ = c925160a4d.LIZIZ()) == null || listLIZIZ.size() != 2) {
            return false;
        }
        return true;
    }

    public final void Pi(int i) {
        int iLJIIL;
        long jLongValue;
        PreviewCardConditionRecord previewCardConditionRecordCi;
        String uid;
        Aweme aweme;
        User author;
        Long l;
        ALog.i(FunctoolsKt.LIZIZ(this), "requestData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ii(this, 0, "", 0);
        LiveRoomBackPreviewCardApi.LIZ.getClass();
        LiveRoomBackPreviewCardApi liveRoomBackPreviewCardApiLIZ = C925270a4o.LIZ();
        C925110a4Y c925110a4Y = this.r;
        if (c925110a4Y != null) {
            iLJIIL = c925110a4Y.LJIIL();
        } else {
            iLJIIL = 2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Eh().j);
        sb.append("-live_cell");
        String strRelease = StringBuilderCache.release(sb);
        PreviewCardConditionRecord previewCardConditionRecordCi2 = Ci();
        long id = 0;
        if (previewCardConditionRecordCi2 != null && (l = previewCardConditionRecordCi2.LIZJ) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (!this.w ? (previewCardConditionRecordCi = Ci()) == null || (uid = previewCardConditionRecordCi.LIZ) == null : (aweme = this.v) == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "0";
        }
        Room room = this.p;
        if (room != null) {
            id = room.getId();
        }
        Disposable disposableSubscribe = liveRoomBackPreviewCardApiLIZ.getPreviewCards(iLJIIL, strRelease, jLongValue, uid, id, i, Ai()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(C925130a4a.LIZ.getValue().LIZ(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS49S0100100_22(this, jCurrentTimeMillis, 6), 173), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 470), 173));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        C920700ZxR c920700ZxR;
        C920700ZxR c920700ZxR2;
        C917800Zsl c917800Zsl;
        super.Uh(i);
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if (!(unRecyclableData instanceof C920700ZxR)) {
            unRecyclableData = null;
        }
        if (unRecyclableData != null && unRecyclableData.LJFF) {
            Room room = this.p;
            if (room != null) {
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_live_window_seed_room_report", zi(room));
            }
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
                unRecyclableData2.LJFF = false;
            }
        }
        EventBusWrapper.unregister(this);
        C1EWF.LIZIZ(4, "PreviewDialogManager_", MiPushClient.COMMAND_UNREGISTER);
        C922050Zzc unRecyclableData3 = getUnRecyclableData();
        if ((unRecyclableData3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData3) != null && c920700ZxR.LJJ != null) {
            C922050Zzc unRecyclableData4 = getUnRecyclableData();
            if ((unRecyclableData4 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) unRecyclableData4) != null && (c917800Zsl = c920700ZxR2.LJJ) != null) {
                if (this.f10176t) {
                    this.f10176t = false;
                    return;
                }
                Ni(c917800Zsl);
            }
        }
        Ti(!Eh().ql1().getValue().booleanValue());
    }

    @Subscribe
    public final void onFetchRoomBackData(C925120a4Z roomBackCardEvent) {
        C920700ZxR c920700ZxR;
        C920700ZxR c920700ZxR2;
        C917800Zsl c917800Zsl;
        Intrinsics.checkNotNullParameter(roomBackCardEvent, "roomBackCardEvent");
        if (roomBackCardEvent.LIZJ) {
            C1EWD.LIZJ(4, "PreviewDialogManager_", "onFetchRoomBackData roomBackCardEvent onLeave");
            C922050Zzc unRecyclableData = getUnRecyclableData();
            if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) unRecyclableData) != null && (c917800Zsl = c920700ZxR2.LJJ) != null) {
                C1EWD.LIZJ(4, "PreviewDialogManager_", "onFetchRoomBackData roomBackCardEvent onLeave onCardShow");
                this.f10176t = true;
                Ni(c917800Zsl);
                return;
            }
            return;
        }
        if (!roomBackCardEvent.LIZ && Hi()) {
            Ui(false);
            Si();
            C925390a50.LIZIZ(this, false);
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && unRecyclableData2 != null) {
                unRecyclableData2.LIZLLL = false;
            }
            C922050Zzc unRecyclableData3 = getUnRecyclableData();
            if ((unRecyclableData3 instanceof C920700ZxR) && unRecyclableData3 != null) {
                unRecyclableData3.LJIIZILJ = false;
            }
            C922050Zzc unRecyclableData4 = getUnRecyclableData();
            if ((unRecyclableData4 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData4) != null) {
                c920700ZxR.LJJ = null;
                return;
            }
            return;
        }
        C1EWD.LIZJ(4, "PreviewDialogManager_", "onFetchRoomBackData");
        this.r = roomBackCardEvent.LIZIZ;
        if (this.o && vi() && roomBackCardEvent.LIZ) {
            C922050Zzc unRecyclableData5 = getUnRecyclableData();
            if (!(unRecyclableData5 instanceof C920700ZxR) || unRecyclableData5 == null || !unRecyclableData5.LIZLLL) {
                Pi(Hi() ? 1 : 0);
            }
        }
    }

    public final LiveLogParam zi(Room room) {
        String str;
        String str2;
        String str3;
        String str4;
        long jLongValue;
        String str5;
        Long l;
        String string;
        Room room2;
        Room room3;
        Long gameTagId;
        Long l2;
        C920700ZxR c920700ZxR;
        C917800Zsl c917800Zsl;
        LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
        VHPreviewContext vHPreviewContextEh = Eh();
        String str6 = "";
        if (vHPreviewContextEh == null || (str = vHPreviewContextEh.j) == null) {
            str = "";
        }
        liveLogParamFromRoom.LIZ = str;
        if (Hi()) {
            str2 = "leave_window_recommend";
        } else if (Gi()) {
            str2 = "end_live_recommend";
        } else {
            str2 = "leave_window";
        }
        liveLogParamFromRoom.LIZIZ = str2;
        liveLogParamFromRoom.LJ = "click";
        VHPreviewContext vHPreviewContextEh2 = Eh();
        if (vHPreviewContextEh2 == null || (str3 = vHPreviewContextEh2.o) == null) {
            str3 = "";
        }
        liveLogParamFromRoom.LIZJ("request_id", str3);
        C922050Zzc unRecyclableData = getUnRecyclableData();
        String anchorId = null;
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c917800Zsl = c920700ZxR.LJJ) != null && c917800Zsl.LIZ() == 2) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "2";
        }
        liveLogParamFromRoom.LIZJ("aggr_room_type", str4);
        VHPreviewContext vHPreviewContextEh3 = Eh();
        long jLongValue2 = 0;
        if (vHPreviewContextEh3 != null && (l2 = vHPreviewContextEh3.b) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        liveLogParamFromRoom.LIZIZ(Long.valueOf(jLongValue), "background_room_id");
        VHPreviewContext vHPreviewContextEh4 = Eh();
        if (vHPreviewContextEh4 != null && (room3 = vHPreviewContextEh4.G) != null && (gameTagId = room3.getGameTagId()) != null) {
            jLongValue2 = gameTagId.longValue();
        }
        liveLogParamFromRoom.LIZIZ(Long.valueOf(jLongValue2), "background_game_tag_id");
        VHPreviewContext vHPreviewContextEh5 = Eh();
        if (vHPreviewContextEh5 != null && (room2 = vHPreviewContextEh5.G) != null) {
            anchorId = room2.getAnchorId();
        }
        liveLogParamFromRoom.LIZJ("background_anchor_id", anchorId);
        PreviewCardConditionRecord previewCardConditionRecordCi = Ci();
        if (previewCardConditionRecordCi == null || (str5 = previewCardConditionRecordCi.LIZ) == null) {
            str5 = "";
        }
        liveLogParamFromRoom.LIZJ("seed_anchor_id", str5);
        PreviewCardConditionRecord previewCardConditionRecordCi2 = Ci();
        if (previewCardConditionRecordCi2 != null && (l = previewCardConditionRecordCi2.LIZIZ) != null && (string = l.toString()) != null) {
            str6 = string;
        }
        liveLogParamFromRoom.LIZJ("seed_room_id", str6);
        return liveLogParamFromRoom;
    }

    public final void Ni(C917800Zsl c917800Zsl) {
        Long lValueOf;
        String strLJIIIZ;
        C920120ZwV c920120ZwV;
        boolean z;
        List<Room> listLIZIZ;
        String strLJIIIZ2;
        C917790Zsk c917790Zsk;
        long id;
        C917780Zsj c917780Zsj;
        C925450a56 c925450a56;
        Context context = this.context;
        if (context == null) {
            return;
        }
        if ((!this.o || !vi()) && Di()) {
            return;
        }
        Room room = this.p;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            lValueOf.longValue();
            HashMap<Long, C925450a56> map = C927030a7e.LIZIZ;
            if (map.containsKey(lValueOf) && (c925450a56 = map.get(lValueOf)) != null && c925450a56.LIZ()) {
                return;
            }
        }
        List<Room> listLIZIZ2 = c917800Zsl.LIZIZ();
        if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
            Disposable disposable = this.s;
            if (disposable != null) {
                disposable.dispose();
            }
            Ti(!Eh().ql1().getValue().booleanValue());
            this.G = true;
            ViewGroup viewGroup = this.q;
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                C925110a4Y c925110a4Y = this.r;
                if (c925110a4Y != null) {
                    strLJIIIZ = c925110a4Y.LJIIIZ();
                } else {
                    strLJIIIZ = null;
                }
                if (Intrinsics.areEqual(strLJIIIZ, "end_live") && Gi() && this.w) {
                    C925110a4Y c925110a4Y2 = this.r;
                    if (c925110a4Y2 != null) {
                        c925110a4Y2.LJIIL = C1621630sBy.LJJIII(R.string.__res_0x7f1152f4);
                    }
                    if (this.w && this.B.LIZIZ()) {
                        Ri();
                    }
                }
                C0W7S c0w7s = new C0W7S(context, this.r, new ALambdaS853S0100000_22(this, 721), new ALambdaS547S0200000_22(c917800Zsl, this, 179));
                VHPreviewContext vHPreviewContextEh = Eh();
                if (vHPreviewContextEh instanceof C920120ZwV) {
                    c920120ZwV = (C920120ZwV) vHPreviewContextEh;
                } else {
                    c920120ZwV = null;
                }
                PreviewCardConditionRecord previewCardConditionRecordCi = Ci();
                C925110a4Y c925110a4Y3 = c0w7s.a;
                if (c925110a4Y3 != null && c925110a4Y3.LJIIL() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                int i = 10;
                if (z) {
                    List<Room> listLIZIZ3 = c917800Zsl.LIZIZ();
                    if (listLIZIZ3 != null && listLIZIZ3.size() == 4) {
                        Context context2 = c0w7s.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        Pair pairLIZJ = C917770Zsi.LIZJ(context2);
                        List<Room> listLIZIZ4 = c917800Zsl.LIZIZ();
                        if (listLIZIZ4 != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ4, 10));
                            for (Room room2 : listLIZIZ4) {
                                if (room2 != null) {
                                    Context context3 = c0w7s.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    c917780Zsj = new C917780Zsj(context3, room2, c917800Zsl, previewCardConditionRecordCi, c920120ZwV, c0w7s.a.LJIIIZ(), c0w7s.b);
                                } else {
                                    c917780Zsj = null;
                                }
                                arrayList.add(c917780Zsj);
                                i = 10;
                            }
                            Iterator it = arrayList.iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                View view = (View) next;
                                if (i2 != 0) {
                                    GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                                    layoutParams.leftMargin = C915890Zpg.LIZIZ(i);
                                    layoutParams.width = -2;
                                    layoutParams.height = -2;
                                    if (view != null) {
                                        c0w7s.c.addView(view, layoutParams);
                                    }
                                } else {
                                    GridLayout.LayoutParams layoutParams2 = new GridLayout.LayoutParams();
                                    layoutParams2.width = ((Number) pairLIZJ.getFirst()).intValue();
                                    layoutParams2.height = ((Number) pairLIZJ.getSecond()).intValue();
                                    if (view != null) {
                                        c0w7s.c.addView(view, layoutParams2);
                                    }
                                }
                                i2 = i3;
                            }
                        }
                    }
                } else {
                    C925110a4Y c925110a4Y4 = c0w7s.a;
                    if (c925110a4Y4 != null && c925110a4Y4.LJIIL() == 2 && (listLIZIZ = c917800Zsl.LIZIZ()) != null && listLIZIZ.size() == 2) {
                        Context context4 = c0w7s.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C925110a4Y c925110a4Y5 = c0w7s.a;
                        if (c925110a4Y5 != null) {
                            strLJIIIZ2 = c925110a4Y5.LJIIIZ();
                        } else {
                            strLJIIIZ2 = null;
                        }
                        Pair pairLIZ = C917770Zsi.LIZ(context4, Intrinsics.areEqual(strLJIIIZ2, "game_live"));
                        List<Room> listLIZIZ5 = c917800Zsl.LIZIZ();
                        if (listLIZIZ5 != null) {
                            int i4 = 10;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ5, 10));
                            for (Room room3 : listLIZIZ5) {
                                if (room3 != null) {
                                    Context context5 = c0w7s.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                    c917790Zsk = new C917790Zsk(context5, room3, c917800Zsl, previewCardConditionRecordCi, c920120ZwV, c0w7s.a.LJIIIZ(), c0w7s.b);
                                } else {
                                    c917790Zsk = null;
                                }
                                arrayList2.add(c917790Zsk);
                                i4 = 10;
                            }
                            Iterator it2 = arrayList2.iterator();
                            int i5 = 0;
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                View view2 = (View) next2;
                                if (i5 != 0) {
                                    GridLayout.LayoutParams layoutParams3 = new GridLayout.LayoutParams();
                                    layoutParams3.leftMargin = C915890Zpg.LIZIZ(i4);
                                    layoutParams3.width = ((Number) pairLIZ.getFirst()).intValue();
                                    layoutParams3.height = ((Number) pairLIZ.getSecond()).intValue();
                                    if (view2 != null) {
                                        c0w7s.c.addView(view2, layoutParams3);
                                    }
                                } else {
                                    GridLayout.LayoutParams layoutParams4 = new GridLayout.LayoutParams();
                                    layoutParams4.width = ((Number) pairLIZ.getFirst()).intValue();
                                    layoutParams4.height = ((Number) pairLIZ.getSecond()).intValue();
                                    if (view2 != null) {
                                        c0w7s.c.addView(view2, layoutParams4);
                                    }
                                }
                                i5 = i6;
                            }
                        }
                    }
                }
                this.x = c0w7s.getScrollGuideTextView();
                viewGroup.addView(c0w7s);
                if (Hi()) {
                    Room room4 = this.p;
                    if (room4 != null) {
                        id = room4.getId();
                    } else {
                        id = 0;
                    }
                    PreviewCardConditionRecord.LJIIIIZZ = id;
                }
                Ui(true);
                return;
            }
            return;
        }
        Qi();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // X.InterfaceC925810a5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r2(com.bytedance.android.livesdkapi.depend.model.live.Room r5, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r6) {
        /*
            r4 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = X.C460350Hug.LIZ(r0)
            r3 = 0
            if (r0 != 0) goto L1b
            r1 = 1
            if (r5 == 0) goto L41
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData r0 = r5.exposeData
            if (r0 == 0) goto L41
            boolean r0 = r0.getShowPreviewCards()
            if (r0 != r1) goto L41
        L1a:
            r3 = 1
        L1b:
            java.lang.String r2 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canLoad = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", "
            r1.append(r0)
            if (r6 == 0) goto L3f
            java.lang.String r0 = r6.j
        L34:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r3
        L3f:
            r0 = 0
            goto L34
        L41:
            X.0UbR r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp.LIZ
            if (r6 == 0) goto L49
            java.lang.String r0 = r6.j
            if (r0 != 0) goto L4b
        L49:
            java.lang.String r0 = ""
        L4b:
            boolean r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp.LIZ(r0)
            if (r0 == 0) goto L1b
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.backCard.LivePreviewRoomBackCardWidget.r2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):boolean");
    }

    public static void Ii(LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget, int i, String str, int i2) {
        Room room = livePreviewRoomBackCardWidget.p;
        if (room != null) {
            LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
            liveLogParamFromRoom.LIZ = livePreviewRoomBackCardWidget.Eh().j;
            liveLogParamFromRoom.LIZIZ = "live_cell";
            liveLogParamFromRoom.LJ = "click";
            liveLogParamFromRoom.LIZ(Integer.valueOf(i), "status_code");
            liveLogParamFromRoom.LIZ(0, "cancel_type");
            liveLogParamFromRoom.LIZ(Integer.valueOf(i2), "success_time");
            liveLogParamFromRoom.LIZJ("error_description", str);
            liveLogParamFromRoom.LIZJ("has_ever_seen_stream", String.valueOf(livePreviewRoomBackCardWidget.F ? 1 : 0));
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_preview_finish_opt", liveLogParamFromRoom);
        }
    }
}
