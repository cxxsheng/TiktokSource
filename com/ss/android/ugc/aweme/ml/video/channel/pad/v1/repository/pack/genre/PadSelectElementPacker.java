package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.genre;

import X.C1920240zxb;
import X.C1920250zxc;
import X.C1B47;
import X.C1CY7;
import X.C2384141IEn;
import X.C2384191IEs;
import X.C2384201IEt;
import X.C942350aWM;
import X.InterfaceC2384161IEp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PadSelectElementPacker implements PadElementPacker {
    public static volatile PadSelectElementPacker LJIIIZ;
    public final int LIZ = 1;
    public final int LIZIZ = 1;
    public final ArrayList<Aweme> LIZJ = new ArrayList<>();
    public final String LIZLLL = "select";
    public final String LJ = "double_horizontal";
    public final boolean LJFF = true;
    public final boolean LJI = true;
    public final boolean LJII = true;
    public final ConcurrentLinkedDeque<Aweme> LJIIIIZZ = new ConcurrentLinkedDeque<>();

    public static PadSelectElementPacker LJIILL() {
        if (LJIIIZ == null) {
            synchronized (PadSelectElementPacker.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new PadSelectElementPacker();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LIZIZ() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String LJFF() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final ArrayList<Aweme> LJI() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LJII() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LJIIIZ() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJ() {
        C2384141IEn.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String getKey() {
        return this.LIZLLL;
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
    public final void LIZLLL() {
        C1B47.LIZ(2, null, "");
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
    public final String LJIIIIZZ(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        if (padPackState instanceof C2384191IEs) {
            return "large";
        }
        return "pad_medium";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LIZJ(Aweme item) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !C942350aWM.LJ(item)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C1B47.LIZ(1, null, "");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            chanFeedVideoStruct.type = ProfileManager.VERSION;
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int LJIIL(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        if (padPackState instanceof C2384191IEs) {
            return this.LIZIZ;
        }
        if (!(padPackState instanceof C2384201IEt) && !(padPackState instanceof C1920250zxc)) {
            if (padPackState instanceof C1920240zxb) {
                return ((C1920240zxb) padPackState).LIZIZ;
            }
            throw new NoWhenBranchMatchedException();
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final C1CY7 LJIILJJIL(InterfaceC2384161IEp interfaceC2384161IEp, String str) {
        return C2384141IEn.LIZ(this, interfaceC2384161IEp, str);
    }
}
