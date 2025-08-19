package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.genre;

import X.C1CY7;
import X.C2384141IEn;
import X.C2384191IEs;
import X.C2384211IEu;
import X.InterfaceC2384161IEp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PadHistoryElementPacker implements PadElementPacker {
    public static volatile PadHistoryElementPacker LJIIIZ;
    public final int LIZ = 3;
    public final int LIZIZ = 1;
    public final String LIZJ = "history";
    public final String LIZLLL = "double_horizontal";
    public final boolean LJ = true;
    public final boolean LJFF = true;
    public final ArrayList<Aweme> LJI = new ArrayList<>();
    public final String LJII = "pad_ml_watch_history_data";
    public final ConcurrentLinkedDeque<Aweme> LJIIIIZZ = new ConcurrentLinkedDeque<>();

    public static PadHistoryElementPacker LJIILL() {
        if (LJIIIZ == null) {
            synchronized (PadHistoryElementPacker.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new PadHistoryElementPacker();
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
        return "history_watch";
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
        return this.LJFF;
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
        return this.LJIIIIZZ;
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
        this.LJIIIIZZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJJI() {
        if (C2384211IEu.LIZIZ.LJ()) {
            ConcurrentLinkedDeque<Aweme> concurrentLinkedDeque = this.LJIIIIZZ;
            Aweme aweme = new Aweme();
            aweme.setAid(this.LJII);
            ChanFeedVideoStruct.Builder builder = new ChanFeedVideoStruct.Builder();
            builder.type("pad_ml_special");
            aweme.chanFeedVideo = builder.build();
            concurrentLinkedDeque.add(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int LJIIL(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        if ((padPackState instanceof C2384191IEs) && C2384211IEu.LIZIZ.LJ()) {
            return this.LIZIZ;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final C1CY7 LJIILJJIL(InterfaceC2384161IEp interfaceC2384161IEp, String str) {
        return C2384141IEn.LIZ(this, interfaceC2384161IEp, str);
    }
}
