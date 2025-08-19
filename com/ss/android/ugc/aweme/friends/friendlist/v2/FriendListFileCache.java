package com.ss.android.ugc.aweme.friends.friendlist.v2;

import X.C1360870lPO;
import Y.AConsumerS114S0100000_27;
import Y.AOSubscribeS773S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FriendListFileCache {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZJ() {
        File fileLIZIZ = LIZIZ();
        if (fileLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLIZIZ.getPath());
            sb.append(File.separator);
            sb.append("friend_list_index");
            return new File(StringBuilderCache.release(sb));
        }
        return null;
    }

    public static List LIZLLL() {
        File fileLIZJ = LIZJ();
        if (fileLIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String strLJ = FileUtils.LJ(fileLIZJ, "UTF-8");
        if (strLJ != null && strLJ.length() != 0) {
            return StringsKt__StringsKt.split$default((CharSequence) strLJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static File LIZIZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null || !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath());
        String str = File.separator;
        sb.append(str);
        sb.append("familiar");
        sb.append(str);
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "default";
        }
        sb.append(curUserId);
        File file = new File(StringBuilderCache.release(sb));
        try {
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.fri3.v2.fri10", "famcadir", "java/lang/SecurityException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        return file;
    }

    public static Disposable LIZ(List uids) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        return Observable.create(new AOSubscribeS773S0100000_27(uids, 0)).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04Z4
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(350), 50));
    }

    public static void LJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        FriendsListUtils.LIZ.LIZJ("缓存中移除朋友");
        Single singleCreate = Single.create(C1360870lPO.LIZ);
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        singleCreate.toObservable().subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS55S1000000_4(uid, 6), 50), new AConsumerS114S0100000_27((Function1) AFLambdaS365S0000000_12.get$arr$(279), 50));
    }
}
