package com.tt.miniapp.audio.module;

import com.tt.miniapp.audio.background.BgAudioModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BackgroundAudioStateModule extends NormalAudioStateModule {
    public BackgroundAudioStateModule(int i, BgAudioModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.audioId = i;
        setSrc(model.src);
        setXToutiaoToken(model.xToutiaoToken);
        setXToutiaoVideoModel(model.xToutiaoVideoModel);
        setStartTime(model.startTime);
        this.autoplay = true;
        setLoop(model.loop);
        this.obeyMuteSwitch = model.obeyMuteSwitch;
        this.volume = model.volume;
        setBgAudio(true);
        this.miniAppId = model.miniAppId;
        this.playbackRate = model.playbackRate;
        setReferrerPolicy(model.referrerPolicy);
        setVersionType(model.versionType);
        setVersion(model.version);
        String str = model.appConfigReferrerPolicy;
        Intrinsics.checkNotNullExpressionValue(str, "model.appConfigReferrerPolicy");
        setAppConfigReferrerPolicy(str);
        this.shareMode = model.shareMode;
    }
}
