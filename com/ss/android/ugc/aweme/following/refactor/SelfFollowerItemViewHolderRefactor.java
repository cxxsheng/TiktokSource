package com.ss.android.ugc.aweme.following.refactor;

import X.AbstractC19460410y7;
import X.AbstractC19463110yY;
import X.AbstractC19463610yd;
import X.C19362310iI;
import X.C19459010xt;
import X.C19460210y5;
import X.C19460310y6;
import X.C19460710yA;
import X.C19460810yB;
import X.C19461610yJ;
import X.C19461910yM;
import X.C19462310yQ;
import X.C19463010yX;
import X.C19464110yi;
import X.C19464310yk;
import X.C19464710yo;
import X.InterfaceC19299710Vs;
import X.InterfaceC19460610y9;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.following.experiment.FollowerListReplaceRemoveWithMoreAB;
import com.ss.android.ugc.aweme.following.refactor.SelfFollowerItemViewHolderRefactor;
import com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerMoreButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.UserNameCellBlock;
import com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SelfFollowerItemViewHolderRefactor extends AbstractC19463610yd<User> {
    public final String e;
    public final SelfFollowerRelationViewModel f;
    public final TextView g;
    public final View h;
    public final View i;
    public User j;
    public final Lazy k;
    public boolean l;

    @Override // X.AbstractC19463610yd
    public final void h2() {
        this.d.LJ();
    }

    public final Map<String, Object> j2() {
        int iIntValue;
        Pair[] pairArr = new Pair[2];
        Map<Integer, String> map = C19460310y6.LIZ;
        Map<Integer, String> map2 = C19460310y6.LIZ;
        Integer value = this.f.f10247t.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        pairArr[0] = TuplesKt.to("self_follower_tab_name", map2.get(Integer.valueOf(iIntValue)));
        pairArr[1] = TuplesKt.to("logPb", this.f.fl1().LJII);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void k2(boolean z) {
        if (z) {
            if (!this.l) {
                this.h.setVisibility(8);
                View view = this.i;
                view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f082001));
                this.l = true;
                return;
            }
            return;
        }
        this.h.setVisibility(0);
        View view2 = this.i;
        view2.setBackground(ContextCompat.getDrawable(view2.getContext(), R.drawable.__res_0x7f082026));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowerItemViewHolderRefactor(View view, LifecycleOwner lifecycleOwner, String previousPage, SelfFollowerListAdapter adapter, boolean z) {
        AbstractC19460410y7 selfFollowerRemoveButtonCellBlock;
        super(view, lifecycleOwner, new C19460210y5("fans", previousPage, z), adapter);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.e = previousPage;
        this.f = (SelfFollowerRelationViewModel) ViewModelProviders.of((Fragment) lifecycleOwner).get(SelfFollowerRelationViewModel.class);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t__res_0x7f0ac191);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(lifecycleOwner, this, 55));
        this.k = lazy;
        C19460710yA<C19463010yX> c19460710yA = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C19464110yi c19464110yi = new C19464110yi();
        c19464110yi.LIZIZ = false;
        c19464110yi.LIZJ = true;
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter2 = this.c;
        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
        c19464110yi.LIZLLL = ((AbstractC19463110yY) adapter2).A;
        C19460710yA.LIZIZ(c19460710yA, new AvatarCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c19464110yi, new InterfaceC19460610y9() { // from class: X.10ym
            @Override // X.InterfaceC19460610y9
            public final void LIZ() {
                String uid;
                List<String> list;
                SelfFollowerItemViewHolderRefactor selfFollowerItemViewHolderRefactor = this.LIZ;
                selfFollowerItemViewHolderRefactor.k2(true);
                User user = selfFollowerItemViewHolderRefactor.j;
                if (user != null && (uid = user.getUid()) != null && (list = selfFollowerItemViewHolderRefactor.f.r) != null) {
                    ((ArrayList) list).add(uid);
                }
            }
        }));
        C19460710yA<C19463010yX> c19460710yA2 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0er_res_0x7f0aac23);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        C19460810yB c19460810yB = new C19460810yB();
        c19460810yB.LIZLLL = "fans";
        c19460810yB.LIZJ = true;
        C19460710yA.LIZIZ(c19460710yA2, new UserNameCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, c19460810yB));
        C19460710yA<C19463010yX> c19460710yA3 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.je5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        C19464310yk c19464310yk = new C19464310yk();
        c19464310yk.LIZ = true;
        c19464310yk.LIZIZ = R.drawable.__res_0x7f082011;
        c19464310yk.LIZJ = R.drawable.__res_0x7f082013;
        c19464310yk.LIZLLL = R.drawable.__res_0x7f08200f;
        c19464310yk.LJIIJ = 16.0d;
        c19464310yk.LJIIJJI = 4.0d;
        C19460710yA.LIZIZ(c19460710yA3, new MultiIconLabelCellBlock((MultiLabelView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, c19464310yk));
        C19460710yA<C19463010yX> c19460710yA4 = this.d;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        final C19464710yo c19464710yo = new C19464710yo();
        c19464710yo.LIZ = UserActiveFetchScene.FOLLOWER_LIST_PULL;
        C19460710yA.LIZIZ(c19460710yA4, new ActiveStatusCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, c19464710yo) { // from class: X.10yj
            @Override // com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock
            public final void LJIIIZ() {
                User user;
                T t2 = this.LJII;
                if (t2 != 0 && (user = t2.LIZ) != null && user.isLive()) {
                    this.LJIIIZ.setVisibility(8);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, c19464710yo);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "view");
                Intrinsics.checkNotNullParameter(c19464710yo, "config");
            }
        });
        C19460710yA<C19463010yX> c19460710yA5 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        C19461610yJ c19461610yJ = new C19461610yJ();
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter3 = this.c;
        Intrinsics.checkNotNull(adapter3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
        c19461610yJ.LIZIZ = ((AbstractC19463110yY) adapter3).A;
        c19461610yJ.LIZJ = new ALambdaS869S0100000_38(this, 281);
        C19460710yA.LIZIZ(c19460710yA5, new FollowerListUserLabelCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, c19461610yJ));
        C19460710yA<C19463010yX> c19460710yA6 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        C19462310yQ c19462310yQ = new C19462310yQ();
        c19462310yQ.LIZ = 9;
        c19462310yQ.LIZIZ = 31;
        c19462310yQ.LIZLLL = 26;
        c19462310yQ.LJ = true;
        c19462310yQ.LJFF = !C19362310iI.LIZIZ.LJIIIIZZ() || RelationService.INSTANCE.abService().LJIIJ();
        C19460710yA.LIZIZ(c19460710yA6, new FollowButtonCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, c19462310yQ));
        C19460710yA<C19463010yX> c19460710yA7 = this.d;
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._45__res_0x7f0ac9c1);
            if (viewStub != null && viewStub.inflate() != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wcl);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
                C19459010xt c19459010xt = new C19459010xt();
                c19459010xt.LIZ = (InterfaceC19299710Vs) lazy.getValue();
                selfFollowerRemoveButtonCellBlock = new SelfFollowerMoreButtonCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, c19459010xt);
                C19460710yA.LIZIZ(c19460710yA7, selfFollowerRemoveButtonCellBlock);
                C19460710yA<C19463010yX> c19460710yA8 = this.d;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                C19461910yM c19461910yM = new C19461910yM();
                RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter4 = this.c;
                Intrinsics.checkNotNull(adapter4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
                c19461910yM.LIZ = ((AbstractC19463110yY) adapter4).A;
                C19460710yA.LIZIZ(c19460710yA8, new BackGroundCellBlock(itemView, c19461910yM, new InterfaceC19460610y9() { // from class: X.10yl
                    @Override // X.InterfaceC19460610y9
                    public final void LIZ() {
                        String uid;
                        List<String> list;
                        SelfFollowerItemViewHolderRefactor selfFollowerItemViewHolderRefactor = this.LIZ;
                        selfFollowerItemViewHolderRefactor.k2(true);
                        User user = selfFollowerItemViewHolderRefactor.j;
                        if (user != null && (uid = user.getUid()) != null && (list = selfFollowerItemViewHolderRefactor.f.r) != null) {
                            ((ArrayList) list).add(uid);
                        }
                    }
                }));
            }
        } else {
            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._460_res_0x7f0ac9df);
            if (viewStub2 != null && viewStub2.inflate() != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vzf);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
                selfFollowerRemoveButtonCellBlock = new SelfFollowerRemoveButtonCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11);
                C19460710yA.LIZIZ(c19460710yA7, selfFollowerRemoveButtonCellBlock);
                C19460710yA<C19463010yX> c19460710yA82 = this.d;
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                C19461910yM c19461910yM2 = new C19461910yM();
                RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter42 = this.c;
                Intrinsics.checkNotNull(adapter42, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
                c19461910yM2.LIZ = ((AbstractC19463110yY) adapter42).A;
                C19460710yA.LIZIZ(c19460710yA82, new BackGroundCellBlock(itemView2, c19461910yM2, new InterfaceC19460610y9() { // from class: X.10yl
                    @Override // X.InterfaceC19460610y9
                    public final void LIZ() {
                        String uid;
                        List<String> list;
                        SelfFollowerItemViewHolderRefactor selfFollowerItemViewHolderRefactor = this.LIZ;
                        selfFollowerItemViewHolderRefactor.k2(true);
                        User user = selfFollowerItemViewHolderRefactor.j;
                        if (user != null && (uid = user.getUid()) != null && (list = selfFollowerItemViewHolderRefactor.f.r) != null) {
                            ((ArrayList) list).add(uid);
                        }
                    }
                }));
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(SkinResourceManager.INSTANCE.getDotBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), R.drawable.__res_0x7f08200c));
    }
}
