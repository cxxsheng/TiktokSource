package com.ss.android.ugc.aweme.teen.homepage.api.viewmodel;

import X.C1303860jvR;
import X.C1303920jvX;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class BaseScrollSwitchViewModel extends ViewModel {
    public String k;
    public final C1303920jvX a = new C1303920jvX();
    public final MutableLiveData<List<C1303860jvR>> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Triple<Integer, Float, Integer>> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<Object> h = new MutableLiveData<>();
    public final MutableLiveData<String> i = new MutableLiveData<>();
    public final MutableLiveData<String> j = new MutableLiveData<>();
    public String l = "";

    public final String getCurrentBottomTabName() {
        return this.k;
    }

    public final String getSettingPageEnterMethod() {
        return this.l;
    }

    public final Object getAwemeInfo() {
        return this.h.getValue();
    }

    public final String getCurrentPagerName() {
        C1303920jvX c1303920jvX = this.a;
        if (!c1303920jvX.a) {
            return "";
        }
        return getPagerNameByIndex(Integer.valueOf(c1303920jvX.b.getValue()).intValue());
    }

    public final void setCurrentBottomTabName(String str) {
        this.k = str;
    }

    public final void setAwemeInfo(Object obj) {
        this.h.setValue(obj);
    }

    public final void setSettingPageEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l = str;
    }

    public final boolean isCurrentPager(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return TextUtils.equals(pageName, getCurrentPagerName());
    }

    public final void setBottomTabClick(String bottomTabName) {
        Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
        this.i.setValue(bottomTabName);
    }

    public final void setBottomTabLongClick(String bottomTabName) {
        Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
        this.j.setValue(bottomTabName);
    }

    public final void setCurrentPager(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.a.LIZ(Yk1(pageName));
    }

    public final void setDataStreamBridgeForCurrentPagerItem(DataStreamBridge dataStreamBridge) {
        Intrinsics.checkNotNullParameter(dataStreamBridge, "dataStreamBridge");
        C1303920jvX c1303920jvX = this.a;
        c1303920jvX.getClass();
        c1303920jvX.a = true;
        c1303920jvX.b = dataStreamBridge;
    }

    public final void setMainPages(List<? extends C1303860jvR> mainPages) {
        Intrinsics.checkNotNullParameter(mainPages, "mainPages");
        this.b.setValue(mainPages);
    }

    public final void setPageScrollStateChanged(int i) {
        this.g.setValue(Integer.valueOf(i));
    }

    public final void setPageSelectedPosition(int i) {
        this.f.setValue(Integer.valueOf(i));
    }

    public final void setPagingEnabled(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void setShowPage(String showPage) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        this.c.setValue(showPage);
    }

    public final int Yk1(String str) {
        List<C1303860jvR> value = this.b.getValue();
        if (value == null) {
            return 0;
        }
        int size = value.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(str, value.get(i).LIZIZ)) {
                return i;
            }
        }
        return 0;
    }

    public final String getPagerNameByIndex(int i) {
        List<C1303860jvR> value = this.b.getValue();
        if (value == null || i < 0 || i >= value.size()) {
            return "";
        }
        String str = value.get(i).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getPageName(...)");
        return str;
    }

    public final void Zk1(LifecycleOwner owner, Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.h.observe(owner, observer);
    }

    public final void setCurrentPager(String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.a.LIZIZ(Yk1(pageName), z);
    }

    public final void setPageScrolledPosition(int i, float f, int i2) {
        this.e.setValue(new Triple<>(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)));
    }
}
