package com.ss.android.ugc.gamora.editor.sticker.read.categorypanel;

import X.C1776250wDM;
import X.C1ATG;
import X.C1FG5;
import X.C1FGC;
import X.C1FGD;
import X.C1FGE;
import X.C1G59;
import X.C2237981Cbp;
import X.C693630R2o;
import X.C739390Ssg;
import X.C963890b56;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReadTextPageRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C1FG5 {
    public final AppCompatActivity a;
    public final IEditDataDelegate b;
    public final Function2<? super String, ? super String, Boolean> c;
    public final Function1<String, Unit> d;
    public final Function1<String, Unit> e;
    public final Function0<Unit> f;
    public final Function0<String> g;
    public final Function1<Boolean, Unit> h;
    public final String i;
    public final C1FGD j;
    public final ReadTextViewModel k;
    public final C1FGC l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f13877m;
    public List<C1FGE> n;
    public int o;
    public String p;
    public String q;
    public boolean r;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1FGE> list = this.n;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LLLLJI() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        boolean z;
        String strLIZ;
        C1FGE c1fge;
        C2237981Cbp c2237981Cbp;
        String strLIZ2;
        C1FGE c1fge2;
        C2237981Cbp c2237981Cbp2;
        C1G59.LJIILIIL(C1776250wDM.LIZIZ, "[ReadText] ReadTextEffectAdapter: updateReadingStates");
        this.p = null;
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.f13877m;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof ReadTextEffectCategoryPanelViewHolder) {
                ReadTextEffectCategoryPanelViewHolder readTextEffectCategoryPanelViewHolder = (ReadTextEffectCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition;
                if (i == this.o) {
                    z = true;
                } else {
                    z = false;
                }
                readTextEffectCategoryPanelViewHolder.j2(z);
                if (i == this.o) {
                    Function1<String, Unit> function1 = this.d;
                    if (function1 != null) {
                        List<C1FGE> list = this.n;
                        if (list != null && (c1fge2 = (C1FGE) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (c2237981Cbp2 = c1fge2.LIZJ) != null) {
                            strLIZ2 = c2237981Cbp2.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        function1.invoke(strLIZ2);
                    }
                    Function1<String, Unit> function12 = this.e;
                    if (function12 != null) {
                        List<C1FGE> list2 = this.n;
                        if (list2 != null && (c1fge = (C1FGE) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null && (c2237981Cbp = c1fge.LIZJ) != null) {
                            strLIZ = c2237981Cbp.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        function12.invoke(strLIZ);
                    }
                }
                if (readTextEffectCategoryPanelViewHolder.g == 4) {
                    readTextEffectCategoryPanelViewHolder.h2(1);
                }
            } else {
                notifyItemChanged(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f13877m = recyclerView;
    }

    public final void setData(List<C1FGE> list) {
        if (Intrinsics.areEqual(this.q, "收藏") && list != null) {
            list.isEmpty();
        }
        if (Intrinsics.areEqual(list, this.n) || list == null) {
            return;
        }
        this.n = list;
        notifyDataSetChanged();
    }

    @Override // X.C1FG5
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1FGC c1fgc = this.l;
        if (c1fgc != null) {
            c1fgc.LIZ(i, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = ReadTextEffectCategoryPanelViewHolder.k;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d033b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ReadTextEffectCategoryPanelViewHolder readTextEffectCategoryPanelViewHolder = new ReadTextEffectCategoryPanelViewHolder((ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        readTextEffectCategoryPanelViewHolder.i = new ALambdaS976S0100000_39(this, 49);
        return readTextEffectCategoryPanelViewHolder;
    }

    public final void LLLLIL(int i, boolean z) {
        C2237981Cbp c2237981Cbp;
        Effect effect;
        String strLIZ;
        String str;
        Boolean boolValueOf;
        String strLIZ2;
        String effect_id;
        String effectId;
        String resourceId;
        String strLIZ3;
        String str2;
        String strInvoke;
        Boolean boolValueOf2;
        C1FGE c1fge;
        C1FGE c1fge2;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] ReadTextEffectAdapter: doClick ");
        sb.append(i);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        if (i < getItemCount() && i >= 0) {
            if (this.r) {
                if (!z) {
                    i = Math.min(i + 1, getItemCount());
                }
                if (i == 0) {
                    Function0<Unit> function0 = this.f;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
            }
            List<C1FGE> list = this.n;
            Boolean boolValueOf3 = null;
            if (list != null && (c1fge2 = list.get(i)) != null) {
                c2237981Cbp = c1fge2.LIZJ;
            } else {
                c2237981Cbp = null;
            }
            List<C1FGE> list2 = this.n;
            if (list2 != null && (c1fge = list2.get(i)) != null) {
                effect = c1fge.LIZ;
            } else {
                effect = null;
            }
            Object systemService = this.a.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume((AudioManager) systemService, 3) == 0) {
                CreativeStyleToastFactory.LIZJ(this.a, C739390Ssg.LIZJ(R.string.__res_0x7f1160e3));
            }
            Function1<Boolean, Unit> function1 = this.h;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
            if (z) {
                IEditDataDelegate iEditDataDelegate = this.b;
                if (c2237981Cbp != null) {
                    strLIZ3 = c2237981Cbp.LIZ();
                    str2 = c2237981Cbp.LIZ;
                } else {
                    strLIZ3 = null;
                    str2 = null;
                }
                String str3 = this.q;
                Function0<String> function02 = this.g;
                if (function02 == null || (strInvoke = function02.invoke()) == null) {
                    strInvoke = "";
                }
                String str4 = this.i;
                boolean zLIZIZ = this.j.LIZIZ();
                boolean zLIZ = this.j.LIZ();
                if (c2237981Cbp != null) {
                    boolValueOf2 = Boolean.valueOf(c2237981Cbp.LIZIZ());
                } else {
                    boolValueOf2 = null;
                }
                VideoEditPageMobHelper.LJLILLLLZI(iEditDataDelegate, z, strLIZ3, str2, str3, strInvoke, str4, zLIZIZ, zLIZ, boolValueOf2);
            } else {
                IEditDataDelegate iEditDataDelegate2 = this.b;
                if (c2237981Cbp != null) {
                    strLIZ = c2237981Cbp.LIZ();
                    str = c2237981Cbp.LIZ;
                } else {
                    strLIZ = null;
                    str = null;
                }
                String str5 = this.q;
                String str6 = this.i;
                boolean zLIZIZ2 = this.j.LIZIZ();
                boolean zLIZ2 = this.j.LIZ();
                if (c2237981Cbp != null) {
                    boolValueOf = Boolean.valueOf(c2237981Cbp.LIZIZ());
                } else {
                    boolValueOf = null;
                }
                VideoEditPageMobHelper.LJLILLLLZI(iEditDataDelegate2, z, strLIZ, str, str5, "first_landing", str6, zLIZIZ2, zLIZ2, boolValueOf);
            }
            IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
            if (iFoundationAVServiceLIZ != null) {
                if (effect != null) {
                    effectId = effect.getEffectId();
                    resourceId = effect.getResourceId();
                } else {
                    effectId = null;
                    resourceId = null;
                }
                iFoundationAVServiceLIZ.setLastStickerId(effectId, resourceId, -1);
            }
            LLLLJI();
            ReadTextViewModel readTextViewModel = this.k;
            if (readTextViewModel != null) {
                Integer numValueOf = Integer.valueOf(i);
                if (c2237981Cbp != null) {
                    strLIZ2 = c2237981Cbp.LIZ();
                } else {
                    strLIZ2 = null;
                }
                if (effect != null) {
                    effect_id = effect.getEffect_id();
                } else {
                    effect_id = null;
                }
                if (c2237981Cbp != null) {
                    boolValueOf3 = Boolean.valueOf(c2237981Cbp.LIZIZ());
                }
                readTextViewModel.cl1(new C693630R2o<>(new C963890b56(numValueOf, strLIZ2, effect_id, boolValueOf3)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadTextPageRecyclerViewAdapter(AppCompatActivity context, C1ATG viewModelProviders, IEditDataDelegate editData, Function2<? super String, ? super String, Boolean> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function0<Unit> function0, Function0<String> function02, Function1<? super Boolean, Unit> function13, String str, C1FGD advMobDataGetter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModelProviders, "viewModelProviders");
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(advMobDataGetter, "advMobDataGetter");
        this.a = context;
        this.b = editData;
        this.c = function2;
        this.d = function1;
        this.e = function12;
        this.f = function0;
        this.g = function02;
        this.h = function13;
        this.i = str;
        this.j = advMobDataGetter;
        this.o = -1;
        this.q = "";
        this.k = (ReadTextViewModel) viewModelProviders.LIZ(ReadTextViewModel.class);
        this.l = new C1FGC(this);
    }
}
