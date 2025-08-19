package com.larus.business.markdown.impl.markwon;

import X.AbstractC2327651FxA;
import X.C1211020hVh;
import X.C2297361EpP;
import X.C2297401EpT;
import X.C2297471Epa;
import X.C2297661Ept;
import X.C2297671Epu;
import X.C2298551ErK;
import X.C2298691ErY;
import X.C2298851Ero;
import X.C2299221EsP;
import X.C2299271EsU;
import X.C2299581Esz;
import X.C2299591Et0;
import X.C2299801EtL;
import X.C2299931EtY;
import X.C2300021Eth;
import X.C2300111Etq;
import X.C2327301Fwb;
import X.C2328221Fy5;
import X.C2377101Huj;
import X.InterfaceC2297531Epg;
import X.InterfaceC2299871EtS;
import X.InterfaceC2377141Hun;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ParagraphStyle;
import android.text.style.ReplacementSpan;
import android.text.style.StrikethroughSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.FullScreenDetailType;
import com.larus.business.markdown.api.NormalLineHeight;
import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.common.ReuseDrawablePoolNew;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import com.larus.business.markdown.api.extplugin.image.IImagePlugin;
import com.larus.business.markdown.api.extplugin.image.IImagePluginKt;
import com.larus.business.markdown.api.extplugin.latex.ILatexPluginKt;
import com.larus.business.markdown.api.model.BgListItemConfig;
import com.larus.business.markdown.api.model.BlockQuoteConfig;
import com.larus.business.markdown.api.model.CodeBlockConfig;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.ListConfig;
import com.larus.business.markdown.api.model.ListStyle;
import com.larus.business.markdown.api.model.OrderedSymbol;
import com.larus.business.markdown.api.model.TableConfig;
import com.larus.business.markdown.api.model.ThematicBreakConfig;
import com.larus.business.markdown.api.model.TitleStyle;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.impl.common.MarkdownConfigManager;
import com.larus.business.markdown.impl.common.PluginManager;
import com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt;
import com.larus.business.markdown.impl.markwon.MarkwonStruct;
import com.larus.business.markdown.impl.markwon.core.spans.codeblock.CodeBlockWithLineNumberScrollableSpan;
import com.ss.android.ugc.aweme.R;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.Markwon;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.spans.BulletListItemSpan2;
import io.noties.markwon.core.spans.ListMarginInfo;
import io.noties.markwon.core.spans.OrderedListItemSpan2;
import io.noties.markwon.ext.tables.TableTitle;
import io.noties.markwon.ext.tasklist.TaskListItem;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.maybe.MaybePlugin;
import io.noties.markwon.syntax.Prism4jThemeBase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.Link;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* loaded from: classes46.dex */
public final class MarkwonStruct implements IMarkwonStruct {
    public final Context LIZ;
    public final MarkdownConfigManager LIZIZ;
    public final boolean LIZJ;
    public final CustomMarkDownInfo LIZLLL;
    public final Integer LJ;
    public Map<String, ? extends Object> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final C2299801EtL LJIIL;

    @Override // com.larus.business.markdown.api.model.IMarkwonStruct
    public final Markwon getMarkwon() {
        return this.LJIIL;
    }

    @Override // com.larus.business.markdown.api.model.IMarkwonStruct
    public final Map<String, Object> getPayload() {
        return this.LJFF;
    }

    public final C2300111Etq LIZ() {
        return (C2300111Etq) this.LJI.getValue();
    }

    public void setPayload(Map<String, ? extends Object> map) {
        this.LJFF = map;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.04Ax] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Huu] */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.1EpX] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.1Esg] */
    public MarkwonStruct(Context context, MarkdownConfigManager markdownConfigManager, boolean z, CustomMarkDownInfo customMarkDownInfo, Integer num, Map<String, ? extends Object> map) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        int iLIZ;
        int iIntValue;
        int iIntValue2;
        int dp_12;
        int dp_16;
        int iLIZIZ;
        int iLIZIZ2;
        float dp_162;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24;
        boolean enableTableWidthMatchParent;
        boolean zBooleanValue;
        AbstractMarkwonPlugin c2299271EsU;
        boolean zBooleanValue2;
        InterfaceC2299871EtS interfaceC2299871EtS;
        Integer tableTextColor;
        Float tableTextSize;
        Integer topRoundCornerRadius;
        Integer bottomRoundCornerRadius;
        Integer cellHorizontalPadding;
        Integer cellVerticalPadding;
        Integer cellMaxWidth;
        Integer tableWidth;
        Integer tableBorderWidth;
        Integer tableHeaderRowBackgroundColor;
        Integer tableOddRowBackgroundColor;
        Integer tableBorderColor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownConfigManager, "markdownConfigManager");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        this.LIZ = context;
        this.LIZIZ = markdownConfigManager;
        this.LIZJ = z;
        this.LIZLLL = customMarkDownInfo;
        this.LJ = num;
        this.LJFF = map;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 115));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 111));
        this.LJII = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 110));
        this.LJIIIIZZ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 112));
        this.LJIIIZ = lazy3;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 113));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 114));
        C2299581Esz c2299581Esz = new C2299581Esz(context);
        c2299581Esz.LIZLLL = markdownConfigManager.LJII;
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin() { // from class: X.1Et4
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterRender(TextView textView, Node node, InterfaceC2299621Et3 visitor) {
                CharSequence text;
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                RenderProps renderPropsLJJI = visitor.LJJI();
                MarkwonStruct markwonStruct = this.LIZ;
                if (textView != null && (text = textView.getText()) != null) {
                    renderPropsLJJI.LIZJ(C2299641Et5.LIZIZ, text);
                }
                Integer num2 = markwonStruct.LJ;
                if (num2 != null) {
                    renderPropsLJJI.LIZJ(C2299641Et5.LIZ, Integer.valueOf(num2.intValue()));
                }
                Map<String, ? extends Object> map2 = markwonStruct.LJFF;
                if (map2 != null) {
                    renderPropsLJJI.LIZJ(C2299641Et5.LIZJ, map2);
                }
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 visitor) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                RenderProps renderPropsLJJI = visitor.LJJI();
                MarkwonStruct markwonStruct = this.LIZ;
                if (charSequence != null) {
                    renderPropsLJJI.LIZJ(C2299641Et5.LIZIZ, charSequence);
                }
                Integer num2 = markwonStruct.LJ;
                if (num2 != null) {
                    renderPropsLJJI.LIZJ(C2299641Et5.LIZ, Integer.valueOf(num2.intValue()));
                }
                Map<String, ? extends Object> map2 = markwonStruct.LJFF;
                if (map2 != null) {
                    renderPropsLJJI.LIZJ(C2299641Et5.LIZJ, map2);
                }
            }
        });
        c2299581Esz.LIZIZ(new C2299221EsP());
        IImagePlugin iImagePlugin = (IImagePlugin) IImagePluginKt.LIZ.getValue();
        if (iImagePlugin != null) {
            final ReuseDrawablePoolNew reuseDrawablePoolNew = (ReuseDrawablePoolNew) lazy.getValue();
            final boolean zClearDrawablePoolAfterRender = LIZ().clearDrawablePoolAfterRender();
            c2299581Esz.LIZIZ(new AbstractMarkwonPlugin(reuseDrawablePoolNew, zClearDrawablePoolAfterRender) { // from class: X.1Er5
                public final ReuseDrawablePoolNew LIZ;
                public final boolean LIZIZ;

                @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
                public final void afterSetText(TextView textView) {
                    Intrinsics.checkNotNullParameter(textView, "textView");
                    if (!this.LIZIZ) {
                        this.LIZ.clear();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(reuseDrawablePoolNew, "drawablePool");
                    this.LIZ = reuseDrawablePoolNew;
                    this.LIZIZ = zClearDrawablePoolAfterRender;
                }

                @Override // io.noties.markwon.AbstractMarkwonPlugin
                public final void afterRender(Node node, InterfaceC2299621Et3 visitor) {
                    Intrinsics.checkNotNullParameter(node, "node");
                    Intrinsics.checkNotNullParameter(visitor, "visitor");
                    if (this.LIZIZ) {
                        this.LIZ.clear();
                    }
                }

                @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
                public final void beforeRender(CharSequence charSequence, Node node) {
                    AsyncDrawableSpan[] asyncDrawableSpanArrLIZ;
                    Intrinsics.checkNotNullParameter(node, "node");
                    if (charSequence != null && (asyncDrawableSpanArrLIZ = C2297641Epr.LIZ(charSequence)) != null) {
                        for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArrLIZ) {
                            ReuseDrawablePoolNew reuseDrawablePoolNew2 = this.LIZ;
                            AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "it.drawable");
                            reuseDrawablePoolNew2.recycle(drawable);
                        }
                    }
                }

                @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
                public final void beforeRender(TextView textView, Node node) {
                    Intrinsics.checkNotNullParameter(node, "node");
                    if (textView != null) {
                        CharSequence text = textView.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "textView.text");
                        AsyncDrawableSpan[] asyncDrawableSpanArrLIZ = C2297641Epr.LIZ(text);
                        if (asyncDrawableSpanArrLIZ != null) {
                            for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArrLIZ) {
                                ReuseDrawablePoolNew reuseDrawablePoolNew2 = this.LIZ;
                                AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
                                Intrinsics.checkNotNullExpressionValue(drawable, "it.drawable");
                                reuseDrawablePoolNew2.recycle(drawable);
                            }
                        }
                    }
                }
            });
            c2299581Esz.LIZIZ(iImagePlugin.getPlugin(customMarkDownInfo.LIZIZ, customMarkDownInfo.LIZ, num, customMarkDownInfo.LJIILL, (Rect) lazy3.getValue(), LIZ().getCustomImgHandler(), this.LJFF));
        }
        C2297471Epa c2297471Epa = new C2297471Epa();
        TableConfig tableConfig = customMarkDownInfo.LJJ;
        if (tableConfig != null && (tableBorderColor = tableConfig.getTableBorderColor()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = tableBorderColor.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614ea);
        }
        c2297471Epa.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        TableConfig tableConfig2 = customMarkDownInfo.LJJ;
        if (tableConfig2 != null && (tableOddRowBackgroundColor = tableConfig2.getTableOddRowBackgroundColor()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = tableOddRowBackgroundColor.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614ea);
        }
        c2297471Epa.LIZLLL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        TableConfig tableConfig3 = customMarkDownInfo.LJJ;
        if (tableConfig3 != null && (tableHeaderRowBackgroundColor = tableConfig3.getTableHeaderRowBackgroundColor()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = tableHeaderRowBackgroundColor.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, android.R.color.transparent);
        }
        c2297471Epa.LJFF = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        TableConfig tableConfig4 = customMarkDownInfo.LJJ;
        if (tableConfig4 != null && (tableBorderWidth = tableConfig4.getTableBorderWidth()) != null) {
            iLIZ = tableBorderWidth.intValue();
        } else {
            iLIZ = MarkdownDimensExtKt.LIZ();
        }
        c2297471Epa.LIZJ = iLIZ;
        TableConfig tableConfig5 = customMarkDownInfo.LJJ;
        if (tableConfig5 != null && (tableWidth = tableConfig5.getTableWidth()) != null) {
            iIntValue = tableWidth.intValue();
        } else if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        TableConfig tableConfig6 = customMarkDownInfo.LJJ;
        if (tableConfig6 != null && (cellMaxWidth = tableConfig6.getCellMaxWidth()) != null) {
            iIntValue2 = cellMaxWidth.intValue();
        } else {
            iIntValue2 = ((Number) MarkdownDimensExtKt.LJJIZ.getValue()).intValue();
        }
        TableConfig tableConfig7 = customMarkDownInfo.LJJ;
        if (tableConfig7 != null && (cellVerticalPadding = tableConfig7.getCellVerticalPadding()) != null) {
            dp_12 = cellVerticalPadding.intValue();
        } else {
            dp_12 = MarkdownDimensExtKt.getDp_12();
        }
        TableConfig tableConfig8 = customMarkDownInfo.LJJ;
        if (tableConfig8 != null && (cellHorizontalPadding = tableConfig8.getCellHorizontalPadding()) != null) {
            dp_16 = cellHorizontalPadding.intValue();
        } else {
            dp_16 = MarkdownDimensExtKt.getDp_16();
        }
        TableConfig tableConfig9 = customMarkDownInfo.LJJ;
        if (tableConfig9 != null && (bottomRoundCornerRadius = tableConfig9.getBottomRoundCornerRadius()) != null) {
            iLIZIZ = bottomRoundCornerRadius.intValue();
        } else {
            iLIZIZ = MarkdownDimensExtKt.LIZIZ();
        }
        float f = iLIZIZ;
        TableConfig tableConfig10 = customMarkDownInfo.LJJ;
        if (tableConfig10 != null && (topRoundCornerRadius = tableConfig10.getTopRoundCornerRadius()) != null) {
            iLIZIZ2 = topRoundCornerRadius.intValue();
        } else {
            iLIZIZ2 = MarkdownDimensExtKt.LIZIZ();
        }
        float f2 = iLIZIZ2;
        TableConfig tableConfig11 = customMarkDownInfo.LJJ;
        if (tableConfig11 != null && (tableTextSize = tableConfig11.getTableTextSize()) != null && tableTextSize.floatValue() > 0) {
            dp_162 = tableTextSize.floatValue();
        } else {
            dp_162 = MarkdownDimensExtKt.getDp_16();
        }
        TableConfig tableConfig12 = customMarkDownInfo.LJJ;
        if (tableConfig12 != null && (tableTextColor = tableConfig12.getTableTextColor()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = tableTextColor.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614e5);
        }
        ?? r24 = new InterfaceC2297531Epg() { // from class: X.1EpX
            @Override // X.InterfaceC2297531Epg
            public final Drawable LIZ(int i, int i2, CharSequence charSequence) {
                boolean z2;
                KeyEvent.Callback callbackLIZ;
                IMarkdownTextView iMarkdownTextView;
                if (charSequence != null && charSequence.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    return null;
                }
                if (charSequence instanceof Spanned) {
                    callbackLIZ = C2295871En0.LIZ((Spanned) charSequence);
                } else {
                    callbackLIZ = null;
                }
                if (!(callbackLIZ instanceof IMarkdownTextView) || (iMarkdownTextView = (IMarkdownTextView) callbackLIZ) == null || !iMarkdownTextView.isSelected(i, i2)) {
                    return null;
                }
                return new ColorDrawable(iMarkdownTextView.getSelectedColor());
            }
        };
        TableConfig tableConfig13 = customMarkDownInfo.LJJ;
        if (tableConfig13 != null) {
            enableTableWidthMatchParent = tableConfig13.getEnableTableWidthMatchParent();
        } else {
            enableTableWidthMatchParent = false;
        }
        c2299581Esz.LIZIZ(new C2298851Ero(new C2297401EpT(c2297471Epa, iIntValue, iIntValue2, dp_12, dp_16, dp_162, f, f2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24, enableTableWidthMatchParent, r24), new C2297361EpP(((Number) MarkdownDimensExtKt.LJJIJIL.getValue()).intValue(), MarkdownDimensExtKt.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614e7))));
        C2299271EsU c2299271EsU2 = PluginManager.LIZ;
        Boolean bool = customMarkDownInfo.LJJIIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            c2299271EsU = (AbstractMarkwonPlugin) PluginManager.LIZLLL.getValue();
            if (c2299271EsU == null) {
                c2299271EsU = new C2299271EsU(new C2297661Ept(context, new C2297671Epu(new C1211020hVh()), true));
            }
        } else {
            c2299271EsU = (AbstractMarkwonPlugin) PluginManager.LIZIZ.getValue();
            if (c2299271EsU == null) {
                c2299271EsU = new C2299271EsU(new C2297661Ept(context, new C2297671Epu(new C1211020hVh()), false));
            }
        }
        c2299581Esz.LIZIZ(c2299271EsU);
        c2299581Esz.LIZIZ(new C2299931EtY(LIZ().getAutoLinkMaxLimit()));
        c2299581Esz.LIZIZ(new C2300021Eth(C2328221Fy5.LIZJ()));
        if (!LIZ().isDisableLatex() && (interfaceC2299871EtS = (InterfaceC2299871EtS) ILatexPluginKt.LIZ.getValue()) != null) {
            C2299591Et0 c2299591Et0 = new C2299591Et0();
            float f3 = customMarkDownInfo.LJII;
            c2299591Et0.LIZ = f3 <= ((float) 0) ? MarkdownDimensExtKt.getDp_16() : f3;
            int i = customMarkDownInfo.LJIIIZ;
            c2299591Et0.LIZIZ = i == 0 ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614e5) : i;
            c2299591Et0.LIZJ = LIZ().isDisableLatexSplit();
            c2299591Et0.LIZLLL = true;
            c2299591Et0.LJ = LIZ().getBlockLatexEnable();
            c2299591Et0.LJFF = true;
            c2299591Et0.LJI = LIZ().isDisableLatexSplit();
            c2299591Et0.LJII = Boolean.valueOf(LIZ().isLatexFallbackEnable());
            c2299591Et0.LJIIIZ = LIZ().getMarkdownLatexPatternStrategy();
            c2299591Et0.LJIIJ = (ReuseDrawablePoolNew) lazy.getValue();
            c2299591Et0.LJIIJJI = (C2298551ErK) lazy2.getValue();
            c2299591Et0.LJIIL = LIZ().getCustomizedSingleDollarLatexPattern();
            List<String> unSupportLatexCommandList = LIZ().getUnSupportLatexCommandList();
            unSupportLatexCommandList = unSupportLatexCommandList == null ? CollectionsKt__CollectionsKt.emptyList() : unSupportLatexCommandList;
            Intrinsics.checkNotNullParameter(unSupportLatexCommandList, "unSupportLatexCommandList");
            c2299591Et0.LJIIIIZZ = unSupportLatexCommandList;
            c2299591Et0.LJIILIIL = LIZ().getLatexFallbackAbility();
            c2299591Et0.LJIILJJIL = LIZ().getTexIconReuseEnable();
            c2299591Et0.LJIILL = LIZ().clearDrawablePoolAfterRender();
            c2299581Esz.LIZIZ(interfaceC2299871EtS.getPlugin(context, new C2298691ErY(c2299591Et0.LIZ, c2299591Et0.LIZIZ, c2299591Et0.LIZJ, c2299591Et0.LIZLLL, c2299591Et0.LJ, c2299591Et0.LJFF, c2299591Et0.LJI, c2299591Et0.LJII, c2299591Et0.LJIIIIZZ, c2299591Et0.LJIIIZ, c2299591Et0.LJIIJ, c2299591Et0.LJIIJJI, c2299591Et0.LJIIL, c2299591Et0.LJIILIIL, c2299591Et0.LJIILJJIL, c2299591Et0.LJIILL)));
        }
        List<ICustomDataHandler> customDataHandlers = LIZ().getCustomDataHandlers();
        Map<String, HtmlCssStyle> htmlCssStyleMap = LIZ().getHtmlStyleClass();
        htmlCssStyleMap = htmlCssStyleMap == null ? MapsKt__MapsKt.emptyMap() : htmlCssStyleMap;
        Boolean bool2 = customMarkDownInfo.LJJIIJZLJL;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            zBooleanValue2 = true;
        } else {
            zBooleanValue2 = false;
        }
        Intrinsics.checkNotNullParameter(htmlCssStyleMap, "htmlCssStyleMap");
        C2327301Fwb c2327301Fwb = new C2327301Fwb(customDataHandlers, htmlCssStyleMap, zBooleanValue2);
        Iterator<T> it = customMarkDownInfo.LIZJ.iterator();
        while (it.hasNext()) {
            c2327301Fwb.LIZ((AbstractC2327651FxA) it.next());
        }
        c2299581Esz.LIZIZ(c2327301Fwb);
        CodeBlockConfig codeBlockConfig = this.LIZLLL.LJIL;
        if (codeBlockConfig == null || codeBlockConfig.getEnableSyntaxHighlight()) {
            final C2377101Huj c2377101Huj = new C2377101Huj(new InterfaceC2377141Hun() { // from class: X.1Huu
                public static final C2377131Hum LIZIZ = new InterfaceC2377061Huf() { // from class: X.1Hum
                    @Override // X.InterfaceC2377061Huf
                    public final List<InterfaceC2377071Hug> LIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC2377061Huf
                    public final String name() {
                        return null;
                    }
                };
                public final Map<String, InterfaceC2377061Huf> LIZ = new HashMap(3);

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Removed duplicated region for block: B:4:0x001f  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static X.C2377031Huc LIZIZ(X.C2377101Huj r26, java.lang.String r27) {
                    /*
                        Method dump skipped, instructions count: 4022
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2377211Huu.LIZIZ(X.1Huj, java.lang.String):X.1Huc");
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
                @Override // X.InterfaceC2377141Hun
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.InterfaceC2377061Huf LIZ(X.C2377101Huj r6, java.lang.String r7) {
                    /*
                        r5 = this;
                        r7.getClass()
                        int r0 = r7.hashCode()
                        switch(r0) {
                            case -1325976652: goto L6b;
                            case -1081249113: goto L61;
                            case 3401: goto L57;
                            case 114276: goto L4d;
                            case 118807: goto L42;
                            case 3213227: goto L38;
                            case 101429384: goto L2e;
                            default: goto La;
                        }
                    La:
                        r0 = -1
                    Lb:
                        java.lang.String r4 = "javascript"
                        java.lang.String r3 = "markup"
                        switch(r0) {
                            case 0: goto L2b;
                            case 1: goto L29;
                            case 2: goto L27;
                            case 3: goto L29;
                            case 4: goto L29;
                            case 5: goto L29;
                            case 6: goto L24;
                            default: goto L12;
                        }
                    L12:
                        java.util.Map<java.lang.String, X.1Huf> r0 = r5.LIZ
                        java.util.HashMap r0 = (java.util.HashMap) r0
                        java.lang.Object r0 = r0.get(r7)
                        X.1Huf r0 = (X.InterfaceC2377061Huf) r0
                        X.1Hum r1 = X.C2377211Huu.LIZIZ
                        if (r0 == 0) goto L75
                        if (r1 != r0) goto L23
                        r0 = 0
                    L23:
                        return r0
                    L24:
                        java.lang.String r7 = "json"
                        goto L12
                    L27:
                        r7 = r4
                        goto L12
                    L29:
                        r7 = r3
                        goto L12
                    L2b:
                        java.lang.String r7 = "csharp"
                        goto L12
                    L2e:
                        java.lang.String r0 = "jsonp"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 6
                        goto Lb
                    L38:
                        java.lang.String r0 = "html"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 5
                        goto Lb
                    L42:
                        java.lang.String r0 = "xml"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 4
                        goto Lb
                    L4d:
                        java.lang.String r0 = "svg"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 3
                        goto Lb
                    L57:
                        java.lang.String r0 = "js"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 2
                        goto Lb
                    L61:
                        java.lang.String r0 = "mathml"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 1
                        goto Lb
                    L6b:
                        java.lang.String r0 = "dotnet"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto La
                        r0 = 0
                        goto Lb
                    L75:
                        X.1Huc r2 = LIZIZ(r6, r7)
                        if (r2 != 0) goto L83
                        java.util.Map<java.lang.String, X.1Huf> r0 = r5.LIZ
                        java.util.HashMap r0 = (java.util.HashMap) r0
                        r0.put(r7, r1)
                    L82:
                        return r2
                    L83:
                        java.util.Map<java.lang.String, X.1Huf> r0 = r5.LIZ
                        java.util.HashMap r0 = (java.util.HashMap) r0
                        r0.put(r7, r2)
                        boolean r1 = r7.equals(r3)
                        java.lang.String r0 = "css"
                        if (r1 != 0) goto L9e
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto L82
                        java.lang.String r0 = "css-extras"
                        r6.LIZIZ(r0)
                        return r2
                    L9e:
                        r6.LIZIZ(r0)
                        r6.LIZIZ(r4)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2377211Huu.LIZ(X.1Huj, java.lang.String):X.1Huf");
                }
            });
            final ?? r3 = new Prism4jThemeBase() { // from class: X.1Esg
                public final int LIZIZ = 0;

                @Override // X.InterfaceC2377191Hus
                public final void LIZ() {
                }

                @Override // X.InterfaceC2377191Hus
                public final int background() {
                    return this.LIZIZ;
                }

                @Override // io.noties.markwon.syntax.Prism4jThemeBase
                public final void LIZJ(String str, String str2, String str3, int i2, SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
                    if ("css".equals(str) && Prism4jThemeBase.LIZLLL("string", str2, str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-6656454), i3, i4, 33);
                        spannableStringBuilder.setSpan(new BackgroundColorSpan(-2130706433), i3, i4, 33);
                        return;
                    }
                    if (Prism4jThemeBase.LIZLLL("namespace", str2, str3)) {
                        i2 = (i2 & ViewCompat.MEASURED_SIZE_MASK) | (((int) 179.0f) << 24);
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), i3, i4, 33);
                    if (Prism4jThemeBase.LIZLLL("important", str2, str3) || Prism4jThemeBase.LIZLLL("bold", str2, str3)) {
                        spannableStringBuilder.setSpan(new C2295881En1(), i3, i4, 33);
                    }
                    if (Prism4jThemeBase.LIZLLL("italic", str2, str3)) {
                        spannableStringBuilder.setSpan(new C1878700ysb(), i3, i4, 33);
                    }
                }
            };
            c2299581Esz.LIZIZ(new AbstractMarkwonPlugin(c2377101Huj, r3) { // from class: X.1EtQ
                public final C2377101Huj LIZ;
                public final InterfaceC2377191Hus LIZIZ;
                public final String LIZJ = "c";

                @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
                public final void configureConfiguration(MarkwonConfiguration.Builder builder) {
                    final C2377101Huj c2377101Huj2 = this.LIZ;
                    final InterfaceC2377191Hus interfaceC2377191Hus = this.LIZIZ;
                    final String str = this.LIZJ;
                    builder.LIZJ = new InterfaceC2299411Esi(c2377101Huj2, interfaceC2377191Hus, str) { // from class: X.1Huq
                        public final C2377101Huj LIZ;
                        public final InterfaceC2377191Hus LIZIZ;
                        public final String LIZJ;

                        @Override // X.InterfaceC2299411Esi
                        public final CharSequence LIZ(String str2, String str3) {
                            InterfaceC2377061Huf interfaceC2377061HufLIZIZ;
                            if (!str3.isEmpty() && str2 != null && ((interfaceC2377061HufLIZIZ = this.LIZ.LIZIZ(str2)) != null || (!TextUtils.isEmpty(this.LIZJ) && (interfaceC2377061HufLIZIZ = this.LIZ.LIZIZ((str2 = this.LIZJ))) != null))) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                C2377181Hur c2377181Hur = new C2377181Hur(str2, this.LIZIZ, spannableStringBuilder);
                                this.LIZ.getClass();
                                c2377181Hur.LIZ(C2377101Huj.LJIIIZ(interfaceC2377061HufLIZIZ, str3));
                                return spannableStringBuilder;
                            }
                            return str3;
                        }

                        {
                            this.LIZ = c2377101Huj2;
                            this.LIZIZ = interfaceC2377191Hus;
                            this.LIZJ = str;
                        }
                    };
                }

                @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
                public final void configureTheme(C2299521Est c2299521Est) {
                    this.LIZIZ.LIZ();
                    c2299521Est.LJIIL = -587202560;
                    c2299521Est.LJIILJJIL = this.LIZIZ.background();
                }

                {
                    this.LIZ = c2377101Huj;
                    this.LIZIZ = r3;
                }
            });
        }
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin() { // from class: X.1Es8
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureParser(C2300031Eti c2300031Eti) {
                c2300031Eti.LIZIZ(Collections.singleton(new C2300071Etm()));
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                builder.setFactory(Strikethrough.class, new SpanFactory() { // from class: X.1EqD
                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                        return new StrikethroughSpan();
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
                ((C2299781EtJ) interfaceC2298631ErS).LIZ(Strikethrough.class, new InterfaceC2299951Eta<Strikethrough>() { // from class: X.1Es9
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        int length = interfaceC2299621Et3.length();
                        interfaceC2299621Et3.LJIILJJIL(node);
                        interfaceC2299621Et3.LJIIZILJ(node, length);
                    }
                });
            }
        });
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f0615e1);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f0615e1);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f061aac);
        final ?? r0 = new Drawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor27) { // from class: X.04Ax
            public final int LIZ;
            public final int LIZIZ;
            public final Paint LIZJ = new Paint(1);
            public final RectF LIZLLL = new RectF();
            public final Paint LJ;
            public final Path LJFF;
            public boolean LJI;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public final boolean isStateful() {
                return true;
            }

            static {
                final float f4 = 0.3888889f;
                final float f5 = 0.6944444f;
                new Object(f4, f5) { // from class: X.04Ay
                };
                final float f6 = 0.8472222f;
                final float f7 = 0.2638889f;
                new Object(f6, f7) { // from class: X.04Ay
                };
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i2) {
                this.LIZJ.setAlpha(i2);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LIZJ.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public final boolean onStateChange(int[] iArr) {
                boolean z2;
                int length;
                if (iArr != null && (length = iArr.length) > 0) {
                    int i2 = 0;
                    while (16842912 != iArr[i2]) {
                        i2++;
                        if (i2 >= length) {
                            z2 = false;
                            break;
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                    break;
                }
                if (z2 == this.LJI) {
                    return false;
                }
                invalidateSelf();
                this.LJI = z2;
                return true;
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Paint.Style style;
                int i2;
                if (this.LJI) {
                    style = Paint.Style.FILL_AND_STROKE;
                    i2 = this.LIZ;
                } else {
                    style = Paint.Style.STROKE;
                    i2 = this.LIZIZ;
                }
                this.LIZJ.setStyle(style);
                this.LIZJ.setColor(i2);
                Rect bounds = getBounds();
                float fWidth = (bounds.width() - this.LIZLLL.width()) / 2.0f;
                float fHeight = (bounds.height() - this.LIZLLL.height()) / 2.0f;
                float fWidth2 = this.LIZLLL.width() / 8.0f;
                int iSave = canvas.save();
                try {
                    canvas.translate(fWidth, fHeight);
                    canvas.drawRoundRect(this.LIZLLL, fWidth2, fWidth2, this.LIZJ);
                    if (this.LJI) {
                        canvas.drawPath(this.LJFF, this.LJ);
                    }
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final void onBoundsChange(Rect rect) {
                super.onBoundsChange(rect);
                float fMin = Math.min(rect.width(), rect.height());
                float f4 = fMin / 8.0f;
                float f5 = fMin - f4;
                this.LIZLLL.set(0.0f, 0.0f, f5, f5);
                this.LIZJ.setStrokeWidth(f4);
                this.LJ.setStrokeWidth(f4);
                this.LJFF.reset();
                this.LJFF.moveTo(0.15277778f * f5, 0.45833334f * f5);
                this.LJFF.lineTo(0.3888889f * f5, 0.6944444f * f5);
                this.LJFF.lineTo(0.8472222f * f5, f5 * 0.2638889f);
            }

            {
                Paint paint = new Paint(1);
                this.LJ = paint;
                this.LJFF = new Path();
                this.LIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25;
                this.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26;
                paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor27);
                paint.setStyle(Paint.Style.STROKE);
            }
        };
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin(r0) { // from class: X.1EsM
            public final Drawable LIZ;

            {
                this.LIZ = r0;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureParser(C2300031Eti c2300031Eti) {
                ((ArrayList) c2300031Eti.LIZJ).add(new InterfaceC2328771Fyy() { // from class: X.1Ete
                    @Override // X.InterfaceC2328771Fyy
                    public final Node LIZ(Node node) {
                        node.LIZ(new AbstractC2328531Fya() { // from class: X.1FyZ
                            public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\[([xX\\s])]\\s+(.*)");

                            @Override // X.InterfaceC2328501FyX
                            public final void LJIIJ(ListItem listItem) {
                                Node firstChild = listItem.getFirstChild();
                                if (firstChild instanceof Paragraph) {
                                    Node firstChild2 = firstChild.getFirstChild();
                                    if (firstChild2 instanceof Text) {
                                        Matcher matcher = LIZ.matcher(((Text) firstChild2).LIZLLL);
                                        if (matcher.matches()) {
                                            boolean z2 = true;
                                            String strGroup = matcher.group(1);
                                            if (!"x".equals(strGroup) && !"X".equals(strGroup)) {
                                                z2 = false;
                                            }
                                            TaskListItem taskListItem = new TaskListItem(z2);
                                            Paragraph paragraph = new Paragraph();
                                            taskListItem.LJFF();
                                            Node node2 = listItem.prev;
                                            taskListItem.prev = node2;
                                            if (node2 != null) {
                                                node2.LIZIZ = taskListItem;
                                            }
                                            taskListItem.LIZIZ = listItem;
                                            listItem.prev = taskListItem;
                                            Node node3 = listItem.LIZ;
                                            taskListItem.LIZ = node3;
                                            if (taskListItem.prev == null) {
                                                node3.firstChild = taskListItem;
                                            }
                                            String strGroup2 = matcher.group(2);
                                            if (!TextUtils.isEmpty(strGroup2)) {
                                                paragraph.appendChild(new Text(strGroup2));
                                            }
                                            Node node4 = firstChild2.LIZIZ;
                                            while (node4 != null) {
                                                Node node5 = node4.LIZIZ;
                                                paragraph.appendChild(node4);
                                                node4 = node5;
                                            }
                                            taskListItem.appendChild(paragraph);
                                            Node node6 = firstChild.LIZIZ;
                                            while (node6 != null) {
                                                Node node7 = node6.LIZIZ;
                                                taskListItem.appendChild(node6);
                                                node6 = node7;
                                            }
                                            listItem.LJFF();
                                            LJIILJJIL(taskListItem);
                                            return;
                                        }
                                    }
                                }
                                LJIILJJIL(listItem);
                            }
                        });
                        return node;
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                builder.setFactory(TaskListItem.class, new SpanFactory(this.LIZ) { // from class: X.1EqP
                    public final Drawable LIZ;

                    {
                        this.LIZ = drawable;
                    }

                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                        return new LeadingMarginSpan(markwonConfiguration.theme(), this.LIZ, AbstractC2297991EqQ.LIZ.get(renderProps, Boolean.FALSE).booleanValue()) { // from class: X.1Epj
                            public static final int[] d = {android.R.attr.state_checked};
                            public static final int[] e = new int[0];
                            public final MarkwonTheme a;
                            public final Drawable b;
                            public final boolean c;

                            @Override // android.text.style.LeadingMarginSpan
                            public final int getLeadingMargin(boolean z2) {
                                return this.a.LIZJ;
                            }

                            {
                                this.a = markwonTheme;
                                this.b = drawable;
                                this.c = z;
                            }

                            @Override // android.text.style.LeadingMarginSpan
                            public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
                                int i9;
                                int[] iArr;
                                if (z2 && AbstractC2297511Epe.LIZ(charSequence, this, i7)) {
                                    float fDescent = paint.descent();
                                    float fAscent = paint.ascent();
                                    int iSave = canvas.save();
                                    try {
                                        int i10 = this.a.LIZJ;
                                        int i11 = (int) ((i10 * 0.75f) + 0.5f);
                                        this.b.setBounds(0, 0, i11, (int) ((((int) ((fDescent - fAscent) + 0.5f)) * 0.75f) + 0.5f));
                                        if (this.b.isStateful()) {
                                            if (this.c) {
                                                iArr = d;
                                            } else {
                                                iArr = e;
                                            }
                                            this.b.setState(iArr);
                                        }
                                        if (i3 <= 0) {
                                            i9 = (i2 - ((i10 - i11) / 2)) - i11;
                                        } else {
                                            i9 = i2 + ((i10 - i11) / 2);
                                        }
                                        canvas.translate(i9, ((int) (i5 + fAscent + 0.5f)) + ((r5 - r4) / 2));
                                        this.b.draw(canvas);
                                    } finally {
                                        canvas.restoreToCount(iSave);
                                    }
                                }
                            }
                        };
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
                ((C2299781EtJ) interfaceC2298631ErS).LIZ(TaskListItem.class, new InterfaceC2299951Eta<TaskListItem>() { // from class: X.1EsL
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        TaskListItem taskListItem = (TaskListItem) node;
                        int length = interfaceC2299621Et3.length();
                        interfaceC2299621Et3.LJIILJJIL(taskListItem);
                        interfaceC2299621Et3.LJJI().LIZJ(AbstractC2297991EqQ.LIZ, Boolean.valueOf(taskListItem.LIZLLL));
                        interfaceC2299621Et3.LJIILLIIL(taskListItem, length);
                        if (interfaceC2299621Et3.LJIJI(taskListItem)) {
                            interfaceC2299621Et3.LJIJ();
                        }
                    }
                });
            }
        });
        if (this.LIZJ) {
            c2299581Esz.LIZIZ(new MaybePlugin(0));
        }
        c2299581Esz.LIZIZ(new AbstractMarkwonPlugin() { // from class: X.1Esv
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureConfiguration(MarkwonConfiguration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                InterfaceC2298131Eqe interfaceC2298131Eqe = (InterfaceC2298131Eqe) this.LIZ.LJIIJJI.getValue();
                if (interfaceC2298131Eqe == null) {
                    final MarkwonStruct markwonStruct = this.LIZ;
                    interfaceC2298131Eqe = new InterfaceC2298131Eqe() { // from class: X.1EtR
                        @Override // X.InterfaceC2298131Eqe
                        public final void LIZIZ(View view, String link) {
                            MarkwonStruct this$0 = markwonStruct;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(link, "link");
                            Function3 function3 = (Function3) this$0.LJIIJ.getValue();
                            if (function3 != null) {
                                function3.invoke(view, link, Boolean.FALSE);
                            }
                        }
                    };
                }
                builder.LIZLLL = interfaceC2298131Eqe;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureParser(C2300031Eti builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                Set<Class<? extends AbstractC2328551Fyc>> set = C2328811Fz2.LJIILLIIL;
                Intrinsics.checkNotNullExpressionValue(set, "getDefaultBlockParserTypes()");
                Set<Class<? extends AbstractC2328551Fyc>> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
                if (this.LIZ.LIZJ) {
                    mutableSet.remove(FencedCodeBlock.class);
                }
                mutableSet.remove(C2328561Fyd.class);
                mutableSet.remove(Heading.class);
                if (this.LIZ.LIZ().isMarkdownListBlockOptimized()) {
                    mutableSet.remove(AbstractC2328601Fyh.class);
                    builder.LIZ(new AbstractC2329211Fzg() { // from class: X.1Fz7
                        /* JADX WARN: Code restructure failed: missing block: B:65:0x00f5, code lost:
                        
                            if (r0 == false) goto L66;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:79:0x013b, code lost:
                        
                            if (r0 == null) goto L80;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:80:0x013d, code lost:
                        
                            r0 = new X.C2329111FzW(r4);
                            r0.LIZJ = r3;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:81:0x0148, code lost:
                        
                            return r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:88:0x0163, code lost:
                        
                            if (r0 == null) goto L80;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:92:0x016f, code lost:
                        
                            if (r0 != false) goto L80;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
                        /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
                        @Override // X.InterfaceC2329181Fzd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final X.AbstractC2329221Fzh LIZ(X.InterfaceC2328661Fyn r17, X.InterfaceC2329231Fzi r18) {
                            /*
                                Method dump skipped, instructions count: 395
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C2328861Fz7.LIZ(X.1Fyn, X.1Fzi):X.1Fzh");
                        }
                    });
                }
                builder.LIZLLL = mutableSet;
                builder.LIZ(new C2328891FzA() { // from class: X.1FzT
                    @Override // X.C2328891FzA, X.InterfaceC2329181Fzd
                    public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                        CharSequence charSequence;
                        Intrinsics.checkNotNull(interfaceC2328661Fyn);
                        if (((C2328811Fz2) interfaceC2328661Fyn).LJI >= 4 || (charSequence = ((C2328811Fz2) interfaceC2328661Fyn).LIZ) == null || StringsKt__StringsKt.trim(charSequence).length() <= 1) {
                            return null;
                        }
                        return super.LIZ(interfaceC2328661Fyn, interfaceC2329231Fzi);
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureVisitor(InterfaceC2298631ErS builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.configureVisitor(builder);
                C2299781EtJ c2299781EtJ = (C2299781EtJ) builder;
                c2299781EtJ.LIZ(ListItem.class, new InterfaceC2299951Eta<ListItem>(this.LIZ.LIZ().isMarkdownListBlockOptimized(), this.LIZ.LIZLLL.LJIJ) { // from class: X.1EsI
                    public final boolean LIZ;
                    public final Integer LIZIZ;

                    {
                        this.LIZ = z;
                        this.LIZIZ = num;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
                    @Override // X.InterfaceC2299951Eta
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(org.commonmark.node.Node r10, X.InterfaceC2299621Et3 r11) {
                        /*
                            Method dump skipped, instructions count: 323
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2299151EsI.LIZ(org.commonmark.node.Node, X.1Et3):void");
                    }
                });
                c2299781EtJ.LIZ(SoftLineBreak.class, new InterfaceC2299951Eta<SoftLineBreak>() { // from class: X.1Esm
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node n, InterfaceC2299621Et3 visitor) {
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(n, "n");
                        if (n.LIZIZ != null) {
                            visitor.LJIILIIL();
                        }
                    }
                });
                c2299781EtJ.LIZ(Emphasis.class, new InterfaceC2299951Eta() { // from class: X.1Et1
                    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
                    @Override // X.InterfaceC2299951Eta
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(org.commonmark.node.Node r4, X.InterfaceC2299621Et3 r5) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "visitor"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            java.lang.String r0 = "emphasis"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            int r0 = r5.length()
                            r5.LJIILJJIL(r4)
                            r5.LJIIZILJ(r4, r0)
                            org.commonmark.node.Node r1 = r4.lastChild
                            boolean r0 = r1 instanceof org.commonmark.node.Text
                            if (r0 == 0) goto L54
                            org.commonmark.node.Text r1 = (org.commonmark.node.Text) r1
                            if (r1 == 0) goto L54
                            java.lang.String r1 = r1.LIZLLL
                            java.lang.String r0 = "it.literal"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            int r0 = r1.length()
                            if (r0 == 0) goto L54
                            char r1 = kotlin.text.StringsKt.last(r1)
                            r0 = 19968(0x4e00, float:2.7981E-41)
                            if (r0 > r1) goto L55
                            r0 = 40960(0xa000, float:5.7397E-41)
                            if (r1 >= r0) goto L5e
                        L38:
                            int r2 = r5.length()
                            X.1EsB r1 = r5.builder()
                            r0 = 160(0xa0, float:2.24E-43)
                            r1.LIZ(r0)
                            X.08ea r1 = new X.08ea
                            r0 = 2131166077(0x7f07037d, float:1.794639E38)
                            int r0 = com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt.LIZJ(r0)
                            r1.<init>(r0)
                            r5.LJI(r2, r1)
                        L54:
                            return
                        L55:
                            r0 = 13312(0x3400, float:1.8654E-41)
                            if (r0 > r1) goto L54
                            r0 = 19904(0x4dc0, float:2.7891E-41)
                            if (r1 >= r0) goto L5e
                            goto L38
                        L5e:
                            r0 = 131072(0x20000, float:1.83671E-40)
                            if (r0 > r1) goto L54
                            r0 = 173792(0x2a6e0, float:2.43534E-40)
                            if (r1 >= r0) goto L54
                            goto L38
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2299601Et1.LIZ(org.commonmark.node.Node, X.1Et3):void");
                    }
                });
                final MarkwonStruct markwonStruct = this.LIZ;
                c2299781EtJ.LIZIZ = new C2299961Etb() { // from class: X.1Et2
                    @Override // X.C2299961Etb, X.InterfaceC2327311Fwc
                    public final void LIZIZ(Node node, InterfaceC2299621Et3 visitor) {
                        Integer numInvoke;
                        int dp_163;
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(node, "node");
                        Function1<Node, Integer> function1 = markwonStruct.LIZLLL.LJIJI;
                        if ((function1 != null && (numInvoke = function1.invoke(node)) != null) || (numInvoke = markwonStruct.LIZLLL.LJIIZILJ) != null) {
                            dp_163 = numInvoke.intValue();
                        } else {
                            dp_163 = MarkdownDimensExtKt.getDp_16();
                        }
                        if (dp_163 > 0 && visitor.LJIJI(node) && !(node.LIZIZ instanceof HtmlBlock)) {
                            visitor.LJIJ();
                            int length = visitor.length();
                            visitor.builder().LIZJ(" ");
                            visitor.LJI(length, C047C.LIZ(dp_163));
                            visitor.LJIJ();
                        }
                    }
                };
                c2299781EtJ.LIZ(FencedCodeBlock.class, new InterfaceC2299951Eta() { // from class: X.1Esw
                    /* JADX WARN: Removed duplicated region for block: B:77:0x01a0 A[Catch: Exception -> 0x0212, TryCatch #3 {Exception -> 0x0212, blocks: (B:21:0x0063, B:23:0x0067, B:27:0x0071, B:29:0x0075, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:37:0x00a9, B:41:0x00b3, B:43:0x00bb, B:44:0x00bf, B:46:0x00c9, B:47:0x00cd, B:55:0x0100, B:56:0x0108, B:58:0x010e, B:61:0x0117, B:63:0x0126, B:65:0x0136, B:66:0x013a, B:72:0x0164, B:73:0x0170, B:75:0x019c, B:77:0x01a0, B:78:0x01a4, B:83:0x01b7, B:84:0x01bb), top: B:116:0x0063 }] */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x01ae  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x01b7 A[Catch: Exception -> 0x0212, TRY_ENTER, TryCatch #3 {Exception -> 0x0212, blocks: (B:21:0x0063, B:23:0x0067, B:27:0x0071, B:29:0x0075, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:37:0x00a9, B:41:0x00b3, B:43:0x00bb, B:44:0x00bf, B:46:0x00c9, B:47:0x00cd, B:55:0x0100, B:56:0x0108, B:58:0x010e, B:61:0x0117, B:63:0x0126, B:65:0x0136, B:66:0x013a, B:72:0x0164, B:73:0x0170, B:75:0x019c, B:77:0x01a0, B:78:0x01a4, B:83:0x01b7, B:84:0x01bb), top: B:116:0x0063 }] */
                    @Override // X.InterfaceC2299951Eta
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(org.commonmark.node.Node r33, X.InterfaceC2299621Et3 r34) {
                        /*
                            Method dump skipped, instructions count: 780
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2299551Esw.LIZ(org.commonmark.node.Node, X.1Et3):void");
                    }
                });
                final MarkwonStruct markwonStruct2 = this.LIZ;
                c2299781EtJ.LIZ(TableTitle.class, new InterfaceC2299951Eta() { // from class: X.1Esx
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 visitor) {
                        int iIntValue3;
                        int iIntValue4;
                        int intrinsicWidth;
                        int i2;
                        int intrinsicWidth2;
                        TableTitle tableTitle = (TableTitle) node;
                        Intrinsics.checkNotNullParameter(visitor, "visitor");
                        Intrinsics.checkNotNullParameter(tableTitle, "tableTitle");
                        MarkwonStruct markwonStruct3 = markwonStruct2;
                        Context context2 = markwonStruct3.LIZ;
                        Integer num2 = markwonStruct3.LJ;
                        if (num2 != null) {
                            iIntValue3 = num2.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        MarkwonStruct markwonStruct4 = markwonStruct2;
                        CustomMarkDownInfo customMarkDownInfo2 = markwonStruct4.LIZLLL;
                        boolean z2 = !markwonStruct4.LIZJ;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(customMarkDownInfo2, "customMarkDownInfo");
                        TableConfig tableConfig14 = customMarkDownInfo2.LJJ;
                        if (tableConfig14 != null) {
                            try {
                                if (tableConfig14.getEnableTableTitle()) {
                                    int length = visitor.length();
                                    C2299771EtI c2299771EtILIZ = C2299841EtP.LIZ(TitleStyle.LARGE);
                                    String tableTitle2 = tableConfig14.getTableTitle();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(tableTitle2);
                                    sb.append('\r');
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                                    int i3 = c2299771EtILIZ.LIZ;
                                    Integer tableTitleSize = tableConfig14.getTableTitleSize();
                                    if (tableTitleSize != null) {
                                        iIntValue4 = tableTitleSize.intValue();
                                    } else {
                                        iIntValue4 = 0;
                                    }
                                    if (!tableConfig14.getEnableCopyButton()) {
                                        i2 = 0;
                                    } else {
                                        spannableStringBuilder.insert(spannableStringBuilder.length(), (CharSequence) " ");
                                        int i4 = c2299771EtILIZ.LIZIZ;
                                        int i5 = c2299771EtILIZ.LIZLLL;
                                        int i6 = c2299771EtILIZ.LJ;
                                        int length2 = spannableStringBuilder.length();
                                        int i7 = length2 - 1;
                                        Drawable drawable = ContextCompat.getDrawable(context2, i4);
                                        if (drawable != null) {
                                            intrinsicWidth = drawable.getIntrinsicWidth();
                                        } else {
                                            intrinsicWidth = 0;
                                        }
                                        i2 = intrinsicWidth + i5 + i6;
                                        spannableStringBuilder.setSpan(new C1098104Bc(context2, i4, i3, i5, i6, z2), i7, length2, 33);
                                        spannableStringBuilder.setSpan(new C2298301Eqv(tableTitle.LIZLLL, tableTitle.LJ), i7, length2, 17);
                                    }
                                    boolean enableFullScreenButton = tableConfig14.getEnableFullScreenButton();
                                    Integer num3 = c2299771EtILIZ.LIZJ;
                                    if (enableFullScreenButton && num3 != null) {
                                        spannableStringBuilder.insert(spannableStringBuilder.length(), (CharSequence) " ");
                                        int length3 = spannableStringBuilder.length();
                                        int i8 = length3 - 1;
                                        int i9 = c2299771EtILIZ.LJFF;
                                        int i10 = c2299771EtILIZ.LJI;
                                        Drawable drawable2 = ContextCompat.getDrawable(context2, num3.intValue());
                                        if (drawable2 != null) {
                                            intrinsicWidth2 = drawable2.getIntrinsicWidth();
                                        } else {
                                            intrinsicWidth2 = 0;
                                        }
                                        i2 += intrinsicWidth2 + i9 + i10;
                                        spannableStringBuilder.setSpan(new C1098104Bc(context2, num3.intValue(), i3, i9, i10, z2), i8, length3, 33);
                                        spannableStringBuilder.setSpan(new C2298311Eqw(tableTitle.LIZLLL, tableTitle.LJ, FullScreenDetailType.TABLE_BLOCK), i8, length3, 17);
                                    }
                                    spannableStringBuilder.insert(spannableStringBuilder.length(), (CharSequence) "\r\n");
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0614e8)), 0, spannableStringBuilder.length(), 17);
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iIntValue4, true), 0, spannableStringBuilder.length(), 17);
                                    int i11 = c2299771EtILIZ.LJII;
                                    int length4 = tableTitle2.length();
                                    spannableStringBuilder.setSpan(new C0XN3(spannableStringBuilder, iIntValue3, CollectionsKt__CollectionsJVMKt.listOf(new Pair(0, Integer.valueOf(tableTitle2.length()))), visitor.LJJIIZI().theme().LJIILLIIL + i11 + i2, i3), length4, length4 + 1, 33);
                                    int length5 = spannableStringBuilder.length() - 2;
                                    spannableStringBuilder.setSpan(new C2209608eR(i11, i3), length5, length5 + 1, 33);
                                    visitor.builder().LIZIZ(spannableStringBuilder);
                                    visitor.LJJI().LIZJ(C2298261Eqr.LIZ, Integer.valueOf(length));
                                    visitor.LJJI().LIZJ(C2298261Eqr.LIZIZ, Integer.valueOf(visitor.length()));
                                    visitor.LJIIZILJ(tableTitle, length);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
                int iIntValue3;
                int iIntValue4;
                C2298161Eqh c2298161Eqh;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28;
                float fLIZIZ;
                boolean enableScroll;
                boolean enableLineNumber;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29;
                float fLIZIZ2;
                boolean enableBlockBackground;
                Integer blockBorderColor;
                Integer blockBorderWidth;
                Integer lineNumberColor;
                Integer cornerRadius;
                Integer titleBgColor;
                Integer numValueOf;
                Float bgRadius;
                Integer num2;
                Integer num3;
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.setFactory(Link.class, new C2298321Eqx(this.LIZ.LIZ().getCitationHandler()) { // from class: X.1Er1
                    public final ICitationHandler LIZ;

                    {
                        this.LIZ = iCitationHandler;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
                    @Override // X.C2298321Eqx, io.noties.markwon.SpanFactory
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object getSpans(io.noties.markwon.MarkwonConfiguration r11, io.noties.markwon.RenderProps r12) {
                        /*
                            r10 = this;
                            java.lang.String r0 = "configuration"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                            java.lang.String r0 = "props"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                            io.noties.markwon.Prop<java.lang.String> r0 = io.noties.markwon.core.CoreProps.LJI
                            java.lang.Object r7 = r0.require(r12)
                            java.lang.String r0 = "LINK_DESTINATION.require(props)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
                            java.lang.String r7 = (java.lang.String) r7
                            r5 = 0
                            io.noties.markwon.Prop<java.lang.String> r0 = X.C2299221EsP.LIZJ     // Catch: java.lang.Exception -> L21
                            java.lang.Object r6 = r0.require(r12)     // Catch: java.lang.Exception -> L21
                            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L21
                            goto L22
                        L21:
                            r6 = r5
                        L22:
                            r4 = 0
                            if (r6 == 0) goto L4d
                            kotlin.text.Regex r1 = new kotlin.text.Regex
                            java.lang.String r0 = "^\\[\\S+\\]$"
                            r1.<init>(r0)
                            boolean r1 = r1.matches(r6)
                            r0 = 1
                            if (r1 != r0) goto L4d
                        L33:
                            java.lang.String r3 = "configuration.linkResolver()"
                            java.lang.String r2 = "configuration.theme()"
                            if (r0 == 0) goto L4f
                            io.noties.markwon.core.spans.CustomCitationSpan r4 = new io.noties.markwon.core.spans.CustomCitationSpan
                            io.noties.markwon.core.MarkwonTheme r5 = r11.theme()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
                            X.1Eqe r8 = r11.LIZJ
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r3)
                            com.larus.business.markdown.api.citation.ICitationHandler r9 = r10.LIZ
                            r4.<init>(r5, r6, r7, r8, r9)
                            return r4
                        L4d:
                            r0 = 0
                            goto L33
                        L4f:
                            java.lang.String r1 = "mention://"
                            r0 = 2
                            boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r1, r4, r0, r5)
                            if (r0 == 0) goto L5e
                            io.noties.markwon.core.spans.CustomMentionSpan r4 = new io.noties.markwon.core.spans.CustomMentionSpan
                            r4.<init>()
                            return r4
                        L5e:
                            io.noties.markwon.core.spans.CustomLinkSpan r4 = new io.noties.markwon.core.spans.CustomLinkSpan
                            io.noties.markwon.core.MarkwonTheme r1 = r11.theme()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                            X.1Eqe r0 = r11.LIZJ
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                            r4.<init>(r1, r7, r0)
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2298361Er1.getSpans(io.noties.markwon.MarkwonConfiguration, io.noties.markwon.RenderProps):java.lang.Object");
                    }
                });
                builder.setFactory(ThematicBreak.class, new SpanFactory(this.LIZ.LIZLLL.LJIJJLI) { // from class: X.1EsK
                    public final ThematicBreakConfig LIZ;

                    {
                        this.LIZ = thematicBreakConfig;
                    }

                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        int iLIZ2;
                        Integer height;
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        ThematicBreakConfig thematicBreakConfig = this.LIZ;
                        if (thematicBreakConfig == null || (height = thematicBreakConfig.getHeight()) == null || (iLIZ2 = height.intValue()) <= 0) {
                            iLIZ2 = MarkdownDimensExtKt.LIZ();
                        }
                        return new ParagraphStyle[]{new C2297621Epp(configuration.theme()), C047C.LIZ(iLIZ2)};
                    }
                });
                BlockQuoteConfig blockQuoteConfig = this.LIZ.LIZLLL.LJIJJ;
                int iIntValue5 = 0;
                if (blockQuoteConfig != null && (num3 = blockQuoteConfig.LIZJ) != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                BlockQuoteConfig blockQuoteConfig2 = this.LIZ.LIZLLL.LJIJJ;
                if (blockQuoteConfig2 != null && (num2 = blockQuoteConfig2.LIZLLL) != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = 0;
                }
                builder.setFactory(BlockQuote.class, new C2297821Eq9(iIntValue3, iIntValue4));
                BgListItemConfig bgListItemConfig = this.LIZ.LIZLLL.LJIILLIIL;
                if (bgListItemConfig != null) {
                    Integer numValueOf2 = Integer.valueOf(bgListItemConfig.getBgColor());
                    BgListItemConfig bgListItemConfig2 = this.LIZ.LIZLLL.LJIILLIIL;
                    Integer leading = null;
                    if (bgListItemConfig2 != null) {
                        numValueOf = Integer.valueOf(bgListItemConfig2.getBgMargin());
                    } else {
                        numValueOf = null;
                    }
                    BgListItemConfig bgListItemConfig3 = this.LIZ.LIZLLL.LJIILLIIL;
                    if (bgListItemConfig3 != null) {
                        bgRadius = bgListItemConfig3.getBgRadius();
                    } else {
                        bgRadius = null;
                    }
                    BgListItemConfig bgListItemConfig4 = this.LIZ.LIZLLL.LJIILLIIL;
                    if (bgListItemConfig4 != null) {
                        leading = bgListItemConfig4.getLeading();
                    }
                    c2298161Eqh = new C2298161Eqh(numValueOf2, numValueOf, bgRadius, leading) { // from class: X.1Eqi
                        public final Integer LIZ;
                        public final Integer LIZIZ;
                        public final Float LIZJ;
                        public final Integer LIZLLL;

                        @Override // X.C2298161Eqh, io.noties.markwon.SpanFactory
                        public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                            Intrinsics.checkNotNullParameter(configuration, "configuration");
                            Intrinsics.checkNotNullParameter(props, "props");
                            if (CoreProps.ListItemType.BULLET == CoreProps.LIZ.require(props)) {
                                return super.getSpans(configuration, props);
                            }
                            if (this.LIZ != null && this.LIZIZ != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(CoreProps.LIZLLL.require(props).intValue());
                                sb.append((char) 160);
                                String strRelease = StringBuilderCache.release(sb);
                                MarkwonTheme markwonThemeTheme = configuration.theme();
                                Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "configuration.theme()");
                                return new C2297741Eq1(markwonThemeTheme, strRelease, this.LIZ.intValue(), this.LIZIZ.intValue(), this.LIZJ, this.LIZLLL) { // from class: X.1Eq2
                                    public final int h;
                                    public final int i;
                                    public final Float j;
                                    public final Integer k;
                                    public final Paint l;

                                    @Override // X.C2297741Eq1, android.text.style.LeadingMarginSpan
                                    public final int getLeadingMargin(boolean z2) {
                                        int iIntValue6;
                                        Integer num4 = this.k;
                                        if (num4 != null) {
                                            iIntValue6 = num4.intValue();
                                        } else {
                                            iIntValue6 = 0;
                                        }
                                        return iIntValue6 + (this.i * 2);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(markwonThemeTheme, strRelease);
                                        Intrinsics.checkNotNullParameter(markwonThemeTheme, "theme");
                                        Intrinsics.checkNotNullParameter(strRelease, "orderNumber");
                                        this.h = i;
                                        this.i = i;
                                        this.j = f;
                                        this.k = num;
                                        this.l = new Paint(1);
                                    }

                                    @Override // X.C2297741Eq1, android.text.style.LeadingMarginSpan
                                    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
                                        float fFloatValue;
                                        if (z2 && AbstractC2297511Epe.LIZ(charSequence, this, i7)) {
                                            this.c.set(paint);
                                            this.a.LIZJ(this.c, true);
                                            String number = this.b;
                                            Intrinsics.checkNotNullExpressionValue(number, "number");
                                            String strSubstring = number.substring(0, this.b.length() - 1);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                            int iMeasureText = (int) (this.c.measureText(this.b) + 0.5f);
                                            int iMeasureText2 = (int) (this.c.measureText(strSubstring) + 0.5f);
                                            Rect rect = new Rect();
                                            if (paint != null) {
                                                paint.getTextBounds(strSubstring, 0, strSubstring.length(), rect);
                                            }
                                            float fHeight = rect.height() + 0.5f;
                                            if (iMeasureText > this.a.LIZJ) {
                                                this.d = iMeasureText;
                                            } else {
                                                this.d = 0;
                                            }
                                            this.l.setColor(this.h);
                                            this.l.setStyle(Paint.Style.FILL);
                                            float f4 = i5;
                                            float f5 = f4 - fHeight;
                                            int i9 = this.i;
                                            float f6 = f5 - i9;
                                            float f7 = iMeasureText2 + (i9 * 2);
                                            float f8 = i9 + f4;
                                            float fFloatValue2 = 0.0f;
                                            RectF rectF = new RectF(0.0f, f6, f7, f8);
                                            if (canvas != null) {
                                                Float f9 = this.j;
                                                if (f9 != null) {
                                                    fFloatValue = f9.floatValue();
                                                } else {
                                                    fFloatValue = 0.0f;
                                                }
                                                Float f10 = this.j;
                                                if (f10 != null) {
                                                    fFloatValue2 = f10.floatValue();
                                                }
                                                canvas.drawRoundRect(rectF, fFloatValue, fFloatValue2, this.l);
                                                canvas.drawText(this.b, this.i, f4, this.c);
                                            }
                                        }
                                    }
                                };
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(CoreProps.LIZLLL.require(props).intValue());
                            sb2.append(". ");
                            String strRelease2 = StringBuilderCache.release(sb2);
                            MarkwonTheme markwonThemeTheme2 = configuration.theme();
                            Intrinsics.checkNotNullExpressionValue(markwonThemeTheme2, "configuration.theme()");
                            return new OrderedListItemSpan2(markwonThemeTheme2, null, strRelease2, 0, true);
                        }

                        {
                            this.LIZ = numValueOf2;
                            this.LIZIZ = numValueOf;
                            this.LIZJ = bgRadius;
                            this.LIZLLL = leading;
                        }
                    };
                } else {
                    CustomMarkDownInfo customMarkDownInfo2 = this.LIZ.LIZLLL;
                    c2298161Eqh = new C2298161Eqh(customMarkDownInfo2.LJJI, customMarkDownInfo2.LJJIIJ) { // from class: X.1Eqj
                        public static final String[] LIZJ = {"", "M", "MM", "MMM"};
                        public static final String[] LIZLLL = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
                        public static final String[] LJ = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
                        public static final String[] LJFF = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
                        public final ListMarginInfo LIZ;
                        public final ListStyle LIZIZ;

                        public static int LIZIZ(RenderProps renderProps) {
                            Object objLIZ = renderProps.LIZ(CoreProps.LIZJ, -1);
                            Intrinsics.checkNotNullExpressionValue(objLIZ, "props.get(CoreProps.LIST_ITEM_REAL_LEVEL, -1)");
                            int iIntValue6 = ((Number) objLIZ).intValue();
                            if (iIntValue6 != 0 && iIntValue6 != -1) {
                                return iIntValue6;
                            }
                            Integer numRequire = CoreProps.LIZIZ.require(renderProps);
                            Intrinsics.checkNotNullExpressionValue(numRequire, "BULLET_LIST_ITEM_LEVEL.require(props)");
                            return numRequire.intValue();
                        }

                        {
                            this.LIZ = listMarginInfo;
                            this.LIZIZ = listStyle;
                        }

                        @Override // X.C2298161Eqh, io.noties.markwon.SpanFactory
                        public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                            Object objValueOf;
                            Intrinsics.checkNotNullParameter(configuration, "configuration");
                            Intrinsics.checkNotNullParameter(props, "props");
                            ListStyle listStyle = this.LIZIZ;
                            if (listStyle == null) {
                                listStyle = new ListStyle(new C2298201Eql(), false);
                            }
                            int iLIZ2 = C2298161Eqh.LIZ(configuration, props, this.LIZ);
                            Boolean boolRequire = CoreProps.LJ.require(props);
                            Intrinsics.checkNotNullExpressionValue(boolRequire, "LIST_ITEM_REAL_SELF.require(props)");
                            boolean zBooleanValue3 = boolRequire.booleanValue();
                            if (CoreProps.ListItemType.BULLET == CoreProps.LIZ.require(props)) {
                                BulletListItemSpan2 bulletListItemSpan2 = new BulletListItemSpan2(configuration.theme(), this.LIZ, LIZIZ(props), iLIZ2, zBooleanValue3);
                                bulletListItemSpan2.i = listStyle.getSymbolStrategy();
                                return bulletListItemSpan2;
                            }
                            InterfaceC2298191Eqk symbolStrategy = listStyle.getSymbolStrategy();
                            LIZIZ(props);
                            OrderedSymbol orderedSymbolLIZ = symbolStrategy.LIZ();
                            Integer numRequire = CoreProps.LIZLLL.require(props);
                            Intrinsics.checkNotNullExpressionValue(numRequire, "ORDERED_LIST_ITEM_NUMBER.require(props)");
                            int iIntValue6 = numRequire.intValue();
                            int i2 = C2298211Eqm.LIZ[orderedSymbolLIZ.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        objValueOf = Integer.valueOf(iIntValue6);
                                    } else if (iIntValue6 == 0) {
                                        objValueOf = "";
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(LIZJ[iIntValue6 / 1000]);
                                        sb.append(LIZLLL[(iIntValue6 % 1000) / 100]);
                                        sb.append(LJ[(iIntValue6 % 100) / 10]);
                                        sb.append(LJFF[iIntValue6 % 10]);
                                        String strRelease = StringBuilderCache.release(sb);
                                        Locale locale = Locale.getDefault();
                                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                                        if (strRelease != null) {
                                            objValueOf = strRelease.toLowerCase(locale);
                                            Intrinsics.checkNotNullExpressionValue(objValueOf, "(this as java.lang.String).toLowerCase(locale)");
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                        }
                                    }
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    int iMax = Math.max(1, iIntValue6);
                                    while (iMax > 0) {
                                        int i3 = iMax - 1;
                                        sb2.insert(0, String.valueOf((char) ((i3 % 26) + 1 + 96)));
                                        iMax = i3 / 26;
                                    }
                                    objValueOf = sb2.toString();
                                    Intrinsics.checkNotNullExpressionValue(objValueOf, "stringBuilder.toString()");
                                }
                            } else {
                                objValueOf = Integer.valueOf(iIntValue6);
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(objValueOf);
                            sb3.append(". ");
                            String strRelease2 = StringBuilderCache.release(sb3);
                            MarkwonTheme markwonThemeTheme = configuration.theme();
                            Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "configuration.theme()");
                            return new OrderedListItemSpan2(markwonThemeTheme, this.LIZ, strRelease2, iLIZ2, zBooleanValue3);
                        }
                    };
                }
                builder.setFactory(ListItem.class, c2298161Eqh);
                CustomMarkDownInfo customMarkDownInfo3 = this.LIZ.LIZLLL;
                builder.setFactory(Heading.class, new SpanFactory(customMarkDownInfo3.LJIILJJIL, customMarkDownInfo3.LJJIII) { // from class: X.1EqK
                    public final int LIZ;
                    public final Integer LIZIZ;

                    {
                        this.LIZ = i;
                        this.LIZIZ = num;
                    }

                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        MarkwonTheme markwonThemeTheme = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "configuration.theme()");
                        Integer numRequire = CoreProps.LJFF.require(props);
                        Intrinsics.checkNotNullExpressionValue(numRequire, "HEADING_LEVEL.require(props)");
                        return new C2297611Epo(markwonThemeTheme, numRequire.intValue(), this.LIZ, this.LIZIZ) { // from class: X.1EqJ
                            public final int e;
                            public final int f;
                            public final Integer g;

                            @Override // X.C2297611Epo, android.text.style.LeadingMarginSpan
                            public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
                            }

                            @Override // X.C2297611Epo, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint tp) {
                                Intrinsics.checkNotNullParameter(tp, "tp");
                                LIZIZ(tp);
                            }

                            @Override // X.C2297611Epo, android.text.style.MetricAffectingSpan
                            public final void updateMeasureState(TextPaint p) {
                                Intrinsics.checkNotNullParameter(p, "p");
                                LIZIZ(p);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZIZ(android.text.TextPaint r3) {
                                /*
                                    r2 = this;
                                    int r0 = r2.e
                                    switch(r0) {
                                        case 1: goto L11;
                                        case 2: goto L22;
                                        case 3: goto L33;
                                        case 4: goto L33;
                                        case 5: goto L33;
                                        case 6: goto L33;
                                        default: goto L5;
                                    }
                                L5:
                                    java.lang.Integer r0 = r2.g
                                    if (r0 == 0) goto L10
                                    int r0 = r0.intValue()
                                    r3.setColor(r0)
                                L10:
                                    return
                                L11:
                                    kotlin.Lazy r0 = com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt.LJIILLIIL
                                    java.lang.Object r0 = r0.getValue()
                                    java.lang.Number r0 = (java.lang.Number) r0
                                    int r0 = r0.intValue()
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    goto L43
                                L22:
                                    kotlin.Lazy r0 = com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt.LJIILL
                                    java.lang.Object r0 = r0.getValue()
                                    java.lang.Number r0 = (java.lang.Number) r0
                                    int r0 = r0.intValue()
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    goto L43
                                L33:
                                    kotlin.Lazy r0 = com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt.LJIILIIL
                                    java.lang.Object r0 = r0.getValue()
                                    java.lang.Number r0 = (java.lang.Number) r0
                                    int r0 = r0.intValue()
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                L43:
                                    if (r0 == 0) goto L5
                                    int r1 = r0.intValue()
                                    r0 = 1
                                    r3.setFakeBoldText(r0)
                                    float r1 = (float) r1
                                    int r0 = r2.f
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    float r0 = X.C0XN2.LIZIZ(r0)
                                    float r1 = r1 + r0
                                    r3.setTextSize(r1)
                                    goto L5
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2297921EqJ.LIZIZ(android.text.TextPaint):void");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(markwonThemeTheme, i);
                                Intrinsics.checkNotNullParameter(markwonThemeTheme, "theme");
                                this.e = i;
                                this.f = i;
                                this.g = num;
                            }
                        };
                    }
                });
                CodeBlockConfig codeBlockConfig2 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig2 != null && (titleBgColor = codeBlockConfig2.getTitleBgColor()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28 = titleBgColor.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614ea);
                }
                CodeBlockConfig codeBlockConfig3 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig3 != null && (cornerRadius = codeBlockConfig3.getCornerRadius()) != null) {
                    fLIZIZ = cornerRadius.intValue();
                } else {
                    fLIZIZ = C0XN2.LIZIZ(12);
                }
                CodeBlockConfig codeBlockConfig4 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig4 != null) {
                    enableScroll = codeBlockConfig4.getEnableScroll();
                } else {
                    enableScroll = false;
                }
                CodeBlockConfig codeBlockConfig5 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig5 != null) {
                    enableLineNumber = codeBlockConfig5.getEnableLineNumber();
                } else {
                    enableLineNumber = false;
                }
                C2297361EpP c2297361EpP = new C2297361EpP(((Number) MarkdownDimensExtKt.LJJIJIL.getValue()).intValue(), MarkdownDimensExtKt.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614e6));
                int i2 = this.LIZ.LIZ.getResources().getDisplayMetrics().widthPixels;
                CodeBlockConfig codeBlockConfig6 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig6 != null && (lineNumberColor = codeBlockConfig6.getLineNumberColor()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29 = lineNumberColor.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614e6);
                }
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614e5);
                CodeBlockConfig codeBlockConfig7 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig7 != null && (blockBorderWidth = codeBlockConfig7.getBlockBorderWidth()) != null) {
                    fLIZIZ2 = blockBorderWidth.intValue();
                } else {
                    fLIZIZ2 = C0XN2.LIZIZ(Float.valueOf(0.5f));
                }
                CodeBlockConfig codeBlockConfig8 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig8 != null && (blockBorderColor = codeBlockConfig8.getBlockBorderColor()) != null) {
                    iIntValue5 = blockBorderColor.intValue();
                }
                CodeBlockConfig codeBlockConfig9 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig9 != null) {
                    enableBlockBackground = codeBlockConfig9.getEnableBlockBackground();
                } else {
                    enableBlockBackground = true;
                }
                builder.setFactory(FencedCodeBlock.class, new SpanFactory(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28, fLIZIZ, enableScroll, enableLineNumber, c2297361EpP, i2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210, fLIZIZ2, iIntValue5, enableBlockBackground) { // from class: X.1Eq7
                    public final int LIZ;
                    public final float LIZIZ;
                    public final boolean LIZJ;
                    public final boolean LIZLLL;
                    public final C2297361EpP LJ;
                    public final int LJFF;
                    public final int LJI;
                    public final int LJII;
                    public final float LJIIIIZZ;
                    public final int LJIIIZ;
                    public final boolean LJIIJ;

                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        if (this.LIZLLL) {
                            MarkwonTheme markwonThemeTheme = configuration.theme();
                            Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "configuration.theme()");
                            Integer num4 = (Integer) props.LIZIZ(C2297811Eq8.LIZ);
                            Integer num5 = (Integer) props.LIZIZ(C2297811Eq8.LIZIZ);
                            int i3 = this.LIZ;
                            float f4 = this.LIZIZ;
                            float f5 = this.LJIIIIZZ;
                            int i4 = this.LJIIIZ;
                            boolean z2 = this.LJIIJ;
                            C2297351EpO c2297351EpO = new C2297351EpO(this.LIZJ, (C2297571Epk) props.LIZIZ(C2297811Eq8.LIZJ), this.LJ, this.LJII);
                            Map mapEmptyMap = (Map) props.LIZIZ(C2297811Eq8.LJ);
                            if (mapEmptyMap == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            Integer num6 = (Integer) props.LIZIZ(C2297811Eq8.LIZLLL);
                            if (num6 == null) {
                                num6 = 0;
                            }
                            return new CodeBlockWithLineNumberScrollableSpan(markwonThemeTheme, new C2297371EpQ(num4, num5, i3, f4, f5, i4, z2, c2297351EpO, new C962980b3d(mapEmptyMap, num6.intValue(), this.LJI)), this.LJFF);
                        }
                        MarkwonTheme markwonThemeTheme2 = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme2, "configuration.theme()");
                        return new C2297381EpR(markwonThemeTheme2, new C2297371EpQ((Integer) props.LIZIZ(C2297811Eq8.LIZ), (Integer) props.LIZIZ(C2297811Eq8.LIZIZ), this.LIZ, this.LIZIZ, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, null, null));
                    }

                    {
                        Intrinsics.checkNotNullParameter(c2297361EpP, "scrollBarTheme");
                        this.LIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28;
                        this.LIZIZ = fLIZIZ;
                        this.LIZJ = enableScroll;
                        this.LIZLLL = enableLineNumber;
                        this.LJ = c2297361EpP;
                        this.LJFF = i2;
                        this.LJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29;
                        this.LJII = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210;
                        this.LJIIIIZZ = fLIZIZ2;
                        this.LJIIIZ = iIntValue5;
                        this.LJIIJ = enableBlockBackground;
                    }
                });
                builder.setFactory(TableTitle.class, new SpanFactory(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614ea), C0XN2.LIZIZ(8), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614eb)) { // from class: X.1Eqq
                    public final int LIZ;
                    public final float LIZIZ;
                    public final int LIZJ;

                    @Override // io.noties.markwon.SpanFactory
                    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
                        Intrinsics.checkNotNullParameter(configuration, "configuration");
                        Intrinsics.checkNotNullParameter(props, "props");
                        MarkwonTheme markwonThemeTheme = configuration.theme();
                        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "configuration.theme()");
                        return new C0XN1(markwonThemeTheme, this.LIZIZ, this.LIZ, (Integer) props.LIZIZ(C2298261Eqr.LIZ), this.LIZJ);
                    }

                    {
                        this.LIZ = i;
                        this.LIZIZ = f;
                        this.LIZJ = i;
                    }
                });
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public final void configureTheme(C2299521Est builder) {
                int i2;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29;
                int iLIZ2;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor211;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor212;
                int iLIZ3;
                int iIntValue3;
                int iIntValue4;
                boolean enableListInLooseListMargin;
                int iIntValue5;
                Integer num2;
                Integer num3;
                Integer num4;
                Integer num5;
                Integer blockMargin;
                Integer codeTextColor;
                Integer codeBlockTextColor;
                Integer blockBackgroundColor;
                Integer backgroundColor;
                Integer height;
                Integer bgColor;
                Intrinsics.checkNotNullParameter(builder, "builder");
                MarkwonStruct markwonStruct = this.LIZ;
                CustomMarkDownInfo customMarkDownInfo2 = markwonStruct.LIZLLL;
                Integer num6 = customMarkDownInfo2.LJI;
                if (num6 != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28 = num6.intValue();
                } else {
                    Context context2 = markwonStruct.LIZ;
                    if (customMarkDownInfo2.LJFF) {
                        i2 = R.color.__res_0x7f0602e1;
                    } else {
                        i2 = R.color.__res_0x7f0615e1;
                    }
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2);
                }
                builder.LIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor28;
                int iIntValue6 = 0;
                builder.LIZIZ = false;
                builder.LJIIJJI = 18;
                Float f4 = this.LIZ.LIZLLL.LJIILIIL;
                if (f4 != null) {
                    builder.LJIIIZ = f4.floatValue();
                }
                Float f5 = this.LIZ.LIZLLL.LJIIJJI;
                if (f5 != null) {
                    builder.LJIIIIZZ = f5.floatValue();
                }
                ThematicBreakConfig thematicBreakConfig = this.LIZ.LIZLLL.LJIJJLI;
                if (thematicBreakConfig != null && (bgColor = thematicBreakConfig.getBgColor()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29 = bgColor.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614ea);
                }
                builder.LJJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor29;
                ThematicBreakConfig thematicBreakConfig2 = this.LIZ.LIZLLL.LJIJJLI;
                if (thematicBreakConfig2 != null && (height = thematicBreakConfig2.getHeight()) != null) {
                    iLIZ2 = height.intValue();
                } else {
                    iLIZ2 = MarkdownDimensExtKt.LIZ();
                }
                builder.LJJI = iLIZ2;
                CodeBlockConfig codeBlockConfig2 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig2 != null && (backgroundColor = codeBlockConfig2.getBackgroundColor()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210 = backgroundColor.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614e9);
                }
                builder.LJIILJJIL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor210;
                CodeBlockConfig codeBlockConfig3 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig3 != null && (blockBackgroundColor = codeBlockConfig3.getBlockBackgroundColor()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor211 = blockBackgroundColor.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor211 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614e9);
                }
                builder.LJIILL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor211;
                CodeBlockConfig codeBlockConfig4 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig4 != null && (codeBlockTextColor = codeBlockConfig4.getCodeBlockTextColor()) != null) {
                    builder.LJIILIIL = codeBlockTextColor.intValue();
                }
                CodeBlockConfig codeBlockConfig5 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig5 != null && (codeTextColor = codeBlockConfig5.getCodeTextColor()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor212 = codeTextColor.intValue();
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor212 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZ, R.color.__res_0x7f0614e5);
                }
                builder.LJIIL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor212;
                CodeBlockConfig codeBlockConfig6 = this.LIZ.LIZLLL.LJIL;
                if (codeBlockConfig6 != null && (blockMargin = codeBlockConfig6.getBlockMargin()) != null) {
                    iLIZ3 = blockMargin.intValue();
                } else {
                    iLIZ3 = C0XN2.LIZ(16);
                }
                builder.LJIILLIIL = iLIZ3;
                BlockQuoteConfig blockQuoteConfig = this.LIZ.LIZLLL.LJIJJ;
                if (blockQuoteConfig != null && (num5 = blockQuoteConfig.LIZIZ) != null) {
                    iIntValue3 = num5.intValue();
                } else {
                    iIntValue3 = 0;
                }
                builder.LJ = iIntValue3;
                BlockQuoteConfig blockQuoteConfig2 = this.LIZ.LIZLLL.LJIJJ;
                if (blockQuoteConfig2 != null && (num4 = blockQuoteConfig2.LIZ) != null) {
                    iIntValue4 = num4.intValue();
                } else {
                    iIntValue4 = 0;
                }
                builder.LIZLLL = iIntValue4;
                CustomMarkDownInfo customMarkDownInfo3 = this.LIZ.LIZLLL;
                int i3 = customMarkDownInfo3.LJIIJ;
                if (i3 != 0) {
                    builder.LJFF = i3;
                }
                ListStyle listStyle = customMarkDownInfo3.LJJIIJ;
                if (listStyle != null) {
                    enableListInLooseListMargin = listStyle.getEnableListInLooseListMargin();
                } else {
                    enableListInLooseListMargin = false;
                }
                builder.LJJII = !enableListInLooseListMargin;
                ListConfig listConfig = this.LIZ.LIZLLL.LJJII;
                if (listConfig != null && (num3 = listConfig.LIZ) != null) {
                    iIntValue5 = num3.intValue();
                } else {
                    iIntValue5 = 0;
                }
                builder.LJII = iIntValue5;
                ListConfig listConfig2 = this.LIZ.LIZLLL.LJJII;
                if (listConfig2 != null && (num2 = listConfig2.LIZIZ) != null) {
                    iIntValue6 = num2.intValue();
                }
                builder.LJI = iIntValue6;
            }

            @Override // io.noties.markwon.AbstractMarkwonPlugin
            public final void afterRender(Node node, InterfaceC2299621Et3 visitor) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                boolean z2 = this.LIZ.LIZJ;
                MarkwonTheme markwonThemeTheme = visitor.LJJIIZI().theme();
                Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "visitor.configuration().theme()");
                float f4 = markwonThemeTheme.LJIIIIZZ;
                if (f4 == 1.0f && markwonThemeTheme.LJIIIZ == 1.0f) {
                    return;
                }
                visitor.LJI(0, new C0XJF(f4, markwonThemeTheme.LJIIIZ, z2) { // from class: X.0XJC
                    public final float c;
                    public final float d;
                    public final boolean e;

                    {
                        super(f4, f);
                        this.c = f4;
                        this.d = f;
                        this.e = z2;
                    }

                    @Override // X.C0XJF, android.text.style.LineHeightSpan.WithDensity
                    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
                        float f5;
                        ReplacementSpan[] replacementSpanArr;
                        if (textPaint == null || fontMetricsInt == null || charSequence == null) {
                            return;
                        }
                        Paint.FontMetricsInt fontMetricsInt2 = textPaint.getFontMetricsInt();
                        if (fontMetricsInt2.descent - fontMetricsInt2.ascent <= 0) {
                            return;
                        }
                        if ((charSequence instanceof Spanned) && (replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence).getSpans(i2, i3, ReplacementSpan.class)) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (ReplacementSpan replacementSpan : replacementSpanArr) {
                                if (!(replacementSpan instanceof NormalLineHeight)) {
                                    arrayList.add(replacementSpan);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                return;
                            }
                        }
                        if (C0XJF.LIZ(charSequence.subSequence(i2, i3)) && (!this.e || charSequence.length() != i3 - 1)) {
                            f5 = this.c;
                        } else {
                            f5 = this.d;
                        }
                        fontMetricsInt.ascent = Math.round(fontMetricsInt2.ascent * f5);
                        fontMetricsInt.descent = Math.round(fontMetricsInt2.descent * f5);
                        fontMetricsInt.top = Math.round(fontMetricsInt2.top * f5);
                        fontMetricsInt.bottom = Math.round(fontMetricsInt2.bottom * f5);
                    }
                });
            }
        });
        List<AbstractMarkwonPlugin> list = this.LIZLLL.LJJIFFI;
        if (list != null) {
            for (Object obj : list) {
                obj.getClass();
                ((ArrayList) c2299581Esz.LIZIZ).add(obj);
            }
        }
        C2299801EtL c2299801EtLLIZ = c2299581Esz.LIZ();
        Intrinsics.checkNotNullExpressionValue(c2299801EtLLIZ, "builderNoCore(context)\n …       }\n        .build()");
        this.LJIIL = c2299801EtLLIZ;
    }
}
