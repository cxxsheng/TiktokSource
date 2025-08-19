package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme;

import X.C1400580mRR;
import X.C1G2D;
import X.C1G2E;
import X.InterfaceC1400570mRQ;
import X.InterfaceC1400710mRe;
import X.InterfaceC2396941Ild;
import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MomentVideoImpByAweme implements InterfaceC1400710mRe, C1G2E<InterfaceC1400710mRe> {
    public final Aweme LIZ;
    public final InterfaceC1400710mRe LIZIZ;

    @Override // X.C1G2E
    public final InterfaceC1400710mRe getProxy() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return C1400580mRR.LIZIZ(this);
    }

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        Video video = this.LIZ.getVideo();
        if (video != null) {
            return video.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        Video video = this.LIZ.getVideo();
        if (video != null) {
            return video.getWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC1400710mRe
    public final Uri LJIJI(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (Uri) C1G2D.LIZ(this, new ALambdaS937S0100000_53(scene, 62), new ALambdaS554S0200000_29(scene, this, 24));
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return C1400580mRR.LIZ(i, i2);
    }

    public MomentVideoImpByAweme(Aweme aweme, InterfaceC2396941Ild interfaceC2396941Ild) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = interfaceC2396941Ild;
    }
}
