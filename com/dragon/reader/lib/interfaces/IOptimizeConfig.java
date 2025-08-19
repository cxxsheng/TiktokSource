package com.dragon.reader.lib.interfaces;

import X.InterfaceC20350414dH;
import com.dragon.reader.lib.model.PageModeConfig;
import java.util.Map;

/* loaded from: classes43.dex */
public interface IOptimizeConfig extends IClient {
    Map<String, Object> createMonitorArgs();

    boolean enableAddViewRenderOpt();

    boolean enableFontMeasureCache();

    boolean enableTTLayoutThread();

    boolean enableTagsoupOptimized();

    int fastSpannable();

    boolean fixDeleteLineEnd();

    boolean fixWhiteScreenOnAnim();

    int getChineseEnglishLayoutLine();

    InterfaceC20350414dH getTTTxtConfig();

    boolean getUseNewLoadingImpl();

    boolean isReaderCombineParser();

    boolean measureCharWidthInLayoutLine();

    PageModeConfig pageModeConfig();

    boolean useDragonTextPaint();

    boolean useStreamLayout();

    boolean useTTEngine();

    boolean useTTEpubFileParser();

    boolean useTTTxtFileParser();
}
