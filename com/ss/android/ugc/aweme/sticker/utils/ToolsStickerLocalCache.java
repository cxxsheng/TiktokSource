package com.ss.android.ugc.aweme.sticker.utils;

import X.C0TIK;
import X.C2317371Fga;
import X.C422910GbO;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes11.dex */
public final class ToolsStickerLocalCache {
    public static final Keva LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static LinkedList LIZIZ() {
        return (LinkedList) LIZIZ.getValue();
    }

    static {
        Keva repo = Keva.getRepo("tools_sticker_local_cache");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(490));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(489));
    }

    public static void LIZJ(PixelPlasticRequestId pixelPlasticRequestId) {
        if (!C422910GbO.LIZ() || pixelPlasticRequestId == null) {
            return;
        }
        LIZ(GsonUtil.toJson(pixelPlasticRequestId), "used_generic_effect_list_", (LinkedList) LIZJ.getValue());
    }

    public static void LIZ(String str, String str2, LinkedList linkedList) {
        String uid;
        TypeIntrinsics.asMutableCollection(linkedList).remove(str);
        int size = linkedList.size() - 30;
        if (size >= 0) {
            int i = 0;
            while (true) {
                if (linkedList.size() > 0) {
                    linkedList.removeLast();
                }
                if (i == size) {
                    break;
                } else {
                    i++;
                }
            }
        }
        linkedList.addFirst(str);
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null) {
            uid = currentUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(str2);
        keva.storeStringArray(StringBuilderCache.release(sb), (String[]) linkedList.toArray(new String[0]));
    }
}
