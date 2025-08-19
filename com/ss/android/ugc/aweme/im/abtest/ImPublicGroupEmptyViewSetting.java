package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_public_group_empty_view_setting")
/* loaded from: classes31.dex */
public final class ImPublicGroupEmptyViewSetting {

    @Group(isDefault = true, value = "线上")
    public static final PublicGroupEmptyViewConfig LIZ;
    public static final Lazy LIZIZ;

    static {
        PublicGroupEmptyViewConfig publicGroupEmptyViewConfig = new PublicGroupEmptyViewConfig();
        publicGroupEmptyViewConfig.setTitle("暂无公开群");
        publicGroupEmptyViewConfig.setDes("公开群可用于更多人的兴趣沟通与内容讨论");
        ArrayList arrayList = new ArrayList();
        PublicGroupEmptyViewDetail publicGroupEmptyViewDetail = new PublicGroupEmptyViewDetail();
        publicGroupEmptyViewDetail.setIcon("https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/4f00db3dc2b93928a83856afc0cb2346.png~tplv-7lppr0tkux-image.image");
        publicGroupEmptyViewDetail.setTitle("多种群成员招募方式");
        publicGroupEmptyViewDetail.setDes("通过展示在个人主页、直播间等方式招募成员");
        arrayList.add(publicGroupEmptyViewDetail);
        PublicGroupEmptyViewDetail publicGroupEmptyViewDetail2 = new PublicGroupEmptyViewDetail();
        publicGroupEmptyViewDetail2.setIcon("https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/e5a7e92ee7c0693e4ceee36cb8131b4d.png~tplv-7lppr0tkux-image.image");
        publicGroupEmptyViewDetail2.setTitle("更高人数上限");
        publicGroupEmptyViewDetail2.setDes("最多可容纳 500 名群成员");
        arrayList.add(publicGroupEmptyViewDetail2);
        PublicGroupEmptyViewDetail publicGroupEmptyViewDetail3 = new PublicGroupEmptyViewDetail();
        publicGroupEmptyViewDetail3.setIcon("https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/3b51945ead8204d8b4610c7d3195dee8.png~tplv-7lppr0tkux-image.image");
        publicGroupEmptyViewDetail3.setTitle("分享群聊");
        publicGroupEmptyViewDetail3.setDes("支持二维码、群号等多种分享方式");
        arrayList.add(publicGroupEmptyViewDetail3);
        publicGroupEmptyViewConfig.setList(arrayList);
        LIZ = publicGroupEmptyViewConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(313));
    }
}
