package com.ss.android.ugc.aweme.port.in;

import com.ss.android.ugc.aweme.music.model.Music;

/* loaded from: classes22.dex */
public final class CommerceMediaServiceDefault implements ICommerceMediaService {
    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public final boolean isCommerceChallenge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public final boolean isCommerceUser() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public final boolean isFromTCMUploadShootWay() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public final boolean isNotCommerceMusic(Music music) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public final boolean shouldFilterMusic(Music music) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICommerceMediaService
    public final boolean shouldUseCommerceMusic() {
        return false;
    }
}
