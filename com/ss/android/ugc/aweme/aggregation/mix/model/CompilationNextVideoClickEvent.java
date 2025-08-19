package com.ss.android.ugc.aweme.aggregation.mix.model;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;

/* loaded from: classes28.dex */
public final class CompilationNextVideoClickEvent extends CommonMetricsEvent<CompilationNextVideoClickEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;

    public CompilationNextVideoClickEvent() {
        super("compilation_next_video_click");
        this.LJJJJZ = "";
        this.LJJJJZI = "";
        this.LJJJLIIL = "";
        this.LJJJLL = "";
        this.LJJJLZIJ = "";
        this.LJJJZ = "";
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("enter_from", this.LJJJJZ);
        LIZLLL("click_type", this.LJJJJZI);
        LIZLLL("author_id", this.LJJJLIIL);
        LIZLLL("group_id", this.LJJJLL);
        LIZLLL("compilation_id", this.LJJJLZIJ);
        LIZLLL("compilation_play_method", this.LJJLIIIIJ);
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LIZLLL("feed_author_id", this.LJJJZ);
        }
        if (!TextUtils.isEmpty(this.LJJL)) {
            LIZLLL("feed_group_id", this.LJJL);
        }
        if (!TextUtils.isEmpty(this.LJJLI)) {
            LIZLLL("compilation_play_scene", this.LJJLI);
        }
    }
}
