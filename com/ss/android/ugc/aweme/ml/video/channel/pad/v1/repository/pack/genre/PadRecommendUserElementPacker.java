package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.genre;

import X.C1CY7;
import X.C2384141IEn;
import X.C2384191IEs;
import X.InterfaceC2384161IEp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PadRecommendUserElementPacker implements PadElementPacker {
    public static volatile PadRecommendUserElementPacker LJIIIZ;
    public final int LIZ = 2;
    public final int LIZIZ = 1;
    public final String LIZJ = "follow";
    public final String LIZLLL = "double_horizontal";
    public final boolean LJ = true;
    public final ConcurrentLinkedDeque<Aweme> LJFF = new ConcurrentLinkedDeque<>();
    public final ArrayList<Aweme> LJI = new ArrayList<>();
    public final String LJII = "pad_ml_recommend_user_data";
    public final boolean LJIIIIZZ = true;

    public static PadRecommendUserElementPacker LJIILL() {
        if (LJIIIZ == null) {
            synchronized (PadRecommendUserElementPacker.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new PadRecommendUserElementPacker();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LIZJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String LJIIIIZZ(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        return "author_card";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LIZIZ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String LJFF() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final ArrayList<Aweme> LJI() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LJIIIZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJ() {
        C2384141IEn.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String getKey() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final ConcurrentLinkedDeque<Aweme> getList() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int getPriority() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIILIIL() {
        LJI().clear();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void clear() {
        this.LJFF.clear();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJJI() {
        ConcurrentLinkedDeque<Aweme> concurrentLinkedDeque = this.LJFF;
        Aweme aweme = new Aweme();
        aweme.setAid(this.LJII);
        ChanFeedVideoStruct.Builder builder = new ChanFeedVideoStruct.Builder();
        builder.type("pad_ml_special");
        aweme.chanFeedVideo = builder.build();
        concurrentLinkedDeque.add(aweme);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int LJIIL(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        if (padPackState instanceof C2384191IEs) {
            return this.LIZIZ;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final C1CY7 LJIILJJIL(InterfaceC2384161IEp interfaceC2384161IEp, String str) {
        return C2384141IEn.LIZ(this, interfaceC2384161IEp, str);
    }
}
