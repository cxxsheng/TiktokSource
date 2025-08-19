package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import X.C0R66;
import X.C1323704zw;
import X.C1393040mFH;
import X.C1393080mFL;
import X.C1393100mFN;
import X.C1393120mFP;
import X.C1393210mFY;
import X.C1393230mFa;
import X.C1393250mFc;
import X.C1393260mFd;
import X.C1393410mFs;
import X.C1393650mGG;
import X.C1393760mGR;
import X.C1394050mGu;
import X.C838030WnO;
import X.InterfaceC1392830mEw;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1393150mFS;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393460mFx;
import X.InterfaceC1393520mG3;
import X.InterfaceC1393770mGS;
import X.InterfaceC1393900mGf;
import X.InterfaceC1393990mGo;
import X.InterfaceC1394040mGt;
import X.InterfaceC1394060mGv;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InternalBeautyPanel implements InterfaceC1392830mEw, ByteXGenericLifecycleObserver {
    public final ViewGroup a;
    public final InterfaceC1393240mFb b;
    public ViewGroup c;
    public InterfaceC1393900mGf d;
    public C1393120mFP e;
    public InterfaceC1393460mFx f;
    public C1393080mFL g;
    public InterfaceC1394060mGv h;
    public C1393230mFa i;
    public InterfaceC1393990mGo j;
    public C1393250mFc k;
    public InterfaceC1393150mFS l;

    /* renamed from: m, reason: collision with root package name */
    public C1393760mGR f13065m;
    public InterfaceC1394040mGt n;
    public InterfaceC1393770mGS o;
    public InterfaceC1393520mG3 p;
    public final C1394050mGu q;
    public String r;
    public boolean s;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final InterfaceC1393460mFx LIZ() {
        InterfaceC1393460mFx interfaceC1393460mFx = this.f;
        if (interfaceC1393460mFx != null) {
            return interfaceC1393460mFx;
        }
        Intrinsics.throwUninitializedPropertyAccessException("beautyList");
        return null;
    }

    public final C1393250mFc LIZIZ() {
        C1393250mFc c1393250mFc = this.k;
        if (c1393250mFc != null) {
            return c1393250mFc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("beautyResetBusiness");
        return null;
    }

    public final InterfaceC1393900mGf LIZJ() {
        InterfaceC1393900mGf interfaceC1393900mGf = this.d;
        if (interfaceC1393900mGf != null) {
            return interfaceC1393900mGf;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    @Override // X.InterfaceC1392830mEw
    public final void hide() {
        if (!this.s) {
            return;
        }
        this.s = false;
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZIZ("InternalBeautyPanel hide");
        C1394050mGu c1394050mGu = this.q;
        ComposerBeauty composerBeauty = c1394050mGu.LIZIZ;
        InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
        if (interfaceC1393130mFQ != null) {
            interfaceC1393130mFQ.LJIIIZ(composerBeauty);
        }
        c1394050mGu.LIZIZ = composerBeauty;
        LIZJ().dismiss();
        InterfaceC1393770mGS interfaceC1393770mGS = this.o;
        if (interfaceC1393770mGS != null) {
            interfaceC1393770mGS.onDismiss();
        }
        this.b.LJIILLIIL(true, false, true, new ALambdaS913S0100000_29(this, 585));
    }

    @Override // X.InterfaceC1392830mEw
    public final void show() {
        if (this.s) {
            return;
        }
        this.s = true;
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZIZ("InternalBeautyPanel show");
        LIZ().LIZIZ();
        LIZJ().show();
        InterfaceC1393770mGS interfaceC1393770mGS = this.o;
        if (interfaceC1393770mGS != null) {
            interfaceC1393770mGS.onShow();
        }
        this.r = this.b.LJIILLIIL(false, false, false, null).toString();
    }

    @Override // X.InterfaceC1392830mEw
    public final void setContainer(ViewGroup value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.c = value;
        LIZJ().setContainer(this.c);
    }

    public InternalBeautyPanel(final Context context, ViewGroup viewGroup, final InterfaceC1393240mFb source, final C1393100mFN c1393100mFN) {
        C1393250mFc c1393250mFc;
        this.a = viewGroup;
        this.b = source;
        this.c = viewGroup;
        this.p = c1393100mFN.LIZJ;
        final C1394050mGu c1394050mGu = new C1394050mGu();
        this.q = c1394050mGu;
        final C1393650mGG c1393650mGG = new C1393650mGG();
        InterfaceC1393900mGf interfaceC1393900mGfInvoke = c1393100mFN.LIZLLL.LIZIZ.invoke(context, viewGroup, c1393100mFN);
        this.d = interfaceC1393900mGfInvoke == null ? new C838030WnO(context, viewGroup, c1393100mFN, null) : interfaceC1393900mGfInvoke;
        c1393650mGG.LIZIZ(InterfaceC1393900mGf.class, LIZJ());
        LIZJ().setDismissViewClickListener(new ACListenerS40S0100000_2(this, 4202));
        LIZJ().LIZ();
        this.e = new C1393120mFP(c1394050mGu, c1393650mGG, source, this.o, this.p);
        Function4<? super Context, ? super View, ? super C1393100mFN, ? super C1393120mFP, ? extends InterfaceC1393460mFx> function4 = c1393100mFN.LJ.LJIJ;
        View root = LIZJ().getRoot();
        C1393120mFP c1393120mFP = this.e;
        if (c1393120mFP == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listBusiness");
            c1393120mFP = null;
        }
        InterfaceC1393460mFx interfaceC1393460mFxInvoke = function4.invoke(context, root, c1393100mFN, c1393120mFP);
        if (interfaceC1393460mFxInvoke == null) {
            View root2 = LIZJ().getRoot();
            C1393120mFP listBusiness = this.e;
            if (listBusiness == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listBusiness");
                listBusiness = null;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(root2, "root");
            Intrinsics.checkNotNullParameter(listBusiness, "listBusiness");
            if (c1393100mFN.LJ.LJIIZILJ) {
                interfaceC1393460mFxInvoke = new BeautyModeListView(context, root2, c1393100mFN, listBusiness);
            } else {
                interfaceC1393460mFxInvoke = new InternalBeautyListView(context, root2, c1393100mFN, listBusiness);
            }
        }
        this.f = interfaceC1393460mFxInvoke;
        c1393650mGG.LIZIZ(InterfaceC1393460mFx.class, LIZ());
        this.i = new C1393230mFa(c1394050mGu, c1393650mGG, source, this.o, this.p);
        Function4<? super Context, ? super View, ? super C1393100mFN, ? super C1393230mFa, ? extends InterfaceC1393990mGo> function42 = c1393100mFN.LJFF.LIZ;
        View root3 = LIZJ().getRoot();
        C1393230mFa c1393230mFa = this.i;
        if (c1393230mFa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBarBusiness");
            c1393230mFa = null;
        }
        InterfaceC1393990mGo interfaceC1393990mGoInvoke = function42.invoke(context, root3, c1393100mFN, c1393230mFa);
        if (interfaceC1393990mGoInvoke == null) {
            View root4 = LIZJ().getRoot();
            C1393230mFa c1393230mFa2 = this.i;
            if (c1393230mFa2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarBusiness");
                c1393230mFa2 = null;
            }
            interfaceC1393990mGoInvoke = new C1393210mFY(context, root4, c1393100mFN, c1393230mFa2);
        }
        this.j = interfaceC1393990mGoInvoke;
        c1393650mGG.LIZIZ(InterfaceC1393990mGo.class, interfaceC1393990mGoInvoke);
        final InterfaceC1393770mGS interfaceC1393770mGS = this.o;
        final InterfaceC1393520mG3 interfaceC1393520mG3 = this.p;
        Intrinsics.checkNotNullParameter(source, "source");
        if (c1393100mFN.LJ.LJIIZILJ) {
            c1393250mFc = new C1393250mFc(source, interfaceC1393770mGS, interfaceC1393520mG3, c1394050mGu, c1393650mGG, c1393100mFN) { // from class: X.0mFf
                @Override // X.C1393250mFc
                public final boolean LJII() {
                    Object next;
                    Iterator<T> it = this.LIZ.LJJIIJZLJL().iterator();
                    boolean z = true;
                    while (it.hasNext()) {
                        List<ComposerBeauty> beautyList = ((BeautyCategory) it.next()).getBeautyList();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : beautyList) {
                            if (((ComposerBeauty) obj).isBeautyMode()) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((ComposerBeauty) next).getCategoryExtra().getBeautyModeDefault()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty = (ComposerBeauty) next;
                        if (composerBeauty != null && !composerBeauty.getSelected()) {
                            z = false;
                        }
                    }
                    if (z && super.LJII()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C1393250mFc
                public final void LJIILIIL() {
                    for (BeautyCategory beautyCategory : this.LIZ.LJJIIJZLJL()) {
                        if (this.LIZ.LJJJJZ(beautyCategory)) {
                            Iterator<T> it = beautyCategory.getBeautyList().iterator();
                            while (it.hasNext()) {
                                LJJIFFI((ComposerBeauty) it.next());
                            }
                        }
                    }
                    for (BeautyCategory beautyCategory2 : this.LIZ.LJJIIJZLJL()) {
                        if (this.LIZ.LJJJJZ(beautyCategory2)) {
                            Iterator<T> it2 = beautyCategory2.getBeautyList().iterator();
                            while (it2.hasNext()) {
                                LJIILLIIL((ComposerBeauty) it2.next());
                            }
                        }
                    }
                }

                @Override // X.C1393250mFc
                public final void LJIJJ() {
                    Object next;
                    for (BeautyCategory beautyCategory : this.LIZ.LJJIIJZLJL()) {
                        if (this.LIZ.LJJJJZ(beautyCategory)) {
                            Iterator<T> it = beautyCategory.getBeautyList().iterator();
                            do {
                                next = null;
                                if (!it.hasNext()) {
                                    break;
                                } else {
                                    next = it.next();
                                }
                            } while (!((ComposerBeauty) next).getCategoryExtra().getBeautyModeDefault());
                            ComposerBeauty composerBeauty = (ComposerBeauty) next;
                            if (composerBeauty != null) {
                                LJJIII(composerBeauty, beautyCategory.getBeautyList());
                            } else {
                                List<ComposerBeauty> beautyList = beautyCategory.getBeautyList();
                                if (beautyList != null && !beautyList.isEmpty() && beautyList != null) {
                                    LJJIII(beautyList.get(0), beautyCategory.getBeautyList());
                                }
                            }
                        }
                    }
                }

                @Override // X.C1393250mFc
                public final void LIZ(ComposerBeauty beautyMode) {
                    InterfaceC1393130mFQ interfaceC1393130mFQ;
                    Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
                    C1394050mGu c1394050mGu2 = this.LIZLLL;
                    if (c1394050mGu2 != null && (interfaceC1393130mFQ = c1394050mGu2.LIZ) != null) {
                        interfaceC1393130mFQ.LJ(beautyMode);
                    }
                }

                @Override // X.C1393250mFc
                public final void LJJIFFI(ComposerBeauty beautyMode) {
                    List<ComposerBeauty> childList;
                    Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
                    if (beautyMode.isBeautyMode() && (childList = beautyMode.getChildList()) != null) {
                        for (ComposerBeauty composerBeauty : childList) {
                            boolean zIsCollectionType = composerBeauty.isCollectionType();
                            if (zIsCollectionType) {
                                List<ComposerBeauty> childList2 = composerBeauty.getChildList();
                                if (childList2 != null) {
                                    Iterator<T> it = childList2.iterator();
                                    while (it.hasNext()) {
                                        LJJIIJ(this, (ComposerBeauty) it.next());
                                    }
                                }
                            } else if (!zIsCollectionType) {
                                LJJIIJ(this, composerBeauty);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                }

                @Override // X.C1393250mFc
                public final void LJIILLIIL(ComposerBeauty beautyMode) {
                    boolean z;
                    Object next;
                    boolean z2;
                    Object next2;
                    Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
                    LikeSetArrayList likeSetArrayList = new LikeSetArrayList();
                    LikeSetArrayList<BeautyComposerInfo> likeSetArrayList2 = this.LIZ.LJIL().get(beautyMode.getCategoryExtra().getCategoryId());
                    if (likeSetArrayList2 != null) {
                        likeSetArrayList.addAll(likeSetArrayList2);
                    }
                    Iterator<T> it = likeSetArrayList.iterator();
                    while (it.hasNext()) {
                        String str = ((BeautyComposerInfo) it.next()).c;
                        List<ComposerBeauty> childList = beautyMode.getChildList();
                        if (childList != null) {
                            Iterator<T> it2 = childList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (Intrinsics.areEqual(((ComposerBeauty) next2).getEffect().getEffectId(), str)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty = (ComposerBeauty) next2;
                            if (composerBeauty != null) {
                                LJJII(composerBeauty, null);
                            }
                        }
                    }
                    List<ComposerBeauty> childList2 = beautyMode.getChildList();
                    if (childList2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : childList2) {
                            if (((ComposerBeauty) obj).isCollectionType()) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            ComposerBeauty composerBeauty2 = (ComposerBeauty) it3.next();
                            List<ComposerBeauty> childList3 = composerBeauty2.getChildList();
                            if (childList3 != null) {
                                Iterator<T> it4 = childList3.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        ComposerBeauty composerBeauty3 = (ComposerBeauty) next;
                                        if (composerBeauty3.getExtra().getDefault() && composerBeauty3.getEnable()) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                ComposerBeauty composerBeauty4 = (ComposerBeauty) next;
                                if (composerBeauty4 != null) {
                                    List<ComposerBeauty> childList4 = composerBeauty2.getChildList();
                                    if (childList4 != null) {
                                        for (ComposerBeauty composerBeauty5 : childList4) {
                                            if (Intrinsics.areEqual(composerBeauty4, composerBeauty5) && composerBeauty5.getEnable()) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            composerBeauty5.setSelected(z2);
                                        }
                                    }
                                    if (composerBeauty4.getSelected()) {
                                        this.LIZ.LJJIJIL(composerBeauty4);
                                        this.LIZ.LJJJJI(composerBeauty4);
                                        this.LIZ.LJJJJL(composerBeauty4);
                                        LJIIIIZZ(composerBeauty4);
                                    }
                                    LJJII(composerBeauty4, null);
                                }
                            }
                            List<ComposerBeauty> childList5 = composerBeauty2.getChildList();
                            if (childList5 != null && (!childList5.isEmpty())) {
                                ComposerBeauty composerBeauty6 = childList5.get(0);
                                List<ComposerBeauty> childList6 = composerBeauty2.getChildList();
                                if (childList6 != null) {
                                    for (ComposerBeauty composerBeauty7 : childList6) {
                                        if (Intrinsics.areEqual(composerBeauty6, composerBeauty7) && composerBeauty7.getEnable()) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        composerBeauty7.setSelected(z);
                                    }
                                }
                                if (composerBeauty6.getSelected()) {
                                    this.LIZ.LJJIJIL(composerBeauty6);
                                    this.LIZ.LJJJJI(composerBeauty6);
                                    this.LIZ.LJJJJL(composerBeauty6);
                                    LJIIIIZZ(composerBeauty6);
                                }
                                LJJII(composerBeauty6, null);
                            }
                        }
                    }
                }

                public static final void LJJIIJ(C1393280mFf c1393280mFf, ComposerBeauty composerBeauty) {
                    List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
                    if (items != null && !items.isEmpty()) {
                        Iterator<T> it = items.iterator();
                        while (it.hasNext()) {
                            c1393280mFf.LIZ.LJII(composerBeauty, ((ComposerBeautyExtraBeautify.ItemsBean) it.next()).getTag(), r0.getValue());
                        }
                    }
                }

                public final void LJJIII(ComposerBeauty composerBeauty, List<ComposerBeauty> list) {
                    InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) this.LJ.LIZ(InterfaceC1393460mFx.class);
                    InterfaceC1393990mGo interfaceC1393990mGo = (InterfaceC1393990mGo) this.LJ.LIZ(InterfaceC1393990mGo.class);
                    Iterator<T> it = list.iterator();
                    while (true) {
                        boolean z = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        ComposerBeauty composerBeauty2 = (ComposerBeauty) it.next();
                        if (!Intrinsics.areEqual(composerBeauty, composerBeauty2) || !composerBeauty.getEnable()) {
                            z = false;
                        }
                        composerBeauty2.setSelected(z);
                    }
                    if (interfaceC1393990mGo != null) {
                        interfaceC1393990mGo.LIZIZ(false);
                    }
                    if (interfaceC1393460mFx != null) {
                        interfaceC1393460mFx.LJFF(composerBeauty);
                    }
                    if (composerBeauty.getSelected()) {
                        this.LIZ.LJIIJJI(composerBeauty);
                        this.LIZ.LIZIZ(false);
                        if (interfaceC1393990mGo != null) {
                            interfaceC1393990mGo.LIZ(composerBeauty, true, true, true);
                        }
                        if (interfaceC1393460mFx != null) {
                            C1369810ldo c1369810ldoLJIILL = interfaceC1393460mFx.LJIILL();
                            if (c1369810ldoLJIILL != null) {
                                c1369810ldoLJIILL.LLLLL(composerBeauty.getCategoryExtra().getCategoryId(), false);
                            }
                            C1369810ldo c1369810ldoLJIILL2 = interfaceC1393460mFx.LJIILL();
                            if (c1369810ldoLJIILL2 != null) {
                                c1369810ldoLJIILL2.notifyDataSetChanged();
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(source, interfaceC1393770mGS, interfaceC1393520mG3, c1394050mGu, c1393650mGG, c1393100mFN);
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(c1394050mGu, "beautyBuriedHelper");
                    Intrinsics.checkNotNullParameter(c1393650mGG, "apiManager");
                }
            };
        } else {
            c1393250mFc = new C1393250mFc(source, interfaceC1393770mGS, interfaceC1393520mG3, c1394050mGu, c1393650mGG, c1393100mFN);
        }
        this.k = c1393250mFc;
        InterfaceC1393150mFS interfaceC1393150mFSInvoke = c1393100mFN.LJII.LIZ.invoke(context, LIZJ().getRoot(), c1393100mFN, LIZIZ());
        if (interfaceC1393150mFSInvoke == null) {
            final View root5 = LIZJ().getRoot();
            final C1393250mFc beautyResetBusiness = LIZIZ();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(root5, "root");
            Intrinsics.checkNotNullParameter(beautyResetBusiness, "beautyResetBusiness");
            if (c1393100mFN.LJ.LJIIZILJ) {
                interfaceC1393150mFSInvoke = new C1393260mFd(context, root5, c1393100mFN, beautyResetBusiness) { // from class: X.0mFz
                    @Override // X.C1393260mFd
                    public final void LJIIIIZZ() {
                        this.LIZLLL.LJIL();
                        this.LIZLLL.LJIJJLI();
                        this.LIZLLL.LJIIZILJ();
                        this.LIZLLL.LJIILJJIL();
                        this.LIZLLL.LJIILIIL();
                        this.LIZLLL.LJIJJ();
                        LIZLLL();
                    }

                    @Override // X.C1393260mFd, X.InterfaceC1393150mFS
                    public final boolean LIZ(ComposerBeauty beautyMode) {
                        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
                        return this.LIZLLL.LIZLLL(beautyMode);
                    }

                    @Override // X.C1393260mFd, X.InterfaceC1393150mFS
                    public final void LJFF(ComposerBeauty beautyMode) {
                        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
                        this.LIZLLL.LJJIFFI(beautyMode);
                        this.LIZLLL.LJIILLIIL(beautyMode);
                        this.LIZLLL.LIZ(beautyMode);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, root5, c1393100mFN, beautyResetBusiness);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(root5, "parent");
                        Intrinsics.checkNotNullParameter(c1393100mFN, "viewConfig");
                        Intrinsics.checkNotNullParameter(beautyResetBusiness, "business");
                    }
                };
            } else {
                interfaceC1393150mFSInvoke = new C1393260mFd(context, root5, c1393100mFN, beautyResetBusiness);
            }
        }
        this.l = interfaceC1393150mFSInvoke;
        c1393650mGG.LIZIZ(InterfaceC1393150mFS.class, interfaceC1393150mFSInvoke);
        this.g = new C1393080mFL(source, c1394050mGu, this.p, LIZ());
        Function4<? super Context, ? super View, ? super C1393100mFN, ? super C1393080mFL, ? extends InterfaceC1394060mGv> function43 = c1393100mFN.LJI.LIZ;
        View root6 = LIZJ().getRoot();
        C1393080mFL c1393080mFL = this.g;
        if (c1393080mFL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewBusiness");
            c1393080mFL = null;
        }
        InterfaceC1394060mGv interfaceC1394060mGvInvoke = function43.invoke(context, root6, c1393100mFN, c1393080mFL);
        if (interfaceC1394060mGvInvoke == null) {
            View root7 = LIZJ().getRoot();
            C1393080mFL c1393080mFL2 = this.g;
            if (c1393080mFL2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabViewBusiness");
                c1393080mFL2 = null;
            }
            interfaceC1394060mGvInvoke = new C1393040mFH(context, root7, c1393100mFN, c1393080mFL2);
        }
        this.h = interfaceC1394060mGvInvoke;
        c1393650mGG.LIZIZ(InterfaceC1394060mGv.class, interfaceC1394060mGvInvoke);
        InterfaceC1393770mGS interfaceC1393770mGS2 = this.o;
        InterfaceC1393150mFS interfaceC1393150mFS = this.l;
        if (interfaceC1393150mFS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyResetView");
            interfaceC1393150mFS = null;
        }
        InterfaceC1394060mGv interfaceC1394060mGv = this.h;
        if (interfaceC1394060mGv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyTabView");
            interfaceC1394060mGv = null;
        }
        this.f13065m = new C1393760mGR(source, interfaceC1393770mGS2, c1394050mGu, interfaceC1393150mFS, interfaceC1394060mGv);
        Function4<? super Context, ? super View, ? super C1393100mFN, ? super C1393760mGR, ? extends InterfaceC1394040mGt> function44 = c1393100mFN.LJIIIIZZ.LIZ;
        View root8 = LIZJ().getRoot();
        C1393760mGR c1393760mGR = this.f13065m;
        if (c1393760mGR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableViewBusiness");
            c1393760mGR = null;
        }
        InterfaceC1394040mGt interfaceC1394040mGtInvoke = function44.invoke(context, root8, c1393100mFN, c1393760mGR);
        if (interfaceC1394040mGtInvoke == null) {
            View root9 = LIZJ().getRoot();
            C1393760mGR c1393760mGR2 = this.f13065m;
            if (c1393760mGR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enableViewBusiness");
                c1393760mGR2 = null;
            }
            interfaceC1394040mGtInvoke = new C1393410mFs(context, root9, c1393100mFN, c1393760mGR2);
        }
        this.n = interfaceC1394040mGtInvoke;
        c1393650mGG.LIZIZ(InterfaceC1394040mGt.class, interfaceC1394040mGtInvoke);
        if (context instanceof FragmentActivity) {
            LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(viewGroup, (ComponentActivity) context);
            lifecycleOwnerLIZLLL.getLifecycle().addObserver(this);
            source.LJIIJ().safeObserve(lifecycleOwnerLIZLLL, new AObjectS166S0100000_29(this, 215));
            source.LJIJI().observe(lifecycleOwnerLIZLLL, new C1323704zw(new ALambdaS913S0100000_29(this, 584)));
            source.LJIIZILJ().safeObserve(lifecycleOwnerLIZLLL, new AObjectS166S0100000_29(this, 216));
        }
    }
}
