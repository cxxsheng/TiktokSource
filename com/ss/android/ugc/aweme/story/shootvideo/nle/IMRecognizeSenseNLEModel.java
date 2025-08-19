package com.ss.android.ugc.aweme.story.shootvideo.nle;

import X.C1114540f05;
import X.C1114620f0D;
import X.C1898770zOy;
import X.C756850Tfk;
import X.InterfaceC497750JXe;
import android.os.Environment;
import android.view.SurfaceView;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg;
import com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg2;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nlemedia.NLEMessageType;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.story.shootvideo.nle.IMRecognizeSenseNLEModel;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMRecognizeSenseNLEModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final String a = "ImLog_Recognize_Sense";
    public NLEMediaSessionPublic b;
    public boolean c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Yk1();
    }

    public final void Yk1() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        if (IMProxy.get().getMessageService().LJIL()) {
            IMLog.i(this.a, "destroyNle");
            NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
            if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).stop();
            }
            NLEMediaSessionPublic nLEMediaSessionPublic2 = this.b;
            if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
            }
            this.b = null;
            return;
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS856S0100000_25(this, 330));
    }

    public final void Zk1(String str, SurfaceView surfaceView, String str2, final InterfaceC497750JXe interfaceC497750JXe) {
        String path;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        INLEEffectRuntime iNLEEffectRuntimeLIZLLL;
        INLEEffectRuntime iNLEEffectRuntimeLIZLLL2;
        INLEMediaSettings iNLEMediaSettingsLJFF;
        File parentFile = C1898770zOy.LIZ(str, false).getParentFile();
        Integer numValueOf = null;
        if (parentFile != null) {
            path = parentFile.getPath();
        } else {
            path = null;
        }
        String str3 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" start merge sense, imagePath: ");
        sb.append(str);
        sb.append(", parentPath: ");
        sb.append(path);
        IMLog.i(str3, StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        if (path != null) {
            arrayList.add(path);
        }
        NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_ADD);
        NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
        nLEMediaConfig.LJIIIIZZ(true);
        nLEMediaConfig.LJFF().LIZ(true);
        nLEMediaConfig.LJIIIIZZ(true);
        nLEMediaConfig.LJFF().LIZJ();
        nLEMediaConfig.LJIIZILJ(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        if (this.b == null) {
            this.b = C756850Tfk.LIZ(nLEMediaConfig, surfaceView, null);
        }
        NLEEditor nLEEditor = new NLEEditor();
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(true);
        nLETrack.LJLIIL(NLETrackType.IMAGE);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILJJIL(str);
        nLEResourceAV.LJIJ(NLEResType.IMAGE);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        nLEStyCanvas.setExtra("IS_SCENE_CANVAS_DMT", "true");
        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(10000000L);
        nLETrack.LJJJJ(nLETrackSlot);
        NLETrack nLETrack2 = new NLETrack();
        nLETrack2.LJLIIL(NLETrackType.EFFECT);
        NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
        NLESegmentEffect nLESegmentEffect = new NLESegmentEffect();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(str2);
        nLEResourceNode.LJIJ(NLEResType.EFFECT);
        nLESegmentEffect.LJIILL(nLEResourceNode);
        nLETrackSlot2.LJLIIL(nLESegmentEffect);
        nLETrackSlot2.LJJIJLIJ(0L);
        nLETrackSlot2.LJJIII(10000000L);
        nLETrack2.LJJJJ(nLETrackSlot2);
        NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        nLEModelLJIIIZ.LJJJI(nLETrack);
        nLEModelLJIIIZ.LJJJI(nLETrack2);
        nLEEditor.LIZJ();
        nLEEditor.LJFF();
        NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
        if (nLEMediaSessionPublic != null) {
            nLEMediaSessionPublic.LJIIIZ(nLEModelLJIIIZ);
        }
        NLEMediaSessionPublic nLEMediaSessionPublic2 = this.b;
        if (nLEMediaSessionPublic2 != null && (iNLEMediaSettingsLJFF = nLEMediaSessionPublic2.LJFF()) != null) {
            ((C1114540f05) iNLEMediaSettingsLJFF).LJIIL(true);
        }
        NLEMediaSessionPublic nLEMediaSessionPublic3 = this.b;
        if (nLEMediaSessionPublic3 != null && (iNLEEffectRuntimeLIZLLL2 = nLEMediaSessionPublic3.LIZLLL()) != null) {
            ((C1114620f0D) iNLEEffectRuntimeLIZLLL2).LJJJIL(new INLEListenerEffectMsg() { // from class: X.0f0n
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg
                public final void onMessageReceived(int i, int i2, int i3, String str4) {
                    IMRecognizeSenseNLEModel iMRecognizeSenseNLEModel = this.LIZ;
                    Intrinsics.checkNotNull(str4);
                    iMRecognizeSenseNLEModel.al1(i, i2, i3, str4, interfaceC497750JXe);
                }
            });
        }
        NLEMediaSessionPublic nLEMediaSessionPublic4 = this.b;
        if (nLEMediaSessionPublic4 != null && (iNLEEffectRuntimeLIZLLL = nLEMediaSessionPublic4.LIZLLL()) != null) {
            ((C1114620f0D) iNLEEffectRuntimeLIZLLL).LJLJJLL(new INLEListenerEffectMsg2() { // from class: X.0f0m
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg2
                public final void LIZ(int i, int i2, int i3, String arg3, boolean z) {
                    Intrinsics.checkNotNullParameter(arg3, "arg3");
                    IMRecognizeSenseNLEModel iMRecognizeSenseNLEModel = this.LIZ;
                    iMRecognizeSenseNLEModel.c = z;
                    iMRecognizeSenseNLEModel.al1(i, i2, i3, arg3, interfaceC497750JXe);
                }
            }, NLEMessageType.VE_MESSAGE_TYPE_EDITOR);
        }
        NLEMediaSessionPublic nLEMediaSessionPublic5 = this.b;
        if (nLEMediaSessionPublic5 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic5.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).prepare();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic6 = this.b;
        if (nLEMediaSessionPublic6 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic6.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).play();
        }
        String str4 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("merge sense play, nle:");
        NLEMediaSessionPublic nLEMediaSessionPublic7 = this.b;
        if (nLEMediaSessionPublic7 != null) {
            numValueOf = Integer.valueOf(nLEMediaSessionPublic7.hashCode());
        }
        sb2.append(numValueOf);
        IMLog.i(str4, StringBuilderCache.release(sb2));
    }

    public final void al1(int i, int i2, int i3, String str, InterfaceC497750JXe interfaceC497750JXe) {
        IMLog.i(this.a, " merge sense onMessageReceived new, msgId: " + i + ", arg1: " + i2 + ", arg2: " + i3 + ", arg3: " + str);
        if (i == 41) {
            try {
                FaceFeaturePickMessage faceFeaturePickMessage = (FaceFeaturePickMessage) Json.INSTANCE.fromJson(str, FaceFeaturePickMessage.class);
                if (interfaceC497750JXe != null) {
                    interfaceC497750JXe.LIZ(faceFeaturePickMessage);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.nl.imr1", "omerec3", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL(this.a, "merge sense onMessageReceived parse error", e);
                if (interfaceC497750JXe != null) {
                    interfaceC497750JXe.LIZ(null);
                }
            }
        }
    }
}
