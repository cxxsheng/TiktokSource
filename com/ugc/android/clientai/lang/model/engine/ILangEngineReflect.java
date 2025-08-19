package com.ugc.android.clientai.lang.model.engine;

import X.C13JG;
import X.C13JM;
import kotlin.Pair;

/* loaded from: classes36.dex */
public interface ILangEngineReflect {
    void chat(String str, String str2, LangEngineCallback langEngineCallback);

    String genText(C13JM c13jm, LangEnginePerfCallback langEnginePerfCallback);

    String getName();

    boolean init(C13JG c13jg);

    Pair<Boolean, String> loadModel(C13JG c13jg);

    boolean resetChat();

    boolean stopGen();

    boolean unloadModel();
}
