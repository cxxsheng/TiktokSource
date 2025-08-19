package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup;

import X.C1708080uRP;
import X.C1838770xqC;
import X.C1863840yUd;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.PopupWindowApi;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class CreateGroupLogic extends BasicRipsLogic<C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1863840yUd Companion;
    public final Context context;
    public final boolean isImReduction;
    public final ReadOnlyProperty popupWindowApi$delegate;

    private final boolean canShowGroupCardInProfile() {
        return C1838770xqC.LIZ();
    }

    public final void hidePopupWindow() {
        getPopupWindowApi().hidePlusPopupWindow();
    }

    private final PopupWindowApi getPopupWindowApi() {
        return (PopupWindowApi) this.popupWindowApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreateGroupLogic.class, "popupWindowApi", "getPopupWindowApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/titlebar/PopupWindowApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new C1863840yUd();
    }

    public final boolean shouldPopupWindow() {
        if (canShowGroupCardInProfile() || (!C1838770xqC.LIZ())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateGroupLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.isImReduction = ((Boolean) getInjectionAware().get(Boolean.class, "is_im_reduction")).booleanValue();
        this.popupWindowApi$delegate = getInjectionAware().LJIIIZ(this, PopupWindowApi.class, null);
    }

    public final void showPopupWindow(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        getPopupWindowApi().showPlusPopupWindow(view, i);
    }
}
