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
import com.bytedance.vcloud.vctrace.BuildConfig;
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
public final class NewQuickShootRecordLayout$startRecordRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NewQuickShootRecordLayout a;
    public final /* synthetic */ Context b;

    public NewQuickShootRecordLayout$startRecordRunnable$1(NewQuickShootRecordLayout newQuickShootRecordLayout, Context context) {
        this.a = newQuickShootRecordLayout;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zAreEqual;
        InterfaceC690800QwV interfaceC690800QwVLIZ;
        InterfaceC2384731IGu interfaceC2384731IGu;
        boolean zAreEqual2;
        final FragmentActivity fragmentActivity;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        NewQuickShootRecordLayout newQuickShootRecordLayout = this.a;
        if (newQuickShootRecordLayout.s4 != null) {
            FragmentActivity fragmentActivity2 = null;
            if (newQuickShootRecordLayout.L4 && !CreativePermissionManager.LJIILIIL(31, newQuickShootRecordLayout.x1)) {
                Activity activity = this.a.x1;
                if (activity != null) {
                    Context context = this.b;
                    if (!CreativePermissionManager.LIZLLL(4, activity.getApplicationContext())) {
                        if (context instanceof FragmentActivity) {
                            fragmentActivity2 = (FragmentActivity) context;
                        }
                        C2384771IGy.LIZ(fragmentActivity2, new ALambdaS883S0100000_52(activity, BuildConfig.VERSION_CODE));
                        return;
                    }
                    return;
                }
                return;
            }
            NewQuickShootRecordLayout newQuickShootRecordLayout2 = this.a;
            ShortVideoContext mShortVideoContext = newQuickShootRecordLayout2.N;
            Intrinsics.checkNotNullExpressionValue(mShortVideoContext, "mShortVideoContext");
            Creation creation = mShortVideoContext.U6;
            int i = 0;
            if (creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null) {
                zAreEqual = Intrinsics.areEqual(feature2.getBlockShowMicPermission(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if ((!zAreEqual || Keva.getRepo(newQuickShootRecordLayout2.D4).getBoolean(newQuickShootRecordLayout2.E4, false)) && (CreativePermissionManager.LJIILIIL(31, this.a.x1) || (C692310Qyw.LIZ(this.a.N) && CreativePermissionManager.LJ(31, this.a.x1)))) {
                NewQuickShootRecordLayout newQuickShootRecordLayout3 = this.a;
                newQuickShootRecordLayout3.A4 = false;
                int i2 = newQuickShootRecordLayout3.u;
                if (i2 != 1000 && i2 != 5) {
                    CameraShootSource cameraShootSource = newQuickShootRecordLayout3.t4;
                    if ((cameraShootSource == null || !cameraShootSource.LJI()) && (interfaceC2384731IGu = this.a.s4) != null) {
                        interfaceC2384731IGu.onRecordStart();
                    }
                } else {
                    CameraShootSource cameraShootSource2 = newQuickShootRecordLayout3.t4;
                    if (cameraShootSource2 != null && ((Boolean) cameraShootSource2.LIZLLL.getValue()).booleanValue() && (interfaceC690800QwVLIZ = C683600Qkt.LIZ(cameraShootSource2.LIZ)) != null) {
                        interfaceC690800QwVLIZ.JN(C694040R4d.LIZ);
                    } else {
                        InterfaceC2384731IGu interfaceC2384731IGu2 = this.a.s4;
                        if (interfaceC2384731IGu2 != null) {
                            interfaceC2384731IGu2.onRecordStart();
                        }
                    }
                }
                NewQuickShootRecordLayout newQuickShootRecordLayout4 = this.a;
                if (!newQuickShootRecordLayout4.P0) {
                    newQuickShootRecordLayout4.LJJIIZ(2);
                    NewQuickShootRecordLayout newQuickShootRecordLayout5 = this.a;
                    if (newQuickShootRecordLayout5.u == 1000) {
                        i = 1;
                    }
                    newQuickShootRecordLayout5.LJJIIJZLJL(i);
                    this.a.invalidate();
                    return;
                }
                return;
            }
            Creation creation2 = this.a.N.U6;
            if (creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null) {
                zAreEqual2 = Intrinsics.areEqual(feature.getBlockShowMicPermission(), Boolean.TRUE);
            } else {
                zAreEqual2 = false;
            }
            if (zAreEqual2) {
                if (((Boolean) IMCameraAudioPermissionFixSetting.LIZ.getValue()).booleanValue()) {
                    NewQuickShootRecordLayout newQuickShootRecordLayout6 = this.a;
                    if (!Keva.getRepo(newQuickShootRecordLayout6.D4).getBoolean(newQuickShootRecordLayout6.E4, false)) {
                        final NewQuickShootRecordLayout newQuickShootRecordLayout7 = this.a;
                        Context context2 = newQuickShootRecordLayout7.getContext();
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            CreativePermissionManager.LJJIFFI(fragmentActivity, new String[]{"android.permission.RECORD_AUDIO"}, 1, new InterfaceC501700JfB() { // from class: X.1IGr
                                @Override // X.InterfaceC501700JfB
                                public final void LIZ(List grantedList, List deniedList, List forbiddenList, boolean z) {
                                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                                    Intrinsics.checkNotNullParameter(forbiddenList, "forbiddenList");
                                    if (!z && !CreativePermissionManager.LJJIII(fragmentActivity, "android.permission.RECORD_AUDIO")) {
                                        Activity mActivity = newQuickShootRecordLayout7.x1;
                                        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                                        C1DSH.LIZJ(mActivity, AFLambdaS350S0000000_52.get$arr$(391), AFLambdaS350S0000000_52.get$arr$(392));
                                    }
                                }
                            });
                        }
                        NewQuickShootRecordLayout newQuickShootRecordLayout8 = this.a;
                        Keva.getRepo(newQuickShootRecordLayout8.D4).storeBoolean(newQuickShootRecordLayout8.E4, true);
                        return;
                    }
                }
                Activity mActivity = this.a.x1;
                Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                C1DSH.LIZJ(mActivity, AFLambdaS350S0000000_52.get$arr$(391), AFLambdaS350S0000000_52.get$arr$(392));
                return;
            }
            Activity mActivity2 = this.a.x1;
            Intrinsics.checkNotNullExpressionValue(mActivity2, "mActivity");
            C1DSH.LIZ(mActivity2, AFLambdaS314S0000000_16.get$arr$(636), AFLambdaS314S0000000_16.get$arr$(637));
        }
    }
}
