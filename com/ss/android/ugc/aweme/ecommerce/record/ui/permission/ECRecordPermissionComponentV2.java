package com.ss.android.ugc.aweme.ecommerce.record.ui.permission;

import X.AbstractC2274651Dts;
import X.C0RE6;
import X.C1DRD;
import X.C2260271DSc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682710QjS;
import X.C683240QkJ;
import X.C683700Ql3;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC682770QjY;
import X.InterfaceC685800QoR;
import X.InterfaceC686860Qq9;
import X.InterfaceC688580Qsv;
import X.InterfaceC688630Qt0;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC730710Seg;
import Y.ACListenerS543S0100000_16;
import Y.ACListenerS71S1100000_16;
import Y.AObjectS286S0100000_16;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionViewModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECRecordPermissionComponentV2 extends LogicComponent<InterfaceC682770QjY> implements InterfaceC682770QjY, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final ECRecordPermissionComponentV2 d;
    public final FragmentActivity e;
    public final Lazy f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f9663m;
    public final C680160QfL n;
    public final DistinctMutableLiveState o;
    public ECRecordPermissionSceneV2 p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9664t;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC682780QjZ
    public final boolean ol0() {
        if (this.p != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC682780QjZ
    public final boolean Ey0() {
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV2 = this.p;
        if (eCRecordPermissionSceneV2 != null) {
            return eCRecordPermissionSceneV2.isVisible();
        }
        return false;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.g.getValue(this, u[0]);
    }

    public final InterfaceC689590QuY s0() {
        return (InterfaceC689590QuY) this.k.getValue(this, u[4]);
    }

    public final RecordPermissionViewModel u0() {
        return (RecordPermissionViewModel) this.f.getValue();
    }

    public final String t0() {
        String strLIZIZ = C0RE6.LIZIZ(getShortVideoContext());
        if (getShortVideoContext().LJJIZ()) {
            strLIZIZ = "lite_redpacket_theme";
        }
        if (TextUtils.equals(strLIZIZ, "click")) {
            return "fast_shoot";
        }
        return strLIZIZ;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LIZJ(this.e, getShortVideoContext().getEditReportModel().getEnterFrom(), ProfileManager.VERSION, t0());
        if (this.q) {
            CreativeMonitorExperiment.LJII("tools_performance_permission", new ALambdaS86S0110000_16(false, this, 6));
        }
        this.q = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yR0;
        super.onCreate();
        AVPerformance.a.step("av_video_record_init", "PermissionComponentV2#onCreateStart");
        this.q = true;
        CreativeMonitorExperiment.LJII("tools_performance_permission", new ALambdaS900S0100000_16(this, 244));
        if (PermissionUtils.LIZ(this.e).LIZIZ) {
            u0().dl1(true);
            u0().cl1(true);
            u0().el1(CreativePermissionManager.LJIIJJI(1, this.e));
            this.q = false;
            return;
        }
        this.s = false;
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null && (c694510R5yR0 = interfaceC689590QuYS0.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 67));
        }
        whenReady(this, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 245));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        boolean zBooleanValue;
        super.onResume();
        C683240QkJ c683240QkJLIZ = PermissionUtils.LIZ(this.e);
        if (c683240QkJLIZ.LIZIZ) {
            Yn0(null, null, null);
            return;
        }
        RecordPermissionViewModel recordPermissionViewModelU0 = u0();
        Boolean bool = c683240QkJLIZ.LIZ.get("android.permission.CAMERA");
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        recordPermissionViewModelU0.dl1(zBooleanValue);
        RecordPermissionViewModel recordPermissionViewModelU02 = u0();
        Boolean bool2 = c683240QkJLIZ.LIZ.get("android.permission.RECORD_AUDIO");
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        recordPermissionViewModelU02.cl1(zBooleanValue2);
        u0().el1(CreativePermissionManager.LJIIJJI(1, this.e));
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 283));
    }

    public final void uf() {
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV2 = this.p;
        if (eCRecordPermissionSceneV2 != null) {
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            Intrinsics.checkNotNull(eCRecordPermissionSceneV2);
            abstractC2274651Dts.hide(eCRecordPermissionSceneV2);
            x0(true);
        }
        this.o.LJFF(Boolean.FALSE);
        C680160QfL c680160QfL = this.f9663m;
        KProperty<?>[] kPropertyArr = u;
        InterfaceC688950QtW interfaceC688950QtW = (InterfaceC688950QtW) c680160QfL.getValue(this, kPropertyArr[6]);
        if (interfaceC688950QtW != null) {
            interfaceC688950QtW.Lf(true);
        }
        InterfaceC688950QtW interfaceC688950QtW2 = (InterfaceC688950QtW) this.f9663m.getValue(this, kPropertyArr[6]);
        if (interfaceC688950QtW2 != null) {
            interfaceC688950QtW2.OT();
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.n.getValue(this, kPropertyArr[7]);
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.ZS0(true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "toolbarRootApi", "getToolbarRootApi()Lcom/ss/android/ugc/gamora/recorder/toolbar/root/RecordToolbarRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "flashMobStickerApi", "getFlashMobStickerApi()Lcom/ss/android/ugc/aweme/interactsticker/flashmob/RecordFlashMobStickerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ECRecordPermissionComponentV2.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl8);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void x0(boolean z) {
        if (z == this.r) {
            return;
        }
        this.r = z;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = u;
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.h9(z);
        }
        InterfaceC686860Qq9 interfaceC686860Qq9 = (InterfaceC686860Qq9) this.j.getValue(this, kPropertyArr[3]);
        if (interfaceC686860Qq9 != null) {
            interfaceC686860Qq9.L7(z);
        }
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null) {
            interfaceC689590QuYS0.LJJIIJ(z);
        }
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.l.getValue(this, kPropertyArr[5]);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.LJJIIJ(z);
        }
    }

    public final void z0(String str) {
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV2;
        View view;
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV22;
        ViewGroup viewGroup;
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV23;
        View view2;
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV24;
        boolean z = true;
        if ((CreativePermissionManager.LJ(30, this.e) && (((eCRecordPermissionSceneV23 = this.p) != null && (((view2 = eCRecordPermissionSceneV23.i) == null || view2.getVisibility() != 0) && (eCRecordPermissionSceneV24 = this.p) != null && eCRecordPermissionSceneV24.isVisible())) || C683700Ql3.LIZIZ(str))) || (CreativePermissionManager.LIZLLL(30, this.e) && (((eCRecordPermissionSceneV2 = this.p) != null && (((view = eCRecordPermissionSceneV2.d) == null || view.getVisibility() != 0) && (eCRecordPermissionSceneV22 = this.p) != null && eCRecordPermissionSceneV22.isVisible())) || C683700Ql3.LIZ(str)))) {
            z = false;
        }
        if (!z && C682710QjS.LIZ) {
            ECRecordPermissionSceneV2 eCRecordPermissionSceneV25 = this.p;
            if (eCRecordPermissionSceneV25 != null && this.b.isShowing(eCRecordPermissionSceneV25)) {
                this.b.hide(eCRecordPermissionSceneV25);
                this.o.LJFF(Boolean.FALSE);
                return;
            }
            return;
        }
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV26 = this.p;
        if (eCRecordPermissionSceneV26 == null) {
            ECRecordPermissionSceneV2 eCRecordPermissionSceneV27 = new ECRecordPermissionSceneV2(this.a, this);
            this.p = eCRecordPermissionSceneV27;
            AbstractC2274651Dts abstractC2274651Dts = this.b;
            int i = this.c;
            Intrinsics.checkNotNull(eCRecordPermissionSceneV27);
            abstractC2274651Dts.add(i, eCRecordPermissionSceneV27, "RecordPermissionSceneV2");
            this.o.LJFF(Boolean.TRUE);
        } else {
            AbstractC2274651Dts abstractC2274651Dts2 = this.b;
            Intrinsics.checkNotNull(eCRecordPermissionSceneV26);
            abstractC2274651Dts2.show(eCRecordPermissionSceneV26);
            this.o.LJFF(Boolean.TRUE);
        }
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LIZJ(this.e, getShortVideoContext().getEditReportModel().getEnterFrom(), null, t0());
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV28 = this.p;
        if (eCRecordPermissionSceneV28 != null && (viewGroup = eCRecordPermissionSceneV28.c) != null) {
            viewGroup.setVisibility(0);
        }
    }

    public ECRecordPermissionComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.voi;
        this.d = this;
        this.e = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 284));
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC686860Qq9.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.f9663m = C680170QfM.LIZIZ(diContainer, InterfaceC688950QtW.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.o = new DistinctMutableLiveState(null);
        this.q = true;
        this.r = true;
        this.s = true;
        this.f9664t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 282));
    }

    @Override // X.InterfaceC682780QjZ
    public final void ib(String str, List forbiddenPermissions) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(forbiddenPermissions, "forbiddenPermissions");
        boolean zLJIL = CreativePermissionManager.LJIL(CollectionsKt___CollectionsKt.toSet(forbiddenPermissions));
        if (forbiddenPermissions.size() > 1 && !zLJIL) {
            string = this.e.getString(R.string.__res_0x7f11745f, this.e.getString(R.string.__res_0x7f117461));
            Intrinsics.checkNotNull(string);
        } else {
            FragmentActivity fragmentActivity = this.e;
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            if (zLJIL) {
                sb.append(this.e.getString(R.string.__res_0x7f11746e));
            } else {
                Iterator it = forbiddenPermissions.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (TextUtils.equals(str2, "android.permission.CAMERA")) {
                        sb.append(this.e.getString(R.string.__res_0x7f117461));
                    } else if (TextUtils.equals(str2, "android.permission.RECORD_AUDIO")) {
                        sb.append(this.e.getString(R.string.__res_0x7f117464));
                    } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str2))) {
                        sb.append(this.e.getString(R.string.__res_0x7f11746d));
                    }
                }
            }
            objArr[0] = sb.toString();
            string = fragmentActivity.getString(R.string.__res_0x7f11745f, objArr);
            Intrinsics.checkNotNull(string);
        }
        if (forbiddenPermissions.size() > 1 && !zLJIL) {
            string2 = this.e.getString(R.string.__res_0x7f117466);
            Intrinsics.checkNotNull(string2);
        } else {
            FragmentActivity fragmentActivity2 = this.e;
            Object[] objArr2 = new Object[2];
            StringBuilder sb2 = new StringBuilder();
            if (zLJIL) {
                sb2.append(this.e.getString(R.string.__res_0x7f11746e));
            } else {
                Iterator it2 = forbiddenPermissions.iterator();
                while (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    if (TextUtils.equals(str3, "android.permission.CAMERA")) {
                        sb2.append(this.e.getString(R.string.__res_0x7f117461));
                    } else if (TextUtils.equals(str3, "android.permission.RECORD_AUDIO")) {
                        sb2.append(this.e.getString(R.string.__res_0x7f117464));
                    } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str3))) {
                        sb2.append(this.e.getString(R.string.__res_0x7f11746d));
                    }
                }
            }
            objArr2[0] = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            if (zLJIL) {
                sb3.append(this.e.getString(R.string.__res_0x7f11746c));
            } else {
                Iterator it3 = forbiddenPermissions.iterator();
                while (it3.hasNext()) {
                    String str4 = (String) it3.next();
                    if (TextUtils.equals(str4, "android.permission.CAMERA")) {
                        sb3.append(this.e.getString(R.string.__res_0x7f117465));
                    } else if (TextUtils.equals(str4, "android.permission.RECORD_AUDIO")) {
                        sb3.append(this.e.getString(R.string.__res_0x7f117465));
                    } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str4))) {
                        sb3.append(this.e.getString(R.string.__res_0x7f11746b));
                    }
                }
            }
            objArr2[1] = sb3.toString();
            string2 = fragmentActivity2.getString(R.string.__res_0x7f117469, objArr2);
            Intrinsics.checkNotNull(string2);
        }
        FragmentActivity fragmentActivity3 = this.e;
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string;
        c2260271DSc.LIZ = string2;
        c1drd.LIZ(this.e.getString(R.string.__res_0x7f11745b), new ACListenerS543S0100000_16(this, 2));
        c1drd.LIZIZ(this.e.getString(R.string.__res_0x7f11745e), new ACListenerS71S1100000_16(this, str, 0));
        c1drd.LIZ.LJIILL = false;
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(fragmentActivity3, 1406, c1drd);
        Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
        if (buttonLIZLLL != null) {
            buttonLIZLLL.setContentDescription(this.e.getString(R.string.__res_0x7f11745d));
        }
        interfaceC428000GjbLIZ.show();
    }

    @Override // X.InterfaceC682780QjZ
    public final void Yn0(Boolean bool, Boolean bool2, Boolean bool3) {
        RecordPresetResource recordPresetResource;
        InterfaceC688580Qsv interfaceC688580QsvDu0;
        RecordPresetResource recordPresetResource2;
        uf();
        u0().dl1(CreativePermissionManager.LJ(1, this.e));
        u0().cl1(CreativePermissionManager.LIZLLL(1, this.e));
        u0().el1(CreativePermissionManager.LJIIJJI(1, this.e));
        if (this.q) {
            CreativeMonitorExperiment.LJII("tools_performance_permission", new ALambdaS86S0110000_16(true, this, 6));
        }
        this.q = false;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && (recordPresetResource = shortVideoContext.L1) != null && !recordPresetResource.isEmpty() && !this.s) {
            C680160QfL c680160QfL = this.i;
            KProperty<?>[] kPropertyArr = u;
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) c680160QfL.getValue(this, kPropertyArr[2]);
            if (interfaceC688630Qt0 != null && (interfaceC688580QsvDu0 = interfaceC688630Qt0.du0()) != null) {
                interfaceC688580QsvDu0.LJI(false);
                ShortVideoContext shortVideoContext2 = getShortVideoContext();
                if (shortVideoContext2 != null) {
                    recordPresetResource2 = shortVideoContext2.L1;
                } else {
                    recordPresetResource2 = null;
                }
                Intrinsics.checkNotNull(recordPresetResource2);
                interfaceC688580QsvDu0.LIZIZ(recordPresetResource2);
            } else {
                InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) this.i.getValue(this, kPropertyArr[2]);
                if (interfaceC688630Qt02 != null) {
                    interfaceC688630Qt02.b7(false);
                }
            }
            this.s = true;
        }
    }
}
