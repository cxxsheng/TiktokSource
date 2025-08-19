package com.ss.android.ugc.aweme.services;

import X.C01Z8;
import X.C0GU1;
import X.C0R8K;
import X.C0RHL;
import X.C0RQT;
import X.C0RQX;
import X.C0RRU;
import X.C0RXU;
import X.C0RZA;
import X.C0RZI;
import X.C0RZS;
import X.C1DSH;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C417490GIm;
import X.C694510R5y;
import X.C702060RYz;
import X.C702070RZa;
import X.C704590Rde;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683350QkU;
import X.InterfaceC691380QxR;
import X.InterfaceC694490R5w;
import X.InterfaceC697230RGk;
import X.InterfaceC765020Tsv;
import Y.AObjectS190S0200000_18;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.ActivityMonitor;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import dmt.av.video.clean.CleanRecordIntermediateFileUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CreativeRecordServiceImpl implements C0RZS {
    public InterfaceC694490R5w activityLogicDelegate;
    public final Lazy effectService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(430));
    public final Lazy musicService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(431));

    @Override // X.C0RZS
    public InterfaceC694490R5w getActivityLogicDelegate() {
        return this.activityLogicDelegate;
    }

    @Override // X.C0RZS
    public String getJarvisItemShowCid() {
        return "94349537798";
    }

    @Override // X.C0RZS
    public Class<? extends FragmentActivity> getVideoRecordActivityClass() {
        return VideoRecordNewActivity.class;
    }

    public Class<? extends FragmentActivity> getVideoRecordPermissionActivityClass() {
        return VideoRecordPermissionActivity.class;
    }

    @Override // X.C0RZS
    public ITask createUploaderCacheUploadKeyTask() {
        return new C0RZA();
    }

    @Override // X.C0RZS
    public boolean needLoginBeforeRecord() {
        return CreativeLoginDSLKt.LJIIIIZZ();
    }

    @Override // X.C0RZS
    public C0RRU getEffectService() {
        return (C0RRU) this.effectService$delegate.getValue();
    }

    @Override // X.C0RZS
    public C0RQT getMusicService() {
        return (C0RQT) this.musicService$delegate.getValue();
    }

    @Override // X.C0RZS
    public boolean isRecording() {
        if (C0RZI.LIZ() && !C0RZI.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.C0RZS
    public VEVideoEncodeSettings.ENCODE_PROFILE getMappedHardwareProfile() {
        VEVideoEncodeSettings.ENCODE_PROFILE encode_profile;
        int iLJFF = C704590Rde.LJFF();
        if (iLJFF != 1) {
            if (iLJFF != 2) {
                if (iLJFF != 8) {
                    encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
                } else {
                    encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH;
                }
            } else {
                encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_MAIN;
            }
        } else {
            encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE;
        }
        Intrinsics.checkNotNullExpressionValue(encode_profile, "getMappedHardwareProfile(...)");
        return encode_profile;
    }

    public int minHDH264Side() {
        int iIntValue;
        C702070RZa.LIZ.getClass();
        try {
            Integer hdHwDecoderMinSideSize = C01Z8.LIZIZ.LIZ.getHdHwDecoderMinSideSize();
            Intrinsics.checkNotNullExpressionValue(hdHwDecoderMinSideSize, "getHdHwDecoderMinSideSize(...)");
            iIntValue = hdHwDecoderMinSideSize.intValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.dmt14", "gminhdh2sid", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
        }
        if (iIntValue <= 720 || iIntValue >= 2200) {
            return 1090;
        }
        return iIntValue;
    }

    @Override // X.C0RZS
    public boolean closeVideoRecordPage() {
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        ActivityMonitor activityMonitor = C2317371Fga.LJJIJ;
        activityMonitor.getClass();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ == null) {
            return false;
        }
        if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LJJIJIL && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
            iRecordPageFragmentServiceLJJIFFI.resetRecordFragment();
        } else {
            for (Activity activity : activityMonitor.LIZ) {
                if (((Boolean) C417490GIm.LIZ(activity, new AObjectS190S0200000_18(activity, interfaceC765020TsvLIZ, 0))).booleanValue()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // X.C0RZS
    public void setActivityLogicDelegate(InterfaceC694490R5w interfaceC694490R5w) {
        this.activityLogicDelegate = interfaceC694490R5w;
    }

    @Override // X.C0RZS
    public void cleanInvalidIntermediateFile(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CleanRecordIntermediateFileUtils.LIZ(scene);
    }

    @Override // X.C0RZS
    public Parcelable createShortVideoContextFromIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(intent);
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        return shortVideoContextLIZIZ;
    }

    @Override // X.C0RZS
    public C0GU1 createMvEffectPlatform(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0GU1 c0gu1CreateMvEffectPlatform = EffectService.getInstance().createMvEffectPlatform(context);
        Intrinsics.checkNotNullExpressionValue(c0gu1CreateMvEffectPlatform, "createMvEffectPlatform(...)");
        return c0gu1CreateMvEffectPlatform;
    }

    @Override // X.C0RZS
    public boolean isRecordActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zIsRecordPageCompat = C2268221DjV.LIZ().LJJLJLI().isRecordPageCompat(activity);
        if (!zIsRecordPageCompat && ToolVideoRecordFragment.LIZ()) {
            return C2317371Fga.LJJIJIL;
        }
        return zIsRecordPageCompat;
    }

    @Override // X.C0RZS
    public void showCheckPermissionGuideDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1DSH.LIZ(context, AFLambdaS314S0000000_16.get$arr$(636), AFLambdaS314S0000000_16.get$arr$(637));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isAlwaysDisableAudioGraphMicEffect(InterfaceC680210QfQ interfaceC680210QfQ) {
        ObjectContainer diContainer;
        C694510R5y c694510R5yUh;
        C0R8K c0r8k;
        Effect effectLIZ = null;
        if (interfaceC680210QfQ != null && (diContainer = interfaceC680210QfQ.getDiContainer()) != null) {
            Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
            if (interfaceC697230RGk != null && (c694510R5yUh = interfaceC697230RGk.uh()) != null && (c0r8k = (C0R8K) c694510R5yUh.LIZLLL()) != null) {
                effectLIZ = c0r8k.LIZ();
            }
        }
        return C0RQX.LIZ(effectLIZ);
    }

    public void mvPageExist(Activity activity, ObjectContainer diContainer) {
        InterfaceC683350QkU interfaceC683350QkU;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        if (C2268221DjV.LIZ().LJJLJLI().isRecordPageCompat(activity)) {
            InterfaceC683350QkU interfaceC683350QkU2 = (InterfaceC683350QkU) diContainer.LJIILIIL(null, InterfaceC683350QkU.class);
            if (interfaceC683350QkU2 != null) {
                interfaceC683350QkU2.U20(System.currentTimeMillis(), null, false, false);
                return;
            }
            return;
        }
        ObjectContainer objectContainer = ((RecordPageUIComponent) diContainer.LJII(null, RecordPageUIComponent.class)).getObjectContainer();
        if (objectContainer == null || (interfaceC683350QkU = (InterfaceC683350QkU) objectContainer.LJIILIIL(null, InterfaceC683350QkU.class)) == null) {
            return;
        }
        interfaceC683350QkU.U20(System.currentTimeMillis(), null, false, false);
    }

    @Override // X.C0RZS
    public void enableAECAndLoudness(ObjectContainer diContainer, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        InterfaceC691380QxR interfaceC691380QxR = (InterfaceC691380QxR) diContainer.LJIILIIL(null, InterfaceC691380QxR.class);
        if (interfaceC691380QxR != null) {
            interfaceC691380QxR.uw(z, z2);
        }
    }

    @Override // X.C0RZS
    public void fetchData(Activity activity, Intent intent, Function1<? super List<Bundle>, Unit> fetchCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fetchCallback, "fetchCallback");
        C702060RYz.LIZIZ(activity, intent, fetchCallback);
    }
}
