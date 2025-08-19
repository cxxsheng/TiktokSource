package com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag;

import X.AbstractC616150NzO;
import X.C15PC;
import X.C15PS;
import X.C15Q7;
import X.C20557815Pp;
import X.C20558015Pr;
import X.C20558615Px;
import X.C2399551Ipq;
import X.InterfaceC20556315Pa;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI;
import com.bytedance.android.shopping.widget.flow.TagFlowLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CommentTagUI extends BaseCommentUI<C20558015Pr, C20557815Pp> implements InterfaceC20556315Pa {
    public AppBarLayout j;
    public TagFlowLayout k;
    public TagFlowLayout l;
    public int p;
    public boolean q;
    public C15Q7 s;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7020m = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(69));
    public final List<StatTagItem> n = new ArrayList();
    public int o = -1;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 46));

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C20558015Pr(null);
    }

    public final void LJJLIIIIJ() {
        C15PS c15ps = (C15PS) this.r.getValue();
        if (c15ps != null) {
            c15ps.LJJJJ(false);
        }
        AppBarLayout appBarLayout = this.j;
        if (appBarLayout != null) {
            ExtensionsKt.gone(appBarLayout);
        }
        TagFlowLayout tagFlowLayout = this.l;
        if (tagFlowLayout != null) {
            ExtensionsKt.gone(tagFlowLayout);
        }
        TagFlowLayout tagFlowLayout2 = this.l;
        if (tagFlowLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tagFlowLayout2);
        }
        AppBarLayout appBarLayout2 = this.j;
        if (appBarLayout2 != null) {
            appBarLayout2.setExpanded(false);
        }
    }

    @Override // X.InterfaceC20556315Pa
    public final void LJ() {
        C15Q7 c15q7LJIL;
        List<StatTagItem> list;
        List<StatTagItem> list2;
        CommentViewModelV2 commentViewModelV2 = this.f;
        List<StatTagItem> list3 = null;
        if (commentViewModelV2 != null && (c15q7LJIL = commentViewModelV2.LJIL()) != null && (list = c15q7LJIL.LIZLLL) != null && !list.isEmpty() && c15q7LJIL != null && (list2 = c15q7LJIL.LIZJ) != null && !list2.isEmpty()) {
            C15PS c15ps = (C15PS) this.r.getValue();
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
            C15Q7 c15q7 = this.s;
            if (c15q7 != null) {
                List<StatTagItem> list4 = c15q7.LIZLLL;
                if (list4 != null && !list4.isEmpty()) {
                    list3 = c15q7.LIZJ;
                }
                StatTagItem statTagItem = c15q7.LIZIZ;
                if (statTagItem == null) {
                    statTagItem = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
                    statTagItem.setStat(false);
                }
                LJJLIIIJ(list3, statTagItem);
                return;
            }
            return;
        }
        LJJLIIIIJ();
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        AppBarLayout appBarLayout;
        TagFlowLayout tagFlowLayout;
        super.onCreate();
        View view = this.d;
        TagFlowLayout tagFlowLayout2 = null;
        if (view != null) {
            appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z);
        } else {
            appBarLayout = null;
        }
        this.j = appBarLayout;
        View view2 = this.d;
        if (view2 != null) {
            tagFlowLayout = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u7x);
        } else {
            tagFlowLayout = null;
        }
        this.k = tagFlowLayout;
        View view3 = this.d;
        if (view3 != null) {
            tagFlowLayout2 = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.y53);
        }
        this.l = tagFlowLayout2;
        TagFlowLayout tagFlowLayout3 = this.k;
        if (tagFlowLayout3 != null) {
            C2399551Ipq.LIZIZ.setViewGroupNoZoom(tagFlowLayout3, 2);
        }
        TagFlowLayout tagFlowLayout4 = this.l;
        if (tagFlowLayout4 != null) {
            C2399551Ipq.LIZIZ.setViewGroupNoZoom(tagFlowLayout4, 2);
        }
        AppBarLayout appBarLayout2 = this.j;
        if (appBarLayout2 != null) {
            appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.15Q9
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                    int iAbs = Math.abs(i);
                    CommentTagUI commentTagUI = this.a;
                    if (iAbs > commentTagUI.p) {
                        if (!commentTagUI.q) {
                            TagFlowLayout tagFlowLayout5 = commentTagUI.l;
                            if (tagFlowLayout5 != null) {
                                ExtensionsKt.visible(tagFlowLayout5);
                            }
                            this.a.q = true;
                            return;
                        }
                        return;
                    }
                    if (!commentTagUI.q) {
                        return;
                    }
                    TagFlowLayout tagFlowLayout6 = commentTagUI.l;
                    if (tagFlowLayout6 != null) {
                        ExtensionsKt.gone(tagFlowLayout6);
                    }
                    this.a.q = false;
                }
            });
        }
        LJJJJJ(this.c, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.taglist.tag.CommentTagUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20558015Pr) obj).LIZ;
            }
        }).observe(this, new AObjectS179S0100000_42(this, 41));
    }

    public final void LJJLIIIJ(final List<StatTagItem> list, final StatTagItem statTagItem) {
        if (list != null && !list.isEmpty()) {
            C15PS c15ps = (C15PS) this.r.getValue();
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
                ((List) this.f7020m.getValue()).clear();
                TagFlowLayout tagFlowLayout = this.k;
                if (tagFlowLayout != null) {
                    tagFlowLayout.setAdapter(new AbstractC616150NzO<StatTagItem>(list) { // from class: X.15Q4
                        @Override // X.AbstractC616150NzO
                        public final View LIZ(C10813044q parent, Object obj) {
                            StatTagItem t2 = (StatTagItem) obj;
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(t2, "t");
                            TextView textViewLIZIZ = C15PL.LIZIZ(context, t2, statTagItem);
                            ((List) this.f7020m.getValue()).add(textViewLIZIZ);
                            return textViewLIZIZ;
                        }
                    });
                }
                TagFlowLayout tagFlowLayout2 = this.k;
                if (tagFlowLayout2 != null) {
                    tagFlowLayout2.setOnTagClickListener(new C20558615Px(list, this, statTagItem, false, tagFlowLayout2));
                }
            }
            TagFlowLayout tagFlowLayout3 = this.k;
            if (tagFlowLayout3 != null) {
                TimonTransmit.android_view_View_post(tagFlowLayout3, new Runnable() { // from class: X.15Q0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue;
                        List<Integer> lineHeight;
                        Integer num;
                        List<List<View>> allViews;
                        List<View> list2;
                        TextView textView;
                        CharSequence text;
                        CommentTagUI commentTagUI = this.a;
                        List<StatTagItem> list3 = list;
                        final StatTagItem statTagItem2 = statTagItem;
                        final Context context2 = commentTagUI.e;
                        if (context2 != null) {
                            if (statTagItem2.getId() == -1) {
                                commentTagUI.o = -1;
                                ((ArrayList) commentTagUI.n).clear();
                                TagFlowLayout tagFlowLayout4 = commentTagUI.l;
                                if (tagFlowLayout4 != null) {
                                    ExtensionsKt.gone(tagFlowLayout4);
                                }
                                TagFlowLayout tagFlowLayout5 = commentTagUI.l;
                                if (tagFlowLayout5 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tagFlowLayout5);
                                    return;
                                }
                                return;
                            }
                            for (Object obj : list3) {
                                if (C15PL.LIZJ((StatTagItem) obj, statTagItem2)) {
                                    if (obj == null) {
                                        return;
                                    }
                                    int iIndexOf = list3.indexOf(obj) / 3;
                                    if (iIndexOf != commentTagUI.o) {
                                        TagFlowLayout tagFlowLayout6 = commentTagUI.l;
                                        if (tagFlowLayout6 != null) {
                                            ExtensionsKt.gone(tagFlowLayout6);
                                        }
                                        ((ArrayList) commentTagUI.n).clear();
                                        ArrayList arrayList = new ArrayList();
                                        TagFlowLayout tagFlowLayout7 = commentTagUI.k;
                                        if (tagFlowLayout7 != null && (allViews = tagFlowLayout7.getAllViews()) != null && (list2 = (List) CollectionsKt___CollectionsKt.getOrNull(allViews, iIndexOf)) != null) {
                                            for (View view : list2) {
                                                Intrinsics.checkNotNull(view);
                                                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ViewKt.getChildren(view));
                                                if ((objFirstOrNull instanceof TextView) && (textView = (TextView) objFirstOrNull) != null && (text = textView.getText()) != null) {
                                                    arrayList.add(text);
                                                }
                                            }
                                        }
                                        int i = iIndexOf * 3;
                                        int size = arrayList.size() + i;
                                        if (i >= 0 && size <= list3.size()) {
                                            ((ArrayList) commentTagUI.n).addAll(list3.subList(i, size));
                                        }
                                        commentTagUI.o = iIndexOf;
                                        commentTagUI.p = 0;
                                        for (int i2 = 0; i2 < iIndexOf; i2++) {
                                            int i3 = commentTagUI.p;
                                            TagFlowLayout tagFlowLayout8 = commentTagUI.k;
                                            if (tagFlowLayout8 != null && (lineHeight = tagFlowLayout8.getLineHeight()) != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(lineHeight, i2)) != null) {
                                                iIntValue = num.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            commentTagUI.p = i3 + iIntValue;
                                        }
                                    }
                                    if (((ArrayList) commentTagUI.n).isEmpty()) {
                                        TagFlowLayout tagFlowLayout9 = commentTagUI.l;
                                        if (tagFlowLayout9 == null) {
                                            return;
                                        }
                                        ExtensionsKt.gone(tagFlowLayout9);
                                        return;
                                    }
                                    TagFlowLayout tagFlowLayout10 = commentTagUI.l;
                                    if (tagFlowLayout10 != null) {
                                        final List<StatTagItem> list4 = commentTagUI.n;
                                        tagFlowLayout10.setAdapter(new AbstractC616150NzO<StatTagItem>(list4) { // from class: X.15Q8
                                            @Override // X.AbstractC616150NzO
                                            public final View LIZ(C10813044q parent, Object obj2) {
                                                StatTagItem t2 = (StatTagItem) obj2;
                                                Intrinsics.checkNotNullParameter(parent, "parent");
                                                Intrinsics.checkNotNullParameter(t2, "t");
                                                return C15PL.LIZIZ(context2, t2, statTagItem2);
                                            }
                                        });
                                    }
                                    TagFlowLayout tagFlowLayout11 = commentTagUI.l;
                                    List<StatTagItem> list5 = commentTagUI.n;
                                    if (tagFlowLayout11 == null) {
                                        return;
                                    }
                                    tagFlowLayout11.setOnTagClickListener(new C20558615Px(list5, commentTagUI, statTagItem2, true, tagFlowLayout11));
                                    return;
                                }
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        LJJLIIIIJ();
    }
}
