package com.ss.android.ugc.aweme.poi.services;

import com.ss.android.ugc.aweme.poi.service.IPoiMediaManageService;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiMediaManageService implements IPoiMediaManageService {
    public static final HashMap<String, Object> LIZ = new HashMap<>();
    public static volatile PoiMediaManageService LIZIZ;

    public static PoiMediaManageService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PoiMediaManageService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PoiMediaManageService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMediaManageService
    public final void clear() {
        LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMediaManageService
    public final Object LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return LIZ.get(path);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiMediaManageService
    public final void LIZ(InfiniClipOriginalData mediaModel, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        LIZ.put(path, mediaModel);
    }
}
