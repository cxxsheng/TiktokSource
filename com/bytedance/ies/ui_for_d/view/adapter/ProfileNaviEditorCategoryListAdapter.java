package com.bytedance.ies.ui_for_d.view.adapter;

import X.C08TG;
import X.C0QT2;
import X.C0R3Y;
import X.C14OX;
import X.C2186131AaO;
import X.C2186281Aad;
import X.C2186721AbL;
import X.C2186741AbN;
import X.C2187041Abr;
import X.C2187081Abv;
import X.C2187141Ac1;
import X.C2187191Ac6;
import X.C2187201Ac7;
import X.C2187221Ac9;
import X.InterfaceC1033200cst;
import X.InterfaceC2186101AaL;
import X.InterfaceC2186311Aag;
import X.InterfaceC2186351Aak;
import X.InterfaceC2187131Ac0;
import Y.ACListenerS61S0100000_24;
import Y.ACListenerS82S0100000_46;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorCategoryListAdapter;
import com.bytedance.ies.ui_for_d.view.customView.NaviColorSeekBar;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.view.adapter.ProfileNaviCategoryGridAdapter;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes42.dex */
public final class ProfileNaviEditorCategoryListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC1033200cst {
    public final ProfileNaviTab a;
    public final InterfaceC2186351Aak b;
    public final Fragment c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getChildren().size() + 1;
    }

    public static final class CategoryViewHolder extends RecyclerView.ViewHolder {
        public final RecyclerView A;
        public final NaviColorSeekBar B;
        public final LinearLayoutManager C;
        public GridLayoutManager D;
        public C0QT2 E;
        public final InterfaceC2186351Aak a;
        public final ProfileNaviViewModel b;
        public final ProfileNaviEditorViewModel c;
        public Map<String, C14OX> d;
        public List<C2187201Ac7> e;
        public String f;
        public InterfaceC2187131Ac0 g;
        public final Drawable h;
        public final Drawable i;
        public final int j;
        public final int k;
        public final FrameLayout l;

        /* renamed from: m, reason: collision with root package name */
        public final TextView f7812m;
        public final FrameLayout n;
        public final LinearLayout o;
        public final View p;
        public final LinearLayout q;
        public final View r;
        public final TextView s;

        /* renamed from: t, reason: collision with root package name */
        public final ImageView f7813t;
        public final LinearLayout u;
        public final View v;
        public final TextView w;
        public final TextView x;
        public final ImageView y;
        public final RecyclerView z;

        public final void u2() {
            this.o.setBackground(null);
            this.q.setBackground(null);
            this.u.setBackground(null);
            this.w.setTextColor(this.j);
            this.x.setTextColor(this.j);
            this.s.setTextColor(this.j);
        }

        public final void v2() {
            this.s.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1102d1));
            this.f7813t.setVisibility(8);
            this.r.setVisibility(8);
            this.q.setBackground(null);
        }

        public final void w2() {
            this.w.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1102f7));
            this.y.setVisibility(8);
            this.v.setVisibility(8);
            this.u.setBackground(null);
        }

        public static ArrayList k2(C2187221Ac9 c2187221Ac9) {
            ArrayList arrayList = new ArrayList();
            ArrayList<C2187201Ac7> arrayList2 = c2187221Ac9.LIZ;
            if (arrayList2 != null) {
                Iterator<C2187201Ac7> it = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C2187201Ac7 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str = next.LIZJ;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
            return arrayList;
        }

        public final void z2(String str) {
            C14OX c14ox;
            ArrayList<String> arrayList;
            if (!Intrinsics.areEqual(this.f, str)) {
                this.f = str;
                C0QT2 c0qt2 = this.E;
                if (c0qt2 != null && (c14ox = (C14OX) ((LinkedHashMap) this.d).get(str)) != null && (arrayList = c14ox.LIZJ) != null && !arrayList.isEmpty()) {
                    c0qt2.b = arrayList;
                    c0qt2.notifyDataSetChanged();
                }
            }
        }

        public static ArrayList l2(List list) {
            ArrayList arrayList = new ArrayList();
            JsonParser jsonParser = new JsonParser();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC2186311Aag interfaceC2186311Aag = (InterfaceC2186311Aag) it.next();
                try {
                    if (Intrinsics.areEqual(GsonProtectorUtils.parse(jsonParser, interfaceC2186311Aag.LIZ().getExtra()).toString(), "null")) {
                        arrayList.add(interfaceC2186311Aag);
                    }
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.pro55", "geffwitsum3eff", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
            }
            return arrayList;
        }

        public final void A2(Integer num) {
            int iIntValue;
            C2187201Ac7 c2187201Ac7;
            ArrayList<Integer> arrayList;
            Integer num2;
            if (num != null) {
                num.intValue();
                NaviColorSeekBar naviColorSeekBar = this.B;
                C14OX c14ox = this.d.get(this.f);
                if (c14ox != null && (arrayList = c14ox.LIZIZ) != null && (num2 = arrayList.get(num.intValue())) != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 50;
                }
                naviColorSeekBar.setProgress(iIntValue);
                List<C2187201Ac7> list = this.e;
                if (list != null && (c2187201Ac7 = list.get(num.intValue())) != null) {
                    this.B.LIZJ(c2187201Ac7.LIZIZ, c2187201Ac7.LIZJ, c2187201Ac7.LIZLLL);
                }
            }
        }

        public final void h2(boolean z) {
            C0QT2 c0qt2;
            if (z) {
                this.z.setLayoutManager(this.C);
                this.z.setPadding(0, 0, 0, 0);
                RecyclerView.Adapter adapter = this.z.getAdapter();
                if ((adapter instanceof C0QT2) && (c0qt2 = (C0QT2) adapter) != null) {
                    c0qt2.d = false;
                }
            } else {
                if (this.D == null) {
                    GridLayoutManager gridLayoutManager = new GridLayoutManager(this.itemView.getContext(), 6);
                    gridLayoutManager.setSmoothScrollbarEnabled(true);
                    gridLayoutManager.setAutoMeasureEnabled(true);
                    this.D = gridLayoutManager;
                }
                this.z.setLayoutManager(this.D);
                this.z.setPadding((int) C0R3Y.LIZ(16.0f), 0, (int) C0R3Y.LIZ(15.0f), 0);
            }
            RecyclerView.Adapter adapter2 = this.z.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyDataSetChanged();
            }
        }

        public final ArrayList<InterfaceC2186311Aag> m2(List<? extends InterfaceC2186311Aag> list) {
            ArrayList<InterfaceC2186311Aag> arrayList = new ArrayList<>();
            JsonParser jsonParser = new JsonParser();
            for (InterfaceC2186311Aag interfaceC2186311Aag : list) {
                try {
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.pro55", "gfilsum3effusnot1own", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
                if (Intrinsics.areEqual(GsonProtectorUtils.parse(jsonParser, interfaceC2186311Aag.LIZ().getExtra()).toString(), "null") || r2(interfaceC2186311Aag)) {
                    arrayList.add(interfaceC2186311Aag);
                }
            }
            return arrayList;
        }

        public final boolean r2(InterfaceC2186311Aag interfaceC2186311Aag) {
            String key;
            HashSet<ProfileNaviStuffDataModel> hashSet;
            for (Map.Entry<String, HashSet<ProfileNaviStuffDataModel>> entry : this.b.a.entrySet()) {
                String key2 = entry.getKey();
                InterfaceC2187131Ac0 category = interfaceC2186311Aag.getCategory();
                if (category != null) {
                    key = category.getKey();
                } else {
                    key = null;
                }
                if (Intrinsics.areEqual(key2, key) && (hashSet = this.b.a.get(entry.getKey())) != null) {
                    Iterator<ProfileNaviStuffDataModel> it = hashSet.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getName(), interfaceC2186311Aag.getKey())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List o2(java.util.ArrayList r14) {
            /*
                r13 = this;
                com.google.gson.JsonParser r5 = new com.google.gson.JsonParser
                r5.<init>()
                java.util.Iterator r12 = r14.iterator()
            L9:
                r11 = r14
            La:
                boolean r0 = r12.hasNext()
                r10 = 1
                if (r0 == 0) goto Lb8
                java.lang.Object r0 = r12.next()
                X.1Aag r0 = (X.InterfaceC2186311Aag) r0
                com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ()     // Catch: java.lang.Exception -> Laa
                java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Exception -> Laa
                com.google.gson.JsonElement r2 = r5.parse(r0)     // Catch: java.lang.Exception -> Laa
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Laa
                java.lang.String r0 = "null"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> Laa
                if (r0 != 0) goto La
                com.google.gson.JsonObject r2 = r2.getAsJsonObject()     // Catch: java.lang.Exception -> Laa
                if (r2 == 0) goto La
                java.lang.String r0 = "startTime"
                com.google.gson.JsonElement r0 = r2.get(r0)     // Catch: java.lang.Exception -> Laa
                long r0 = r0.getAsLong()     // Catch: java.lang.Exception -> Laa
                java.lang.Long r9 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Laa
                java.lang.String r0 = "endTime"
                com.google.gson.JsonElement r0 = r2.get(r0)     // Catch: java.lang.Exception -> Laa
                long r0 = r0.getAsLong()     // Catch: java.lang.Exception -> Laa
                java.lang.Long r8 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Laa
                r6 = 1000(0x3e8, float:1.401E-42)
                r7 = 0
                if (r9 == 0) goto L66
                long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Laa
                long r0 = (long) r6     // Catch: java.lang.Exception -> Laa
                long r3 = r3 / r0
                long r1 = r9.longValue()     // Catch: java.lang.Exception -> Laa
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 >= 0) goto L66
                r0 = 1
                goto L67
            L66:
                r0 = 0
            L67:
                if (r0 == 0) goto L6e
                java.util.ArrayList r11 = l2(r14)     // Catch: java.lang.Exception -> Laa
                goto La
            L6e:
                if (r9 == 0) goto L89
                if (r8 == 0) goto L89
                long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Laa
                long r0 = (long) r6     // Catch: java.lang.Exception -> Laa
                long r3 = r3 / r0
                long r1 = r9.longValue()     // Catch: java.lang.Exception -> Laa
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 > 0) goto L89
                long r1 = r8.longValue()     // Catch: java.lang.Exception -> Laa
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 > 0) goto L89
                goto L8b
            L89:
                r0 = 0
                goto L8c
            L8b:
                r0 = 1
            L8c:
                if (r0 != 0) goto L9
                if (r9 == 0) goto La2
                if (r8 == 0) goto La2
                long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Laa
                long r0 = (long) r6     // Catch: java.lang.Exception -> Laa
                long r3 = r3 / r0
                long r1 = r8.longValue()     // Catch: java.lang.Exception -> Laa
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 > 0) goto La1
                r10 = 0
            La1:
                r7 = r10
            La2:
                if (r7 == 0) goto La
                java.util.ArrayList r11 = r13.m2(r14)     // Catch: java.lang.Exception -> Laa
                goto La
            Laa:
                r4 = move-exception
                java.lang.String r3 = "c.b.ie.ui_.v.ada.pro55"
                java.lang.String r2 = "gseff"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                goto L9
            Lb8:
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Iterator r2 = r11.iterator()
            Lc1:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lde
                java.lang.Object r1 = r2.next()
                r0 = r1
                X.1Aag r0 = (X.InterfaceC2186311Aag) r0
                com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ()
                boolean r0 = X.C2186721AbL.LIZJ(r0)
                r0 = r0 ^ 1
                if (r0 == 0) goto Lc1
                r3.add(r1)
                goto Lc1
            Lde:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorCategoryListAdapter.CategoryViewHolder.o2(java.util.ArrayList):java.util.List");
        }

        public final void t2(String str) {
            Integer numValueOf;
            int iIntValue;
            C2187201Ac7 c2187201Ac7;
            int iIntValue2;
            C14OX c14ox = (C14OX) ((LinkedHashMap) this.d).get(str);
            if (c14ox != null) {
                if (c14ox.LIZ == -1) {
                    c14ox.LIZ = 0;
                    C14OX c14ox2 = (C14OX) ((LinkedHashMap) this.d).get("single");
                    if (c14ox2 != null && (iIntValue2 = Integer.valueOf(c14ox2.LIZ).intValue()) >= 0 && iIntValue2 < c14ox.LIZJ.size() - 1) {
                        c14ox.LIZ = iIntValue2 + 1;
                    }
                }
                String str2 = c14ox.LIZJ.get(c14ox.LIZ);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                x2(str, str2);
                if (this.B.getVisibility() == 0) {
                    NaviColorSeekBar naviColorSeekBar = this.B;
                    Integer num = c14ox.LIZIZ.get(c14ox.LIZ);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 50;
                    }
                    naviColorSeekBar.setProgress(iIntValue);
                    List<C2187201Ac7> list = this.e;
                    if (list != null && (c2187201Ac7 = list.get(c14ox.LIZ)) != null) {
                        this.B.LIZJ(c2187201Ac7.LIZIZ, c2187201Ac7.LIZJ, c2187201Ac7.LIZLLL);
                    }
                }
                C0QT2 c0qt2 = this.E;
                if (c0qt2 != null && (numValueOf = Integer.valueOf(c14ox.LIZ)) != null && c0qt2.c != numValueOf.intValue()) {
                    c0qt2.c = numValueOf.intValue();
                    c0qt2.notifyDataSetChanged();
                }
            }
        }

        public static List p2(String str, List list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C2186131AaO c2186131AaO = (C2186131AaO) obj;
                if (c2186131AaO.LIZLLL.isEmpty() || c2186131AaO.LIZLLL.contains(str)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final void s2(InterfaceC2187131Ac0 interfaceC2187131Ac0, int i) {
            ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
            new ArrayList();
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                String groupId = interfaceC2187131Ac0.getGroupId();
                if (groupId == null) {
                    groupId = interfaceC2187131Ac0.getKey();
                }
                C2187081Abv c2187081Abv = concurrentHashMap.get(groupId);
                if (c2187081Abv != null) {
                    this.a.eI(interfaceC2187131Ac0, c2187081Abv, i);
                }
            }
        }

        public final void x2(String str, String str2) {
            View view;
            if (str2 != null && !Intrinsics.areEqual(str2, "")) {
                if (Intrinsics.areEqual(str, "gradient")) {
                    view = this.r;
                } else if (Intrinsics.areEqual(str, "select")) {
                    view = this.v;
                } else {
                    view = this.p;
                }
                try {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    view.setBackground(gradientDrawable);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.pro55", "sepre4col", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }

        public final void C2(int i, String str) {
            ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
            ArrayList<C2187201Ac7> arrayList;
            Integer numValueOf;
            ProfileNaviEditorViewModel profileNaviEditorViewModel = this.c;
            InterfaceC2187131Ac0 interfaceC2187131Ac0 = this.g;
            InterfaceC2187131Ac0 interfaceC2187131Ac02 = null;
            if (interfaceC2187131Ac0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                interfaceC2187131Ac0 = null;
            }
            C2187081Abv c2187081AbvSl1 = profileNaviEditorViewModel.sl1(interfaceC2187131Ac0);
            if (c2187081AbvSl1 == null) {
                return;
            }
            C2187191Ac6 c2187191Ac6 = new C2187191Ac6("");
            InterfaceC2187131Ac0 interfaceC2187131Ac03 = this.g;
            if (interfaceC2187131Ac03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                interfaceC2187131Ac03 = null;
            }
            C2187221Ac9 c2187221Ac9LIZIZ = interfaceC2187131Ac03.LIZIZ();
            if (c2187221Ac9LIZIZ != null && (arrayList = c2187221Ac9LIZIZ.LIZ) != null) {
                C14OX c14ox = (C14OX) ((LinkedHashMap) this.d).get(this.f);
                if (c14ox != null) {
                    numValueOf = Integer.valueOf(c14ox.LIZ);
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                int iIntValue = numValueOf.intValue();
                c2187191Ac6.LJFF(arrayList.get(iIntValue).LIZ);
                c2187191Ac6.LJIIIIZZ(i);
                c2187191Ac6.LJIIIZ(str);
                c2187191Ac6.LJI(arrayList.get(iIntValue).LJ);
                c2187191Ac6.LJII(arrayList.get(iIntValue).LJFF);
            }
            String str2 = this.f;
            if (Intrinsics.areEqual(str2, "gradient")) {
                c2187191Ac6.LJFF = "gradient";
                c2187081AbvSl1.LIZJ = c2187191Ac6;
                c2187081AbvSl1.LIZLLL = null;
            } else if (Intrinsics.areEqual(str2, "select")) {
                c2187191Ac6.LJFF = "select";
                c2187081AbvSl1.LIZLLL = c2187191Ac6;
                c2187081AbvSl1.LIZJ = null;
            } else {
                c2187191Ac6.LJFF = "single";
                c2187081AbvSl1.LIZIZ = c2187191Ac6;
            }
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                InterfaceC2187131Ac0 interfaceC2187131Ac04 = this.g;
                if (interfaceC2187131Ac04 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac04 = null;
                }
                String groupId = interfaceC2187131Ac04.getGroupId();
                if (groupId == null) {
                    InterfaceC2187131Ac0 interfaceC2187131Ac05 = this.g;
                    if (interfaceC2187131Ac05 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    } else {
                        interfaceC2187131Ac02 = interfaceC2187131Ac05;
                    }
                    groupId = interfaceC2187131Ac02.getKey();
                }
                concurrentHashMap.put(groupId, c2187081AbvSl1);
            }
        }

        public final void q2(C2187221Ac9 c2187221Ac9, boolean z) {
            int iLIZJ;
            int i;
            int i2;
            int iLIZJ2;
            int iLIZJ3;
            C2187191Ac6 c2187191Ac6;
            C2187191Ac6 c2187191Ac62;
            C2187191Ac6 c2187191Ac63;
            ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
            InterfaceC2187131Ac0 interfaceC2187131Ac0 = this.g;
            C2187081Abv c2187081Abv = null;
            if (interfaceC2187131Ac0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                interfaceC2187131Ac0 = null;
            }
            String groupId = interfaceC2187131Ac0.getGroupId();
            if (groupId == null) {
                InterfaceC2187131Ac0 interfaceC2187131Ac02 = this.g;
                if (interfaceC2187131Ac02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac02 = null;
                }
                groupId = interfaceC2187131Ac02.getKey();
            }
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                c2187081Abv = concurrentHashMap.get(groupId);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c2187081Abv != null && (c2187191Ac63 = c2187081Abv.LIZIZ) != null) {
                int size = c2187221Ac9.LIZ.size();
                iLIZJ = 50;
                i = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    if (Intrinsics.areEqual(c2187221Ac9.LIZ.get(i3).LIZ, c2187191Ac63.LIZ())) {
                        iLIZJ = c2187191Ac63.LIZJ();
                        i = i3;
                    }
                }
            } else {
                iLIZJ = 50;
                i = 0;
            }
            C14OX c14ox = new C14OX(i, k2(c2187221Ac9), 2);
            int size2 = c14ox.LIZJ.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (i4 == i) {
                    c14ox.LIZIZ.add(Integer.valueOf(iLIZJ));
                } else {
                    c14ox.LIZIZ.add(50);
                }
            }
            linkedHashMap.put("single", c14ox);
            this.d = linkedHashMap;
            if (z) {
                int i5 = -1;
                if (c2187081Abv != null && (c2187191Ac62 = c2187081Abv.LIZJ) != null) {
                    int size3 = c2187221Ac9.LIZ.size();
                    i2 = -1;
                    iLIZJ2 = 50;
                    for (int i6 = 0; i6 < size3; i6++) {
                        if (Intrinsics.areEqual(c2187221Ac9.LIZ.get(i6).LIZ, c2187191Ac62.LIZ())) {
                            iLIZJ2 = c2187191Ac62.LIZJ();
                            i2 = i6;
                        }
                    }
                } else {
                    i2 = -1;
                    iLIZJ2 = 50;
                }
                Map<String, C14OX> map = this.d;
                C14OX c14ox2 = new C14OX(i2, k2(c2187221Ac9), 2);
                int size4 = c14ox2.LIZJ.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    if (i7 == i2) {
                        c14ox2.LIZIZ.add(Integer.valueOf(iLIZJ2));
                    } else {
                        c14ox2.LIZIZ.add(50);
                    }
                }
                map.put("gradient", c14ox2);
                if (c2187081Abv != null && (c2187191Ac6 = c2187081Abv.LIZLLL) != null) {
                    int size5 = c2187221Ac9.LIZ.size();
                    iLIZJ3 = 50;
                    for (int i8 = 0; i8 < size5; i8++) {
                        if (Intrinsics.areEqual(c2187221Ac9.LIZ.get(i8).LIZ, c2187191Ac6.LIZ())) {
                            iLIZJ3 = c2187191Ac6.LIZJ();
                            i5 = i8;
                        }
                    }
                } else {
                    iLIZJ3 = 50;
                }
                Map<String, C14OX> map2 = this.d;
                C14OX c14ox3 = new C14OX(i5, k2(c2187221Ac9), 2);
                int size6 = c14ox3.LIZJ.size();
                for (int i9 = 0; i9 < size6; i9++) {
                    if (i9 == i5) {
                        c14ox3.LIZIZ.add(Integer.valueOf(iLIZJ3));
                    } else {
                        c14ox3.LIZIZ.add(50);
                    }
                }
                map2.put("select", c14ox3);
            }
        }

        public static ProfileNaviCategoryCollectionGridAdapter j2(InterfaceC2187131Ac0 interfaceC2187131Ac0, InterfaceC1033200cst interfaceC1033200cst, Fragment fragment) {
            ArrayList<C2187141Ac1> arrayListLJI = interfaceC2187131Ac0.LJI();
            ArrayList arrayList = new ArrayList();
            Iterator<C2187141Ac1> it = arrayListLJI.iterator();
            while (it.hasNext()) {
                C2187141Ac1 next = it.next();
                if (!C2186721AbL.LIZJ(next.LIZLLL)) {
                    arrayList.add(next);
                }
            }
            return new ProfileNaviCategoryCollectionGridAdapter(arrayList, interfaceC1033200cst, AFLambdaS405S0000000_46.get$arr$(63), fragment, interfaceC2187131Ac0.getKey());
        }

        public final ProfileNaviCategoryGridAdapter i2(String str, InterfaceC2187131Ac0 interfaceC2187131Ac0, InterfaceC1033200cst interfaceC1033200cst, Fragment fragment) {
            return new ProfileNaviCategoryGridAdapter(p2(str, interfaceC2187131Ac0.LIZ()), o2(interfaceC2187131Ac0.getEffects()), interfaceC1033200cst, AFLambdaS405S0000000_46.get$arr$(62), fragment, interfaceC2187131Ac0.getKey());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CategoryViewHolder(View itemView, InterfaceC2186351Aak clickListener, ProfileNaviViewModel naviViewModel, ProfileNaviEditorViewModel editorViewModel) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            Intrinsics.checkNotNullParameter(naviViewModel, "naviViewModel");
            Intrinsics.checkNotNullParameter(editorViewModel, "editorViewModel");
            this.a = clickListener;
            this.b = naviViewModel;
            this.c = editorViewModel;
            this.d = new LinkedHashMap();
            this.f = "single";
            this.h = itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f08510e);
            this.i = itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f08510c);
            this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(itemView.getContext().getResources(), R.color.__res_0x7f06160f);
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(itemView.getContext().getResources(), R.color.__res_0x7f06160e);
            this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hi2);
            this.f7812m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hi4);
            this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hi3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hiw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.o = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hix);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.his);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.q = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hiv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hiu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.s = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hit);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.f7813t = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hiy);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.u = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hi1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hi0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            this.w = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._18j_res_0x7f0ab72e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
            this.x = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hiz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            this.y = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hip);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            this.z = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            this.A = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hir);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hiq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
            this.B = (NaviColorSeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(itemView.getContext(), 0, false);
            linearLayoutManager.setSmoothScrollbarEnabled(true);
            linearLayoutManager.setAutoMeasureEnabled(true);
            this.C = linearLayoutManager;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == this.a.getChildren().size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b73, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            final CategoryViewHolder categoryViewHolder = new CategoryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, (ProfileNaviViewModel) this.e.getValue(), (ProfileNaviEditorViewModel) this.f.getValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(categoryViewHolder.o, new ACListenerS61S0100000_24(categoryViewHolder, 7));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(categoryViewHolder.q, new ACListenerS82S0100000_46(categoryViewHolder, 1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(categoryViewHolder.u, new ACListenerS82S0100000_46(categoryViewHolder, 2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(categoryViewHolder.f7813t, new ACListenerS82S0100000_46(categoryViewHolder, 3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(categoryViewHolder.y, new ACListenerS82S0100000_46(categoryViewHolder, 4));
            categoryViewHolder.B.setListener(new C08TG() { // from class: X.1Abz
                @Override // X.C08TG
                public final void LIZ(int i2, String str) {
                    ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder2 = categoryViewHolder;
                    Intrinsics.checkNotNull(str);
                    categoryViewHolder2.C2(i2, str);
                    ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder3 = categoryViewHolder;
                    C14OX c14ox = (C14OX) ((LinkedHashMap) categoryViewHolder3.d).get(categoryViewHolder3.f);
                    if (c14ox != null) {
                        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder4 = categoryViewHolder;
                        c14ox.LIZIZ.set(c14ox.LIZ, Integer.valueOf(i2));
                        c14ox.LIZJ.set(c14ox.LIZ, str);
                        C0QT2 c0qt2 = categoryViewHolder4.E;
                        if (c0qt2 != null) {
                            c0qt2.notifyDataSetChanged();
                        }
                    }
                    ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder5 = categoryViewHolder;
                    InterfaceC2187131Ac0 interfaceC2187131Ac0 = categoryViewHolder5.g;
                    if (interfaceC2187131Ac0 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                        interfaceC2187131Ac0 = null;
                    }
                    categoryViewHolder5.s2(interfaceC2187131Ac0, 1);
                    ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder6 = categoryViewHolder;
                    categoryViewHolder6.x2(categoryViewHolder6.f, str);
                }
            });
            return categoryViewHolder;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b72, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.1Aal
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x031b  */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.1Abu] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14) {
        /*
            Method dump skipped, instructions count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorCategoryListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public ProfileNaviEditorCategoryListAdapter(ProfileNaviTab data, InterfaceC2186351Aak listener, Fragment fragment) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = data;
        this.b = listener;
        this.c = fragment;
        this.d = true;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 104));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 103));
        this.f = lazy;
        ((BaseJediViewModel) lazy.getValue()).Zk1(fragment, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorCategoryListAdapter.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getUpdateCategoryKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setUpdateCategoryKey((String) obj2);
            }
        }, new SubscriptionConfig(), new ALambdaS930S0100000_46(this, 59));
    }

    @Override // X.InterfaceC1033200cst
    public final void LLJJIJI(InterfaceC2186101AaL selectable, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("点击选择 ");
        sb.append(selectable.getKey());
        C2186281Aad.LIZ(StringBuilderCache.release(sb));
        if (z) {
            int size = this.a.getChildren().size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(this.a.getChildren().get(i).getKey(), str)) {
                    this.b.iD(selectable, z, i, z2);
                }
            }
            return;
        }
        this.b.iD(selectable, z, -1, z2);
    }
}
