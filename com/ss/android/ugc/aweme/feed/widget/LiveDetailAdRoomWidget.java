package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC921960ZzT;
import X.C04K2;
import X.C06OY;
import X.C0G0D;
import X.C193I;
import X.C19GM;
import X.C920120ZwV;
import X.C927090a7k;
import X.C928880aAd;
import X.InterfaceC1162204Zt;
import X.InterfaceC282640Avj;
import X.InterfaceC925600a5L;
import X.InterfaceC927250a80;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ad.settings.SearchAdParamsInterceptEnable;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.setting.LiveAdStopRoomSetting;
import com.ss.android.ugc.aweme.feed.viewholder.DetailFeedLiveViewHolder;
import com.ss.android.ugc.aweme.feed.widget.LiveDetailAdRoomWidget;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LiveDetailAdRoomWidget extends VHWidget {
    public InterfaceC282640Avj o;
    public Aweme p;
    public Room q;
    public boolean r;
    public C06OY s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10141t = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 684));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(839));
    public final C927090a7k v = new C04K2() { // from class: X.0a7k
        @Override // X.C04K2
        public final /* synthetic */ void LIZIZ(int i, String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LIZJ(int i, String str) {
        }

        @Override // X.C04K2
        public final void LIZLLL(boolean z) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJ(int i, String str) {
        }

        @Override // X.C04K2
        public final void LJFF() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJI() {
        }

        @Override // X.C04K2
        public final void LJII() {
        }

        @Override // X.C04K2
        public final void LJIIIZ(View view, View view2) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIJ(String str, String str2) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIJJI() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILIIL() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILJJIL(long j, EndReason endReason) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILL(long j) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILLIIL(Boolean bool) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIZILJ(String str) {
        }

        @Override // X.C04K2
        public final void LJIJ(Room room) {
        }

        @Override // X.C04K2
        public final void LJIJI(Room room) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIJJ(long j, EndReason endReason) {
        }

        @Override // X.C04K2
        public final void onConfigurationChanged(Configuration configuration) {
        }

        @Override // X.C04K2
        public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
            C282610Avg.LIZ(this, liveRoomHostEvent);
        }

        @Override // X.C04K2
        public final void LJIIIIZZ() {
            String aid;
            String aid2;
            Aweme aweme;
            String aid3;
            IPendantFactory iPendantFactoryLJII;
            IVideoPendant iVideoPendantLIZIZ;
            if (AppContextManager.INSTANCE.isDouyinLite() && (aweme = this.LIZ.p) != null && (aid3 = aweme.getAid()) != null && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                iVideoPendantLIZIZ.onStartPlayLive(aid3);
            }
            EventBusWrapper.post(new C927100a7l(true));
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            Aweme aweme2 = this.LIZ.p;
            String str = "";
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            c2401111IsM.LJJJJ(aid);
            C928050a9I c928050a9I = new C928050a9I();
            Aweme aweme3 = this.LIZ.p;
            if (aweme3 != null && (aid2 = aweme3.getAid()) != null) {
                str = aid2;
            }
            c928050a9I.LIZJ = str;
            EventBusWrapper.post(c928050a9I);
        }

        @Override // X.C04K2
        public final void LIZ(long j) {
            LiveDetailAdRoomWidget liveDetailAdRoomWidget = this.LIZ;
            Room room = liveDetailAdRoomWidget.q;
            if (room != null && room.getId() == j) {
                EventBusWrapper.post(new DeleteAwemeEvent(liveDetailAdRoomWidget.p, liveDetailAdRoomWidget.Eh().j, "DetailFeedLiveViewHolder"));
            }
        }

        @Override // X.C04K2
        public final void LJIIL(boolean z, View view, View view2, View view3) {
            Activity activity;
            Window window;
            C920120ZwV c920120ZwV;
            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
            VHPreviewContext vHPreviewContextEh = this.LIZ.Eh();
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC2238708j8 = c920120ZwV.L1) != null) {
                interfaceC2238708j8.onInternalEvent(new C21629419e5(50, Boolean.valueOf(!z)));
            }
            Context context = this.LIZ.context;
            if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
                return;
            }
            if (z) {
                C928110a9O c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII();
                if (c928110a9OLLLLII != null && c928110a9OLLLLII.LIZ(activity)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveDetailRoomWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o6f;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x070c A[Catch: all -> 0x078e, TryCatch #5 {all -> 0x078e, blocks: (B:392:0x0706, B:394:0x070c, B:395:0x0710, B:397:0x0716, B:399:0x071e, B:400:0x0722, B:402:0x072f, B:404:0x0737, B:405:0x073b), top: B:526:0x0706 }] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0716 A[Catch: all -> 0x078e, TryCatch #5 {all -> 0x078e, blocks: (B:392:0x0706, B:394:0x070c, B:395:0x0710, B:397:0x0716, B:399:0x071e, B:400:0x0722, B:402:0x072f, B:404:0x0737, B:405:0x073b), top: B:526:0x0706 }] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0945  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x094b  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle Ai(android.os.Bundle r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LiveDetailAdRoomWidget.Ai(android.os.Bundle):android.os.Bundle");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() throws JSONException {
        super.gi();
        Ci(null);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        Di();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        Di();
    }

    public final FeedParam xi() {
        return (FeedParam) this.f10141t.getValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        Di();
        this.p = null;
        this.q = null;
        this.o = null;
        FeedParam feedParamXi = xi();
        if (feedParamXi != null) {
            feedParamXi.setPoiLiveParam(null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        Activity activity;
        super.Zh();
        Context context = this.context;
        if (!(context instanceof FragmentActivity) || (activity = (Activity) context) == null || !activity.isFinishing()) {
            Lazy lazy = LiveAdStopRoomSetting.LIZ;
            if (!((Boolean) LiveAdStopRoomSetting.LIZ.getValue()).booleanValue()) {
                return;
            }
        }
        Di();
    }

    public final String wi() {
        String str = Eh().k;
        FeedParam feedParamXi = xi();
        boolean z = false;
        if (feedParamXi != null && feedParamXi.isHotSpot()) {
            z = true;
        }
        if (z) {
            str = "draw";
        }
        if (!TextUtils.equals(str, "click")) {
            return "draw";
        }
        return str;
    }

    public final void Di() {
        FragmentActivity fragmentActivity;
        Fragment fragmentSelf;
        InterfaceC282640Avj realAction;
        InterfaceC282640Avj interfaceC282640Avj = this.o;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
            realAction.stopRoom("finalCleanUp");
        }
        InterfaceC282640Avj interfaceC282640Avj2 = this.o;
        if (interfaceC282640Avj2 != null && this.r) {
            this.r = false;
            Context context = this.context;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                InterfaceC282640Avj realAction2 = interfaceC282640Avj2.getRealAction();
                if (realAction2 != null) {
                    fragmentSelf = realAction2.self();
                } else {
                    fragmentSelf = null;
                }
                Intrinsics.checkNotNull(fragmentSelf);
                fragmentTransactionBeginTransaction.remove(fragmentSelf);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        this.o = null;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.Wh();
        C06OY c06oy = (C06OY) Nh(C06OY.class);
        this.s = c06oy;
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 379), 149))) != null) {
            autoDispose(disposableSubscribe);
        }
        EnterRoomManager enterRoomManager = Eh().q;
        final Bundle bundle = new Bundle();
        AbstractC921960ZzT abstractC921960ZzT = new AbstractC921960ZzT(bundle) { // from class: X.0ZzU
            @Override // X.AbstractC921960ZzT
            public final void LIZ() throws JSONException {
                this.LIZIZ.Ci(this.LIZ);
            }
        };
        enterRoomManager.getClass();
        enterRoomManager.LIZIZ = abstractC921960ZzT;
    }

    public final String yi() {
        Long lValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdEventData adEventData;
        String str = Eh().j;
        Aweme aweme = this.p;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adEventData = awemeRawAdLIZIZ2.getAdEventData()) != null) {
            lValueOf = Long.valueOf(adEventData.getDocId());
        } else {
            lValueOf = null;
        }
        if (C0G0D.LJII(lValueOf) > 0) {
            SearchAdParamsInterceptEnable.LIZ.getClass();
            if (SearchAdParamsInterceptEnable.LIZ() && C193I.LJIIJJI(str)) {
                return Eh().j;
            }
        }
        Aweme aweme2 = this.p;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getAdStyleType() == 8) {
            return "ad_feedslive_search";
        }
        return "ad_link_search";
    }

    public final boolean zi() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Aweme aweme = this.p;
        if (aweme != null && aweme.isAd()) {
            Aweme aweme2 = this.p;
            if (aweme2 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ4.getAdStyleType() == 8) {
                return true;
            }
            Aweme aweme3 = this.p;
            if (aweme3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ3.getAdStyleType() == 10) {
                return true;
            }
            Aweme aweme4 = this.p;
            if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && awemeRawAdLIZIZ2.getAdStyleType() == 21) {
                return true;
            }
            Aweme aweme5 = this.p;
            if (aweme5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && awemeRawAdLIZIZ.getAdStyleType() == 26) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.p = aweme;
        this.q = room;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map vi(java.util.Map r5) {
        /*
            if (r5 == 0) goto Ld
            boolean r1 = r5.isEmpty()
            r0 = 1
            if (r1 != r0) goto L11
        L9:
            r4 = 0
            if (r0 == 0) goto Lf
            return r4
        Ld:
            r0 = 0
            goto L9
        Lf:
            if (r5 == 0) goto L42
        L11:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r1 = r2.getKey()
            java.lang.String r0 = "search_id"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto L1e
        L42:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LiveDetailAdRoomWidget.vi(java.util.Map):java.util.Map");
    }

    public final void ui(Bundle bundle) {
        Activity activity;
        String stringExtra;
        Intent intent;
        Intent intent2;
        Context context = this.context;
        if (context != null) {
            DetailFeedManager.LIZ.getClass();
            if (DetailFeedManager.LIZIZ(context)) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (activity == null || (intent2 = activity.getIntent()) == null || (stringExtra = intent2.getStringExtra("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE")) == null) {
                    stringExtra = "type_no_feed";
                }
                long longExtra = 0;
                if (activity != null && (intent = activity.getIntent()) != null) {
                    longExtra = intent.getLongExtra("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", 0L);
                }
                bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", jCurrentTimeMillis);
                bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", stringExtra);
                bundle.putLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", longExtra);
            }
        }
    }

    public final void Ci(Bundle bundle) throws JSONException {
        Room room;
        C06OY c06oy;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        boolean zBooleanValue;
        AtomicInteger atomicInteger;
        int i;
        int i2;
        InterfaceC282640Avj interfaceC282640AvjCreateLiveRoomFragment;
        InterfaceC282640Avj realAction;
        FragmentActivity fragmentActivity;
        Fragment fragmentSelf;
        Bundle arguments;
        String liveActionExtra;
        long id;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        User author;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        InterfaceC282640Avj realAction2;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && (room = this.q) != null && (c06oy = this.s) != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue() && !this.r) {
            InterfaceC282640Avj interfaceC282640Avj = this.o;
            if (interfaceC282640Avj != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null) {
                realAction2.stopRoom("finalCleanUp");
            }
            Fragment fragmentSelf2 = null;
            if (zi()) {
                C19GM c19gm = C928880aAd.LIZ;
                if (c19gm.LIZIZ() != null) {
                    Aweme aweme3 = this.p;
                    if (aweme3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                        liveActionExtra = awemeRawAdLIZIZ3.getLiveActionExtra();
                    } else {
                        liveActionExtra = null;
                    }
                    Aweme aweme4 = this.p;
                    if (aweme4 != null && aweme4.getAuthor() != null && (aweme = this.p) != null && (author = aweme.getAuthor()) != null && author.isLive() && !TextUtils.isEmpty(liveActionExtra) && (aweme2 = this.p) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                        awemeRawAdLIZIZ2.setActionExtra(liveActionExtra);
                    }
                    InterfaceC927250a80 interfaceC927250a80LIZIZ = c19gm.LIZIZ();
                    if (interfaceC927250a80LIZIZ != null) {
                        Room room2 = this.q;
                        if (room2 != null) {
                            id = room2.getId();
                        } else {
                            id = 0;
                        }
                        Aweme aweme5 = this.p;
                        if (aweme5 != null) {
                            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5);
                        } else {
                            awemeRawAdLIZIZ = null;
                        }
                        interfaceC927250a80LIZIZ.putFeedRawAdStr(id, GsonUtil.toJson(awemeRawAdLIZIZ));
                    }
                }
            }
            Lazy lazy = ServiceCache.LIZ;
            InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
            if (interfaceC925600a5L != null) {
                zBooleanValue = ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_search_slide_stutter_opt", Boolean.FALSE)).booleanValue();
            } else {
                zBooleanValue = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveDetailRoomWidget View_generateViewId: ");
            sb.append(zBooleanValue);
            ALog.d("live_search_slide_stutter_opt", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                viewGroup.setId(View.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(viewGroup, "com.ss.android.ugc.aweme.feed.widget.LiveDetailAdRoomWidget.startRoom()");
            } else {
                DetailFeedLiveViewHolder.Companion.getClass();
                do {
                    atomicInteger = DetailFeedLiveViewHolder.sNextGeneratedId;
                    i = atomicInteger.get();
                    i2 = i + 1;
                    if (i2 > 16777215) {
                        i2 = 1;
                    }
                } while (!atomicInteger.compareAndSet(i, i2));
                viewGroup.setId(i);
                SceneContextHookUtil.setViewInvokePoint(viewGroup, "com.ss.android.ugc.aweme.feed.widget.LiveDetailAdRoomWidget.startRoom()");
            }
            DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
            int id2 = viewGroup.getId();
            detailFeedManager.getClass();
            DetailFeedManager.LIZ().setGeneratedId(id2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("generateViewId ");
            sb2.append(viewGroup.getId());
            ALog.d("live_fragment_id", StringBuilderCache.release(sb2));
            Bundle bundleAi = Ai(bundle);
            if (bundleAi != null) {
                if (bundle != null) {
                    bundleAi.putAll(bundle);
                }
            } else {
                bundleAi = null;
            }
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
            if (liveService != null) {
                interfaceC282640AvjCreateLiveRoomFragment = liveService.createLiveRoomFragment(room.getId(), bundleAi);
            } else {
                interfaceC282640AvjCreateLiveRoomFragment = null;
            }
            this.o = interfaceC282640AvjCreateLiveRoomFragment;
            if (interfaceC282640AvjCreateLiveRoomFragment != null) {
                InterfaceC282640Avj realAction3 = interfaceC282640AvjCreateLiveRoomFragment.getRealAction();
                if (realAction3 != null) {
                    realAction3.setNestedOutside(((Boolean) this.u.getValue()).booleanValue());
                }
                InterfaceC282640Avj realAction4 = interfaceC282640AvjCreateLiveRoomFragment.getRealAction();
                if (realAction4 != null && (fragmentSelf = realAction4.self()) != null && (arguments = fragmentSelf.getArguments()) != null) {
                    arguments.putString("live.intent.extra.ENTER_TYPE", wi());
                }
                InterfaceC282640Avj realAction5 = interfaceC282640AvjCreateLiveRoomFragment.getRealAction();
                if (realAction5 != null) {
                    realAction5.nc(this.v);
                }
                Context context = this.context;
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (!this.r)) {
                    FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                    int id3 = viewGroup.getId();
                    InterfaceC282640Avj realAction6 = interfaceC282640AvjCreateLiveRoomFragment.getRealAction();
                    if (realAction6 != null) {
                        fragmentSelf2 = realAction6.self();
                    }
                    Intrinsics.checkNotNull(fragmentSelf2);
                    fragmentTransactionBeginTransaction.replace(id3, fragmentSelf2, InterfaceC282640Avj.class.getSimpleName());
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    this.r = true;
                }
                InterfaceC282640Avj interfaceC282640Avj2 = this.o;
                if (interfaceC282640Avj2 != null && (realAction = interfaceC282640Avj2.getRealAction()) != null) {
                    realAction.e7(wi());
                }
                ViewGroup viewGroup2 = this.containerView;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
            }
        }
    }
}
