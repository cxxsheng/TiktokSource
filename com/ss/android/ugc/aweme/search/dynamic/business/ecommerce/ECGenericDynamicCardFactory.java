package com.ss.android.ugc.aweme.search.dynamic.business.ecommerce;

import X.C1185420gqP;
import X.C967740bBJ;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECPhotoSearchUseEcomImageAB;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchUseEcomImageConfigSetting;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECGenericDynamicCardFactory extends GenericDynamicCardFactory {
    public final Lazy LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGenericDynamicCardFactory(DynamicDocument document) {
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
        this.LJFF = LazyKt__LazyJVMKt.lazy((ECGenericDynamicCardFactory$useEcomImageEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicCardFactory$useEcomImageEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "ecom_search_use_ecom_image", 31744, 0) != 1 && ABManager.getInstance().getIntValue(true, "ecom_search_use_ecom_image", 31744, 0) != 2) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory, X.InterfaceC890160YpH
    public final AnnieXLynxView LIZIZ(DynamicCardContext cardContext, AnnieXLynxModel model) {
        List<String> listLIZ;
        boolean z;
        List<Object> listEcBehaviorAdd;
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(model, "model");
        Uri uri = model.getOriginalUri();
        C1185420gqP c1185420gqP = ECSearchUseEcomImageConfigSetting.LIZ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        List<C967740bBJ> listLIZ2 = ((C1185420gqP) ECSearchUseEcomImageConfigSetting.LIZIZ.getValue()).LIZ();
        if (listLIZ2 != null) {
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null && queryParameter2.length() != 0) {
                Iterator<T> it = listLIZ2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C967740bBJ c967740bBJ = (C967740bBJ) it.next();
                    if (Intrinsics.areEqual(queryParameter, c967740bBJ.LIZIZ()) && (listLIZ = c967740bBJ.LIZ()) != null) {
                        Iterator<T> it2 = listLIZ.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(queryParameter2, it2.next())) {
                                ECSearchImageOptHelper eCSearchImageOptHelper = ECSearchImageOptHelper.LIZ;
                                String str = cardContext.d;
                                if (((Boolean) this.LJFF.getValue()).booleanValue() && (!Intrinsics.areEqual(ECSearchImageOptHelper.LIZLLL(str), "photo_search_view") || ((Boolean) ECPhotoSearchUseEcomImageAB.LIZ.getValue()).booleanValue())) {
                                    String url = model.getUrl();
                                    String str2 = cardContext.d;
                                    if (url != null && url.length() != 0) {
                                        Uri uri2 = Uri.parse(url);
                                        if (uri2.getQueryParameterNames().contains("surl")) {
                                            Uri.Builder builderBuildUpon = Uri.parse(uri2.getQueryParameter("surl")).buildUpon();
                                            builderBuildUpon.appendQueryParameter("use_ecom_image", ProfileManager.VERSION);
                                            builderBuildUpon.appendQueryParameter("ec_custom_load_image", "2");
                                            builderBuildUpon.appendQueryParameter("biz_tag", "ec_search");
                                            builderBuildUpon.appendQueryParameter("scene_tag", ECSearchImageOptHelper.LIZLLL(str2));
                                            String string = builderBuildUpon.build().toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                            Uri uri3 = Uri.parse(url);
                                            Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                                            uriBuild = UriUtilKt.LIZ(uri3, "surl", string);
                                        } else {
                                            Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                            builderBuildUpon2.appendQueryParameter("use_ecom_image", ProfileManager.VERSION);
                                            builderBuildUpon2.appendQueryParameter("ec_custom_load_image", "2");
                                            builderBuildUpon2.appendQueryParameter("biz_tag", "ec_search");
                                            builderBuildUpon2.appendQueryParameter("scene_tag", ECSearchImageOptHelper.LIZLLL(str2));
                                            uriBuild = builderBuildUpon2.build();
                                        }
                                        url = String.valueOf(uriBuild);
                                    }
                                    Context context = cardContext.a;
                                    if (ABManager.getInstance().getIntValue(true, "ecom_search_use_ecom_image", 31744, 0) == 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                                    if (iEShoppingService != null && (listEcBehaviorAdd = iEShoppingService.ecBehaviorAdd(context, url, z)) != null) {
                                        for (Object obj : listEcBehaviorAdd) {
                                            if (obj instanceof Behavior) {
                                                ((List) this.LJ.getValue()).add(obj);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return super.LIZIZ(cardContext, model);
    }
}
