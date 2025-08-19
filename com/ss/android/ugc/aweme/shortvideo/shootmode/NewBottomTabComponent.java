package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.AbstractC2274651Dts;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687100QqX;
import X.C687130Qqa;
import X.C687160Qqd;
import X.C690140QvR;
import X.C692300Qyv;
import X.C701330RWe;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC687040QqR;
import X.InterfaceC687050QqS;
import X.InterfaceC687120QqZ;
import X.InterfaceC687510QrC;
import X.InterfaceC687580QrJ;
import X.InterfaceC687590QrK;
import X.InterfaceC687600QrL;
import X.InterfaceC688720Qt9;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.lifeservice.PoiTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabComponent;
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
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.ALambdaS14S1110000_16;
import kotlin.jvm.internal.ALambdaS3S2010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class NewBottomTabComponent extends UIStateComponent<InterfaceC687580QrJ, C687130Qqa, C687100QqX> implements InterfaceC687580QrJ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final Lazy i;
    public final ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> j;
    public CameraShootMode k;
    public final C692300Qyv<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12535m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC687580QrJ
    public final C692300Qyv jD0() {
        return this.l;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C687100QqX> getSceneActions() {
        return new ALambdaS847S0100000_16(this, 644);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C687130Qqa> getDefaultStates() {
        return AFLambdaS314S0000000_16.get$arr$(594);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, n[0]);
    }

    public final NewBottomTabScene s0() {
        return (NewBottomTabScene) this.f12535m.getValue();
    }

    public final List<InterfaceC687120QqZ> t0() {
        return (List) this.i.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewBottomTabComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewBottomTabComponent.class, "recordUiApiComponent", "getRecordUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewBottomTabComponent.class, "newQuickShootTopTabApiComponent", "getNewQuickShootTopTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewQuickShootTopTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewBottomTabComponent.class, "newSplitTopTabApiComponent", "getNewSplitTopTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewSplitTopTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewBottomTabComponent.class, "shootModeApi", "getShootModeApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NewBottomTabComponent.class, "switchRootApi", "getSwitchRootApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC687580QrJ
    public final Triple<Integer, Integer, Integer> C6(String str) {
        C687160Qqd c687160Qqd;
        NewBottomTabScene newBottomTabSceneS0 = s0();
        if (newBottomTabSceneS0.f == null || newBottomTabSceneS0.LLJJJIL().getChildCount() <= 0) {
            return null;
        }
        int childCount = newBottomTabSceneS0.LLJJJIL().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(newBottomTabSceneS0.LLJJJIL(), i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) && (c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && Intrinsics.areEqual(str, c687160Qqd.getTag())) {
                return c687160Qqd.getTopRightViewLocation();
            }
        }
        return null;
    }

    @Override // X.InterfaceC687580QrJ
    public final void LJJIIJ(boolean z) {
        int i;
        NewBottomTabScene newBottomTabSceneS0 = s0();
        TabHost tabHost = newBottomTabSceneS0.f;
        if (tabHost != null) {
            if (z) {
                i = 1;
            } else {
                i = 4;
            }
            tabHost.setImportantForAccessibility(i);
            if (!z) {
                TabHost tabHost2 = newBottomTabSceneS0.f;
                if (tabHost2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                    tabHost2 = null;
                }
                tabHost2.performAccessibilityAction(128, null);
            }
        }
    }

    @Override // X.InterfaceC687580QrJ
    public final void PF(List<? extends InterfaceC687120QqZ> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        t0().clear();
        List<InterfaceC687120QqZ> listT0 = t0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : tabList) {
            if (((InterfaceC687120QqZ) obj).LIZLLL() == null) {
                arrayList.add(obj);
            }
        }
        listT0.addAll(arrayList);
        setState(AFLambdaS371S0000000_16.get$arr$(249));
    }

    @Override // X.InterfaceC687580QrJ
    public final void j1(final InterfaceC687040QqR interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        NewBottomTabScene newBottomTabSceneS0 = s0();
        InterfaceC687050QqS interfaceC687050QqS = new InterfaceC687050QqS() { // from class: X.0QqO
            @Override // X.InterfaceC687050QqS
            public final boolean LIZ(int i, int i2, boolean z) {
                Object objCreateFailure;
                InterfaceC687040QqR interfaceC687040QqR = interceptor;
                NewBottomTabComponent newBottomTabComponent = this;
                try {
                    objCreateFailure = Boolean.valueOf(interfaceC687040QqR.LIZ(newBottomTabComponent.t0().get(i).LIZIZ(), newBottomTabComponent.t0().get(i2).LIZIZ(), z));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.shootmode.NewBottomTabComponent$addTabSwitchInterceptor$1", "int", "java/lang/Throwable", ProfileManager.VERSION);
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
        newBottomTabSceneS0.getClass();
        TabHost tabHost = newBottomTabSceneS0.f;
        if (tabHost != null) {
            tabHost.h.add(interfaceC687050QqS);
        } else {
            ((ArrayList) newBottomTabSceneS0.j).add(interfaceC687050QqS);
        }
    }

    @Override // X.InterfaceC687580QrJ
    public final boolean k(CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        List<InterfaceC687120QqZ> listT0 = t0();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listT0, 10));
        Iterator<T> it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC687120QqZ) it.next()).LIZIZ());
        }
        return arrayList.contains(shootMode);
    }

    @Override // X.InterfaceC687580QrJ
    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded(s0())) {
                this.a.add(this.b, s0(), "NewBottomTab");
                C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 643));
                if (RecordComponentsPerfExperiment.LIZ()) {
                    if (C701330RWe.LJJJJI(getShortVideoContext())) {
                        PoiTabMobHelper.LIZ(getShortVideoContext());
                        return;
                    }
                    return;
                }
                PoiTabMobHelper.LIZ(getShortVideoContext());
                return;
            }
            this.a.show(s0());
            return;
        }
        if (!this.a.isAdded(s0())) {
            return;
        }
        this.a.hide(s0());
    }

    @Override // X.InterfaceC687580QrJ
    public final void I1(InterfaceC687120QqZ ui, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.j.onNext(new Pair<>(ui, Boolean.valueOf(z)));
    }

    public NewBottomTabComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.vom;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687590QrK.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC687600QrL.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687510QrC.class);
        C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 645));
        ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.j = replaySubjectCreate;
        this.k = CameraShootMode.SHOOT_MODE_SNAP;
        this.l = new C692300Qyv<>(Boolean.FALSE);
        this.f12535m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 642));
    }

    @Override // X.InterfaceC687580QrJ
    public final void XX0(String uiTag, String str, boolean z) {
        Intrinsics.checkNotNullParameter(uiTag, "uiTag");
        setState(new ALambdaS3S2010000_16(z, uiTag, str, 2));
    }

    @Override // X.InterfaceC687580QrJ
    public final void mf1(View view, String str, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        setState(new ALambdaS14S1110000_16(str, z, view, 3));
    }

    @Override // X.InterfaceC687580QrJ
    public final void nq0(View view, String str, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        setState(new ALambdaS14S1110000_16(str, z, view, 2));
    }

    @Override // X.InterfaceC687580QrJ
    public final void LLZZLLIL(int i, CameraShootMode to, boolean z) {
        Intrinsics.checkNotNullParameter(to, "to");
        setState(new ALambdaS120S0101000_16(to, i, 7));
        if (!z && this.k != to) {
            ChangeTabMobKt.LIZ(this.c, getShortVideoContext(), this.k.getLabel(), to.getLabel(), i, false);
        }
        this.k = to;
    }

    @Override // X.InterfaceC687580QrJ
    public final void Pc(int i, int i2, boolean z) {
        C687160Qqd c687160Qqd;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        NewBottomTabScene newBottomTabSceneS0 = s0();
        TabHost tabHost = newBottomTabSceneS0.f;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.setSelectedTextColor(i2);
        TabHost tabHost2 = newBottomTabSceneS0.f;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost2 = null;
        }
        tabHost2.setNormalTextColor(i);
        int childCount = newBottomTabSceneS0.LLJJJIL().getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(newBottomTabSceneS0.LLJJJIL(), i3);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) && (c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                TabHost tabHost3 = newBottomTabSceneS0.f;
                if (tabHost3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                    tabHost3 = null;
                }
                if (tabHost3.getCurrentIndex() == i3) {
                    TextView textView = c687160Qqd.getTextView();
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c687160Qqd.getContext(), i2));
                    }
                } else {
                    TextView textView2 = c687160Qqd.getTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c687160Qqd.getContext(), i));
                    }
                }
                TextView textView3 = c687160Qqd.getTextView();
                if (textView3 != null) {
                    if (z) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c687160Qqd.getContext(), R.color.__res_0x7f06053a);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
                    }
                    textView3.setShadowLayer(2.0f, 0.0f, 2.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
            }
        }
    }
}
