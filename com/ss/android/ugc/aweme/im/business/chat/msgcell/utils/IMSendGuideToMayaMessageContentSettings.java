package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_send_guide_to_maya_message_content")
/* loaded from: classes6.dex */
public final class IMSendGuideToMayaMessageContentSettings {

    @Group(isDefault = true)
    public static final Map<String, Object> LIZ;
    public static final Lazy LIZIZ;

    static {
        ShareWebContent shareWebContent = new ShareWebContent();
        shareWebContent.setTitle("邀请你来多闪重燃火花");
        shareWebContent.setMsgTrack("26");
        shareWebContent.setAweType(2617);
        shareWebContent.setType(2617);
        ShareWebContent.ImExtra imExtra = new ShareWebContent.ImExtra();
        imExtra.dsInstalledDesc = "打开多闪";
        imExtra.imCardTrackDataStr = "{\"card_source\":\"go_to_invite_by_continue_fire_notice\"}";
        shareWebContent.setImExtra(imExtra);
        shareWebContent.setDisableForward(false);
        shareWebContent.setUrl("sslocal://polaris/proxy?scene_key=ds_driving_popup&ug_activity_id=mango_ever_fission&source=message_card_download_invitation");
        ShareWebContent.UIExtraInfo uIExtraInfo = new ShareWebContent.UIExtraInfo();
        uIExtraInfo.bgColorRenderWay = 0;
        uIExtraInfo.descColor = "FFFE2C55";
        uIExtraInfo.titleColor = "FF161823";
        uIExtraInfo.dsInstalledDescColor = "99161823";
        uIExtraInfo.dsInstalledDescColorNight = "80FFFFFF";
        uIExtraInfo.titleColorNight = "E6FFFFFF";
        uIExtraInfo.descColorNight = "FFFE2C55";
        shareWebContent.setUiExtraInfo(uIExtraInfo);
        shareWebContent.setImage("https://lf3-static.bytednsdoc.com/obj/eden-cn/nuptpfnuhfbv/temp/logo-duoshan.png");
        shareWebContent.setDesc("点击下载");
        shareWebContent.isCard = false;
        ShareWebContent shareWebContent2 = new ShareWebContent();
        shareWebContent2.setTitle("邀请你来多闪完成任务");
        shareWebContent2.setMsgTrack("26");
        shareWebContent2.setAweType(2617);
        shareWebContent2.setType(2617);
        ShareWebContent.ImExtra imExtra2 = new ShareWebContent.ImExtra();
        imExtra2.dsInstalledDesc = "打开多闪";
        imExtra2.imCardTrackDataStr = "{\"card_source\":\"go_to_invite_by_19pv_notice\"}";
        shareWebContent2.setImExtra(imExtra2);
        shareWebContent2.setDisableForward(false);
        shareWebContent2.setUrl("sslocal://polaris/proxy?scene_key=ds_driving_popup&ug_activity_id=mango_ever_fission&source=message_card_download_invitation");
        ShareWebContent.UIExtraInfo uIExtraInfo2 = new ShareWebContent.UIExtraInfo();
        uIExtraInfo2.bgColorRenderWay = 0;
        uIExtraInfo2.descColor = "FFFE2C55";
        uIExtraInfo2.titleColor = "FF161823";
        uIExtraInfo2.dsInstalledDescColor = "99161823";
        uIExtraInfo2.dsInstalledDescColorNight = "80FFFFFF";
        uIExtraInfo2.titleColorNight = "E6FFFFFF";
        uIExtraInfo2.descColorNight = "FFFE2C55";
        shareWebContent2.setUiExtraInfo(uIExtraInfo2);
        shareWebContent2.setImage("https://lf3-static.bytednsdoc.com/obj/eden-cn/nuptpfnuhfbv/temp/logo-duoshan.png");
        shareWebContent2.setDesc("点击下载");
        shareWebContent2.isCard = false;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("go_to_invite_by_continue_fire_notice", shareWebContent), TuplesKt.to("go_to_invite_by_19pv_notice", shareWebContent2));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(211));
    }
}
