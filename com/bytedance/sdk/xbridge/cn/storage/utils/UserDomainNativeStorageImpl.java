package com.bytedance.sdk.xbridge.cn.storage.utils;

import X.C1146850fqC;
import X.C1152170fym;
import X.C1152480fzH;
import X.C2369891Hj6;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UserDomainNativeStorageImpl implements IUserDomainNativeStorage {
    public static final Companion LIZIZ = new Companion();
    public final Context LIZ;

    public static final class Companion extends C1152170fym<UserDomainNativeStorageImpl, Context> {
        public Companion() {
            super(AnonymousClass1.INSTANCE);
        }

        /* renamed from: com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeStorageImpl$Companion$1, reason: invalid class name */
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Context, UserDomainNativeStorageImpl> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, UserDomainNativeStorageImpl.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final UserDomainNativeStorageImpl invoke(Context context) {
                return new UserDomainNativeStorageImpl(context);
            }
        }
    }

    public UserDomainNativeStorageImpl(Context context) {
        this.LIZ = context;
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage
    public final Set<String> LIZ(String storageName) {
        Map<String, ?> all;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(storageName, "storageName");
        SharedPreferences sharedPreferencesLIZJ = LIZJ(storageName);
        if (sharedPreferencesLIZJ == null || (all = sharedPreferencesLIZJ.getAll()) == null || (setKeySet = all.keySet()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return setKeySet;
    }

    public final SharedPreferences LIZJ(String str) {
        Context context = this.LIZ;
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_xbridge_storage");
            return KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage
    public final String getUserDomainStorageName(String appId, String userId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (appId.length() != 0 && userId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userId);
            sb.append("appId_");
            sb.append(appId);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage
    public final Pair<Boolean, Boolean> LIZIZ(String storageName, String key) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        Intrinsics.checkNotNullParameter(storageName, "storageName");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferencesLIZJ = LIZJ(storageName);
        if (sharedPreferencesLIZJ == null) {
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        if (!sharedPreferencesLIZJ.contains(key)) {
            Boolean bool2 = Boolean.FALSE;
            return new Pair<>(bool2, bool2);
        }
        SharedPreferences sharedPreferencesLIZJ2 = LIZJ(storageName);
        if (sharedPreferencesLIZJ2 != null && (editorEdit = sharedPreferencesLIZJ2.edit()) != null && (editorRemove = editorEdit.remove(key)) != null) {
            editorRemove.apply();
            if (Unit.INSTANCE != null) {
                Boolean bool3 = Boolean.TRUE;
                return new Pair<>(bool3, bool3);
            }
        }
        return new Pair<>(Boolean.TRUE, Boolean.FALSE);
    }

    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage
    public final Triple<Boolean, Boolean, Object> getUserDomainStorageItem(String storageName, String key, String str, String str2) {
        String str3;
        Object obj;
        String str4;
        Intrinsics.checkNotNullParameter(storageName, "storageName");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferencesLIZJ = LIZJ(storageName);
        String str5 = "unknown";
        if (sharedPreferencesLIZJ == null) {
            if (str != null) {
                str5 = str;
            }
            XBridgeInjectLogger.i(str5, "The storage of uid is not exist. So data is not exist.", "BridgeProcessing", str2);
            Boolean bool = Boolean.FALSE;
            return new Triple<>(bool, bool, null);
        }
        if (!sharedPreferencesLIZJ.contains(key)) {
            if (str != null) {
                str5 = str;
            }
            XBridgeInjectLogger.i(str5, "Data is not exist.", "BridgeProcessing", str2);
            Boolean bool2 = Boolean.FALSE;
            return new Triple<>(bool2, bool2, null);
        }
        String str6 = "";
        String string = sharedPreferencesLIZJ.getString(key, "");
        boolean z = false;
        if (string != null && string.length() != 0) {
            try {
                Gson gson = C1146850fqC.LIZ;
                if (string != null) {
                    str6 = string;
                }
                C1152480fzH c1152480fzH = (C1152480fzH) C1146850fqC.LIZ(str6, C1152480fzH.class);
                Long lLIZIZ = c1152480fzH.LIZIZ();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (str == null) {
                    str3 = "unknown";
                } else {
                    str3 = str;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expiredTime:");
                if (lLIZIZ != null) {
                    obj = lLIZIZ;
                } else {
                    obj = "null";
                }
                sb.append(obj);
                sb.append("|curTime:");
                sb.append(jCurrentTimeMillis);
                sb.append("|storageVal:");
                sb.append(c1152480fzH);
                XBridgeInjectLogger.i(str3, StringBuilderCache.release(sb), "BridgeProcessing", str2);
                if (lLIZIZ != null && jCurrentTimeMillis > lLIZIZ.longValue()) {
                    if (str == null) {
                        str4 = "unknown";
                    } else {
                        str4 = str;
                    }
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("The data is expired. expiredTime:");
                        sb2.append(lLIZIZ);
                        sb2.append("|curTime:");
                        sb2.append(jCurrentTimeMillis);
                        sb2.append("|storageVal:");
                        sb2.append(c1152480fzH);
                        XBridgeInjectLogger.i(str4, StringBuilderCache.release(sb2), "BridgeProcessing", str2);
                        Pair<Boolean, Boolean> pairLIZIZ = LIZIZ(storageName, key);
                        pairLIZIZ.getFirst().booleanValue();
                        pairLIZIZ.getSecond().booleanValue();
                        Boolean bool3 = Boolean.TRUE;
                        return new Triple<>(bool3, bool3, null);
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sto1.ut.use57", "gusdomsto2it", "java/lang/Exception", ProfileManager.VERSION);
                        if (str != null) {
                            str5 = str;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("JSON deserialization failed.Error:");
                        sb3.append(e);
                        XBridgeInjectLogger.i(str5, StringBuilderCache.release(sb3), "BridgeProcessing", str2);
                        return new Triple<>(Boolean.TRUE, Boolean.valueOf(z), null);
                    }
                }
                String strLJ = c1152480fzH.LJ();
                String strLIZLLL = c1152480fzH.LIZLLL();
                if (strLIZLLL == null) {
                    return new Triple<>(Boolean.TRUE, Boolean.FALSE, null);
                }
                if (strLJ != null) {
                    LIZLLL(storageName, key, c1152480fzH, str, str2);
                    Object objValueOf = strLJ;
                    switch (C2369891Hj6.LIZ[XReadableType.valueOf(strLIZLLL).ordinal()]) {
                        case 1:
                            objValueOf = Boolean.valueOf(Boolean.parseBoolean(strLJ));
                            break;
                        case 2:
                            objValueOf = Integer.valueOf(Integer.parseInt(strLJ));
                            break;
                        case 3:
                            objValueOf = Long.valueOf(Long.parseLong(strLJ));
                            break;
                        case 4:
                            objValueOf = Double.valueOf(Double.parseDouble(strLJ));
                            break;
                        case 5:
                            break;
                        case 6:
                            objValueOf = C1146850fqC.LIZ(strLJ, List.class);
                            break;
                        case 7:
                            objValueOf = C1146850fqC.LIZ(strLJ, Map.class);
                            break;
                        default:
                            objValueOf = null;
                            break;
                    }
                    return new Triple<>(Boolean.TRUE, Boolean.FALSE, objValueOf);
                }
                return new Triple<>(Boolean.TRUE, Boolean.FALSE, null);
            } catch (Exception e2) {
                e = e2;
            }
        } else {
            if (str != null) {
                str5 = str;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("key:");
            sb4.append(key);
            sb4.append(", Data is not exist.");
            XBridgeInjectLogger.i(str5, StringBuilderCache.release(sb4), "BridgeProcessing", str2);
            Boolean bool4 = Boolean.FALSE;
            return new Triple<>(bool4, bool4, null);
        }
    }

    public final void LIZLLL(String storageName, String key, C1152480fzH userDomainStorageValue, String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(storageName, "storageName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(userDomainStorageValue, "userDomainStorageValue");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Gson gson = C1146850fqC.LIZ;
        String strLIZIZ = C1146850fqC.LIZIZ(new C1152480fzH(userDomainStorageValue.LIZLLL(), userDomainStorageValue.LJ(), userDomainStorageValue.LIZ(), Long.valueOf(jCurrentTimeMillis), userDomainStorageValue.LIZJ(), userDomainStorageValue.LIZIZ()));
        if (str == null) {
            str = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("modify: key:");
        sb.append(key);
        sb.append(",content:");
        sb.append(strLIZIZ);
        XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeProcessing", str2);
        SharedPreferences sharedPreferencesLIZJ = LIZJ(storageName);
        if (sharedPreferencesLIZJ != null && (editorEdit = sharedPreferencesLIZJ.edit()) != null && (editorPutString = editorEdit.putString(key, strLIZIZ)) != null) {
            editorPutString.apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0134  */
    @Override // com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean setUserDomainStorageItem(java.lang.String r25, java.lang.String r26, java.lang.Object r27, java.lang.Long r28, java.lang.String r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeStorageImpl.setUserDomainStorageItem(java.lang.String, java.lang.String, java.lang.Object, java.lang.Long, java.lang.String, java.lang.String):boolean");
    }
}
