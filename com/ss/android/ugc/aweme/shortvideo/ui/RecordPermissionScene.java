package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractC2274651Dts;
import X.C0QLV;
import X.C2276541Dwv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683700Ql3;
import X.C687690QrU;
import X.C692300Qyv;
import X.InterfaceC501700JfB;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumLogicUtils;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordPermissionScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] B;
    public boolean A;
    public final ObjectContainer a;
    public final RecordPermissionComponent b;
    public ViewGroup c;
    public View d;
    public AppCompatImageView e;
    public Drawable f;
    public TextView g;
    public AppCompatImageView h;
    public View i;
    public AppCompatImageView j;
    public Drawable k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public AppCompatImageView f12576m;
    public View n;
    public RecordAlbumView o;
    public View p;
    public Space q;
    public final C680150QfK r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f12577t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final C692300Qyv<Integer> w;
    public final RecordAlbumLogicUtils x;
    public final int y;
    public final int z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC689590QuY LLJJIJIL() {
        return (InterfaceC689590QuY) this.u.getValue(this, B[2]);
    }

    public final InterfaceC682730QjU LLJJJ() {
        return (InterfaceC682730QjU) this.r.getValue(this, B[0]);
    }

    public final RecordPermissionViewModel LLJJJIL() {
        return (RecordPermissionViewModel) this.s.getValue();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f12577t.getValue(this, B[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordPermissionScene.class, "mRecordPermissionApi", "getMRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordPermissionScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordPermissionScene.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordPermissionScene.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String P1() {
        /*
            r3 = this;
            X.0QfL r2 = r3.v
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene.B
            r0 = 3
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0QrC r0 = (X.InterfaceC687510QrC) r0
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = r0.d2()
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getUiTag()
            if (r0 == 0) goto L1c
            return r0
        L1c:
            X.0QuY r1 = r3.LLJJIJIL()
            r0 = 0
            if (r1 == 0) goto L27
            java.lang.String r0 = r1.P1()
        L27:
            X.0QuY r1 = r3.LLJJIJIL()
            if (r1 == 0) goto L3e
            boolean r2 = r1.ck()
            r1 = 1
            if (r2 != r1) goto L3e
            X.0QuY r0 = r3.LLJJIJIL()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.t8()
        L3e:
            if (r0 != 0) goto L42
        L40:
            java.lang.String r0 = ""
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene.P1():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLJLIL() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            boolean r0 = X.C0RE4.LJIIJ(r0)
            r4 = 1
            if (r0 != 0) goto L3d
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            java.lang.Boolean r0 = r0.LJJIIJZLJL()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.RecordMicrophonePermissionRequestOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            boolean r0 = r0.LJLLLL()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.b
            com.ss.android.ugc.aweme.shortvideo.DuetContext r0 = r0.s
            boolean r0 = r0.s
            if (r0 != 0) goto L3e
        L3d:
            return r4
        L3e:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r1 = r0.L1
            r3 = 0
            if (r1 == 0) goto L9f
            java.lang.String r0 = r1.getMusicId()
        L4b:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != 0) goto L59
            if (r1 == 0) goto La1
            com.ss.android.ugc.aweme.shortvideo.model.MusicModel r0 = r1.getMusicModel()
            if (r0 == 0) goto La1
        L59:
            android.app.Activity r2 = r5.getActivity()
            boolean r0 = r2 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto La1
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            if (r2 == 0) goto La1
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            boolean r0 = r0.U
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r0 = r0.L1
            if (r0 == 0) goto L9b
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r0.getEffect()
        L79:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L87
            java.lang.String r3 = r0.getShootWay()
        L87:
            boolean r0 = X.C0RQ5.LIZ(r2, r1, r3)
            if (r0 == 0) goto L9d
            r1 = 1
        L8e:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.getShortVideoContext()
            boolean r0 = r0.LJLLLL()
            if (r0 != 0) goto La1
            if (r1 != 0) goto La1
            return r4
        L9b:
            r1 = r3
            goto L79
        L9d:
            r1 = 0
            goto L8e
        L9f:
            r0 = r3
            goto L4b
        La1:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene.LLJLIL():boolean");
    }

    public final String LLJJL(String str) {
        if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
            return "camera";
        }
        if (Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO")) {
            return "mic";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    public final void LLJJIJIIJIL(String str) {
        ArrayList arrayListLIZJ;
        AbstractC2274651Dts abstractC2274651Dts;
        this.A = true;
        String strP1 = P1();
        if (strP1.length() != 0 || str == null) {
            str = strP1;
        }
        ArrayList arrayList = new ArrayList();
        if (LLJLIL()) {
            arrayList.add("android.permission.CAMERA");
            arrayListLIZJ = arrayList;
        } else {
            String[] strArr = C683700Ql3.LIZ;
            arrayListLIZJ = C683700Ql3.LIZJ(getActivity(), str);
        }
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null && abstractC2274651Dts.isShowing(this) && (!arrayListLIZJ.isEmpty())) {
            Iterator it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                String strLLJJL = LLJJL((String) it.next());
                Lazy lazy = CreativePermissionMob.LIZ;
                CreativePermissionMob.LJI(strLLJJL, Boolean.TRUE, null);
            }
            CreativePermissionManager.LJJIFFI(SceneExtensionsKt.LJ(this), (String[]) arrayListLIZJ.toArray(new String[0]), 1, new InterfaceC501700JfB() { // from class: X.0QjV
                @Override // X.InterfaceC501700JfB
                public final void LIZ(List grantedList, List deniedList, List forbiddenList, boolean z) {
                    RecordPermissionComponent recordPermissionComponent;
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    Intrinsics.checkNotNullParameter(forbiddenList, "forbiddenList");
                    if (z) {
                        this.LIZ.LLJJJ().Yn0(null, null, null);
                        return;
                    }
                    RecordPermissionScene recordPermissionScene = this.LIZ;
                    Iterator it2 = grantedList.iterator();
                    while (it2.hasNext()) {
                        String strLLJJL2 = recordPermissionScene.LLJJL((String) it2.next());
                        Lazy lazy2 = CreativePermissionMob.LIZ;
                        CreativePermissionMob.LJ(strLLJJL2, ProfileManager.VERSION, null);
                        CreativePermissionMob.LJFF(strLLJJL2, "confirm");
                        CreativePermissionMob.LJII(strLLJJL2);
                    }
                    RecordPermissionScene recordPermissionScene2 = this.LIZ;
                    Iterator it3 = deniedList.iterator();
                    while (it3.hasNext()) {
                        String strLLJJL3 = recordPermissionScene2.LLJJL((String) it3.next());
                        Lazy lazy3 = CreativePermissionMob.LIZ;
                        CreativePermissionMob.LJ(strLLJJL3, "2", null);
                        CreativePermissionMob.LJFF(strLLJJL3, "deny");
                        CreativePermissionMob.LJII(strLLJJL3);
                        if (C692310Qyw.LIZ(recordPermissionScene2.getShortVideoContext()) && TextUtils.equals(strLLJJL3, "mic") && CreativePermissionManager.LJ(1, ActivityStack.getValidTopActivity()) && (recordPermissionComponent = recordPermissionScene2.b) != null) {
                            recordPermissionComponent.uf();
                        }
                    }
                    RecordPermissionScene recordPermissionScene3 = this.LIZ;
                    Iterator it4 = forbiddenList.iterator();
                    while (it4.hasNext()) {
                        String str2 = (String) it4.next();
                        String strLLJJL4 = recordPermissionScene3.LLJJL(str2);
                        Lazy lazy4 = CreativePermissionMob.LIZ;
                        CreativePermissionMob.LJ(strLLJJL4, "3", null);
                        CreativePermissionMob.LJFF(strLLJJL4, "deny");
                        CreativePermissionMob.LJII(strLLJJL4);
                        recordPermissionScene3.LLJJJ().ib(strLLJJL4, CollectionsKt__CollectionsKt.mutableListOf(str2));
                    }
                }
            });
        }
    }

    public RecordPermissionScene(ObjectContainer diContainer, RecordPermissionComponent recordPermissionComponent) {
        Context sceneContext;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(recordPermissionComponent, "recordPermissionComponent");
        this.a = diContainer;
        this.b = recordPermissionComponent;
        this.r = C680170QfM.LIZ(diContainer, InterfaceC682730QjU.class);
        this.s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS541S0200000_16((Scene) this, this, 74));
        this.f12577t = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        C692300Qyv<Integer> c692300Qyv = new C692300Qyv<>(8);
        this.w = c692300Qyv;
        this.x = new RecordAlbumLogicUtils(diContainer, this, c692300Qyv);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        Scene parentScene = getParentScene();
        if (parentScene != null) {
            sceneContext = parentScene.getSceneContext();
        } else {
            sceneContext = null;
        }
        this.y = aVScreenAdaptPresenter.LJIILJJIL(sceneContext);
        this.z = C2276541Dwv.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029f  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C687690QrU.LIZIZ(R.layout.__res_0x7f0d2e90, activityRequireActivity);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            View viewLIZ = ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d2e90);
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e90, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJLLIL(String str, Function0<Unit> function0, Function0<Unit> function02, Function1<? super List<String>, Unit> function1) {
        String str2;
        if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
            str2 = "camera";
        } else if (Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO")) {
            str2 = "mic";
        } else {
            str2 = "";
        }
        CreativePermissionManager.LJJII(SceneExtensionsKt.LJ(this), new String[]{str}, 1, new ALambdaS141S1100000_16(str2, (String) function0, (Function0<Unit>) 36), new ALambdaS141S1100000_16(str2, (String) function02, (Function0<Unit>) 37), new ALambdaS141S1100000_16(str2, (String) function1, (Function1<? super List<String>, Unit>) 38));
    }
}
