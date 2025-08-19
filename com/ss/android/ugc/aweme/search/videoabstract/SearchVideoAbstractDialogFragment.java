package com.ss.android.ugc.aweme.search.videoabstract;

import X.C0YNC;
import X.C2190508bM;
import X.C850710XIs;
import X.C871430Y0k;
import X.C871580Y0z;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.ScrollingMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.CustomLineHeightSpan;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.Prefix;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public final class SearchVideoAbstractDialogFragment extends SearchBottomDialogFragment {
    public static final C871430Y0k Companion = new Object() { // from class: X.0Y0k
    };
    public Aweme outAweme;

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/videoabstract/SearchVideoAbstractDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchVideoAbstractDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void onClose() {
    }

    public final Aweme getOutAweme() {
        return this.outAweme;
    }

    public final void setOutAweme(Aweme aweme) {
        this.outAweme = aweme;
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initListeners(View views) {
        Intrinsics.checkNotNullParameter(views, "views");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(views, R.id.iv_close), new ACListenerS40S0100000_2(this, 3700));
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initViews(View views) {
        String text;
        Prefix prefix;
        Prefix prefix2;
        Intrinsics.checkNotNullParameter(views, "views");
        Aweme aweme = this.outAweme;
        if (aweme == null) {
            dismissAllowingStateLoss();
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(views, R.id.tv_title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(views, R.id.tv_content);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(views, R.id.kgt);
        textView2.setMovementMethod(ScrollingMovementMethod.getInstance());
        VideoAbstract videoAbstract = aweme.videoAbstract;
        String iconUrl = null;
        if (videoAbstract != null && (prefix2 = videoAbstract.getPrefix()) != null) {
            text = prefix2.getText();
        } else {
            text = null;
        }
        textView.setText(text);
        Intrinsics.checkNotNull(textView2);
        videoAbstractBindDesc(aweme, textView2);
        VideoAbstract videoAbstract2 = aweme.videoAbstract;
        if (videoAbstract2 != null && (prefix = videoAbstract2.getPrefix()) != null) {
            iconUrl = prefix.getIconUrl();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) iconUrl);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    private final void appendAIFlag(SpannableStringBuilder spannableStringBuilder) {
        Drawable drawable;
        Context context = getContext();
        if (context == null || (drawable = context.getDrawable(R.drawable.__res_0x7f08300e)) == null) {
            return;
        }
        drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        InsetDrawable insetDrawable = new InsetDrawable(drawable, 0, (int) C850710XIs.LIZIZ(3), (int) C850710XIs.LIZIZ(4), 0);
        insetDrawable.setBounds(0, 0, insetDrawable.getIntrinsicWidth(), insetDrawable.getIntrinsicHeight());
        spannableStringBuilder.append("\n");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(" ");
        spannableStringBuilder.setSpan(new CustomLineHeightSpan((int) C850710XIs.LIZIZ(24)), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append("\n");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append(" ");
        spannableStringBuilder.setSpan(new C2190508bM(insetDrawable, 2), length2, spannableStringBuilder.length(), 33);
        int length3 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) context.getString(R.string.__res_0x7f1178cd));
        spannableStringBuilder.setSpan(new TextAppearanceSpan(context, R.style.__res_0x7f120a8b), length3, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append("\n");
        int length4 = spannableStringBuilder.length();
        spannableStringBuilder.append(" ");
        spannableStringBuilder.setSpan(new CustomLineHeightSpan((int) C850710XIs.LIZIZ(40)), length4, spannableStringBuilder.length(), 33);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.ss.android.ugc.aweme.search.videoabstract.SearchVideoAbstractDialogFragment] */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void videoAbstractBindDesc(com.ss.android.ugc.aweme.feed.model.Aweme r18, android.widget.TextView r19) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.videoabstract.SearchVideoAbstractDialogFragment.videoAbstractBindDesc(com.ss.android.ugc.aweme.feed.model.Aweme, android.widget.TextView):void");
    }

    private final CharSequence getStaticLayoutBreakLineStr(CharSequence charSequence, TextPaint textPaint, int i, int i2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        builderObtain.setMaxLines(i2);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        CharSequence text = staticLayoutBuild.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    private final SpannableStringBuilder setVideoAbstractHighlight(TextView textView, CharSequence charSequence, List<? extends TextExtraStruct> list, Aweme aweme) {
        int iCoerceAtLeast;
        int iCoerceAtMost;
        VideoAbstract videoAbstract;
        Integer position;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (list == null) {
            return spannableStringBuilder;
        }
        int length = spannableStringBuilder.length();
        for (TextExtraStruct textExtraStruct : list) {
            if (textExtraStruct.getType() == 30 && (iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(textExtraStruct.getStart(), 0)) < (iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(textExtraStruct.getEnd(), length)) && iCoerceAtMost <= charSequence.length() && textExtraStruct.getType() == 30 && aweme != null && (videoAbstract = aweme.videoAbstract) != null && (position = videoAbstract.getPosition()) != null && position.intValue() == 2) {
                TextPaint paint = textView.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                spannableStringBuilder.setSpan(new C0YNC(new C871580Y0z(paint, false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618b0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618b1), 0.0f, C850710XIs.LIZIZ(10))), iCoerceAtLeast, iCoerceAtMost, 33);
            }
        }
        return spannableStringBuilder;
    }
}
