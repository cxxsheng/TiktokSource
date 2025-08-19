package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1865830yXq;
import X.C568800MCl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_unread_share_video")
/* loaded from: classes31.dex */
public final class AbTestUnReadFeedExp {
    public static final AbTestUnReadFeedExp LIZ = new AbTestUnReadFeedExp();

    @Group(isDefault = true, value = "对照组：线上方式")
    public static final C1865830yXq LIZIZ = new C1865830yXq(0, 0, 0);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(436));

    public final boolean LIZ(Aweme aweme, String str) {
        if (!LIZJ(aweme, str, null, false) || !LIZLLL(aweme, null)) {
            return false;
        }
        return true;
    }

    public final Long LIZIZ(Aweme aweme, String str) {
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        if (!LJ(this, aweme, str, false, false, 28) || aweme == null || (iMShareStruct = aweme.imShare) == null || (list = iMShareStruct.shareRecords) == null || (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
            return null;
        }
        return Long.valueOf(iMShareRecordStruct.fromUid);
    }

    public static boolean LIZLLL(Aweme aweme, Function1 function1) {
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        List<IMShareRecordStruct> list2;
        IMShareRecordStruct iMShareRecordStruct2;
        if (aweme == null || (iMShareStruct = aweme.imShare) == null || (list = iMShareStruct.shareRecords) == null || (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || Long.valueOf(iMShareRecordStruct.fromUid) == null) {
            return false;
        }
        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
        if (relationLabel != null && relationLabel.getType() == 93) {
            IMShareStruct iMShareStruct2 = aweme.imShare;
            if (iMShareStruct2 != null && (list2 = iMShareStruct2.shareRecords) != null && (iMShareRecordStruct2 = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                if (PlatformAbility.LIZIZ.getAwemeMain().m0(Long.valueOf(iMShareRecordStruct2.messageId))) {
                    if (function1 != null) {
                        function1.invoke("isMsgRecalled");
                    }
                    return false;
                }
            }
            return true;
        }
        if (function1 != null) {
            function1.invoke("relationLabel.type!= 93");
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme, String str, Function1 function1, boolean z) {
        if (aweme != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getCommonFeed().LJFF(aweme, str)) {
                if (function1 != null) {
                    function1.invoke("tag_reverse");
                }
                return false;
            }
            if (z && platformAbility.getCommonFeed().LJIIIIZZ(aweme, str)) {
                if (function1 != null) {
                    function1.invoke("button_reverse");
                }
                return false;
            }
        }
        if (((C1865830yXq) LIZJ.getValue()).LIZLLL() != 1) {
            if (function1 != null) {
                function1.invoke("experiment");
            }
            return false;
        }
        if (!C568800MCl.LJ()) {
            if (function1 != null) {
                function1.invoke("not_login");
            }
            return false;
        }
        if (!PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            return true;
        }
        if (function1 != null) {
            function1.invoke("teen_mode_on");
        }
        return false;
    }

    public static boolean LJ(AbTestUnReadFeedExp abTestUnReadFeedExp, Aweme aweme, String str, boolean z, boolean z2, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        abTestUnReadFeedExp.getClass();
        if (!z && !Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "homepage_familiar")) {
            return false;
        }
        return LIZJ(aweme, str, null, z2);
    }
}
