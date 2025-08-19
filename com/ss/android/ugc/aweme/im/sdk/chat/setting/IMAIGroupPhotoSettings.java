package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_mix_photo_initiate_data")
/* loaded from: classes6.dex */
public final class IMAIGroupPhotoSettings {

    @Group(isDefault = true)
    public static final AIGroupPhotoConfig LIZ;
    public static final Lazy LIZIZ;

    static {
        AIGroupPhotoConfig aIGroupPhotoConfig = new AIGroupPhotoConfig();
        AIGroupPhotoModel aIGroupPhotoModel = new AIGroupPhotoModel();
        aIGroupPhotoModel.setTitle("选择风格，发起 AI 合照");
        aIGroupPhotoModel.setNegativeText("邀请拍合照");
        aIGroupPhotoModel.setPositiveText("发起合照");
        aIGroupPhotoModel.setDescribe("照片原图将上传服务端用以生成合照，并展示给其他合拍方");
        AIGroupItem aIGroupItem = new AIGroupItem();
        aIGroupItem.setTitle("质感");
        aIGroupItem.setSubTitle("2人");
        aIGroupItem.setMemberCount(2);
        aIGroupItem.setStyleId("tactile_t2");
        aIGroupItem.setImageUrl("https://p9.douyinpic.com/obj/im-resource/pitaya_mix_photo_style_release_v6_t2.jpeg");
        aIGroupPhotoModel.setTemplateList(CollectionsKt__CollectionsKt.arrayListOf(aIGroupItem));
        aIGroupPhotoConfig.LJJZZI(aIGroupPhotoModel);
        aIGroupPhotoConfig.LJJZ(aIGroupPhotoModel);
        LIZ = aIGroupPhotoConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(318));
    }
}
