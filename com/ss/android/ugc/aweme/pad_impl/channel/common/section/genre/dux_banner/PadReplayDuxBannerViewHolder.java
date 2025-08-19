package com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.dux_banner;

import X.C109X;
import X.C941570aV6;
import X.C941760aVP;
import X.C941780aVR;
import X.InterfaceC941710aVK;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerMuteConfig;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerPaidConfig;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerTagConfig;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class PadReplayDuxBannerViewHolder extends BannerViewHolder {
    public final MutableLiveData<Boolean> h;
    public Episode i;
    public C941780aVR j;
    public IReplayDistributePlayerHelper k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f11499m;
    public final PadReplayDuxBannerViewHolder$listener$1 n;
    public final AObjectS160S0100000_22 o;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        super.onSelect();
        k2();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onUnSelect() {
        super.onUnSelect();
        stopPlay();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onAttach() {
        LiveData<Boolean> havingFocus;
        super.onAttach();
        InterfaceC941710aVK bannerOperator = getBannerOperator();
        if (bannerOperator != null && (havingFocus = bannerOperator.getHavingFocus()) != null) {
            havingFocus.observeForever(this.o);
        }
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onDetach() {
        LiveData<Boolean> havingFocus;
        super.onDetach();
        stopPlay();
        IReplayDistributePlayerHelper iReplayDistributePlayerHelper = this.k;
        if (iReplayDistributePlayerHelper != null) {
            iReplayDistributePlayerHelper.release();
        }
        this.k = null;
        InterfaceC941710aVK bannerOperator = getBannerOperator();
        if (bannerOperator != null && (havingFocus = bannerOperator.getHavingFocus()) != null) {
            havingFocus.removeObserver(this.o);
        }
    }

    public final void stopPlay() {
        if (this.l) {
            IReplayDistributePlayerHelper iReplayDistributePlayerHelper = this.k;
            if (iReplayDistributePlayerHelper != null) {
                iReplayDistributePlayerHelper.unregisterReplayListener(this.n);
            }
            IReplayDistributePlayerHelper iReplayDistributePlayerHelper2 = this.k;
            if (iReplayDistributePlayerHelper2 != null) {
                iReplayDistributePlayerHelper2.stop();
            }
            IReplayDistributePlayerHelper iReplayDistributePlayerHelper3 = this.k;
            if (iReplayDistributePlayerHelper3 != null) {
                iReplayDistributePlayerHelper3.onHide();
            }
            this.l = false;
        }
        Disposable disposable = this.f11499m;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f11499m = null;
    }

    public final void k2() {
        LiveData<Boolean> havingFocus;
        InterfaceC941710aVK bannerOperator = getBannerOperator();
        if (bannerOperator != null && (havingFocus = bannerOperator.getHavingFocus()) != null && Intrinsics.areEqual(havingFocus.getValue(), Boolean.TRUE) && isSelected() && !this.l) {
            j2();
            IReplayDistributePlayerHelper iReplayDistributePlayerHelper = this.k;
            if (iReplayDistributePlayerHelper != null) {
                iReplayDistributePlayerHelper.onShow();
            }
            IReplayDistributePlayerHelper iReplayDistributePlayerHelper2 = this.k;
            if (iReplayDistributePlayerHelper2 != null) {
                iReplayDistributePlayerHelper2.registerReplayListener(this.n);
            }
            IReplayDistributePlayerHelper iReplayDistributePlayerHelper3 = this.k;
            if (iReplayDistributePlayerHelper3 != null) {
                iReplayDistributePlayerHelper3.play(Intrinsics.areEqual(this.h.getValue(), Boolean.TRUE));
            }
            this.l = true;
        }
    }

    public final void j2() {
        IReplayDistributePlayerHelper iReplayDistributePlayerHelperProvideReplayPlayerHelper;
        C941570aV6 c941570aV6LLJLLIL;
        String strLIZ;
        String string;
        String string2;
        String string3;
        C941760aVP c941760aVP;
        if (this.k != null || this.i == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e00);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c941570aV6LLJLLIL = iLiveOuterServiceLLLLLLIL.LLJLLIL()) != null) {
            Intrinsics.checkNotNull(frameLayout);
            Episode episode = this.i;
            Intrinsics.checkNotNull(episode);
            C941780aVR c941780aVR = this.j;
            String str = "";
            if (c941780aVR == null || (c941760aVP = c941780aVR.j) == null || (strLIZ = c941760aVP.LIZ()) == null) {
                strLIZ = "";
            }
            ReplayDistributePlayerPaidConfig replayDistributePlayerPaidConfig = new ReplayDistributePlayerPaidConfig(true, "lvideo_theater");
            HashMap map = new HashMap();
            map.put("ticket_entrance", "paidlive_window_tryend_card");
            map.put("enter_from_merge", "homepage_pad_cinema");
            map.put("enter_method", "focusmap_banner");
            map.put("from_content_type", "live_replay");
            Episode episode2 = this.i;
            if (episode2 == null || (string = Long.valueOf(episode2.id).toString()) == null) {
                string = "";
            }
            map.put("from_content_id", string);
            Episode episode3 = this.i;
            if (episode3 == null || (string2 = Long.valueOf(episode3.id).toString()) == null) {
                string2 = "";
            }
            map.put("paid_episode_id", string2);
            Episode episode4 = this.i;
            if (episode4 != null && (string3 = Long.valueOf(episode4.ownerUserId).toString()) != null) {
                str = string3;
            }
            map.put("from_author_id", str);
            iReplayDistributePlayerHelperProvideReplayPlayerHelper = c941570aV6LLJLLIL.provideReplayPlayerHelper(new ReplayDistributePlayerConfig("lvideo_theater", frameLayout, episode, strLIZ, replayDistributePlayerPaidConfig, new ReplayDistributePlayerMuteConfig(true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388693), new ReplayDistributePlayerTagConfig(true, 1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388661), map));
        } else {
            iReplayDistributePlayerHelperProvideReplayPlayerHelper = null;
        }
        this.k = iReplayDistributePlayerHelperProvideReplayPlayerHelper;
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        String jSONString;
        Episode replayEpisode;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof C941780aVR) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data baseInfo=");
            C941780aVR c941780aVR = (C941780aVR) data;
            C941760aVP c941760aVP = c941780aVR.j;
            String jSONString2 = null;
            if (c941760aVP != null) {
                jSONString = FormatExtensionKtKt.toJSONString(c941760aVP);
            } else {
                jSONString = null;
            }
            sb.append(jSONString);
            C109X.LIZLLL("PadLiveReplayDuxBannerViewHolder", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data webcastInfo=");
            EntWebcastInfo entWebcastInfo = c941780aVR.k;
            if (entWebcastInfo != null) {
                jSONString2 = FormatExtensionKtKt.toJSONString(entWebcastInfo);
            }
            sb2.append(jSONString2);
            C109X.LIZLLL("PadLiveReplayDuxBannerViewHolder", StringBuilderCache.release(sb2));
            this.j = c941780aVR;
            EntWebcastInfo entWebcastInfo2 = c941780aVR.k;
            if (entWebcastInfo2 != null && (replayEpisode = entWebcastInfo2.getReplayEpisode()) != null) {
                this.i = replayEpisode;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._252_res_0x7f0abd17);
                C941760aVP c941760aVP2 = c941780aVR.j;
                if (c941760aVP2 == null || (strLIZJ = c941760aVP2.LIZJ()) == null) {
                    strLIZJ = "";
                }
                textView.setText(strLIZJ);
                j2();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.dux_banner.PadReplayDuxBannerViewHolder$listener$1] */
    public PadReplayDuxBannerViewHolder(View itemView, BannerStyle mBannerStyle, MutableLiveData<Boolean> mMuteLiveData) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mBannerStyle, "mBannerStyle");
        Intrinsics.checkNotNullParameter(mMuteLiveData, "mMuteLiveData");
        this.h = mMuteLiveData;
        this.n = new LiveDistributePlayerListener() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.dux_banner.PadReplayDuxBannerViewHolder$listener$1
            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onPlayFailed(String str) {
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onReplayFreePlayCountDown(long j) {
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onReplayFreePlayEnd() {
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onReplayFreePlayStart() {
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onReplayHasFullRight() {
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onPlayEnd() {
                if (this.LIZ.isSelected()) {
                    Disposable disposable = this.LIZ.f11499m;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    PadReplayDuxBannerViewHolder padReplayDuxBannerViewHolder = this.LIZ;
                    padReplayDuxBannerViewHolder.f11499m = null;
                    padReplayDuxBannerViewHolder.f11499m = Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this.LIZ, 647), 243));
                }
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onMute(boolean z) {
                this.LIZ.h.setValue(Boolean.valueOf(z));
            }
        };
        this.o = new AObjectS160S0100000_22(this, 251);
    }
}
