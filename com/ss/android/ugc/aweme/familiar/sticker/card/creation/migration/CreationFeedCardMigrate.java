package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration;

import X.C03A0;
import X.C8402039x;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@NoCache
@ABKey("awe_feed_creation_card_migration_config")
/* loaded from: classes12.dex */
public final class CreationFeedCardMigrate {

    @Group(isDefault = true, value = "default")
    public static final C03A0 LIZ = new C03A0(Boolean.FALSE, null, null, null, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(265));

    public static C03A0 LIZIZ() {
        return (C03A0) LIZIZ.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static C8402039x LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        switch (scene.hashCode()) {
            case -1783689825:
                if (scene.equals("creation_theme_story")) {
                    return LIZIZ().LJIIIIZZ();
                }
                break;
            case -552814576:
                if (scene.equals("creation_milestone")) {
                    return LIZIZ().LJ();
                }
                break;
            case -233317179:
                if (scene.equals("creation_music")) {
                    return LIZIZ().LJFF();
                }
                break;
            case 634640858:
                if (scene.equals("creation_template")) {
                    return LIZIZ().LJII();
                }
                break;
            case 1113825009:
                if (scene.equals("creation_effect")) {
                    return LIZIZ().LIZJ();
                }
                break;
            case 1622570094:
                if (scene.equals("creation_past_memory")) {
                    return LIZIZ().LJI();
                }
                break;
            case 1724507696:
                if (scene.equals("creation_anniversary")) {
                    return LIZIZ().LIZ();
                }
                break;
            case 1914903299:
                if (scene.equals("creation_challenge")) {
                    return LIZIZ().LIZIZ();
                }
                break;
        }
        return new C8402039x(1, Float.valueOf(240.0f));
    }
}
