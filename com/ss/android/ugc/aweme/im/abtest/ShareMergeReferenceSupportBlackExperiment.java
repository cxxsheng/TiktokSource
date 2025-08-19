package com.ss.android.ugc.aweme.im.abtest;

import X.C432301fS;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("share_merge_reference_support_black")
/* loaded from: classes.dex */
public final class ShareMergeReferenceSupportBlackExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C432301fS LIZ = new C432301fS(CollectionsKt__CollectionsJVMKt.listOf(7), true);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((ShareMergeReferenceSupportBlackExperiment$value$2) new Function0<C432301fS>() { // from class: com.ss.android.ugc.aweme.im.abtest.ShareMergeReferenceSupportBlackExperiment$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C432301fS invoke() {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C432301fS c432301fS = ShareMergeReferenceSupportBlackExperiment.LIZ;
                C432301fS c432301fS2 = (C432301fS) settingsManager.getValueSafely("share_merge_reference_support_black", C432301fS.class, c432301fS);
                if (c432301fS2 == null) {
                    C432301fS c432301fS3 = ShareMergeReferenceSupportBlackExperiment.LIZ;
                    return c432301fS;
                }
                return c432301fS2;
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C432301fS) lazy.getValue()).LIZ();
    }
}
