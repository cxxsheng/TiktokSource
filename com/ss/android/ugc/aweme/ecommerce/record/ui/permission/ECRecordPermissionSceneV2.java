package com.ss.android.ugc.aweme.ecommerce.record.ui.permission;

import X.AbstractC2274651Dts;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683700Ql3;
import X.C692300Qyv;
import X.InterfaceC501700JfB;
import X.InterfaceC680210QfQ;
import X.InterfaceC682770QjY;
import X.InterfaceC689590QuY;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionSceneV2;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionViewModel;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumLogicUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECRecordPermissionSceneV2 extends AbstractC2274651Dts implements InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f9665t;
    public final ObjectContainer a;
    public final ECRecordPermissionComponentV2 b;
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
    public AppCompatImageView f9666m;
    public View n;
    public final C680150QfK o;
    public final Lazy p;
    public final C680150QfK q;
    public final C680160QfL r;
    public boolean s;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC689590QuY LLJJIJIL() {
        return (InterfaceC689590QuY) this.r.getValue(this, f9665t[2]);
    }

    public final InterfaceC682770QjY LLJJJ() {
        return (InterfaceC682770QjY) this.o.getValue(this, f9665t[0]);
    }

    public final RecordPermissionViewModel LLJJJIL() {
        return (RecordPermissionViewModel) this.p.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECRecordPermissionSceneV2.class, "mRecordPermissionApi", "getMRecordPermissionApi()Lcom/ss/android/ugc/aweme/ecommerce/record/ui/permission/ECRecordPermissionApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECRecordPermissionSceneV2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ECRecordPermissionSceneV2.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        f9665t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String P1() {
        /*
            r3 = this;
            X.0QuY r1 = r3.LLJJIJIL()
            r0 = 0
            if (r1 == 0) goto Lb
            java.lang.String r0 = r1.P1()
        Lb:
            X.0QuY r1 = r3.LLJJIJIL()
            if (r1 == 0) goto L22
            boolean r2 = r1.ck()
            r1 = 1
            if (r2 != r1) goto L22
            X.0QuY r0 = r3.LLJJIJIL()
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.t8()
        L22:
            if (r0 != 0) goto L26
        L24:
            java.lang.String r0 = ""
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionSceneV2.P1():java.lang.String");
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

    public final void LLJJIJIIJIL(String str) {
        AbstractC2274651Dts abstractC2274651Dts;
        this.s = true;
        String strP1 = P1();
        if (strP1.length() != 0 || str == null) {
            str = strP1;
        }
        String[] strArr = C683700Ql3.LIZ;
        List listLIZJ = C683700Ql3.LIZJ(getActivity(), str);
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null && abstractC2274651Dts.isShowing(this)) {
            ArrayList arrayList = (ArrayList) listLIZJ;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strLLJJL = LLJJL((String) it.next());
                    Lazy lazy = CreativePermissionMob.LIZ;
                    CreativePermissionMob.LJI(strLLJJL, Boolean.TRUE, null);
                }
                CreativePermissionManager.LJJIFFI(SceneExtensionsKt.LJ(this), (String[]) arrayList.toArray(new String[0]), 1, new InterfaceC501700JfB() { // from class: X.0QjW
                    @Override // X.InterfaceC501700JfB
                    public final void LIZ(List grantedList, List deniedList, List forbiddenList, boolean z) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        Intrinsics.checkNotNullParameter(forbiddenList, "forbiddenList");
                        if (z) {
                            this.LIZ.LLJJJ().Yn0(null, null, null);
                            return;
                        }
                        ECRecordPermissionSceneV2 eCRecordPermissionSceneV2 = this.LIZ;
                        Iterator it2 = grantedList.iterator();
                        while (it2.hasNext()) {
                            String strLLJJL2 = eCRecordPermissionSceneV2.LLJJL((String) it2.next());
                            Lazy lazy2 = CreativePermissionMob.LIZ;
                            CreativePermissionMob.LJ(strLLJJL2, ProfileManager.VERSION, null);
                            CreativePermissionMob.LJFF(strLLJJL2, "confirm");
                            CreativePermissionMob.LJII(strLLJJL2);
                        }
                        ECRecordPermissionSceneV2 eCRecordPermissionSceneV22 = this.LIZ;
                        Iterator it3 = deniedList.iterator();
                        while (it3.hasNext()) {
                            String strLLJJL3 = eCRecordPermissionSceneV22.LLJJL((String) it3.next());
                            Lazy lazy3 = CreativePermissionMob.LIZ;
                            CreativePermissionMob.LJ(strLLJJL3, "2", null);
                            CreativePermissionMob.LJFF(strLLJJL3, "deny");
                            CreativePermissionMob.LJII(strLLJJL3);
                        }
                        ECRecordPermissionSceneV2 eCRecordPermissionSceneV23 = this.LIZ;
                        Iterator it4 = forbiddenList.iterator();
                        while (it4.hasNext()) {
                            String str2 = (String) it4.next();
                            String strLLJJL4 = eCRecordPermissionSceneV23.LLJJL(str2);
                            Lazy lazy4 = CreativePermissionMob.LIZ;
                            CreativePermissionMob.LJ(strLLJJL4, "3", null);
                            CreativePermissionMob.LJFF(strLLJJL4, "deny");
                            CreativePermissionMob.LJII(strLLJJL4);
                            eCRecordPermissionSceneV23.LLJJJ().ib(strLLJJL4, CollectionsKt__CollectionsKt.mutableListOf(str2));
                        }
                    }
                });
            }
        }
    }

    public ECRecordPermissionSceneV2(ObjectContainer diContainer, ECRecordPermissionComponentV2 recordPermissionComponentV2) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(recordPermissionComponentV2, "recordPermissionComponentV2");
        this.a = diContainer;
        this.b = recordPermissionComponentV2;
        this.o = C680170QfM.LIZ(diContainer, InterfaceC682770QjY.class);
        this.p = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 289));
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        new RecordAlbumLogicUtils(diContainer, this, new C692300Qyv(8));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e3  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionSceneV2.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e90, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJLIL(String str, Function0<Unit> function0, Function0<Unit> function02, Function1<? super List<String>, Unit> function1) {
        String str2;
        if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
            str2 = "camera";
        } else if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(str))) {
            str2 = "storage";
        } else {
            str2 = "";
        }
        CreativePermissionManager.LJJII(SceneExtensionsKt.LJ(this), new String[]{str}, 1, new ALambdaS141S1100000_16(str2, (String) function0, (Function0<Unit>) 12), new ALambdaS141S1100000_16(str2, (String) function02, (Function0<Unit>) 13), new ALambdaS141S1100000_16(str2, (String) function1, (Function1<? super List<String>, Unit>) 14));
    }
}
