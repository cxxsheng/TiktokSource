package com.ss.android.ugc.aweme.mix.api;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CompilationFlowParam implements Serializable {
    public List<? extends Aweme> initialData;
    public MixStruct mixInfo;
    public String preMixId;
    public String mixId = "";
    public long enterEpisode = 1;

    public final long getEnterEpisode() {
        return this.enterEpisode;
    }

    public final List<Aweme> getInitialData() {
        return this.initialData;
    }

    public final String getMixId() {
        return this.mixId;
    }

    public final MixStruct getMixInfo() {
        return this.mixInfo;
    }

    public final String getPreMixId() {
        return this.preMixId;
    }

    public final void setEnterEpisode(long j) {
        this.enterEpisode = j;
    }

    public final void setInitialData(List<? extends Aweme> list) {
        this.initialData = list;
    }

    public final void setMixInfo(MixStruct mixStruct) {
        this.mixInfo = mixStruct;
    }

    public final void setPreMixId(String str) {
        this.preMixId = str;
    }

    public final void setMixId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mixId = str;
    }
}
