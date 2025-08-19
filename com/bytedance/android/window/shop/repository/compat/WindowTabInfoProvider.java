package com.bytedance.android.window.shop.repository.compat;

import X.C610750Nqg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class WindowTabInfoProvider extends CommerceBaseResponse {
    public abstract /* synthetic */ int cardCount();

    public abstract /* synthetic */ List<C610750Nqg> categories();

    public abstract /* synthetic */ String getTargetSelectCategoryId();

    public abstract /* synthetic */ String getTargetSelectSubCategoryId();

    public abstract /* synthetic */ WindowLayoutType getWindowLayoutType();

    public abstract /* synthetic */ int getWindowStatusCode();

    public abstract /* synthetic */ String msg();

    public abstract /* synthetic */ List<C610750Nqg> subCategories();
}
