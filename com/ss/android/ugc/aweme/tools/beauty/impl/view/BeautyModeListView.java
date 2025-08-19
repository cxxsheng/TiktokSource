package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import X.C0LYB;
import X.C0MDR;
import X.C1369810ldo;
import X.C1393100mFN;
import X.C1393120mFP;
import X.C1394050mGu;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1393150mFS;
import Y.ACListenerS66S0100000_29;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS605S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public final class BeautyModeListView extends InternalBeautyListView {
    public final RelativeLayout LJIJ;
    public final StyleRecyclerView LJIJI;
    public final FrameLayout LJIJJ;
    public final StyleRecyclerView LJIJJLI;
    public final StyleTabLayout LJIL;
    public final RelativeLayout LJJ;
    public final FrameLayout LJJI;
    public final TextView LJJIFFI;
    public final RelativeLayout LJJII;
    public boolean LJJIII;
    public final Map<String, List<ComposerBeauty>> LJJIIJ;
    public final C1369810ldo LJJIIJZLJL;
    public final C1369810ldo LJJIIZ;

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView, X.InterfaceC1393460mFx
    public final C1369810ldo LJIIJ() {
        return this.LJJIIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView, X.InterfaceC1393460mFx
    public final C1369810ldo LJIILL() {
        return this.LJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView, X.InterfaceC1393460mFx
    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(this.LJ, C0MDR.LIZ, null, new BeautyModeListView$updateExclusiveData$1(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView, X.InterfaceC1393460mFx
    public final boolean LIZ() {
        ComposerBeauty composerBeauty = this.LJIILIIL;
        if (composerBeauty == null) {
            return false;
        }
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        InterfaceC1393150mFS interfaceC1393150mFS = (InterfaceC1393150mFS) c1393120mFP.LJ.LIZ(InterfaceC1393150mFS.class);
        if (interfaceC1393150mFS == null) {
            return false;
        }
        return interfaceC1393150mFS.LIZ(composerBeauty);
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView
    public final void LJIJJLI() {
        boolean z;
        C1393120mFP c1393120mFP = this.LIZLLL;
        if (this.LJIJJLI.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        c1393120mFP.LIZLLL(!z);
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView
    public final void LJJI() {
        this.LJIJ.setVisibility(0);
        this.LJIJI.setVisibility(0);
        this.LJIJJLI.setVisibility(4);
        this.LJJII.setVisibility(4);
        this.LJJIIZ.notifyDataSetChanged();
        LJIIZILJ(true);
        this.LJIILJJIL = false;
        InternalBeautyListView.LJIJJ(this, this.LJIIJJI, false, false, 22);
        C1394050mGu c1394050mGu = this.LIZLLL.LIZLLL;
        if (c1394050mGu != null) {
            InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIIZ(c1394050mGu.LIZIZ);
            }
            c1394050mGu.LIZIZ = null;
        }
    }

    public final void LJJII() {
        Iterator<ComposerBeauty> it = this.LJJIIJZLJL.d.iterator();
        while (it.hasNext()) {
            it.next().setSelected(false);
        }
        this.LIZLLL.LIZLLL(false);
        ComposerBeauty composerBeauty = this.LJIILIIL;
        if (composerBeauty != null) {
            this.LJJIIJZLJL.LLLLL(composerBeauty.getCategoryExtra().getCategoryId(), true);
        } else {
            this.LJJIIJZLJL.LLLLL("", true);
        }
        this.LJIILIIL = null;
        this.LJJIIJZLJL.notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView
    public final List<ComposerBeauty> LJIJ(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return (List) ((LinkedHashMap) this.LJJIIJ).get(categoryId);
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView
    public final void LJIJI(ComposerBeauty beautyBean) {
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        super.LJIJI(beautyBean);
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        c1393120mFP.LIZ.LJJJJI(beautyBean);
        C1393120mFP c1393120mFP2 = this.LIZLLL;
        c1393120mFP2.getClass();
        C1394050mGu c1394050mGu = c1393120mFP2.LIZLLL;
        if (c1394050mGu != null) {
            String selectedCategoryName = c1393120mFP2.LIZ.LJJIJL();
            Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
            InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIIIZZ(beautyBean, selectedCategoryName);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView, X.InterfaceC1393460mFx
    public final void LJIIIIZZ(List<BeautyCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        super.LJIIIIZZ(categories);
        Iterator<BeautyCategory> it = categories.iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : it.next().getBeautyList()) {
                if (composerBeauty.isBeautyMode()) {
                    this.LJJIIJ.put(composerBeauty.getCategoryExtra().getCategoryId(), composerBeauty.getChildList());
                }
            }
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.LIZ);
        linearLayoutManager.setOrientation(0);
        this.LJIJJLI.setLayoutManager(linearLayoutManager);
        this.LJIJJLI.setAdapter(this.LJJIIJZLJL);
        RecyclerView.ItemAnimator itemAnimator = this.LJIJJLI.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJI, new ACListenerS66S0100000_29(this, 51));
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView, X.InterfaceC1393460mFx
    public final void LIZLLL(BeautyCategory beautyCategory) {
        Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
        List<ComposerBeauty> beautyList = beautyCategory.getBeautyList();
        ComposerBeauty composerBeauty = null;
        if (C0LYB.LIZ(beautyCategory)) {
            C1369810ldo.LLLLJI(this.LJJIIJZLJL, beautyList, false, false, this.LIZLLL.LIZ.LIZ(), 6);
            this.LJJIIJZLJL.LLLLL("", this.LIZLLL.LIZ.LIZ());
            Iterator<ComposerBeauty> it = this.LJJIIJZLJL.d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ComposerBeauty next = it.next();
                if (next.getSelected()) {
                    composerBeauty = next;
                    break;
                }
            }
            ComposerBeauty composerBeauty2 = composerBeauty;
            if (composerBeauty2 != null) {
                this.LJIILIIL = composerBeauty2;
                this.LIZLLL.LIZLLL(false);
                this.LIZLLL.LJ(composerBeauty2, false);
                this.LIZLLL.LIZJ();
            }
            if (this.LJJIIJZLJL.l) {
                LJJII();
            }
            this.LJIJ.setVisibility(0);
            this.LJIJJLI.setVisibility(0);
            this.LJIJI.setVisibility(4);
            this.LJIL.setVisibility(0);
            this.LJJ.setVisibility(4);
            this.LJJIIJZLJL.notifyDataSetChanged();
            return;
        }
        C1369810ldo.LLLLJI(this.LJJIIZ, beautyList, false, false, false, 14);
        Iterator<ComposerBeauty> it2 = this.LJJIIZ.d.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ComposerBeauty next2 = it2.next();
            if (next2.getSelected()) {
                composerBeauty = next2;
                break;
            }
        }
        InternalBeautyListView.LJIJJ(this, composerBeauty, false, false, 30);
        this.LJIJ.setVisibility(0);
        this.LJIJJLI.setVisibility(4);
        this.LJIJI.setVisibility(0);
        this.LJJIIZ.notifyDataSetChanged();
        this.LJIILJJIL = false;
    }

    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView
    public final void LJIL(ComposerBeauty composerBeauty, String str) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        C1393120mFP c1393120mFP = this.LIZLLL;
        c1393120mFP.getClass();
        super.LJIL(composerBeauty, c1393120mFP.LIZ.LJJIIJ(composerBeauty));
        C1393120mFP c1393120mFP2 = this.LIZLLL;
        c1393120mFP2.getClass();
        c1393120mFP2.LIZ.LJIIL(composerBeauty);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0006 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIII(java.util.List<com.ss.android.ugc.aweme.beauty.ComposerBeauty> r6, com.ss.android.ugc.aweme.tools.beauty.impl.view.BeautyModeListView r7) {
        /*
            if (r6 == 0) goto La9
            java.util.Iterator r6 = r6.iterator()
        L6:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r5 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r5
            r2 = 1
            r5.setEnable(r2)
            boolean r0 = r5.isCollectionType()
            if (r0 != 0) goto L23
            r7.LJIILLIIL(r5)
            r7.LJJ(r5)
            goto L6
        L23:
            java.util.List r1 = r5.getChildList()
            r4 = 0
            if (r1 == 0) goto L49
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L49
            java.util.Iterator r1 = r1.iterator()
        L36:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            r0.setEnable(r2)
            r7.LJIILLIIL(r0)
            goto L36
        L49:
            java.util.List r0 = r5.getChildList()
            r3 = 0
            if (r0 == 0) goto L69
            java.util.Iterator r2 = r0.iterator()
        L54:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L54
            if (r1 != 0) goto L6f
        L69:
            r5.setEnable(r3)
            r7.LJJ(r5)
        L6f:
            java.util.List r0 = r5.getChildList()
            if (r0 == 0) goto L6
            java.util.Iterator r3 = r0.iterator()
        L79:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r1 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r1
            boolean r0 = r1.getEnable()
            if (r0 == 0) goto L79
            boolean r0 = r1.getSelected()
            if (r0 == 0) goto L79
            X.0mFP r0 = r7.LIZLLL
            r0.getClass()
            X.0mFb r0 = r0.LIZ
            boolean r0 = r0.LJIJJ(r1)
            if (r0 != 0) goto L79
            r4 = r2
        La0:
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r4 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r4
            if (r4 == 0) goto L6
            r7.LJJ(r4)
            goto L6
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.impl.view.BeautyModeListView.LJJIII(java.util.List, com.ss.android.ugc.aweme.tools.beauty.impl.view.BeautyModeListView):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautyModeListView(Context context, View parent, C1393100mFN viewConfig, C1393120mFP beautyListBusiness) {
        super(context, parent, viewConfig, beautyListBusiness);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(beautyListBusiness, "beautyListBusiness");
        this.LJIJ = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa__res_0x7f0a924f);
        this.LJIJI = (StyleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wmr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa8);
        this.LJIJJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ixa);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._1yx_res_0x7f0ab5ac);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wmq);
        StyleRecyclerView rvModeContent = (StyleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wms);
        this.LJIJJLI = rvModeContent;
        this.LJIL = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._0rj_res_0x7f0aae27);
        this.LJJ = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wcj);
        this.LJJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ixd);
        this.LJJIFFI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._1yy_res_0x7f0ab5ad);
        this.LJJII = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa_);
        this.LJJIIJ = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(rvModeContent, "rvModeContent");
        C1369810ldo c1369810ldo = new C1369810ldo(viewConfig, rvModeContent);
        c1369810ldo.e = new ALambdaS605S0200000_29(this, beautyListBusiness, 4);
        c1369810ldo.k = new ALambdaS605S0200000_29(this, beautyListBusiness, 5);
        c1369810ldo.f3281m = new ALambdaS913S0100000_29(beautyListBusiness, 579);
        this.LJJIIJZLJL = c1369810ldo;
        C1369810ldo c1369810ldo2 = this.LJIILLIIL;
        c1369810ldo2.j = new ALambdaS554S0200000_29(this, beautyListBusiness, 75);
        this.LJJIIZ = c1369810ldo2;
    }
}
