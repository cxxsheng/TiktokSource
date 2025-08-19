package com.ss.android.ugc.aweme.tools.infini.erase;

import X.AbstractC1375790lnS;
import X.AbstractC2274651Dts;
import X.C0U93;
import X.C0UCH;
import X.C0UCM;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1375760lnP;
import X.C1375770lnQ;
import X.C1375830lnW;
import X.C1375880lnb;
import X.C1375900lnd;
import X.C1375910lne;
import X.C1375920lnf;
import X.C1375930lng;
import X.C1375940lnh;
import X.C1375950lni;
import X.C1375960lnj;
import X.C1375980lnl;
import X.C1375990lnm;
import X.C1376000lnn;
import X.C1376020lnp;
import X.C1376040lnr;
import X.C1376110lny;
import X.C1376130lo0;
import X.C1G59;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C540660L2f;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C760700Tlx;
import X.C768780Tyz;
import X.InterfaceC1375810lnU;
import X.InterfaceC1882870yzK;
import X.InterfaceC429620GmD;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC761990To2;
import X.InterfaceC764920Tsl;
import X.InterfaceC767530Twy;
import X.InterfaceC768210Ty4;
import Y.AObjectS289S0100000_29;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Size;
import android.view.KeyEvent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.EraseSourceResourceManager;
import com.ss.android.ugc.aweme.tools.infini.erase.model.EraseOperateNodeKt;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EraseMobUtils;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class EditEraseComponent extends UISlotComponent<InterfaceC761990To2, EditEraseScene, C1376110lny, C1376130lo0> implements InterfaceC680210QfQ, InterfaceC761990To2, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final EditEraseScene c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13325m;
    public C1375920lnf n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public final C1375990lnm s;

    /* renamed from: t, reason: collision with root package name */
    public final C1375980lnl f13326t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData v;
    public final Lazy w;
    public C1375940lnh x;
    public final Lazy y;
    public final String z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.z;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC761990To2
    public final LiveData<Boolean> isShowing() {
        return this.v;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1376110lny> getDefaultStates() {
        return new ALambdaS860S0100000_29(this, 908);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1376130lo0> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 927);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<EditEraseScene> getSceneInstance() {
        return new ALambdaS860S0100000_29(this, 928);
    }

    public final C1375950lni A0() {
        return (C1375950lni) this.y.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, A[1]);
    }

    public final InterfaceC761440Tn9 t0() {
        return (InterfaceC761440Tn9) this.k.getValue(this, A[9]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, A[0]);
    }

    public final InterfaceC1375810lnU x0() {
        return (InterfaceC1375810lnU) this.h.getValue(this, A[4]);
    }

    public final EraseSourceResourceManager z0() {
        return (EraseSourceResourceManager) this.l.getValue();
    }

    public final boolean B0() {
        C0UCH c0uch = (C0UCH) this.j.getValue(this, A[6]);
        if ((c0uch == null || !c0uch.ZF0() || getCreationData().getEditorData().getPackData().size() <= 1) && !CreationReviewerExtKt.LLLZ(getCreationData())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.onCreate();
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.g.getValue(this, A[3]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ(this.s);
        }
        NetworkStateManager.getInstance().registerChangeListener(this.f13326t);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.g.getValue(this, A[3]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ(this.s);
        }
        NetworkStateManager.getInstance().unRegisterChangeListener(this.f13326t);
        C2268221DjV.LIZ().LJIIL().LJ();
        super.onDestroy();
    }

    public final void D0() {
        String str;
        Size size;
        C1375920lnf c1375920lnf = this.n;
        if (c1375920lnf != null) {
            str = c1375920lnf.LIZJ;
            size = c1375920lnf.LJIIIIZZ;
            if (size != null && str != null && str.length() != 0) {
                x0().Ab0(new C1375760lnP(str, size), null);
                return;
            }
        } else {
            str = null;
            size = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[preUploadEraseSource] Invalid Params: ");
        sb.append(str);
        sb.append(", ");
        sb.append(size);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJI(C1376040lnr.LIZIZ, msg);
    }

    public final void cancel() {
        String str;
        Boolean value = this.u.getValue();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.u.setValue(bool);
        z0().getClass();
        Disposable disposable = ((C1375830lnW) this.f13325m.getValue()).LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        x0().R51();
        EraseSourceResourceManager eraseSourceResourceManagerZ0 = z0();
        C1375920lnf c1375920lnf = this.n;
        if (c1375920lnf != null) {
            str = c1375920lnf.LIZJ;
        } else {
            str = null;
        }
        eraseSourceResourceManagerZ0.LIZIZ(str, null, new ALambdaS860S0100000_29(this, 904), false);
        InterfaceC761440Tn9 interfaceC761440Tn9T0 = t0();
        if (interfaceC761440Tn9T0 != null) {
            interfaceC761440Tn9T0.mF0(u0().r5(), InfiniAIEditConflictType.AI_ERASE);
        }
        hide();
        EraseMobUtils.LIZJ(getCreationData());
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        C0U93 c0u93LIZLLL;
        cancel();
        if (!QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus.LIZ() || !B0() || this.r) {
            u0().rW(C1376020lnp.LIZIZ);
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.i.getValue(this, A[5]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.AE_ERASE);
        }
        if (this.a.isAdded(this.c) && this.a.isShowing(this.c)) {
            this.a.remove(this.c);
        }
    }

    @Override // X.InterfaceC761990To2
    public final void zZ0() {
        InterfaceC741680SwN interfaceC741680SwNR5 = u0().r5();
        if (!interfaceC741680SwNR5.getData().getEraseData().isEraseUsed()) {
            return;
        }
        z0().getClass();
        Disposable disposable = ((C1375830lnW) this.f13325m.getValue()).LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        x0().R51();
        z0().LIZ(interfaceC741680SwNR5);
        InterfaceC761440Tn9 interfaceC761440Tn9T0 = t0();
        if (interfaceC761440Tn9T0 != null) {
            interfaceC761440Tn9T0.mF0(interfaceC741680SwNR5, InfiniAIEditConflictType.AI_ERASE);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditEraseComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditEraseComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditEraseComponent.class, "eraseSourceInfoApi", "getEraseSourceInfoApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseSourceInfoApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditEraseComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditEraseComponent.class, "processApi", "getProcessApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseProcessApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EditEraseComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EditEraseComponent.class, "infiniThumpApi", "getInfiniThumpApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(EditEraseComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(EditEraseComponent.class, "livePhotoApi", "getLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(EditEraseComponent.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public final void E0() {
        String str;
        C1375900lnd c1375900lnd = getState().LIZIZ;
        String str2 = null;
        if (c1375900lnd != null) {
            str = c1375900lnd.LIZJ;
        } else {
            str = null;
        }
        final String strLIZIZ = C1375880lnb.LIZIZ(this.n);
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, strLIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[EditEraseComponent:reqSplitResultSilently] hitCache! curSplitUUID: ");
            sb.append(strLIZIZ);
            C1376000lnn.LIZ(StringBuilderCache.release(sb));
            return;
        }
        C1375920lnf c1375920lnf = this.n;
        if (c1375920lnf != null && (str2 = c1375920lnf.LIZJ) != null && str2.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[EditEraseComponent:reqSplitResultSilently] onStart, curSplitUUID: ");
            sb2.append(strLIZIZ);
            C1376000lnn.LIZ(StringBuilderCache.release(sb2));
            InterfaceC1375810lnU interfaceC1375810lnUX0 = x0();
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            interfaceC1375810lnUX0.Wu0(new C1375770lnQ(creationId, strLIZIZ, str2), new AbstractC1375790lnS() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent$reqSplitResultSilently$1
                @Override // X.AbstractC1375790lnS
                public final void LIZ(String uuid, C1375900lnd c1375900lnd2, String str3) {
                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[EditEraseComponent:reqSplitResultSilently] onResult: ");
                    sb3.append(c1375900lnd2);
                    sb3.append(", curSplitUUID: ");
                    sb3.append(strLIZIZ);
                    sb3.append(", returnUUID: ");
                    sb3.append(uuid);
                    sb3.append(", errorMsg: ");
                    sb3.append(str3);
                    C1376000lnn.LIZ(StringBuilderCache.release(sb3));
                    if (!Intrinsics.areEqual(C1375880lnb.LIZIZ(this.n), uuid)) {
                        return;
                    }
                    this.setState(new ALambdaS913S0100000_29(c1375900lnd2, 761));
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[EditEraseComponent:reqSplitResultSilently] Invalid Params, sourceFilePath: ");
        sb3.append(str2);
        String msg = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJI(C1376040lnr.LIZIZ, msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC761990To2
    public final void LJJLIIIJ() {
        C0U93 c0u93LIZLLL;
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = A;
        C1375930lng c1375930lng = (C1375930lng) ((InterfaceC768210Ty4) c680150QfK.getValue(this, kPropertyArr[2])).Qk0().getValue();
        if (c1375930lng == null) {
            return;
        }
        this.u.setValue(Boolean.TRUE);
        this.o = true;
        if (QuickSwitchEditMultiMaterialOptiUIRememberPlayStatus.LIZ() && B0()) {
            boolean zIsPlaying = u0().isPlaying();
            this.r = zIsPlaying;
            if (zIsPlaying) {
                u0().mj(C1376020lnp.LIZIZ);
            }
        } else {
            u0().mj(C1376020lnp.LIZIZ);
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.i.getValue(this, kPropertyArr[5]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.AE_ERASE);
        }
        show();
        u0().f9().observe(this, new AObjectS289S0100000_29((Function1) this.w.getValue(), 40));
        setState(AFLambdaS387S0000000_29.get$arr$(289));
        setState(new ALambdaS913S0100000_29(this, 767));
        setState(AFLambdaS387S0000000_29.get$arr$(290));
        setState(AFLambdaS387S0000000_29.get$arr$(291));
        this.q = true;
        A0().LIZ();
        this.x = null;
        EraseMobUtils.LJIILL(getCreationData(), EditEraseSwitch.LIZ().getLandingTab(), true);
        String str = c1375930lng.LIZ;
        String strLIZ = c1375930lng.LIZ();
        String strLIZ2 = c1375930lng.LIZ();
        String strLIZ3 = c1375930lng.LIZ();
        WeakReference weakReference = new WeakReference(c1375930lng.LIZJ);
        Size size = c1375930lng.LJ;
        this.n = new C1375920lnf(str, strLIZ, strLIZ2, strLIZ3, weakReference, size, c1375930lng.LJFF, C1375880lnb.LIZJ(c1375930lng.LJI, size), C1375880lnb.LIZLLL(c1375930lng.LJ, EditEraseSwitch.LIZIZ()), c1375930lng.LJII, 512);
        setState(AFLambdaS387S0000000_29.get$arr$(275));
        setState(AFLambdaS387S0000000_29.get$arr$(276));
        setState(new ALambdaS913S0100000_29(c1375930lng, 753));
        if (CreativeLoginDSLKt.LJFF()) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            if (NetworkUtils.isNetworkAvailable(applicationLIZIZ)) {
                E0();
                D0();
            }
        }
        InterfaceC761440Tn9 interfaceC761440Tn9T0 = t0();
        if (interfaceC761440Tn9T0 != null) {
            interfaceC761440Tn9T0.Dr0(u0().r5(), new InfiniAIEditConflictData(InfiniAIEditConflictType.AI_ERASE, null));
        }
    }

    public static Bitmap s0(Bitmap bitmap) {
        int mosaicCompressMaxSide;
        int mosaicCompressMaxSide2 = 1024;
        if (EditEraseSwitch.LIZ().getMosaicCompressMaxSide() >= 0) {
            mosaicCompressMaxSide = EditEraseSwitch.LIZ().getMosaicCompressMaxSide();
        } else {
            mosaicCompressMaxSide = 1024;
        }
        float width = mosaicCompressMaxSide / bitmap.getWidth();
        if (EditEraseSwitch.LIZ().getMosaicCompressMaxSide() >= 0) {
            mosaicCompressMaxSide2 = EditEraseSwitch.LIZ().getMosaicCompressMaxSide();
        }
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(width, mosaicCompressMaxSide2 / bitmap.getHeight());
        int width2 = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(fCoerceAtMost, fCoerceAtMost);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width2, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(int r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.getState()
            X.0lny r0 = (X.C1376110lny) r0
            int r0 = r0.LIZ
            if (r0 != r5) goto Lb
            return
        Lb:
            r3 = 0
            r4.o = r3
            kotlin.jvm.internal.ALambdaS43S0001000_29 r1 = new kotlin.jvm.internal.ALambdaS43S0001000_29
            r0 = 27
            r1.<init>(r5, r0)
            r4.setState(r1)
            if (r5 != 0) goto L4d
            com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene r0 = r4.c
            com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView r0 = r0.i
            r2 = 1
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView$Selected r0 = r0.l
            java.util.List<X.0loE> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
        L39:
            kotlin.jvm.internal.ALambdaS37S0010000_29 r1 = new kotlin.jvm.internal.ALambdaS37S0010000_29
            r0 = 15
            r1.<init>(r2, r0)
            r4.setState(r1)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.getCreationData()
            com.ss.android.ugc.aweme.tools.infini.erase.utils.EraseMobUtils.LJIILL(r0, r5, r3)
            return
        L4b:
            r1 = 0
            goto L31
        L4d:
            r2 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent.I0(int):void");
    }

    public final void N0(Function0<Unit> function0) {
        C1375940lnh c1375940lnh;
        C1375920lnf c1375920lnf = this.n;
        if (c1375920lnf != null && (c1375940lnh = this.x) != null && !Intrinsics.areEqual(c1375920lnf.LJIIJ, c1375940lnh.LJI.LIZJ.LIZ)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmapLLJJIJIIJIL = this.c.LLJJIJIIJIL(c1375920lnf.LIZLLL, c1375920lnf.LJII);
            if (bitmapLLJJIJIIJIL == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            sb.append(C760700Tlx.LIZ(creationId));
            sb.append(File.separator);
            sb.append("source_");
            sb.append(System.currentTimeMillis());
            sb.append(".jpg");
            String strRelease = StringBuilderCache.release(sb);
            boolean zLJII = C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapLLJJIJIIJIL, new File(strRelease));
            if (zLJII) {
                this.n = C1375920lnf.LIZ(c1375920lnf, strRelease, c1375940lnh.LJI.LIZJ.LIZ, 1019);
                postState(AFLambdaS387S0000000_29.get$arr$(313));
                C1375920lnf c1375920lnf2 = this.n;
                Intrinsics.checkNotNull(c1375920lnf2);
                C1375900lnd c1375900lndLIZ = null;
                C1375920lnf sourceInfo = C1375920lnf.LIZ(c1375920lnf2, null, null, 2047);
                C1375900lnd c1375900lnd = getState().LIZIZ;
                if (c1375900lnd != null) {
                    c1375900lndLIZ = C1375900lnd.LIZ(c1375900lnd, null, false, null, 31);
                }
                String uuid = c1375940lnh.LIZ;
                boolean z = c1375940lnh.LIZIZ;
                int i = c1375940lnh.LIZJ;
                C1375910lne c1375910lne = c1375940lnh.LJFF;
                C1375960lnj selectRegion = c1375940lnh.LJI;
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
                Intrinsics.checkNotNullParameter(selectRegion, "selectRegion");
                this.x = new C1375940lnh(uuid, z, i, sourceInfo, c1375900lndLIZ, c1375910lne, selectRegion);
                function0.invoke();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[updateSourceIfMosaicChanged] totalCost: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append(", success: ");
            sb2.append(zLJII);
            sb2.append(", newPath: ");
            sb2.append(strRelease);
            C1376000lnn.LIZ(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0lnm] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0lnl] */
    public EditEraseComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        EditEraseScene editEraseScene = new EditEraseScene();
        attachStateAndAction(editEraseScene);
        this.c = editEraseScene;
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC768210Ty4.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC1375810lnU.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        C680170QfM.LIZIZ(diContainer, C0UCM.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC764920Tsl.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 914));
        this.f13325m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 909));
        this.o = true;
        this.p = -1;
        this.q = true;
        this.r = true;
        this.s = new InterfaceC429700GmL() { // from class: X.0lnm
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && Intrinsics.areEqual(this.a.v.getValue(), Boolean.TRUE)) {
                    this.a.cancel();
                    return true;
                }
                return false;
            }
        };
        this.f13326t = new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0lnl
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                if (Intrinsics.areEqual(this.a.v.getValue(), Boolean.TRUE) && this.a.getState().LIZIZ == null && NetworkStateManager.getInstance().LIZ()) {
                    EditEraseComponent editEraseComponent = this.a;
                    editEraseComponent.E0();
                    editEraseComponent.D0();
                }
            }
        };
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.u = mutableLiveData;
        this.v = mutableLiveData;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 910));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 930));
        this.z = "InfiniEditEraseComponent";
    }

    public final void F0(C1375920lnf c1375920lnf, Function0<C1375940lnh> function0) {
        C1375940lnh c1375940lnhLIZJ = this.x;
        if (c1375940lnhLIZJ == null) {
            c1375940lnhLIZJ = EraseOperateNodeKt.LIZJ(getState().LIZ, c1375920lnf, getState().LIZIZ, getState().LIZJ);
        }
        C1375940lnh c1375940lnhInvoke = function0.invoke();
        if (c1375940lnhLIZJ.LIZIZ && !c1375940lnhInvoke.LIZIZ) {
            C1375950lni c1375950lniA0 = A0();
            c1375950lniA0.LIZLLL().clear();
            c1375950lniA0.LIZIZ().clear();
            c1375950lniA0.LIZJ().clear();
            c1375950lniA0.LJIIIIZZ();
        } else {
            C1375950lni c1375950lniA02 = A0();
            c1375950lniA02.getClass();
            if (!c1375940lnhLIZJ.LIZIZ) {
                c1375950lniA02.LIZLLL().clear();
                if (c1375950lniA02.LJ().size() >= c1375950lniA02.LIZ) {
                    c1375950lniA02.LJ().removeFirst();
                }
                c1375950lniA02.LJ().addLast(c1375940lnhLIZJ);
                c1375950lniA02.LIZIZ().clear();
                c1375950lniA02.LIZJ().clear();
                c1375950lniA02.LJIIIIZZ();
            } else {
                int size = c1375950lniA02.LIZLLL().size();
                int size2 = c1375950lniA02.LJ().size();
                if (size + size2 >= c1375950lniA02.LIZ) {
                    if (size2 > 0) {
                        c1375950lniA02.LJ().removeFirst();
                    } else {
                        c1375950lniA02.LIZLLL().removeFirst();
                    }
                }
                c1375950lniA02.LIZLLL().addLast(c1375940lnhLIZJ);
                c1375950lniA02.LIZIZ().clear();
                c1375950lniA02.LIZJ().clear();
                c1375950lniA02.LJIIIIZZ();
            }
            C1376000lnn.LIZ("[EraseUndoRedoManager:addNewNode] undoMaskSize: " + c1375950lniA02.LIZLLL().size() + ", undoResultSize: " + c1375950lniA02.LJ().size() + ", redoMaskSize: " + c1375950lniA02.LIZIZ().size() + ", redoResultSize: " + c1375950lniA02.LIZJ().size() + ", node: " + c1375940lnhLIZJ);
        }
        this.x = c1375940lnhInvoke;
    }
}
