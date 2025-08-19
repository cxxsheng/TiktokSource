package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.TextSpan;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class DialogConfig {
    public SingleSpanView cancelBtn;
    public MultiSpanView content;
    public Context context;
    public SingleSpanView okBtn;
    public SingleSpanView title;

    public interface TextClickListener {
        void onTextClick(String str);
    }

    public DialogConfig() {
    }

    public void applySpan(TextView textView, TextSpan textSpan) {
        if (textSpan != null && textView != null) {
            textView.setText(parseSpan(textView, textSpan));
        }
    }

    public static TextSpan createDefaultContent(Context context, String str) {
        TextSpan.Builder builder = new TextSpan.Builder();
        builder.setText(str);
        builder.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604cb));
        builder.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        return builder.build();
    }

    public static TextSpan createDefaultTitle(Context context, String str) {
        TextSpan.Builder builder = new TextSpan.Builder();
        builder.setText(str);
        builder.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604cc));
        builder.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        return builder.build();
    }

    public void applySpans(TextView textView, List<TextSpan> list) {
        if (textView != null && list != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator<TextSpan> it = list.iterator();
            while (it.hasNext()) {
                spannableStringBuilder.append((CharSequence) parseSpan(textView, it.next()));
            }
            textView.setText(spannableStringBuilder);
        }
    }

    public static List<TextSpan> createDefaultContent(Context context, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            TextSpan.Builder builder = new TextSpan.Builder();
            builder.setText(str);
            builder.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604cb));
            builder.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
            arrayList.add(builder.build());
        }
        return arrayList;
    }

    private SpannableString parseSpan(TextView textView, TextSpan textSpan) {
        final String text = textSpan.getText();
        SpannableString spannableString = new SpannableString(text);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) textSpan.getTextSize()), 0, text.length(), 33);
        final int textColor = textSpan.getTextColor();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(textColor), 0, text.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(textSpan.getTypeFace()), 0, text.length(), 33);
        final TextClickListener textClickListener = textSpan.getTextClickListener();
        if (textClickListener != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.DialogConfig.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    textClickListener.onTextClick(text);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(textColor);
                    textPaint.setUnderlineText(false);
                }
            }, 0, text.length(), 33);
        }
        return spannableString;
    }

    public DialogConfig(SingleSpanView singleSpanView, MultiSpanView multiSpanView, Context context, SingleSpanView singleSpanView2, SingleSpanView singleSpanView3) {
        this.title = singleSpanView;
        this.content = multiSpanView;
        this.context = context;
        this.okBtn = singleSpanView2;
        this.cancelBtn = singleSpanView3;
    }
}
