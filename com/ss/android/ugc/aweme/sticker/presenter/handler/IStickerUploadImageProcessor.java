package com.ss.android.ugc.aweme.sticker.presenter.handler;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* loaded from: classes5.dex */
public interface IStickerUploadImageProcessor {
    void LIZ(Integer num, Long l, String str, String str2, boolean z);

    void LIZIZ(int i, int i2, String str);

    void createEffectCachePath(Effect effect);

    void sendUriListToEffect(int i, int i2, List<String> list);

    void uploadImageList(int i, int i2, List<String> list, String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void mobPitayaDuetEffectUpload$default(IStickerUploadImageProcessor iStickerUploadImageProcessor, boolean z, String str, Long l, Integer num, String str2, int i, Object obj) {
            Integer num2 = num;
            Long l2 = l;
            if (obj == null) {
                String str3 = null;
                if ((i & 4) != 0) {
                    l2 = null;
                }
                if ((i & 8) != 0) {
                    num2 = null;
                }
                if ((i & 16) == 0) {
                    str3 = str2;
                }
                iStickerUploadImageProcessor.LIZ(num2, l2, str, str3, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobPitayaDuetEffectUpload");
        }
    }
}
