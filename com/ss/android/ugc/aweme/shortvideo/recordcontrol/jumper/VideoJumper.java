package com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper;

import X.AbstractC745520T6d;
import X.C0R50;
import X.C0R5P;
import X.C0R5U;
import X.C0R98;
import X.C0R9A;
import X.C0R9I;
import X.C0RXM;
import X.C0T6Y;
import X.C0T6Z;
import X.C0T73;
import X.C1G59;
import X.C1I41;
import X.C1I4T;
import X.C1I4U;
import X.C2268221DjV;
import X.C2381321I3r;
import X.C2381331I3s;
import X.C620802Nn;
import X.C745530T6e;
import X.C761700TnZ;
import X.InterfaceC620502Nk;
import X.InterfaceC674470QQw;
import X.InterfaceC678460Qcb;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690940Qwj;
import X.InterfaceC694670R6o;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowCamera;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.msg.SingleVideoConcatErrorReporter;
import com.ss.android.ugc.tools.performance.ALogReporter;
import com.ss.android.ugc.tools.performance.TEAReporter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoJumper {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewModelProvider LIZJ;
    public final Intent LIZLLL;
    public final RecordControlCoreComponent<?> LJ;
    public final Function0<InterfaceC687550QrG> LJFF;
    public final Function0<InterfaceC690940Qwj> LJI;
    public final Function0<Map<String, AVMusic>> LJII;
    public final Function0<InterfaceC688630Qt0> LJIIIIZZ;
    public final Function0<RecordRatioApiComponent> LJIIIZ;
    public final Function0<InterfaceC694670R6o> LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VideoJumpNodeTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VideoJumpNodeTag[] $VALUES;
        public static final VideoJumpNodeTag FlowControlNode;
        public static final VideoJumpNodeTag GoEditActivityNode;
        public static final VideoJumpNodeTag HandleRecordStateNode;
        public static final VideoJumpNodeTag IntentBuildNode;
        public static final VideoJumpNodeTag MultiSegemntIntentBuildNode;
        public static final VideoJumpNodeTag RealStopRecordNode;
        public static final VideoJumpNodeTag ReleaseMic;
        public static final VideoJumpNodeTag StopCameraRecordTask;
        public static final VideoJumpNodeTag VideoRecordReadyStopNode;

        public static EnumEntries<VideoJumpNodeTag> getEntries() {
            return $ENTRIES;
        }

        public static VideoJumpNodeTag[] values() {
            return (VideoJumpNodeTag[]) $VALUES.clone();
        }

        static {
            VideoJumpNodeTag videoJumpNodeTag = new VideoJumpNodeTag("VideoRecordReadyStopNode", 0);
            VideoRecordReadyStopNode = videoJumpNodeTag;
            VideoJumpNodeTag videoJumpNodeTag2 = new VideoJumpNodeTag("StopCameraRecordTask", 1);
            StopCameraRecordTask = videoJumpNodeTag2;
            VideoJumpNodeTag videoJumpNodeTag3 = new VideoJumpNodeTag("ReleaseMic", 2);
            ReleaseMic = videoJumpNodeTag3;
            VideoJumpNodeTag videoJumpNodeTag4 = new VideoJumpNodeTag("RealStopRecordNode", 3);
            RealStopRecordNode = videoJumpNodeTag4;
            VideoJumpNodeTag videoJumpNodeTag5 = new VideoJumpNodeTag("HandleRecordStateNode", 4);
            HandleRecordStateNode = videoJumpNodeTag5;
            VideoJumpNodeTag videoJumpNodeTag6 = new VideoJumpNodeTag("IntentBuildNode", 5);
            IntentBuildNode = videoJumpNodeTag6;
            VideoJumpNodeTag videoJumpNodeTag7 = new VideoJumpNodeTag("GoEditActivityNode", 6);
            GoEditActivityNode = videoJumpNodeTag7;
            VideoJumpNodeTag videoJumpNodeTag8 = new VideoJumpNodeTag("MultiSegemntIntentBuildNode", 7);
            MultiSegemntIntentBuildNode = videoJumpNodeTag8;
            VideoJumpNodeTag videoJumpNodeTag9 = new VideoJumpNodeTag("FlowControlNode", 8);
            FlowControlNode = videoJumpNodeTag9;
            VideoJumpNodeTag[] videoJumpNodeTagArr = {videoJumpNodeTag, videoJumpNodeTag2, videoJumpNodeTag3, videoJumpNodeTag4, videoJumpNodeTag5, videoJumpNodeTag6, videoJumpNodeTag7, videoJumpNodeTag8, videoJumpNodeTag9};
            $VALUES = videoJumpNodeTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(videoJumpNodeTagArr);
        }

        public static VideoJumpNodeTag valueOf(String str) {
            return (VideoJumpNodeTag) Enum.valueOf(VideoJumpNodeTag.class, str);
        }

        public VideoJumpNodeTag(String str, int i) {
        }
    }

    public static boolean LIZJ(AbstractC745520T6d abstractC745520T6d) {
        C0T6Z c0t6z;
        WaveException waveException;
        Integer numValueOf;
        if ((abstractC745520T6d instanceof C0T6Z) && (c0t6z = (C0T6Z) abstractC745520T6d) != null && (waveException = c0t6z.LIZLLL) != null && (numValueOf = Integer.valueOf(waveException.getCode())) != null) {
            if (numValueOf.intValue() == -50016 || numValueOf.intValue() == -50006) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL(String str, String str2) {
        C0R98 c0r98;
        if (C2381321I3r.LIZ != null && (C2381321I3r.LIZ instanceof C0R98)) {
            C1I41 c1i41 = C2381321I3r.LIZ;
            if ((c1i41 instanceof C0R98) && (c0r98 = (C0R98) c1i41) != null) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c0r98.LIZ = str;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c0r98.LIZIZ = str2;
                return;
            }
            return;
        }
        C2381321I3r.LIZ = new C0R98(str, str2, new WeakReference(this.LIZ));
    }

    public final void LIZ(C0R5P goNextUiEvent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(goNextUiEvent, "goNextUiEvent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C0R9I.LIZIZ("enter infini edit page start: multi video dag");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = shortVideoContext.F;
        Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
        LIZLLL(string, str);
        WaveNode waveNodeLIZ = C2381331I3s.LIZ(VideoJumpNodeTag.HandleRecordStateNode, new ALambdaS847S0100000_16(this, 562), AFLambdaS412S0000000_52.get$arr$(63));
        WaveNode waveNodeLIZ2 = C2381331I3s.LIZ(VideoJumpNodeTag.MultiSegemntIntentBuildNode, new ALambdaS847S0100000_16(this, 564), AFLambdaS412S0000000_52.get$arr$(65));
        WaveNode waveNodeLIZ3 = C2381331I3s.LIZ(VideoJumpNodeTag.IntentBuildNode, new ALambdaS847S0100000_16(this, 563), AFLambdaS412S0000000_52.get$arr$(64));
        WaveNode waveNodeLIZ4 = C2381331I3s.LIZ(VideoJumpNodeTag.GoEditActivityNode, new ALambdaS847S0100000_16(this, 561), AFLambdaS412S0000000_52.get$arr$(62));
        waveNodeLIZ2.LIZ(waveNodeLIZ);
        waveNodeLIZ3.LIZ(waveNodeLIZ2);
        waveNodeLIZ4.LIZ(waveNodeLIZ3);
        C1I4T c1i4t = new C1I4T("MULTI_VIDEO_NET", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNodeLIZ}, 1));
        ((ArrayList) c1i4t.LIZ).add(goNextUiEvent);
        ((ArrayList) c1i4t.LIZ).add(shortVideoContext);
        ((ArrayList) c1i4t.LIZ).add(new InfiniPerformanceMonitorModel("MULTI_VIDEO_NET", String.valueOf(1827266547), string, false));
        c1i4t.LIZJ((C1I4U) this.LJIILIIL.getValue());
        c1i4t.LIZLLL((C1I4U) this.LJIIJJI.getValue());
        c1i4t.LIZIZ((C1I4U) this.LJIIL.getValue());
        WaveNet waveNetLIZ = c1i4t.LIZ();
        waveNetLIZ.LIZ(LJ("MULTI_VIDEO_NET", String.valueOf(waveNetLIZ.hashCode()), string, shortVideoContext));
        SingleVideoConcatErrorReporter singleVideoConcatErrorReporter = (SingleVideoConcatErrorReporter) this.LJIILJJIL.getValue();
        singleVideoConcatErrorReporter.LIZLLL = shortVideoContext;
        waveNetLIZ.LIZ(singleVideoConcatErrorReporter);
        waveNetLIZ.LIZ(new C0T73() { // from class: com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.VideoJumper$createMultiVideoJumperAndStart$2
            @Override // X.C0T73
            public void onEvent(AbstractC745520T6d event) {
                C0T6Z c0t6z;
                WaveException waveException;
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = event instanceof C0T6Z;
                if (z || (event instanceof C0T6Y)) {
                    this.LIZ.getClass();
                    if (VideoJumper.LIZJ(event)) {
                        C1G59.LJIILIIL(C0RXM.LIZIZ, "wave error, bug ignore the error and do nothing");
                        return;
                    }
                    C0RXM c0rxm = C0RXM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wave error, msg:");
                    String extraMsg = null;
                    if (z && (c0t6z = (C0T6Z) event) != null && (waveException = c0t6z.LIZLLL) != null) {
                        extraMsg = waveException.getExtraMsg();
                    }
                    sb.append(extraMsg);
                    C1G59.LJIILIIL(c0rxm, StringBuilderCache.release(sb));
                    C620802Nn.LIZ(new ALambdaS847S0100000_16(this.LIZ, 560));
                }
            }
        });
        waveNetLIZ.LJII();
    }

    public static PerformanceMonitor LJ(String str, String str2, String str3, ShortVideoContext shortVideoContext) {
        return new PerformanceMonitor(str, str2, "tool_performance_start_edit_activity", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsJVMKt.listOf(new C761700TnZ(new C0R9A(str2, str, str3, shortVideoContext))), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new ALogReporter()}))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String netName, C0R50 stopRecordingCommandEvent, C0R5U componentConfig, ShortVideoContext shortVideoContext) {
        String actionTag;
        FlowConfig flowConfig;
        FlowCamera flowCamera;
        FlowControl nextFlowControl;
        Intrinsics.checkNotNullParameter(netName, "netName");
        Intrinsics.checkNotNullParameter(stopRecordingCommandEvent, "stopRecordingCommandEvent");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (((Boolean) this.LJ.x1.getValue()).booleanValue()) {
            if (stopRecordingCommandEvent.LIZLLL) {
                return;
            }
            this.LJ.iE0(new C0R50("status is alredy stopped"));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter infini edit page start: single video dag, netName: ");
        sb.append(netName);
        C0R9I.LIZIZ(StringBuilderCache.release(sb));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = shortVideoContext.F;
        Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
        LIZLLL(string, str);
        WaveNode waveNodeLIZ = C2381331I3s.LIZ(VideoJumpNodeTag.VideoRecordReadyStopNode, new ALambdaS847S0100000_16(this, 572), AFLambdaS412S0000000_52.get$arr$(72));
        WaveNode waveNodeLIZ2 = C2381331I3s.LIZ(VideoJumpNodeTag.StopCameraRecordTask, new ALambdaS847S0100000_16(this, 571), AFLambdaS412S0000000_52.get$arr$(71));
        WaveNode waveNode = new WaveNode(VideoJumpNodeTag.ReleaseMic, new ALambdaS847S0100000_16(this, 570));
        WaveNode waveNodeLIZ3 = C2381331I3s.LIZ(VideoJumpNodeTag.RealStopRecordNode, new ALambdaS847S0100000_16(this, 569), AFLambdaS412S0000000_52.get$arr$(70));
        WaveNode waveNodeLIZ4 = C2381331I3s.LIZ(VideoJumpNodeTag.HandleRecordStateNode, new ALambdaS847S0100000_16(this, 567), AFLambdaS412S0000000_52.get$arr$(68));
        WaveNode waveNodeLIZ5 = C2381331I3s.LIZ(VideoJumpNodeTag.IntentBuildNode, new ALambdaS847S0100000_16(this, 568), AFLambdaS412S0000000_52.get$arr$(69));
        WaveNode waveNodeLIZ6 = C2381331I3s.LIZ(VideoJumpNodeTag.GoEditActivityNode, new ALambdaS847S0100000_16(this, 566), AFLambdaS412S0000000_52.get$arr$(67));
        waveNodeLIZ2.LIZ(waveNodeLIZ);
        waveNode.LIZ(waveNodeLIZ2);
        waveNodeLIZ3.LIZ(waveNodeLIZ2);
        waveNodeLIZ4.LIZ(waveNodeLIZ3);
        InterfaceC674470QQw interfaceC674470QQwLJL = C2268221DjV.LIZ().LJL();
        Creation creation = shortVideoContext.U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (nextFlowControl = flowCamera.getNextFlowControl()) != null) {
            actionTag = nextFlowControl.getActionTag();
        } else {
            actionTag = null;
        }
        IFlowControlService iFlowControlServiceLIZLLL = interfaceC674470QQwLJL.LIZLLL(actionTag);
        if (iFlowControlServiceLIZLLL != null && (iFlowControlServiceLIZLLL instanceof InterfaceC678460Qcb)) {
            C2381331I3s.LIZ(VideoJumpNodeTag.FlowControlNode, new ALambdaS541S0200000_16(this, iFlowControlServiceLIZLLL, 61), AFLambdaS412S0000000_52.get$arr$(66)).LIZ(waveNodeLIZ4);
        } else {
            waveNodeLIZ5.LIZ(waveNodeLIZ4);
            waveNodeLIZ6.LIZ(waveNodeLIZ5);
        }
        C1I4T c1i4t = new C1I4T(netName, (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNodeLIZ}, 1));
        ((ArrayList) c1i4t.LIZ).add(stopRecordingCommandEvent);
        ((ArrayList) c1i4t.LIZ).add(shortVideoContext);
        ((ArrayList) c1i4t.LIZ).add(new InfiniPerformanceMonitorModel("SINGLE_VIDEO_NET", String.valueOf(-1056469918), string, false));
        c1i4t.LIZJ((C1I4U) this.LJIILIIL.getValue());
        c1i4t.LIZLLL((C1I4U) this.LJIIJJI.getValue());
        c1i4t.LIZIZ((C1I4U) this.LJIIL.getValue());
        WaveNet waveNetLIZ = c1i4t.LIZ();
        waveNetLIZ.LIZ(LJ("SINGLE_VIDEO_NET", String.valueOf(waveNetLIZ.hashCode()), string, shortVideoContext));
        SingleVideoConcatErrorReporter singleVideoConcatErrorReporter = (SingleVideoConcatErrorReporter) this.LJIILJJIL.getValue();
        singleVideoConcatErrorReporter.LIZLLL = shortVideoContext;
        waveNetLIZ.LIZ(singleVideoConcatErrorReporter);
        waveNetLIZ.LIZ(new C0T73() { // from class: com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.VideoJumper$createSingleVideoJumperAndStart$2
            @Override // X.C0T73
            public void onEvent(AbstractC745520T6d event) {
                C0T6Z c0t6z;
                WaveException waveException;
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = event instanceof C0T6Z;
                if (z || (event instanceof C0T6Y)) {
                    this.LIZ.getClass();
                    if (VideoJumper.LIZJ(event)) {
                        C1G59.LJIILIIL(C0RXM.LIZIZ, "wave error, bug ignore the error and do nothing");
                        return;
                    }
                    C0RXM c0rxm = C0RXM.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("wave error, msg:");
                    String extraMsg = null;
                    if (z && (c0t6z = (C0T6Z) event) != null && (waveException = c0t6z.LIZLLL) != null) {
                        extraMsg = waveException.getExtraMsg();
                    }
                    sb2.append(extraMsg);
                    C1G59.LJIILIIL(c0rxm, StringBuilderCache.release(sb2));
                    C620802Nn.LIZ(new ALambdaS847S0100000_16(this.LIZ, 565));
                }
            }
        });
        waveNetLIZ.LJII();
    }

    public VideoJumper(FragmentActivity activity, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider, Intent intent, AwemeRecordControlComponent recordControlCoreComponent, Function0 cameraApi, Function0 beautyApi, Function0 getRecommendMusic, Function0 stickerApi, Function0 recordRatioApi, Function0 creationXBizRecordApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(getRecommendMusic, "getRecommendMusic");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(creationXBizRecordApi, "creationXBizRecordApi");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = intent;
        this.LJ = recordControlCoreComponent;
        this.LJFF = cameraApi;
        this.LJI = beautyApi;
        this.LJII = getRecommendMusic;
        this.LJIIIIZZ = stickerApi;
        this.LJIIIZ = recordRatioApi;
        this.LJIIJ = creationXBizRecordApi;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(564));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(578));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(565));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 559));
    }
}
