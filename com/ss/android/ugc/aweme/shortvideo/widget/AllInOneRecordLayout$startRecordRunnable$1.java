package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C1DSH;
import X.C2384771IGy;
import X.C683600Qkt;
import X.C692310Qyw;
import X.C694040R4d;
import X.InterfaceC2384731IGu;
import X.InterfaceC501700JfB;
import X.InterfaceC690800QwV;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.IMCameraAudioPermissionFixSetting;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AllInOneRecordLayout$startRecordRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AllInOneRecordLayout a;

    public AllInOneRecordLayout$startRecordRunnable$1(AllInOneRecordLayout allInOneRecordLayout) {
        this.a = allInOneRecordLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        final FragmentActivity fragmentActivity;
        Creation creation2;
        InterfaceC690800QwV interfaceC690800QwVLIZ;
        InterfaceC2384731IGu interfaceC2384731IGu;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        AllInOneRecordLayout allInOneRecordLayout = this.a;
        FragmentActivity fragmentActivity2 = null;
        if (allInOneRecordLayout.V1 && !CreativePermissionManager.LJIILIIL(31, allInOneRecordLayout.P1)) {
            AllInOneRecordLayout allInOneRecordLayout2 = this.a;
            Activity activity = allInOneRecordLayout2.P1;
            if (activity != null && !CreativePermissionManager.LIZLLL(4, activity.getApplicationContext())) {
                Context context = allInOneRecordLayout2.getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) context;
                }
                C2384771IGy.LIZ(fragmentActivity2, new ALambdaS883S0100000_52(activity, 188));
                return;
            }
            return;
        }
        ShortVideoContext shortVideoContext = this.a.H0;
        int i = 1;
        if (shortVideoContext != null && (((creation2 = shortVideoContext.U6) == null || (featureConfig2 = creation2.getFeatureConfig()) == null || (pageCamera2 = featureConfig2.getPageCamera()) == null || (feature2 = pageCamera2.getFeature()) == null || !Intrinsics.areEqual(feature2.getBlockShowMicPermission(), Boolean.TRUE) || Keva.getRepo("im_camera_audio_permision").getBoolean("is_req_audio_per", false)) && (CreativePermissionManager.LJIILIIL(31, this.a.P1) || (C692310Qyw.LIZ(this.a.H0) && CreativePermissionManager.LJ(31, this.a.P1))))) {
            AllInOneRecordLayout allInOneRecordLayout3 = this.a;
            allInOneRecordLayout3.T = false;
            int i2 = allInOneRecordLayout3.r;
            if (i2 != 1000 && i2 != 5) {
                CameraShootSource cameraShootSource = allInOneRecordLayout3.b2;
                if ((cameraShootSource == null || !cameraShootSource.LJI()) && (interfaceC2384731IGu = this.a.R) != null) {
                    interfaceC2384731IGu.onRecordStart();
                }
            } else {
                CameraShootSource cameraShootSource2 = allInOneRecordLayout3.b2;
                if (cameraShootSource2 != null && ((Boolean) cameraShootSource2.LIZLLL.getValue()).booleanValue() && (interfaceC690800QwVLIZ = C683600Qkt.LIZ(cameraShootSource2.LIZ)) != null) {
                    interfaceC690800QwVLIZ.JN(C694040R4d.LIZ);
                } else {
                    InterfaceC2384731IGu interfaceC2384731IGu2 = this.a.R;
                    if (interfaceC2384731IGu2 != null) {
                        interfaceC2384731IGu2.onRecordStart();
                    }
                }
            }
            AllInOneRecordLayout allInOneRecordLayout4 = this.a;
            if (!allInOneRecordLayout4.k) {
                allInOneRecordLayout4.LJJIII(2);
                AllInOneRecordLayout allInOneRecordLayout5 = this.a;
                if (allInOneRecordLayout5.r != 1000) {
                    i = 0;
                }
                allInOneRecordLayout5.LJJII(i);
                this.a.invalidate();
                return;
            }
            return;
        }
        ShortVideoContext shortVideoContext2 = this.a.H0;
        if (shortVideoContext2 != null && (creation = shortVideoContext2.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && Intrinsics.areEqual(feature.getBlockShowMicPermission(), Boolean.TRUE)) {
            if (((Boolean) IMCameraAudioPermissionFixSetting.LIZ.getValue()).booleanValue()) {
                this.a.getClass();
                if (!Keva.getRepo("im_camera_audio_permision").getBoolean("is_req_audio_per", false)) {
                    final AllInOneRecordLayout allInOneRecordLayout6 = this.a;
                    Context context2 = allInOneRecordLayout6.getContext();
                    if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                        CreativePermissionManager.LJJIFFI(fragmentActivity, new String[]{"android.permission.RECORD_AUDIO"}, 1, new InterfaceC501700JfB() { // from class: X.1IGt
                            @Override // X.InterfaceC501700JfB
                            public final void LIZ(List list, List list2, List list3, boolean z) {
                                Activity activity2;
                                Intrinsics.checkNotNullParameter(list, "<unused var>");
                                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                                Intrinsics.checkNotNullParameter(list3, "<unused var>");
                                if (!z && !CreativePermissionManager.LJJIII(fragmentActivity, "android.permission.RECORD_AUDIO") && (activity2 = allInOneRecordLayout6.P1) != null) {
                                    C1DSH.LIZJ(activity2, AFLambdaS350S0000000_52.get$arr$(391), AFLambdaS350S0000000_52.get$arr$(392));
                                }
                            }
                        });
                    }
                    this.a.getClass();
                    Keva.getRepo("im_camera_audio_permision").storeBoolean("is_req_audio_per", true);
                    return;
                }
            }
            Activity activity2 = this.a.P1;
            if (activity2 == null) {
                return;
            }
            C1DSH.LIZJ(activity2, AFLambdaS350S0000000_52.get$arr$(391), AFLambdaS350S0000000_52.get$arr$(392));
            return;
        }
        Activity activity3 = this.a.P1;
        if (activity3 == null) {
            return;
        }
        C1DSH.LIZ(activity3, AFLambdaS314S0000000_16.get$arr$(636), AFLambdaS314S0000000_16.get$arr$(637));
    }
}
