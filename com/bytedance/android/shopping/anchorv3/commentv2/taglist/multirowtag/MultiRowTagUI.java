package com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag;

import X.AbstractC616150NzO;
import X.C15PC;
import X.C15PS;
import X.C15PZ;
import X.C15Q7;
import X.C20557215Pj;
import X.C20558715Py;
import X.C20558815Pz;
import X.C2399551Ipq;
import X.InterfaceC616160NzP;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI;
import com.bytedance.android.shopping.widget.flow.TagFlowLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class MultiRowTagUI extends BaseCommentUI<C20558815Pz, C20558715Py> implements C15PZ {
    public AppBarLayout j;
    public TagFlowLayout k;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(67));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7018m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(107));
    public final int n = 6;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 43));
    public C15Q7 p;

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C20558815Pz(null);
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        AppBarLayout appBarLayout;
        super.onCreate();
        View view = this.d;
        TagFlowLayout tagFlowLayout = null;
        if (view != null) {
            appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z);
        } else {
            appBarLayout = null;
        }
        this.j = appBarLayout;
        View view2 = this.d;
        if (view2 != null) {
            tagFlowLayout = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u7x);
        }
        this.k = tagFlowLayout;
        if (tagFlowLayout != null) {
            C2399551Ipq.LIZIZ.setViewGroupNoZoom(tagFlowLayout, 2);
        }
        AppBarLayout appBarLayout2 = this.j;
        if (appBarLayout2 != null) {
            appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.15Q2
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                    int height;
                    AppBarLayout appBarLayout4 = this.a.j;
                    if (appBarLayout4 != null) {
                        height = appBarLayout4.getHeight();
                    } else {
                        height = 0;
                    }
                    MultiRowTagUI multiRowTagUI = this.a;
                    if (i <= (-(height - multiRowTagUI.n))) {
                        Iterator it = ((List) multiRowTagUI.f7018m.getValue()).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC20557315Pk) it.next()).LIZ(false);
                        }
                    } else {
                        Iterator it2 = ((List) multiRowTagUI.f7018m.getValue()).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC20557315Pk) it2.next()).LIZ(true);
                        }
                    }
                }
            });
        }
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20558815Pz) obj).LIZ;
            }
        }).observe(this, new AObjectS179S0100000_42(this, 37));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // X.C15PZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r17 = this;
            r3 = r17
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r0 = r3.f
            r2 = 0
            if (r0 == 0) goto L89
            X.15Q7 r5 = r0.LJIL()
            if (r5 == 0) goto L8a
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r0 = r5.LIZLLL
        Lf:
            r4 = 1
            r1 = 0
            if (r0 == 0) goto L6d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6d
            if (r5 == 0) goto L6d
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r0 = r5.LIZJ
            if (r0 == 0) goto L6d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6d
            kotlin.Lazy r0 = r3.o
            java.lang.Object r0 = r0.getValue()
            X.15PS r0 = (X.C15PS) r0
            if (r0 == 0) goto L32
            r0.LJJJJ(r4)
        L32:
            com.google.android.material.appbar.AppBarLayout r0 = r3.j
            if (r0 == 0) goto L39
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(r0)
        L39:
            com.google.android.material.appbar.AppBarLayout r0 = r3.j
            if (r0 == 0) goto L40
            r0.setExpanded(r4)
        L40:
            X.15Q7 r4 = r3.p
            if (r4 == 0) goto L6c
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r0 = r4.LIZLLL
            if (r0 == 0) goto L50
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L50
            java.util.List<com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem> r2 = r4.LIZJ
        L50:
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r4 = r4.LIZIZ
            if (r4 != 0) goto L69
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r4 = new com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem
            r5 = -1
            r15 = 0
            r7 = -1
            java.lang.String r9 = ""
            r10 = r9
            r11 = -2
            r13 = 1
            r14 = r9
            r4.<init>(r5, r7, r9, r10, r11, r13, r14, r15)
            r4.setStat(r1)
        L69:
            r3.LJJLIIIIJ(r2, r4)
        L6c:
            return
        L6d:
            kotlin.Lazy r0 = r3.o
            java.lang.Object r0 = r0.getValue()
            X.15PS r0 = (X.C15PS) r0
            if (r0 == 0) goto L7a
            r0.LJJJJ(r1)
        L7a:
            com.google.android.material.appbar.AppBarLayout r0 = r3.j
            if (r0 == 0) goto L81
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
        L81:
            com.google.android.material.appbar.AppBarLayout r0 = r3.j
            if (r0 == 0) goto L6c
            r0.setExpanded(r1)
            return
        L89:
            r5 = r2
        L8a:
            r0 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.taglist.multirowtag.MultiRowTagUI.LJ():void");
    }

    @Override // X.C15PZ
    public final void LJIIIIZZ(C20557215Pj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.f7018m.getValue()).add(listener);
    }

    public final void LJJLIIIIJ(final List<StatTagItem> list, final StatTagItem statTagItem) {
        if (list != null && !list.isEmpty()) {
            C15PS c15ps = (C15PS) this.o.getValue();
            if (c15ps != null) {
                c15ps.LJJJJ(true);
            }
            AppBarLayout appBarLayout = this.j;
            if (appBarLayout != null) {
                ExtensionsKt.visible(appBarLayout);
            }
            AppBarLayout appBarLayout2 = this.j;
            if (appBarLayout2 != null) {
                appBarLayout2.setExpanded(true);
            }
            final Context context = this.e;
            if (context != null) {
                ((List) this.l.getValue()).clear();
                TagFlowLayout tagFlowLayout = this.k;
                if (tagFlowLayout != null) {
                    tagFlowLayout.setAdapter(new AbstractC616150NzO<StatTagItem>(list) { // from class: X.15Q3
                        @Override // X.AbstractC616150NzO
                        public final View LIZ(C10813044q parent, Object obj) {
                            StatTagItem t2 = (StatTagItem) obj;
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(t2, "t");
                            TextView textViewLIZIZ = C15PL.LIZIZ(context, t2, statTagItem);
                            ((List) this.l.getValue()).add(textViewLIZIZ);
                            return textViewLIZIZ;
                        }
                    });
                }
                TagFlowLayout tagFlowLayout2 = this.k;
                if (tagFlowLayout2 != null) {
                    tagFlowLayout2.setOnTagClickListener(new InterfaceC616160NzP() { // from class: X.15Pw
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC616160NzP
                        public final void LIZ(int i) {
                            StatTagItem statTagItem2;
                            List list2;
                            String strLJJJJIZL;
                            Map map;
                            C15Q7 c15q7LJIL;
                            Map<String, String> map2;
                            AbstractC616150NzO adapter;
                            CommentViewModelV2 commentViewModelV2LJI;
                            C15Q7 c15q7LJIL2;
                            StatTagItem statTagItem3;
                            CommentViewModelV2 commentViewModelV2LJI2;
                            StatTagItem statTagItem4 = list.get(i);
                            MultiRowTagUI multiRowTagUI = this;
                            StatTagItem statTagItem5 = statTagItem;
                            multiRowTagUI.getClass();
                            boolean z = false;
                            if (statTagItem4.getId() == statTagItem5.getId() && Intrinsics.areEqual(statTagItem4.getName(), statTagItem5.getName())) {
                                statTagItem2 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                                statTagItem2.setStat(false);
                            } else {
                                statTagItem2 = statTagItem4;
                            }
                            BaseCommentLogic baseCommentLogic = this.b;
                            List list3 = null;
                            if (baseCommentLogic != null && (commentViewModelV2LJI = baseCommentLogic.LJI()) != null && (c15q7LJIL2 = commentViewModelV2LJI.LJIL()) != null) {
                                c15q7LJIL2.LIZIZ = statTagItem2;
                                CommentViewModelV2 commentViewModelV2LJI3 = baseCommentLogic.LJI();
                                if (commentViewModelV2LJI3 != null) {
                                    commentViewModelV2LJI3.LJJJJL(c15q7LJIL2);
                                }
                                CommentViewModelV2 commentViewModelV2LJI4 = baseCommentLogic.LJI();
                                if (commentViewModelV2LJI4 != null && commentViewModelV2LJI4.f7013m && (commentViewModelV2LJI2 = baseCommentLogic.LJI()) != null) {
                                    commentViewModelV2LJI2.f7013m = false;
                                }
                                CommentViewModelV2 commentViewModelV2LJI5 = baseCommentLogic.LJI();
                                if (commentViewModelV2LJI5 != null) {
                                    CommentViewModelV2 commentViewModelV2LJI6 = baseCommentLogic.LJI();
                                    if (commentViewModelV2LJI6 == null || (statTagItem3 = commentViewModelV2LJI6.i) == null) {
                                        statTagItem3 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                                    }
                                    CommentRefreshFrom commentRefreshFrom = CommentRefreshFrom.TAG_CHANGED;
                                    CommentRefreshFrom.monitorInteractionStart$default(commentRefreshFrom, statTagItem2, false, 2, null);
                                    commentViewModelV2LJI5.LJJIIZI(statTagItem3, statTagItem2, false, commentRefreshFrom, null);
                                }
                            }
                            TagFlowLayout tagFlowLayout3 = this.k;
                            if (tagFlowLayout3 != null && (adapter = tagFlowLayout3.getAdapter()) != null) {
                                list2 = adapter.LIZ;
                            } else {
                                list2 = null;
                            }
                            if (list2 instanceof List) {
                                list3 = list2;
                            }
                            this.LJJLIIIIJ(list3, statTagItem2);
                            CommentViewModelV2 commentViewModelV2 = this.f;
                            if (commentViewModelV2 != null && (map2 = commentViewModelV2.q) != null && (!map2.isEmpty())) {
                                z = true;
                            }
                            MultiRowTagUI multiRowTagUI2 = this;
                            Context context2 = multiRowTagUI2.e;
                            CommentViewModelV2 commentViewModelV22 = multiRowTagUI2.f;
                            if (commentViewModelV22 == null || (strLJJJJIZL = commentViewModelV22.LJJJJIZL()) == null) {
                                strLJJJJIZL = "";
                            }
                            CommentViewModelV2 commentViewModelV23 = this.f;
                            if (commentViewModelV23 == null || (c15q7LJIL = commentViewModelV23.LJIL()) == null || (map = c15q7LJIL.LJII) == null) {
                                map = new HashMap();
                            }
                            C20557615Pn.LIZ(statTagItem4, i, context2, z, ProfileManager.VERSION, strLJJJJIZL, map);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        C15PS c15ps2 = (C15PS) this.o.getValue();
        if (c15ps2 != null) {
            c15ps2.LJJJJ(false);
        }
        AppBarLayout appBarLayout3 = this.j;
        if (appBarLayout3 != null) {
            ExtensionsKt.gone(appBarLayout3);
        }
        AppBarLayout appBarLayout4 = this.j;
        if (appBarLayout4 != null) {
            appBarLayout4.setExpanded(false);
        }
    }
}
