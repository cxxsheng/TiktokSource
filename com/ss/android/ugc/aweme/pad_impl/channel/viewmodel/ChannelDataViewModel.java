package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import X.C0LR4;
import X.C10BH;
import X.C10BI;
import X.C10BJ;
import X.C10DP;
import X.C192418109l;
import X.C19243510Ac;
import X.C19244910Aq;
import X.C19250010Cp;
import X.C1972707hK;
import X.C546770LPs;
import X.C882420Ycn;
import X.InterfaceC192417109k;
import android.app.Application;
import android.os.SystemClock;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.channel.child.data.api.PadChildrenApi;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.api.PadCardChannelApi;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes33.dex */
public class ChannelDataViewModel extends AndroidViewModel {
    public static final /* synthetic */ int r = 0;
    public final String a;
    public final boolean b;
    public final String c;
    public final MutableStateFlow<C0LR4> d;
    public final MutableLiveData<C10BH> e;
    public final MutableLiveData<String> f;
    public final PadCardChannelApi g;
    public final Keva h;
    public final HashMap<String, Integer> i;
    public final C19250010Cp j;
    public boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C10BI f11503m;
    public String n;
    public BreakPointUpdate o;
    public volatile boolean p;
    public final PadChildrenApi q;

    public /* synthetic */ ChannelDataViewModel() {
        throw null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        String str = this.n;
        if (str != null) {
            C546770LPs.LIZIZ.remove(str);
        }
    }

    public final void el1(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.n = scene;
        C546770LPs.LIZIZ.put(scene, new ALambdaS844S0100000_13(this, 647));
    }

    public final void Zk1(BasePadGridTabFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        if (!(fragment instanceof LifecycleOwner)) {
            fragment = null;
        }
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
        breakPointConfig.setOrientation(3);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$initWindowConfigChangeListener$1
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.a), null, null, new ChannelDataViewModel$initWindowConfigChangeListener$1$onChange$1(this.a, windowSizeWithPageSize, null), 3, null);
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
    }

    public final void Yk1(LifecycleCoroutineScope lifecycleScope, Function1<? super BreakPointUpdate, Unit> onWindowConfigChangeAction) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(onWindowConfigChangeAction, "onWindowConfigChangeAction");
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(this.d, new ChannelDataViewModel$addWindowConfigChangeListener$1(this, onWindowConfigChangeAction, null)), lifecycleScope);
    }

    public void bl1(String str, Function2<? super Boolean, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.k) {
            callback.invoke(Boolean.TRUE, Boolean.FALSE);
        } else if (this.p || this.l) {
            Boolean bool = Boolean.TRUE;
            callback.invoke(bool, bool);
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ChannelDataViewModel$loadMore$1(this, str, callback, null), 2, null);
        }
    }

    public static void al1(ChannelDataViewModel channelDataViewModel, String str, int i) {
        boolean z;
        String str2;
        String str3 = str;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            str3 = null;
        }
        if (!channelDataViewModel.p) {
            if (z) {
                str2 = "refresh";
            } else {
                str2 = "open";
            }
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(channelDataViewModel), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ChannelDataViewModel$loadData$1(channelDataViewModel, z, str2, SystemClock.elapsedRealtime(), str3, null), 2, null);
        }
    }

    public static void fl1(String str, C19244910Aq c19244910Aq, C10BJ c10bj) {
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(C19243510Ac.LIZ(c19244910Aq.LJIIIIZZ()));
        c882420Ycn.LJII(c10bj.LIZJ(), StringBuilderCache.release(sb));
    }

    public final void dl1(int i, String pageKey, String id) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.p) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ChannelDataViewModel$reportPadItemClick$1(this, i, pageKey, id, null), 3, null);
    }

    public final void cl1(int i, String sectionId, int i2, Function1 callback) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.p) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ChannelDataViewModel$refreshSection$1(this, sectionId, i2, i, callback, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.10BI] */
    public ChannelDataViewModel(String pageKey, String str, Application application, boolean z) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.a = pageKey;
        this.b = z;
        this.c = str;
        InterfaceC192417109k.LIZ.getClass();
        BreakPointClass breakPointClass = C192418109l.LIZIZ;
        this.d = StateFlowKt.MutableStateFlow(new C0LR4(new BreakPointUpdate(1, breakPointClass, breakPointClass, new AvailableWindowSize(0.0f, 0.0f)), 0));
        new MutableLiveData();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        Lazy lazy = DataTypeMapToCardData.LIZ;
        this.g = (PadCardChannelApi) DataTypeMapToCardData.LIZ(PadCardChannelApi.class);
        Keva repo = Keva.getRepo("channel_data_cache_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.h = repo;
        this.i = new HashMap<>();
        this.j = C10DP.LIZ(pageKey);
        this.k = true;
        this.f11503m = new Runnable() { // from class: X.10BI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l = false;
            }
        };
        al1(this, null, 2);
        this.q = (PadChildrenApi) DataTypeMapToCardData.LIZ(PadChildrenApi.class);
    }
}
