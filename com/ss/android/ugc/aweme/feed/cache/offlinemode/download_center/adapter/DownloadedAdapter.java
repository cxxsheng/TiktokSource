package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter;

import X.C05ZK;
import X.C1240950iHy;
import X.C13462058n;
import X.C1455405g5;
import X.C1499605nD;
import X.C1499705nE;
import X.C1500005nH;
import X.C1500305nK;
import X.C1500405nL;
import X.C1500905nQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes23.dex */
public final class DownloadedAdapter extends BaseAdapter<C1455405g5> {
    public Function0<Unit> x;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void addData(List<C1455405g5> list) {
        if (this.mItems == null) {
            this.mItems = new CopyOnWriteArrayList();
        }
        super.addData(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return ((C1455405g5) this.mItems.get(i)).LIZ;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        boolean z = holder instanceof C1500405nL;
        boolean z2 = holder instanceof C1500305nK;
        if ((holder instanceof DownloadingEntranceViewHolder) && !EventBusWrapper.isRegistered(holder)) {
            EventBusWrapper.register(holder);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        boolean z = holder instanceof C1500405nL;
        boolean z2 = holder instanceof C1500305nK;
        if ((holder instanceof DownloadingEntranceViewHolder) && EventBusWrapper.isRegistered(holder)) {
            EventBusWrapper.unregister(holder);
        }
    }

    public static final class DownloadingEntranceViewHolder extends C13462058n {
        public Function0<Unit> b;
        public final DuxBadgeView c;
        public final AppCompatSeekBar d;
        public final AppCompatTextView e;
        public final AppCompatTextView f;
        public final SmartImageView g;
        public final AppCompatImageView h;
        public final AppCompatTextView i;
        public final AppCompatTextView j;
        public final Lazy k;
        public long l;

        /* renamed from: m, reason: collision with root package name */
        public long f9809m;

        public final void bind(Aweme aweme) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new C05ZK(this));
            ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 213);
            if (C1499605nD.LIZ) {
                Task.callInBackground(new Callable() { // from class: X.05nB
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                        return OfflineActiveDownloadManager.LJIJ();
                    }
                }).continueWith(new AContinuationS658S0100000_2((Function1) aLambdaS886S0100000_2, 4), Task.UI_THREAD_EXECUTOR);
            } else {
                Task.call(new Callable() { // from class: X.05nC
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                        return OfflineActiveDownloadManager.LJIJ();
                    }
                }).continueWith(new AContinuationS658S0100000_2((Function1) aLambdaS886S0100000_2, 4), Task.UI_THREAD_EXECUTOR);
            }
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onDownloadCountChanged(C1500905nQ event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.LIZIZ == 0) {
                int i = event.LIZ;
                if (i > 0) {
                    DuxBadgeView duxBadgeView = this.c;
                    if (duxBadgeView != null) {
                        duxBadgeView.setCount(i);
                    }
                    DuxBadgeView duxBadgeView2 = this.c;
                    if (duxBadgeView2 != null) {
                        duxBadgeView2.measure(0, 1073741824);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 2049));
                    return;
                }
                DuxBadgeView duxBadgeView3 = this.c;
                if (duxBadgeView3 != null) {
                    duxBadgeView3.setCount(0);
                }
                DuxBadgeView duxBadgeView4 = this.c;
                if (duxBadgeView4 == null) {
                    return;
                }
                duxBadgeView4.measure(0, 1073741824);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DownloadingEntranceViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gfi);
            this.c = duxBadgeView;
            AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gfr);
            this.d = appCompatSeekBar;
            this.e = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gfz);
            this.f = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ge1);
            this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_6_res_0x7f0a52a8);
            this.h = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gfq);
            this.i = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gfx);
            this.j = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fvk);
            this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 236));
            this.f9809m = System.currentTimeMillis();
            if (appCompatSeekBar != null) {
                appCompatSeekBar.setEnabled(false);
            }
            if (appCompatSeekBar != null) {
                appCompatSeekBar.setThumb(null);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = null;
            }
            Integer num = (Integer) callScope.getCallResult().value;
            if (num != null && duxBadgeView != null) {
                duxBadgeView.setBadgeColor(num.intValue());
            }
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onDownloadProgressEvent(C1499705nE event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.LIZ.length() == 0) {
                long j = event.LIZIZ;
                long j2 = event.LIZJ;
                AppCompatTextView appCompatTextView = this.e;
                if (appCompatTextView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1500005nH.LIZ(j));
                    sb.append('/');
                    sb.append(C1500005nH.LIZ(j2));
                    appCompatTextView.setText(StringBuilderCache.release(sb));
                }
                AppCompatSeekBar appCompatSeekBar = this.d;
                if (appCompatSeekBar != null) {
                    appCompatSeekBar.setMax(100);
                }
                AppCompatSeekBar appCompatSeekBar2 = this.d;
                if (appCompatSeekBar2 != null) {
                    appCompatSeekBar2.setProgress((int) (((j * 1.0d) / j2) * 100));
                }
                long j3 = j - this.l;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f9809m;
                long j4 = 0;
                if (jCurrentTimeMillis > 0) {
                    j4 = (j3 * 1000) / jCurrentTimeMillis;
                }
                AppCompatTextView appCompatTextView2 = this.f;
                if (appCompatTextView2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1500005nH.LIZ(j4));
                    sb2.append("/s");
                    appCompatTextView2.setText(StringBuilderCache.release(sb2));
                }
                AppCompatTextView appCompatTextView3 = this.f;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
                }
                this.l = j;
                this.f9809m = System.currentTimeMillis();
            }
        }
    }

    public final void LLLLZIL(int i) {
        Aweme aweme;
        if (i >= this.mItems.size()) {
            return;
        }
        try {
            C1455405g5 c1455405g5 = (C1455405g5) this.mItems.remove(i);
            notifyItemRemoved(i);
            if (c1455405g5.LIZ != 2) {
                Object obj = c1455405g5.LIZIZ;
                if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                    OfflineActiveDownloadManager.LJJIIJ(OfflineActiveDownloadManager.LIZ, aweme, false, false, 6);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.ada.DownloadedAdapter", "remit", "java/lang/Exception", ProfileManager.VERSION);
            C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeItem error: ");
            sb.append(e.getMessage());
            c1240950iHy.error("DownloadedAdapter", StringBuilderCache.release(sb), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DownloadingEntranceViewHolder downloadingEntranceViewHolder;
        C1500305nK c1500305nK;
        Aweme aweme;
        C1500405nL c1500405nL;
        Aweme aweme2;
        Object obj = ((C1455405g5) this.mItems.get(i)).LIZIZ;
        if ((viewHolder instanceof C1500405nL) && (c1500405nL = (C1500405nL) viewHolder) != null) {
            if (obj instanceof Aweme) {
                aweme2 = (Aweme) obj;
            } else {
                aweme2 = null;
            }
            c1500405nL.bind(aweme2);
            c1500405nL.a = new ACListenerS16S0200000_2(this, viewHolder, 492);
        }
        if ((viewHolder instanceof C1500305nK) && (c1500305nK = (C1500305nK) viewHolder) != null) {
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            c1500305nK.bind(aweme);
            c1500305nK.a = new ACListenerS16S0200000_2(this, viewHolder, 493);
        }
        if ((viewHolder instanceof DownloadingEntranceViewHolder) && (downloadingEntranceViewHolder = (DownloadingEntranceViewHolder) viewHolder) != null) {
            downloadingEntranceViewHolder.b = this.x;
            downloadingEntranceViewHolder.a = new ACListenerS16S0200000_2(this, viewHolder, 494);
            downloadingEntranceViewHolder.bind(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0964, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1500405nL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0965, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new DownloadingEntranceViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0964, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C1500305nK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0964, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
        return new C1500405nL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }
}
