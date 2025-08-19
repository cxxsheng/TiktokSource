package com.larus.business.markdown.api.depend;

import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes46.dex */
public interface IMarkdownSettings {

    /* loaded from: classes49.dex */
    public static final class DefaultImpls {
        public static String getCustomizedSingleDollarLatexPattern(IMarkdownSettings iMarkdownSettings) {
            return null;
        }

        public static boolean isMarkdownListBlockOptimized(IMarkdownSettings iMarkdownSettings) {
            return false;
        }
    }

    boolean clearDrawablePoolAfterRender();

    boolean enableCMarkParser();

    boolean enableMarkdownLatexOpt();

    boolean enablePreheatMarkdown();

    Integer getAutoLinkMaxLimit();

    boolean getBlockLatexEnable();

    ICitationHandler getCitationHandler();

    List<ICustomDataHandler> getCustomDataHandlers();

    ICustomImgHandler getCustomImgHandler();

    String getCustomizedSingleDollarLatexPattern();

    Map<String, HtmlCssStyle> getHtmlStyleClass();

    Function2<String, OnLatexUrlCallBack, Unit> getLatexFallbackAbility();

    int getMarkdownLatexPatternStrategy();

    boolean getMarkdownStructRenderCache();

    boolean getTexIconReuseEnable();

    List<String> getUnSupportLatexCommandList();

    boolean isDisableLatex();

    boolean isDisableLatexSplit();

    boolean isLatexFallbackEnable();

    boolean isMarkdownListBlockOptimized();

    boolean isMarkdownStreamOptimized();

    int markdownDrawableLruCacheSize();

    boolean removeSynchronized();
}
