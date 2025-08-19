package com.ss.android.ugc.aweme.ml.video.db;

import X.C09CK;
import X.C1785820wSn;
import X.C2310908um;
import Y.AConsumerS92S0100000_4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ml.video.ab.LVideoSkipOpt;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.ml.video.db.MLVideoDatabase;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AlbumExtDao {
    public static final ConcurrentHashMap<String, C1785820wSn> LIZ = new ConcurrentHashMap<>();

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        sb.append(curUserId);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str) {
        Object next;
        if (str.length() == 0) {
            return false;
        }
        Iterator<T> it = C2310908um.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C09CK) next).LIZ, "long_video_play_skip")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C09CK c09ck = (C09CK) next;
        if (c09ck != null) {
            if (c09ck.LIZIZ == 1) {
                return true;
            }
            if (c09ck.LIZIZ == 2) {
                return false;
            }
        }
        C1785820wSn c1785820wSn = LIZ.get(LIZJ(str));
        if (c1785820wSn != null && c1785820wSn.LJ == 1) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(String str) {
        Object next;
        boolean z;
        C1785820wSn c1785820wSn;
        if (str == null) {
            return "off";
        }
        Iterator<T> it = C2310908um.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C09CK) next).LIZ, "long_video_play_skip")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C09CK c09ck = (C09CK) next;
        if (c09ck != null && c09ck.LIZIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "on";
        }
        if ((c09ck != null && c09ck.LIZIZ == 2) || (c1785820wSn = LIZ.get(LIZJ(str))) == null || c1785820wSn.LJ != 1) {
            return "off";
        }
        return "on";
    }

    public static void LJ(final C1785820wSn c1785820wSn) {
        Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.1BoO
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MLVideoDatabase.LIZ.LIZJ().LIZJ(c1785820wSn);
                AlbumExtDao.LIZ.put(AlbumExtDao.LIZJ(c1785820wSn.LIZJ), c1785820wSn);
                it.onSuccess(Boolean.TRUE);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(445), 27), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(446), 27)), "subscribe(...)");
    }

    public static void LIZ(final String str, Function0 onFinish) {
        Object next;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (!LVideoSkipOpt.LIZ()) {
            onFinish.invoke();
            return;
        }
        if (str.length() == 0) {
            onFinish.invoke();
            return;
        }
        Iterator<T> it = C2310908um.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C09CK) next).LIZ, "long_video_play_skip")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C09CK c09ck = (C09CK) next;
        if (c09ck != null && (c09ck.LIZIZ == 1 || c09ck.LIZIZ == 2)) {
            onFinish.invoke();
        } else {
            if (LIZ.get(LIZJ(str)) != null) {
                onFinish.invoke();
                return;
            }
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.1BoN
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C1785820wSn> it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    String str2 = str;
                    if (str2 != null && str2.length() != 0) {
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        if (curUserId == null) {
                            curUserId = "0";
                        }
                        MLVideoDatabase mLVideoDatabase = MLVideoDatabase.LIZ;
                        C1785820wSn c1785820wSnLIZIZ = mLVideoDatabase.LIZJ().LIZIZ(curUserId, str);
                        if (c1785820wSnLIZIZ == null) {
                            mLVideoDatabase.LIZJ().LIZ(new C1785820wSn(0, 0, 0, curUserId, str));
                            c1785820wSnLIZIZ = mLVideoDatabase.LIZJ().LIZIZ(curUserId, str);
                            if (c1785820wSnLIZIZ == null) {
                                it2.onError(new Exception("entity query error"));
                                return;
                            }
                        }
                        AlbumExtDao.LIZ.put(AlbumExtDao.LIZJ(str), c1785820wSnLIZIZ);
                        it2.onSuccess(c1785820wSnLIZIZ);
                        return;
                    }
                    it2.onError(new Exception("album_id can not be null!"));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            Intrinsics.checkNotNullExpressionValue(singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(onFinish, (Function0<Unit>) 592), 27), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(onFinish, (Function0<Unit>) 593), 27)), "subscribe(...)");
        }
    }
}
