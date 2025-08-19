package com.ss.android.ugc.aweme.im.service.sub.emoji;

import X.C1730050v0q;
import X.C1737610vD2;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C20433714qi;
import X.C774370UJc;
import X.InterfaceC19388710mY;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiBiz {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(710));

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.0urK
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAccount().LJIILLIIL();
                if (i != 3) {
                    platformAbility.getAccount().LJIIJ();
                    if (i != 2) {
                        return;
                    }
                }
                Lazy lazy = XEmojiBiz.LIZ;
                EmojiServiceProxy.get().LJJIJ();
                C1737610vD2.LIZ.LIZ();
            }
        });
    }

    public static boolean LIZLLL() {
        List<XEmoji> allXEmojis;
        ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
        if (resourceConfig == null || !resourceConfig.LJLIL()) {
            EmojiServiceProxy.get().LJJIJ();
            XEmojiRawData xEmojiRawDataLIZJ = C1737610vD2.LIZ.LIZJ();
            if ((xEmojiRawDataLIZJ == null || (allXEmojis = xEmojiRawDataLIZJ.getAllXEmojis()) == null || allXEmojis.size() <= 0) && !EmojiServiceProxy.get().LJIJ()) {
                return false;
            }
        }
        return true;
    }

    public static UrlModel LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(C1740710vI2.LIZJ().getPackageName());
        sb.append('/');
        sb.append(R.drawable.im_ic_rip_media);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        arrayList.add(string);
        urlModel.setUrlList(arrayList);
        return urlModel;
    }

    public static boolean LJ(BaseContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.getType() == 5101) {
            EmojiServiceProxy.get().LJJIJ();
            if (!C1737610vD2.LIZ.LIZLLL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(EmojiContent content) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(content, "content");
        EmojiServiceProxy.get().LJJIJ();
        C1737610vD2 c1737610vD2 = C1737610vD2.LIZ;
        if (!c1737610vD2.LIZLLL()) {
            return false;
        }
        EmojiServiceProxy.get().LJJIJ();
        if (!c1737610vD2.LJ() || content.getType() != 5101 || LIZLLL()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis + jLongValue;
        if (C1754050vdY.LJ().LIZ.getLong("key_xmoji_footer_guide_show_time", 0L) == 0) {
            C1754050vdY.LJ().LIZ.storeLong("key_xmoji_footer_guide_show_time", j);
        } else if (j - r4 >= ((Number) LIZ.getValue()).floatValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(IXEmojiBiz$LongClickOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        EmojiServiceProxy.get().LJJIJ();
        if (!C1737610vD2.LIZ.LIZLLL()) {
            return false;
        }
        int i = C774370UJc.LIZ[option.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (EmojiXEmojiSetting.LIZ().LIZLLL() != 1) {
                    return false;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (EmojiXEmojiSetting.LIZ().LIZJ() != 1) {
            return false;
        }
        return true;
    }
}
