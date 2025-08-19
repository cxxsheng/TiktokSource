package com.ss.android.ugc.aweme.sidebar.component.recentgame;

import X.C0XF5;
import X.C849520XEd;
import X.C852210XOm;
import Y.AConsumerS107S0100000_20;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.AppUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameEntranceComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RecommendGameEntranceComponent extends BaseSideBarEntranceComponent {
    public static RecommendGameEntranceComponent o;
    public final C849520XEd f;
    public final Lazy g;
    public Disposable h;
    public boolean i;
    public boolean j;
    public boolean k;
    public C852210XOm l;

    /* renamed from: m, reason: collision with root package name */
    public IHomePageBubbleListener f12683m;
    public final TransmitHandler n;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIIIZZ() {
        this.j = false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIJ() {
        this.j = true;
        if (this.k && this.l != null && !this.i) {
            this.n.postDelayed(new Runnable() { // from class: X.0XQh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecommendGameEntranceComponent recommendGameEntranceComponent = this.a;
                    C852210XOm c852210XOm = recommendGameEntranceComponent.l;
                    if (c852210XOm != null) {
                        recommendGameEntranceComponent.LJIJJ(c852210XOm);
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILL() {
        Disposable disposable;
        EventBusWrapper.unregister(this);
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        o = null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        if (AppUtils.isDebug(this.a.LIZ.getActivity())) {
            return true;
        }
        if (Intrinsics.areEqual(Boolean.TRUE, this.f.LIZLLL.get("is_show_entrance_bubble")) && !((Keva) this.g.getValue()).getBoolean("hash_show_recommend_game_bubble", false)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        o = this;
        EventBusWrapper.register(this);
        this.h = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 325), 72));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendGameEntranceComponent(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = context;
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(618));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecommendGameEntranceComponent_<init>_handler");
        this.n = transmitHandler;
    }

    public final void LJIJJ(final C852210XOm c852210XOm) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBubble launchFrom = ");
        sb.append(c852210XOm.LIZIZ);
        ALog.d("MiniGameSideEntrance", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(Boolean.TRUE, this.f.LIZLLL.get("is_show_entrance_bubble"))) {
            ALog.d("MiniGameSideEntrance", "showBubble isCanShowBubble false");
            return;
        }
        if (((Keva) this.g.getValue()).getBoolean("hash_show_recommend_game_bubble", false)) {
            ALog.d("MiniGameSideEntrance", "showBubble 已经显示过了, 不处理 直接回调显示成功");
            IHomePageBubbleListener iHomePageBubbleListener = this.f12683m;
            if (iHomePageBubbleListener != null) {
                iHomePageBubbleListener.onResult(0);
                return;
            }
            return;
        }
        String str = c852210XOm.LIZIZ;
        Map<String, Object> map = this.f.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_game_tips_string");
        Object obj = map.get(StringBuilderCache.release(sb2));
        if (obj instanceof String) {
            string = (String) obj;
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = this.a.LIZ.getString(R.string.__res_0x7f1173cf);
        }
        if (!this.i && this.j) {
            C0XF5 c0xf5LJ = LJ();
            if (c0xf5LJ != null) {
                String str2 = this.a.LIZIZ;
                Intrinsics.checkNotNull(string);
                c0xf5LJ.showBubble(str2, string, new IHomePageBubbleListener() { // from class: X.0XQg
                    @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                    public final void onClick() {
                    }

                    @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                    public final void onDismiss() {
                    }

                    @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                    public final void onResult(int i) {
                        ALog.d("MiniGameSideEntrance", "showBubble result = " + i);
                        if (i == 0) {
                            ((Keva) this.LIZ.g.getValue()).storeBoolean("hash_show_recommend_game_bubble", true);
                            RecommendGameEntranceComponent recommendGameEntranceComponent = this.LIZ;
                            recommendGameEntranceComponent.k = false;
                            recommendGameEntranceComponent.l = null;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("type", "game");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameEntranceComponent", "com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameEntranceComponent$showBubble$1", "onResult", "(I)V", "0");
                        } else {
                            RecommendGameEntranceComponent recommendGameEntranceComponent2 = this.LIZ;
                            recommendGameEntranceComponent2.k = true;
                            recommendGameEntranceComponent2.l = c852210XOm;
                        }
                        IHomePageBubbleListener iHomePageBubbleListener2 = this.LIZ.f12683m;
                        if (iHomePageBubbleListener2 != null) {
                            iHomePageBubbleListener2.onResult(i);
                        }
                    }
                }, null);
                return;
            }
            return;
        }
        this.k = true;
        this.l = c852210XOm;
        IHomePageBubbleListener iHomePageBubbleListener2 = this.f12683m;
        if (iHomePageBubbleListener2 != null) {
            iHomePageBubbleListener2.onResult(1);
        }
    }
}
