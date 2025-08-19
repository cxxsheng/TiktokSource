package com.ss.android.ugc.aweme.ml.video.channel.repository.pack;

import X.C1B47;
import X.C1B7A;
import X.C942350aWM;
import X.InterfaceC19910312oU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SelectElementPacker implements ElementPacker {
    public static volatile SelectElementPacker LJFF;
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final ConcurrentLinkedDeque<Aweme> LJ;

    public static SelectElementPacker LJIIIIZZ() {
        if (LJFF == null) {
            synchronized (SelectElementPacker.class) {
                if (LJFF == null) {
                    LJFF = new SelectElementPacker();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final int getPriority() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final int LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final String LJFF() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final String getKey() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final ConcurrentLinkedDeque<Aweme> getList() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void LIZLLL() {
        C1B47.LIZ(2, null, "");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void clear() {
        this.LJ.clear();
    }

    public SelectElementPacker() {
        int i;
        if (PageLayoutSetting.LIZLLL().LIZ() == -1) {
            i = 1;
        } else {
            i = 0;
        }
        this.LIZ = i;
        this.LIZIZ = "select";
        this.LIZJ = "double_horizontal";
        this.LIZLLL = true;
        this.LJ = new ConcurrentLinkedDeque<>();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LIZJ(Aweme item) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void LJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!C942350aWM.LJ(item)) {
            C1B47.LIZ(1, null, "");
            ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                chanFeedVideoStruct.type = ProfileManager.VERSION;
            }
            AwemeService.LJIJI().LLIIIZ(item);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LJI(Aweme item) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        int width;
        int height;
        Intrinsics.checkNotNullParameter(item, "item");
        if (C942350aWM.LJ(item) || (chanFeedVideoStruct = item.chanFeedVideo) == null || chanFeedVideoStruct.bigCardUrl == null) {
            return false;
        }
        Video video = item.getVideo();
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        Video video2 = item.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        } else {
            height = 0;
        }
        if (width < height) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final C1B7A LJII(InterfaceC19910312oU interfaceC19910312oU, boolean z, Function1<? super Aweme, Boolean> function1) {
        return ElementPacker.DefaultImpls.LIZ(this, interfaceC19910312oU, z, function1);
    }
}
