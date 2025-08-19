package com.ss.android.ugc.aweme.feed.bottombtn.framework.model;

import X.C18EI;
import X.C20351114dO;
import X.C20459314uq;
import X.C2131008Gj;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class FeedBottomBtnManagerStateVM extends ViewModel {
    public static final C2131008Gj d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public VideoItemParams a;
    public C18EI b;
    public final C20459314uq c = new C20459314uq(new ALambdaS872S0100000_41(this, 167), new ALambdaS925S0100000_41(this, 33));

    public final C20351114dO Yk1() {
        return (C20351114dO) this.c.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FeedBottomBtnManagerStateVM.class, "bindingAwemeBtnData", "getBindingAwemeBtnData()Lcom/ss/android/ugc/aweme/feed/bottombtn/framework/model/FeedBottomBtnDataSet;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
        d = new C2131008Gj();
    }
}
