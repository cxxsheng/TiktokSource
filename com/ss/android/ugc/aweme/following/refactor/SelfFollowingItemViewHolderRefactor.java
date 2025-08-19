package com.ss.android.ugc.aweme.following.refactor;

import X.AbstractC19463610yd;
import X.C19460210y5;
import X.C19460710yA;
import X.C19460810yB;
import X.C19461410yH;
import X.C19461610yJ;
import X.C19461910yM;
import X.C19462310yQ;
import X.C19462610yT;
import X.C19463010yX;
import X.C19464110yi;
import X.C19464310yk;
import X.C19464710yo;
import X.C19464810yp;
import X.C19465710yy;
import X.C3192015n;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.following.experiment.SpecialFollowFixExperiment;
import com.ss.android.ugc.aweme.following.model.FollowingListFilterType;
import com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.UserNameCellBlock;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SelfFollowingItemViewHolderRefactor extends AbstractC19463610yd<User> {
    public final String e;
    public final SelfFollowingRelationViewModel f;
    public final ViewGroup g;
    public final Lazy h;
    public final TextView i;
    public final View j;
    public final MultiLabelView k;
    public User l;

    public final Map<String, Object> j2() {
        String str;
        Pair[] pairArr = new Pair[4];
        int i = 0;
        pairArr[0] = TuplesKt.to("logPb", this.f.dl1().LJIJI);
        if (this.f.r == 6) {
            i = 1;
        }
        pairArr[1] = TuplesKt.to("is_recent_update_order", Integer.valueOf(i));
        this.f.getClass();
        pairArr[2] = TuplesKt.to("need_hide_top_option", Boolean.FALSE);
        Integer value = this.f.B.getValue();
        int id = FollowingListFilterType.Ecom.getId();
        if (value != null && value.intValue() == id) {
            str = "following_101";
        } else {
            str = null;
        }
        pairArr[3] = TuplesKt.to("following_filter_subpage", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    @Override // X.AbstractC19463610yd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.profile.model.User r7 = r13.l
            if (r7 == 0) goto Leb
            boolean r0 = r7.isCache
            r10 = 0
            if (r0 != 0) goto L96
            long r3 = r7.roomId
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L96
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
        L15:
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel r0 = r13.f
            java.util.List r0 = r0.cl1()
            r6 = 0
            if (r0 == 0) goto L94
            java.util.Iterator r5 = r0.iterator()
            r4 = 0
        L23:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r1 = r5.next()
            int r2 = r4 + 1
            if (r4 >= 0) goto L34
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L34:
            boolean r0 = r1 instanceof X.AnonymousClass1106
            if (r0 == 0) goto L92
            X.1106 r1 = (X.AnonymousClass1106) r1
            if (r1 == 0) goto L92
            com.ss.android.ugc.aweme.profile.model.User r0 = r1.LIZIZ
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = r7.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L92
        L4c:
            int r2 = r4 + 1
            int r1 = r7.liveHighValue
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "item_order"
            r4.appendParam(r0, r2)
            java.lang.String r0 = "room_id"
            r4.appendParam(r0, r3)
            java.lang.String r0 = "is_live_high_value"
            r4.appendParam(r0, r1)
            java.lang.String r0 = "is_search_list"
            r4.appendParam(r0, r6)
            X.10yA<X.10yX> r0 = r13.d
            r0.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Map<java.lang.String, X.10y7<T extends X.10yX, ? extends X.10xs>> r0 = r0.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r1 = r0.iterator()
        L7e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r1.next()
            X.10y7 r0 = (X.AbstractC19460410y7) r0
            java.util.ArrayList r0 = r0.LIZJ()
            r5.addAll(r0)
            goto L7e
        L92:
            r4 = r2
            goto L23
        L94:
            r4 = -1
            goto L4c
        L96:
            r3 = r10
            goto L15
        L99:
            java.lang.String r0 = "others"
            r5.add(r0)
            int r3 = r5.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        La7:
            if (r6 >= r3) goto Lc3
            java.lang.Object r1 = r5.get(r6)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            r2.append(r1)
            int r0 = r3 + (-1)
            if (r6 == r0) goto Lc0
            java.lang.String r0 = ","
            r2.append(r0)
        Lc0:
            int r6 = r6 + 1
            goto La7
        Lc3:
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "show_area"
            r4.appendParam(r0, r1)
            java.util.Map r12 = r4.builder()
            java.util.Map<java.lang.Integer, java.lang.String> r0 = X.C19460310y6.LIZ
            java.lang.String r8 = "following"
            java.lang.String r9 = r13.e
            X.10yA<X.10yX> r0 = r13.d
            X.10yD r0 = r0.LIZLLL
            X.10yC r0 = r0.LIZ()
            if (r0 == 0) goto Le7
            kotlin.Pair<java.lang.Boolean, java.lang.String> r10 = r0.LJ
        Le7:
            r11 = 1
            X.C19460310y6.LJIJI(r7, r8, r9, r10, r11, r12)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.refactor.SelfFollowingItemViewHolderRefactor.i2():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowingItemViewHolderRefactor(View view, Fragment fragment, String previousPage, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter, boolean z, MoreOptionManager optionManager) {
        super(view, fragment, new C19460210y5("following", previousPage, z), adapter);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(optionManager, "optionManager");
        this.e = previousPage;
        this.f = (SelfFollowingRelationViewModel) ViewModelProviders.of(fragment).get(SelfFollowingRelationViewModel.class);
        final ViewGroup rootView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_layout);
        this.g = rootView;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 283));
        this.h = lazy;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3t);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0er_res_0x7f0aac23);
        this.k = (MultiLabelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jfi);
        C19460710yA<C19463010yX> c19460710yA = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C19464110yi c19464110yi = new C19464110yi();
        boolean z2 = C3192015n.LIZ;
        boolean z3 = !z2;
        c19464110yi.LIZIZ = z3;
        c19464110yi.LIZJ = z3;
        c19464110yi.LJ = new ALambdaS869S0100000_38(this, 282);
        c19464110yi.LJFF = true;
        C19460710yA.LIZIZ(c19460710yA, new AvatarCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c19464110yi, null));
        C19460710yA<C19463010yX> c19460710yA2 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0er_res_0x7f0aac23);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        C19460810yB c19460810yB = new C19460810yB();
        c19460810yB.LIZLLL = "following";
        c19460810yB.LIZJ = true;
        c19460810yB.LJII = SpecialFollowFixExperiment.LIZ();
        C19460710yA.LIZIZ(c19460710yA2, new UserNameCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, c19460810yB));
        C19460710yA<C19463010yX> c19460710yA3 = this.d;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        final C19464710yo c19464710yo = new C19464710yo();
        c19464710yo.LIZ = UserActiveFetchScene.FOLLOWING_LIST_PULL;
        C19460710yA.LIZIZ(c19460710yA3, new ActiveStatusCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c19464710yo) { // from class: X.10yg
            @Override // com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock
            public final void LJIIIZ() {
                User user;
                T t2 = this.LJII;
                if (t2 != 0 && (user = t2.LIZ) != null) {
                    if (user.isCache || user.roomId > 0) {
                        this.LJIIIZ.setVisibility(8);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c19464710yo);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view");
                Intrinsics.checkNotNullParameter(c19464710yo, "config");
            }
        });
        C19460710yA<C19463010yX> c19460710yA4 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fwn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        C19461610yJ c19461610yJ = new C19461610yJ();
        c19461610yJ.LIZ = true;
        C19460710yA.LIZIZ(c19460710yA4, new C19461410yH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, c19461610yJ));
        if (!z2) {
            C19460710yA<C19463010yX> c19460710yA5 = this.d;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jfi);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            C19464310yk c19464310yk = new C19464310yk();
            c19464310yk.LJII = 0.5d;
            c19464310yk.LJIIIIZZ = 0.5d;
            c19464310yk.LJIIL = 4.0d;
            C19460710yA.LIZIZ(c19460710yA5, new MultiIconLabelCellBlock((MultiLabelView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, c19464310yk));
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k7k);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
            }
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clg);
        if (viewStub != null) {
            viewStub.inflate();
        }
        C19460710yA<C19463010yX> c19460710yA6 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        C19462310yQ c19462310yQ = new C19462310yQ();
        c19462310yQ.LIZ = 34;
        c19462310yQ.LIZIZ = 31;
        c19462310yQ.LIZJ = 3401;
        c19462310yQ.LIZLLL = 10;
        C19460710yA.LIZIZ(c19460710yA6, new FollowButtonCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, c19462310yQ));
        C19460710yA<C19463010yX> c19460710yA7 = this.d;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        final C19461910yM c19461910yM = new C19461910yM();
        C19460710yA.LIZIZ(c19460710yA7, new BackGroundCellBlock(rootView, c19461910yM) { // from class: X.10yL
            public SelfFollowingRelationViewModel LJIIJJI;

            @Override // com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock, X.AbstractC19460410y7
            public final void LJ() {
                LifecycleOwner lifecycleOwner = this.LIZLLL;
                if (lifecycleOwner != null) {
                    this.LJIIJJI = (SelfFollowingRelationViewModel) ViewModelProviders.of((Fragment) lifecycleOwner).get(SelfFollowingRelationViewModel.class);
                }
                super.LJ();
            }

            @Override // com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock, X.AbstractC19460410y7
            public final void LIZIZ(C19463010yX data) {
                boolean isTop;
                Drawable drawable;
                HashMap<String, Boolean> map;
                Intrinsics.checkNotNullParameter(data, "data");
                super.LIZIZ(data);
                User user = data.LIZ;
                boolean z4 = true;
                if (C1115400f1T.LIZIZ()) {
                    if (user.specialFollowStatus != 1 && !user.getIsTop()) {
                        isTop = false;
                    } else {
                        isTop = true;
                    }
                } else {
                    isTop = user.getIsTop();
                }
                SelfFollowingRelationViewModel selfFollowingRelationViewModel = this.LJIIJJI;
                if (selfFollowingRelationViewModel == null || (map = selfFollowingRelationViewModel.dl1().LJJIIJ) == null || !map.containsKey(user.getUid())) {
                    z4 = isTop;
                }
                View view2 = this.LIZ;
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (z4) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
                    drawable = gradientDrawable;
                } else {
                    drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082001);
                }
                view2.setBackground(drawable);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(rootView, c19461910yM, null);
                Intrinsics.checkNotNullParameter(rootView, "view");
                Intrinsics.checkNotNullParameter(c19461910yM, "config");
            }
        });
        C19460710yA<C19463010yX> c19460710yA8 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wcl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        C19464810yp c19464810yp = new C19464810yp();
        c19464810yp.LIZ = optionManager;
        C19460710yA.LIZIZ(c19460710yA8, new C19462610yT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, c19464810yp));
        if (C19465710yy.LIZ()) {
            Context context = view.getContext();
            if ((context instanceof FragmentActivity) && context != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) lazy.getValue(), new View.OnTouchListener() { // from class: X.10yn
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        Keva keva = C111Q.LIZ;
                        return C111Q.LJIIIIZZ;
                    }
                });
            }
        }
    }
}
