package com.ss.android.ugc.aweme.hotspot.feedconfig.medium;

import X.C10838045p;
import X.C1320500kMH;
import X.C1HGI;
import X.C207520162h;
import X.C2227308hI;
import X.C412640Fzv;
import X.InterfaceC1319930kLM;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MediumFeedConfig implements InterfaceC1319930kLM {
    public final HotSpotParam LIZ;
    public int LIZIZ;

    @Override // X.InterfaceC1319930kLM
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJI() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJII() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1319930kLM
    public final String LIZJ() {
        HashMap<String, String> bizParams = this.LIZ.getBizParams();
        if (bizParams != null) {
            return bizParams.get("medium_name");
        }
        return null;
    }

    @Override // X.InterfaceC1319930kLM
    public final String LJIIIIZZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 183);
        HashMap<String, String> bizParams = this.LIZ.getBizParams();
        if (bizParams != null) {
            str = bizParams.get("medium_name");
        } else {
            str = null;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public MediumFeedConfig(HotSpotParam hotSpotParam) {
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        this.LIZ = hotSpotParam;
    }

    @Override // X.InterfaceC1319930kLM
    public final boolean LJIILL(HotSearchItem hotSearchItem) {
        boolean z = false;
        if (hotSearchItem != null && hotSearchItem.isLastSpotInBoard()) {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC1319930kLM
    public final C1320500kMH LJFF(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1320500kMH.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15f8, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1320500kMH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJ(Function2<? super List<? extends HotSearchItem>, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MediumApi.LIZ.getClass();
        Intrinsics.checkNotNullExpressionValue(C412640Fzv.LIZIZ.getMediumSearchList(this.LIZ.getBizParams().get("cid"), this.LIZIZ, 50).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28((Function2) callback, (Function2<? super List<? extends HotSearchItem>, ? super Boolean, Unit>) this, (MediumFeedConfig) 32), 48), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(397), 48)), "subscribe(...)");
    }

    @Override // X.InterfaceC1319930kLM
    public final void LIZ(RecyclerView.ViewHolder holder, HotSearchItem hotSearchItem) {
        C1320500kMH c1320500kMH;
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        long jLongValue;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1320500kMH) && (c1320500kMH = (C1320500kMH) holder) != null && hotSearchItem != null) {
            c1320500kMH.a = hotSearchItem;
            if (TextUtils.equals(hotSearchItem.getWord(), c1320500kMH.b) && (str = c1320500kMH.b) != null && str.length() != 0) {
                z = true;
            } else {
                z = false;
            }
            View view = c1320500kMH.itemView;
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1EFFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
            }
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            String word = hotSearchItem.getWord();
            if (word != null && word.length() != 0) {
                c1320500kMH.d.requestLayout();
                c1320500kMH.d.setText(hotSearchItem.getWord());
                DuxTextView duxTextView = c1320500kMH.e;
                Resources resources = c1320500kMH.itemView.getContext().getResources();
                Object[] objArr = new Object[2];
                Context context = c1320500kMH.itemView.getContext();
                Long onListTime = hotSearchItem.getOnListTime();
                if (onListTime != null) {
                    jLongValue = onListTime.longValue();
                } else {
                    jLongValue = 0;
                }
                objArr[0] = C207520162h.LIZIZ(context, jLongValue * 1000);
                objArr[1] = Integer.valueOf(hotSearchItem.getRank());
                duxTextView.setText(resources.getString(R.string.__res_0x7f1139d2, objArr));
                c1320500kMH.f.setText(c1320500kMH.itemView.getContext().getResources().getString(R.string.__res_0x7f1139d3, C1HGI.LIZIZ(hotSearchItem.getHotValue())));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                lightenImageRequestBuilderLoad.into(c1320500kMH.g);
                lightenImageRequestBuilderLoad.display();
                c1320500kMH.g.setOutlineProvider(new C10838045p(UnitUtils.dp2px(2.0d)));
                c1320500kMH.g.setClipToOutline(true);
            }
        }
    }

    @Override // X.InterfaceC1319930kLM
    public final void LJIIIZ(String str, String str2, int i, Function4<? super List<? extends Aweme>, ? super Boolean, ? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MediumApi.LIZ.getClass();
        Intrinsics.checkNotNullExpressionValue(C412640Fzv.LIZIZ.getMediumVideoList(str, str2, i, 12).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(callback, (Function4<? super List<? extends Aweme>, ? super Boolean, ? super Integer, ? super Integer, Unit>) 159), 48), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(398), 48)), "subscribe(...)");
    }
}
