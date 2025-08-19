package com.ss.android.ugc.aweme.shortvideo.cut;

import X.C01Z8;
import X.C0RYX;
import X.C0S1H;
import X.C0S70;
import X.C1776250wDM;
import X.C1900810zSG;
import X.C1ALD;
import X.C1ALG;
import X.C1ALH;
import X.C1ANJ;
import X.C1G59;
import X.C2181961AKx;
import X.C2268221DjV;
import X.C429380Glp;
import X.C676810QZw;
import X.C702680RaZ;
import X.C717080Rxn;
import X.C717260Ry5;
import X.C720240S6x;
import X.C720260S6z;
import X.InterfaceC730870Sew;
import Y.ACallableS389S0100000_1;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.content.Intent;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.ss.com.vboost.Status;
import android.view.SurfaceView;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.videoimagemixed.VideoImageMixedPresenter;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.filterparam.VEImageTransformFilterParam;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class VECutVideoPresenter implements ByteXGenericLifecycleObserver {
    public final String a;
    public final C1ALH b;
    public final boolean c;
    public final boolean d;
    public int e;
    public boolean f;
    public long g;
    public boolean h;
    public boolean i;
    public float j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1ALG f12379m;
    public ASVEEditor n;
    public VECutVideoPresenter$init$2$1 o;
    public CutMultiVideoViewModel p;
    public VEVideoCutterViewModel q;
    public VideoEditViewModel r;
    public final C2181961AKx s;

    /* renamed from: t, reason: collision with root package name */
    public final VideoImageMixedPresenter f12380t;
    public VECutVideoPresenter$init$2$2 u;
    public boolean v;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            performInit();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    public final long LJ() {
        C1ALG c1alg = this.f12379m;
        if (c1alg != null) {
            return c1alg.LIZIZ();
        }
        return 0L;
    }

    public final boolean LJII() {
        C1ALG c1alg = this.f12379m;
        if (c1alg != null) {
            return c1alg.LJ();
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void performInit() {
        if (!LJFF()) {
            this.b.LLJILJILJ();
        }
    }

    public final boolean LJI() {
        try {
            if (!C01Z8.LIZIZ.LIZ.getEnableReuseEditorForFastimport().booleanValue() || this.b.LLIIIZ() != 0) {
                return false;
            }
            if (this.v) {
                return false;
            }
            return true;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.vec3", "isenareuedi", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return false;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        if (!this.l) {
            return;
        }
        this.l = false;
        ASVEEditor aSVEEditor = this.n;
        if (aSVEEditor != null) {
            aSVEEditor.destroy();
        }
        this.b.LLIIZ();
        C1ALG c1alg = this.f12379m;
        if (c1alg != null) {
            Intrinsics.checkNotNull(c1alg);
            this.f12379m = null;
        }
        C1ALD c1ald = this.s.LIZ;
        if (c1ald != null) {
            c1ald.destroy();
        }
    }

    public final int LIZLLL() {
        VideoEditViewModel videoEditViewModel = this.r;
        VideoEditViewModel videoEditViewModel2 = null;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        if (videoEditViewModel.bl1().size() == 1) {
            return 1;
        }
        VideoEditViewModel videoEditViewModel3 = this.r;
        if (videoEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
        } else {
            videoEditViewModel2 = videoEditViewModel3;
        }
        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
        Intrinsics.checkNotNullExpressionValue(listBl1, "getOriginVideoList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBl1) {
            if (!((VideoSegment) obj).j) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            return 2;
        }
        return 3;
    }

    /* JADX WARN: Type inference failed for: r0v82, types: [com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$init$2$2] */
    /* JADX WARN: Type inference failed for: r0v85, types: [com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$init$2$1] */
    public final boolean LJFF() {
        int size;
        ASVEEditor aSVEEditor;
        boolean z;
        int iLJZL;
        long jLongValue;
        long jLJJJJIZL;
        C1ALG c1alg;
        int i;
        if (this.l) {
            return true;
        }
        VideoEditViewModel videoEditViewModel = this.r;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        if (videoEditViewModel.v.getValue() == null) {
            C1G59.LJI(C1776250wDM.LIZIZ, "VECutVideoPresenter,init error because of null cutVideoContext");
            return false;
        }
        VideoEditViewModel videoEditViewModel2 = this.r;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel2 = null;
        }
        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
        if (listBl1 == null || (size = listBl1.size()) == 0) {
            return false;
        }
        this.l = true;
        SurfaceView surfaceViewLJJI = this.b.LJJI();
        if (surfaceViewLJJI != null) {
            aSVEEditor = new ASVEEditor(this.a, surfaceViewLJJI);
        } else {
            aSVEEditor = new ASVEEditor(this.a);
        }
        if (this.o == null) {
            this.o = new VECommonCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$init$2$1
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i2, int i3, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i2, i3, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i2, int i3, float f, String str) {
                    if (i2 == 4101) {
                        VECutVideoPresenter vECutVideoPresenter = this.LIZ;
                        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(vECutVideoPresenter, 964);
                        vECutVideoPresenter.getClass();
                        VECutVideoPresenter.LIZJ(aLambdaS877S0100000_46);
                    }
                }
            };
        }
        VECutVideoPresenter$init$2$1 vECutVideoPresenter$init$2$1 = this.o;
        if (vECutVideoPresenter$init$2$1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoCallback");
            vECutVideoPresenter$init$2$1 = null;
        }
        aSVEEditor.LJJJI(vECutVideoPresenter$init$2$1);
        aSVEEditor.LLIFFJFJJ(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE);
        aSVEEditor.LJIIL(true);
        if (this.u == null) {
            this.u = new InterfaceC730870Sew() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter$init$2$2
                @Override // X.InterfaceC730870Sew
                public final void LJIILLIIL() {
                    VECutVideoPresenter vECutVideoPresenter = this.LIZ;
                    ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(vECutVideoPresenter, 965);
                    vECutVideoPresenter.getClass();
                    VECutVideoPresenter.LIZJ(aLambdaS877S0100000_46);
                }
            };
        }
        VECutVideoPresenter$init$2$2 vECutVideoPresenter$init$2$2 = this.u;
        if (vECutVideoPresenter$init$2$2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFrameListener");
            vECutVideoPresenter$init$2$2 = null;
        }
        aSVEEditor.LJJIL(vECutVideoPresenter$init$2$2);
        this.n = aSVEEditor;
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        float[] fArr = new float[size];
        int[] iArr3 = new int[size];
        if (listBl1 != null && (!listBl1.isEmpty())) {
            int i2 = 0;
            for (Object obj : listBl1) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoSegment videoSegment = (VideoSegment) obj;
                String strLJI = videoSegment.LJI(false);
                Intrinsics.checkNotNullExpressionValue(strLJI, "getPath(...)");
                arrayList.add(strLJI);
                iArr[i2] = (int) videoSegment.LJIIIIZZ();
                iArr2[i2] = (int) videoSegment.LJ();
                fArr[i2] = videoSegment.LJII();
                iArr3[i2] = videoSegment.k;
                i2 = i3;
            }
            if (this.b.LLIIIZ() == 0) {
                iArr[0] = 0;
                iArr2[0] = (int) listBl1.get(0).c;
                iArr3[0] = 0;
            }
        }
        final VETimelineParams vETimelineParams = new VETimelineParams((String[]) arrayList.toArray(new String[0]));
        ASVEEditor aSVEEditor2 = this.n;
        Intrinsics.checkNotNull(aSVEEditor2);
        C720240S6x c720240S6x = new C720240S6x(aSVEEditor2, vETimelineParams);
        final ASVEEditor aSVEEditor3 = this.n;
        Intrinsics.checkNotNull(aSVEEditor3);
        C0S70 c0s70 = new C0S70(aSVEEditor3, vETimelineParams) { // from class: X.0S6y
            public final C0S1H LIZ;
            public VETimelineParams LIZIZ;

            @Override // X.C0S70, X.C1ALD
            public final void LJIIIZ(boolean z2, boolean z3, List<? extends VideoSegment> list) {
            }

            @Override // X.C0S70, X.C1ALD
            public final void LIZIZ(int i4, int i5) {
                this.LIZ.LJJJZ(i4, i5);
            }

            @Override // X.C0S70, X.C1ALD
            public final void LJIIJJI(List<? extends VideoSegment> list, int i4) {
                if (!C676810QZw.LIZ(list)) {
                    C720260S6z.LIZ(this.LIZIZ, list);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aSVEEditor3, "veEditor");
                Intrinsics.checkNotNullParameter(vETimelineParams, "timelineParams");
                this.LIZ = aSVEEditor3;
                this.LIZIZ = vETimelineParams;
            }

            @Override // X.C0S70, X.C1ALD
            public final void LIZLLL(List<? extends VideoSegment> list, boolean z2) {
                C720260S6z.LIZLLL(this.LIZIZ, list);
                this.LIZ.LLFF(this.LIZIZ);
                if (z2) {
                    this.LIZ.LJJJJZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
                }
                LJI(0.0f, 1.0f, 1.0f, 0, 0);
            }

            @Override // X.C0S70, X.C1ALD
            public final void LJIIIIZZ(int i4, VideoSegment segment) {
                Intrinsics.checkNotNullParameter(segment, "segment");
                int i5 = segment.k;
                segment.k = 0;
                C720260S6z.LIZJ(this.LIZIZ, i4, segment);
                this.LIZ.LJJJ(this.LIZIZ, (int) segment.LJIIIIZZ(), (int) segment.LJ());
                segment.k = i5;
                LJI(i5, segment.l, segment.f12381m, 0, 0);
            }

            @Override // X.C0S70, X.C1ALD
            public final void LJIIL(int i4, int i5, List<? extends VideoSegment> videoList) {
                List<? extends VideoSegment> list;
                Intrinsics.checkNotNullParameter(videoList, "videoList");
                int size2 = videoList.size();
                String[] strArr = new String[size2];
                int[] iArr4 = new int[size2];
                int[] iArr5 = new int[size2];
                float[] fArr2 = new float[size2];
                int[] iArr6 = new int[size2];
                if (!videoList.isEmpty()) {
                    list = videoList;
                } else {
                    list = null;
                }
                int i6 = 0;
                if (list != null) {
                    int i7 = 0;
                    for (Object obj2 : list) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        VideoSegment videoSegment2 = (VideoSegment) obj2;
                        strArr[i7] = videoSegment2.LJI(false);
                        iArr4[i7] = (int) videoSegment2.LJIIIIZZ();
                        iArr5[i7] = (int) videoSegment2.LJ();
                        fArr2[i7] = videoSegment2.LJII();
                        iArr6[i7] = videoSegment2.k;
                        i7 = i8;
                    }
                }
                VETimelineParams vETimelineParams2 = new VETimelineParams(strArr);
                C720260S6z.LJ(vETimelineParams2, videoList, iArr4, iArr5, fArr2, iArr6);
                this.LIZIZ = vETimelineParams2;
                for (Object obj3 : videoList) {
                    int i9 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    this.LIZIZ.videoFileIndex[i6] = ((VideoSegment) obj3).a;
                    i6 = i9;
                }
            }
        };
        C2181961AKx c2181961AKx = this.s;
        c2181961AKx.LIZ = c720240S6x;
        c2181961AKx.LIZIZ = c0s70;
        this.f12380t.LIZ = this.n;
        SurfaceView surfaceViewLJJI2 = this.b.LJJI();
        if (surfaceViewLJJI2 != null) {
            Context contextLLJJIJI = this.b.LLJJIJI();
            ASVEEditor aSVEEditor4 = this.n;
            Intrinsics.checkNotNull(aSVEEditor4);
            this.f12379m = new C1ALG(contextLLJJIJI, surfaceViewLJJI2, this.b.LLIZLLLIL(), aSVEEditor4, this.c);
        }
        ASVEEditor aSVEEditor5 = this.n;
        if (aSVEEditor5 != null) {
            aSVEEditor5.LLILIL(C2268221DjV.LIZ().LJIJJ().getVideoWidth(), C2268221DjV.LIZ().LJIJJ().getVideoHeight());
            if (C1900810zSG.LIZJ && arrayList.size() > 1) {
                z = true;
                iLJZL = aSVEEditor5.LJZL(new C717260Ry5((String[]) arrayList.toArray(new String[0]), VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL));
            } else {
                z = false;
                C717080Rxn c717080Rxn = new C717080Rxn((String[]) arrayList.toArray(new String[0]));
                c717080Rxn.LIZIZ(VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                c717080Rxn.LIZIZ = iArr;
                c717080Rxn.LIZJ = iArr2;
                c717080Rxn.LJFF = fArr;
                iLJZL = aSVEEditor5.LJZL(c717080Rxn);
            }
            aSVEEditor5.LLJJIII().setEditorMode(0);
            if (iLJZL == 0) {
                C720260S6z.LJ(vETimelineParams, listBl1, iArr, iArr2, fArr, iArr3);
                ASVEEditor aSVEEditor6 = this.n;
                if (aSVEEditor6 != null) {
                    aSVEEditor6.LLFF(vETimelineParams);
                }
                this.f12380t.LIZIZ(listBl1);
                aSVEEditor5.setBackgroundColor(this.k);
                int iLIZ = C0RYX.LIZ();
                if (iLIZ <= 0) {
                    iLIZ = 30;
                }
                aSVEEditor5.LJIILIIL(iLIZ);
                aSVEEditor5.LLIILII(0, 1, 0.5f);
                if (z && this.h) {
                    aSVEEditor5.LJIJJLI(0);
                } else {
                    aSVEEditor5.LJIJJLI(1);
                }
                aSVEEditor5.LLFZ(true);
                aSVEEditor5.prepare();
                Pair<Long, Long> pairLJZ = this.b.LJZ();
                Long l = pairLJZ.first;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l2 = pairLJZ.second;
                if (l2 != null) {
                    jLJJJJIZL = l2.longValue();
                } else {
                    jLJJJJIZL = this.b.LJJJJIZL();
                }
                aSVEEditor5.LJJJZ((int) jLongValue, (int) jLJJJJIZL);
                if (listBl1 != null && (!listBl1.isEmpty())) {
                    VideoSegment videoSegment2 = listBl1.get(0);
                    if (this.b.LLIIIZ() == 0 && (i = videoSegment2.k) > 0) {
                        C2181961AKx c2181961AKx2 = this.s;
                        float f = i;
                        float f2 = videoSegment2.l;
                        float f3 = videoSegment2.f12381m;
                        C1ALD c1ald = c2181961AKx2.LIZ;
                        if (c1ald != null) {
                            c1ald.LJI(f, f2, f3, 0, 0);
                        }
                    }
                }
                boolean z2 = this.i;
                if (z2) {
                    C1ALG c1alg2 = this.f12379m;
                    if (c1alg2 != null) {
                        c1alg2.LJI(z2);
                    }
                    this.i = false;
                }
                if ((!z || !this.h) && (c1alg = this.f12379m) != null) {
                    c1alg.LJFF(this.g, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
                }
                this.b.LJJLIIIJILLIZJL(this.n);
                return true;
            }
        }
        return false;
    }

    public static void LJIIJ(Status status) {
        CapabilityScheduler.requestOptimizedScene(CustomScene.COMMON_TAB_SWITCH, status);
    }

    public static void LIZJ(Function0 function0) {
        Task.call(new ACallableS389S0100000_1(function0, 19), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJIIL(Pair<Long, Long> boundary) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        long jLJJJJIZL = this.b.LJJJJIZL();
        Long l = boundary.first;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = boundary.second;
        if (l2 != null) {
            Intrinsics.checkNotNull(l2);
            jLJJJJIZL = l2.longValue();
        }
        C2181961AKx c2181961AKx = this.s;
        int i = (int) jLongValue;
        int i2 = (int) jLJJJJIZL;
        if (c2181961AKx.LIZJ) {
            C1ALD c1ald = c2181961AKx.LIZIZ;
            if (c1ald != null) {
                c1ald.LIZIZ(i, i2);
                return;
            }
            return;
        }
        C1ALD c1ald2 = c2181961AKx.LIZ;
        if (c1ald2 == null) {
            return;
        }
        c1ald2.LIZIZ(i, i2);
    }

    public final void LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.p = (CutMultiVideoViewModel) ViewModelProviders.of(activity).get(CutMultiVideoViewModel.class);
        this.q = (VEVideoCutterViewModel) ViewModelProviders.of(activity).get(VEVideoCutterViewModel.class);
        this.r = (VideoEditViewModel) ViewModelProviders.of(activity).get(VideoEditViewModel.class);
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        this.v = Intrinsics.areEqual("from_chat", C702680RaZ.LIZIZ(intent).getEnterFrom());
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061bc6);
        this.b.LLIZLLLIL().getLifecycle().addObserver(this);
        if (this.d) {
            VEVideoCutterViewModel vEVideoCutterViewModel = this.q;
            if (vEVideoCutterViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
                vEVideoCutterViewModel = null;
            }
            ((LiveData) vEVideoCutterViewModel.a.getValue()).observe(this.b.LLIZLLLIL(), new AObjectS182S0100000_46(this, 225));
        }
    }

    public VECutVideoPresenter(String workspace, C1ALH viewProvider) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        this.a = workspace;
        this.b = viewProvider;
        this.c = true;
        this.d = true;
        this.e = -1;
        this.f = true;
        String str = C1900810zSG.LIZ;
        this.h = true;
        this.k = ViewCompat.MEASURED_STATE_MASK;
        this.s = new C2181961AKx();
        this.f12380t = new VideoImageMixedPresenter();
    }

    public final void LIZ(int i, List list) {
        long jLongValue;
        long jLJJJJIZL;
        Pair<Long, Long> pairLJZ = this.b.LJZ();
        Long l = pairLJZ.first;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = pairLJZ.second;
        if (l2 != null) {
            jLJJJJIZL = l2.longValue();
        } else {
            jLJJJJIZL = this.b.LJJJJIZL();
        }
        C2181961AKx c2181961AKx = this.s;
        C1ALD c1ald = c2181961AKx.LIZIZ;
        if (c1ald != null) {
            c1ald.LJIIJJI(list, i);
        }
        C1ALD c1ald2 = c2181961AKx.LIZ;
        if (c1ald2 != null) {
            c1ald2.LJIIJJI(list, i);
        }
        if (c2181961AKx.LIZJ) {
            C1ALD c1ald3 = c2181961AKx.LIZIZ;
            if (c1ald3 != null) {
                c1ald3.LJII(i, list);
                return;
            }
            return;
        }
        C1ALD c1ald4 = c2181961AKx.LIZ;
        if (c1ald4 != null) {
            c1ald4.LJII(i, list);
        }
        C1ALD c1ald5 = c2181961AKx.LIZ;
        if (c1ald5 == null) {
            return;
        }
        c1ald5.LIZIZ((int) jLongValue, (int) jLJJJJIZL);
    }

    public final void LJIILIIL(VideoSegment videoSegment, long j, long j2) {
        VEImageTransformFilterParam vEImageTransformFilterParamLIZ;
        VideoImageMixedPresenter videoImageMixedPresenter = this.f12380t;
        videoImageMixedPresenter.getClass();
        String str = C1900810zSG.LIZ;
        if (videoImageMixedPresenter.LIZ != null && videoSegment != null) {
            if (!C676810QZw.LIZ(videoImageMixedPresenter.LIZJ)) {
                int size = ((ArrayList) videoImageMixedPresenter.LIZJ).size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = ((Number) ((ArrayList) videoImageMixedPresenter.LIZJ).get(i)).intValue();
                }
                ((ArrayList) videoImageMixedPresenter.LIZJ).clear();
                C0S1H c0s1h = videoImageMixedPresenter.LIZ;
                Intrinsics.checkNotNull(c0s1h);
                c0s1h.LLJI(iArr);
            }
            if (videoImageMixedPresenter.LIZIZ && C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false)) && (vEImageTransformFilterParamLIZ = VideoImageMixedPresenter.LIZ(videoSegment.s)) != null) {
                C0S1H c0s1h2 = videoImageMixedPresenter.LIZ;
                Intrinsics.checkNotNull(c0s1h2);
                int iLLILZ = c0s1h2.LLILZ(vEImageTransformFilterParamLIZ, (int) j, (int) j2);
                C0S1H c0s1h3 = videoImageMixedPresenter.LIZ;
                Intrinsics.checkNotNull(c0s1h3);
                c0s1h3.updateTrackFilterParam(iLLILZ, vEImageTransformFilterParamLIZ);
                ((ArrayList) videoImageMixedPresenter.LIZJ).add(Integer.valueOf(iLLILZ));
            }
        }
    }

    public static void LJIIJJI(VECutVideoPresenter vECutVideoPresenter, int i, float f, float f2, float f3, int i2, int i3, int i4) {
        boolean z;
        int i5 = i3;
        int i6 = i2;
        float f4 = f2;
        if ((i4 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        float f5 = 1.0f;
        if ((i4 & 8) != 0) {
            f4 = 1.0f;
        }
        if ((i4 & 16) == 0) {
            f5 = f3;
        }
        if ((i4 & 32) != 0) {
            i6 = 0;
        }
        if ((i4 & 64) != 0) {
            i5 = 0;
        }
        vECutVideoPresenter.j = f;
        if (z) {
            C1ALD c1ald = vECutVideoPresenter.s.LIZ;
            if (c1ald != null) {
                c1ald.LJI(f, f4, f5, i6, i5);
                return;
            }
            return;
        }
        C1ALD c1ald2 = vECutVideoPresenter.s.LIZ;
        if (c1ald2 == null) {
            return;
        }
        c1ald2.LJ(f, i);
    }

    public static void LJIIIIZZ(int i, long j, long j2, C1ANJ c1anj, int i2, String str, int i3, float f) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fps_time", String.valueOf(j));
            jSONObject.put("compile_time", String.valueOf(j2));
            jSONObject.put("is_hard_encode", String.valueOf(c1anj.LJI));
            jSONObject.put("fps", String.valueOf(c1anj.LJFF));
            jSONObject.put("ext", String.valueOf(i3));
            jSONObject.put("f", String.valueOf(f));
            jSONObject.put("errorCode", String.valueOf(i2));
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
            TerminalMonitor.monitorStatusRate("av_ve_import_compile", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.vec3", "mocom4pr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
