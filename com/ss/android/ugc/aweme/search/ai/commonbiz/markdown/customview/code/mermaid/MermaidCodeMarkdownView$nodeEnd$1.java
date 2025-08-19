package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid;

import X.C320070CZu;
import X.C851810XMy;
import X.C851820XMz;
import X.ViewTreeObserverOnGlobalLayoutListenerC1098604Bh;
import Y.ACListenerS57S0100000_20;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidCodeMarkdownView;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.switchbtn.CommonSwitchTextButton;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidCodeMarkdownView$nodeEnd$1", f = "MermaidCodeMarkdownView.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class MermaidCodeMarkdownView$nodeEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MermaidCodeMarkdownView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MermaidCodeMarkdownView$nodeEnd$1(MermaidCodeMarkdownView mermaidCodeMarkdownView, Continuation<? super MermaidCodeMarkdownView$nodeEnd$1> continuation) {
        super(2, continuation);
        this.this$0 = mermaidCodeMarkdownView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MermaidCodeMarkdownView$nodeEnd$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SpannableStringBuilder markdown;
        InnerScrollView innerScrollView;
        String strLIZ;
        ViewGroup viewGroup;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MermaidCodeMarkdownView mermaidCodeMarkdownView = this.this$0;
            MermaidImagePresenter mermaidImagePresenter = mermaidCodeMarkdownView.LJIIIZ;
            MarkdownContent markdownContent = mermaidCodeMarkdownView.LIZJ.getMarkdownContent();
            if (markdownContent != null) {
                markdown = markdownContent.getMarkdown();
            } else {
                markdown = null;
            }
            String strValueOf = String.valueOf(markdown);
            this.label = 1;
            obj = mermaidImagePresenter.LIZ(strValueOf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C320070CZu c320070CZu = (C320070CZu) obj;
        MermaidCodeMarkdownView mermaidCodeMarkdownView2 = this.this$0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(mermaidCodeMarkdownView2.LIZ), R.layout.__res_0x7f0d0218, mermaidCodeMarkdownView2.LIZIZ, false);
        mermaidCodeMarkdownView2.LIZIZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
        CommonSwitchTextButton commonSwitchTextButton = (CommonSwitchTextButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._r_res_0x7f0a0663);
        commonSwitchTextButton.setConfig(new C851820XMz(CollectionsKt__CollectionsKt.mutableListOf(new C851810XMy(0, "图片", false, 28), new C851810XMy(1, "代码", true, 24)), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        mermaidCodeMarkdownView2.LJI = commonSwitchTextButton;
        mermaidCodeMarkdownView2.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._p_res_0x7f0a0661);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(mermaidCodeMarkdownView2.LIZ), R.layout.__res_0x7f0d0217, mermaidCodeMarkdownView2.LIZIZ, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 instanceof InnerScrollView) {
            innerScrollView = (InnerScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        } else {
            innerScrollView = null;
        }
        if (innerScrollView != null) {
            mermaidCodeMarkdownView2.LJFF = innerScrollView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mermaidCodeMarkdownView2.LIZ());
            layoutParams.topMargin = MermaidCodeMarkdownView.LJIILLIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(innerScrollView, layoutParams);
            innerScrollView.setBackground((Drawable) mermaidCodeMarkdownView2.LJIIL.getValue());
            TextView textViewAsTextView = mermaidCodeMarkdownView2.LIZJ.asTextView();
            ViewParent parent = textViewAsTextView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, textViewAsTextView);
            }
            innerScrollView.addView(mermaidCodeMarkdownView2.LIZJ.asTextView());
        }
        mermaidCodeMarkdownView2.LIZIZ.addView(mermaidCodeMarkdownView2.LJFF);
        mermaidCodeMarkdownView2.LIZJ.asTextView().setBackground(null);
        SmartImageView smartImageView = new SmartImageView(mermaidCodeMarkdownView2.LIZ);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, mermaidCodeMarkdownView2.LIZ());
        layoutParams2.topMargin = MermaidCodeMarkdownView.LJIILLIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
        smartImageView.setBackground((Drawable) mermaidCodeMarkdownView2.LJIIL.getValue());
        float f = 4;
        smartImageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        smartImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        smartImageView.setVisibility(8);
        mermaidCodeMarkdownView2.LJII = smartImageView;
        mermaidCodeMarkdownView2.LIZIZ.addView(smartImageView);
        CommonSwitchTextButton commonSwitchTextButton2 = mermaidCodeMarkdownView2.LJI;
        if (commonSwitchTextButton2 != null) {
            commonSwitchTextButton2.setOnSwitchListener(new ALambdaS957S0100000_20(mermaidCodeMarkdownView2, 22));
        }
        SmartImageView smartImageView2 = mermaidCodeMarkdownView2.LJII;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS57S0100000_20(mermaidCodeMarkdownView2, 151));
        }
        SmartImageView smartImageView3 = mermaidCodeMarkdownView2.LJII;
        if (smartImageView3 != null) {
            new ViewTreeObserverOnGlobalLayoutListenerC1098604Bh(smartImageView3, new ALambdaS851S0100000_20(mermaidCodeMarkdownView2, 654));
        }
        View view = mermaidCodeMarkdownView2.LJIIIIZZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(mermaidCodeMarkdownView2, 152));
        }
        if (c320070CZu != null && (strLIZ = c320070CZu.LIZ()) != null) {
            final MermaidCodeMarkdownView mermaidCodeMarkdownView3 = this.this$0;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ);
            lightenImageRequestBuilderLoad.with(mermaidCodeMarkdownView3.LIZ);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0XMv
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    Ensure.ensureNotReachHere(th);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    CommonSwitchTextButton commonSwitchTextButton3 = mermaidCodeMarkdownView3.LJI;
                    if (commonSwitchTextButton3 != null) {
                        int i2 = MermaidCodeMarkdownView.LJIILL;
                        commonSwitchTextButton3.g = false;
                        RadioGroup radioGroup = commonSwitchTextButton3.c;
                        if (radioGroup != null) {
                            radioGroup.check(0);
                        }
                    }
                    SmartImageView smartImageView4 = mermaidCodeMarkdownView3.LJII;
                    if (smartImageView4 != null) {
                        smartImageView4.setImageBitmap(bitmap);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }
}
