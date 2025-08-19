package com.ss.android.ugc.aweme.template;

import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateBackToRecordInspireAction {
    public final Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final void LIZ() {
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LJJIJIL && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
                iRecordPageFragmentServiceLJJIFFI.exitRecordFragment(false, true);
            }
            final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 688));
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                orNull.asyncService("Back2Inspire", new IExternalService.ServiceLoadCallback() { // from class: X.0Gb4
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                        Activity activity = this.LIZ.LIZ;
                        CameraComposer camera = creation.getCamera();
                        if (camera == null) {
                            camera = new CameraComposer(null, null, null, null, null, null, null, null);
                        }
                        IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), null, null, null, 896, null);
                    }
                });
            }
        }
    }

    public TemplateBackToRecordInspireAction(Activity activity, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
