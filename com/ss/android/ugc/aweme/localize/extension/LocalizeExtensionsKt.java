package com.ss.android.ugc.aweme.localize.extension;

import X.C377430EkE;
import X.C378090ElI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeExtensionsKt {
    public static final C378090ElI<List<User>> LIZ(C378090ElI<List<C377430EkE>> c378090ElI) {
        Intrinsics.checkNotNullParameter(c378090ElI, "<this>");
        return c378090ElI.LIZJ((LocalizeExtensionsKt$toUserResponse$1) new Function1<List<? extends C377430EkE>, List<? extends User>>() { // from class: com.ss.android.ugc.aweme.localize.extension.LocalizeExtensionsKt$toUserResponse$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends User> invoke(List<? extends C377430EkE> list) {
                return invoke2((List<C377430EkE>) list);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final List<User> invoke2(List<C377430EkE> rowList) {
                String message;
                Intrinsics.checkNotNullParameter(rowList, "rowList");
                ArrayList arrayList = new ArrayList();
                loop0: while (true) {
                    message = "";
                    for (C377430EkE c377430EkE : rowList) {
                        Intrinsics.checkNotNullParameter(c377430EkE, "<this>");
                        User user = new User();
                        user.setUid(c377430EkE.LIZ);
                        ALambdaS945S0100000_8 aLambdaS945S0100000_8 = new ALambdaS945S0100000_8(user, 71);
                        Object obj = ((LinkedHashMap) c377430EkE.LIZIZ).get(LocalizeUserEntity.class);
                        if (obj != null) {
                            aLambdaS945S0100000_8.invoke(LocalizeUserEntity.class, obj);
                        }
                        for (Map.Entry entry : ((LinkedHashMap) c377430EkE.LIZIZ).entrySet()) {
                            Object value = entry.getValue();
                            if (value != null && !Intrinsics.areEqual(entry.getKey(), LocalizeUserEntity.class)) {
                                aLambdaS945S0100000_8.invoke(entry.getKey(), value);
                            }
                        }
                        Result.m1866constructorimpl(user);
                        if (Result.m1873isSuccessimpl(user)) {
                            arrayList.add(user);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(user);
                        if (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) != null) {
                        }
                    }
                }
                if (message.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UnionRow to UserResponse failed ");
                    sb.append(message);
                    RelationLog.i("localize_log_ext", StringBuilderCache.release(sb));
                }
                return arrayList;
            }
        });
    }
}
