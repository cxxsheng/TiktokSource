package com.ss.android.ugc.gamora.editor.toolbar;

import X.C0R30;
import X.C0S91;
import X.C744800T3j;
import X.InterfaceC719860S5l;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisable;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisableTime;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS101S1000000_53;
import kotlin.jvm.internal.ALambdaS177S1100000_53;
import kotlin.jvm.internal.ALambdaS52S0010000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditToolbarViewModel extends JediViewModel<EditToolbarState> implements InterfaceC719860S5l {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Integer> f13893J;
    public final MutableLiveData<Pair<Integer, String>> a = new MutableLiveData<>();
    public final MutableLiveData<String> b;
    public final MutableLiveData<Drawable> c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Unit> e;
    public final MutableLiveData<String> f;
    public final MutableLiveData<Unit> g;
    public final MutableLiveData<String> h;
    public final MutableLiveData<Drawable> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Unit> k;
    public final MutableLiveData<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f13894m;
    public final MutableLiveData<Unit> n;
    public final MutableLiveData<C744800T3j> o;
    public final MutableLiveData p;
    public long q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13895t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData Cx() {
        return this.k;
    }

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData Wj0() {
        return this.a;
    }

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData cr() {
        return this.l;
    }

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData nk1() {
        return this.j;
    }

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData o61() {
        return this.h;
    }

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData sU() {
        return this.i;
    }

    @Override // X.InterfaceC719860S5l
    public final MutableLiveData sb0() {
        return this.f13894m;
    }

    @Override // X.InterfaceC719860S5l
    public final void WR() {
        this.g.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC719860S5l
    public final void AA0() {
        ((LiveData) this.G.getValue()).postValue(null);
    }

    @Override // X.InterfaceC719860S5l
    public final void d10() {
        setState(AFLambdaS413S0000000_53.get$arr$(353));
    }

    @Override // X.InterfaceC719860S5l
    public final void rg() {
        if (EditButtonClickDisable.getEnable()) {
            this.q = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC719860S5l
    public final boolean c3() {
        if (!EditButtonClickDisable.getEnable() || System.currentTimeMillis() - this.q > EditButtonClickDisableTime.getTime()) {
            return true;
        }
        CreativeMonitorExperiment.LIZLLL(null, 1, "story_publish_button_click_disable click too fast");
        return false;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditToolbarState(new C0R30(), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0);
    }

    public EditToolbarViewModel() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        MutableLiveData<Drawable> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.d = mutableLiveData3;
        MutableLiveData<Unit> mutableLiveData4 = new MutableLiveData<>();
        this.e = mutableLiveData4;
        MutableLiveData<Unit> mutableLiveData5 = new MutableLiveData<>();
        new MutableLiveData();
        MutableLiveData<String> mutableLiveData6 = new MutableLiveData<>();
        this.f = mutableLiveData6;
        MutableLiveData<Unit> mutableLiveData7 = new MutableLiveData<>();
        this.g = mutableLiveData7;
        this.h = mutableLiveData;
        this.i = mutableLiveData2;
        this.j = mutableLiveData3;
        this.k = mutableLiveData4;
        this.l = mutableLiveData5;
        this.f13894m = mutableLiveData6;
        this.n = mutableLiveData7;
        MutableLiveData<C744800T3j> mutableLiveData8 = new MutableLiveData<>();
        this.o = mutableLiveData8;
        this.p = mutableLiveData8;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1020));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1015));
        this.f13895t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1024));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1023));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1018));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1021));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1022));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1016));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1025));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1019));
        this.B = LazyKt__LazyJVMKt.lazy((EditToolbarViewModel$toolbarItemVisibleMap$2) new Function0<Map<Integer, ? extends MutableLiveData<Boolean>>>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel$toolbarItemVisibleMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends MutableLiveData<Boolean>> invoke() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<Integer> list = C0S91.LJFF;
                Iterator<Integer> it = C0S91.LJFF.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(it.next().intValue()), new MutableLiveData());
                }
                return MapsKt__MapsKt.toMap(linkedHashMap);
            }
        });
        this.C = LazyKt__LazyJVMKt.lazy((EditToolbarViewModel$toolbarItemIconMap$2) new Function0<Map<Integer, ? extends MutableLiveData<Integer>>>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel$toolbarItemIconMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends MutableLiveData<Integer>> invoke() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<Integer> list = C0S91.LJFF;
                Iterator<Integer> it = C0S91.LJFF.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(it.next().intValue()), new MutableLiveData());
                }
                return MapsKt__MapsKt.toMap(linkedHashMap);
            }
        });
        this.D = LazyKt__LazyJVMKt.lazy((EditToolbarViewModel$toolbarItemEnableMap$2) new Function0<Map<Integer, ? extends MutableLiveData<Boolean>>>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel$toolbarItemEnableMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends MutableLiveData<Boolean>> invoke() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<Integer> list = C0S91.LJFF;
                Iterator<Integer> it = C0S91.LJFF.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(it.next().intValue()), new MutableLiveData());
                }
                return MapsKt__MapsKt.toMap(linkedHashMap);
            }
        });
        this.E = LazyKt__LazyJVMKt.lazy((EditToolbarViewModel$toolbarItemSelectedMap$2) new Function0<Map<Integer, ? extends MutableLiveData<Boolean>>>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel$toolbarItemSelectedMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends MutableLiveData<Boolean>> invoke() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<Integer> list = C0S91.LJFF;
                Iterator<Integer> it = C0S91.LJFF.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(it.next().intValue()), new MutableLiveData());
                }
                return MapsKt__MapsKt.toMap(linkedHashMap);
            }
        });
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1027));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(380));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1017));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1026));
        this.f13893J = new MutableLiveData<>();
    }

    @Override // X.InterfaceC719860S5l
    public final void An(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 19));
    }

    @Override // X.InterfaceC719860S5l
    public final void Ay0(int i) {
        ((LiveData) this.H.getValue()).postValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC719860S5l
    public final void L80(Drawable value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setState(new ALambdaS937S0100000_53(value, 168));
    }

    public final void Yk1(AVChallenge aVChallenge) {
        setState(new ALambdaS937S0100000_53(aVChallenge, 167));
    }

    public final void Zk1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 16));
    }

    @Override // X.InterfaceC719860S5l
    public final void Zz(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        setState(new ALambdaS101S1000000_53(description, 7));
    }

    public final void al1(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setState(new ALambdaS101S1000000_53(value, 8));
    }

    public final void bl1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 17));
    }

    public final void el1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 21));
    }

    public final void fl1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 22));
    }

    public final void gl1(List<C0S91> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStateImmediate(new ALambdaS937S0100000_53(value, (List<C0S91>) 173));
    }

    @Override // X.InterfaceC719860S5l
    public final void jH(String announcement) {
        Intrinsics.checkNotNullParameter(announcement, "announcement");
        setState(new ALambdaS101S1000000_53(announcement, 6));
    }

    @Override // X.InterfaceC719860S5l
    public final void setPermission(int i) {
        this.f13893J.setValue(Integer.valueOf(i));
    }

    public final void cl1(Drawable value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setState(new ALambdaS937S0100000_53(value, 170));
        this.c.setValue(value);
    }

    public final void dl1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 20));
        this.d.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC719860S5l
    public final void Hx0(int i, String str) {
        this.a.setValue(new Pair<>(Integer.valueOf(i), str));
    }

    @Override // X.InterfaceC719860S5l
    public final void hX(int i, boolean z) {
        LiveData liveData = (LiveData) ((Map) this.B.getValue()).get(Integer.valueOf(i));
        if (liveData != null) {
            liveData.setValue(Boolean.valueOf(z));
        }
    }

    public final void hl1(int i, boolean z) {
        LiveData liveData = (LiveData) ((Map) this.D.getValue()).get(Integer.valueOf(i));
        if (liveData != null) {
            liveData.setValue(Boolean.valueOf(z));
        }
    }

    public final void il1(int i, boolean z) {
        LiveData liveData = (LiveData) ((Map) this.E.getValue()).get(Integer.valueOf(i));
        if (liveData != null) {
            liveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC719860S5l
    public final void rt(Drawable value, String imLivePhotoText) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(imLivePhotoText, "imLivePhotoText");
        setState(new ALambdaS177S1100000_53(value, imLivePhotoText, 2));
    }
}
