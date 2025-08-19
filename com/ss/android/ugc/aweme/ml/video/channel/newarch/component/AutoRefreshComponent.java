package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C14OK;
import X.C18NZ;
import X.C1B5L;
import X.C1B60;
import X.C1B61;
import X.C1B62;
import X.C1B63;
import X.C1B8J;
import X.C21331418Td;
import X.C2203401B5j;
import X.C2203551B5y;
import X.InterfaceC1231840i3H;
import Y.AConsumerS128S0100000_41;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.JXAutoRefreshOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.AutoRefreshSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshRecallExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.IResumeForceInsertInterceptSource;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.IResumeForceInsertInterceptor;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class AutoRefreshComponent extends C1B8J implements InterfaceC1231840i3H, IResumeForceInsertInterceptor {
    public static volatile AutoRefreshComponent l;
    public long b;
    public boolean d;
    public boolean f;
    public final Lazy g;
    public Disposable h;
    public final C1B61 i;
    public final Lazy j;
    public final Lazy k;
    public boolean c = true;
    public PullType e = PullType.LOGIN_CHANGE;

    public static AutoRefreshComponent LJJIIZI() {
        if (l == null) {
            synchronized (AutoRefreshComponent.class) {
                if (l == null) {
                    l = new AutoRefreshComponent();
                }
            }
        }
        return l;
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AutoRefreshReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AutoRefreshReason[] $VALUES;
        public static final AutoRefreshReason Default;
        public static final AutoRefreshReason Expire_Background;
        public static final AutoRefreshReason Expire_TabSwitch;

        public static EnumEntries<AutoRefreshReason> getEntries() {
            return $ENTRIES;
        }

        public static AutoRefreshReason[] values() {
            return (AutoRefreshReason[]) $VALUES.clone();
        }

        static {
            AutoRefreshReason autoRefreshReason = new AutoRefreshReason("Expire_Background", 0);
            Expire_Background = autoRefreshReason;
            AutoRefreshReason autoRefreshReason2 = new AutoRefreshReason("Expire_TabSwitch", 1);
            Expire_TabSwitch = autoRefreshReason2;
            AutoRefreshReason autoRefreshReason3 = new AutoRefreshReason("Default", 2);
            Default = autoRefreshReason3;
            AutoRefreshReason[] autoRefreshReasonArr = {autoRefreshReason, autoRefreshReason2, autoRefreshReason3};
            $VALUES = autoRefreshReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(autoRefreshReasonArr);
        }

        public static AutoRefreshReason valueOf(String str) {
            return (AutoRefreshReason) Enum.valueOf(AutoRefreshReason.class, str);
        }

        public AutoRefreshReason(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.data.IResumeForceInsertInterceptor
    public final Pair<Boolean, IResumeForceInsertInterceptSource> LJI() {
        return TuplesKt.to(LJJIJIIJI().getFirst(), IResumeForceInsertInterceptSource.AUTO_REFRESH);
    }

    public final C1B60 LJJIJ() {
        return (C1B60) this.g.getValue();
    }

    @Override // X.C1B8J
    public final void LJJII() {
        if (MLChannelCacheCategoryOpt.LIZ().LJJI()) {
            PageMonitor.LJFF(2);
            C21331418Td.LIZIZ("调用 stop2");
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1B61] */
    public AutoRefreshComponent() {
        AutoRefreshSetting.LIZ.getValue();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(463));
        this.i = new C18NZ() { // from class: X.1B61
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                AutoRefreshComponent autoRefreshComponent = this.a;
                if (autoRefreshComponent.c != z) {
                    autoRefreshComponent.d = true;
                    autoRefreshComponent.e = PullType.PERSONAL_RECOMMEND_CHANGE;
                }
                autoRefreshComponent.c = z;
            }
        };
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 910));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(464));
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.i);
        AccountService.LIZLLL().removeLoginOrLogoutListener((C2203551B5y) this.j.getValue());
        ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener((C1B62) this.k.getValue());
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        this.c = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.i);
        AccountService.LIZLLL().addLoginOrLogoutListener((C2203551B5y) this.j.getValue());
        this.h = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS930S0100000_46(this, 618), 44));
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), (C1B62) this.k.getValue(), false, 2, null);
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B5L.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 619));
    }

    public final Pair<Boolean, PullType> LJJIJIIJI() {
        String deviceId;
        PreloadRepository.LIZ.getClass();
        if (PreloadRepository.LJ && ((deviceId = DeviceRegisterManager.getDeviceId()) == null || deviceId.length() == 0)) {
            return new Pair<>(Boolean.FALSE, null);
        }
        if (this.d) {
            return new Pair<>(Boolean.TRUE, this.e);
        }
        if (JXAutoRefreshOpt.LIZ()) {
            if (LJJIJ().LIZJ) {
                return new Pair<>(Boolean.TRUE, PullType.EXPIRED);
            }
        } else if (this.b != 0 && C14OK.LIZ(System.currentTimeMillis() - this.b)) {
            return new Pair<>(Boolean.TRUE, PullType.EXPIRED);
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    public final void LJJIIJZLJL(final HashMap<String, Object> map) {
        RecyclerView recyclerView;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1B42
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView2;
                    RecyclerView.LayoutManager layoutManager;
                    this.a.LJIILIIL().vl0().TC(-1);
                    this.a.LJIILIIL().vl0().qU(map);
                    C1B63 c1b632 = this.a.LJIILIIL().getViewContext().LIZ;
                    if (c1b632 != null && (recyclerView2 = c1b632.getRecyclerView()) != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
                        layoutManager.scrollToPosition(0);
                    }
                    this.a.LJIILIIL().M70(new C1B8M(true, "out_of_time", 12), IDispatcher.EventType.NONE);
                    C03UR c03urLIZ = RefreshRecallExp.LIZ();
                    if (c03urLIZ != null && c03urLIZ.LIZLLL()) {
                        HashMap<String, Object> map2 = map;
                        Object obj = null;
                        if (map2 != null) {
                            obj = map2.get("req_from");
                        }
                        if ((obj instanceof String) && obj != null) {
                            AutoRefreshComponent autoRefreshComponent = this.a;
                            PullType.Companion.getClass();
                            for (PullType pullType : PullType.values()) {
                                if (Intrinsics.areEqual(pullType.getValue(), obj)) {
                                    autoRefreshComponent.LJIILIIL().M70(new C2203041B3z(pullType), IDispatcher.EventType.NONE);
                                    return;
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        if (JXAutoRefreshOpt.LIZ()) {
            if (CollectionsKt___CollectionsKt.contains((List) JXAutoRefreshOpt.LIZJ.getValue(), num)) {
                C1B60 c1b60LJJIJ = LJJIJ();
                AutoRefreshReason reason = AutoRefreshReason.Expire_TabSwitch;
                c1b60LJJIJ.getClass();
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (c1b60LJJIJ.LIZIZ == AutoRefreshReason.Default) {
                    c1b60LJJIJ.LIZIZ = reason;
                    c1b60LJJIJ.LIZ = System.currentTimeMillis();
                    c1b60LJJIJ.LIZJ = false;
                }
            }
        } else {
            this.b = System.currentTimeMillis();
        }
        if (!MLChannelCacheCategoryOpt.LIZ().LJJI()) {
            PageMonitor.LJFF(2);
            C21331418Td.LIZIZ("调用 pause");
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        HashMap<String, Object> mapHashMapOf;
        if (JXAutoRefreshOpt.LIZ()) {
            if (CollectionsKt___CollectionsKt.contains((List) JXAutoRefreshOpt.LIZJ.getValue(), num)) {
                LJJIJ().LIZ(AutoRefreshReason.Expire_TabSwitch);
            }
            if (!LJJIJ().LIZJ && !this.d) {
                return;
            }
        } else if (num != null && num.intValue() == 1 && !this.f && !this.d) {
            return;
        }
        Pair<Boolean, PullType> pairLJJIJIIJI = LJJIJIIJI();
        if (pairLJJIJIIJI.getFirst().booleanValue()) {
            C2203401B5j.LJIIL(2, "auto", new ALambdaS910S0100000_26(pairLJJIJIIJI, (Pair<Boolean, ? extends PullType>) 223), false);
            PullType second = pairLJJIJIIJI.getSecond();
            if (second != null) {
                mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("req_from", second.getValue()));
            } else {
                mapHashMapOf = null;
            }
            LJJIIJZLJL(mapHashMapOf);
            this.d = false;
            this.f = false;
            if (JXAutoRefreshOpt.LIZ()) {
                LJJIJ().LIZJ = false;
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.f = 300;
        }
    }
}
