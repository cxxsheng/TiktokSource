package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FF8;
import X.C1754620veT;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SecUidOfIMUserManager {
    public static SecUidOfIMUserManager$subscribe$1 LIZ;
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = LIZIZ.get(str);
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        return str2;
    }

    public static void LJFF(String str) {
        String strLIZ;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "SecUidOfIMUserManager-syncSecUidToMain";
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
        if (iMUserLJJIFFI == null) {
            strLIZ = LIZIZ(str);
        } else {
            strLIZ = LIZ(iMUserLJJIFFI);
        }
        PlatformAbility.LIZIZ.getLegacy().LJJIZ(str, strLIZ);
    }

    public static String LIZ(IMUser iMUser) {
        if (iMUser != null && !TextUtils.isEmpty(iMUser.getUid())) {
            if (TextUtils.isEmpty(iMUser.getSecUid())) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = iMUser.getUid();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "SecUidOfIMUserManager-getSecUid";
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                if (iMUserLJJIFFI != null && !TextUtils.isEmpty(iMUserLJJIFFI.getSecUid())) {
                    return iMUserLJJIFFI.getSecUid();
                }
                return LIZIZ(iMUser.getUid());
            }
            return iMUser.getSecUid();
        }
        return "";
    }

    public static String LIZJ(String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long jLJ = C1754620veT.LJ(str);
        if (jLJ == -1) {
            return null;
        }
        String strValueOf = String.valueOf(jLJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(source);
        sb.append("-SecUidOfIMUserManager-getSecUidByConversionId");
        return LJ(strValueOf, StringBuilderCache.release(sb));
    }

    public static String LJ(String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String strLIZIZ = LIZIZ(str);
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(source);
            sb.append("-SecUidOfIMUserManager-getSecUidByUid");
            c0ff8.LIZJ(StringBuilderCache.release(sb));
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            if (iMUserLJJIFFI != null) {
                return iMUserLJJIFFI.getSecUid();
            }
            return null;
        }
        return strLIZIZ;
    }

    public static void LIZLLL(String str, String source, final Function1 function1) {
        Intrinsics.checkNotNullParameter(source, "source");
        String strLIZIZ = LIZIZ(str);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            function1.invoke(strLIZIZ);
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(source);
        sb.append("-SecUidOfIMUserManager-getSecUidByUid");
        c0ff8.LIZJ(StringBuilderCache.release(sb));
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager$getSecUidByUidFromDb$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                String secUid;
                IMUser iMUser2 = iMUser;
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    if (iMUser2 != null) {
                        secUid = iMUser2.getSecUid();
                    } else {
                        secUid = null;
                    }
                    function12.invoke(secUid);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
