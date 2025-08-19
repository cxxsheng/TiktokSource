package com.ss.android.ugc.aweme.comment.keyboard.refactor.images.evaluation;

import X.C1036380cy1;
import X.C1036960cyx;
import X.C1037840d0N;
import X.C1046240dDv;
import X.C1046250dDw;
import X.C1054440dR9;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1421305aa;
import X.InterfaceC1036390cy2;
import X.InterfaceC1036970cyy;
import X.InterfaceC1038780d1t;
import X.InterfaceC1060240daV;
import X.InterfaceC1421205aZ;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.helper.InnerFlowHelper;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class EvaluationImagesPreviewModule extends BaseCmtInputModule<C1046250dDw, C1046240dDv> implements InterfaceC1060240daV, InterfaceC1038780d1t {

    /* renamed from: m, reason: collision with root package name */
    public ViewStubDelegate<View> f8991m;
    public RecyclerView n;
    public View o;
    public C1421305aa p;
    public View q;

    @Override // X.InterfaceC1038780d1t
    public final boolean Lu0() {
        View view = this.o;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1060240daV
    public final View xi1() {
        ViewStubDelegate<View> viewStubDelegate = this.f8991m;
        if ((viewStubDelegate != null && viewStubDelegate.LIZJ) || (0 != 0 && viewStubDelegate != null)) {
            return viewStubDelegate.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1038780d1t
    public final void lV(int i) {
        C1421305aa c1421305aa = this.p;
        if (c1421305aa != null) {
            c1421305aa.notifyItemChanged(i);
        }
    }

    @Override // X.InterfaceC1038780d1t
    public final void dk(List<ImageModel> selectedImageModelList) {
        Intrinsics.checkNotNullParameter(selectedImageModelList, "selectedImageModelList");
        if (selectedImageModelList.isEmpty()) {
            return;
        }
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            InputContent.LJI(inputContentLJI, null, selectedImageModelList, null, null, null, null, 125);
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(0);
        }
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        C1421305aa c1421305aa = this.p;
        if (c1421305aa != null) {
            ((ArrayList) c1421305aa.b).clear();
            ((ArrayList) c1421305aa.b).addAll(selectedImageModelList);
            c1421305aa.notifyDataSetChanged();
        }
        C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
        C1055690dTA c1055690dTA = this.e;
        c1036960cyx.getClass();
        InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA);
        if (interfaceC1036970cyyLIZ != null) {
            interfaceC1036970cyyLIZ.Fm0();
        }
    }

    @Override // X.InterfaceC1038780d1t
    public final void jp(boolean z) {
        List<ImageModel> list;
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C1055690dTA c1055690dTA = this.e;
                C1054440dR9.LJFF(c1055690dTA.d, UGCMonitor.TYPE_PHOTO, c1055690dTA.q, "");
            }
        }
        InputContent inputContentLJI2 = this.e.LJI();
        if (inputContentLJI2 != null) {
            inputContentLJI2.LIZ();
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        C1421305aa c1421305aa = this.p;
        if (c1421305aa != null) {
            ((ArrayList) c1421305aa.b).clear();
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA2 = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA2);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
        C1055690dTA c1055690dTA3 = this.e;
        c1036960cyx.getClass();
        InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA3);
        if (interfaceC1036970cyyLIZ != null) {
            interfaceC1036970cyyLIZ.Fm0();
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        View viewLIZJ;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ViewStubDelegate<View> viewStubDelegateLIZ = C1037840d0N.LIZ(R.id._4ru_res_0x7f0ac776, rootView, false);
        if (viewStubDelegateLIZ != null) {
            viewStubDelegateLIZ.LJII(8);
        } else {
            viewStubDelegateLIZ = null;
        }
        this.f8991m = viewStubDelegateLIZ;
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ct1);
        ViewStubDelegate<View> viewStubDelegate = this.f8991m;
        if (viewStubDelegate != null) {
            viewLIZJ = viewStubDelegate.LIZJ();
        } else {
            viewLIZJ = null;
        }
        this.o = viewLIZJ;
        ViewStubDelegate<View> viewStubDelegate2 = this.f8991m;
        if (viewStubDelegate2 != null) {
            recyclerView = (RecyclerView) viewStubDelegate2.LIZLLL(R.id.lij);
        } else {
            recyclerView = null;
        }
        this.n = recyclerView;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.e.b, 3);
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        C1421305aa c1421305aa = new C1421305aa(this.e);
        c1421305aa.c = new InterfaceC1421205aZ() { // from class: X.0cyz
            @Override // X.InterfaceC1421205aZ
            public final void LIZ(ImageModel imageModel) {
                int iIndexOf;
                List<ImageModel> list;
                Intrinsics.checkNotNullParameter(imageModel, "imageModel");
                InputContent inputContentLJI = this.LIZ.e.LJI();
                if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
                    iIndexOf = list.indexOf(imageModel);
                } else {
                    iIndexOf = 0;
                }
                InnerFlowHelper.LIZJ(this.LIZ.e, iIndexOf);
            }

            @Override // X.InterfaceC1421205aZ
            public final void LIZIZ(ImageModel imageModel) {
                List<ImageModel> list;
                int iIndexOf;
                Intrinsics.checkNotNullParameter(imageModel, "imageModel");
                C1421305aa c1421305aa2 = this.LIZ.p;
                if (c1421305aa2 != null && (iIndexOf = ((ArrayList) c1421305aa2.b).indexOf(imageModel)) >= 0) {
                    c1421305aa2.notifyItemRemoved(iIndexOf);
                    ((ArrayList) c1421305aa2.b).remove(iIndexOf);
                }
                C1055690dTA c1055690dTA = this.LIZ.e;
                C1054440dR9.LJFF(c1055690dTA.d, UGCMonitor.TYPE_PHOTO, c1055690dTA.q, "");
                InputContent inputContentLJI = this.LIZ.e.LJI();
                if (inputContentLJI != null && (list = inputContentLJI.LJFF) != null) {
                    list.remove(imageModel);
                }
                C1421305aa c1421305aa3 = this.LIZ.p;
                if (c1421305aa3 != null && c1421305aa3.getItemCount() == 0) {
                    this.LIZ.jp(true);
                }
                InnerFlowHelper.LIZIZ(this.LIZ.e, 1);
            }
        };
        this.p = c1421305aa;
        new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0cz0
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView3, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView3, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                List<ImageModel> list;
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                C1421305aa c1421305aa2 = this.LIZJ.p;
                if (c1421305aa2 != null && (list = c1421305aa2.b) != null) {
                    ArrayList arrayList = (ArrayList) list;
                    arrayList.add(adapterPosition2, arrayList.remove(adapterPosition));
                    C1421305aa c1421305aa3 = this.LIZJ.p;
                    if (c1421305aa3 != null) {
                        c1421305aa3.notifyItemMoved(adapterPosition, adapterPosition2);
                        return true;
                    }
                    return true;
                }
                return false;
            }
        }).attachToRecyclerView(this.n);
        RecyclerView recyclerView3 = this.n;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.p);
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.images.evaluation.EvaluationImagesPreviewModule$initView$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1046250dDw) obj).LIZ;
            }
        }, new EvaluationImagesPreviewModule$initView$3(this, null));
    }

    @Override // X.InterfaceC1038780d1t
    public final void iW(int i, ImageModel newImage) {
        Intrinsics.checkNotNullParameter(newImage, "newImage");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluationImagesPreviewModule(C1055690dTA inputContext, C1046240dDv viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1060240daV.class, this, fragment);
            C1056400dUJ.LIZLLL(InterfaceC1038780d1t.class, this, fragment);
        }
    }
}
