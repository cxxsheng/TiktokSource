package com.ss.android.ugc.aweme.ml.video.channel.repository.pack;

import X.C1688520tvr;
import X.C1B7A;
import X.C942350aWM;
import X.InterfaceC19910312oU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DHorizontalElementPacker implements ElementPacker {
    public static volatile DHorizontalElementPacker LJ;
    public final int LIZ = 1;
    public final int LIZIZ = PageLayoutSetting.LIZLLL().LJ();
    public final String LIZJ = "double_horizontal";
    public final ConcurrentLinkedDeque<Aweme> LIZLLL = new ConcurrentLinkedDeque<>();

    public static DHorizontalElementPacker LJIIIIZZ() {
        if (LJ == null) {
            synchronized (DHorizontalElementPacker.class) {
                if (LJ == null) {
                    LJ = new DHorizontalElementPacker();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final int LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final String getKey() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final ConcurrentLinkedDeque<Aweme> getList() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final int getPriority() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final void clear() {
        this.LIZLLL.clear();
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
        String str;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null && (urlModel = chanFeedVideoStruct.smallCardUrl) != null && C1688520tvr.LIZIZ(urlModel)) {
            return true;
        }
        if (C942350aWM.LJ(item)) {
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

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker
    public final C1B7A LJII(InterfaceC19910312oU interfaceC19910312oU, boolean z, Function1<? super Aweme, Boolean> function1) {
        return ElementPacker.DefaultImpls.LIZ(this, interfaceC19910312oU, z, function1);
    }
}
