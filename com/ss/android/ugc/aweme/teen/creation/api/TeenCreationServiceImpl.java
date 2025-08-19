package com.ss.android.ugc.aweme.teen.creation.api;

import X.C1532060prV;
import X.C965580b7p;
import com.ss.android.ugc.aweme.teen.api.ITeenCreationService;

/* loaded from: classes17.dex */
public final class TeenCreationServiceImpl implements ITeenCreationService {
    public static volatile TeenCreationServiceImpl LIZ;

    public static TeenCreationServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenCreationServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenCreationServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationService
    public final String getRecognitionGridFilePath() {
        return C1532060prV.LIZJ("recorder/recognition_scan_grid.png", "teen_mode_image_asset");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationService
    public final String getRecognitionGuideFilePath() {
        return C1532060prV.LIZJ("teen_scan_guide_video.mp4", "teen_mode_audio_asset");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationService
    public final String getRecognitionResultWindowUrl() {
        String strLIZIZ = C965580b7p.LIZ().LIZIZ();
        if (strLIZIZ == null) {
            return "https://web.byteky.com/ky/web/h5/species-baike";
        }
        return strLIZIZ;
    }
}
