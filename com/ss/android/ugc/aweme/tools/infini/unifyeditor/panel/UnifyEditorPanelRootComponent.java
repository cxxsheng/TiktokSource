package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.AbstractC2274651Dts;
import X.C2274291DtI;
import X.C675040QTb;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C764350Trq;
import X.C767720TxH;
import X.C767990Txi;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC767680TxD;
import Y.AObjectS288S0100000_18;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editframe.btc.EditByteBenchHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorPanelRootComponent extends UIStateComponent<InterfaceC767680TxD, C767720TxH, C675040QTb> implements InterfaceC767680TxD, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final String d;
    public final C680150QfK e;
    public final MutableLiveData<Integer> f;
    public final C694510R5y<C767990Txi> g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C767720TxH> getDefaultStates() {
        return new ALambdaS849S0100000_18(this, 827);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C675040QTb> getSceneActions() {
        return new ALambdaS847S0100000_16(this, 1073);
    }

    public final UnifyEditorPanelRootScene t0() {
        return (UnifyEditorPanelRootScene) this.h.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorPanelRootComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((UnifyEditorApi) this.e.getValue(this, i[0])).yf0().observe(this, new AObjectS288S0100000_18(this, 184));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int s0() {
        if (((C764350Trq) ((UnifyEditorApi) this.e.getValue(this, i[0])).yf0().getValue()).LIZ == UnifyEditorApi.Function.CROP) {
            return 0;
        }
        try {
            return C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e8b);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.uni23", "gbotnavbarhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return (int) UIUtils.dip2Px(56.0f);
        }
    }

    public final void u0(Integer num) {
        int iIntValue;
        if (this.b.isShowing(t0())) {
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            UnifyEditorPanelRootScene unifyEditorPanelRootSceneT0 = t0();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.anim.bottom_out;
            }
            abstractC2274651Dts.hide(unifyEditorPanelRootSceneT0, iIntValue);
            EditByteBenchHelper.LJFF();
        }
        setState(AFLambdaS375S0000000_18.get$arr$(289));
    }

    public final void x0(Integer num) {
        boolean zIsAdded = this.b.isAdded(t0());
        int iIntValue = R.anim.bottom_in;
        if (zIsAdded) {
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            UnifyEditorPanelRootScene unifyEditorPanelRootSceneT0 = t0();
            if (num != null) {
                iIntValue = num.intValue();
            }
            abstractC2274651Dts.show(unifyEditorPanelRootSceneT0, iIntValue);
        } else {
            AbstractC2274651Dts abstractC2274651Dts2 = this.b;
            int i2 = this.c;
            UnifyEditorPanelRootScene unifyEditorPanelRootSceneT02 = t0();
            String name = t0().getClass().getName();
            if (num != null) {
                iIntValue = num.intValue();
            }
            abstractC2274651Dts2.add(i2, unifyEditorPanelRootSceneT02, name, iIntValue);
        }
        setState(AFLambdaS375S0000000_18.get$arr$(290));
        EditByteBenchHelper.LIZJ();
    }

    public UnifyEditorPanelRootComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id._3ss_res_0x7f0ac153;
        this.d = "UnifyEditorPanelRootComponent";
        this.e = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.f = new MutableLiveData<>();
        this.g = new C694510R5y<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 828));
    }
}
