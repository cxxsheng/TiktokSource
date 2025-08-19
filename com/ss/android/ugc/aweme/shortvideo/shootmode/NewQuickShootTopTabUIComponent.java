package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687020QqP;
import X.C687030QqQ;
import X.C687160Qqd;
import X.C692320Qyx;
import X.InterfaceC680210QfQ;
import X.InterfaceC682880Qjj;
import X.InterfaceC684500QmL;
import X.InterfaceC687040QqR;
import X.InterfaceC687050QqS;
import X.InterfaceC687120QqZ;
import X.InterfaceC687510QrC;
import X.InterfaceC687590QrK;
import X.InterfaceC688630Qt0;
import X.InterfaceC688730QtA;
import X.InterfaceC691210QxA;
import X.InterfaceC692890Qzs;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabUIComponent;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class NewQuickShootTopTabUIComponent extends UIStateComponent<InterfaceC687590QrK, C687030QqQ, C687020QqP> implements InterfaceC680210QfQ, InterfaceC687590QrK {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final CameraShootMode d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> f12539m;
    public CameraShootMode n;
    public final Function0<C687030QqQ> o;
    public final Function0<C687020QqP> p;
    public final Lazy q;

    @Override // X.InterfaceC687590QrK
    public final CameraShootMode d2() {
        return this.n;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C687030QqQ> getDefaultStates() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C687020QqP> getSceneActions() {
        return this.p;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, r[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, C0R03.class, new ALambdaS900S0100000_16(this, 620));
    }

    public final C0R03 t0() {
        return (C0R03) this.h.getValue(this, r[3]);
    }

    public final InterfaceC692890Qzs u0() {
        return (InterfaceC692890Qzs) this.g.getValue(this, r[2]);
    }

    public final NewQuickShootTopTabScene x0() {
        return (NewQuickShootTopTabScene) this.q.getValue();
    }

    public final InterfaceC687510QrC z0() {
        return (InterfaceC687510QrC) this.k.getValue(this, r[6]);
    }

    @Override // X.InterfaceC687590QrK
    public final int C8() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        NewQuickShootTopTabScene newQuickShootTopTabSceneX0 = x0();
        TabHost tabHost = newQuickShootTopTabSceneX0.d;
        int i = 0;
        if (tabHost == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = tabHost.getLayoutParams();
        TabHost tabHost2 = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.bottomMargin;
        }
        TabHost tabHost3 = newQuickShootTopTabSceneX0.d;
        if (tabHost3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost2 = tabHost3;
        }
        return i + tabHost2.getLayoutParams().height;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "recordUiApiComponent", "getRecordUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "stickerRootApiComponent", "getStickerRootApiComponent()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "quickUploadApiComponent", "getQuickUploadApiComponent()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(NewQuickShootTopTabUIComponent.class, "shootModeApi", "getShootModeApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean s0() {
        InterfaceC691210QxA interfaceC691210QxA;
        if (!z0().Oc0(null) || ((Boolean) u0().isRecording().getValue()).booleanValue() || getShortVideoContext().b.k || !getShortVideoContext().LJI().isEmpty() || (((interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class)) != null && interfaceC691210QxA.aa1()) || C692320Qyx.LIZ())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687590QrK
    public final void zy0(CameraShootMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.n = mode;
    }

    @Override // X.InterfaceC687590QrK
    public final void LJJIIJ(boolean z) {
        int i;
        NewQuickShootTopTabScene newQuickShootTopTabSceneX0 = x0();
        TabHost tabHost = newQuickShootTopTabSceneX0.d;
        if (tabHost != null) {
            if (z) {
                i = 1;
            } else {
                i = 4;
            }
            tabHost.setImportantForAccessibility(i);
            if (!z) {
                TabHost tabHost2 = newQuickShootTopTabSceneX0.d;
                if (tabHost2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                    tabHost2 = null;
                }
                tabHost2.performAccessibilityAction(128, null);
            }
        }
    }

    @Override // X.InterfaceC687590QrK
    public final void j1(final InterfaceC687040QqR interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        NewQuickShootTopTabScene newQuickShootTopTabSceneX0 = x0();
        InterfaceC687050QqS interfaceC687050QqS = new InterfaceC687050QqS() { // from class: X.0QqN
            @Override // X.InterfaceC687050QqS
            public final boolean LIZ(int i, int i2, boolean z) {
                Object objCreateFailure;
                InterfaceC687040QqR interfaceC687040QqR = interceptor;
                NewQuickShootTopTabUIComponent newQuickShootTopTabUIComponent = this;
                try {
                    objCreateFailure = Boolean.valueOf(interfaceC687040QqR.LIZ(((InterfaceC687120QqZ) ((List) newQuickShootTopTabUIComponent.l.getValue()).get(i)).LIZIZ(), ((InterfaceC687120QqZ) ((List) newQuickShootTopTabUIComponent.l.getValue()).get(i2)).LIZIZ(), z));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.shootmode.NewQuickShootTopTabUIComponent$addTabSwitchInterceptor$1", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                return ((Boolean) objCreateFailure).booleanValue();
            }
        };
        newQuickShootTopTabSceneX0.getClass();
        TabHost tabHost = newQuickShootTopTabSceneX0.d;
        if (tabHost != null) {
            tabHost.h.add(interfaceC687050QqS);
        } else {
            ((ArrayList) newQuickShootTopTabSceneX0.k).add(interfaceC687050QqS);
        }
    }

    @Override // X.InterfaceC687590QrK
    public final boolean k(CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        List list = (List) this.l.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC687120QqZ) it.next()).LIZIZ());
        }
        return arrayList.contains(shootMode);
    }

    @Override // X.InterfaceC687590QrK
    public final View Ja(String str) {
        boolean z;
        Object tag;
        NewQuickShootTopTabScene newQuickShootTopTabSceneX0 = x0();
        newQuickShootTopTabSceneX0.getClass();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        View view = null;
        if (z) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) newQuickShootTopTabSceneX0.j.getValue();
        Intrinsics.checkNotNullExpressionValue(viewGroup, "<get-tabContainer>(...)");
        Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            View view2 = next;
            if ((view2 instanceof C687160Qqd) && view2 != null) {
                tag = view2.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, str)) {
                view = next;
                break;
            }
        }
        return view;
    }

    @Override // X.InterfaceC687590QrK
    public final void I1(InterfaceC687120QqZ ui, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.f12539m.onNext(new Pair<>(ui, Boolean.valueOf(z)));
    }

    @Override // X.InterfaceC687590QrK
    public final void O2(boolean z, boolean z2) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded(x0())) {
                this.a.add(this.b, x0(), "NewQuickShootTopTab");
                return;
            } else if (z2) {
                this.a.show(x0(), R.anim.fade_in);
                return;
            } else {
                this.a.show(x0());
                return;
            }
        }
        if (!this.a.isAdded(x0())) {
            return;
        }
        if (z2) {
            this.a.hide(x0(), R.anim.__res_0x7f01048f);
        } else {
            this.a.hide(x0());
        }
    }

    @Override // X.InterfaceC687590QrK
    public final void LLZZLLIL(int i, CameraShootMode to, boolean z) {
        Intrinsics.checkNotNullParameter(to, "to");
        setState(new ALambdaS120S0101000_16(to, i, 9));
        if (!z && this.n != to) {
            ChangeTabMobKt.LIZ(this.c, getShortVideoContext(), this.n.getLabel(), to.getLabel(), i, true);
        }
        this.n = to;
    }

    public NewQuickShootTopTabUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, CameraShootMode parentShootMode, CameraShootMode defaultShootMode) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentShootMode, "parentShootMode");
        Intrinsics.checkNotNullParameter(defaultShootMode, "defaultShootMode");
        this.a = parentScene;
        this.b = R.id.vom;
        this.c = diContainer;
        this.d = parentShootMode;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0R03.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC682880Qjj.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC687510QrC.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 653));
        ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.f12539m = replaySubjectCreate;
        this.n = defaultShootMode;
        this.o = AFLambdaS314S0000000_16.get$arr$(596);
        this.p = new ALambdaS847S0100000_16(this, 652);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 651));
    }
}
