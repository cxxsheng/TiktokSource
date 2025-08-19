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
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerMsgConfig;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerMuteConfig;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerPaidConfig;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerTagConfig;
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
public final class PadLiveDuxBannerViewHolder extends BannerViewHolder {
    public final MutableLiveData<Boolean> h;
    public Room i;
    public C941780aVR j;
    public ILiveDistributePlayerHelper k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11498m;
    public Disposable n;
    public final PadLiveDuxBannerViewHolder$listener$1 o;
    public final AObjectS160S0100000_22 p;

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
            havingFocus.observeForever(this.p);
        }
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onDetach() {
        LiveData<Boolean> havingFocus;
        super.onDetach();
        stopPlay();
        ILiveDistributePlayerHelper iLiveDistributePlayerHelper = this.k;
        if (iLiveDistributePlayerHelper != null) {
            iLiveDistributePlayerHelper.release();
        }
        this.k = null;
        InterfaceC941710aVK bannerOperator = getBannerOperator();
        if (bannerOperator != null && (havingFocus = bannerOperator.getHavingFocus()) != null) {
            havingFocus.removeObserver(this.p);
        }
    }

    public final void stopPlay() {
        if (this.l) {
            ILiveDistributePlayerHelper iLiveDistributePlayerHelper = this.k;
            if (iLiveDistributePlayerHelper != null) {
                iLiveDistributePlayerHelper.unregisterLiveListener(this.o);
            }
            ILiveDistributePlayerHelper iLiveDistributePlayerHelper2 = this.k;
            if (iLiveDistributePlayerHelper2 != null) {
                iLiveDistributePlayerHelper2.stop();
            }
            ILiveDistributePlayerHelper iLiveDistributePlayerHelper3 = this.k;
            if (iLiveDistributePlayerHelper3 != null) {
                iLiveDistributePlayerHelper3.onHide();
            }
            this.l = false;
        }
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        this.n = null;
    }

    public final void k2() {
        LiveData<Boolean> havingFocus;
        InterfaceC941710aVK bannerOperator = getBannerOperator();
        if (bannerOperator != null && (havingFocus = bannerOperator.getHavingFocus()) != null && Intrinsics.areEqual(havingFocus.getValue(), Boolean.TRUE) && isSelected() && !this.l) {
            j2();
            ILiveDistributePlayerHelper iLiveDistributePlayerHelper = this.k;
            if (iLiveDistributePlayerHelper != null) {
                iLiveDistributePlayerHelper.onShow();
            }
            ILiveDistributePlayerHelper iLiveDistributePlayerHelper2 = this.k;
            if (iLiveDistributePlayerHelper2 != null) {
                iLiveDistributePlayerHelper2.registerLiveListener(this.o);
            }
            ILiveDistributePlayerHelper iLiveDistributePlayerHelper3 = this.k;
            if (iLiveDistributePlayerHelper3 != null) {
                iLiveDistributePlayerHelper3.play(Intrinsics.areEqual(this.h.getValue(), Boolean.TRUE));
            }
            this.l = true;
        }
    }

    public final void j2() {
        String strLIZ;
        Long lValueOf;
        C941570aV6 c941570aV6LLJLLIL;
        C941760aVP c941760aVP;
        if (this.k != null || this.i == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e00);
        Intrinsics.checkNotNull(frameLayout);
        Room room = this.i;
        Intrinsics.checkNotNull(room);
        C941780aVR c941780aVR = this.j;
        if (c941780aVR == null || (c941760aVP = c941780aVR.j) == null || (strLIZ = c941760aVP.LIZ()) == null) {
            strLIZ = "";
        }
        LiveDistributePlayerPaidConfig liveDistributePlayerPaidConfig = new LiveDistributePlayerPaidConfig(true, 7);
        String anchorId = null;
        HashMap map = new HashMap();
        map.put("ticket_entrance", "paidlive_window_tryend_card");
        map.put("from_content_type", "live");
        Room room2 = this.i;
        ILiveDistributePlayerHelper iLiveDistributePlayerHelperProvideLivePlayerHelper = null;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        map.put("from_content_id", String.valueOf(lValueOf));
        Room room3 = this.i;
        if (room3 != null) {
            anchorId = room3.getAnchorId();
        }
        map.put("from_author_id", String.valueOf(anchorId));
        map.put("enter_from_merge", "homepage_pad_cinema");
        map.put("enter_method", "focusmap_banner");
        LiveDistributePlayerConfig liveDistributePlayerConfig = new LiveDistributePlayerConfig("lvideo_theater", frameLayout, room, strLIZ, liveDistributePlayerPaidConfig, new LiveDistributePlayerMsgConfig(true, "lvideo_theater"), new LiveDistributePlayerMuteConfig(true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388693), new LiveDistributePlayerTagConfig(true, 1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388661), map);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c941570aV6LLJLLIL = iLiveOuterServiceLLLLLLIL.LLJLLIL()) != null) {
            iLiveDistributePlayerHelperProvideLivePlayerHelper = c941570aV6LLJLLIL.provideLivePlayerHelper(liveDistributePlayerConfig);
        }
        this.k = iLiveDistributePlayerHelperProvideLivePlayerHelper;
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        String jSONString;
        Room liveRoom;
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
            if (entWebcastInfo2 != null && (liveRoom = entWebcastInfo2.getLiveRoom()) != null) {
                this.i = liveRoom;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2lj_res_0x7f0ab9de);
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
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.dux_banner.PadLiveDuxBannerViewHolder$listener$1] */
    public PadLiveDuxBannerViewHolder(View itemView, BannerStyle mBannerStyle, MutableLiveData<Boolean> mMuteLiveData) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mBannerStyle, "mBannerStyle");
        Intrinsics.checkNotNullParameter(mMuteLiveData, "mMuteLiveData");
        this.h = mMuteLiveData;
        this.o = new LiveDistributePlayerListener() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.dux_banner.PadLiveDuxBannerViewHolder$listener$1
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
                    PadLiveDuxBannerViewHolder padLiveDuxBannerViewHolder = this.LIZ;
                    if (!padLiveDuxBannerViewHolder.f11498m) {
                        Disposable disposable = padLiveDuxBannerViewHolder.n;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        PadLiveDuxBannerViewHolder padLiveDuxBannerViewHolder2 = this.LIZ;
                        padLiveDuxBannerViewHolder2.n = null;
                        padLiveDuxBannerViewHolder2.f11498m = true;
                        padLiveDuxBannerViewHolder2.n = Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this.LIZ, 646), 242));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener
            public final void onMute(boolean z) {
                this.LIZ.h.setValue(Boolean.valueOf(z));
            }
        };
        this.p = new AObjectS160S0100000_22(this, 250);
    }
}
