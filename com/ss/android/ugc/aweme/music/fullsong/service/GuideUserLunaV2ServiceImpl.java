package com.ss.android.ugc.aweme.music.fullsong.service;

import X.C02GB;
import X.C2194691AoC;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IGuideUserLunaV2Service;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuideUserLunaV2ServiceImpl implements IGuideUserLunaV2Service {
    public static volatile GuideUserLunaV2ServiceImpl LIZ;

    public static GuideUserLunaV2ServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (GuideUserLunaV2ServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GuideUserLunaV2ServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IGuideUserLunaV2Service
    public final void LIZIZ(String type, String errorType, String str, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        DspBaseHelper.LJIIJ().LJ();
        C02GB c02gb = C02GB.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("export_type", type);
        eventMapBuilderNewBuilder.appendParam("error_code", errorType);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("params", str);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        c02gb.onEvent("luna_ug_actions", eventMapBuilderNewBuilder.builder());
    }

    @Override // com.ss.android.ugc.aweme.music.service.IGuideUserLunaV2Service
    public final void LIZ(String page, String enterFrom, String enterMethod, String groupId, String authorId, Music music, String metaSongId, String mvId, String mediaType, String groupType, Integer num, Long l, String str, GuideUseLunaDialogScene dialogScene, int i, String str2, HashMap<String, String> map) {
        String mid;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(dialogScene, "dialogScene");
        if (!GuideUseLunaUtils.LJJIFFI()) {
            if (music == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            C2194691AoC.LJ(page, enterFrom, enterMethod, mid, groupId, metaSongId, mvId, mediaType, authorId, C2194691AoC.LIZ(music), groupType, num, l, str, "2", dialogScene, i, str2, map, null);
        }
    }
}
