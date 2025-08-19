package com.ss.android.ugc.aweme.shortvideo.edit.chapter;

import X.C1114520f03;
import X.C1114540f05;
import X.C1115310f1K;
import X.C1395270mIs;
import X.C1883060yzd;
import X.C1897580zN3;
import X.C752070TVi;
import X.C756850Tfk;
import X.C765500Tth;
import X.InterfaceC1115300f1J;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897890zNY;
import Y.AComparatorS63S0000000_9;
import android.view.SurfaceView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterToolsInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S0101100_25;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VideoChapterManager implements InterfaceC1897500zMv, ByteXGenericLifecycleObserver {
    public final C1897580zN3 a;
    public final String b;
    public IChapterEditData c;
    public final int d;
    public final int e;
    public final int f;
    public final List<ChapterDetail> g;
    public final ChapterPlayerImpl h;
    public final List<InterfaceC1897890zNY> i;
    public ChapterDetail j;
    public ChapterDetail k;
    public List<ChapterBarColorModel> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12416m;
    public List<? extends ChapterDetail> n;
    public String o;
    public String p;
    public String q;
    public boolean r;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    /* loaded from: classes19.dex */
    public final class ChapterPlayerImpl implements InterfaceC1897460zMr, INLEListenerCommon, INLEListenerPlayerStatus, INLEListenerVideoOutput, INLEListenerFirstFrame {
        public NLEMediaSessionPublic b;
        public long c;
        public NLEEditor f;
        public final List<InterfaceC1115300f1J> a = new ArrayList();
        public long d = -1;
        public volatile int e = -1;
        public final MutableLiveData<Long> g = new MutableLiveData<>();

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
        public final void onStop() {
        }

        @Override // X.InterfaceC1897460zMr
        public final MutableLiveData LJFF() {
            return this.g;
        }

        @Override // X.InterfaceC1897460zMr
        public final NLEMediaSessionPublic LJI() {
            return this.b;
        }

        @Override // X.InterfaceC1897460zMr
        public final boolean isPlaying() {
            if (this.e == 0) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1897460zMr
        public final int getVideoHeight() {
            IChapterEditData iChapterEditData = VideoChapterManager.this.c;
            if (iChapterEditData != null) {
                return iChapterEditData.videoHeight();
            }
            return -1;
        }

        @Override // X.InterfaceC1897460zMr
        public final int getVideoWidth() {
            IChapterEditData iChapterEditData = VideoChapterManager.this.c;
            if (iChapterEditData != null) {
                return iChapterEditData.videoWidth();
            }
            return -1;
        }

        @Override // X.InterfaceC1897460zMr
        public final long LIZIZ() {
            long duration;
            INLEPlayer iNLEPlayerLJIIIIZZ;
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
            if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                duration = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).getDuration();
            } else {
                duration = -1;
            }
            return timeUnit.toMillis(duration);
        }

        @Override // X.InterfaceC1897460zMr
        public final long LIZLLL() {
            long currentPosition;
            INLEPlayer iNLEPlayerLJIIIIZZ;
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
            if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                currentPosition = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).getCurrentPosition();
            } else {
                currentPosition = -1;
            }
            return timeUnit.toMillis(currentPosition);
        }

        @Override // X.InterfaceC1897460zMr
        public final List<NLETrackSlot> LJIIIIZZ() {
            NLEModel nLEModel;
            NLETrack nLETrackLJJJLL;
            ArrayList<NLETrackSlot> arrayListLJJLIIJ;
            NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
            if (nLEMediaSessionPublic != null && (nLEModel = nLEMediaSessionPublic.LJ) != null && (nLETrackLJJJLL = nLEModel.LJJJLL()) != null && (arrayListLJJLIIJ = nLETrackLJJJLL.LJJLIIJ()) != null) {
                return arrayListLJJLIIJ;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
        public final void LJIILLIIL() {
            C1115310f1K.LIZ(VideoChapterManager.this.b, "video onRendered onFirstFrame");
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC1115300f1J) it.next()).onFirstFrame();
            }
        }

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
        public final void onDestroy() {
            C1115310f1K.LIZ(VideoChapterManager.this.b, "video onDestroy");
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC1115300f1J) it.next()).onDestroy();
            }
        }

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
        public final void onPause() {
            C1115310f1K.LIZ(VideoChapterManager.this.b, "video onPause");
            this.e = 1;
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC1115300f1J) it.next()).onPause();
            }
        }

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
        public final void onPlay() {
            C1115310f1K.LIZ(VideoChapterManager.this.b, "video onPlay");
            this.e = 0;
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC1115300f1J) it.next()).onPlay();
            }
        }

        @Override // X.InterfaceC1897460zMr
        public final void pause() {
            NLEPlayerState nLEPlayerStateState;
            INLEPlayer iNLEPlayerLJIIIIZZ;
            INLEPlayer iNLEPlayerLJIIIIZZ2;
            NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
            if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                nLEPlayerStateState = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).state();
            } else {
                nLEPlayerStateState = null;
            }
            if (nLEPlayerStateState == NLEPlayerState.STARTED) {
                C1115310f1K.LIZ(VideoChapterManager.this.b, "video pause");
                NLEMediaSessionPublic nLEMediaSessionPublic2 = this.b;
                if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).pause();
                }
            }
        }

        @Override // X.InterfaceC1897460zMr
        public final void LJ(InterfaceC1115300f1J onChapterPlayerListener) {
            Intrinsics.checkNotNullParameter(onChapterPlayerListener, "onChapterPlayerListener");
            ((ArrayList) this.a).remove(onChapterPlayerListener);
        }

        public ChapterPlayerImpl() {
        }

        @Override // X.InterfaceC1897460zMr
        public final void LIZJ(InterfaceC1115300f1J onChapterPlayerListener) {
            Intrinsics.checkNotNullParameter(onChapterPlayerListener, "onChapterPlayerListener");
            if (!((ArrayList) this.a).contains(onChapterPlayerListener)) {
                ((ArrayList) this.a).add(onChapterPlayerListener);
            }
        }

        @Override // X.InterfaceC1897460zMr
        public final void play(boolean z) {
            INLEPlayer iNLEPlayerLJIIIIZZ;
            INLEPlayer iNLEPlayerLJIIIIZZ2;
            INLEPlayer iNLEPlayerLJIIIIZZ3;
            String str = VideoChapterManager.this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video play isContinue=");
            sb.append(z);
            C1115310f1K.LIZIZ(str, StringBuilderCache.release(sb));
            if (z) {
                NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
                if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).play();
                    return;
                }
                return;
            }
            NLEMediaSessionPublic nLEMediaSessionPublic2 = this.b;
            if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).M0(0L, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
            }
            NLEMediaSessionPublic nLEMediaSessionPublic3 = this.b;
            if (nLEMediaSessionPublic3 == null || (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic3.LJIIIIZZ()) == null) {
                return;
            }
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).play();
        }

        @Override // X.InterfaceC1897460zMr
        public final void LIZ(SurfaceView surfaceView) {
            NLEModel nLEModelLJIIIZ;
            String nleData;
            NLEEditor nLEEditor;
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            NLEModel nLEModelLJIIIZ2 = null;
            NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(new NLEMediaConfig(), surfaceView, null);
            this.f = new NLEEditor();
            IChapterEditData iChapterEditData = VideoChapterManager.this.c;
            if (iChapterEditData != null && (nleData = iChapterEditData.getNleData()) != null && (nLEEditor = this.f) != null) {
                nLEEditor.LJIILIIL(nleData);
            }
            NLEEditor nLEEditor2 = this.f;
            if (nLEEditor2 != null && (nLEModelLJIIIZ = nLEEditor2.LJIIIZ()) != null) {
                C752070TVi.LJIIJ(nLEModelLJIIIZ);
            }
            ((C1114540f05) nLEMediaSessionPublicLIZ.LJFF()).LJIIL(true);
            NLEEditor nLEEditor3 = this.f;
            if (nLEEditor3 != null) {
                nLEModelLJIIIZ2 = nLEEditor3.LJIIIZ();
            }
            nLEMediaSessionPublicLIZ.LJIIIZ(nLEModelLJIIIZ2);
            ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).prepare();
            ((C1114520f03) nLEMediaSessionPublicLIZ.LJI()).LJJZ(NLEPlayerPreviewMode.FILL);
            this.c = TimeUnit.MICROSECONDS.toMillis(((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).getDuration());
            ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).LJIILL = this;
            ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).W0(this);
            ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).X0(this);
            ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).LLFII(this);
            this.b = nLEMediaSessionPublicLIZ;
        }

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
        public final void LLLILZLLLI(int i, long j) {
            long millis = TimeUnit.MICROSECONDS.toMillis(j);
            if (millis != this.d) {
                this.d = millis;
                if (i == 0 && isPlaying()) {
                    C1395270mIs.LIZLLL(0L, new ALambdaS18S0101100_25(this, millis, i, 0));
                }
            }
        }

        @Override // X.InterfaceC1897460zMr
        public final void LJII(int i, long j) {
            INLEPlayer iNLEPlayerLJIIIIZZ;
            String str = VideoChapterManager.this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seek  timeline = ");
            sb.append(j);
            sb.append("，source=");
            sb.append(i);
            C1115310f1K.LIZ(str, StringBuilderCache.release(sb));
            NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
            if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).M0(TimeUnit.MILLISECONDS.toMicros(j), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
            }
            this.d = j;
            C1395270mIs.LIZLLL(0L, new ALambdaS18S0101100_25(this, j, i, 1));
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIIIZ(int r18, long r19) {
            /*
                Method dump skipped, instructions count: 616
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager.ChapterPlayerImpl.LJIIIZ(int, long):void");
        }

        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
        public final void LLIIIL(int i, long j, float f, String str) {
            String str2 = VideoChapterManager.this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type = ");
            sb.append(i);
            sb.append(", msg = ");
            sb.append(str);
            C1115310f1K.LIZ(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final String LJIIIIZZ() {
        return this.q;
    }

    @Override // X.InterfaceC1897500zMv
    public final List<ChapterDetail> LJIIIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1897500zMv
    public final boolean LJIILIIL() {
        return this.f12416m;
    }

    @Override // X.InterfaceC1897500zMv
    public final List<ChapterBarColorModel> LJIILL() {
        return this.l;
    }

    @Override // X.InterfaceC1897500zMv
    public final ChapterDetail LJIIZILJ() {
        return this.j;
    }

    @Override // X.InterfaceC1897500zMv
    public final boolean LIZJ() {
        return !this.g.isEmpty();
    }

    @Override // X.InterfaceC1897500zMv
    public final Chapter LJIIJJI() {
        List<ChapterDetail> list = this.g;
        return new Chapter(CollectionsKt___CollectionsKt.toMutableList((Collection) list), Integer.valueOf(this.f12416m ? 1 : 0), LJI(), this.q, this.l);
    }

    @Override // X.InterfaceC1897500zMv
    public final ChapterToolsInfo LJI() {
        String str = this.o;
        if (str == null || str.length() == 0) {
            str = "-2";
        }
        List<? extends ChapterDetail> list = this.n;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        return new ChapterToolsInfo(str, arrayList, this.p, null, Integer.valueOf((int) (System.currentTimeMillis() / 1000)), "0", "0", ProfileManager.VERSION);
    }

    @Override // X.InterfaceC1897500zMv
    public final String LJIILLIIL() {
        if (!Intrinsics.areEqual(this.o, ProfileManager.VERSION) && !Intrinsics.areEqual(this.o, "2") && !Intrinsics.areEqual(this.o, "3")) {
            return "chapter_edit_page";
        }
        return "recommend_overview";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        INLEPlayer iNLEPlayerLJIIIIZZ3;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.h.b;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).LLILZ();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic2 = this.h.b;
        if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).S0();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic3 = this.h.b;
        if (nLEMediaSessionPublic3 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic3.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
        NLEEditor nLEEditor = this.h.f;
        if (nLEEditor != null) {
            nLEEditor.LIZLLL();
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final void LJIILJJIL() {
        ((ArrayList) this.g).clear();
        boolean z = true;
        this.a.LIZIZ = true;
        if (Intrinsics.areEqual(this.o, ProfileManager.VERSION)) {
            this.o = "2";
        }
        if (this.j == null) {
            z = false;
        }
        this.j = null;
        for (InterfaceC1897890zNY interfaceC1897890zNY : this.i) {
            if (z) {
                interfaceC1897890zNY.LLLZZIL();
            }
            interfaceC1897890zNY.LLILII();
            interfaceC1897890zNY.LLJJI(this.g);
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final void LJII(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.o = type;
    }

    @Override // X.InterfaceC1897500zMv
    public final void LIZ(InterfaceC1897890zNY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.i).remove(listener);
    }

    public static String LJIJJ(ChapterDetail chapterDetail) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(chapterDetail.getDesc());
        sb.append(" - ");
        sb.append(chapterDetail.getTimestamp());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1897500zMv
    public final void LIZIZ(InterfaceC1897890zNY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.i).contains(listener)) {
            ((ArrayList) this.i).add(listener);
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final void LJJJLL(boolean z) {
        this.f12416m = z;
        Iterator<InterfaceC1897890zNY> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().LJJJLL(z);
        }
    }

    public VideoChapterManager(C1897580zN3 videoEditChapterContext) {
        Intrinsics.checkNotNullParameter(videoEditChapterContext, "videoEditChapterContext");
        this.a = videoEditChapterContext;
        this.b = "VideoChapterManager";
        this.d = 5000;
        this.e = 1000;
        this.f = 50;
        this.g = new ArrayList();
        this.h = new ChapterPlayerImpl();
        this.i = new ArrayList();
        this.l = new ArrayList();
        this.f12416m = true;
        this.p = "";
        this.q = "";
    }

    @Override // X.InterfaceC1897500zMv
    public final long LIZLLL(long j) {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ChapterDetail chapterDetail = (ChapterDetail) it.next();
            long timestamp = chapterDetail.getTimestamp() - this.e;
            if (j <= chapterDetail.getTimestamp() + this.e && timestamp <= j) {
                return chapterDetail.getTimestamp();
            }
        }
        return -1L;
    }

    @Override // X.InterfaceC1897500zMv
    public final void LJIJ(ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        this.a.LIZIZ = true;
        if (Intrinsics.areEqual(this.o, ProfileManager.VERSION)) {
            this.o = "2";
        }
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            ((InterfaceC1897890zNY) it.next()).v1(((ArrayList) this.g).indexOf(chapter), chapter, Intrinsics.areEqual(chapter, this.j));
        }
    }

    public final void LJIJJLI(String str) {
        Intrinsics.checkNotNullParameter(str, "abstract");
        this.q = str;
        this.a.LIZIZ = true;
        if (Intrinsics.areEqual(this.o, ProfileManager.VERSION)) {
            this.o = "2";
        }
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            ((InterfaceC1897890zNY) it.next()).LLILZIL();
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final void LJFF(int i) {
        String desc;
        if (!((ArrayList) this.g).isEmpty() && i >= 0 && i < ((ArrayList) this.g).size()) {
            ChapterDetail chapterDetail = (ChapterDetail) ((ArrayList) this.g).get(i);
            this.j = chapterDetail;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSelectorChapter detail: ");
            ChapterDetail chapterDetail2 = this.j;
            if (chapterDetail2 != null) {
                desc = chapterDetail2.getDesc();
            } else {
                desc = null;
            }
            sb.append(desc);
            StringBuilderCache.release(sb);
            Iterator<InterfaceC1897890zNY> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().LLLF(chapterDetail, i, this.g, this.l);
            }
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final boolean LJIIJ(long j) {
        if (j < 0) {
            return false;
        }
        if (((ArrayList) this.g).isEmpty()) {
            return true;
        }
        int i = 0;
        for (ChapterDetail chapterDetail : this.g) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ChapterDetail chapterDetail2 = chapterDetail;
            long timestamp = chapterDetail2.getTimestamp() - this.d;
            if (j <= chapterDetail2.getTimestamp() + this.d && timestamp <= j) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    @Override // X.InterfaceC1897500zMv
    public final void LJ(ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        int iIndexOf = ((ArrayList) this.g).indexOf(chapter);
        ((ArrayList) this.g).remove(chapter);
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.l, (Function1) new ALambdaS921S0100000_37(chapter, 455));
        this.a.LIZIZ = true;
        if (Intrinsics.areEqual(this.o, ProfileManager.VERSION)) {
            this.o = "2";
        }
        this.h.LJII(2, chapter.getTimestamp());
        for (InterfaceC1897890zNY interfaceC1897890zNY : this.i) {
            interfaceC1897890zNY.LJLJJI(this.g, chapter);
            interfaceC1897890zNY.LLZZZZ(chapter, iIndexOf, this.g);
            interfaceC1897890zNY.LLJJI(this.g);
        }
        if (Intrinsics.areEqual(chapter, this.j)) {
            this.j = null;
            Iterator<InterfaceC1897890zNY> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().LLLZZIL();
            }
        }
    }

    public final void LJIJI(IChapterEditData chapterEditData) {
        Integer chapterType;
        Intrinsics.checkNotNullParameter(chapterEditData, "chapterEditData");
        this.c = chapterEditData;
        Chapter draftChapter = chapterEditData.getDraftChapter();
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initEditModel chapter = ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("chapter(");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(draftChapter.getChapterDetails(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS921S0100000_37(this, 456), 30, null));
        sb2.append(')');
        sb.append(StringBuilderCache.release(sb2));
        C1115310f1K.LIZIZ(str, StringBuilderCache.release(sb));
        String chapterAbstract = draftChapter.getChapterAbstract();
        String str2 = "";
        if (chapterAbstract == null) {
            chapterAbstract = "";
        }
        this.q = chapterAbstract;
        this.l = CollectionsKt___CollectionsKt.toMutableList((Collection) draftChapter.getChapterBarColor());
        ((ArrayList) this.g).addAll(draftChapter.getChapterDetails());
        ArrayList arrayList = (ArrayList) this.g;
        boolean z = true;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS63S0000000_9(13));
        }
        if (chapterEditData.videoWidth() / chapterEditData.videoHeight() <= 1.0f || ((chapterType = draftChapter.getChapterType()) != null && chapterType.intValue() == 0)) {
            z = false;
        }
        this.f12416m = z;
        ChapterToolsInfo chapterToolsInfo = draftChapter.getChapterToolsInfo();
        if (chapterToolsInfo != null) {
            this.o = chapterToolsInfo.getChapterRecommendType();
            this.n = chapterToolsInfo.getChapterRecommendDetail();
            String syncToken = chapterToolsInfo.getSyncToken();
            if (syncToken != null) {
                str2 = syncToken;
            }
            this.p = str2;
        }
    }

    @Override // X.InterfaceC1897500zMv
    public final boolean LJIIL(ChapterDetail chapter, boolean z) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        if (!LJIIJ(chapter.getTimestamp())) {
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addChapter fail ,isLegalChapterTimeline =false, ");
            sb.append(chapter.getDesc());
            sb.append(" - ");
            sb.append(chapter.getTimestamp());
            C1115310f1K.LIZ(str, StringBuilderCache.release(sb));
            if (z) {
                this.a.LIZLLL.LIZIZ(R.string.__res_0x7f1111d2);
            }
            return false;
        }
        if (((ArrayList) this.g).size() >= 20) {
            if (z) {
                C1883060yzd c1883060yzd = this.a.LIZLLL;
                String string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f1111d0, 20);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c1883060yzd.getClass();
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), string);
            }
            return false;
        }
        if (z) {
            this.a.LIZLLL.LIZIZ(R.string.__res_0x7f1111d1);
        }
        this.a.LIZIZ = true;
        String str2 = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addChapter ");
        sb2.append(LJIJJ(chapter));
        C1115310f1K.LIZIZ(str2, StringBuilderCache.release(sb2));
        List<ChapterDetail> list = this.g;
        int i = 0;
        while (true) {
            arrayList = (ArrayList) list;
            if (i >= arrayList.size() || ((ChapterDetail) arrayList.get(i)).getTimestamp() >= chapter.getTimestamp()) {
                break;
            }
            i++;
        }
        arrayList.add(i, chapter);
        if (Intrinsics.areEqual(this.o, ProfileManager.VERSION)) {
            this.o = "2";
        }
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            InterfaceC1897890zNY interfaceC1897890zNY = (InterfaceC1897890zNY) it.next();
            interfaceC1897890zNY.LLLI(this.g, chapter);
            interfaceC1897890zNY.LLJJI(this.g);
        }
        this.j = chapter;
        Iterator it2 = ((ArrayList) this.g).iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                if (((ChapterDetail) it2.next()).getTimestamp() == chapter.getTimestamp()) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        Iterator it3 = ((ArrayList) this.i).iterator();
        while (it3.hasNext()) {
            ((InterfaceC1897890zNY) it3.next()).LLLF(chapter, i2, this.g, this.l);
        }
        return true;
    }
}
