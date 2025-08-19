package com.ss.android.ugc.aweme.teen.albumfeed.ui.adapter;

import X.AbstractC1306760k07;
import X.C0G0D;
import X.C1304650jwi;
import X.C1306810k0C;
import X.C1306820k0D;
import X.C1309370k4K;
import X.C817760Vvn;
import Y.ACListenerS18S0200000_4;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenLandscapePanelEpisodeChooserAdapter extends AbstractC1306760k07<Aweme> {
    public final TeenAmeBaseFragment i;
    public final Lazy j;
    public Function1<? super Integer, Unit> k;
    public Function1<? super Integer, Unit> l;

    public TeenLandscapePanelEpisodeChooserAdapter(TeenAmeBaseFragment ownerFragment) {
        Intrinsics.checkNotNullParameter(ownerFragment, "ownerFragment");
        this.i = ownerFragment;
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 660));
    }

    public final Aweme LLLLLL(int i) {
        if (i >= 0 && i < getBasicItemCount()) {
            return (Aweme) this.a.get(i);
        }
        return null;
    }

    @Override // X.AbstractC1306760k07, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C1306810k0C c1306810k0C;
        Aweme aweme;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumStatus status;
        Integer currentEpisode;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C1306810k0C) && (c1306810k0C = (C1306810k0C) holder) != null && (aweme = c1306810k0C.f) != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
            int iIntValue = currentEpisode.intValue();
            Function1<? super Integer, Unit> function1 = this.l;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iIntValue));
            }
        }
    }

    @Override // X.AbstractC1306760k07
    public final RecyclerView.ViewHolder LLLLLILLIL(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3620, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1306810k0C c1306810k0C = new C1306810k0C(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1306810k0C.itemView, new ACListenerS18S0200000_4(c1306810k0C, this, 337));
        return c1306810k0C;
    }

    @Override // X.AbstractC1306760k07
    public final void LLLLLIL(int i, RecyclerView.ViewHolder viewHolder) {
        Aweme aweme;
        C1306810k0C c1306810k0C;
        Integer height;
        Integer width;
        boolean z;
        UrlModel cover;
        int iIntValue;
        TeenAlbumStatus status;
        Integer currentEpisode;
        List<String> urlList;
        UrlModel cover2;
        UrlModel cover3;
        UrlModel cover4;
        List<Aweme> value;
        int iIntValue2;
        Aweme awemeLLLLLL = LLLLLL(i);
        if (awemeLLLLLL == null) {
            return;
        }
        C1304650jwi c1304650jwi = (C1304650jwi) this.j.getValue();
        Integer numValueOf = null;
        if (c1304650jwi != null && (value = c1304650jwi.a.getValue()) != null) {
            Integer value2 = c1304650jwi.l.getValue();
            if (value2 != null) {
                iIntValue2 = value2.intValue();
            } else {
                iIntValue2 = 0;
            }
            aweme = value.get(iIntValue2);
        } else {
            aweme = null;
        }
        if ((viewHolder instanceof C1306810k0C) && (c1306810k0C = (C1306810k0C) viewHolder) != null) {
            boolean zAreEqual = Intrinsics.areEqual(aweme, awemeLLLLLL);
            c1306810k0C.f = awemeLLLLLL;
            Video video = awemeLLLLLL.getVideo();
            if (video != null && (cover4 = video.getCover()) != null) {
                height = cover4.getHeight();
            } else {
                height = null;
            }
            int iLJI = C0G0D.LJI(height);
            Video video2 = awemeLLLLLL.getVideo();
            if (video2 != null && (cover3 = video2.getCover()) != null) {
                width = cover3.getWidth();
            } else {
                width = null;
            }
            if (iLJI < C0G0D.LJI(width)) {
                z = true;
            } else {
                z = false;
            }
            c1306810k0C.itemView.getLayoutParams().height = UnitUtils.dp2px(110.0d);
            if (z) {
                c1306810k0C.a.getLayoutParams().width = UnitUtils.dp2px(130.0d);
                c1306810k0C.a.getLayoutParams().height = UnitUtils.dp2px(90.0d);
            } else {
                c1306810k0C.a.getLayoutParams().height = UnitUtils.dp2px(90.0d);
                c1306810k0C.a.getLayoutParams().width = UnitUtils.dp2px(62.0d);
            }
            c1306810k0C.g = c1306810k0C.a.getLayoutParams().width;
            c1306810k0C.h = c1306810k0C.a.getLayoutParams().height;
            if (C1309370k4K.LJ(awemeLLLLLL)) {
                Video video3 = awemeLLLLLL.getVideo();
                if (video3 != null && (cover2 = video3.getCover()) != null) {
                    urlList = cover2.getUrlList();
                } else {
                    urlList = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                int i2 = c1306810k0C.g;
                int i3 = c1306810k0C.h;
                lightenImageRequestBuilderLoad.LJIILIIL = i2;
                lightenImageRequestBuilderLoad.LJIILJJIL = i3;
                lightenImageRequestBuilderLoad.into(c1306810k0C.a);
                lightenImageRequestBuilderLoad.callerId("TeenAlbumListItemViewHolder");
                lightenImageRequestBuilderLoad.display();
            } else {
                SmartImageView smartImageView = c1306810k0C.a;
                Video video4 = awemeLLLLLL.getVideo();
                if (video4 != null) {
                    cover = video4.getCover();
                } else {
                    cover = null;
                }
                FrescoHelper.LIZLLL(smartImageView, cover, c1306810k0C.g, c1306810k0C.h, null);
            }
            TextView textView = c1306810k0C.b;
            Resources resourcesLJ = C817760Vvn.LJ();
            Object[] objArr = new Object[1];
            TeenAlbumInfo teenAlbumInfo = awemeLLLLLL.teenAlbumInfo;
            if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
                iIntValue = currentEpisode.intValue();
            } else {
                iIntValue = 0;
            }
            objArr[0] = Integer.valueOf(iIntValue);
            textView.setText(resourcesLJ.getString(R.string.__res_0x7f118854, objArr));
            c1306810k0C.c.setText(awemeLLLLLL.getDesc());
            TextView textView2 = c1306810k0C.d;
            C1306820k0D c1306820k0D = C1306820k0D.LIZ;
            Video video5 = awemeLLLLLL.getVideo();
            if (video5 != null) {
                numValueOf = Integer.valueOf(video5.getDuration());
            }
            textView2.setText(c1306820k0D.LIZJ(C0G0D.LJI(numValueOf)));
            if (zAreEqual) {
                c1306810k0C.itemView.setBackgroundColor(268435455);
                LottieAnimationView lottieAnimationView = c1306810k0C.e;
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.setAnimation("teen_feed_album_panel_playing.json");
                lottieAnimationView.playAnimation();
                return;
            }
            c1306810k0C.itemView.setBackgroundColor(1447971);
            LottieAnimationView lottieAnimationView2 = c1306810k0C.e;
            lottieAnimationView2.setVisibility(8);
            lottieAnimationView2.cancelAnimation();
        }
    }
}
