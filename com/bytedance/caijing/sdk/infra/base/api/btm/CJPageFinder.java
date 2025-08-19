package com.bytedance.caijing.sdk.infra.base.api.btm;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes47.dex */
public final class CJPageFinder {
    public String btmPageId;
    public Fragment fragment;
    public Object page;
    public View view;

    public final String getBtmPageId() {
        return this.btmPageId;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final Object getPage() {
        return this.page;
    }

    public final View getView() {
        return this.view;
    }

    public final boolean isEmpty() {
        if (this.page == null && this.view == null && this.fragment == null && TextUtils.isEmpty(this.btmPageId)) {
            return true;
        }
        return false;
    }

    public final void setBtmPageId(String str) {
        this.btmPageId = str;
    }

    public final void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public final void setPage(Object obj) {
        this.page = obj;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final CJPageFinder via(Object obj) {
        CJPageFinder cJPageFinder = new CJPageFinder();
        cJPageFinder.page = obj;
        return cJPageFinder;
    }

    public final CJPageFinder via(View view) {
        CJPageFinder cJPageFinder = new CJPageFinder();
        cJPageFinder.view = view;
        return cJPageFinder;
    }

    public final CJPageFinder via(Fragment fragment) {
        CJPageFinder cJPageFinder = new CJPageFinder();
        cJPageFinder.fragment = fragment;
        return cJPageFinder;
    }

    public final CJPageFinder via(String str) {
        CJPageFinder cJPageFinder = new CJPageFinder();
        cJPageFinder.btmPageId = str;
        return cJPageFinder;
    }
}
