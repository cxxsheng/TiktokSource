package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.cast.entity.play.PlayInfo;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes44.dex */
public interface IGetPlayInfoCallback {
    void error(int i, String str);

    @Deprecated(message = "请使用带有msg参数的方法回调，msg通常包含url来源等信息", replaceWith = @ReplaceWith(expression = "setPlayInfo(playInfo, msg)", imports = {}))
    void setPlayInfo(PlayInfo playInfo);

    void setPlayInfo(PlayInfo playInfo, String str);

    public static final class DefaultImpls {
        @Deprecated(message = "请使用带有msg参数的方法回调，msg通常包含url来源等信息", replaceWith = @ReplaceWith(expression = "setPlayInfo(playInfo, msg)", imports = {}))
        public static void setPlayInfo(IGetPlayInfoCallback iGetPlayInfoCallback, PlayInfo playInfo) {
            iGetPlayInfoCallback.setPlayInfo(playInfo, null);
        }
    }
}
