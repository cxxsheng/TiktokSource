package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.module;

import X.C1203960hKJ;
import X.C1204980hLx;
import X.C1206280hO3;
import X.C1206320hO7;
import X.C896590Yze;
import X.C896600Yzf;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryDisplayPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryImagePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryImageStatePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QuerySelectIconPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class AiQueryRootModule extends BaseAiCardModule {
    public final C896600Yzf a;
    public final Lazy b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiQueryRootModule";
    }

    public final C1206280hO3 LJIIZILJ() {
        return (C1206280hO3) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C896590Yze c896590Yze;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (SearchTool.LJIIJJI() && C1203960hKJ.LIZJ) {
            qGroupPresenter2.add(new C1204980hLx());
        }
        qGroupPresenter2.add(new QueryImageStatePresenter());
        qGroupPresenter2.add(new QueryImagePresenter(LJIIZILJ().b));
        qGroupPresenter2.add(new QuerySelectIconPresenter(LJIIZILJ().c));
        final C1206320hO7 c1206320hO7 = LJIIZILJ().d;
        qGroupPresenter2.add(new BaseQueryCardPresenter(c1206320hO7) { // from class: X.0hO5
            public final C1206320hO7 g;
            public View h;
            public RichTextSpanInterceptNoTextView i;
            public ImageView j;
            public final C1206390hOE k = new OnBreakPointChangeListener() { // from class: X.0hOE
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    getClass();
                }
            };
            public SearchAiQueryData l;

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0hOE] */
            {
                this.g = c1206320hO7;
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
            public final void Y(QueryBindingStateViewModel.BindStat state) {
                String query;
                String query2;
                AiQueryCardState aiQueryCardState;
                AiQueryBubbleInfo bubbleInfo;
                SearchAiQueryData searchAiQueryData;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1206110hNm.LIZ[state.ordinal()];
                if (i != 1) {
                    String query3 = null;
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4 && (searchAiQueryData = this.l) != null) {
                                Z(searchAiQueryData, getQContext().context(), this.i);
                                return;
                            }
                            return;
                        }
                        QueryBindingStateViewModel queryBindingStateViewModelW = W();
                        if (queryBindingStateViewModelW == null || (aiQueryCardState = queryBindingStateViewModelW.b) == null) {
                            aiQueryCardState = AiQueryCardState.LOADING;
                        }
                        SearchAiQueryData searchAiQueryData2 = this.l;
                        if (searchAiQueryData2 != null && (bubbleInfo = searchAiQueryData2.getBubbleInfo()) != null) {
                            query3 = bubbleInfo.getQuery();
                        }
                        if (!StringExtKt.isNotNullOrEmpty(query3)) {
                            return;
                        }
                        if (aiQueryCardState == AiQueryCardState.ERROR) {
                            ImageView imageView = this.j;
                            if (imageView == null) {
                                return;
                            }
                            imageView.setVisibility(0);
                            return;
                        }
                        ImageView imageView2 = this.j;
                        if (imageView2 == null) {
                            return;
                        }
                        imageView2.setVisibility(8);
                        return;
                    }
                    View view = getView();
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w2__res_0x7f0a96b8);
                    this.i = (RichTextSpanInterceptNoTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.abj);
                    this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.abd);
                    if (view.getLayoutParams() != null) {
                        view.getLayoutParams().width = -1;
                        view.getLayoutParams().height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
                    }
                    ImageView imageView3 = this.j;
                    if (imageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS43S0100000_6(this, 573));
                    }
                    SearchAiQueryData searchAiQueryDataU = U();
                    if (searchAiQueryDataU == null) {
                        return;
                    }
                    AiQueryBubbleInfo bubbleInfo2 = searchAiQueryDataU.getBubbleInfo();
                    if (bubbleInfo2 != null && (query = bubbleInfo2.getQuery()) != null && query.length() != 0) {
                        this.l = searchAiQueryDataU;
                        if (SearchAiFoldAndPadUtils.LIZIZ() || SearchAiFoldAndPadUtils.LIZJ()) {
                            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                            C1206390hOE c1206390hOE = this.k;
                            duxWindowAdaptManager.getClass();
                            DuxWindowAdaptManager.LIZJ(c1206390hOE);
                        }
                        View view2 = this.h;
                        if (view2 != null) {
                            ViewExtensionsKt.LJIIIIZZ(view2);
                        }
                        ImageView imageView4 = this.j;
                        if (imageView4 != null) {
                            ViewExtensionsKt.makeGone(imageView4);
                        }
                        Context context = getQContext().context();
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.i;
                        Intrinsics.checkNotNull(richTextSpanInterceptNoTextView);
                        String strZ = Z(searchAiQueryDataU, context, richTextSpanInterceptNoTextView);
                        if (StringExtKt.isNotNullOrEmpty(strZ)) {
                            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.i;
                            if (richTextSpanInterceptNoTextView2 == null) {
                                return;
                            }
                            richTextSpanInterceptNoTextView2.setText(strZ);
                            return;
                        }
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.i;
                        if (richTextSpanInterceptNoTextView3 == null) {
                            return;
                        }
                        AiQueryBubbleInfo bubbleInfo3 = searchAiQueryDataU.getBubbleInfo();
                        if (bubbleInfo3 == null || (query2 = bubbleInfo3.getQuery()) == null) {
                            query2 = "";
                        }
                        richTextSpanInterceptNoTextView3.setText(query2);
                        return;
                    }
                    View view3 = this.h;
                    if (view3 == null) {
                        return;
                    }
                    ViewExtensionsKt.makeGone(view3);
                    return;
                }
                DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
                C1206390hOE c1206390hOE2 = this.k;
                duxWindowAdaptManager2.getClass();
                DuxWindowAdaptManager.LJIJI(c1206390hOE2);
            }

            public final String Z(SearchAiQueryData searchAiQueryData, Context context, RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView) {
                C1206320hO7 c1206320hO72;
                C1206340hO9 c1206340hO9;
                String query;
                if (richTextSpanInterceptNoTextView != null && (c1206320hO72 = this.g) != null && (c1206340hO9 = c1206320hO72.LIZ) != null) {
                    TextPaint paint = richTextSpanInterceptNoTextView.getPaint();
                    int width = richTextSpanInterceptNoTextView.getWidth();
                    int maxLines = richTextSpanInterceptNoTextView.getMaxLines();
                    if (width == 0) {
                        width = ScreenUtils.INSTANCE.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    AiQueryBubbleInfo bubbleInfo = searchAiQueryData.getBubbleInfo();
                    if (bubbleInfo == null || (query = bubbleInfo.getQuery()) == null) {
                        query = "";
                    }
                    if (new StaticLayout(query, paint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() > 1) {
                        TextPaint textPaint = new TextPaint();
                        textPaint.setTextSize(TypedValue.applyDimension(1, c1206340hO9.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        StaticLayout staticLayout = new StaticLayout(query, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        if (staticLayout.getLineCount() > 1) {
                            richTextSpanInterceptNoTextView.setTextSize(1, c1206340hO9.LIZIZ);
                            richTextSpanInterceptNoTextView.setLineSpacing(c1206340hO9.LIZJ, 1.0f);
                            if (staticLayout.getLineCount() > richTextSpanInterceptNoTextView.getMaxLines()) {
                                float fApplyDimension = TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                                int i = maxLines - 1;
                                int lineStart = staticLayout.getLineStart(i);
                                int lineEnd = staticLayout.getLineEnd(i);
                                CharSequence charSequenceSubSequence = query.subSequence(0, lineStart);
                                CharSequence charSequenceEllipsize = TextUtils.ellipsize(query.subSequence(lineStart, lineEnd), textPaint, width - fApplyDimension, richTextSpanInterceptNoTextView.getEllipsize());
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((Object) charSequenceSubSequence);
                                sb.append((Object) charSequenceEllipsize);
                                return StringBuilderCache.release(sb);
                            }
                        } else {
                            richTextSpanInterceptNoTextView.setTextSize(1, c1206340hO9.LIZ);
                            return null;
                        }
                    } else {
                        richTextSpanInterceptNoTextView.setTextSize(1, c1206340hO9.LIZ);
                    }
                }
                return null;
            }
        });
        final C1206320hO7 c1206320hO72 = LJIIZILJ().d;
        qGroupPresenter2.add(new BaseQueryCardPresenter(c1206320hO72) { // from class: X.0hO6
            public final C1206320hO7 g;
            public RichTextSpanInterceptNoTextView h;
            public DispatchTouchEventFrameLayout i;

            {
                this.g = c1206320hO72;
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
            public final void Y(QueryBindingStateViewModel.BindStat data) {
                Integer num;
                Integer num2;
                Intrinsics.checkNotNullParameter(data, "data");
                if (C1206330hO8.LIZ[data.ordinal()] == 1) {
                    C1206320hO7 c1206320hO73 = this.g;
                    if (c1206320hO73 != null && (num2 = c1206320hO73.LIZLLL) != null) {
                        int iIntValue = num2.intValue();
                        if (this.i == null) {
                            DispatchTouchEventFrameLayout dispatchTouchEventFrameLayout = (DispatchTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abc);
                            this.i = dispatchTouchEventFrameLayout;
                            if (dispatchTouchEventFrameLayout != null) {
                                dispatchTouchEventFrameLayout.setBackgroundResource(iIntValue);
                            }
                        }
                    }
                    C1206320hO7 c1206320hO74 = this.g;
                    if (c1206320hO74 != null && (num = c1206320hO74.LJ) != null) {
                        num.intValue();
                        if (this.h == null) {
                            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = (RichTextSpanInterceptNoTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abj);
                            this.h = richTextSpanInterceptNoTextView;
                            if (richTextSpanInterceptNoTextView != null) {
                                richTextSpanInterceptNoTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.TextPrimary));
                            }
                            if (C331601Ah.LIZ) {
                                if (Build.VERSION.SDK_INT >= 28) {
                                    RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.h;
                                    if (richTextSpanInterceptNoTextView2 != null) {
                                        richTextSpanInterceptNoTextView2.setTypeface(Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false));
                                        return;
                                    }
                                    return;
                                }
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.h;
                                if (richTextSpanInterceptNoTextView3 == null) {
                                    return;
                                }
                                richTextSpanInterceptNoTextView3.setTypeface(Typeface.defaultFromStyle(1));
                            }
                        }
                    }
                }
            }
        });
        qGroupPresenter2.add(new QueryClickAndLongPressPresenter(LJIIZILJ().d));
        boolean zBooleanValue = ((Boolean) this.b.getValue()).booleanValue();
        C896600Yzf c896600Yzf = this.a;
        if (c896600Yzf != null) {
            c896590Yze = c896600Yzf.LIZ;
        } else {
            c896590Yze = null;
        }
        qGroupPresenter2.add(new QueryDisplayPresenter(zBooleanValue, c896590Yze));
        return qGroupPresenter2;
    }

    public AiQueryRootModule(C896600Yzf c896600Yzf) {
        super(0, 3);
        this.a = c896600Yzf;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 620));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 619));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        C896590Yze c896590Yze;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ().a, viewGroup, false);
        C896600Yzf c896600Yzf = this.a;
        if (c896600Yzf != null && (c896590Yze = c896600Yzf.LIZ) != null && (num = c896590Yze.LJFF) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, num.intValue()));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
