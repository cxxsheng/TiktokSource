package com.ss.android.ugc.aweme.lvtheater.banner;

import X.C09J1;
import X.C509970JsW;
import X.InterfaceC525460KcP;
import X.InterfaceC941450aUu;
import X.InterfaceC941460aUv;
import Y.ACListenerS23S0300000_22;
import Y.ACListenerS25S0200000_12;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes16.dex */
public abstract class AbsLVTLiveBannerViewHolder extends BannerViewHolder implements ByteXGenericLifecycleObserver {
    public final View h;
    public final Fragment i;
    public final InterfaceC525460KcP j;
    public final InterfaceC941450aUu k;
    public final InterfaceC941460aUv l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f11166m;
    public final HashMap<String, String> n;
    public Job o;
    public C09J1 p;
    public final AtomicBoolean q;
    public final Function1<Boolean, Unit> r;
    public final Function1<PageState, Unit> s;

    public abstract void LIZLLL();

    public abstract void j2(UrlModel urlModel);

    public abstract DuxImageView l2();

    public abstract void m2();

    public abstract void o2(boolean z);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public abstract void release();

    public abstract void stopPlay();

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        q2();
        release();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        super.onSelect();
        r2();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onDetach() {
        super.onDetach();
        q2();
        release();
        p2();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onUnSelect() {
        super.onUnSelect();
        q2();
        release();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onViewRecycled() {
        super.onViewRecycled();
        q2();
        release();
        p2();
    }

    public final void q2() {
        this.q.set(false);
        stopPlay();
    }

    public final void p2() {
        Lifecycle lifecycle;
        MutableLiveData<PageState> mutableLiveDataLJIILIIL;
        Job job = this.o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        InterfaceC941450aUu interfaceC941450aUu = this.k;
        if (interfaceC941450aUu != null) {
            interfaceC941450aUu.dn(this.r);
        }
        InterfaceC941460aUv interfaceC941460aUv = this.l;
        if (interfaceC941460aUv != null && (mutableLiveDataLJIILIIL = interfaceC941460aUv.LJIILIIL()) != null) {
            mutableLiveDataLJIILIIL.removeObserver(new C509970JsW(this.s));
        }
        Fragment fragment = this.i;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    public final void r2() {
        InterfaceC941450aUu interfaceC941450aUu = this.k;
        if (interfaceC941450aUu != null && interfaceC941450aUu.dI() && isSelected() && !this.q.get()) {
            this.q.set(true);
            this.o = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AbsLVTLiveBannerViewHolder$tryPlay$1(this, null), 3, null);
            LIZLLL();
        }
    }

    public final void k2(boolean z) {
        o2(z);
        if (z) {
            DuxImageView duxImageViewL2 = l2();
            if (duxImageViewL2 != null) {
                duxImageViewL2.setImageResource(R.drawable.__res_0x7f082edb);
            }
        } else {
            DuxImageView duxImageViewL22 = l2();
            if (duxImageViewL22 != null) {
                duxImageViewL22.setImageResource(R.drawable.__res_0x7f082ee5);
            }
        }
        DuxImageView duxImageViewL23 = l2();
        if (duxImageViewL23 != null) {
            duxImageViewL23.setImageTintList(ContextCompat.getColorStateList(this.itemView.getContext(), R.color.ConstTextInverse));
        }
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public void onBind(BannerData data) {
        UrlModel cover;
        EntItemBaseInfo baseInfo;
        Lifecycle lifecycle;
        MutableLiveData<PageState> mutableLiveDataLJIILIIL;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof C09J1)) {
            return;
        }
        this.q.set(false);
        p2();
        C09J1 c09j1 = (C09J1) data;
        this.p = c09j1;
        InterfaceC941450aUu interfaceC941450aUu = this.k;
        if (interfaceC941450aUu != null) {
            LifecycleOwner viewLifecycleOwner = this.i.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            interfaceC941450aUu.Ys0(viewLifecycleOwner, this.r);
        }
        InterfaceC941460aUv interfaceC941460aUv = this.l;
        if (interfaceC941460aUv != null && (mutableLiveDataLJIILIIL = interfaceC941460aUv.LJIILIIL()) != null) {
            mutableLiveDataLJIILIIL.observe(this.i.getViewLifecycleOwner(), new C509970JsW(this.s));
        }
        Fragment fragment = this.i;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        EntItemStruct blockItem = c09j1.getBlockItem();
        if (blockItem != null && (baseInfo = blockItem.getBaseInfo()) != null) {
            cover = baseInfo.getCover();
        } else {
            cover = null;
        }
        j2(cover);
        DuxImageView duxImageViewL2 = l2();
        if (duxImageViewL2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageViewL2, new ACListenerS25S0200000_12(duxImageViewL2, this, 20));
        }
        View view = this.h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS23S0300000_22(view, this, data, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLVTLiveBannerViewHolder(View view, Fragment fragment, InterfaceC525460KcP muteStatus, InterfaceC941450aUu bannerVM, InterfaceC941460aUv dataVM, boolean z, HashMap<String, String> logParams) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(muteStatus, "muteStatus");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.h = view;
        this.i = fragment;
        this.j = muteStatus;
        this.k = bannerVM;
        this.l = dataVM;
        this.f11166m = z;
        this.n = logParams;
        this.q = new AtomicBoolean(false);
        this.r = new ALambdaS906S0100000_22(this, 618);
        this.s = new ALambdaS906S0100000_22(this, 617);
    }
}
