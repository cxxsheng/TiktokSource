package com.ss.android.ugc.playerkit.videoview;

import X.InterfaceC20094513d6;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.videoview.CommonWidget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class CommonWidget {
    public static final /* synthetic */ CommonWidget[] $VALUES;
    public static final CommonWidget INSTANCE;
    public final IPlayInfoCallback mPlayInfoCallback = ISimPlayerService.CC.get().createPlayInfoCallback(false);
    public final InterfaceC20094513d6 mCacheChecker = new InterfaceC20094513d6() { // from class: X.13az
        @Override // X.InterfaceC20094513d6
        public final boolean LIZ(VideoUrlModel videoUrlModel) {
            CommonWidget commonWidget = CommonWidget.INSTANCE;
            return C13U1.LIZ().isCache(C20055213Sh.LJIIJJI(videoUrlModel));
        }
    };

    public InterfaceC20094513d6 cacheChecker() {
        return this.mCacheChecker;
    }

    public IPlayInfoCallback playInfoCallback() {
        return this.mPlayInfoCallback;
    }

    static {
        CommonWidget commonWidget = new CommonWidget();
        INSTANCE = commonWidget;
        $VALUES = new CommonWidget[]{commonWidget};
    }

    public static CommonWidget[] values() {
        return (CommonWidget[]) $VALUES.clone();
    }

    public static CommonWidget valueOf(String str) {
        return (CommonWidget) Enum.valueOf(CommonWidget.class, str);
    }
}
