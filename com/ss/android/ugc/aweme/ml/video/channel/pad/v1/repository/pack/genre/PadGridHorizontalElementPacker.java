package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.genre;

import X.C1688520tvr;
import X.C1920240zxb;
import X.C1920250zxc;
import X.C1CY7;
import X.C2384141IEn;
import X.C2384191IEs;
import X.C2384201IEt;
import X.C2384211IEu;
import X.InterfaceC2384161IEp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PadGridHorizontalElementPacker implements PadElementPacker {
    public static volatile PadGridHorizontalElementPacker LJI;
    public final ArrayList<Aweme> LIZ = new ArrayList<>();
    public final String LIZIZ = "double_horizontal";
    public final boolean LIZJ = true;
    public final boolean LIZLLL = true;
    public final boolean LJ = C2384211IEu.LIZIZ.LJIIIZ();
    public final ConcurrentLinkedDeque<Aweme> LJFF = new ConcurrentLinkedDeque<>();

    public static PadGridHorizontalElementPacker LJIILL() {
        if (LJI == null) {
            synchronized (PadGridHorizontalElementPacker.class) {
                if (LJI == null) {
                    LJI = new PadGridHorizontalElementPacker();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String LJIIIIZZ(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        return "small";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int getPriority() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final ArrayList<Aweme> LJI() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LJII() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LJIIIZ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJIIJ() {
        C2384141IEn.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final String getKey() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final ConcurrentLinkedDeque<Aweme> getList() {
        return this.LJFF;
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
    public final int LIZ() {
        if (C2384211IEu.LIZIZ.LJIIIZ()) {
            return r1.LJIJJ() - 1;
        }
        return 15;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final void LJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final boolean LIZJ(Aweme item) {
        UrlModel urlModel;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null && (urlModel = chanFeedVideoStruct.smallCardUrl) != null && C1688520tvr.LIZIZ(urlModel)) {
            ChanFeedVideoStruct chanFeedVideoStruct2 = item.chanFeedVideo;
            if (chanFeedVideoStruct2 != null) {
                str = chanFeedVideoStruct2.type;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final int LJIIL(InterfaceC2384161IEp padPackState) {
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        if (padPackState instanceof C2384191IEs) {
            if (C2384211IEu.LIZIZ.LJIIIZ()) {
                return 0;
            }
            return LIZ();
        }
        if (!(padPackState instanceof C2384201IEt) && !(padPackState instanceof C1920250zxc)) {
            if (padPackState instanceof C1920240zxb) {
                return ((C1920240zxb) padPackState).LIZIZ;
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
    public final C1CY7 LJIILJJIL(InterfaceC2384161IEp interfaceC2384161IEp, String str) {
        return C2384141IEn.LIZ(this, interfaceC2384161IEp, str);
    }
}
