package com.ss.android.ugc.aweme.search.common.result.viewholder;

import X.C0OLT;
import X.C879820YWr;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchResultTitleViewHolder extends C879820YWr {
    public static final /* synthetic */ int V = 0;
    public final FrameLayout A;
    public final View B;
    public final TextView C;
    public final View D;
    public final TextView E;
    public final View F;
    public final TextView G;
    public final View H;
    public final TextView I;

    /* renamed from: J, reason: collision with root package name */
    public final TextView f12075J;
    public final TextView K;
    public final SmartImageView L;
    public final SmartImageView M;
    public final FrameLayout N;

    /* renamed from: O, reason: collision with root package name */
    public final TextView f12076O;
    public final FrameLayout P;
    public final TextView Q;
    public final TextView R;
    public final View S;
    public SearchAggregateCommodity T;
    public ECSearchParam U;
    public final Fragment z;

    @Override // X.C879820YWr, com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.C879820YWr, X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // X.C879820YWr
    public final Fragment getFragment() {
        return this.z;
    }

    @Override // X.C879820YWr, X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
        CommodityText textInfo;
        String roomId;
        SearchAggregateCommodity searchAggregateCommodity = this.T;
        if (searchAggregateCommodity != null && (textInfo = searchAggregateCommodity.getTextInfo()) != null) {
            String textType = textInfo.getTextType();
            if (Intrinsics.areEqual(textType, "button_add_query_end") || Intrinsics.areEqual(textType, "no_result")) {
                C0OLT c0olt = new C0OLT("livesdk_show_order_entrance");
                ECSearchParam eCSearchParam = this.U;
                String authorId = null;
                if (eCSearchParam != null) {
                    roomId = eCSearchParam.getRoomId();
                } else {
                    roomId = null;
                }
                c0olt.LIZJ("room_id", roomId);
                ECSearchParam eCSearchParam2 = this.U;
                if (eCSearchParam2 != null) {
                    authorId = eCSearchParam2.getAuthorId();
                }
                c0olt.LIZJ("anchor_id", authorId);
                c0olt.LIZJ("enter_from_merge", "search_live_product");
                c0olt.LIZJ("action_type", "show");
                c0olt.LIZJ("enter_method", "from_search_result");
                c0olt.LIZLLL();
            }
        }
    }

    @Override // X.C879820YWr, com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        String authorId;
        Intrinsics.checkNotNullParameter(param, "param");
        this.U = eCSearchParam;
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJIIIZ(param.LIZJ);
        itemMobParam.LJIIZILJ(param.LIZLLL);
        itemMobParam.LJIIJ(param.LJ);
        String json = GsonProtectorUtils.toJson(new Gson(), param.LJFF);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIILJJIL(param.LJFF);
        itemMobParam.LJIIZILJ = param.LJII;
        itemMobParam.LJIJ(param.LIZ);
        itemMobParam.LJIL = new ALambdaS905S0100000_21(param, 175);
        itemMobParam.LJJI(param.LJI);
        itemMobParam.LJJLIIIIJ = param.LJIIJJI;
        String enterFromSecond = null;
        if (eCSearchParam != null) {
            authorId = eCSearchParam.getAuthorId();
        } else {
            authorId = null;
        }
        itemMobParam.LJJLIIIJILLIZJL = authorId;
        if (eCSearchParam != null) {
            enterFromSecond = eCSearchParam.getEnterFromSecond();
        }
        itemMobParam.LJJLIIIJJI = enterFromSecond;
        itemMobParam.LJIIIZ(param.LIZJ);
        LJJII(itemMobParam);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultTitleViewHolder(View itemView, Fragment fragment, Integer num) {
        super(itemView, fragment, num);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.z = fragment;
        this.A = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xfq);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xf3);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xf4);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xbz);
        this.E = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xb0);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xgz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg0);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg1);
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg6);
        this.I = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg9);
        this.f12075J = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg_);
        this.K = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg__res_0x7f0a9992);
        this.L = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg8);
        this.M = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xg7);
        this.N = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xdc);
        this.f12076O = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w8k);
        this.P = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_y_res_0x7f0a986b);
        this.Q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_0_res_0x7f0a986d);
        this.R = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_z_res_0x7f0a986c);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g2u);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // X.C879820YWr, com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLZ(java.lang.String r11, int r12, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r13) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.viewholder.SearchResultTitleViewHolder.LJLZ(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }
}
