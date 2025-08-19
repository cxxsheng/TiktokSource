package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes2.dex */
public class EditorCompileFlowResult implements IFlowResult {
    public final Serializable actionParams;
    public final String musicId;
    public final Pair<List<String>, List<String>> result;

    public final Serializable getActionParams() {
        return this.actionParams;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final Pair<List<String>, List<String>> getResult() {
        return this.result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditorCompileFlowResult(Pair<? extends List<String>, ? extends List<String>> pair, String str, Serializable serializable) {
        this.result = pair;
        this.musicId = str;
        this.actionParams = serializable;
    }
}
