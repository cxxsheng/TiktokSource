package com.ss.android.ugc.aweme.sticker.text;

import X.C1355040lFz;
import X.C1355080lG3;
import X.C1360350lOY;
import X.C1360360lOZ;
import X.C512500Jwb;
import X.InterfaceC1360390lOc;
import X.InterfaceC1360420lOf;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes24.dex */
public final class TextTemplateCategoryDetailViewPagerAdapter extends FragmentStatePagerAdapter {
    public final C1355080lG3 a;
    public final ArrayList<Fragment> b;
    public Effect c;
    public Effect d;
    public final RecyclerView.RecycledViewPool e;
    public InterfaceC1360420lOf f;
    public final List<C1360360lOZ> g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.g).size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextTemplateCategoryDetailViewPagerAdapter(Context context) {
        super(((FragmentActivity) context).getSupportFragmentManager());
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList<>();
        C1355080lG3 c1355080lG3 = (C1355080lG3) ViewModelProviders.of((FragmentActivity) context).get(C1355080lG3.class);
        this.a = c1355080lG3;
        if (c1355080lG3 != null) {
            MutableLiveData<Effect> mutableLiveData = c1355080lG3.a;
            if (mutableLiveData != null) {
                mutableLiveData.observe((LifecycleOwner) context, new C512500Jwb(new ALambdaS913S0100000_29(this, 570)));
            }
            MutableLiveData<Effect> mutableLiveData2 = c1355080lG3.b;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe((LifecycleOwner) context, new C512500Jwb(new ALambdaS913S0100000_29(this, 571)));
            }
            MutableLiveData<Pair<Effect, Integer>> mutableLiveData3 = c1355080lG3.c;
            if (mutableLiveData3 != null) {
                mutableLiveData3.observe((LifecycleOwner) context, new C512500Jwb(new ALambdaS913S0100000_29(this, 572)));
            }
        }
        this.e = new RecyclerView.RecycledViewPool();
        this.g = new ArrayList();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        C1355040lFz c1355040lFz;
        C1360360lOZ category = (C1360360lOZ) ((ArrayList) this.g).get(i);
        RecyclerView.RecycledViewPool recycledViewPool = this.e;
        InterfaceC1360420lOf interfaceC1360420lOf = this.f;
        if (interfaceC1360420lOf == null || (c1355040lFz = interfaceC1360420lOf.LIZ()) == null) {
            c1355040lFz = new C1355040lFz(0);
        }
        c1355040lFz.LIZIZ = this.c;
        c1355040lFz.LIZJ = this.d;
        InterfaceC1360390lOc interfaceC1360390lOc = new InterfaceC1360390lOc() { // from class: X.0lOe
            @Override // X.InterfaceC1360390lOc
            public final void LIZIZ(C1355090lG4 textTemplateEventParam) {
                Intrinsics.checkNotNullParameter(textTemplateEventParam, "textTemplateEventParam");
                InterfaceC1360420lOf interfaceC1360420lOf2 = this.LIZ.f;
                if (interfaceC1360420lOf2 != null) {
                    interfaceC1360420lOf2.LIZIZ(textTemplateEventParam);
                }
            }

            @Override // X.InterfaceC1360390lOc
            public final void LIZJ(C1355090lG4 textTemplateEventParam) {
                Intrinsics.checkNotNullParameter(textTemplateEventParam, "textTemplateEventParam");
                InterfaceC1360420lOf interfaceC1360420lOf2 = this.LIZ.f;
                if (interfaceC1360420lOf2 != null) {
                    interfaceC1360420lOf2.LIZJ(textTemplateEventParam);
                }
            }
        };
        Intrinsics.checkNotNullParameter(category, "category");
        C1360350lOY c1360350lOY = new C1360350lOY();
        c1360350lOY.d = category;
        c1360350lOY.e = recycledViewPool;
        c1360350lOY.c = c1355040lFz;
        c1360350lOY.f = interfaceC1360390lOc;
        this.b.add(c1360350lOY);
        return c1360350lOY;
    }

    public final void LJJ(Effect effect, boolean z) {
        C1355080lG3 c1355080lG3;
        MutableLiveData<Effect> mutableLiveData;
        MutableLiveData<Effect> mutableLiveData2;
        C1355080lG3 c1355080lG32 = this.a;
        if (c1355080lG32 != null && (mutableLiveData2 = c1355080lG32.a) != null) {
            mutableLiveData2.setValue(effect);
        }
        if (z && (c1355080lG3 = this.a) != null && (mutableLiveData = c1355080lG3.b) != null) {
            mutableLiveData.setValue(effect);
        }
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        super.destroyItem(container, i, obj);
        TypeIntrinsics.asMutableCollection(this.b).remove(obj);
    }
}
