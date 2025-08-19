package com.ss.android.ugc.aweme.task;

import X.C0SD8;
import X.C0SDK;
import X.C0SDM;
import X.C0SDQ;
import X.C0SZY;
import X.C502030Jfi;
import Y.AComparatorS800S0100000_17;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SyntheticImageTask extends C0SD8 {
    public CallbackRunnable _d_p;
    public final String e;
    public final C502030Jfi f;
    public final ImageEditBean g;
    public final int h;
    public final Handler i;
    public final Object j;
    public final List<Pair<C0SDQ, Integer>> k;
    public final List<Semaphore> l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12888m;
    public final boolean n;
    public final boolean o;

    @Override // X.AbstractRunnableC721740SCr
    public final void LIZIZ() {
        try {
            LJIIIIZZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.syn14", "oru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIIIZZ() {
        String syntheticPath;
        if (this.d) {
            return;
        }
        if (this.n) {
            ImageSyntheticData syntheticData = this.g.getSyntheticData();
            if (syntheticData != null) {
                syntheticPath = syntheticData.getSyntheticPath();
            } else {
                syntheticPath = null;
            }
            if (FileUtils.LIZ(syntheticPath)) {
                if (this.g.getSyntheticData() != null) {
                    ImageSyntheticData syntheticData2 = this.g.getSyntheticData();
                    Intrinsics.checkNotNull(syntheticData2);
                    if (syntheticData2.getSyntheticScene() != 0) {
                        ImageSyntheticData syntheticData3 = this.g.getSyntheticData();
                        Intrinsics.checkNotNull(syntheticData3);
                        syntheticData3.setSyntheticScene(1);
                    }
                }
                ImageSyntheticData syntheticData4 = this.g.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData4);
                String syntheticPath2 = syntheticData4.getSyntheticPath();
                Intrinsics.checkNotNull(syntheticPath2);
                ImageSyntheticData syntheticData5 = this.g.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData5);
                float uiWidth = syntheticData5.getUiWidth();
                ImageSyntheticData syntheticData6 = this.g.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData6);
                float uiHeight = syntheticData6.getUiHeight();
                ImageSyntheticData syntheticData7 = this.g.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData7);
                float imageWidth = syntheticData7.getImageWidth();
                ImageSyntheticData syntheticData8 = this.g.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData8);
                LJII(syntheticPath2, new C0SDM(uiWidth, uiHeight, imageWidth, syntheticData8.getImageHeight()));
                return;
            }
        }
        this.g.setSyntheticData(null);
        LJ(this.b, this.g, this.o, new ALambdaS954S0100000_17(this, 63));
    }

    public final void LJIIIZ(final Function0<Unit> function0) {
        Handler handler = this.i;
        if (handler == null) {
            if (!this.d) {
                function0.invoke();
                return;
            }
            return;
        }
        handler.post(new Runnable() { // from class: X.0SDO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.d) {
                    function0.invoke();
                }
            }
        });
    }

    public final void LJII(String str, C0SDM c0sdm) {
        int i;
        if (this.h == 0) {
            LJIIIZ(new ALambdaS146S1200000_17(this, str, c0sdm, 1));
        }
        if (this.n && this.g.getSyntheticData() == null) {
            ImageEditBean imageEditBean = this.g;
            float f = c0sdm.LIZ;
            float f2 = c0sdm.LIZIZ;
            float f3 = c0sdm.LIZJ;
            float f4 = c0sdm.LIZLLL;
            if (C0SDK.LIZIZ(imageEditBean)) {
                i = 2;
            } else {
                i = 0;
            }
            imageEditBean.setSyntheticData(new ImageSyntheticData(str, f, f2, f3, f4, i));
        }
        this.l.get(this.h).acquire();
        this.k.add(new Pair<>(new C0SDQ(c0sdm.LIZ, c0sdm.LIZIZ, c0sdm.LIZJ, c0sdm.LIZLLL, str, this.g.getEditPath()), Integer.valueOf(this.h)));
        LJIIIZ(new ALambdaS146S1200000_17(this, str, c0sdm, 2));
        if (this.k.size() == this.f12888m) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(this.k, new AComparatorS800S0100000_17((SyntheticImageTask$doCallBack$3) new Function2<Pair<? extends C0SDQ, ? extends Integer>, Pair<? extends C0SDQ, ? extends Integer>, Integer>() { // from class: com.ss.android.ugc.aweme.task.SyntheticImageTask$doCallBack$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Pair<? extends C0SDQ, ? extends Integer> pair, Pair<? extends C0SDQ, ? extends Integer> pair2) {
                    return Integer.valueOf(pair.getSecond().intValue() - pair2.getSecond().intValue());
                }
            }, 0));
            LJIIIZ(new ALambdaS843S0100000_12(this, 330));
            List<Pair<C0SDQ, Integer>> list = this.k;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Pair) it.next()).getFirst());
            }
            LJIIIZ(new ALambdaS537S0200000_12(this, (SyntheticImageTask) arrayList, (List<C0SDQ>) 83));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("all success, ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.k, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            StringBuilderCache.release(sb);
        }
        this.l.get(this.h + 1).release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyntheticImageTask(String creationId, C0SZY dispatcher, C502030Jfi callbackUnion, VideoPublishEditModel model, ImageEditBean imageEditBean, int i, TransmitHandler transmitHandler, Object lock, List syntheticImageList, List semaList, int i2, boolean z, boolean z2) {
        super(model, dispatcher, 4);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(callbackUnion, "callbackUnion");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(syntheticImageList, "syntheticImageList");
        Intrinsics.checkNotNullParameter(semaList, "semaList");
        this.e = creationId;
        this.f = callbackUnion;
        this.g = imageEditBean;
        this.h = i;
        this.i = transmitHandler;
        this.j = lock;
        this.k = syntheticImageList;
        this.l = semaList;
        this.f12888m = i2;
        this.n = z;
        this.o = z2;
    }
}
