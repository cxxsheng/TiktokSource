package com.ss.android.ugc.gamora.recorder.sticker.page;

import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LoadingStickerModel extends Effect {
    public LiveDataWrapper.STATUS status;
    public Integer textRes;

    public final LiveDataWrapper.STATUS getStatus() {
        return this.status;
    }

    public final Integer getTextRes() {
        return this.textRes;
    }

    public LoadingStickerModel() {
        super("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        this.status = LiveDataWrapper.STATUS.INIT;
    }

    public final void setTextRes(Integer num) {
        this.textRes = num;
    }

    public final void setStatus(LiveDataWrapper.STATUS status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.status = status;
    }
}
