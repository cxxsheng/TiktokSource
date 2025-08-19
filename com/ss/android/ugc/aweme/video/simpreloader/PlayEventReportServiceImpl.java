package com.ss.android.ugc.aweme.video.simpreloader;

import X.C20057513Te;
import X.C20117813gr;
import X.InterfaceC20054113Rw;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class PlayEventReportServiceImpl implements InterfaceC20054113Rw {
    public static final Map<String, List<C20117813gr>> LIZ = Collections.synchronizedMap(new LinkedHashMap<String, List<C20117813gr>>() { // from class: com.ss.android.ugc.aweme.video.simpreloader.PlayEventReportServiceImpl.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, List<C20117813gr>> entry) {
            if (size() > 20) {
                return true;
            }
            return false;
        }
    });

    @Override // X.InterfaceC20054113Rw
    public final void LIZ(String str, String str2) {
        IPlayerEventReportService.LIZ.getClass();
        if (C20057513Te.LIZ() != null) {
            C20057513Te.LIZ().LIZ(str, str2);
        }
    }

    @Override // X.InterfaceC20054113Rw
    public final void LIZIZ(String str, VideoInfo videoInfo) {
        IPlayerEventReportService.LIZ.getClass();
        if (C20057513Te.LIZ() != null) {
            C20057513Te.LIZ().LIZIZ(str, videoInfo);
        }
    }

    @Override // X.InterfaceC20054113Rw
    public final void LIZJ(String str, C20117813gr c20117813gr) {
        if (!TextUtils.isEmpty(str)) {
            Map<String, List<C20117813gr>> map = LIZ;
            List<C20117813gr> arrayList = map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(str, arrayList);
            }
            arrayList.add(c20117813gr);
        }
    }
}
