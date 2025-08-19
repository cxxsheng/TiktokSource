package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop;

import X.C0QVZ;
import X.C1373670lk2;
import X.C768010Txk;
import X.C768020Txl;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class CropEditPanelScene extends UIScene<C768020Txl, C768010Txk> {
    public RecyclerView a;
    public RecyclerView b;
    public C0QVZ c;
    public View d;
    public ImageView e;
    public ImageView f;
    public ImageView g;

    public final void LLJJIJIIJIL() {
        List<InfiniClipOriginalData> list;
        String str;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        C0QVZ c0qvz = this.c;
        if (c0qvz != null && (list = c0qvz.b) != null && (str = c0qvz.c) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(((InfiniClipOriginalData) it.next()).getClipUUID());
            }
            int iIndexOf = arrayList.indexOf(str);
            if (iIndexOf < 0) {
                return;
            }
            RecyclerView recyclerView2 = this.b;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if ((iFindFirstVisibleItemPosition > iIndexOf || iIndexOf > iFindLastVisibleItemPosition) && (recyclerView = this.b) != null) {
                    recyclerView.smoothScrollToPosition(iIndexOf);
                }
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768020Txl) obj).LIZIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 833), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C768020Txl) obj).LIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 834), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768020Txl) obj).LIZJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 835), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768020Txl) obj).LIZLLL);
            }
        }, null, new ALambdaS902S0100000_18(this, 836), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768020Txl) obj).LJFF);
            }
        }, null, new ALambdaS902S0100000_18(this, 829), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768020Txl) obj).LJI;
            }
        }, null, new ALambdaS886S0100000_2(this, 408), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768020Txl) obj).LJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 830), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768020Txl) obj).LJIIIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 831), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene.onActivityCreated.17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768020Txl) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 832), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.vfa);
        this.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(new UnifyCropItemAdapter(getUiStates().getState().LJII, new ALambdaS955S0100000_18(this, 45)));
            recyclerView.setLayoutManager(new LinearLayoutManager(requireSceneContext(), 0, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05cA
                public boolean a = true;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDrawOver(c, parent, state);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && adapter.getItemCount() == 1 && this.a) {
                        this.a = false;
                        if (parent.getChildCount() > 0) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, 0);
                            int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() + 10;
                            Object parent2 = parent.getParent();
                            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) parent2;
                            int width2 = (view2.getWidth() - view2.getPaddingLeft()) - view2.getPaddingRight();
                            if (width > 0 && width2 > 0 && width < width2) {
                                int i = (width2 - width) / 2;
                                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.leftMargin = i;
                                marginLayoutParams.rightMargin = i;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, marginLayoutParams);
                                parent.requestLayout();
                            }
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childAdapterPosition < r0.getItemCount() - 1) {
                        outRect.set(0, 0, C427150GiE.LIZ(5.0d), 0);
                    } else {
                        super.getItemOffsets(outRect, view2, parent, state);
                    }
                }
            });
        }
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id._0h__res_0x7f0aacb2);
        this.b = recyclerView2;
        if (recyclerView2 != null) {
            C0QVZ c0qvz = new C0QVZ(new ALambdaS902S0100000_18(this, 828));
            this.c = c0qvz;
            recyclerView2.setAdapter(c0qvz);
            recyclerView2.setLayoutManager(new LinearLayoutManager(requireSceneContext(), 0, false));
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05cE
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childAdapterPosition < r0.getItemCount() - 1) {
                        outRect.set(0, 0, C427150GiE.LIZ(4.0d), 0);
                    } else {
                        super.getItemOffsets(outRect, view2, parent, state);
                    }
                }
            });
        }
        C0QVZ c0qvz2 = this.c;
        if (c0qvz2 != null) {
            List<InfiniClipOriginalData> data = getUiStates().getState().LJIIIZ;
            Intrinsics.checkNotNullParameter(data, "data");
            ((ArrayList) c0qvz2.b).clear();
            ((ArrayList) c0qvz2.b).addAll(data);
            c0qvz2.notifyDataSetChanged();
        }
        C0QVZ c0qvz3 = this.c;
        if (c0qvz3 != null) {
            c0qvz3.LLLLIL(getUiStates().getState().LJIIIIZZ);
        }
        LLJJIJIIJIL();
        View viewFindViewById = findViewById(R.id._3sv_res_0x7f0ac156);
        this.d = viewFindViewById;
        if (viewFindViewById != null) {
            C1373670lk2.LIZLLL(viewFindViewById, new ALambdaS849S0100000_18(this, 831));
        }
        ImageView imageView = (ImageView) findViewById(R.id._3st_res_0x7f0ac154);
        this.e = imageView;
        if (imageView != null) {
            C1373670lk2.LIZLLL(imageView, new ALambdaS849S0100000_18(this, 830));
        }
        ImageView imageView2 = (ImageView) findViewById(R.id._3sw_res_0x7f0ac157);
        this.f = imageView2;
        if (imageView2 != null) {
            C1373670lk2.LIZLLL(imageView2, new ALambdaS849S0100000_18(this, 833));
        }
        ImageView imageView3 = (ImageView) findViewById(R.id._3sx_res_0x7f0ac158);
        this.g = imageView3;
        if (imageView3 != null) {
            C1373670lk2.LIZLLL(imageView3, new ALambdaS849S0100000_18(this, 832));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eb4, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
