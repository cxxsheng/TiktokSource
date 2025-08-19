package com.ss.android.ugc.aweme.homepage.cta;

import X.C039G;
import X.C0O4K;
import X.C0XW1;
import X.C1100704Cc;
import X.C14U9;
import X.C14VR;
import X.C14VU;
import X.C1BUI;
import X.C20317214Vb;
import X.C20317314Vc;
import X.C20517615Ad;
import X.C20517915Ag;
import X.C20518015Ah;
import X.C2209671BTm;
import X.C788130Up6;
import X.C853203Ex;
import X.C966080b8d;
import X.InterfaceC20517815Af;
import X.InterfaceC2254871D7i;
import X.InterfaceC853660XUb;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.cta.MFTopCornerComponent;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;
import com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceViewCreator;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MFTopCornerComponent extends ViewBaseComponent<C2209671BTm> implements InterfaceC853660XUb {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ Collection f10364m;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 172));
    public ViewGroup e;
    public ViewGroup f;
    public C20317214Vb g;
    public C20517615Ad h;
    public boolean i;
    public boolean j;
    public boolean k;
    public Boolean l;

    static {
        ArrayList arrayList = new ArrayList(5);
        f10364m = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(204, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(205, 0, State.ON_PAUSE, false, "onPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), f10364m);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFTopCornerComponent";
    }

    @Override // X.InterfaceC853660XUb
    public final Map<String, InterfaceC20517815Af> v01() {
        C20517615Ad c20517615Ad = this.h;
        if (c20517615Ad != null) {
            return c20517615Ad.LIZJ();
        }
        return null;
    }

    public final InterfaceC20517815Af LLIIJLIL(String str) {
        C20517615Ad c20517615Ad = this.h;
        if (c20517615Ad != null) {
            return c20517615Ad.LIZLLL(str);
        }
        return null;
    }

    @Override // X.InterfaceC853660XUb
    public final boolean KX(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null && interfaceC20517815AfLLIIJLIL.isVisible()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC853660XUb
    public final View PB0(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            return interfaceC20517815AfLLIIJLIL.getContentContainerView();
        }
        return null;
    }

    @Override // X.InterfaceC853660XUb
    public final int av(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            return interfaceC20517815AfLLIIJLIL.getShowingBadgeType();
        }
        return -1;
    }

    @Override // X.InterfaceC853660XUb
    public final ImageView kG(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            return interfaceC20517815AfLLIIJLIL.getIconView();
        }
        return null;
    }

    @Override // X.InterfaceC853660XUb
    public final String ok0(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            return interfaceC20517815AfLLIIJLIL.getBadgeContent();
        }
        return null;
    }

    @Override // X.InterfaceC853660XUb
    public final boolean xT0(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null && interfaceC20517815AfLLIIJLIL.isAnyBadgeShowing()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC853660XUb
    public final View z1(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            return interfaceC20517815AfLLIIJLIL.getView();
        }
        return null;
    }

    public final void LLIILZL(float f) {
        C20517615Ad c20517615Ad = this.h;
        if (c20517615Ad != null) {
            Iterator it = ((LinkedHashMap) c20517615Ad.LIZJ()).entrySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC20517815Af) ((Map.Entry) it.next()).getValue()).setIconViewAlpha(f);
            }
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void a91(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append("HomeSideBarEntranceNew-showPendantView");
        sb.append(" showCustomView");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.showCustomView(true);
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void GE(String entranceId) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        C20317214Vb c20317214Vb = this.g;
        if (c20317214Vb != null) {
            Iterator it = ((ArrayList) c20317214Vb.LIZ.LIZIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C20518015Ah) next).LIZ, entranceId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20518015Ah c20518015Ah = (C20518015Ah) next;
            if (c20518015Ah == null) {
                Iterator it2 = ((ArrayList) c20317214Vb.LIZIZ.LIZIZ).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((C20518015Ah) next2).LIZ, entranceId)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                c20518015Ah = (C20518015Ah) next2;
                if (c20518015Ah == null) {
                    return;
                }
            }
            C20317314Vc c20317314Vc = c20518015Ah.LIZJ;
            Intrinsics.checkNotNull(c20317314Vc);
            TopCornerLocation.Position position = new TopCornerLocation(c20317314Vc.LIZ, c20518015Ah.LIZIZ).LIZ;
            if (position == null) {
                return;
            }
            C14VR.LIZ.LIZJ(position);
            LLIIIZ(BuildReason.REBUILD, position);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIJI(com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation.Position r5) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.cta.MFTopCornerComponent.LLIIJI(com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation$Position):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLIIIL(C20317314Vc c20317314Vc) {
        List<C966080b8d> listLIZIZ;
        C20517915Ag c20517915Ag;
        FragmentActivity context = getActivity();
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        int i = C14VU.LIZ[c20317314Vc.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C14VR c14vr = C14VR.LIZ;
                listLIZIZ = C14VR.LIZIZ;
                if (listLIZIZ == null) {
                    listLIZIZ = c14vr.LIZ();
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            C14VR c14vr2 = C14VR.LIZ;
            listLIZIZ = C14VR.LIZJ;
            if (listLIZIZ == null) {
                listLIZIZ = c14vr2.LIZIZ();
            }
        }
        List list = CollectionsKt___CollectionsKt.toList(c20317314Vc.LIZIZ);
        ((ArrayList) c20317314Vc.LIZIZ).clear();
        Iterator<T> it = listLIZIZ.iterator();
        while (true) {
            C20518015Ah c20518015Ah = null;
            if (!it.hasNext()) {
                break;
            }
            C966080b8d c966080b8d = (C966080b8d) it.next();
            String strLIZ = c966080b8d.LIZ();
            Intrinsics.checkNotNullParameter(list, "<this>");
            if (strLIZ != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((C20518015Ah) next).LIZ, strLIZ)) {
                        c20518015Ah = next;
                        break;
                    }
                }
                c20518015Ah = c20518015Ah;
            }
            if (c20518015Ah != null) {
                c20518015Ah.LIZJ = c20317314Vc;
                c20518015Ah.LIZIZ = ((ArrayList) c20317314Vc.LIZIZ).size();
                ((ArrayList) c20317314Vc.LIZIZ).add(c20518015Ah);
            } else {
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindEntrance: ");
                sb.append(c20317314Vc.LIZ);
                sb.append(", ");
                sb.append(c966080b8d.LIZ());
                Log.i("TopCornerEntranceNodeManager", StringBuilderCache.release(sb));
                String strLIZ2 = c966080b8d.LIZ();
                if (strLIZ2 != null) {
                    ConcurrentHashMap<String, C20517915Ag> concurrentHashMap = TopCornerEntrancePreload.LIZ;
                    String strLIZ3 = c966080b8d.LIZ();
                    C20517915Ag c20517915AgLIZ = TopCornerEntrancePreload.LIZIZ.get(strLIZ3);
                    if (c20517915AgLIZ == null) {
                        c20517915AgLIZ = TopCornerEntrancePreload.LIZ.get(strLIZ3);
                    }
                    if (c20517915AgLIZ != null) {
                        C0XW1 c0xw1 = c20517915AgLIZ.a;
                        c0xw1.getClass();
                        c0xw1.LIZ = context;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c966080b8d.LIZ());
                        sb2.append(": ensure from preload");
                        Log.i("TopCornerEntranceNodeManager", StringBuilderCache.release(sb2));
                    } else {
                        c20517915AgLIZ = C14U9.LIZ(context, c966080b8d);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(c966080b8d.LIZ());
                        sb3.append(": ensure from normal build");
                        Log.i("TopCornerEntranceNodeManager", StringBuilderCache.release(sb3));
                        if (c20517915AgLIZ != null) {
                        }
                    }
                    C20518015Ah c20518015Ah2 = new C20518015Ah(strLIZ2);
                    c20518015Ah2.LIZLLL = c20517915AgLIZ;
                    c20518015Ah2.LIZJ = c20317314Vc;
                    c20518015Ah2.LIZIZ = ((ArrayList) c20317314Vc.LIZIZ).size();
                    ((ArrayList) c20317314Vc.LIZIZ).add(c20518015Ah2);
                    C0XW1 c0xw12 = c20517915AgLIZ.a;
                    new TopCornerLocation(c20317314Vc.LIZ, c20518015Ah2.LIZIZ);
                    c0xw12.getClass();
                    C0XW1 c0xw13 = c20517915AgLIZ.a;
                    c0xw13.getClass();
                    c0xw13.LIZLLL = fragment;
                }
            }
        }
        for (C20518015Ah c20518015Ah3 : CollectionsKt___CollectionsKt.subtract(list, CollectionsKt___CollectionsKt.toSet(c20317314Vc.LIZIZ))) {
            InterfaceC2254871D7i interfaceC2254871D7i = c20518015Ah3.LIZLLL;
            if ((interfaceC2254871D7i instanceof C20517915Ag) && (c20517915Ag = (C20517915Ag) interfaceC2254871D7i) != null) {
                c20517915Ag.b = false;
                c20517915Ag.LJIIIZ();
            }
            C20517615Ad c20517615Ad = this.h;
            if (c20517615Ad != null) {
                c20517615Ad.LJFF(c20518015Ah3.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLIILII(TopCornerLocation.Position position) {
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initComponent, position=");
        sb.append(position);
        sb.append(", initedLeft=");
        sb.append(this.i);
        sb.append(", initedRight=");
        sb.append(this.j);
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        if (this.k) {
            c1bui.LJIIIIZZ("MFTopCornerComponent", "call initComponent, but onDestroyCalled, doNoting");
            return;
        }
        boolean z = this.i;
        if (z && this.j) {
            return;
        }
        if (position != TopCornerLocation.Position.LEFT || !z) {
            TopCornerLocation.Position position2 = TopCornerLocation.Position.RIGHT;
            if (position == position2 && this.j) {
                return;
            }
            if (!z && !this.j) {
                View viewRequireView = ((Fragment) this.d.getValue()).requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
                this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id._0y6_res_0x7f0aaf6e);
                this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id._00d_res_0x7f0aafa1);
                C20317214Vb c20317214Vb = new C20317214Vb();
                c20317214Vb.LIZ.LIZJ = this.e;
                c20317214Vb.LIZIZ.LIZJ = this.f;
                this.h = new C20517615Ad(c20317214Vb);
                this.g = c20317214Vb;
            }
            C14VR.LIZ.LIZJ(position);
            LLIIIZ(BuildReason.INITIALIZE, position);
            TopCornerEntranceViewCreator topCornerEntranceViewCreator = TopCornerEntranceViewCreator.LIZ;
            TopCornerEntranceViewCreator.LIZJ = Integer.valueOf(getActivity().hashCode());
            ConcurrentHashMap<String, C20517915Ag> concurrentHashMap = TopCornerEntrancePreload.LIZ;
            try {
                if (position != null) {
                    if (position == position2) {
                        TopCornerEntrancePreload.LIZIZ.clear();
                    } else {
                        TopCornerEntrancePreload.LIZ.clear();
                    }
                } else {
                    TopCornerEntrancePreload.LIZ.clear();
                    TopCornerEntrancePreload.LIZIZ.clear();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.cta.top13", "cle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (!this.i && !this.j && ScreenInBurnStrategyV6Experiment.LIZ()) {
                ((C2209671BTm) getViewModel()).j.observe(getActivity(), new C853203Ex(new ALambdaS925S0100000_41(this, 37)));
            }
            if (position == null) {
                this.i = true;
                this.j = true;
            } else if (position == TopCornerLocation.Position.LEFT) {
                this.i = true;
            } else {
                this.j = true;
            }
        }
    }

    public final void LLIIIZ(BuildReason buildReason, TopCornerLocation.Position position) {
        int i;
        C20317214Vb c20317214Vb = this.g;
        if (c20317214Vb != null) {
            if (position != null && (i = C14VU.LIZ[position.ordinal()]) != -1) {
                if (i != 1) {
                    if (i == 2) {
                        LLIIIL(c20317214Vb.LIZ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    LLIIIL(c20317214Vb.LIZIZ);
                }
            } else {
                LLIIIL(c20317214Vb.LIZ);
                LLIIIL(c20317214Vb.LIZIZ);
            }
        }
        C20517615Ad c20517615Ad = this.h;
        if (c20517615Ad != null) {
            c20517615Ad.LIZ(buildReason, position);
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void WD0(View view, String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Intrinsics.checkNotNullParameter(view, "view");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append("HomeSideBarEntranceNew-showPendantView");
        sb.append(" addCustomView");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.addCustomView(view);
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void ZC0(String entranceId, String caller) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append(caller);
        sb.append(" hideCustomView");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.hideCustomView(true);
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void p91(String entranceId, String caller) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append(caller);
        sb.append(" hideDotAndBadge");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.hideDotAndBadge();
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void PQ(String entranceId, String caller, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append(caller);
        sb.append(" showRedDot");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.showRedDot();
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void bf1(String entranceId, String caller, Function1 function1) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append(caller);
        sb.append(" showTextBadge");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.showTextBadge("金币");
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC853660XUb
    public final void fx(int i, String entranceId, String caller, Function1 function1) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entranceId);
        sb.append('-');
        sb.append(caller);
        sb.append(" showCountBadge");
        c1bui.LIZLLL("MFTopCornerComponent", StringBuilderCache.release(sb));
        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(entranceId);
        if (interfaceC20517815AfLLIIJLIL != null) {
            interfaceC20517815AfLLIIJLIL.showCountBadge(i);
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C20517915Ag c20517915Ag;
        C20517915Ag c20517915Ag2;
        C20517915Ag c20517915Ag3;
        C20517915Ag c20517915Ag4;
        C20517915Ag c20517915Ag5;
        C20517915Ag c20517915Ag6;
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC853660XUb.class, this, activity);
            return;
        }
        if (i == 202) {
            BootHomeStyleService.LIZ.getClass();
            if (!BootHomeStyleService.Companion.LIZ().LIZLLL("top_left") && !BootHomeStyleService.Companion.LIZ().LIZLLL("top_right")) {
                LLIILII(null);
                return;
            }
            if (!BootHomeStyleService.Companion.LIZ().LIZLLL("top_left")) {
                LLIILII(TopCornerLocation.Position.LEFT);
            } else {
                BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.14Ve
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MFTopCornerComponent mFTopCornerComponent = this.a;
                        TopCornerLocation.Position position = TopCornerLocation.Position.LEFT;
                        mFTopCornerComponent.LLIILII(position);
                        this.a.LLIIJI(position);
                    }
                }, "top_left");
            }
            if (!BootHomeStyleService.Companion.LIZ().LIZLLL("top_right")) {
                LLIILII(TopCornerLocation.Position.RIGHT);
                return;
            } else {
                BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.14Vd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MFTopCornerComponent mFTopCornerComponent = this.a;
                        TopCornerLocation.Position position = TopCornerLocation.Position.RIGHT;
                        mFTopCornerComponent.LLIILII(position);
                        this.a.LLIIJI(position);
                    }
                }, "top_right");
                return;
            }
        }
        if (i == 203) {
            C20317214Vb c20317214Vb = this.g;
            if (c20317214Vb != null) {
                if (this.j) {
                    Iterator it = ((ArrayList) c20317214Vb.LIZIZ.LIZIZ).iterator();
                    while (it.hasNext()) {
                        C20518015Ah c20518015Ah = (C20518015Ah) it.next();
                        InterfaceC2254871D7i interfaceC2254871D7i = c20518015Ah.LIZLLL;
                        if ((interfaceC2254871D7i instanceof C20517915Ag) && (c20517915Ag6 = (C20517915Ag) interfaceC2254871D7i) != null) {
                            c20517915Ag6.b = false;
                            c20517915Ag6.LJIIIZ();
                        }
                        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL = LLIIJLIL(c20518015Ah.LIZ);
                        if (interfaceC20517815AfLLIIJLIL != null) {
                            interfaceC20517815AfLLIIJLIL.onDestroy();
                        }
                    }
                }
                if (this.i) {
                    Iterator it2 = ((ArrayList) c20317214Vb.LIZ.LIZIZ).iterator();
                    while (it2.hasNext()) {
                        C20518015Ah c20518015Ah2 = (C20518015Ah) it2.next();
                        InterfaceC2254871D7i interfaceC2254871D7i2 = c20518015Ah2.LIZLLL;
                        if ((interfaceC2254871D7i2 instanceof C20517915Ag) && (c20517915Ag5 = (C20517915Ag) interfaceC2254871D7i2) != null) {
                            c20517915Ag5.b = false;
                            c20517915Ag5.LJIIIZ();
                        }
                        InterfaceC20517815Af interfaceC20517815AfLLIIJLIL2 = LLIIJLIL(c20518015Ah2.LIZ);
                        if (interfaceC20517815AfLLIIJLIL2 != null) {
                            interfaceC20517815AfLLIIJLIL2.onDestroy();
                        }
                    }
                }
                ((ArrayList) c20317214Vb.LIZ.LIZIZ).clear();
                ((ArrayList) c20317214Vb.LIZIZ.LIZIZ).clear();
            }
            C20517615Ad c20517615Ad = this.h;
            if (c20517615Ad != null) {
                c20517615Ad.LIZIZ();
            }
            this.k = true;
            this.l = null;
            return;
        }
        if (i == 204) {
            C20317214Vb c20317214Vb2 = this.g;
            if (c20317214Vb2 != null) {
                if (this.j) {
                    Iterator it3 = ((ArrayList) c20317214Vb2.LIZIZ.LIZIZ).iterator();
                    while (it3.hasNext()) {
                        InterfaceC2254871D7i interfaceC2254871D7i3 = ((C20518015Ah) it3.next()).LIZLLL;
                        if ((interfaceC2254871D7i3 instanceof C20517915Ag) && (c20517915Ag4 = (C20517915Ag) interfaceC2254871D7i3) != null) {
                            c20517915Ag4.LJIIL();
                        }
                    }
                }
                if (this.i) {
                    Iterator it4 = ((ArrayList) c20317214Vb2.LIZ.LIZIZ).iterator();
                    while (it4.hasNext()) {
                        InterfaceC2254871D7i interfaceC2254871D7i4 = ((C20518015Ah) it4.next()).LIZLLL;
                        if ((interfaceC2254871D7i4 instanceof C20517915Ag) && (c20517915Ag3 = (C20517915Ag) interfaceC2254871D7i4) != null) {
                            c20517915Ag3.LJIIL();
                        }
                    }
                }
            }
            this.l = Boolean.TRUE;
            return;
        }
        if (i == 205) {
            C20317214Vb c20317214Vb3 = this.g;
            if (c20317214Vb3 != null) {
                if (this.j) {
                    Iterator it5 = ((ArrayList) c20317214Vb3.LIZIZ.LIZIZ).iterator();
                    while (it5.hasNext()) {
                        InterfaceC2254871D7i interfaceC2254871D7i5 = ((C20518015Ah) it5.next()).LIZLLL;
                        if ((interfaceC2254871D7i5 instanceof C20517915Ag) && (c20517915Ag2 = (C20517915Ag) interfaceC2254871D7i5) != null) {
                            c20517915Ag2.LJIIJ();
                        }
                    }
                }
                if (this.i) {
                    Iterator it6 = ((ArrayList) c20317214Vb3.LIZ.LIZIZ).iterator();
                    while (it6.hasNext()) {
                        InterfaceC2254871D7i interfaceC2254871D7i6 = ((C20518015Ah) it6.next()).LIZLLL;
                        if ((interfaceC2254871D7i6 instanceof C20517915Ag) && (c20517915Ag = (C20517915Ag) interfaceC2254871D7i6) != null) {
                            c20517915Ag.LJIIJ();
                        }
                    }
                }
            }
            this.l = Boolean.FALSE;
        }
    }
}
