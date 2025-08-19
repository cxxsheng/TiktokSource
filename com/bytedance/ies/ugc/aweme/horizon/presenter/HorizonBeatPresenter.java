package com.bytedance.ies.ugc.aweme.horizon.presenter;

import com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonBeatPresenter extends BaseCommonHorizonPresenter {
    public final PhotosMusicBeatsDriver l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7702m;

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        this.l.unbind();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonBeatPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = new PhotosMusicBeatsDriver(getHorizonItemViewModel(), params);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel r6) {
        /*
            r5 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig r0 = r0.LIZIZ()
            boolean r0 = r0.LJJJJI
            r3 = 0
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.horizon.api.IPlayerContext r0 = r0.getPlayerContext()
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
            if (r2 == 0) goto La5
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r2.images
            if (r0 == 0) goto La5
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L32:
            int r0 = com.im.infra.utils.NullableExtensionsKt.atLeastZeroInt(r0)
            r4 = 1
            if (r0 <= r4) goto La3
            r1 = 1
        L3a:
            if (r2 == 0) goto La7
            boolean r0 = r2.isImageBeat
            if (r0 != r4) goto La7
            boolean r0 = r2.isAd()
            if (r0 != 0) goto L48
            if (r1 == 0) goto La7
        L48:
            r5.f7702m = r4
            if (r4 == 0) goto L92
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.horizon.api.IPlayerContext r0 = r0.getPlayerContext()
            if (r0 == 0) goto La9
            androidx.lifecycle.LifecycleOwner r2 = r0.getLifeCycleOwner()
            if (r2 == 0) goto La9
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.horizon.api.IPlayerContext r0 = r0.getPlayerContext()
            if (r0 == 0) goto L71
            androidx.lifecycle.LiveData r1 = r0.getProgressLiveData()
            if (r1 == 0) goto L71
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r0 = r5.l
            r1.observe(r2, r0)
        L71:
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r1 = r5.l
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.getParams()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r1.bind(r0)
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r2 = r5.l
            r0 = 0
            r2.i = r0
            r2.j = r3
            r0 = 0
            r2.k = r0
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.photos.log.PhotosALog.LIZ
            java.lang.String r1 = r2.h
            java.lang.String r0 = " on Start, reset"
            com.bytedance.ies.ugc.aweme.photos.log.PhotosALog.LIZ(r1, r0)
        L92:
            com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel r2 = r5.getCommonHorizonItemViewModel()
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 62
            r1.<init>(r5, r0)
            r2.getClass()
            r2.j = r1
            return
        La3:
            r1 = 0
            goto L3a
        La5:
            r0 = 0
            goto L32
        La7:
            r4 = 0
            goto L48
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.presenter.HorizonBeatPresenter.onBind(com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel):void");
    }
}
