package com.ss.android.ugc.aweme.photo.jump;

import X.C0R23;
import X.C0R8G;
import X.C0R98;
import X.C0R9A;
import X.C0R9I;
import X.C0RJR;
import X.C0RJS;
import X.C0RJY;
import X.C1I41;
import X.C1I4T;
import X.C1I4U;
import X.C2381321I3r;
import X.C2381331I3s;
import X.C745530T6e;
import X.C761700TnZ;
import X.InterfaceC620502Nk;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690940Qwj;
import X.InterfaceC691100Qwz;
import X.InterfaceC692890Qzs;
import X.InterfaceC694670R6o;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.tools.performance.ALogReporter;
import com.ss.android.ugc.tools.performance.TEAReporter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
import kotlin.jvm.internal.ALambdaS112S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PhotoJumper {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewModelProvider LIZJ;
    public final ShortVideoContext LIZLLL;
    public final C0RJS LJ;
    public final Function0<InterfaceC688630Qt0> LJFF;
    public final Function0<InterfaceC690940Qwj> LJI;
    public final Function0<C0R23> LJII;
    public final Function0<InterfaceC687550QrG> LJIIIIZZ;
    public final Function0<InterfaceC692890Qzs> LJIIIZ;
    public final Function0<RecordRatioApiComponent> LJIIJ;
    public final Function0<InterfaceC694670R6o> LJIIJJI;
    public final Function0<InterfaceC691100Qwz> LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PhotoJumpNodeTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PhotoJumpNodeTag[] $VALUES;
        public static final PhotoJumpNodeTag HDPhotoRenderFrameTask;
        public static final PhotoJumpNodeTag HDPhotoTakeTask;
        public static final PhotoJumpNodeTag IntentNode;
        public static final PhotoJumpNodeTag Jump2EditActivityNode;
        public static final PhotoJumpNodeTag LivePhotoTakeTask;
        public static final PhotoJumpNodeTag PhotoTakeByGLCacheTask;
        public static final PhotoJumpNodeTag PhotoTakeEffectFrameTask;
        public static final PhotoJumpNodeTag PhotoTakeOriginFrameTask;
        public static final PhotoJumpNodeTag PhotoTakeTaskWithTwoFrames;
        public static final PhotoJumpNodeTag PostAssembleIntentNode;
        public static final PhotoJumpNodeTag SaveEffectFrameBitmapTask;
        public static final PhotoJumpNodeTag SaveGLCacheFrameBitmapTask;
        public static final PhotoJumpNodeTag SaveOriginFrameBitmapTask;

        public static EnumEntries<PhotoJumpNodeTag> getEntries() {
            return $ENTRIES;
        }

        public static PhotoJumpNodeTag[] values() {
            return (PhotoJumpNodeTag[]) $VALUES.clone();
        }

        static {
            PhotoJumpNodeTag photoJumpNodeTag = new PhotoJumpNodeTag("IntentNode", 0);
            IntentNode = photoJumpNodeTag;
            PhotoJumpNodeTag photoJumpNodeTag2 = new PhotoJumpNodeTag("PhotoTakeTaskWithTwoFrames", 1);
            PhotoTakeTaskWithTwoFrames = photoJumpNodeTag2;
            PhotoJumpNodeTag photoJumpNodeTag3 = new PhotoJumpNodeTag("PhotoTakeEffectFrameTask", 2);
            PhotoTakeEffectFrameTask = photoJumpNodeTag3;
            PhotoJumpNodeTag photoJumpNodeTag4 = new PhotoJumpNodeTag("PhotoTakeOriginFrameTask", 3);
            PhotoTakeOriginFrameTask = photoJumpNodeTag4;
            PhotoJumpNodeTag photoJumpNodeTag5 = new PhotoJumpNodeTag("PhotoTakeByGLCacheTask", 4);
            PhotoTakeByGLCacheTask = photoJumpNodeTag5;
            PhotoJumpNodeTag photoJumpNodeTag6 = new PhotoJumpNodeTag("SaveEffectFrameBitmapTask", 5);
            SaveEffectFrameBitmapTask = photoJumpNodeTag6;
            PhotoJumpNodeTag photoJumpNodeTag7 = new PhotoJumpNodeTag("SaveOriginFrameBitmapTask", 6);
            SaveOriginFrameBitmapTask = photoJumpNodeTag7;
            PhotoJumpNodeTag photoJumpNodeTag8 = new PhotoJumpNodeTag("SaveGLCacheFrameBitmapTask", 7);
            SaveGLCacheFrameBitmapTask = photoJumpNodeTag8;
            PhotoJumpNodeTag photoJumpNodeTag9 = new PhotoJumpNodeTag("PostAssembleIntentNode", 8);
            PostAssembleIntentNode = photoJumpNodeTag9;
            PhotoJumpNodeTag photoJumpNodeTag10 = new PhotoJumpNodeTag("Jump2EditActivityNode", 9);
            Jump2EditActivityNode = photoJumpNodeTag10;
            PhotoJumpNodeTag photoJumpNodeTag11 = new PhotoJumpNodeTag("LivePhotoTakeTask", 10);
            LivePhotoTakeTask = photoJumpNodeTag11;
            PhotoJumpNodeTag photoJumpNodeTag12 = new PhotoJumpNodeTag("HDPhotoTakeTask", 11);
            HDPhotoTakeTask = photoJumpNodeTag12;
            PhotoJumpNodeTag photoJumpNodeTag13 = new PhotoJumpNodeTag("HDPhotoRenderFrameTask", 12);
            HDPhotoRenderFrameTask = photoJumpNodeTag13;
            PhotoJumpNodeTag[] photoJumpNodeTagArr = {photoJumpNodeTag, photoJumpNodeTag2, photoJumpNodeTag3, photoJumpNodeTag4, photoJumpNodeTag5, photoJumpNodeTag6, photoJumpNodeTag7, photoJumpNodeTag8, photoJumpNodeTag9, photoJumpNodeTag10, photoJumpNodeTag11, photoJumpNodeTag12, photoJumpNodeTag13};
            $VALUES = photoJumpNodeTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(photoJumpNodeTagArr);
        }

        public static PhotoJumpNodeTag valueOf(String str) {
            return (PhotoJumpNodeTag) Enum.valueOf(PhotoJumpNodeTag.class, str);
        }

        public PhotoJumpNodeTag(String str, int i) {
        }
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

    public final PerformanceMonitor LJ(String str, String str2, String str3) {
        return new PerformanceMonitor(str, str2, "tool_performance_start_edit_activity", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsJVMKt.listOf(new C761700TnZ(new C0R9A(str2, str, str3, this.LIZLLL))), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new ALogReporter()}))));
    }

    public final void LIZ(long j, C0R8G photoResult, String str) {
        Ratio ratioLIZIZ;
        com.ss.android.ugc.aweme.shortvideo.record.Ratio ratioM40;
        Intrinsics.checkNotNullParameter(photoResult, "photoResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter infini edit page start: createLivePhotoNetAndStart dag, netTag: ");
        sb.append("LIVE_PHOTO_NET");
        C0R9I.LIZIZ(StringBuilderCache.release(sb));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str2 = this.LIZLLL.F;
        Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
        LIZLLL(string, str2);
        WaveNode waveNodeLIZ = C2381331I3s.LIZ(PhotoJumpNodeTag.IntentNode, new ALambdaS847S0100000_16(this, 370), AFLambdaS412S0000000_52.get$arr$(46));
        WaveNode waveNodeLIZ2 = C2381331I3s.LIZ(PhotoJumpNodeTag.PostAssembleIntentNode, new ALambdaS847S0100000_16(this, 369), AFLambdaS412S0000000_52.get$arr$(45));
        WaveNode waveNodeLIZ3 = C2381331I3s.LIZ(PhotoJumpNodeTag.Jump2EditActivityNode, new ALambdaS847S0100000_16(this, 368), AFLambdaS412S0000000_52.get$arr$(44));
        WaveNode waveNodeLIZ4 = C2381331I3s.LIZ(PhotoJumpNodeTag.LivePhotoTakeTask, new ALambdaS847S0100000_16(photoResult, 371), AFLambdaS412S0000000_52.get$arr$(48));
        WaveNode waveNodeLIZ5 = C2381331I3s.LIZ(PhotoJumpNodeTag.PhotoTakeOriginFrameTask, new ALambdaS112S1000000_16(str, 2), AFLambdaS412S0000000_52.get$arr$(47));
        waveNodeLIZ5.LIZ(waveNodeLIZ4);
        waveNodeLIZ2.LIZ(waveNodeLIZ4, waveNodeLIZ);
        waveNodeLIZ3.LIZ(waveNodeLIZ2, waveNodeLIZ5);
        C1I4T c1i4t = new C1I4T("LIVE_PHOTO_NET", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNodeLIZ4, waveNodeLIZ}, 2));
        ((ArrayList) c1i4t.LIZ).add(Long.valueOf(j));
        ((ArrayList) c1i4t.LIZ).add(this.LIZLLL);
        List<Object> list = c1i4t.LIZ;
        RecordRatioApiComponent recordRatioApiComponentInvoke = this.LJIIJ.invoke();
        if (recordRatioApiComponentInvoke != null && (ratioM40 = recordRatioApiComponentInvoke.M40()) != null) {
            ratioLIZIZ = ShootPhotoJumperKt.LIZIZ(ratioM40);
        } else {
            ratioLIZIZ = null;
        }
        ((ArrayList) list).add(new C0RJY(ratioLIZIZ));
        ((ArrayList) c1i4t.LIZ).add(new InfiniPerformanceMonitorModel("LIVE_PHOTO_NET", String.valueOf(-479742403), string, false));
        c1i4t.LIZJ((C1I4U) this.LJIILL.getValue());
        c1i4t.LIZLLL((C1I4U) this.LJIILIIL.getValue());
        c1i4t.LIZIZ((C1I4U) this.LJIILJJIL.getValue());
        WaveNet waveNetLIZ = c1i4t.LIZ();
        waveNetLIZ.LIZ(LJ("LIVE_PHOTO_NET", String.valueOf(-479742403), string));
        waveNetLIZ.LIZ(new C0RJR("LIVE_PHOTO_NET", this.LJIIIZ.invoke()));
        waveNetLIZ.LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r26, long r27, java.lang.String r29, boolean r30, boolean r31, java.lang.Float r32) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.photo.jump.PhotoJumper.LIZIZ(java.lang.String, long, java.lang.String, boolean, boolean, java.lang.Float):void");
    }

    public /* synthetic */ PhotoJumper(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider, ShortVideoContext shortVideoContext, C0RJS c0rjs, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07) {
        this(fragmentActivity, lifecycleOwner, viewModelProvider, shortVideoContext, c0rjs, function0, function02, function03, function04, function05, function06, function07, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoJumper(FragmentActivity activity, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider, ShortVideoContext shortVideoContext, C0RJS takePhotoService, Function0<? extends InterfaceC688630Qt0> stickerApi, Function0<? extends InterfaceC690940Qwj> beautyApi, Function0<? extends C0R23> filterApi, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC694670R6o> creationXBizRecordApi, Function0<? extends InterfaceC691100Qwz> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(filterApi, "filterApi");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(creationXBizRecordApi, "creationXBizRecordApi");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = shortVideoContext;
        this.LJ = takePhotoService;
        this.LJFF = stickerApi;
        this.LJI = beautyApi;
        this.LJII = filterApi;
        this.LJIIIIZZ = cameraApi;
        this.LJIIIZ = recordControlApi;
        this.LJIIJ = recordRatioApi;
        this.LJIIJJI = creationXBizRecordApi;
        this.LJIIL = function0;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(260));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(340));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(261));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 385));
    }
}
