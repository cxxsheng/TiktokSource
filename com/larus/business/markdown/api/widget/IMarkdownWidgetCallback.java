package com.larus.business.markdown.api.widget;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public interface IMarkdownWidgetCallback {

    /* loaded from: classes50.dex */
    public static final class DefaultImpls {
        public static void handle(IMarkdownWidgetCallback iMarkdownWidgetCallback, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
        }

        public static void updateHandle(IMarkdownWidgetCallback iMarkdownWidgetCallback, int i, ViewGroup currentViewGroup) {
            Intrinsics.checkNotNullParameter(currentViewGroup, "currentViewGroup");
        }
    }

    void handle(ViewGroup viewGroup);

    void updateHandle(int i, ViewGroup viewGroup);
}
