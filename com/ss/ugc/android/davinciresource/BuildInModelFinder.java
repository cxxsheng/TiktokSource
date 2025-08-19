package com.ss.ugc.android.davinciresource;

import O.O;
import android.content.Context;
import android.content.res.AssetManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.IBuildInModelFinder;
import java.io.InputStream;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class BuildInModelFinder extends IBuildInModelFinder {
    public static final Companion Companion = new Companion();
    public final Context applicationContext;

    public static final class Companion {
    }

    public BuildInModelFinder(Context context) {
        this.applicationContext = context;
    }

    private final String getVersionOfModel(String str) {
        int iLastIndexOfRegex = lastIndexOfRegex(str, "_v[0-9]");
        int iLastIndexOfRegex2 = lastIndexOfRegex(str, "\\.model|_model|\\.dat");
        if (iLastIndexOfRegex > 0) {
            int i = iLastIndexOfRegex + 2;
            if (str != null) {
                String strSubstring = str.substring(i, iLastIndexOfRegex2);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        return "1.0";
    }

    private final String getNameOfModel(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        int iLastIndexOfRegex = lastIndexOfRegex(str, "_v[0-9]");
        int i = iLastIndexOf$default + 1;
        if (substringSafetyCheck(str, i, iLastIndexOfRegex)) {
            if (str != null) {
                String strSubstring = str.substring(i, iLastIndexOfRegex);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        int iLastIndexOfRegex2 = lastIndexOfRegex(str, "\\.model|_model|\\.dat");
        if (iLastIndexOfRegex2 > 0 && iLastIndexOfRegex2 > iLastIndexOf$default) {
            if (str != null) {
                String strSubstring2 = str.substring(i, iLastIndexOfRegex2);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring2;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring3 = str.substring(i, str.length());
        Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring3;
    }

    private final int getSizeOfModel(String str) throws NumberFormatException {
        int iLastIndexOfRegex;
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "size", false, 2, (Object) null)) {
            return 0;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "size", 0, false, 6, (Object) null);
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "md5", false, 2, (Object) null)) {
            iLastIndexOfRegex = lastIndexOfRegex(str, "_md5");
        } else {
            iLastIndexOfRegex = lastIndexOfRegex(str, "\\.model|_model|\\.dat");
        }
        int i = -1;
        if (iLastIndexOf$default >= iLastIndexOfRegex) {
            return -1;
        }
        int i2 = iLastIndexOf$default + 4;
        if (str != null) {
            String strSubstring = str.substring(i2, iLastIndexOfRegex);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            try {
                i = Integer.parseInt(strSubstring);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.davinciresource.BuildInModelFinder", "getSizeOfModel", "java/lang/Exception", ProfileManager.VERSION);
                return i;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public final boolean exists(String str) {
        Object objCreateFailure;
        try {
            AssetManager assets = this.applicationContext.getAssets();
            try {
                new StringBuilder();
                objCreateFailure = assets.open(O.C(BuildInModelFinderKt.joinFileSeperator("model"), str), 2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.a.davinciresource.BuildInModelFinder", "exists", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            InputStream inputStream = (InputStream) objCreateFailure;
            if (inputStream != null) {
                try {
                    inputStream.close();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return true;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.u.a.davinciresource.BuildInModelFinder", "exists", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.davinciresource.BuildInModelFinder", "exists", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.ss.ugc.android.davinciresource.BuildInModelFinder] */
    @Override // com.ss.ugc.android.davinciresource.jni.IBuildInModelFinder
    public String findModelUri(String str) {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        BuildInModelFinder buildInModelFinder;
        int iLastIndexOf$default;
        boolean z2 = true;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "asset://not_found";
        }
        try {
            iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.davinciresource.BuildInModelFinder", "findModelUri", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (str != null) {
            objCreateFailure = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(objCreateFailure, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Result.m1866constructorimpl(objCreateFailure);
            String str2 = "";
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            String str3 = (String) objCreateFailure;
            ?? sb = new StringBuilder("model");
            if (str3.length() <= 0) {
                z2 = false;
            }
            if (z2) {
                str2 = "/" + str3;
            }
            sb.append(str2);
            String string = sb.toString();
            Object obj = null;
            try {
                sb = this;
                String[] list = sb.applicationContext.getAssets().list(string);
                if (list != null) {
                    objCreateFailure2 = ArraysKt___ArraysKt.toList(list);
                } else {
                    objCreateFailure2 = null;
                }
                Result.m1866constructorimpl(objCreateFailure2);
                buildInModelFinder = sb;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.u.a.davinciresource.BuildInModelFinder", "findModelUri", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                buildInModelFinder = sb;
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            List<String> list2 = (List) obj;
            String nameOfModel = buildInModelFinder.getNameOfModel(str);
            if (list2 != null) {
                for (String it : list2) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (Intrinsics.areEqual(buildInModelFinder.getNameOfModel(it), nameOfModel)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("asset://");
                        sb2.append(string);
                        sb2.append('/');
                        sb2.append(it);
                        return StringBuilderCache.release(sb2);
                    }
                }
            }
            if (!buildInModelFinder.exists("model/" + str)) {
                return "asset://not_found";
            }
            return "asset://model/" + str;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    private final int lastIndexOfRegex(String str, String str2) {
        if (str == null || str2 == null) {
            return -1;
        }
        Sequence sequenceFindAll$default = Regex.findAll$default(new Regex(str2), str, 0, 2, null);
        if (!sequenceFindAll$default.iterator().hasNext()) {
            return -1;
        }
        return ((MatchResult) SequencesKt___SequencesKt.last(sequenceFindAll$default)).getRange().getFirst();
    }

    private final boolean substringSafetyCheck(String str, int i, int i2) {
        if (StringsKt__StringsKt.isBlank(str) || i < 0 || i2 < 0 || i >= i2 || i >= str.length() || i2 > str.length()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IBuildInModelFinder
    public boolean isBuildInModel(String str, String str2, int i) {
        if (str == null || StringsKt__StringsKt.isBlank(str) || !exists(str)) {
            return false;
        }
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && Float.compare(Float.parseFloat(getVersionOfModel(str)), Float.parseFloat(str2)) != 0) {
            return false;
        }
        if (i < 0 || getSizeOfModel(str) == i) {
            return true;
        }
        return false;
    }
}
