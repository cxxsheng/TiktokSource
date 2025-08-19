package com.ss.android.ugc.aweme.shortvideo.duet;

import X.AbstractC2274651Dts;
import X.C0GY5;
import X.C0R5P;
import X.C0R66;
import X.C0RQX;
import X.C1345740l0z;
import X.C1382280lxv;
import X.C1DRD;
import X.C2226908hE;
import X.C2274291DtI;
import X.C2311601FTn;
import X.C533890Kq0;
import X.C680150QfK;
import X.C680170QfM;
import X.C684430QmE;
import X.C694510R5y;
import X.C696810REu;
import X.C696830REw;
import X.C696840REx;
import X.C696850REy;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import X.InterfaceC694960R7r;
import X.InterfaceC700400RSp;
import Y.ACListenerS543S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordDuetComponent extends UIStateComponent<InterfaceC700400RSp, DuetLayoutModeState, Unit> implements InterfaceC700400RSp, InterfaceC680210QfQ {
    public static final C696840REx r;
    public static final /* synthetic */ KProperty<Object>[] s;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final ShortVideoContext e;
    public final MutableLiveData<C533890Kq0> f;
    public final DuetLayoutScene g;
    public final Function0<DuetLayoutModeState> h;
    public final Function0<Unit> i;
    public final CompositeDisposable j;
    public final ArrayList<Integer> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Effect f12397m;
    public final Lazy n;
    public final C694510R5y<C2226908hE> o;
    public final LiveState p;
    public final LiveState q;

    @Override // X.InterfaceC700400RSp
    public final LiveState O71() {
        return this.q;
    }

    @Override // X.InterfaceC700400RSp
    public final Effect getCurrentEffect() {
        return this.f12397m;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<DuetLayoutModeState> getDefaultStates() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.i;
    }

    @Override // X.InterfaceC700400RSp
    public final C694510R5y qZ() {
        return this.o;
    }

    @Override // X.InterfaceC700400RSp
    public final LiveState tj1() {
        return this.p;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.c.getValue(this, s[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.j.clear();
        InfiniComposer.Companion.clearDuetOriginCoverBitmap();
    }

    public final InterfaceC692890Qzs s0() {
        return (InterfaceC692890Qzs) this.d.getValue(this, s[1]);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0REx] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDuetComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDuetComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        r = new Object() { // from class: X.0REx
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent$onCreate$8] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        attachStateAndAction(this.g);
        C1382280lxv.LIZ(this.a, R.id.von, this.g, "DuetLayoutModeScene");
        s0().oj0().observe(this, new AObjectS286S0100000_16(this, 173));
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 451));
        getCameraApiComponent().FX0().observe(this, new AObjectS286S0100000_16(this, 174));
        s0().Wv().observe(this, new AObjectS286S0100000_16(this, 175));
        s0().XG().observe(this, new AObjectS286S0100000_16(this, 176));
        s0().DK().observe(this, new AObjectS286S0100000_16(this, 177));
        this.f.observe(this, new AObjectS286S0100000_16(this, 178));
        s0().nU(C684430QmE.class, new InterfaceC694960R7r() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent.onCreate.8
            @Override // X.InterfaceC694960R7r
            public final boolean LIZ(C0R5P event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (!C0RQX.LJJ(RecordDuetComponent.this.e.b.s.j)) {
                    return false;
                }
                C696850REy c696850REy = C1345740l0z.LIZIZ;
                if (!c696850REy.LIZ.getBoolean("green_screen_duet_first_record_flag", false)) {
                    if (c696850REy.LIZIZ == null) {
                        c696850REy.LIZIZ = c696850REy.LIZ.edit();
                    }
                    c696850REy.LIZIZ.putBoolean("green_screen_duet_first_record_flag", true).apply();
                    RecordDuetComponent recordDuetComponent = RecordDuetComponent.this;
                    recordDuetComponent.u0(new ALambdaS847S0100000_16(recordDuetComponent, 455));
                    return true;
                }
                if (RecordDuetComponent.this.l || Intrinsics.areEqual("duet", event.LIZ)) {
                    return false;
                }
                Iterator<Integer> it = RecordDuetComponent.this.k.iterator();
                int iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue += it.next().intValue();
                }
                int i = C1345740l0z.LIZ;
                if (i <= 0) {
                    i = 3000;
                }
                if (iIntValue >= i) {
                    return false;
                }
                RecordDuetComponent recordDuetComponent2 = RecordDuetComponent.this;
                recordDuetComponent2.u0(new ALambdaS847S0100000_16(recordDuetComponent2, 456));
                return true;
            }
        });
        getCameraApiComponent().oS0().observe(this, new AObjectS286S0100000_16(this, 179));
        ShortVideoContext shortVideoContext = this.e;
        if (shortVideoContext.u1) {
            Intrinsics.checkNotNullExpressionValue(shortVideoContext.b.g, "getDurings(...)");
            if (!r1.isEmpty()) {
                ArrayList<Integer> integerArrayList = this.e.b.g.get(r1.size() - 1).recordExtras.getIntegerArrayList("duet_green_screen_appearance_duration");
                if (integerArrayList != null) {
                    this.k.clear();
                    this.k.addAll(integerArrayList);
                }
            }
        }
    }

    @Override // X.InterfaceC700400RSp
    public final void bg1(C2226908hE c2226908hE) {
        this.o.LJI(c2226908hE);
    }

    @Override // X.InterfaceC700400RSp
    public final void Nd0(int i) {
        setState(new ALambdaS31S0001000_16(i, 13));
    }

    @Override // X.InterfaceC700400RSp
    public final void Qv0(Effect effect) {
        setState(new ALambdaS900S0100000_16(effect, 452));
    }

    @Override // X.InterfaceC700400RSp
    public final void Lp(int i) {
        ((MutableStateContainer) this.n.getValue()).LIZLLL(new ALambdaS31S0001000_16(i, 12));
    }

    @Override // X.InterfaceC700400RSp
    public final void LT(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (Intrinsics.areEqual(this.f12397m, effect)) {
            return;
        }
        this.f12397m = effect;
        ((MutableStateContainer) this.n.getValue()).LIZLLL(new ALambdaS900S0100000_16(effect, 448));
    }

    @Override // X.InterfaceC700400RSp
    public final void LIZ(boolean z) {
        if (z) {
            this.a.show(this.g);
            DuetLayoutScene duetLayoutScene = this.g;
            duetLayoutScene.getClass();
            NavigationScene navigationSceneLIZIZ = C0GY5.LIZIZ(duetLayoutScene);
            Activity activity = duetLayoutScene.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ComponentActivity componentActivity = (ComponentActivity) activity;
            Intrinsics.checkNotNullParameter(componentActivity, "default");
            navigationSceneLIZIZ.LLJJJ(C0R66.LJFF(duetLayoutScene, componentActivity, true), duetLayoutScene.y);
            C2311601FTn c2311601FTn = duetLayoutScene.f12396t;
            if (c2311601FTn != null) {
                c2311601FTn.startTransition(new C696830REw());
                return;
            }
            return;
        }
        C2311601FTn c2311601FTn2 = this.g.f12396t;
        if (c2311601FTn2 == null) {
            return;
        }
        c2311601FTn2.endTransition(new C696830REw());
    }

    public final void t0(boolean z) {
        this.l = false;
        if (z) {
            getCameraApiComponent().l0().getEffectController().LIZJ(27561, 0L, 0L, "");
            this.k.clear();
            return;
        }
        getCameraApiComponent().l0().getEffectController().LIZJ(27560, 0L, 0L, "");
        ArrayList<Integer> arrayList = this.k;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList<Integer> arrayList2 = this.k;
        arrayList2.remove(arrayList2.size() - 1);
    }

    public final void u0(Function0<Unit> function0) {
        int i;
        Activity activityLJ = C2274291DtI.LJ(this);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LJIILL = false;
        c1drd.LIZIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f1126bf), new ACListenerS543S0100000_16(function0, 6));
        Activity activityLJ2 = C2274291DtI.LJ(this);
        if (this.e.b.s.s) {
            i = R.string.__res_0x7f1126cf;
        } else {
            i = R.string.__res_0x7f1126c0;
        }
        c1drd.LIZ.LIZ = activityLJ2.getString(i);
        CreativeStyleDialogFactory.LIZ(activityLJ, 1402, c1drd).show();
    }

    public RecordDuetComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.e = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        MutableLiveData<C533890Kq0> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.g = new DuetLayoutScene(diContainer, mutableLiveData, new ALambdaS900S0100000_16(this, 450));
        this.h = AFLambdaS314S0000000_16.get$arr$(501);
        this.i = AFLambdaS314S0000000_16.get$arr$(502);
        this.j = new CompositeDisposable();
        this.k = new ArrayList<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(503));
        this.n = lazy;
        this.o = new C694510R5y<>();
        this.p = ((StateContainer) lazy.getValue()).get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent$effectState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C696810REu) obj).LIZ;
            }
        });
        this.q = ((StateContainer) lazy.getValue()).get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent$layoutDirectionState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C696810REu) obj).LIZIZ;
            }
        });
    }

    @Override // X.InterfaceC700400RSp
    public final void mz0(final int i, final int i2, final int i3) {
        setState(new Function1<DuetLayoutModeState, DuetLayoutModeState>() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent$changeDuetLayoutInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ DuetLayoutModeState invoke(DuetLayoutModeState duetLayoutModeState) {
                DuetLayoutModeState setState = duetLayoutModeState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(i, setState.guideMode, i2, i3, setState.effect, setState.ui);
            }
        });
    }
}
