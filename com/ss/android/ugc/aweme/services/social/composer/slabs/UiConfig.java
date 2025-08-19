package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class UiConfig implements Slab, Serializable {
    public boolean dropDraftOnExit;
    public boolean enableMusicSelection = true;
    public NextBtnConfig nextBtnConfig;
    public QuickPublishConfig quickPublishConfig;
    public SaveConfig saveConfig;
    public ToolbarConfig toolbarConfig;

    public final boolean getDropDraftOnExit() {
        return this.dropDraftOnExit;
    }

    public final boolean getEnableMusicSelection() {
        return this.enableMusicSelection;
    }

    public final NextBtnConfig getNextBtnConfig() {
        return this.nextBtnConfig;
    }

    public final QuickPublishConfig getQuickPublishConfig() {
        return this.quickPublishConfig;
    }

    public final SaveConfig getSaveConfig() {
        return this.saveConfig;
    }

    public final ToolbarConfig getToolbarConfig() {
        return this.toolbarConfig;
    }

    public final void setDropDraftOnExit(boolean z) {
        this.dropDraftOnExit = z;
    }

    public final void setEnableMusicSelection(boolean z) {
        this.enableMusicSelection = z;
    }

    public final NextBtnConfig nextBtnConfig(Function1<? super NextBtnConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        NextBtnConfig nextBtnConfig = new NextBtnConfig();
        initSlab(nextBtnConfig, init);
        return nextBtnConfig;
    }

    public final QuickPublishConfig quickPublishConfig(Function1<? super QuickPublishConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        QuickPublishConfig quickPublishConfig = new QuickPublishConfig();
        initSlab(quickPublishConfig, init);
        return quickPublishConfig;
    }

    public final SaveConfig saveConfig(Function1<? super SaveConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        SaveConfig saveConfig = new SaveConfig();
        initSlab(saveConfig, init);
        return saveConfig;
    }

    public final ToolbarConfig toolbarConfig(Function1<? super ToolbarConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ToolbarConfig toolbarConfig = new ToolbarConfig();
        initSlab(toolbarConfig, init);
        return toolbarConfig;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof NextBtnConfig) {
            this.nextBtnConfig = (NextBtnConfig) t2;
        } else {
            if (t2 instanceof QuickPublishConfig) {
                this.quickPublishConfig = (QuickPublishConfig) t2;
                return t2;
            }
            if (t2 instanceof SaveConfig) {
                this.saveConfig = (SaveConfig) t2;
                return t2;
            }
            if (t2 instanceof ToolbarConfig) {
                this.toolbarConfig = (ToolbarConfig) t2;
                return t2;
            }
        }
        return t2;
    }
}
