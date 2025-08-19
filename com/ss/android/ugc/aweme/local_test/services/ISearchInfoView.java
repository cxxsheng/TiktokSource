package com.ss.android.ugc.aweme.local_test.services;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public interface ISearchInfoView {
    void addSearchInfoView(LifecycleOwner lifecycleOwner, ViewGroup viewGroup);

    void addTextInjector(LifecycleOwner lifecycleOwner, Function0<String> function0);

    void hideSearchInfoView(boolean z);

    void setSearchInfoViewText(String str);

    void showSearchInfoView(boolean z);

    void updateInfoViewText();

    public static final class DefaultImpls {
        public static /* synthetic */ void hideSearchInfoView$default(ISearchInfoView iSearchInfoView, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                iSearchInfoView.hideSearchInfoView(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideSearchInfoView");
        }

        public static /* synthetic */ void showSearchInfoView$default(ISearchInfoView iSearchInfoView, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                iSearchInfoView.showSearchInfoView(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSearchInfoView");
        }
    }
}
