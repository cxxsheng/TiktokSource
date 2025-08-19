package com.ss.android.ugc.aweme.live.goodsshelves.viewholder;

import X.C0BUG;
import X.C1GS9;
import X.C2340441Gch;
import X.C2343121Gh1;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.api.Api;
import com.ss.android.ugc.aweme.live.api.GroupPurchaseApi;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.TicketInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy;
import com.ss.android.ugc.aweme.live.goodsshelves.view.FlashSaleView;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class LiveLocalLifeGoodsShelvesViewHolder extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public static final /* synthetic */ int T = 0;
    public final LinearLayout A;
    public final DmtTextView B;
    public final DmtTextView C;
    public final LinearLayout D;
    public final DmtTextView E;
    public final DmtTextView F;
    public final DmtTextView G;
    public final DmtTextView H;
    public final LinearLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final DmtTextView f11045J;
    public final ButtonBuy K;
    public LiveGoodsShelvesCard L;
    public LiveLocalLifeCardData M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public FragmentActivity f11046O;
    public Boolean P;
    public boolean Q;
    public int R;
    public C1GS9 S;
    public final LiveGoodsShelvesViewModel a;
    public final LinearLayout b;
    public final ViewGroup c;
    public final SimpleDraweeView d;
    public final ViewGroup e;
    public final DmtTextView f;
    public final SmartImageView g;
    public final LinearLayout h;
    public final LottieAnimationView i;
    public final DmtTextView j;
    public final SimpleDraweeView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f11047m;
    public final FlashSaleView n;
    public final TextView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f11048t;
    public final View u;
    public final DmtTextView v;
    public final DmtTextView w;
    public final LinearLayout x;
    public final DmtTextView y;
    public final DmtTextView z;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void l2() {
        int i = 0;
        this.itemView.measure(View.MeasureSpec.makeMeasureSpec(Math.min(C0BUG.LIZIZ(), C0BUG.LIZ()), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (this.I.getVisibility() != 8 && this.f11045J.getVisibility() != 8 && C2343121Gh1.LJIIIZ(this.I) > this.I.getMeasuredWidth()) {
            this.f11045J.setVisibility(8);
        }
        if (this.x.getVisibility() != 8 && this.G.getVisibility() != 8 && C2343121Gh1.LJIIIZ(this.x) > this.x.getMeasuredWidth()) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.z, this.y, this.D, this.A}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                if (view.getVisibility() != 8) {
                    view.setVisibility(8);
                    break;
                }
                i = i2;
            }
        }
        if (this.r.getPaint().measureText(this.r.getText().toString()) + this.r.getPaddingLeft() + this.r.getPaddingRight() > this.r.getMeasuredWidth()) {
            this.r.setVisibility(8);
        }
        if (this.q.getPaint().measureText(this.q.getText().toString()) > this.q.getMeasuredWidth()) {
            this.q.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder.i2():void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LiveLocalLifeGoodsDisplayService.LIZ.addCurrentDisplayedGoods(this.L);
    }

    public final HashMap<String, String> k2(LiveGoodsShelvesCard liveGoodsShelvesCard) throws JSONException {
        String str;
        String component_id;
        String str2;
        String request_id;
        String cli_extra;
        String str3;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        String str4 = null;
        HashMap<String, String> mapLIZIZ = C2340441Gch.LIZIZ(str, null);
        if (liveGoodsShelvesCard == null || (component_id = liveGoodsShelvesCard.getComponent_id()) == null) {
            component_id = "";
        }
        mapLIZIZ.put("product_id", component_id);
        mapLIZIZ.put("detail_enter_page", "livebroadcasting");
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.a;
        if (liveGoodsShelvesViewModel2 == null || (str2 = liveGoodsShelvesViewModel2.a) == null) {
            str2 = "";
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mapLIZIZ.put("detail_enter_method", C2343121Gh1.LJIIJJI(str2, context));
        mapLIZIZ.put("is_recommend_product", "0");
        if (liveGoodsShelvesCard == null || (request_id = liveGoodsShelvesCard.getRequest_id()) == null) {
            request_id = "";
        }
        mapLIZIZ.put("spu_rec_req_id", request_id);
        if (liveGoodsShelvesCard == null || (cli_extra = liveGoodsShelvesCard.getCli_extra()) == null) {
            cli_extra = "";
        }
        mapLIZIZ.put("server_parameter", cli_extra);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.a;
        if (liveGoodsShelvesViewModel3 == null || (str3 = liveGoodsShelvesViewModel3.a) == null) {
            str3 = "";
        }
        C1GS9 c1gs9 = this.S;
        int i = this.R;
        C2343121Gh1.LIZJ(str3, liveGoodsShelvesCard, mapLIZIZ, c1gs9, i, C2343121Gh1.LJIIZILJ(liveGoodsShelvesCard, i), null);
        C2343121Gh1.LJII(liveGoodsShelvesCard, mapLIZIZ);
        C1GS9 c1gs92 = this.S;
        if (c1gs92 != null) {
            str4 = c1gs92.LIZ;
        }
        C2343121Gh1.LIZ(liveGoodsShelvesCard, mapLIZIZ, str4, true);
        return mapLIZIZ;
    }

    public final void m2(LiveGoodsShelvesCard liveGoodsShelvesCard) {
        LiveLocalLifeCardData card_data;
        List<TicketInfo> tickets;
        TicketInfo ticketInfo;
        Integer couponStatus;
        String str;
        if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (tickets = card_data.getTickets()) != null && (ticketInfo = tickets.get(0)) != null) {
            if (Intrinsics.areEqual(ticketInfo.getSupportAutoCollect(), Boolean.TRUE)) {
                Api api = GroupPurchaseApi.LIZ;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a;
                if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
                    str = "";
                }
                Intrinsics.checkNotNull(GroupPurchaseApi.LIZ(str, ticketInfo.getTicketMerchantId(), ticketInfo.getLaunchId(), ticketInfo.getAssignRecordId(), String.valueOf(ticketInfo.getCouponTypeNumber()), null, null, null, null, null, null, 2016).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS273S0300000_51(this, liveGoodsShelvesCard, ticketInfo, 18), 46), new AConsumerS135S0100000_48((Function1) new ALambdaS273S0300000_51(this, liveGoodsShelvesCard, ticketInfo, 19), 46)));
                return;
            }
            if (ticketInfo != null && (couponStatus = ticketInfo.getCouponStatus()) != null && couponStatus.intValue() == 2) {
                j2(liveGoodsShelvesCard, true);
                return;
            }
        }
        j2(liveGoodsShelvesCard, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fc A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:12:0x001d, B:18:0x002c, B:20:0x004a, B:23:0x004f, B:25:0x0068, B:28:0x006d, B:30:0x0081, B:31:0x0085, B:33:0x008b, B:34:0x008f, B:38:0x0098, B:41:0x00a0, B:44:0x00a8, B:49:0x00b3, B:50:0x00b7, B:52:0x00c8, B:61:0x00d6, B:63:0x00dc, B:64:0x00e0, B:67:0x00ea, B:69:0x00f1, B:72:0x00f6, B:74:0x00fc, B:75:0x00fe, B:77:0x0102, B:82:0x010a, B:84:0x0110, B:86:0x0131, B:90:0x013b, B:91:0x014f, B:93:0x0155, B:96:0x015a, B:98:0x015e, B:99:0x0162, B:101:0x016e, B:103:0x0174, B:104:0x0177, B:66:0x00e6), top: B:109:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0110 A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:12:0x001d, B:18:0x002c, B:20:0x004a, B:23:0x004f, B:25:0x0068, B:28:0x006d, B:30:0x0081, B:31:0x0085, B:33:0x008b, B:34:0x008f, B:38:0x0098, B:41:0x00a0, B:44:0x00a8, B:49:0x00b3, B:50:0x00b7, B:52:0x00c8, B:61:0x00d6, B:63:0x00dc, B:64:0x00e0, B:67:0x00ea, B:69:0x00f1, B:72:0x00f6, B:74:0x00fc, B:75:0x00fe, B:77:0x0102, B:82:0x010a, B:84:0x0110, B:86:0x0131, B:90:0x013b, B:91:0x014f, B:93:0x0155, B:96:0x015a, B:98:0x015e, B:99:0x0162, B:101:0x016e, B:103:0x0174, B:104:0x0177, B:66:0x00e6), top: B:109:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015e A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:12:0x001d, B:18:0x002c, B:20:0x004a, B:23:0x004f, B:25:0x0068, B:28:0x006d, B:30:0x0081, B:31:0x0085, B:33:0x008b, B:34:0x008f, B:38:0x0098, B:41:0x00a0, B:44:0x00a8, B:49:0x00b3, B:50:0x00b7, B:52:0x00c8, B:61:0x00d6, B:63:0x00dc, B:64:0x00e0, B:67:0x00ea, B:69:0x00f1, B:72:0x00f6, B:74:0x00fc, B:75:0x00fe, B:77:0x0102, B:82:0x010a, B:84:0x0110, B:86:0x0131, B:90:0x013b, B:91:0x014f, B:93:0x0155, B:96:0x015a, B:98:0x015e, B:99:0x0162, B:101:0x016e, B:103:0x0174, B:104:0x0177, B:66:0x00e6), top: B:109:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder.j2(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocalLifeGoodsShelvesViewHolder(View itemView, boolean z, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = liveGoodsShelvesViewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c4v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5p), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t5z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t53);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t52);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t51);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c52);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.umt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f11047m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = (FlashSaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ums);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2av_res_0x7f0ab82c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.r = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y6__res_0x7f0aa407);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.s = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._30s_res_0x7f0ac295);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.f11048t = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_t_res_0x7f0a852c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t63);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.v = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.w = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xuv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.x = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xus);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        this.y = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xut);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        this.z = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0if_res_0x7f0aacbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.A = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_c_res_0x7f0a2699);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ie_res_0x7f0aacba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.C = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ih_res_0x7f0aacbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.D = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_d_res_0x7f0a269a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.E = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ig_res_0x7f0aacbc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        this.F = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0io_res_0x7f0aacc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.G = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.H = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_l_res_0x7f0a3f42);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
        this.I = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "findViewById(...)");
        this.f11045J = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ce__res_0x7f0a1412);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "findViewById(...)");
        this.K = (ButtonBuy) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36;
        this.P = Boolean.FALSE;
        this.R = ShelfDefaultTabManager.LIZIZ();
        if (z) {
            itemView.addOnAttachStateChangeListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x084d A[Catch: Exception -> 0x0885, TryCatch #1 {Exception -> 0x0885, blocks: (B:457:0x084d, B:458:0x0870, B:454:0x0846), top: B:585:0x0846 }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0870 A[Catch: Exception -> 0x0885, TRY_LEAVE, TryCatch #1 {Exception -> 0x0885, blocks: (B:457:0x084d, B:458:0x0870, B:454:0x0846), top: B:585:0x0846 }] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0a6e  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0aaa  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0abe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r23, int r24, int r25, androidx.fragment.app.FragmentActivity r26, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r27, X.C1GS9 r28, java.lang.Boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 2754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder.h2(int, int, int, androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard, X.1GS9, java.lang.Boolean, boolean):void");
    }
}
