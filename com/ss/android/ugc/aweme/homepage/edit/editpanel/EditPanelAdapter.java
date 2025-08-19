package com.ss.android.ugc.aweme.homepage.edit.editpanel;

import X.C1BSB;
import X.C2208391BOo;
import X.C951440al1;
import X.ViewOnTouchListenerC2209041BRb;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.TopTabEditPanelHotAreaOptExperiment;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.EditPanelAdapter;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.EditPanelAdaptLargeFontExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageEditPanelStyleOptExpr;
import com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig.DragType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EditPanelAdapter extends RecyclerView.Adapter<C951440al1> {
    public final List<C2208391BOo> a;
    public final List<C2208391BOo> b;
    public boolean c;
    public final ItemTouchHelper d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.d.attachToRecyclerView(recyclerView);
    }

    public final boolean LLLLIL(RecyclerView.ViewHolder viewHolder) {
        int adapterPosition = viewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < this.a.size()) {
            return this.a.get(adapterPosition).LIZJ.enableDrag();
        }
        return false;
    }

    public final void LLLLJI(C951440al1 c951440al1) {
        int adapterPosition = c951440al1.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < this.a.size()) {
            if (this.a.get(adapterPosition).LIZJ.enableDrag()) {
                c951440al1.a.setAlpha(1.0f);
                c951440al1.c.setVisibility(0);
                c951440al1.c.setAlpha(1.0f);
            } else {
                c951440al1.a.setAlpha(0.34f);
                c951440al1.c.setVisibility(0);
                c951440al1.c.setAlpha(0.34f);
            }
        }
    }

    public EditPanelAdapter(List<C2208391BOo> sourceData) {
        Intrinsics.checkNotNullParameter(sourceData, "sourceData");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sourceData) {
            if (((C2208391BOo) obj).LIZLLL) {
                arrayList.add(obj);
            }
        }
        List<C2208391BOo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        AFLambdaS405S0000000_46 predicate = AFLambdaS405S0000000_46.get$arr$(162);
        Intrinsics.checkNotNullParameter(mutableList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<C2208391BOo> it = mutableList.iterator();
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        this.a = mutableList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : sourceData) {
            if (!((C2208391BOo) obj2).LIZLLL) {
                arrayList2.add(obj2);
            }
        }
        this.b = arrayList2;
        setHasStableIds(false);
        this.d = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.1BPJ
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                if (HomepageEditPanelStyleOptExpr.LIZ()) {
                    viewHolder.itemView.setElevation(0.0f);
                }
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                int i;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (this.LIZJ.LLLLIL(viewHolder)) {
                    i = 3;
                } else {
                    i = 0;
                }
                return ItemTouchHelper.Callback.makeMovementFlags(i, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder current, RecyclerView.ViewHolder target) {
                int iNextIndex;
                boolean z;
                boolean z2;
                boolean z3;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(current, "current");
                Intrinsics.checkNotNullParameter(target, "target");
                int adapterPosition = target.getAdapterPosition();
                if (adapterPosition < 0 || adapterPosition >= this.LIZJ.a.size()) {
                    return false;
                }
                int adapterPosition2 = current.getAdapterPosition();
                List<C2208391BOo> list = this.LIZJ.a;
                ListIterator<C2208391BOo> listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().LIZJ == DragType.FIXED) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (this.LIZJ.a.get(adapterPosition2).LIZJ == DragType.FREE) {
                    z = true;
                } else {
                    z = false;
                }
                if (adapterPosition > iNextIndex) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (adapterPosition2 < iNextIndex && adapterPosition == iNextIndex) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z && !z2 && !z3) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                EditPanelAdapter editPanelAdapter = this.LIZJ;
                editPanelAdapter.c = true;
                List<C2208391BOo> list = editPanelAdapter.a;
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                editPanelAdapter.getClass();
                Intrinsics.checkNotNullParameter(list, "<this>");
                if (adapterPosition >= 0 && adapterPosition < list.size() && adapterPosition2 >= 0 && adapterPosition2 < list.size() && adapterPosition != adapterPosition2) {
                    list.add(adapterPosition2, list.remove(adapterPosition));
                }
                this.LIZJ.notifyItemMoved(viewHolder.getAdapterPosition(), target.getAdapterPosition());
                this.LIZJ.LLLLJI((C951440al1) viewHolder);
                this.LIZJ.LLLLJI((C951440al1) target);
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
                if (HomepageEditPanelStyleOptExpr.LIZ() && i == 2 && z && viewHolder.itemView.getElevation() != 16.0f) {
                    viewHolder.itemView.setElevation(16.0f);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (EditPanelAdaptLargeFontExp.LIZ()) {
            i2 = R.layout.__res_0x7f0d1588;
        } else {
            i2 = R.layout.__res_0x7f0d1587;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C951440al1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1BPK] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C951440al1 holder = (C951440al1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (HomepageEditPanelStyleOptExpr.LIZ()) {
            holder.itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08cW
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    int width;
                    int height;
                    if (outline != null) {
                        if (view != null) {
                            width = view.getWidth();
                            height = view.getHeight();
                        } else {
                            width = 0;
                            height = 0;
                        }
                        outline.setRoundRect(0, 0, width, height, DuxUnitExtensionKt.dp2px(8.0f));
                    }
                }
            });
            holder.itemView.setClipToOutline(true);
            if (Build.VERSION.SDK_INT >= 28) {
                View view = holder.itemView;
                view.setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060dfb));
            }
        }
        holder.a.setText(this.a.get(i).LIZIZ);
        ViewOnTouchListenerC2209041BRb viewOnTouchListenerC2209041BRb = new ViewOnTouchListenerC2209041BRb(holder.itemView.getContext(), new C1BSB() { // from class: X.1BPK
            @Override // X.C1BSB
            public final void LIZ() {
            }

            @Override // X.C1BSB
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.C1BSB
            public final /* synthetic */ boolean LIZJ() {
                return false;
            }

            @Override // X.C1BSB
            public final void LIZLLL() {
            }

            @Override // X.C1BSB
            public final void onLongPress() {
                String strCurrentShowTab;
                String strLIZLLL;
                EditPanelAdapter editPanelAdapter = this.LIZ;
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                C951440al1 c951440al1 = holder;
                editPanelAdapter.getClass();
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
                    strCurrentShowTab = "";
                }
                C1BPP c1bppLIZ = C1BPQ.LIZ();
                if (c1bppLIZ == null || (strLIZLLL = c1bppLIZ.LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                if (editPanelAdapter.LLLLIL(c951440al1)) {
                    editPanelAdapter.d.startDrag(c951440al1);
                    return;
                }
                Context context = itemView.getContext();
                if (Intrinsics.areEqual(strLIZLLL, "")) {
                    strLIZLLL = "该频道不支持排序";
                }
                DuxToast.showText(context, strLIZLLL);
                C1013750cNW.LIZIZ(strCurrentShowTab, "invalid_edit");
            }
        });
        if (((Boolean) TopTabEditPanelHotAreaOptExperiment.LIZIZ.getValue()).booleanValue()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.b, viewOnTouchListenerC2209041BRb);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.c, viewOnTouchListenerC2209041BRb);
        LLLLJI(holder);
    }
}
