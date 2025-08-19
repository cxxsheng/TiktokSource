package com.ss.android.ugc.aweme.album.api.impl;

import X.C0QLQ;
import X.C1879630yu6;
import X.C1900810zSG;
import X.C1G59;
import X.C418110GKw;
import X.C421990GZu;
import X.C678300QcL;
import X.C702560RaN;
import X.C702680RaZ;
import X.C756160Ted;
import X.C756890Tfo;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.api.impl.TarotChosenResultImpl;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TarotChosenResultImpl implements C0QLQ {
    public int a;
    public ArrayList<VideoSegment> b;
    public boolean c;
    public ShortVideoContext d;
    public EditGameModel e;
    public EditImportModel f;
    public boolean g;
    public Tarot h;
    public TarotV2 i;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        Tarot tarot;
        TarotV2 tarotV2;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixChosenResultImpl ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append("onChosenResult");
        C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
        SystemClock.uptimeMillis();
        data.getSerializableExtra("live_publish_model");
        data.getBooleanExtra("extra_enter_from_live", false);
        Intrinsics.areEqual("click_fast_album", C702680RaZ.LIZIZ(data).getEnterMethodAlbum());
        C702680RaZ.LIZLLL(data);
        Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
        Intrinsics.checkNotNull(parcelableExtra);
        ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableExtra;
        shortVideoContext.E6 = (RecordPerfData) data.getParcelableExtra("extra_record_perf_data");
        this.d = shortVideoContext;
        this.f = C702560RaN.LJIIJ(data);
        this.e = C702560RaN.LJIIIZ(data);
        final ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        arrayList.addAll(parcelableArrayListExtra);
        Iterator it = arrayList.iterator();
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                break;
            }
            MediaModel mediaModel = (MediaModel) it.next();
            Tarot tarot2 = this.h;
            if (tarot2 != null) {
                Uri uri = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                if (mediaModel.isVideoType()) {
                    i = 2;
                } else {
                    i = 1;
                }
                tarot2.LIZ(i, uri);
            }
            TarotV2 tarotV22 = this.i;
            if (tarotV22 != null) {
                Uri uri2 = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                if (mediaModel.isVideoType()) {
                    i2 = 2;
                }
                tarotV22.LIZ(i2, uri2);
            }
        }
        String stringExtra = data.getStringExtra("image_template_model");
        if ((this.i != null || (((tarot = this.h) != null && tarot.LJ()) || this.h != null || ((tarotV2 = this.i) != null && tarotV2.LJ()))) && (stringExtra == null || stringExtra.length() == 0)) {
            DefaultSchedules.LIZ().execute(new Runnable() { // from class: X.0QMT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C1879630yu6> arrayList2;
                    try {
                        TarotChosenResultImpl tarotChosenResultImpl = this.a;
                        Tarot tarot3 = tarotChosenResultImpl.h;
                        if (tarot3 != null) {
                            arrayList2 = tarot3.LJII();
                        } else {
                            TarotV2 tarotV23 = tarotChosenResultImpl.i;
                            if (tarotV23 != null) {
                                arrayList2 = tarotV23.LJIIIZ();
                            } else {
                                arrayList2 = new ArrayList<>();
                            }
                        }
                        TarotChosenResultImpl tarotChosenResultImpl2 = this.a;
                        tarotChosenResultImpl2.getClass();
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(tarotChosenResultImpl2, 167));
                        if (arrayList2.size() >= arrayList.size()) {
                            this.a.LJ(arrayList, arrayList2);
                            return;
                        }
                        TarotChosenResultImpl tarotChosenResultImpl3 = this.a;
                        tarotChosenResultImpl3.getClass();
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(tarotChosenResultImpl3, 168));
                        this.a.getClass();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.api.im.TarotChosenResultImpl$onChosenResult$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        TarotChosenResultImpl tarotChosenResultImpl4 = this.a;
                        tarotChosenResultImpl4.getClass();
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(tarotChosenResultImpl4, 168));
                        this.a.getClass();
                    }
                }
            });
            return;
        }
        throw null;
    }

    public final void LJ(List<? extends MediaModel> list, List<? extends C1879630yu6> list2) {
        C1879630yu6 next;
        boolean z;
        C1879630yu6 next2;
        int i;
        C756160Ted c756160Ted;
        C756160Ted c756160Ted2;
        C1879630yu6 next3;
        Iterator<? extends C1879630yu6> it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZIZ.LJIIJJI) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        Iterator<? extends C1879630yu6> it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2.LIZIZ.LJIILL != 0) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C1879630yu6 c1879630yu6 = next2;
        if (c1879630yu6 != null) {
            this.c = true;
            this.a = c1879630yu6.LIZIZ.LJIILL;
        }
        HashMap map = new HashMap();
        for (MediaModel mediaModel : list) {
            Iterator<? extends C1879630yu6> it3 = list2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (Intrinsics.areEqual(mediaModel.getFileLocalUriPath(), C421990GZu.LIZ(next3.LIZ.LIZ))) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            map.put(mediaModel, next3);
        }
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            C1879630yu6 c1879630yu62 = (C1879630yu6) entry.getValue();
            if (c1879630yu62 != null && (c756160Ted2 = c1879630yu62.LIZIZ) != null) {
                i = c756160Ted2.LJFF;
            } else {
                i = 0;
            }
            C1879630yu6 c1879630yu63 = (C1879630yu6) entry.getValue();
            if (c1879630yu63 != null && (c756160Ted = c1879630yu63.LIZIZ) != null && !c756160Ted.LJIIL && i < 0) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 169));
                C678300QcL.LIZ(1);
                return;
            }
            i2 += i;
        }
        if (i2 > 0) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 170));
            C678300QcL.LIZ(2);
        } else {
            new ALambdaS239S0300000_16(this, (TarotChosenResultImpl) list, (List<? extends MediaModel>) map, (HashMap<MediaModel, C1879630yu6>) 10);
            String str = C1900810zSG.LIZ;
            System.currentTimeMillis();
            C756890Tfo.LIZ();
            throw null;
        }
    }
}
