package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.expend;

import X.C1027800ckB;
import X.C2322421Foj;
import X.C2324911Fsk;
import X.C2325851FuG;
import X.C2325881FuJ;
import X.C2326641FvX;
import X.C2326711Fve;
import X.C2326981Fw5;
import X.InterfaceC2326091Fue;
import X.RunnableC2325741Fu5;
import Y.ACListenerS16S0200000_2;
import Y.ADListenerS729S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.ShowEcomPopupEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.expend.DetailTextDialog;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.noties.markwon.Markwon;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public final class DetailTextDialog extends BottomSheetDialog {
    public final Activity activity;
    public ImageView closeImageView;
    public final Lazy dataPrinter$delegate;
    public final C2325881FuJ dataPrinterObserver;
    public final String detailText;
    public final C2324911Fsk eventData;
    public final long expendCreateTime;
    public LinearLayout rootView;
    public NestedScrollView scrollView;
    public final Set<String> spanIdSet;
    public final Lazy textRender$delegate;
    public final int unExpendDataLength;
    public TextView valueTextView;
    public final ShoppingGuideViewModel viewModel;

    public final C2325851FuG getDataPrinter() {
        return (C2325851FuG) this.dataPrinter$delegate.getValue();
    }

    public final TextRender getTextRender() {
        return (TextRender) this.textRender$delegate.getValue();
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_assistant_middle_expend_DetailTextDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        reportDialogShow(this.eventData, this.activity);
    }

    private final void initWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this.activity, this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS729S0100000_50(this, 0));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_assistant_middle_expend_DetailTextDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        SpannableStringBuilder spannableStringBuilderLIZJ;
        ViewGroup.LayoutParams layoutParams;
        super.onCreate(bundle);
        initWindow();
        setContentView(R.layout.__res_0x7f0d0733);
        int screenHeight = (int) (ScreenUtil.INSTANCE.getScreenHeight() * 0.7f);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.k46);
        this.rootView = linearLayout;
        if (linearLayout != null && (layoutParams = linearLayout.getLayoutParams()) != null) {
            layoutParams.height = screenHeight;
            LinearLayout linearLayout2 = this.rootView;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
            }
        }
        getBottomSheet().setBackgroundColor(0);
        getBehavior().n = true;
        getBehavior().setState(3);
        getBehavior().f7510m = false;
        this.valueTextView = (TextView) findViewById(R.id.tv_text);
        this.closeImageView = (ImageView) findViewById(R.id.iv_close);
        this.scrollView = (NestedScrollView) findViewById(R.id.wy_);
        ImageView imageView = this.closeImageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 384));
        }
        TextView textView = this.valueTextView;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((SystemClock.elapsedRealtime() - this.expendCreateTime) / 10), this.unExpendDataLength);
        TextRender textRender = getTextRender();
        String source = this.detailText;
        C2324911Fsk c2324911Fsk = this.eventData;
        textRender.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        textRender.LIZLLL(c2324911Fsk, "popup");
        if (C2322421Foj.LJ(textRender.LIZ)) {
            spannableStringBuilderLIZJ = new SpannableStringBuilder(((Markwon) textRender.LJI.getValue()).LJ(source));
        } else {
            spannableStringBuilderLIZJ = C2326711Fve.LIZJ((C2326711Fve) textRender.LJIIIIZZ.getValue(), ((C2326981Fw5) textRender.LJII.getValue()).LIZIZ(source));
        }
        if (spannableStringBuilderLIZJ.length() > iCoerceAtLeast) {
            C2325851FuG dataPrinter = getDataPrinter();
            C2325881FuJ observer = this.dataPrinterObserver;
            dataPrinter.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            QmiHandler.removeCallbacksAndMessages2(dataPrinter.LIZIZ, null);
            dataPrinter.LJ = observer;
            dataPrinter.LIZLLL = spannableStringBuilderLIZJ;
            dataPrinter.LIZJ = iCoerceAtLeast;
            dataPrinter.LIZIZ.postDelayed(new RunnableC2325741Fu5(dataPrinter, spannableStringBuilderLIZJ), dataPrinter.LIZ);
            return;
        }
        TextView textView2 = this.valueTextView;
        if (textView2 != null) {
            C2322421Foj.LIZLLL(textView2, this.viewModel, spannableStringBuilderLIZJ);
        }
        reportSearchShow(this.eventData, getContext(), spannableStringBuilderLIZJ);
    }

    private final void reportDialogShow(C2324911Fsk c2324911Fsk, Context context) {
        String string;
        if (c2324911Fsk == null) {
            return;
        }
        ShowEcomPopupEvent showEcomPopupEvent = new ShowEcomPopupEvent();
        showEcomPopupEvent.LJFF = c2324911Fsk;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f111809);
        } else {
            string = null;
        }
        showEcomPopupEvent.LIZLLL = string;
        showEcomPopupEvent.LIZJ(this.viewModel, null, null);
    }

    public final void reportSearchShow(C2324911Fsk c2324911Fsk, Context context, SpannableStringBuilder spannableStringBuilder) {
        if (c2324911Fsk == null) {
            return;
        }
        C2326641FvX[] c2326641FvXArr = (C2326641FvX[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C2326641FvX.class);
        if (c2326641FvXArr != null) {
            for (C2326641FvX c2326641FvX : c2326641FvXArr) {
                int spanStart = spannableStringBuilder.getSpanStart(c2326641FvX);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("search_");
                sb.append(spanStart);
                String strRelease = StringBuilderCache.release(sb);
                if (!this.spanIdSet.contains(strRelease)) {
                    this.spanIdSet.add(strRelease);
                    EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                    ecomModuleViewEvent.LJIILIIL = c2324911Fsk;
                    ecomModuleViewEvent.LJIIJJI = C1027800ckB.LIZ(c2324911Fsk.LJ, c2324911Fsk.LIZLLL, c2324911Fsk.LJI, c2324911Fsk.LIZ, c2324911Fsk.LIZIZ);
                    ecomModuleViewEvent.LJFF = c2326641FvX.b;
                    ecomModuleViewEvent.LJ = "blue_word";
                    ecomModuleViewEvent.LJIIL = "popup";
                    ecomModuleViewEvent.LIZJ(this.viewModel, null, null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FuJ] */
    public DetailTextDialog(ShoppingGuideViewModel shoppingGuideViewModel, Activity activity, String detailText, int i, long j, C2324911Fsk c2324911Fsk) {
        super(activity, R.style.__res_0x7f1206d0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(detailText, "detailText");
        this.viewModel = shoppingGuideViewModel;
        this.activity = activity;
        this.detailText = detailText;
        this.unExpendDataLength = i;
        this.expendCreateTime = j;
        this.eventData = c2324911Fsk;
        this.textRender$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 185));
        this.spanIdSet = new LinkedHashSet();
        this.dataPrinterObserver = new InterfaceC2326091Fue() { // from class: X.1FuJ
            public long LIZ;

            @Override // X.InterfaceC2326091Fue
            public final void LIZIZ() {
                NestedScrollView nestedScrollView = this.LIZIZ.scrollView;
                if (nestedScrollView != null) {
                    nestedScrollView.fullScroll(130);
                }
            }

            @Override // X.InterfaceC2326091Fue
            public final void LIZ(int i2, SpannableStringBuilder span) {
                Intrinsics.checkNotNullParameter(span, "span");
                DetailTextDialog detailTextDialog = this.LIZIZ;
                TextView textView = detailTextDialog.valueTextView;
                if (textView != null) {
                    C2322421Foj.LIZLLL(textView, detailTextDialog.viewModel, span);
                }
                DetailTextDialog detailTextDialog2 = this.LIZIZ;
                detailTextDialog2.reportSearchShow(detailTextDialog2.eventData, detailTextDialog2.activity, span);
                if (SystemClock.elapsedRealtime() - this.LIZ > 200) {
                    this.LIZ = SystemClock.elapsedRealtime();
                    NestedScrollView nestedScrollView = this.LIZIZ.scrollView;
                    if (nestedScrollView != null) {
                        nestedScrollView.fullScroll(130);
                    }
                }
            }
        };
        this.dataPrinter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(164));
    }
}
