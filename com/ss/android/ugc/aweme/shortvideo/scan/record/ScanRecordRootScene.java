package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.AbstractC2274651Dts;
import X.AbstractC698790RMk;
import X.C0GR4;
import X.C0GX3;
import X.C0RLL;
import X.C0RLX;
import X.C0RLY;
import X.C0RNH;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C697550RHq;
import X.C698770RMi;
import X.C698880RMt;
import X.C698890RMu;
import X.C698900RMv;
import X.InterfaceC680210QfQ;
import X.InterfaceC684340Qm5;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC698430RLa;
import X.InterfaceC698560RLn;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.tile.ITileService;
import com.bytedance.android.ug.legacy.api.tile.TileGuideType;
import com.bytedance.android.ug.legacy.tile.TileServiceImpl;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanRecordRootScene extends AbstractC2274651Dts implements InterfaceC680210QfQ, C0GR4 {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final InterfaceC698430RLa b;
    public final C0RLX c;
    public final C0RLY d;
    public final boolean e;
    public C698770RMi f;
    public C0RLL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12526m;
    public final InterfaceC698560RLn n;
    public final VisualImageGuideTracker o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC684340Qm5 LLJJIJIIJIL() {
        return (InterfaceC684340Qm5) this.h.getValue(this, p[0]);
    }

    public final InterfaceC688550Qss LLJJIJIL() {
        return (InterfaceC688550Qss) this.i.getValue(this, p[1]);
    }

    public final InterfaceC687550QrG LLJJJ() {
        return (InterfaceC687550QrG) this.j.getValue(this, p[2]);
    }

    public final Intent LLJJJIL() {
        return (Intent) this.l.getValue(this, p[4]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.k.getValue(this, p[3]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJJL("resume");
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        C698770RMi c698770RMi = this.f;
        if (c698770RMi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanCoreApiComponent");
            c698770RMi = null;
        }
        c698770RMi.Nh("pause");
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
        this.d.clear();
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity).X(this);
        } else {
            if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
                InterfaceC684340Qm5 interfaceC684340Qm5LLJJIJIIJIL = LLJJIJIIJIL();
                if (interfaceC684340Qm5LLJJIJIIJIL == null) {
                    return;
                }
                interfaceC684340Qm5LLJJIJIIJIL.X(this);
                return;
            }
            InterfaceC688550Qss interfaceC688550QssLLJJIJIL = LLJJIJIL();
            if (interfaceC688550QssLLJJIJIL == null) {
                return;
            }
            interfaceC688550QssLLJJIJIL.X(this);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanRecordRootScene.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/ScanLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanRecordRootScene.class, "callbackRegisterApiOld", "getCallbackRegisterApiOld()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanRecordRootScene.class, "cameraCoreApiComponent", "getCameraCoreApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanRecordRootScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanRecordRootScene.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl5);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LLJJL(String str) {
        String str2;
        C0RLL c0rll = this.g;
        if (c0rll != null && c0rll.a.isShowing(c0rll.p)) {
            return;
        }
        C698770RMi c698770RMi = null;
        if (Intrinsics.areEqual(getShortVideoContext().LJJ().k, "qr_code")) {
            C698770RMi c698770RMi2 = this.f;
            if (c698770RMi2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanCoreApiComponent");
            } else {
                c698770RMi = c698770RMi2;
            }
            ArrayList<AbstractC698790RMk> arrayList = new ArrayList<>();
            arrayList.add(C698880RMt.LIZLLL);
            arrayList.add(C698900RMv.LIZLLL);
            c698770RMi.cd0(str, arrayList);
            return;
        }
        if (!Intrinsics.areEqual(getShortVideoContext().LJJ().k, "scan") && (str2 = getShortVideoContext().LJJ().k) != null && str2.length() != 0) {
            return;
        }
        C698770RMi c698770RMi3 = this.f;
        if (c698770RMi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanCoreApiComponent");
        } else {
            c698770RMi = c698770RMi3;
        }
        ArrayList<AbstractC698790RMk> arrayList2 = new ArrayList<>();
        arrayList2.add(C698890RMu.LIZLLL);
        c698770RMi.cd0(str, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x017e  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene.onActivityCreated(android.os.Bundle):void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (i != 10001) {
            if (i != 10002) {
                return false;
            }
            this.n.d("Scan-Route", "return record from search history");
            return true;
        }
        this.n.d("Scan-Route", "return record from search result");
        ScanMobHelper.LIZIZ = true;
        ITileService iTileServiceLJIIIZ = TileServiceImpl.LJIIIZ();
        TileGuideType tileGuideType = TileGuideType.SCAN_OBJECT;
        if (iTileServiceLJIIIZ.LJ(tileGuideType)) {
            TileServiceImpl.LJIIIZ().LIZ(requireActivity(), tileGuideType);
        }
        return true;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2RequireActivity).LLIIZ(this);
        } else if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            InterfaceC684340Qm5 interfaceC684340Qm5LLJJIJIIJIL = LLJJIJIIJIL();
            if (interfaceC684340Qm5LLJJIJIIJIL != null) {
                interfaceC684340Qm5LLJJIJIIJIL.LLIIZ(this);
            }
        } else {
            InterfaceC688550Qss interfaceC688550QssLLJJIJIL = LLJJIJIL();
            if (interfaceC688550QssLLJJIJIL != null) {
                interfaceC688550QssLLJJIJIL.LLIIZ(this);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e9b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public ScanRecordRootScene(ObjectContainer diContainer, InterfaceC698430RLa scanBaseContext, C0RNH scanResultRepo, C0RLY scanHistoryRepo, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(scanBaseContext, "scanBaseContext");
        Intrinsics.checkNotNullParameter(scanResultRepo, "scanResultRepo");
        Intrinsics.checkNotNullParameter(scanHistoryRepo, "scanHistoryRepo");
        this.a = diContainer;
        this.b = scanBaseContext;
        this.c = scanResultRepo;
        this.d = scanHistoryRepo;
        this.e = z;
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC684340Qm5.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.k = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.l = C680170QfM.LIZ(diContainer, Intent.class);
        scanBaseContext.log();
        this.n = C697550RHq.LIZ;
        this.o = new VisualImageGuideTracker();
    }
}
