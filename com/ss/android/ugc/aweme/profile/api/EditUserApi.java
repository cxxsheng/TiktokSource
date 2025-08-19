package com.ss.android.ugc.aweme.profile.api;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.UserResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes17.dex */
public final class EditUserApi {
    public static final String LIZ;
    public static final UserUpdateApi LIZIZ;

    /* loaded from: classes45.dex */
    public interface UserUpdateApi {
        @FormUrlEncoded
        @POST
        Call<UserResponse> commitUser(@Url String str, @FieldMap Map<String, String> map);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        sb.append("/aweme/v1/commit/user/");
        LIZ = StringBuilderCache.release(sb);
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("aweme.snssdk.com");
        LIZIZ = (UserUpdateApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb2)).build().create(UserUpdateApi.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0163, code lost:
    
        if (r4 != null) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.profile.UserResponse LIZIZ(java.util.Map<java.lang.String, java.lang.String> r12) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.api.EditUserApi.LIZIZ(java.util.Map):com.ss.android.ugc.aweme.profile.UserResponse");
    }

    public static void LIZ(User user, User user2, Set<String> set) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            for (Field field : User.class.getDeclaredFields()) {
                SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    if (!((HashSet) set).contains(serializedName.value())) {
                        try {
                            field.setAccessible(true);
                            field.set(user2, field.get(user));
                        } catch (IllegalAccessException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.api.edi48", "copus", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        }
    }
}
