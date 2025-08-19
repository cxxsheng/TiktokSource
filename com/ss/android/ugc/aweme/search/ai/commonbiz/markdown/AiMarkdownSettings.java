package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown;

import X.C850680XIp;
import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.larus.business.markdown.api.depend.IMarkdownSettings;
import com.larus.business.markdown.api.depend.OnLatexUrlCallBack;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes49.dex */
public final class AiMarkdownSettings implements IMarkdownSettings {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(546));

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean clearDrawablePoolAfterRender() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean enableCMarkParser() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean enableMarkdownLatexOpt() {
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean enablePreheatMarkdown() {
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final Integer getAutoLinkMaxLimit() {
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean getBlockLatexEnable() {
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final ICitationHandler getCitationHandler() {
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final Map<String, HtmlCssStyle> getHtmlStyleClass() {
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final Function2<String, OnLatexUrlCallBack, Unit> getLatexFallbackAbility() {
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final int getMarkdownLatexPatternStrategy() {
        return 0;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean getMarkdownStructRenderCache() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean getTexIconReuseEnable() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final List<String> getUnSupportLatexCommandList() {
        return null;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isDisableLatex() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isDisableLatexSplit() {
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isLatexFallbackEnable() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isMarkdownListBlockOptimized() {
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean isMarkdownStreamOptimized() {
        return true;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final int markdownDrawableLruCacheSize() {
        return 20;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final boolean removeSynchronized() {
        return false;
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final String getCustomizedSingleDollarLatexPattern() {
        return IMarkdownSettings.DefaultImpls.getCustomizedSingleDollarLatexPattern(this);
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final List<ICustomDataHandler> getCustomDataHandlers() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C850680XIp());
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
    public final ICustomImgHandler getCustomImgHandler() {
        return (ICustomImgHandler) this.LIZ.getValue();
    }
}
