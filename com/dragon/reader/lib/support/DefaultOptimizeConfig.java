package com.dragon.reader.lib.support;

import X.InterfaceC20350414dH;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IOptimizeConfig;
import com.dragon.reader.lib.model.PageModeConfig;
import java.util.Map;

/* loaded from: classes37.dex */
public class DefaultOptimizeConfig implements IOptimizeConfig {
    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final Map<String, Object> createMonitorArgs() {
        return null;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean enableAddViewRenderOpt() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean enableFontMeasureCache() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean enableTTLayoutThread() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean enableTagsoupOptimized() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final int fastSpannable() {
        return 0;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean fixDeleteLineEnd() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean fixWhiteScreenOnAnim() {
        return true;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public int getChineseEnglishLayoutLine() {
        return 0;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final InterfaceC20350414dH getTTTxtConfig() {
        return null;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public boolean getUseNewLoadingImpl() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean isReaderCombineParser() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean measureCharWidthInLayoutLine() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean useDragonTextPaint() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean useStreamLayout() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public boolean useTTEngine() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean useTTEpubFileParser() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final boolean useTTTxtFileParser() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IOptimizeConfig
    public final PageModeConfig pageModeConfig() {
        return new PageModeConfig(PageModeConfig.SimulationType.DEFAULT, new int[0]);
    }
}
