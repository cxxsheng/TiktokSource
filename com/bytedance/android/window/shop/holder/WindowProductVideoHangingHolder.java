package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C596250NKa;
import X.C608990Nnq;
import X.C609210NoC;
import X.C611270NrW;
import X.C611280NrX;
import X.C611310Nra;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C612210Nt2;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.title.ECWindowProductCardTitleElementDefaultPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHangingVideoElementPresenter;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;
import com.bytedance.android.window.shop.home.WindowEventContext;
import com.bytedance.android.window.shop.home.tab.event.WindowProductHangingVideoCardEvent;
import com.bytedance.android.window.shop.product.presenter.group.ECWindowNoEventProductGroupPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class WindowProductVideoHangingHolder extends C0NOU<C611310Nra> implements InterfaceC611420Nrl {
    public final C611280NrX A;
    public final ECWindowHangingVideoElementPresenter B;
    public final WindowLayoutType w;
    public final C611380Nrh x;
    public final ECWindowNoEventProductGroupPresenter y;
    public final C611270NrW z;

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        this.x.LIZLLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        this.x.LJJIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        this.x.LJJJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        this.x.getClass();
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        this.x.LJJLIIIJILLIZJL();
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.x.LJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        return this.x.LLF();
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.x.g0(c611450Nro);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        return this.x.isPlaying();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return this.x.s();
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        this.x.stopPlay();
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        this.x.getClass();
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZLLL(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LIZJ(c611380Nrh);
    }

    @Override // X.C0NL6
    public final boolean o2() {
        if (this.w == WindowLayoutType.SINGLECOLUMN) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        C611440Nrn.LJ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        C611380Nrh c611380Nrh = this.x;
        c611380Nrh.getClass();
        return C611440Nrn.LJFF(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        return this.B.LJJJJIZL(visibleArea);
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C612210Nt2 c612210Nt2 = new C612210Nt2();
        c612210Nt2.LIZIZ(this.y, AFLambdaS368S0000000_14.get$arr$(201));
        c612210Nt2.LIZIZ(this.B, AFLambdaS368S0000000_14.get$arr$(202));
        c612210Nt2.LIZIZ(this.z, AFLambdaS368S0000000_14.get$arr$(203));
        c612210Nt2.LIZ(this.A);
        return c612210Nt2;
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() % 2;
        Double dValueOf = Double.valueOf(4.5d);
        if (spanIndex == 1) {
            return new Rect(C596250NKa.LIZ(dValueOf), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(9));
        }
        return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(dValueOf), C596250NKa.LIZ(9));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0NrW] */
    public WindowProductVideoHangingHolder(final Fragment fragment, final WindowLayoutType windowLayoutType) {
        int i;
        boolean z;
        C611380Nrh c611380Nrh = new C611380Nrh();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ShoppingAsyncInflater shoppingAsyncInflater = companion.get(contextRequireContext);
        WindowLayoutType windowLayoutType2 = WindowLayoutType.SINGLECOLUMN;
        if (windowLayoutType == windowLayoutType2) {
            i = R.layout.__res_0x7f0d0e80;
        } else {
            i = R.layout.__res_0x7f0d0e7f;
        }
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(shoppingAsyncInflater, i, null, false, 4, null));
        this.w = windowLayoutType;
        this.x = c611380Nrh;
        if (windowLayoutType == WindowLayoutType.DOUBLECOLUMN) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y7z)).setTypeface(Typeface.DEFAULT_BOLD);
        }
        ECWindowNoEventProductGroupPresenter eCWindowNoEventProductGroupPresenter = new ECWindowNoEventProductGroupPresenter(fragment, windowLayoutType2);
        eCWindowNoEventProductGroupPresenter.LLJJL(new C609210NoC(fragment));
        eCWindowNoEventProductGroupPresenter.LLJJL(new ECWindowProductCardTitleElementDefaultPresenter(fragment) { // from class: X.0NnP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.bytedance.android.ec.window.base.product.presenter.element.title.ECWindowProductCardTitleElementDefaultPresenter
            public final String LLJLIL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                String str = item.e;
                if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                    return str;
                }
                return item.d;
            }
        });
        eCWindowNoEventProductGroupPresenter.LLJJL(new C608990Nnq(fragment));
        if (windowLayoutType == windowLayoutType2) {
            eCWindowNoEventProductGroupPresenter.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
        }
        this.y = eCWindowNoEventProductGroupPresenter;
        this.z = new ECWindowHolderBasePresenter(windowLayoutType) { // from class: X.0NrW
            public final WindowLayoutType c;

            {
                this.c = windowLayoutType;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                AbstractC611300NrZ abstractC611300NrZ;
                String firstText;
                String str;
                List<ECRitTag> listLIZJ;
                ECRitTag eCRitTag;
                String str2;
                ECRitTag eCRitTagLIZ;
                if ((qModel instanceof C611310Nra) && (abstractC611300NrZ = (AbstractC611300NrZ) qModel) != null) {
                    String str3 = "";
                    if (this.c == WindowLayoutType.SINGLECOLUMN) {
                        TextView textView = (TextView) getQuery().find(R.id.hc5).view();
                        C613200Nud c613200Nud = abstractC611300NrZ.j;
                        if (c613200Nud == null || (str2 = c613200Nud.d) == null) {
                            str2 = "";
                        }
                        textView.setText(str2);
                        WindowV2ProductItemVO windowV2ProductItemVO = abstractC611300NrZ.k;
                        TextView textView2 = (TextView) getQuery().find(R.id.y7r).view();
                        if (windowV2ProductItemVO != null && (eCRitTagLIZ = windowV2ProductItemVO.LIZ(new List[]{windowV2ProductItemVO.LIZJ(), windowV2ProductItemVO.LIZIZ()}, true)) != null) {
                            String firstText2 = eCRitTagLIZ.getFirstText();
                            if (firstText2 == null) {
                                firstText2 = "";
                            }
                            textView2.setText(firstText2);
                            textView2.setVisibility(0);
                        } else {
                            textView2.setVisibility(8);
                        }
                    }
                    if (this.c == WindowLayoutType.DOUBLECOLUMN) {
                        WindowV2ProductItemVO windowV2ProductItemVO2 = abstractC611300NrZ.k;
                        if (windowV2ProductItemVO2 == null || (listLIZJ = windowV2ProductItemVO2.LIZJ()) == null || (eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) == null || (firstText = eCRitTag.getFirstText()) == null) {
                            firstText = "";
                        }
                        if (!StringsKt__StringsKt.isBlank(firstText)) {
                            str3 = firstText;
                        } else {
                            C613200Nud c613200Nud2 = abstractC611300NrZ.j;
                            if (c613200Nud2 != null && (str = c613200Nud2.d) != null && (!StringsKt__StringsKt.isBlank(str))) {
                                str3 = str;
                            }
                        }
                        ((TextView) getQuery().find(R.id.hc5).view()).setText(str3);
                    }
                }
            }
        };
        this.A = new C611280NrX(this, fragment);
        if (windowLayoutType == windowLayoutType2) {
            z = true;
        } else {
            z = false;
        }
        this.B = new ECWindowHangingVideoElementPresenter(c611380Nrh, z);
    }

    public static void t2(String str, C611310Nra c611310Nra, WindowEventContext windowEventContext) {
        if (c611310Nra == null) {
            return;
        }
        WindowProductHangingVideoCardEvent windowProductHangingVideoCardEvent = new WindowProductHangingVideoCardEvent(str);
        windowProductHangingVideoCardEvent.fillWith(c611310Nra);
        windowProductHangingVideoCardEvent.with(windowEventContext);
        windowProductHangingVideoCardEvent.post(null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void s2(X.C611310Nra r9, boolean r10, com.bytedance.android.window.shop.home.tab.BaseTabViewModel r11, com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r12, androidx.fragment.app.Fragment r13) {
        /*
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L90
            com.bytedance.android.shopping.api.host.IECWindowHostFeedService r4 = r0.getIECWindowHostFeedService()
            if (r4 == 0) goto L90
            r3 = 0
            if (r9 == 0) goto L9d
            com.bytedance.android.shopping.api.window.AwemeInfo r1 = r9.LIZLLL()
            if (r1 == 0) goto L9d
            X.0Nrb r2 = r11.c
            java.util.LinkedHashSet<com.bytedance.android.shopping.api.window.AwemeInfo> r0 = r2.LIZIZ
            int r1 = kotlin.collections.CollectionsKt.indexOf(r0, r1)
            if (r1 > 0) goto L96
            java.util.LinkedHashSet<com.bytedance.android.shopping.api.window.AwemeInfo> r0 = r2.LIZIZ
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r0)
        L2b:
            if (r10 != 0) goto L91
            if (r9 == 0) goto L94
            boolean r1 = r9.l
            r0 = 1
            if (r1 != r0) goto L94
        L34:
            com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r0 = r9.k
            if (r0 == 0) goto L94
            java.lang.String r7 = r0.a
        L3a:
            com.bytedance.android.shopping.api.window.ProductDetailParam$Companion r6 = com.bytedance.android.shopping.api.window.ProductDetailParam.Companion
            com.bytedance.android.window.shop.home.ECWindowParam r0 = r12.i
            java.lang.String r8 = r0.getSearchParams()
            android.view.View r0 = r13.getView()
            if (r0 == 0) goto L79
            android.content.Context r0 = r0.getContext()
            android.app.Activity r0 = com.bytedance.android.ec.core.utils.ECUIExtensionsKt.findActivity(r0)
            if (r0 == 0) goto L79
            org.json.JSONObject r2 = X.C608470Nn0.LIZJ(r0)
            if (r2 == 0) goto L79
            if (r9 == 0) goto L70
            com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r0 = r9.k
            if (r0 == 0) goto L70
            X.0Nj9 r1 = r0.C
            if (r1 == 0) goto L70
            X.0Ni4<java.lang.Integer> r0 = X.C608240Nmd.LJFF
            java.lang.Object r0 = r1.LIZ(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L70
            java.lang.String r3 = r0.toString()
        L70:
            java.lang.String r0 = "window_item_type"
            r2.put(r0, r3)
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
        L79:
            com.bytedance.android.shopping.api.window.ProductDetailParam r3 = r6.create(r7, r8, r3)
            android.content.Context r2 = r13.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0Nre r1 = new X.0Nre
            X.0Nrb r0 = r11.c
            r1.<init>(r0, r5)
            r4.startHangingVideoAwemeFeed(r2, r13, r1, r3)
        L90:
            return
        L91:
            if (r9 == 0) goto L94
            goto L34
        L94:
            r7 = r3
            goto L3a
        L96:
            java.util.LinkedHashSet<com.bytedance.android.shopping.api.window.AwemeInfo> r0 = r2.LIZIZ
            java.util.List r5 = kotlin.collections.CollectionsKt.drop(r0, r1)
            goto L2b
        L9d:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.holder.WindowProductVideoHangingHolder.s2(X.0Nra, boolean, com.bytedance.android.window.shop.home.tab.BaseTabViewModel, com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel, androidx.fragment.app.Fragment):void");
    }
}
