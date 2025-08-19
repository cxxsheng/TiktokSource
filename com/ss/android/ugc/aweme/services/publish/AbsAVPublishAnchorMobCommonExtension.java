package com.ss.android.ugc.aweme.services.publish;

import X.C16YZ;
import android.os.Bundle;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class AbsAVPublishAnchorMobCommonExtension<T> implements IAVPublishExtension<T>, IAnchorExtension {
    public ExtensionMisc extensionMisc;
    public final Lazy publishAnchorExtensionMobService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(271));

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public void show() {
        IAVPublishExtension.DefaultImpls.show(this);
    }

    private final IPublishAnchorExtensionMobService getPublishAnchorExtensionMobService() {
        return (IPublishAnchorExtensionMobService) this.publishAnchorExtensionMobService$delegate.getValue();
    }

    public final ExtensionMisc getExtensionMisc() {
        ExtensionMisc extensionMisc = this.extensionMisc;
        if (extensionMisc != null) {
            return extensionMisc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
        return null;
    }

    public final void setExtensionMisc(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "<set-?>");
        this.extensionMisc = extensionMisc;
    }

    public final void mobDelete(Integer num) {
        CommerceModel commerceModel;
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService = getPublishAnchorExtensionMobService();
        if (publishAnchorExtensionMobService != null) {
            publishAnchorExtensionMobService.mobRemoveAnchorContent(getExtensionMisc(), num, "post_page");
        }
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            C16YZ publishExtensionDataContainer2 = getExtensionMisc().getPublishExtensionDataContainer();
            if (publishExtensionDataContainer2 == null || (commerceModel = publishExtensionDataContainer2.getCommerceModel()) == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            commerceModel.setAddAnchor(false);
            commerceModel.setHasUserOperateAnchor(false);
            commerceModel.setAnchorType("");
            publishExtensionDataContainer.setCommerceModel(commerceModel);
        }
    }

    public final void mobUpdateData(boolean z, Integer num, String str) {
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService;
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService2;
        if (z && (publishAnchorExtensionMobService = getPublishAnchorExtensionMobService()) != null && publishAnchorExtensionMobService.getHasUserOperate() && (publishAnchorExtensionMobService2 = getPublishAnchorExtensionMobService()) != null) {
            publishAnchorExtensionMobService2.mobAddAnchorContent(getExtensionMisc(), num, str);
        }
    }

    public final void mobClick(Integer num, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService = getPublishAnchorExtensionMobService();
        if (publishAnchorExtensionMobService != null) {
            publishAnchorExtensionMobService.setHasUserOperate(true);
        }
        if (z) {
            IPublishAnchorExtensionMobService publishAnchorExtensionMobService2 = getPublishAnchorExtensionMobService();
            if (publishAnchorExtensionMobService2 != null) {
                publishAnchorExtensionMobService2.mobClickAggregateAnchorEntrance(getExtensionMisc());
                return;
            }
            return;
        }
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService3 = getPublishAnchorExtensionMobService();
        if (publishAnchorExtensionMobService3 == null) {
            return;
        }
        publishAnchorExtensionMobService3.mobClickSingleAnchorEntrance(getExtensionMisc(), num, enterFrom);
    }

    public final void mobShow(boolean z, Integer num, boolean z2, String str) {
        if (z) {
            IPublishAnchorExtensionMobService publishAnchorExtensionMobService = getPublishAnchorExtensionMobService();
            if (publishAnchorExtensionMobService != null) {
                publishAnchorExtensionMobService.mobAddAnchorContent(getExtensionMisc(), num, str);
                return;
            }
            return;
        }
        if (z2) {
            IPublishAnchorExtensionMobService publishAnchorExtensionMobService2 = getPublishAnchorExtensionMobService();
            if (publishAnchorExtensionMobService2 == null) {
                return;
            }
            publishAnchorExtensionMobService2.mobShowAggregateAnchorEntrance(getExtensionMisc());
            return;
        }
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService3 = getPublishAnchorExtensionMobService();
        if (publishAnchorExtensionMobService3 == null) {
            return;
        }
        publishAnchorExtensionMobService3.mobShowSingleAnchorEntrance(getExtensionMisc(), num, "post_page", str);
    }

    public static /* synthetic */ void mobClick$default(AbsAVPublishAnchorMobCommonExtension absAVPublishAnchorMobCommonExtension, Integer num, boolean z, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str = "post_page";
            }
            absAVPublishAnchorMobCommonExtension.mobClick(num, z, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobClick");
    }

    public static /* synthetic */ void mobUpdateData$default(AbsAVPublishAnchorMobCommonExtension absAVPublishAnchorMobCommonExtension, boolean z, Integer num, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str = null;
            }
            absAVPublishAnchorMobCommonExtension.mobUpdateData(z, num, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobUpdateData");
    }

    public static /* synthetic */ void mobShow$default(AbsAVPublishAnchorMobCommonExtension absAVPublishAnchorMobCommonExtension, boolean z, Integer num, boolean z2, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z2 = false;
            }
            if ((i & 8) != 0) {
                str = null;
            }
            absAVPublishAnchorMobCommonExtension.mobShow(z, num, z2, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobShow");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        setExtensionMisc(extensionMisc);
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService = getPublishAnchorExtensionMobService();
        if (publishAnchorExtensionMobService != null) {
            publishAnchorExtensionMobService.setHasUserOperate(false);
        }
    }
}
