package com.ss.android.ugc.aweme.ml.video.channel.repository.pack;

import X.C1688520tvr;
import X.C1B47;
import X.C1B7A;
import X.InterfaceC19910312oU;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DVerticalElementPacker implements ElementPacker {
    public static volatile DVerticalElementPacker LJFF;
    public final int LIZ = 2;
    public final int LIZIZ = PageLayoutSetting.LIZLLL().LJFF();
    public final String LIZJ = "double_vertical";
    public final String LIZLLL = "double_horizontal";
    public final ConcurrentLinkedDeque<Aweme> LJ = new ConcurrentLinkedDeque<>();

    public static DVerticalElementPacker LJIIIIZZ() {
        if (LJFF == null) {
            synchronized (DVerticalElementPacker.class) {
                if (LJFF == null) {
                    LJFF = new DVerticalElementPacker();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final int LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final String LJFF() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final String getKey() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final ConcurrentLinkedDeque<Aweme> getList() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final int getPriority() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void LIZLLL() {
        C1B47.LIZ(3, null, "");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void clear() {
        this.LJ.clear();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void LJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LJI(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LIZJ(Aweme item) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct == null || (urlModel = chanFeedVideoStruct.smallCardUrl) == null || C1688520tvr.LIZIZ(urlModel)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final C1B7A LJII(InterfaceC19910312oU interfaceC19910312oU, boolean z, Function1<? super Aweme, Boolean> function1) {
        return ElementPacker.DefaultImpls.LIZ(this, interfaceC19910312oU, z, function1);
    }
}
