package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme;

import X.C1400580mRR;
import X.C1G2D;
import X.C1G2E;
import X.InterfaceC1400570mRQ;
import X.InterfaceC1400700mRd;
import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class MomentImageImpByAweme implements InterfaceC1400700mRd, C1G2E<InterfaceC1400700mRd> {
    public final Aweme LIZ;
    public final InterfaceC1400700mRd LIZIZ;

    @Override // X.C1G2E
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1400700mRd getProxy() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return (InterfaceC1400570mRQ) C1G2D.LIZ(this, AFLambdaS413S0000000_53.get$arr$(252), new ALambdaS884S0100000_53(this, 40));
    }

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        ImageUrlStruct imageUrlStruct;
        List<ImageUrlStruct> list = this.LIZ.images;
        if (list != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            return imageUrlStruct.height;
        }
        return 0;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        ImageUrlStruct imageUrlStruct;
        List<ImageUrlStruct> list = this.LIZ.images;
        if (list != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            return imageUrlStruct.width;
        }
        return 0;
    }

    @Override // X.InterfaceC1400700mRd
    public Uri LJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (Uri) C1G2D.LIZ(this, new ALambdaS937S0100000_53(scene, 60), new ALambdaS554S0200000_29(scene, this, 22));
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return C1400580mRR.LIZ(i, i2);
    }

    public MomentImageImpByAweme(Aweme aweme, InterfaceC1400700mRd interfaceC1400700mRd) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = interfaceC1400700mRd;
    }
}
