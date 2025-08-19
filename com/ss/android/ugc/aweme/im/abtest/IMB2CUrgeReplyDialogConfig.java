package com.ss.android.ugc.aweme.im.abtest;

import X.C1919900zx3;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_b2c_urge_reply_dialog_config")
/* loaded from: classes33.dex */
public final class IMB2CUrgeReplyDialogConfig {
    public static final IMB2CUrgeReplyDialogConfig LIZ = new IMB2CUrgeReplyDialogConfig();

    @Group(isDefault = true, value = "默认配置")
    public static final C1919900zx3 LIZIZ = new C1919900zx3(2592000L, "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/0a5455edd12d0ae5a9bfdc106abdfce6.gif~tplv-7lppr0tkux-image.image", "可在会话设置页随时催促企业回复", "催促成功，企业将收到消息提醒，将尽快回复", "我知道了");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(363));
}
