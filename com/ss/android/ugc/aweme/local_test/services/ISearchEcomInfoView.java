package com.ss.android.ugc.aweme.local_test.services;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public interface ISearchEcomInfoView {

    public interface Provider {
        String getSearchExtra();
    }

    void addPhotoSearchDebugView(Activity activity, String str);

    void addSearchEcomInfoView(LifecycleOwner lifecycleOwner, ViewGroup viewGroup, Provider provider);

    Boolean addedSearchEcomInfoView(LifecycleOwner lifecycleOwner);

    void hideSearchEcomInfoView(LifecycleOwner lifecycleOwner, boolean z);

    void showSearchEcomInfoView(LifecycleOwner lifecycleOwner, boolean z);

    Boolean showingSearchEcomInfoView(LifecycleOwner lifecycleOwner);

    public static final class DefaultImpls {
        public static Boolean addedSearchEcomInfoView(ISearchEcomInfoView iSearchEcomInfoView, LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            return Boolean.FALSE;
        }

        public static Boolean showingSearchEcomInfoView(ISearchEcomInfoView iSearchEcomInfoView, LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            return Boolean.FALSE;
        }

        public static /* synthetic */ void hideSearchEcomInfoView$default(ISearchEcomInfoView iSearchEcomInfoView, LifecycleOwner lifecycleOwner, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iSearchEcomInfoView.hideSearchEcomInfoView(lifecycleOwner, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideSearchEcomInfoView");
        }

        public static /* synthetic */ void showSearchEcomInfoView$default(ISearchEcomInfoView iSearchEcomInfoView, LifecycleOwner lifecycleOwner, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iSearchEcomInfoView.showSearchEcomInfoView(lifecycleOwner, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSearchEcomInfoView");
        }
    }
}
