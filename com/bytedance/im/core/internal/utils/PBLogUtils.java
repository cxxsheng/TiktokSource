package com.bytedance.im.core.internal.utils;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.PBLogUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.GsonBuilder;
import com.squareup.wire.Message;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Date;

/* loaded from: classes37.dex */
public class PBLogUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        GsonBuilder gsonBuilderNewBuilder = GsonUtil.getGson().newBuilder();
        gsonBuilderNewBuilder.addSerializationExclusionStrategy(new AnnotationExclusionStrategy());
        gsonBuilderNewBuilder.addSerializationExclusionStrategy(new ExclusionStrategy() { // from class: com.bytedance.im.core.internal.utils.PBLogUtils.1
            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
                return false;
            }

            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipClass(Class<?> cls) {
                if (cls.getName().equals(ParticipantsPage.class.getName())) {
                    return true;
                }
                return false;
            }
        });
        gsonBuilderNewBuilder.create();
    }

    public static void LIZ(final IMSdkContext iMSdkContext, Integer num, final Message message, String str) {
        try {
            if (iMSdkContext.getIIMUtilService().getCommonUtil().g3(num)) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                IMLogInternal.LJ(iMSdkContext, str);
            }
            iMSdkContext.LJIL().LIZ("PBLogUtils_log", new ITaskRunnable() { // from class: X.14qM
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMSdkContext iMSdkContext2 = iMSdkContext;
                    Object obj = message;
                    int i = PBLogUtils.LIZ;
                    iMSdkContext2.getIIMUtilService().getCommonUtil().getClass();
                    Date date = CommonUtil.c;
                    date.setTime(System.currentTimeMillis());
                    String str2 = CommonUtil.b.format(date);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{\"log_time\":\"");
                    sb.append(str2);
                    sb.append("\"}");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("imsdk2");
                    sb2.append(strRelease);
                    IMLogInternal.LJ(iMSdkContext2, StringBuilderCache.release(sb2));
                    String json = GsonProtectorUtils.toJson(GsonUtil.LIZLLL, obj);
                    if (json != null && json.length() > 2000) {
                        json = json.substring(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("imsdk2pb:");
                    sb3.append(json);
                    IMLogInternal.LJ(iMSdkContext2, StringBuilderCache.release(sb3));
                    return null;
                }
            }, null, iMSdkContext.LJFF().LLIILII());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.ut.pb", "l", "java/lang/Throwable", ProfileManager.VERSION);
            IMLogInternal.LJ(iMSdkContext, "PBLogUtils2" + th);
        }
    }
}
