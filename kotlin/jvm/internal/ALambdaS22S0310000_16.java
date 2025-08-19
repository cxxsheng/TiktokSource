package kotlin.jvm.internal;

import X.C0GW1;
import X.C0R9S;
import X.C0RE4;
import X.C2311841FUl;
import X.C691690Qxw;
import X.C693630R2o;
import X.C698410RKy;
import X.C701330RWe;
import X.C703670RcA;
import X.C705310Reo;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import android.widget.ImageView;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.CameraFpsMax;
import com.ss.android.ugc.aweme.setting.CameraFpsMin;
import com.ss.android.ugc.aweme.setting.ToolRecordDownFps;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImpl;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeSessionRatioStrategyKey;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS22S0310000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            boolean z = aLambdaS22S0310000_16.z3;
            RecordRatioImpl recordRatioImpl = (RecordRatioImpl) aLambdaS22S0310000_16.l2;
            if (z) {
                ImageView imageView = recordRatioImpl.i;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
                ImageView imageView2 = recordRatioImpl.i;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
        }
        ((RecordRatioImpl) aLambdaS22S0310000_16.l2).LJIL((Function1) aLambdaS22S0310000_16.l1, (Function1) aLambdaS22S0310000_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            boolean z = aLambdaS22S0310000_16.z3;
            RecordRatioImpl recordRatioImpl = (RecordRatioImpl) aLambdaS22S0310000_16.l2;
            if (z) {
                ImageView imageView = recordRatioImpl.i;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
                ImageView imageView2 = recordRatioImpl.i;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
        }
        ((RecordRatioImpl) aLambdaS22S0310000_16.l2).LJJ((Function1) aLambdaS22S0310000_16.l1, (Function1) aLambdaS22S0310000_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        String str;
        String strJoinToString$default;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("width", ((VESize) aLambdaS22S0310000_16.l1).height);
        creativeMobEvent.appendParam("height", ((VESize) aLambdaS22S0310000_16.l1).width);
        creativeMobEvent.appendParam("facing", ((Integer) aLambdaS22S0310000_16.l0).intValue());
        if (aLambdaS22S0310000_16.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("valid", str);
        creativeMobEvent.appendParam("device_model", Build.MODEL);
        creativeMobEvent.appendParam("manufacturer", Build.MANUFACTURER);
        creativeMobEvent.appendParam(Constants.PHONE_BRAND, Build.BRAND);
        creativeMobEvent.appendParam("device", Build.DEVICE);
        creativeMobEvent.appendParam("api_level", Build.VERSION.SDK_INT);
        List list = (List) aLambdaS22S0310000_16.l2;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(124), 30, null);
        } else {
            strJoinToString$default = null;
        }
        creativeMobEvent.appendParamIfNotEmpty("support_size", strJoinToString$default);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        CameraComponentModel cameraComponentModel;
        String str;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = ((VideoRecordScene) aLambdaS22S0310000_16.l1).g;
        Creation creation = null;
        if (shortVideoContext != null) {
            cameraComponentModel = shortVideoContext.b;
        } else {
            cameraComponentModel = null;
        }
        C2311841FUl c2311841FUl = new C2311841FUl();
        ShortVideoContext shortVideoContext2 = ((VideoRecordScene) aLambdaS22S0310000_16.l1).g;
        if (shortVideoContext2 != null) {
            str = shortVideoContext2.F;
        } else {
            str = null;
        }
        boolean z = aLambdaS22S0310000_16.z3;
        if (shortVideoContext2 != null) {
            creation = shortVideoContext2.U6;
        }
        C703670RcA c703670RcA = new C703670RcA(it, cameraComponentModel, c2311841FUl, str, true, z, true, null, true, !C0RE4.LIZ(creation), AFLambdaS314S0000000_16.get$arr$(608));
        c703670RcA.T1 = true;
        c703670RcA.V1 = true;
        c703670RcA.b2 = true;
        ((AlsComponentBuilder) aLambdaS22S0310000_16.l2).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        InfiniPackMode infiniPackMode;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        List<EditVideoSegment> videoList = ((EditPreviewInfo) aLambdaS22S0310000_16.l0).getVideoList();
        boolean z = aLambdaS22S0310000_16.z3;
        InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder = (InfiniComposerRecordVideoBuilder) aLambdaS22S0310000_16.l2;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS22S0310000_16.l1;
        int i = 0;
        for (Object obj2 : videoList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            pack.clip(new ALambdaS22S0310000_16((EditVideoSegment) obj2, z, infiniComposerRecordVideoBuilder, shortVideoContext, 5));
            i = i2;
        }
        if (((EditPreviewInfo) aLambdaS22S0310000_16.l0).getVideoList().size() == 1) {
            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
        } else if (((EditPreviewInfo) aLambdaS22S0310000_16.l0).getVideoList().size() >= 2) {
            infiniPackMode = InfiniPackMode.MULTI;
        } else {
            infiniPackMode = InfiniPackMode.NONE;
        }
        pack.setType(infiniPackMode);
        pack.syntheticData(new ALambdaS900S0100000_16((ShortVideoContext) aLambdaS22S0310000_16.l1, 739));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        boolean z;
        C691690Qxw setState = (C691690Qxw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C693630R2o c693630R2o = new C693630R2o((AVMusic) aLambdaS22S0310000_16.l0);
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) aLambdaS22S0310000_16.l2;
        AVMusic aVMusicPeekContent = infiniMusicEntranceComponent.getState().LIZIZ.peekContent();
        if (aVMusicPeekContent == null) {
            aVMusicPeekContent = (AVMusic) aLambdaS22S0310000_16.l0;
        }
        CharSequence charSequenceS0 = infiniMusicEntranceComponent.s0(aVMusicPeekContent, (AdvanceEditorModel) aLambdaS22S0310000_16.l1);
        if (!aLambdaS22S0310000_16.z3 && !((InfiniMusicEntranceComponent) aLambdaS22S0310000_16.l2).E0()) {
            z = false;
        } else {
            z = true;
        }
        return C691690Qxw.LIZ(setState, null, c693630R2o, null, null, null, charSequenceS0, new UIEvent(Boolean.valueOf(z)), null, null, null, null, null, 8093);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        IStrategicalContextBuilder session = (IStrategicalContextBuilder) obj;
        Intrinsics.checkNotNullParameter(session, "$this$session");
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey = AwemeSessionRatioStrategyKey.RATIO_9_TO_16;
        AwemeCaptureSessionKey awemeCaptureSessionKey = AwemeCaptureSessionKey.TAKE_PHOTO_M;
        boolean zLJFF = C0R9S.LJFF(awemeCaptureSessionKey.toString(), C698410RKy.LIZIZ((ShortVideoContext) aLambdaS22S0310000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS22S0310000_16.l2));
        session.LIZ(awemeSessionRatioStrategyKey, zLJFF, zLJFF, new ALambdaS44S0210000_16((C705310Reo) aLambdaS22S0310000_16.l1, (ShortVideoContext) aLambdaS22S0310000_16.l2, aLambdaS22S0310000_16.z3, 11));
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey2 = AwemeSessionRatioStrategyKey.RATIO_3_TO_4;
        boolean zLIZLLL = C0R9S.LIZLLL(awemeCaptureSessionKey.toString(), Ratio.RATIO_9_TO_16, C698410RKy.LIZIZ((ShortVideoContext) aLambdaS22S0310000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS22S0310000_16.l2));
        session.LIZ(awemeSessionRatioStrategyKey2, zLIZLLL, zLIZLLL, new ALambdaS44S0210000_16((C705310Reo) aLambdaS22S0310000_16.l1, (ShortVideoContext) aLambdaS22S0310000_16.l2, aLambdaS22S0310000_16.z3, 12));
        if (C701330RWe.LJJJZ((ShortVideoContext) aLambdaS22S0310000_16.l2) || aLambdaS22S0310000_16.z3) {
            AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey3 = AwemeSessionRatioStrategyKey.RATIO_1_TO_1;
            boolean zLIZJ = C0R9S.LIZJ(awemeCaptureSessionKey.toString(), C698410RKy.LIZIZ((ShortVideoContext) aLambdaS22S0310000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS22S0310000_16.l2));
            session.LIZ(awemeSessionRatioStrategyKey3, zLIZJ, zLIZJ, new ALambdaS900S0100000_16((C705310Reo) aLambdaS22S0310000_16.l1, 731));
        }
        session.initCameraFacing(((CameraLogicComponentConfigure) aLambdaS22S0310000_16.l0).LIZLLL);
        if ((ToolRecordDownFps.allEnabled() || ((ShortVideoContext) aLambdaS22S0310000_16.l2).u6) && (CameraFpsMin.getValue() != CameraFpsMin.getDefault() || CameraFpsMax.getValue() != CameraFpsMax.getDefault())) {
            session.fpsRange(Integer.valueOf(CameraFpsMin.getValue()), Integer.valueOf(CameraFpsMax.getValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS22S0310000_16 aLambdaS22S0310000_16, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFrom(InfiniResourceFrom.SHOOT);
        InfiniResourceMode infiniResourceMode = InfiniResourceMode.VIDEO;
        clip.setType(infiniResourceMode);
        clip.setFileUri(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoPath());
        clip.setFileUrl(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoPath());
        clip.setFileAbsolutePath(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoPath());
        clip.setRecordMp4(aLambdaS22S0310000_16.z3);
        String audioPath = ((EditVideoSegment) aLambdaS22S0310000_16.l0).getAudioPath();
        if (audioPath != null && audioPath.length() != 0 && FileUtils.LIZJ(((EditVideoSegment) aLambdaS22S0310000_16.l0).getAudioPath())) {
            clip.setVoicePath(((EditVideoSegment) aLambdaS22S0310000_16.l0).getAudioPath());
        }
        clip.setOriginWidth(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getWidth());
        clip.setOriginHeight(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getHeight());
        clip.setType(infiniResourceMode);
        clip.setDuration((int) ((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getDuration());
        clip.setEndTime((int) ((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getDuration());
        if (((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getFps() > 0) {
            clip.setOriginFps(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getFps());
        } else {
            int i = ((InfiniComposerRecordVideoBuilder) aLambdaS22S0310000_16.l2).LIZIZ;
            if (i > 0) {
                clip.setOriginFps(i);
            }
        }
        clip.setOriginBitrate(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getBitrate());
        clip.setOriginCodeId(((EditVideoSegment) aLambdaS22S0310000_16.l0).getVideoFileInfo().getCodecType());
        if (RecordMicrophoneOpt.LIZ()) {
            double d = ((ShortVideoContext) aLambdaS22S0310000_16.l1).j7;
            if (d >= 0.0d) {
                clip.setInitVolume((float) d);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0310000_16(AVMusic aVMusic, InfiniMusicEntranceComponent infiniMusicEntranceComponent, AdvanceEditorModel advanceEditorModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = aVMusic;
        this.l2 = infiniMusicEntranceComponent;
        this.l1 = advanceEditorModel;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0310000_16(EditVideoSegment editVideoSegment, boolean z, InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = editVideoSegment;
        this.z3 = z;
        this.l2 = infiniComposerRecordVideoBuilder;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0310000_16(EditPreviewInfo editPreviewInfo, boolean z, InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = editPreviewInfo;
        this.z3 = z;
        this.l2 = infiniComposerRecordVideoBuilder;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0310000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, VideoRecordScene videoRecordScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = videoRecordScene;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0310000_16(VESize vESize, VESize vESize2, Integer num, boolean z, List<? extends VESize> list) {
        super(1);
        this.$t = list;
        this.l1 = vESize;
        this.l0 = vESize2;
        this.z3 = num;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0310000_16(ShortVideoContext shortVideoContext, boolean z, CameraLogicComponentConfigure cameraLogicComponentConfigure, C705310Reo c705310Reo, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.z3 = z;
        this.l0 = cameraLogicComponentConfigure;
        this.l1 = c705310Reo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S0310000_16(RecordRatioImpl recordRatioImpl, RecordRatioImpl recordRatioImpl2, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = recordRatioImpl;
        this.l1 = recordRatioImpl2;
        this.l0 = function1;
        this.z3 = function12;
    }
}
