package com.ss.android.ugc.aweme.album.api.impl;

import X.C0MDO;
import X.C0RJA;
import X.C1108450eqG;
import X.C1496380ovx;
import X.C1ANJ;
import X.C1FEZ;
import X.C1G59;
import X.C2268221DjV;
import X.C429360Gln;
import X.C433190Gry;
import X.C701750RXu;
import X.C701770RXw;
import X.C702680RaZ;
import X.C702830Rao;
import X.InterfaceC679930Qey;
import X.InterfaceC701780RXx;
import Y.ACListenerS53S0100000_16;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS1S1102200_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

@Deprecated(message = "多素材场景使用 OptimizedChosenResultImpl")
/* loaded from: classes9.dex */
public final class CutOptimizedVideoChosenResultImpl extends C0RJA {
    public final Function1<Integer, Unit> n;
    public int o;
    public ArrayList<VideoSegment> p;
    public Workspace q;
    public InterfaceC679930Qey r;
    public Job s;

    /* renamed from: t, reason: collision with root package name */
    public CutOptimizedCompressVideoHelper f8559t;
    public boolean u;
    public LiveModel v;
    public boolean w;
    public CommerceModel x;
    public boolean y;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    public final void LJIIIIZZ() {
        if (!this.a.isFinishing()) {
            InterfaceC679930Qey interfaceC679930Qey = this.r;
            if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
                return;
            }
            InterfaceC679930Qey interfaceC679930Qey2 = this.r;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.show();
                return;
            }
            Activity activity = this.a;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = this.a.getString(R.string.__res_0x7f112123);
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS53S0100000_16(this, 32);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1520, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.r = interfaceC679930QeyLIZ;
        }
    }

    public final boolean LJI(VideoSegment videoSegment) {
        try {
            Pair pairLIZ = C1108450eqG.LIZ(Math.min(videoSegment.g, videoSegment.h), Math.max(videoSegment.g, videoSegment.h), videoSegment.LJFF(), videoSegment.LIZJ());
            this.o = ((Number) pairLIZ.getFirst()).intValue();
            videoSegment.E = ((Boolean) pairLIZ.getSecond()).booleanValue();
            if (this.o == 0) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.api.im.cut23", "canfas1imp1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILIIL(C433190Gry.LIZIZ, e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SystemClock.uptimeMillis();
        this.v = (LiveModel) data.getSerializableExtra("live_publish_model");
        this.w = data.getBooleanExtra("extra_enter_from_live", false);
        this.y = Intrinsics.areEqual("click_fast_album", C702680RaZ.LIZIZ(data).getEnterMethodAlbum());
        this.x = C702680RaZ.LIZLLL(data);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        T arrayList = parcelableArrayListExtra;
        if (parcelableArrayListExtra == null) {
            arrayList = new ArrayList();
        }
        objectRef.element = arrayList;
        Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
        Intrinsics.checkNotNull(parcelableExtra);
        ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableExtra;
        shortVideoContext.E6 = (RecordPerfData) data.getParcelableExtra("extra_record_perf_data");
        this.e = shortVideoContext;
        LJ().k = (UnModifyPublishParams) data.getParcelableExtra("unmodifiable_publish_params");
        this.f = data.getStringExtra("sticker_id_from_im");
        C429360Gln.LIZIZ(LJ().F, (List) objectRef.element, AFLambdaS314S0000000_16.get$arr$(73), new ALambdaS239S0300000_16(objectRef, (Ref.ObjectRef<ArrayList<MediaModel>>) this, (C0RJA) data, (Intent) 11));
    }

    @Override // X.C0RJA
    public final void LJFF(List<? extends AVMusic> list) {
        boolean z;
        InterfaceC701780RXx interfaceC701780RXx;
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        List<? extends MediaModel> list2 = this.d;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedMediaData");
            list2 = null;
        }
        int i = 1;
        this.p = C702830Rao.LIZIZ(list2, false, this.l, true, 2);
        this.q = C1FEZ.LIZ();
        ArrayList<VideoSegment> arrayList = this.p;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSegment");
            arrayList = null;
        }
        Iterator<VideoSegment> it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!LJI(it.next())) {
                if (i2 >= 0) {
                    z = true;
                }
            } else {
                i2++;
            }
        }
        z = false;
        this.u = z;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        ShortVideoContext shortVideoContextLJ = LJ();
        boolean z2 = !this.u;
        ArrayList<VideoSegment> arrayList2 = this.p;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSegment");
            arrayList2 = null;
        }
        VideoQualityWatchDog.LJJIIZI(shortVideoContextLJ, z2, arrayList2);
        if (this.u && (interfaceC701780RXx = C701770RXw.LIZ) != null) {
            ((C701750RXu) interfaceC701780RXx).LIZ.Kf1(C1496380ovx.LIZ("bpea-camera_tools_video_process_release"), false, false);
        }
        boolean z3 = !this.u;
        ArrayList<VideoSegment> arrayList3 = this.p;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSegment");
            arrayList3 = null;
        }
        if (arrayList3.size() > 1) {
            i = 2;
        }
        StickPointMobEventHelper.LJIILL(i, String.valueOf(this.o), z3);
        if (this.j) {
            return;
        }
        if (this.u) {
            LJIIIIZZ();
        }
        CreativeMonitorExperiment.LJ("import_transcoding_start");
        this.s = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new CutOptimizedVideoChosenResultImpl$nextStep$2(this, list, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutOptimizedVideoChosenResultImpl(FragmentActivity activity, long j, long j2, Function1 function1) {
        super(activity, j, j2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.n = function1;
    }

    public static void LJII(CutOptimizedVideoChosenResultImpl cutOptimizedVideoChosenResultImpl, int i, long j, long j2, C1ANJ c1anj) {
        cutOptimizedVideoChosenResultImpl.getClass();
        CreativeMonitorExperiment.LJII("av_ve_import_compile", new ALambdaS1S1102200_16(i, j, j2, c1anj, 0, "", 1));
    }
}
