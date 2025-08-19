package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("effect_fetch_by_page")
/* loaded from: classes37.dex */
public final class CategoryEffectFetchByPageExperiment {
    public static final CategoryEffectFetchByPageExperiment INSTANCE = new CategoryEffectFetchByPageExperiment();

    @Group(isDefault = true, value = "default")
    public static final CategoryEffectFetchByPage DEFAULT = new CategoryEffectFetchByPage(false, 30, 15, 2, 5, false);
    public static final Lazy VALUE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(599));

    public final CategoryEffectFetchByPage getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final int fetchNextPageRow() {
        return INSTANCE.getVALUE().getFetchNextPageRow();
    }

    @JvmStatic
    public static final int firstFetchCount() {
        return INSTANCE.getVALUE().getFirstFetchCount();
    }

    private final CategoryEffectFetchByPage getVALUE() {
        return (CategoryEffectFetchByPage) VALUE$delegate.getValue();
    }

    @JvmStatic
    public static final int nextFetchCount() {
        return INSTANCE.getVALUE().getNextFetchCount();
    }

    @JvmStatic
    public static final boolean panelInfoRequestMerge() {
        return INSTANCE.getVALUE().getPanelInfoRequestMerge();
    }

    @JvmStatic
    public static final int slideSlipFetchNextPageCount() {
        return INSTANCE.getVALUE().getSlideSlipFetchNextPageCount();
    }

    @JvmStatic
    public static final boolean support() {
        return INSTANCE.getVALUE().getEnable();
    }
}
