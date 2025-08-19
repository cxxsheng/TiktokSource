package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C2315108vS;
import X.ViewOnLayoutChangeListenerC2265808nV;
import X.ViewTreeObserverOnGlobalLayoutListenerC2265908nW;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitRelatedVideoDescPresenter;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SplitRelatedVideoDescPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public final SimpleDateFormat c;
    public String d;
    public DuxTextView e;
    public DuxImageView f;
    public View g;
    public final Lazy h;
    public boolean i;
    public int j;
    public final ViewOnLayoutChangeListenerC2265808nV k;
    public final ViewTreeObserverOnGlobalLayoutListenerC2265908nW l;

    /* renamed from: m, reason: collision with root package name */
    public int f11111m;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d8, code lost:
    
        if (r1 > 2) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T() {
        /*
            r8 = this;
            com.bytedance.dux.text.DuxTextView r1 = r8.e
            if (r1 == 0) goto L9
            java.lang.String r0 = r8.d
            r1.setText(r0)
        L9:
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r8.b
            java.lang.String r1 = "feedModel"
            r2 = 0
            if (r0 != 0) goto L14
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L14:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            boolean r0 = X.C2315108vS.LJFF(r0)
            r3 = 0
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.mix.service.IMixInternalService r4 = com.ss.android.ugc.aweme.mix.service.MixInternalService.LJIIIIZZ()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r8.b
            if (r0 != 0) goto L2b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L2b:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            com.bytedance.dux.text.DuxTextView r0 = r8.e
            r4.LIZ(r1, r0, r3)
        L34:
            int r5 = r8.j
            if (r5 <= 0) goto Lda
            com.bytedance.dux.text.DuxTextView r4 = r8.e
            if (r4 == 0) goto Lf5
            int r0 = r4.getCompoundPaddingLeft()
            int r5 = r5 - r0
            int r0 = r4.getCompoundPaddingRight()
            int r5 = r5 - r0
            int r7 = android.os.Build.VERSION.SDK_INT
            java.lang.CharSequence r6 = r4.getText()
            java.lang.CharSequence r0 = r4.getText()
            int r1 = r0.length()
            android.text.TextPaint r0 = r4.getPaint()
            android.text.StaticLayout$Builder r1 = android.text.StaticLayout.Builder.obtain(r6, r3, r1, r0, r5)
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_NORMAL
            android.text.StaticLayout$Builder r1 = r1.setAlignment(r0)
            android.text.TextDirectionHeuristic r0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            android.text.StaticLayout$Builder r6 = r1.setTextDirection(r0)
            float r1 = r4.getLineSpacingExtra()
            float r0 = r4.getLineSpacingMultiplier()
            android.text.StaticLayout$Builder r1 = r6.setLineSpacing(r1, r0)
            boolean r0 = r4.getIncludeFontPadding()
            android.text.StaticLayout$Builder r1 = r1.setIncludePad(r0)
            int r0 = r4.getBreakStrategy()
            android.text.StaticLayout$Builder r1 = r1.setBreakStrategy(r0)
            int r0 = r4.getHyphenationFrequency()
            android.text.StaticLayout$Builder r6 = r1.setHyphenationFrequency(r0)
            int r1 = r4.getMaxLines()
            r0 = -1
            if (r1 != r0) goto Lf0
            r0 = 2147483647(0x7fffffff, float:NaN)
        L96:
            android.text.StaticLayout$Builder r1 = r6.setMaxLines(r0)
            java.lang.String r0 = "setMaxLines(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 26
            if (r7 < r0) goto Laa
            int r0 = r4.getJustificationMode()
            r1.setJustificationMode(r0)
        Laa:
            android.text.TextUtils$TruncateAt r0 = r4.getEllipsize()
            if (r0 == 0) goto Lc1
            android.text.method.KeyListener r0 = r4.getKeyListener()
            if (r0 != 0) goto Lc1
            android.text.TextUtils$TruncateAt r0 = r4.getEllipsize()
            android.text.StaticLayout$Builder r0 = r1.setEllipsize(r0)
            r0.setEllipsizedWidth(r5)
        Lc1:
            android.text.StaticLayout r1 = r1.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r1 = r1.getLineCount()
            int r0 = r4.getMaxLines()
            if (r0 > r1) goto Ld5
            r1 = r0
        Ld5:
            r8.f11111m = r1
            r0 = 2
            if (r1 <= r0) goto Lf5
        Lda:
            com.bytedance.dux.image.DuxImageView r0 = r8.f
            if (r0 == 0) goto Le1
            r0.setVisibility(r3)
        Le1:
            android.view.View r2 = r8.g
            if (r2 == 0) goto Lef
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 406(0x196, float:5.69E-43)
            r1.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        Lef:
            return
        Lf0:
            int r0 = r4.getMaxLines()
            goto L96
        Lf5:
            com.bytedance.dux.image.DuxImageView r1 = r8.f
            if (r1 == 0) goto Lfe
            r0 = 8
            r1.setVisibility(r0)
        Lfe:
            android.view.View r0 = r8.g
            if (r0 == 0) goto Lef
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitRelatedVideoDescPresenter.T():void");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.08nV] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.08nW] */
    public SplitRelatedVideoDescPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        this.d = "";
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 449));
        this.i = true;
        this.k = new View.OnLayoutChangeListener() { // from class: X.08nV
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                SplitRelatedVideoDescPresenter splitRelatedVideoDescPresenter = this.a;
                DuxImageView duxImageView = splitRelatedVideoDescPresenter.f;
                int i9 = 0;
                if (duxImageView != null && duxImageView.getVisibility() == 8) {
                    i9 = i3 - i;
                }
                splitRelatedVideoDescPresenter.j = i9;
                DuxTextView duxTextView = this.a.e;
                if (duxTextView != null) {
                    duxTextView.removeOnLayoutChangeListener(this);
                }
            }
        };
        this.l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08nW
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                DuxTextView duxTextView = this.a.e;
                if (duxTextView != null && (viewTreeObserver = duxTextView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                }
                this.a.T();
            }
        };
        this.f11111m = 2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        long createTime;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            this.i = true;
            this.d = C2315108vS.LIZ(landscapeFeedItem.getAweme(), false);
            this.g = getQuery().find(R.id._4eo_res_0x7f0ac565).viewNullable();
            this.f = (DuxImageView) getQuery().find(R.id.jb1).viewNullable();
            DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.tv_desc).viewNullable();
            this.e = duxTextView;
            if (duxTextView != null) {
                if (this.j > 0) {
                    duxTextView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                    DuxImageView duxImageView = this.f;
                    if (duxImageView != null) {
                        duxImageView.setImageResource(R.drawable.__res_0x7f082af7);
                    }
                    this.i = true;
                    T();
                } else {
                    DuxImageView duxImageView2 = this.f;
                    if (duxImageView2 != null) {
                        duxImageView2.setVisibility(8);
                    }
                    duxTextView.addOnLayoutChangeListener(this.k);
                    ViewTreeObserver viewTreeObserver = duxTextView.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.l);
                    }
                }
            }
            TextView textView = (TextView) getQuery().find(R.id.u54).viewNullable();
            if (textView != null) {
                LandscapeFeedItem landscapeFeedItem2 = this.b;
                if (landscapeFeedItem2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                } else {
                    Aweme aweme = landscapeFeedItem2.getAweme();
                    if (aweme != null) {
                        createTime = aweme.getCreateTime();
                    }
                    String str = this.c.format(new Date(createTime * 1000));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" 发布");
                    textView.setText(StringBuilderCache.release(sb));
                }
                createTime = 0;
                String str2 = this.c.format(new Date(createTime * 1000));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(" 发布");
                textView.setText(StringBuilderCache.release(sb2));
            }
        }
    }
}
