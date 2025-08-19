package com.ss.android.ugc.aweme.socialnotice.session.config;

import X.AbstractC1861480yQp;
import X.C158E;
import X.C205139158s;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes37.dex */
public final class SocialNoticeConfigModel {
    public static final NoticeConfigApi LIZ;
    public static final Lazy LIZIZ;

    static {
        SocialNoticeConfigModel socialNoticeConfigModel = new SocialNoticeConfigModel();
        LIZ = (NoticeConfigApi) PlatformAbility.LIZIZ.getNetwork().LIZ(NoticeConfigApi.class, "https://aweme.snssdk.com");
        EventBusWrapper.register(socialNoticeConfigModel);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(642));
    }

    public static boolean LIZ(int i) {
        Keva keva = (Keva) LIZIZ.getValue();
        Integer numValueOf = Integer.valueOf(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurSecUserId());
        sb.append('_');
        sb.append(numValueOf);
        if (keva.getInt(StringBuilderCache.release(sb), 0) != 1) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onGroupUpdate(C158E event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (c205139158s.LIZIZ().LIZIZ()) {
            IMInternalProxy.get().getNoticeService().LIZ("interactive_session");
            IMInternalProxy.get().getNoticeService().LIZ("fans_session");
        }
        if (!c205139158s.LIZIZ().LIZIZ()) {
            IMInternalProxy.get().getNoticeService().LIZ("fans_interaction");
        }
    }

    public static void LIZIZ(int i, String str) {
        int i2;
        AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(str);
        if (abstractC1861480yQpLJ != null) {
            if (i == 1) {
                i2 = 50;
            } else {
                i2 = 0;
            }
            abstractC1861480yQpLJ.i = i2;
            IMInternalProxy.get().getNoticeService().LJI(abstractC1861480yQpLJ);
        }
    }
}
