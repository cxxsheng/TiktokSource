package com.bytedance.android.xr.fusion.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrFusionTextureViewController$onParticipantAudioVolumeChanged$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ long $uid;
    public final /* synthetic */ int $volume;
    public final /* synthetic */ XrFusionTextureViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrFusionTextureViewController$onParticipantAudioVolumeChanged$1(XrFusionTextureViewController xrFusionTextureViewController, long j, int i) {
        super(0);
        this.this$0 = xrFusionTextureViewController;
        this.$uid = j;
        this.$volume = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        XrFusionTexturePresenter xrFusionTexturePresenter = this.this$0.LIZJ;
        if (xrFusionTexturePresenter != null) {
            xrFusionTexturePresenter.LJIIZILJ(this.$volume, this.$uid);
        }
        return Unit.INSTANCE;
    }
}
