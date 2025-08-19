package com.larus.business.markdown.api.extplugin.image;

import android.text.Spanned;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface ICustomImgHandler {

    public static final class DefaultImpls {
        public static ICustomImgWidget getWidget(ICustomImgHandler iCustomImgHandler, FrameLayout container, TextView textView, Spanned text, ICustomImgSpan span) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(textView, "textView");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(span, "span");
            return null;
        }
    }

    ICustomImgLoader getCustomImgLoader();

    ICustomImgWidget getWidget(FrameLayout frameLayout, TextView textView, Spanned spanned, ICustomImgSpan iCustomImgSpan);
}
