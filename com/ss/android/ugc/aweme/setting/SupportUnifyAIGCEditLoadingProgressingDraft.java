package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("support_unify_aigc_edit_loading_progressing_draft")
/* loaded from: classes2.dex */
public final class SupportUnifyAIGCEditLoadingProgressingDraft {

    @Group("config")
    public static final LoadingProgressingDraft DEFAULT;
    public static final SupportUnifyAIGCEditLoadingProgressingDraft INSTANCE = new SupportUnifyAIGCEditLoadingProgressingDraft();
    public static final Lazy config$delegate;
    public static final LoadingProgressingDraft jsonConfig;

    public final LoadingProgressingDraft getDEFAULT() {
        return DEFAULT;
    }

    public final LoadingProgressingDraft getConfig() {
        return (LoadingProgressingDraft) config$delegate.getValue();
    }

    static {
        LoadingProgressingDraft loadingProgressingDraft = new LoadingProgressingDraft(false, 20);
        DEFAULT = loadingProgressingDraft;
        LoadingProgressingDraft loadingProgressingDraft2 = (LoadingProgressingDraft) ABManager.getInstance().getValueSafely(true, "support_unify_aigc_edit_loading_progressing_draft", 31744, LoadingProgressingDraft.class, loadingProgressingDraft);
        if (loadingProgressingDraft2 != null) {
            loadingProgressingDraft = loadingProgressingDraft2;
        }
        jsonConfig = loadingProgressingDraft;
        config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(552));
    }
}
