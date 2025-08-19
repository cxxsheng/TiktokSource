package com.ss.android.ugc.aweme.im.sdk.csbbox;

import X.C1919350zwA;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_ecom_conversation_box_config")
/* loaded from: classes33.dex */
public final class CSBBoxInfoSetting {

    @Group(isDefault = true, value = "默认")
    public static final C1919350zwA LIZ = new C1919350zwA();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(380));

    public static String LIZIZ() {
        String strLIZIZ = ((C1919350zwA) LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            return "购物消息";
        }
        return strLIZIZ;
    }

    public static UrlModel LIZ() {
        UrlModel urlModelLIZ = ((C1919350zwA) LIZIZ.getValue()).LIZ();
        if (urlModelLIZ == null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri("tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image");
            urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf("https://p3-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image", "https://p6-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image", "https://p9-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image", "https://p26-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image"));
            urlModel.setWidth(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
            urlModel.setHeight(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
            return urlModel;
        }
        return urlModelLIZ;
    }
}
