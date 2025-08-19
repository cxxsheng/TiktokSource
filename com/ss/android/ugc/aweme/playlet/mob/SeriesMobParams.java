package com.ss.android.ugc.aweme.playlet.mob;

import X.AbstractC1697240u9v;
import X.InterfaceC1697150u9m;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesMobParams extends AbstractC1697240u9v {
    public final Boolean LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public /* synthetic */ SeriesMobParams(String str) {
        this(str, Boolean.FALSE);
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJI(String str) {
        boolean z;
        String params = getParams(this.LJIIL);
        if (str == null) {
            str = "";
        }
        SeriesMobParams seriesMobParams = new SeriesMobParams(str, Boolean.FALSE);
        LJJIFFI(seriesMobParams);
        if (params != null && params.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if ((!z) && params != null) {
            seriesMobParams.LJIJI(this.LJIIL, params);
            seriesMobParams.LJIJI("feed_group_id", params);
        }
        seriesMobParams.LJIJI("play_video_method", "top1");
        String params2 = getParams("is_barge_in_playlet");
        if (params2 != null && params2.length() != 0 && params2 != null) {
            seriesMobParams.LJIJI("is_barge_in_playlet", params2);
        }
        LJJII(seriesMobParams, "first_page_openway", false);
        LJJII(seriesMobParams, "first_page_openway_ofday", false);
        LJJII(seriesMobParams, "install_name", false);
        if (!Intrinsics.areEqual(this.LJIIJJI, Boolean.TRUE) && !TextUtils.equals(key(), "general_search")) {
            ConcurrentHashMap<String, String> concurrentHashMap = this.LIZJ;
            if (concurrentHashMap != null) {
                for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                    seriesMobParams.LJIIJJI(entry.getKey(), entry.getValue());
                }
            }
        } else {
            ConcurrentHashMap<String, String> concurrentHashMap2 = this.LIZJ;
            if (concurrentHashMap2 != null) {
                for (Map.Entry<String, String> entry2 : concurrentHashMap2.entrySet()) {
                    seriesMobParams.LJIJI(entry2.getKey(), entry2.getValue());
                }
            }
        }
        String extraParams = getExtraParams(this.LJIILJJIL);
        if (extraParams != null) {
            seriesMobParams.LJJ(this.LJIILJJIL, extraParams);
        }
        String extraParams2 = getExtraParams(this.LJIILIIL);
        if (extraParams2 != null) {
            seriesMobParams.LJJ(this.LJIILIIL, extraParams2);
        }
        return seriesMobParams;
    }

    public SeriesMobParams(String str, Boolean bool) {
        super(str);
        this.LJIIJJI = bool;
        this.LJIIL = "from_group_id";
        this.LJIILIIL = "__temp_long_video_from_group_id";
        this.LJIILJJIL = "__temp_from_playlet_id";
    }
}
