package com.ss.android.ugc.aweme.innerpush.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ExViewStub {
    public View contentView;
    public ViewStub viewStub;

    public final ViewStub getViewStub() {
        return this.viewStub;
    }

    public final View getRealView() {
        View view = this.contentView;
        if (view == null) {
            return this.viewStub;
        }
        return view;
    }

    public final boolean hasInflate() {
        if (this.contentView != null) {
            return true;
        }
        return false;
    }

    public final int getVisibility() {
        View realView = getRealView();
        if (realView != null) {
            return realView.getVisibility();
        }
        return 8;
    }

    public final FragmentActivity getActivity() {
        Context context;
        ViewStub viewStub = this.viewStub;
        if (viewStub != null) {
            context = viewStub.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) context;
    }

    public final synchronized void tryInflate() {
        ViewStub viewStub;
        View viewInflate;
        if (this.contentView == null && (viewStub = this.viewStub) != null) {
            Intrinsics.checkNotNull(viewStub);
            if (viewStub.getParent() != null) {
                ViewStub viewStub2 = this.viewStub;
                if (viewStub2 != null) {
                    viewInflate = viewStub2.inflate();
                } else {
                    viewInflate = null;
                }
                this.contentView = viewInflate;
                if (viewInflate != null) {
                    this.viewStub = null;
                }
            }
        }
    }

    public final void setViewStub(ViewStub viewStub) {
        this.viewStub = viewStub;
    }

    public ExViewStub(ViewStub viewStub) {
        this.viewStub = viewStub;
    }

    public final void setLayoutResource(int i) {
        ViewStub viewStub;
        if (!hasInflate() && (viewStub = this.viewStub) != null) {
            viewStub.setLayoutResource(i);
        }
    }

    public void setVisibility(int i) {
        if (i == 8) {
            View view = this.contentView;
            if (view != null) {
                view.setVisibility(8);
                View view2 = this.contentView;
                if (view2 != null) {
                    view2.clearAnimation();
                    return;
                }
                return;
            }
            return;
        }
        tryInflate();
        View view3 = this.contentView;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(i);
    }
}
