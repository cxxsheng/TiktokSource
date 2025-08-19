package kotlin.jvm.internal;

import X.C1096570eX6;
import X.C1919130zvo;
import X.C2222991Bsk;
import X.C2223141Bsz;
import X.InterfaceC2222981Bsj;
import X.RunnableC2222861BsX;
import android.graphics.Typeface;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.Composer;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.parser.Raw2HtmlParser;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttreader.tthtmlparser.dyreader.ILayoutCallback;
import com.ttreader.tthtmlparser.dyreader.IResourceCallback;
import com.ttreader.tthtmlparser.dyreader.Range;
import com.ttreader.tthtmlparser.dyreader.TTEpubChapter;
import com.ttreader.tthtmlparser.dyreader.TTEpubDefinition;
import com.ttreader.tthtmlparser.dyreader.TTEpubLayoutConfig;
import com.ttreader.tthtmlparser.dyreader.TTEpubLayoutManager;
import com.ttreader.tthtmlparser.dyreader.TTEpubPageData;
import com.ttreader.tthtmlparser.dyreader.TTEpubParagraphElement;
import com.ttreader.tttext.dyreader.TTTextDefinition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public class ALambdaS73S0200100_47 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0200100_47 aLambdaS73S0200100_47) {
        Integer num = ((Composer) aLambdaS73S0200100_47.l1).LIZLLL;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
        }
        ((RunnableC2222861BsX) aLambdaS73S0200100_47.l0).e.onFailed(12);
        if (ReaderSettingsHelper.LIZIZ()) {
            long j = aLambdaS73S0200100_47.j2 - ((RunnableC2222861BsX) aLambdaS73S0200100_47.l0).f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            RunnableC2222861BsX runnableC2222861BsX = (RunnableC2222861BsX) aLambdaS73S0200100_47.l0;
            long j2 = jCurrentTimeMillis - runnableC2222861BsX.f;
            BdpAppContext bdpAppContext = ((Composer) aLambdaS73S0200100_47.l1).LIZ;
            int length = runnableC2222861BsX.b.LIZJ.length();
            RunnableC2222861BsX runnableC2222861BsX2 = (RunnableC2222861BsX) aLambdaS73S0200100_47.l0;
            String str = runnableC2222861BsX2.a;
            Chapter chapter = runnableC2222861BsX2.b;
            ReaderEventUtil.LIZ(length, j2, str, chapter.LIZ, chapter.LIZLLL.LIZIZ, "fail", j, bdpAppContext);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0200100_47 aLambdaS73S0200100_47) {
        String strSubstring;
        float f;
        final Composer composer = (Composer) aLambdaS73S0200100_47.l1;
        RunnableC2222861BsX runnableC2222861BsX = (RunnableC2222861BsX) aLambdaS73S0200100_47.l0;
        final String str = runnableC2222861BsX.a;
        final Chapter chapter = runnableC2222861BsX.b;
        final List<C1096570eX6> list = runnableC2222861BsX.c;
        final C1919130zvo c1919130zvo = runnableC2222861BsX.d;
        final C2222991Bsk c2222991BskLIZJ = runnableC2222861BsX.e.LIZJ(new InterfaceC2222981Bsj() { // from class: X.1Bsm
            @Override // X.InterfaceC2222981Bsj
            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void onFailed(int i) {
                composer.LIZJ();
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZIZ(C2222501Brx composedResult, boolean z) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                composer.LIZJ();
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }
        });
        final long j = ((RunnableC2222861BsX) aLambdaS73S0200100_47.l0).f;
        final long j2 = aLambdaS73S0200100_47.j2;
        composer.getClass();
        if (chapter.LJ == Chapter.LockState.FREE_WORDS_LOCK) {
            int iCoerceAtLeast = chapter.LJFF + RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(29.0f - (composer.LIZIZ.LIZLLL * 0.2f)), 0);
            if (iCoerceAtLeast > chapter.LIZJ.length()) {
                strSubstring = chapter.LIZJ;
            } else {
                strSubstring = chapter.LIZJ.substring(0, iCoerceAtLeast);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("freewords, unlocked=");
            sb.append(chapter.LJ);
            sb.append(", freeWords=");
            sb.append(chapter.LJFF);
            sb.append(", contentLength=");
            sb.append(chapter.LIZJ.length());
            sb.append(", finalLength=");
            sb.append(strSubstring.length());
            BdpLogger.i("Composer", StringBuilderCache.release(sb));
        } else {
            strSubstring = chapter.LIZJ;
        }
        String str2 = chapter.LIZIZ;
        if (!(!StringsKt__StringsKt.isBlank(str2))) {
            str2 = null;
        }
        final String strLIZ = Raw2HtmlParser.LIZ(strSubstring, str2, list);
        TTEpubLayoutManager tTEpubLayoutManager = new TTEpubLayoutManager(new IResourceCallback() { // from class: X.1Bt4
            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ InterfaceC2223171Bt2 FetchFootnoteInfo(String str3, String str4) {
                return IResourceCallback.CC.$default$FetchFootnoteInfo(this, str3, str4);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ C2223231Bt8 FetchImgSize(String str3, String str4, TTEpubDefinition.ResourceAttributes resourceAttributes) {
                return IResourceCallback.CC.$default$FetchImgSize(this, str3, str4, resourceAttributes);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ InterfaceC2223161Bt1 FetchInlineAd(String str3, Map map, int i, int i2) {
                return IResourceCallback.CC.$default$FetchInlineAd(this, str3, map, i, i2);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ InterfaceC2223151Bt0 FetchLinkInfo(String str3) {
                return IResourceCallback.CC.$default$FetchLinkInfo(this, str3);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final byte[] FetchResourceData(String str3, String str4, TTEpubDefinition.ResourceType resourceType) {
                return null;
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ void NotifyParagraphElement(TTEpubParagraphElement tTEpubParagraphElement) {
                IResourceCallback.CC.$default$NotifyParagraphElement(this, tTEpubParagraphElement);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ void OnParseStart() {
                IResourceCallback.CC.$default$OnParseStart(this);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ void OnParserFinished() {
                IResourceCallback.CC.$default$OnParserFinished(this);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ void ReportParserErrorMsgs(ArrayList arrayList) {
                IResourceCallback.CC.$default$ReportParserErrorMsgs(this, arrayList);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final /* synthetic */ void onCallbackError(Exception exc) {
                IResourceCallback.CC.$default$onCallbackError(this, exc);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final C2223201Bt5 FetchFont(C2223241Bt9[] c2223241Bt9Arr, TTTextDefinition.FontWeight fontWeight, TTTextDefinition.FontStyle fontStyle) {
                C2223201Bt5 c2223201Bt5 = new C2223201Bt5();
                c2223201Bt5.LIZ = Typeface.DEFAULT;
                TTTextDefinition.FontWeight fontWeight2 = TTTextDefinition.FontWeight.kNormal_400;
                c2223201Bt5.LIZIZ = fontWeight2;
                c2223201Bt5.LIZJ = TTTextDefinition.FontStyle.kNormal;
                Intrinsics.checkNotNull(fontWeight);
                if (fontWeight.ordinal() > fontWeight2.ordinal()) {
                    c2223201Bt5.LIZ = Typeface.DEFAULT_BOLD;
                    c2223201Bt5.LIZIZ = TTTextDefinition.FontWeight.kBold_700;
                }
                return c2223201Bt5;
            }

            @Override // com.ttreader.tthtmlparser.dyreader.IResourceCallback
            public final InterfaceC2223161Bt1 FetchRunDelegate(String str3, String str4, TTEpubDefinition.ResourceAttributes resourceAttributes, C2223231Bt8 c2223231Bt8) {
                Object next;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FetchRunDelegate: ");
                sb2.append(str3);
                sb2.append(", ");
                sb2.append(str4);
                sb2.append(", ");
                sb2.append(resourceAttributes);
                BdpLogger.d("Composer", StringBuilderCache.release(sb2));
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1096570eX6) next).LIZ, str3)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1096570eX6 c1096570eX6 = (C1096570eX6) next;
                if (c1096570eX6 == null) {
                    return null;
                }
                return new C2223061Bsr(c1096570eX6, composer.LIZIZ.LJJIL);
            }
        }, new ILayoutCallback() { // from class: X.1BsS
            public TTEpubChapter LIZ;
            public boolean LIZIZ;
            public boolean LIZJ;

            @Override // com.ttreader.tthtmlparser.dyreader.ILayoutCallback
            public final /* synthetic */ void OnLineLayout(int i, int i2, boolean z, float f2) {
                ILayoutCallback.CC.$default$OnLineLayout(this, i, i2, z, f2);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.ILayoutCallback
            public final /* synthetic */ void OnRelayout() {
                ILayoutCallback.CC.$default$OnRelayout(this);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.ILayoutCallback
            public final /* synthetic */ void OnRelayoutFinished() {
                ILayoutCallback.CC.$default$OnRelayoutFinished(this);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.ILayoutCallback
            public final void OnLayoutFinished() {
                boolean z;
                ILayoutCallback.CC.$default$OnLayoutFinished(this);
                if (c1919130zvo.LIZ != null && !this.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZJ = true;
                if (ReaderSettingsHelper.LIZIZ()) {
                    long j3 = j2 - j;
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    BdpAppContext bdpAppContext = composer.LIZ;
                    int length = strLIZ.length();
                    String str3 = str;
                    Chapter chapter2 = chapter;
                    ReaderEventUtil.LIZ(length, jCurrentTimeMillis, str3, chapter2.LIZ, chapter2.LIZLLL.LIZIZ, "success", j3, bdpAppContext);
                }
                if (this.LIZIZ) {
                    return;
                }
                this.LIZIZ = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ttText OnLayoutFinished: ");
                sb2.append(chapter.LIZ);
                sb2.append(" at ");
                sb2.append(System.currentTimeMillis());
                BdpLogger.i("Composer", StringBuilderCache.release(sb2));
                TTEpubChapter tTEpubChapter = this.LIZ;
                if (tTEpubChapter == null) {
                    c2222991BskLIZJ.onFailed(5);
                    return;
                }
                Composer composer2 = composer;
                Chapter chapter3 = chapter;
                Intrinsics.checkNotNull(tTEpubChapter);
                c2222991BskLIZJ.LIZIZ(composer2.LIZ(chapter3, tTEpubChapter), z);
            }

            @Override // com.ttreader.tthtmlparser.dyreader.ILayoutCallback
            public final void OnChapterCreated(TTEpubChapter tTEpubChapter) {
                this.LIZ = tTEpubChapter;
            }

            @Override // com.ttreader.tthtmlparser.dyreader.ILayoutCallback
            public final boolean OnPageLayout(int i, boolean z) {
                TTEpubChapter tTEpubChapter;
                TTEpubPageData tTEpubPageDataPageData;
                Range range;
                IntRange intRangeLIZ;
                if (c1919130zvo.LIZ != null && !this.LIZJ && !z && (tTEpubChapter = this.LIZ) != null && (tTEpubPageDataPageData = tTEpubChapter.PageData(i)) != null && (range = tTEpubPageDataPageData.range) != null && (intRangeLIZ = C2222471Bru.LIZ(range)) != null && intRangeLIZ.contains(c1919130zvo.LIZ.intValue())) {
                    Composer composer2 = composer;
                    Chapter chapter2 = chapter;
                    TTEpubChapter tTEpubChapter2 = this.LIZ;
                    Intrinsics.checkNotNull(tTEpubChapter2);
                    C2222501Brx c2222501BrxLIZ = composer2.LIZ(chapter2, tTEpubChapter2);
                    this.LIZJ = true;
                    c2222991BskLIZJ.LIZ(c1919130zvo.LIZ.intValue(), i, c2222501BrxLIZ);
                }
                return true;
            }
        });
        C2223141Bsz c2223141Bsz = composer.LIZIZ;
        String str3 = chapter.LIZ;
        TTEpubLayoutConfig tTEpubLayoutConfig = new TTEpubLayoutConfig();
        float f2 = c2223141Bsz.LJJIL;
        tTEpubLayoutConfig.width = f2;
        float f3 = c2223141Bsz.LJJIZ;
        tTEpubLayoutConfig.height = f3;
        tTEpubLayoutConfig.dpi = c2223141Bsz.LIZJ.densityDpi;
        tTEpubLayoutConfig.textColor = 0;
        tTEpubLayoutConfig.defaultCss = "h1 { font-weight: 700;}";
        tTEpubLayoutConfig.preferCss = "";
        tTEpubLayoutConfig.autoFirstLineIndent = c2223141Bsz.LJJIIZ;
        tTEpubLayoutConfig.titleFontSize = c2223141Bsz.LJI;
        tTEpubLayoutConfig.textFontSize = c2223141Bsz.LIZLLL;
        tTEpubLayoutConfig.textAlignment = TTEpubLayoutConfig.Alignment.kJustify;
        tTEpubLayoutConfig.chapterID = str3;
        tTEpubLayoutConfig.textFont = Typeface.DEFAULT;
        tTEpubLayoutConfig.lineSpace = c2223141Bsz.LJ;
        tTEpubLayoutConfig.paragraphSpace = c2223141Bsz.LJII;
        tTEpubLayoutConfig.titleBeforeOffset = c2223141Bsz.LJJIJ;
        tTEpubLayoutConfig.titleAfterOffset = c2223141Bsz.LJJIJIIJI;
        tTEpubLayoutConfig.enableHyphenate = c2223141Bsz.LJJIJIIJIL;
        tTEpubLayoutConfig.continuousLayout = false;
        tTEpubLayoutConfig.punctuation_compress_ = true;
        tTEpubLayoutConfig.inline_punctuation_compress_ = TTTextDefinition.InlinePunctuationCompressType.kConditional;
        tTEpubLayoutConfig.punctuation_compress_rate_ = 0.5f;
        tTEpubLayoutConfig.font_px_to_em_scale = 23.0f;
        tTEpubLayoutConfig.font_size_limit_em = 1.5f;
        tTEpubLayoutConfig.clearImageIndent = true;
        tTEpubLayoutConfig.screenWidth = f2;
        tTEpubLayoutConfig.screenHeight = f3;
        tTEpubLayoutConfig.constraintImageSize = true;
        tTEpubLayoutConfig.darkTheme = false;
        tTEpubLayoutConfig.hideFanqieTypeImageNode = true;
        if (Intrinsics.areEqual(chapter.LIZLLL.LIZIZ, "volume") && (!StringsKt__StringsKt.isBlank(chapter.LJI))) {
            f = composer.LIZIZ.LJIILL;
        } else {
            f = composer.LIZIZ.LJJIIZI;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ttText onLayoutStart: ");
        sb2.append(chapter.LIZ);
        sb2.append(" at ");
        sb2.append(System.currentTimeMillis());
        sb2.append(", firstPageTopOffset: ");
        sb2.append(f);
        BdpLogger.i("Composer", StringBuilderCache.release(sb2));
        tTEpubLayoutManager.parserAndLayoutChapter(strLIZ, tTEpubLayoutConfig, f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0200100_47(Composer composer, RunnableC2222861BsX runnableC2222861BsX, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = composer;
        this.l0 = runnableC2222861BsX;
        this.j2 = j;
    }
}
