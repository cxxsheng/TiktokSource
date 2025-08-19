package com.ss.android.ugc.aweme.teen.albumfeed.utils;

import X.C1298460jmj;
import X.C1304650jwi;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1972707hK;
import Y.AConsumerS92S0100000_4;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS59S0201000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenAlbumCollectHelper {
    public final TeenAlbumFeedFragment LIZ;
    public final View LIZIZ;
    public final TeenAlbumInfo LIZJ;
    public final MobParams LIZLLL;
    public final ImageView LJ;
    public final TextView LJFF;
    public final View LJI;
    public DuxPopover LJII;
    public final Lazy LJIIIIZZ;
    public final FragmentActivity LJIIIZ;
    public boolean LJIIJ;

    public final void LIZIZ() {
        if (this.LIZ.U) {
            ImageView imageView = this.LJ;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f085db6);
            }
            TextView textView = this.LJFF;
            if (textView != null) {
                textView.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118850));
            }
            TextView textView2 = this.LJFF;
            if (textView2 != null) {
                textView2.setTextColor(UiExtKt.LJII(R.color.Secondary));
                return;
            }
            return;
        }
        ImageView imageView2 = this.LJ;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f085db7);
        }
        TextView textView3 = this.LJFF;
        if (textView3 != null) {
            textView3.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f11885b));
        }
        TextView textView4 = this.LJFF;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(UiExtKt.LJII(R.color.__res_0x7f060095));
    }

    public final void LIZJ() {
        int i;
        int i2;
        if (this.LIZ.U) {
            i = 2;
        } else {
            i = 1;
        }
        C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
        if (this.LIZ.U) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        c1311310k7SLIZJ.LIZLLL = i2;
        c1311310k7SLIZJ.LJFF = 2;
        String albumId = this.LIZJ.getAlbumId();
        String str = "";
        if (albumId == null) {
            albumId = "";
        }
        c1311310k7SLIZJ.LJI = albumId;
        Lazy lazy = TeenAlbumApi.LIZ;
        String albumId2 = this.LIZJ.getAlbumId();
        if (albumId2 != null) {
            str = albumId2;
        }
        ((TeenAlbumApi.ITeenAlbumApi) TeenAlbumApi.LIZ.getValue()).updateAlbumCollectStatus(str, i, this.LIZJ.getFakeAlbumType()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS59S0201000_4(c1311310k7SLIZJ, this, i, 1), 40), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(c1311310k7SLIZJ, 715), 40));
    }

    public final void LIZ(String str, String str2) {
        List<Aweme> value;
        int iIntValue;
        Aweme aweme;
        String aid;
        String authorUid;
        String str3;
        MutableLiveData<Integer> mutableLiveData;
        Integer value2;
        MutableLiveData<List<Aweme>> mutableLiveData2;
        C1304650jwi c1304650jwi = (C1304650jwi) this.LJIIIIZZ.getValue();
        Integer numValueOf = null;
        if (c1304650jwi != null && (mutableLiveData2 = c1304650jwi.a) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        C1304650jwi c1304650jwi2 = (C1304650jwi) this.LJIIIIZZ.getValue();
        if (c1304650jwi2 != null && (mutableLiveData = c1304650jwi2.l) != null && (value2 = mutableLiveData.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = -1;
        }
        if (value != null) {
            aweme = value.get(iIntValue);
        } else {
            aweme = null;
        }
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZLLL.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LIZLLL.getExtraMob());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(str2));
        eventMapBuilderNewBuilder.appendParam("impr_id", str2);
        eventMapBuilderNewBuilder.appendParam("request_id", str2);
        eventMapBuilderNewBuilder.appendParam("token_type", "album");
        eventMapBuilderNewBuilder.appendParam("album_id", this.LIZJ.getAlbumId());
        eventMapBuilderNewBuilder.appendParam("album_title", this.LIZJ.getTitle());
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (this.LIZ.isPortrait()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape", str3);
        eventMapBuilderNewBuilder.appendParam("is_teen_mode", 1);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent(str, mapBuilder);
    }

    public TeenAlbumCollectHelper(TeenAlbumFeedFragment albumFragment, View collectGroup, TeenAlbumInfo albumInfo, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(albumFragment, "albumFragment");
        Intrinsics.checkNotNullParameter(collectGroup, "collectGroup");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = albumFragment;
        this.LIZIZ = collectGroup;
        this.LIZJ = albumInfo;
        this.LIZLLL = mobParams;
        this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(collectGroup, R.id.kw__res_0x7f0a4a12);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(collectGroup, R.id._3oo_res_0x7f0ac0ab);
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(collectGroup, R.id.cty);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 662));
        this.LJIIIZ = albumFragment.getActivity();
    }
}
