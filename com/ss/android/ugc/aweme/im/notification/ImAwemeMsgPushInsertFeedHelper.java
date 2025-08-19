package com.ss.android.ugc.aweme.im.notification;

import X.C0FF8;
import X.C0M1D;
import X.C1BQH;
import android.app.Activity;
import android.util.LruCache;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImInsertAwemeTopKSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS7S3200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class ImAwemeMsgPushInsertFeedHelper {
    public static boolean LIZJ;
    public static final Map<String, Integer> LIZ = new LinkedHashMap();
    public static final LruCache<Long, Message> LIZIZ = new LruCache<>(10);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(225));

    public static boolean LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof IMainActivity) {
            MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
            if (!mainActivityTabServiceLJI.LJFF(currentActivity)) {
                C1BQH c1bqhLIZ = C0M1D.LIZ((FragmentActivity) currentActivity);
                if (!mainActivityTabServiceLJI.LIZLLL(currentActivity) && !mainActivityTabServiceLJI.LIZIZ(currentActivity) && !mainActivityTabServiceLJI.LLIIL(currentActivity) && !mainActivityTabServiceLJI.U(currentActivity) && !mainActivityTabServiceLJI.b0(currentActivity) && !mainActivityTabServiceLJI.LJ(currentActivity)) {
                    if (c1bqhLIZ != null && Intrinsics.areEqual(c1bqhLIZ.sc(), "USER")) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(Message message, String aid, String str, String str2, String str3) {
        IMFPageAbility iMFPageAbility;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!TopKFriendsManager.LJI(((Number) ABImInsertAwemeTopKSettings.LIZ.getValue()).intValue() - 1, str2)) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (LIZ() && PlatformAbility.LIZIZ.getFamiliarTab().LLIIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            objectRef.element = "FAMILIAR";
        } else if (LIZ()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof IMainActivity) && MainActivityTabServiceImpl.LJI().LIZLLL(currentActivity) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
                objectRef.element = "RECOMMEND";
            }
        }
        if (objectRef.element == 0) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ImPushWidget-dismiss";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS7S3200000_41(str3, (String) message, (Message) aid, (String) objectRef, (Ref.ObjectRef<String>) str, (String) 2));
    }
}
