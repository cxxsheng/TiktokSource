package com.ss.ugc.android.editor.components.base.resourceview;

import X.C0SO6;
import X.C0SV0;
import X.C0SV1;
import X.C0SW2;
import X.C726360SUl;
import X.C726450SUu;
import X.C726470SUw;
import X.C726480SUx;
import X.C726500SUz;
import X.InterfaceC2164808Tj;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ResourceListAdapter extends RecyclerView.Adapter<C726450SUu> {
    public final C726360SUl a;
    public final Boolean b;
    public InterfaceC2164808Tj c;
    public final Lazy d;
    public final ArrayList<C0SV0> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    public final List<ResourceItem> LLLLIL() {
        ArrayList<C0SV0> arrayList = this.e;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<C0SV0> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().LIZ);
        }
        return arrayList2;
    }

    public ResourceListAdapter(C726360SUl resourceViewConfig, Boolean bool) {
        Intrinsics.checkNotNullParameter(resourceViewConfig, "resourceViewConfig");
        this.a = resourceViewConfig;
        this.b = bool;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(443));
        this.e = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f59, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        HashMap<String, Object> map = C0SO6.LIZ;
        ((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue();
        if (!this.a.LJIIIIZZ.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5i).setVisibility(8);
        } else {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5i));
            C726360SUl c726360SUl = this.a;
            C726500SUz c726500SUz = c726360SUl.LJIIIIZZ;
            int i3 = c726500SUz.LIZIZ;
            int i4 = c726500SUz.LIZJ;
            C726470SUw c726470SUw = c726360SUl.LJIIIZ;
            int i5 = c726470SUw.LIZIZ;
            int i6 = c726470SUw.LIZJ;
            LLLLJI(constraintSet, R.id.v5l, i3, i4);
            C0SV1 c0sv1 = this.a.LJIIJ;
            LLLLJI(constraintSet, R.id.v5n, c0sv1.LIZIZ, c0sv1.LIZJ);
            C0SV1 c0sv12 = this.a.LJIIJ;
            LLLLJI(constraintSet, R.id.v5o, c0sv12.LIZIZ, c0sv12.LIZJ);
            LLLLJI(constraintSet, R.id.v5h, i5, i6);
            if (this.a.LJIIJJI.LIZ) {
                LLLLJI(constraintSet, R.id.v5g, 16, 16);
            }
            C726470SUw c726470SUw2 = this.a.LJIIIZ;
            int i7 = c726470SUw2.LJI;
            int i8 = (i3 - i5) + i7;
            int i9 = (i4 - i6) + i7;
            int i10 = (i3 - 16) + 8;
            int i11 = (i4 - 16) + 8;
            int i12 = C726480SUx.LIZ[c726470SUw2.LJFF.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    int iLIZ = C0SW2.LIZ(i8);
                    i2 = R.id.v5l;
                    constraintSet.connect(R.id.v5h, 6, R.id.v5l, 6, iLIZ);
                    constraintSet.connect(R.id.v5h, 4, R.id.v5l, 4, C0SW2.LIZ(-this.a.LJIIIZ.LJI));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                int iLIZ2 = C0SW2.LIZ(i8);
                i2 = R.id.v5l;
                constraintSet.connect(R.id.v5h, 6, R.id.v5l, 6, iLIZ2);
                constraintSet.connect(R.id.v5h, 4, R.id.v5l, 4, C0SW2.LIZ(i9));
            }
            if (this.a.LJIIJJI.LIZ) {
                constraintSet.connect(R.id.v5g, 6, i2, 6, C0SW2.LIZ(i10));
                constraintSet.connect(R.id.v5g, 4, i2, 4, C0SW2.LIZ(i11));
            }
            constraintSet.applyTo((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5i));
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(constraintLayout);
        C726360SUl c726360SUl2 = this.a;
        int iMax = Math.max(c726360SUl2.LJIIIIZZ.LIZIZ, c726360SUl2.LJIIJ.LIZIZ);
        C726360SUl c726360SUl3 = this.a;
        LLLLJI(constraintSet2, R.id.v5i, iMax, Math.max(c726360SUl3.LJIIIIZZ.LIZJ, c726360SUl3.LJIIJ.LIZJ));
        constraintSet2.applyTo(constraintLayout);
        if (this.a.LJII.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5p).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5p)).setTextSize(this.a.LJII.LJFF);
            if (this.a.LJII.LIZLLL == Position.DOWN) {
                ConstraintSet constraintSet3 = new ConstraintSet();
                constraintSet3.clone(constraintLayout);
                constraintSet3.connect(R.id.v5i, 3, R.layout.__res_0x7f0d0f59, 3, 0);
                constraintSet3.connect(R.id.v5p, 3, R.id.v5i, 4, C0SW2.LIZ(this.a.LJII.LJI));
                constraintSet3.applyTo(constraintLayout);
            }
        } else {
            ConstraintSet constraintSet4 = new ConstraintSet();
            constraintSet4.clone(constraintLayout);
            constraintSet4.connect(R.id.v5i, 3, R.layout.__res_0x7f0d0f59, 3, 0);
            constraintSet4.applyTo(constraintLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5p).setVisibility(8);
        }
        if (this.a.LJIIIZ.LIZ) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5h)).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5h)).setImageResource(this.a.LJIIIZ.LIZLLL);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v5h)).setVisibility(4);
        }
        return new C726450SUu(constraintLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04e8  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.components.base.resourceview.ResourceListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public static void LLLLJI(ConstraintSet constraintSet, int i, int i2, int i3) {
        constraintSet.constrainWidth(i, C0SW2.LIZ(i2));
        constraintSet.constrainHeight(i, C0SW2.LIZ(i3));
    }
}
