package com.dragon.reader.lib.interfaces;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.dragon.reader.lib.support.vertical.VerticalConfig;

/* loaded from: classes43.dex */
public interface IReaderConfig extends IClient {
    boolean enableFloatElement();

    int getAutoPageSpeed(int i);

    int getAutoPageSpeedGear();

    Drawable getBackground();

    int getBackgroundColor();

    int getBaseTextColor();

    int getBottomSpaceHeight();

    int getBrightnessProgress();

    int getConcaveHeight();

    int getDayTheme();

    String getFontFilePath(IDragonParagraph.Type type);

    String getFontName();

    int getFontPxToEmScale();

    Typeface getFontStyle(IDragonParagraph.Type type);

    int getLightTextColor();

    int getLineSpacingMode();

    int getMarginBottom();

    int getMarginLeft();

    int getMarginRight();

    int getMarginTop();

    int getMemoryCacheMaxCount();

    int getOriginalPageTurnMode();

    float getPageBackgroundClipThreshold();

    int getPageTurnMode();

    int getParaPadding();

    int getParaTextSize();

    int getReaderType(String str);

    int getTheme();

    int getTitleTextSize();

    VerticalConfig getVerticalConfig();

    boolean hasSetStandaloneBrightness();

    boolean isAscending();

    boolean isAutoPageMode();

    boolean isBlackTheme();

    boolean isDebug();

    boolean isEnableDrawingOptV29();

    boolean isEnableMarkCoordinates();

    boolean isEyeProtectOpen();

    boolean isFakeBold(IDragonParagraph.Type type);

    boolean isSingleChapterMode();

    boolean isUpDownPageMode();

    boolean isUseStandaloneBrightness();

    boolean lastTimeIsUseTTEngine();

    void setAscending(boolean z);

    void setAutoPageSpeedGear(int i);

    void setBottomSpaceHeight(int i);

    void setBrightnessProgress(int i);

    void setConcaveHeight(int i);

    void setEyeProtectOpen(boolean z);

    void setFontStyle(Typeface typeface, String str);

    void setFontStyle(IDragonParagraph.Type type, String str, String str2);

    void setFontStyle(String str, String str2);

    void setLineSpacingMode(int i);

    void setOriginalPageTurnMode(int i);

    void setPageTurnMode(int i);

    void setParaTextSize(int i);

    void setReaderType(String str, int i);

    void setTheme(int i);

    void setTitleTextSize(int i);

    void setUseStandaloneBrightness(boolean z);

    void setUseTTEngine(boolean z);
}
