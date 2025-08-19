package com.bytedance.bdp.live.livecontainer.base.schema;

import O.O;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class LiveSchemaChecker {
    public static final LiveSchemaChecker INSTANCE = new LiveSchemaChecker();

    public final LiveSchemaInfo.BdpsumCheckResult checkBdpSum(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return LiveSchemaInfo.BdpsumCheckResult.NONE;
        }
        if (str == null) {
            Intrinsics.throwNpe();
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&bdpsum="}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return LiveSchemaInfo.BdpsumCheckResult.NONE;
        }
        String str2 = (String) listSplit$default.get(1);
        String strLIZ = LIZ((String) listSplit$default.get(0));
        if (TextUtils.isEmpty(str2)) {
            return LiveSchemaInfo.BdpsumCheckResult.NONE;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            return LiveSchemaInfo.BdpsumCheckResult.ERROR;
        }
        if (Intrinsics.areEqual(str2, strLIZ)) {
            return LiveSchemaInfo.BdpsumCheckResult.NORMAL;
        }
        return LiveSchemaInfo.BdpsumCheckResult.ERROR;
    }

    public static String LIZ(String str) throws NoSuchAlgorithmException {
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "://", false, 2, (Object) null)) {
            Object[] array = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"://"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array != null) {
                String[] strArr = (String[]) array;
                if (strArr.length < 2) {
                    return "";
                }
                str2 = strArr[1];
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        new StringBuilder();
        if (str2 != null) {
            String strSubstring = str2.substring(0, 10);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strSubstring2 = str2.substring(10);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            String schemaMd5 = CharacterUtils.md5Hex(O.C(strSubstring, "bytetimordance", strSubstring2));
            if (TextUtils.isEmpty(schemaMd5)) {
                return "";
            }
            new StringBuilder();
            Intrinsics.checkExpressionValueIsNotNull(schemaMd5, "schemaMd5");
            String strSubstring3 = schemaMd5.substring(2, 6);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strSubstring4 = schemaMd5.substring(20, 23);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return O.C(strSubstring3, strSubstring4);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
