package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C1695330u6q;
import X.C1695730u7U;
import X.C1700320uEt;
import X.InterfaceC1697150u9m;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FromGroupIdInterceptor implements IMobInterceptor {
    public static volatile FromGroupIdInterceptor LIZIZ;
    public final C1700320uEt LIZ = new C1700320uEt(false);

    public static FromGroupIdInterceptor LJ() {
        if (LIZIZ == null) {
            synchronized (FromGroupIdInterceptor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FromGroupIdInterceptor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final void LIZJ(InterfaceC1697150u9m currentContext, String currentKey) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Aweme aweme;
        String playletFromGroupId;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        if (Intrinsics.areEqual(currentKey, "from_group_id") && (obj instanceof Aweme)) {
            Aweme aweme2 = (Aweme) obj;
            if (aweme2.isCopyRightLongVideo()) {
                if (Intrinsics.areEqual(C1695730u7U.LJIIZILJ(aweme2), currentContext.getParams("long_video_from_album_id"))) {
                    return false;
                }
                return true;
            }
        }
        String playletFromGroupId2 = null;
        if (!this.LIZ.LIZ(ActivityStack.getTopActivity(), null) || !currentContext.LJIILLIIL()) {
            return false;
        }
        if (obj instanceof Aweme) {
            Aweme aweme3 = (Aweme) obj;
            if (aweme3.getAid() != null && str != null) {
                if (!TextUtils.isEmpty(aweme3.getPlayletFromGroupId())) {
                    return false;
                }
                if (aweme3.getPlayletFromGroupId() == null) {
                    return true;
                }
                Intrinsics.areEqual(aweme3.getPlayletFromGroupId(), str);
                return true;
            }
        } else if (obj instanceof C1695330u6q) {
            Object obj2 = ((C1695330u6q) obj).LJIL;
            if ((obj2 instanceof Aweme) && (aweme = (Aweme) obj2) != null && aweme.getAid() != null && str != null) {
                if (aweme != null) {
                    playletFromGroupId = aweme.getPlayletFromGroupId();
                } else {
                    playletFromGroupId = null;
                }
                if (!TextUtils.isEmpty(playletFromGroupId)) {
                    return false;
                }
                if (aweme == null || aweme.getPlayletFromGroupId() == null) {
                    return true;
                }
                if (aweme != null) {
                    playletFromGroupId2 = aweme.getPlayletFromGroupId();
                }
                Intrinsics.areEqual(playletFromGroupId2, str);
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZLLL(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Aweme aweme;
        String playletFromGroupId;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        if (Intrinsics.areEqual(currentKey, "from_group_id") && (obj instanceof Aweme)) {
            Aweme aweme2 = (Aweme) obj;
            if (aweme2.isCopyRightLongVideo()) {
                if (!Intrinsics.areEqual(C1695730u7U.LJIIZILJ(aweme2), currentContext.getParams("long_video_from_album_id"))) {
                    return true;
                }
                return false;
            }
        }
        String playletFromGroupId2 = null;
        if (!this.LIZ.LIZ(ActivityStack.getTopActivity(), null) || !currentContext.LJIILLIIL()) {
            return false;
        }
        if (obj instanceof Aweme) {
            Aweme aweme3 = (Aweme) obj;
            if (aweme3.getAid() == null || str == null || !TextUtils.isEmpty(aweme3.getPlayletFromGroupId())) {
                return false;
            }
            if (aweme3.getPlayletFromGroupId() == null || Intrinsics.areEqual(aweme3.getPlayletFromGroupId(), str)) {
                return true;
            }
            return false;
        }
        if (!(obj instanceof C1695330u6q)) {
            return true;
        }
        Object obj2 = ((C1695330u6q) obj).LJIL;
        if ((obj2 instanceof Aweme) && (aweme = (Aweme) obj2) != null && aweme.getAid() != null && str != null) {
            if (aweme != null) {
                playletFromGroupId = aweme.getPlayletFromGroupId();
            } else {
                playletFromGroupId = null;
            }
            if (!TextUtils.isEmpty(playletFromGroupId)) {
                return false;
            }
            if (aweme == null || aweme.getPlayletFromGroupId() == null) {
                return true;
            }
            if (aweme != null) {
                playletFromGroupId2 = aweme.getPlayletFromGroupId();
            }
            if (Intrinsics.areEqual(playletFromGroupId2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        Aweme aweme;
        String playletFromGroupId;
        String playletFromGroupId2;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        String playletFromGroupId3 = null;
        if (this.LIZ.LIZ(ActivityStack.getTopActivity(), null) && currentContext.LJIILLIIL()) {
            if (obj instanceof Aweme) {
                Aweme aweme2 = (Aweme) obj;
                String playletFromGroupId4 = aweme2.getPlayletFromGroupId();
                if (playletFromGroupId4 != null && playletFromGroupId4.length() != 0 && !Intrinsics.areEqual(aweme2.getPlayletFromGroupId(), str)) {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("from_group_id", aweme2.getPlayletFromGroupId()), TuplesKt.to("playlet_from_group_id", currentContext.LJII()));
                }
            } else if (obj instanceof C1695330u6q) {
                Object obj2 = ((C1695330u6q) obj).LJIL;
                if ((obj2 instanceof Aweme) && (aweme = (Aweme) obj2) != null && (playletFromGroupId = aweme.getPlayletFromGroupId()) != null && playletFromGroupId.length() != 0) {
                    if (aweme != null) {
                        playletFromGroupId2 = aweme.getPlayletFromGroupId();
                    } else {
                        playletFromGroupId2 = null;
                    }
                    if (!Intrinsics.areEqual(playletFromGroupId2, str)) {
                        Pair[] pairArr = new Pair[2];
                        if (aweme != null) {
                            playletFromGroupId3 = aweme.getPlayletFromGroupId();
                        }
                        pairArr[0] = TuplesKt.to("from_group_id", playletFromGroupId3);
                        pairArr[1] = TuplesKt.to("playlet_from_group_id", currentContext.LJII());
                        return MapsKt__MapsKt.mapOf(pairArr);
                    }
                }
            }
        }
        return null;
    }
}
