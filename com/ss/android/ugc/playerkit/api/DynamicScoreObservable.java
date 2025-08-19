package com.ss.android.ugc.playerkit.api;

import X.InterfaceC791210Uu4;

/* loaded from: classes36.dex */
public interface DynamicScoreObservable {
    public static final DynamicScoreObservable DEF = new DynamicScoreObservable() { // from class: com.ss.android.ugc.playerkit.api.DynamicScoreObservable.1
        @Override // com.ss.android.ugc.playerkit.api.DynamicScoreObservable
        public final /* synthetic */ void register(InterfaceC791210Uu4 interfaceC791210Uu4) {
            CC.$default$register(this, interfaceC791210Uu4);
        }

        @Override // com.ss.android.ugc.playerkit.api.DynamicScoreObservable
        public final /* synthetic */ void unregister(InterfaceC791210Uu4 interfaceC791210Uu4) {
            CC.$default$unregister(this, interfaceC791210Uu4);
        }
    };

    /* renamed from: com.ss.android.ugc.playerkit.api.DynamicScoreObservable$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$register(DynamicScoreObservable dynamicScoreObservable, InterfaceC791210Uu4 interfaceC791210Uu4) {
        }

        public static void $default$unregister(DynamicScoreObservable dynamicScoreObservable, InterfaceC791210Uu4 interfaceC791210Uu4) {
        }
    }

    void register(InterfaceC791210Uu4<Float> interfaceC791210Uu4);

    void unregister(InterfaceC791210Uu4<Float> interfaceC791210Uu4);
}
