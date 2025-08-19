package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import X.C232800oN;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.media.IChooseMediaAbility;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostChooseMediaAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostChooseMediaAbility$startECommerceIMMediaChooseActivity$1;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S0211000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class HostChooseMediaAbility implements IChooseMediaAbility {
    public static final HostChooseMediaAbility LIZ = new HostChooseMediaAbility();
    public static ECBaseBridgeMethod.IReturn LIZIZ;

    public static void LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put("msg", "cancel for permission");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos9", "senfares", "org/json/JSONException", ProfileManager.VERSION);
        }
        ECBaseBridgeMethod.IReturn iReturn = LIZIZ;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IChooseMediaAbility
    public final List<String> getBase64(JSONObject jsonObject) {
        final String strOptString;
        boolean z;
        String strRelease;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String strOptString2 = jsonObject.optString("media_type");
        String str = "";
        if (Intrinsics.areEqual(strOptString2, "image")) {
            strOptString = jsonObject.optString("media_path");
        } else if (!Intrinsics.areEqual(strOptString2, UGCMonitor.TYPE_VIDEO)) {
            strOptString = "";
        } else {
            strOptString = jsonObject.optString("cover_path");
        }
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            strRelease = "";
        } else {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            try {
                AsyncService.Companion.from(IExternalService.class).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostChooseMediaAbility$compressUploadImageTask$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                        IExternalService execute = iExternalService;
                        Intrinsics.checkNotNullParameter(execute, "$this$execute");
                        IAVProcessService iAVProcessServiceProcessService = execute.abilityService().processService();
                        String str2 = strOptString;
                        final TaskCompletionSource<String> taskCompletionSource2 = taskCompletionSource;
                        iAVProcessServiceProcessService.compressPhoto(str2, 180, 320, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfU
                            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
                            public final void finish(String str3) {
                                taskCompletionSource2.trySetResult(str3);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos9", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorMsg: compressUploadImageTaskFail, ");
                sb.append(e.getMessage());
                taskCompletionSource.trySetResult(StringBuilderCache.release(sb));
            }
            Task task = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
            try {
                task.waitForCompletion();
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos9", "gbas2", "java/lang/InterruptedException", ProfileManager.VERSION);
                if (e2.getMessage() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorMsg: compressUploadImageTaskFail, ");
                    sb2.append(e2.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            strRelease = "";
            String str2 = (String) task.getResult();
            if (str2 != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "errorMsg: ", false, 2, null)) {
                    strLIZLLL = "";
                } else {
                    try {
                        strLIZLLL = FileUtils.LIZLLL((String) task.getResult());
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "encodeFileToBase64Binary(...)");
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.hos9", "gbas2", "java/io/IOException", ProfileManager.VERSION);
                        if (e3.getMessage() != null) {
                            strRelease = "errorMsg: encodeFileToBase64BinaryFail, " + e3.getMessage();
                        }
                        strLIZLLL = "";
                    }
                    str2 = strRelease;
                }
                strRelease = str2;
                str = strLIZLLL;
            }
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, strRelease});
    }

    @Override // com.bytedance.android.ec.host.api.media.IChooseMediaAbility
    public final void startRecordActivity(final Fragment fragment, Context context, final int i, final boolean z, ECBaseBridgeMethod.IReturn iReturn) {
        final Activity activity;
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            LIZIZ = iReturn;
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((Activity) context, TokenCert.Companion.with("bpea-choose_media_permission"));
            ezPermissionRequestBuilderWith.permissions(CollectionsKt__CollectionsKt.arrayListOf("android.permission.CAMERA"));
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostChooseMediaAbility.startRecordActivity.1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z2, List<String> list, List<String> list2) throws JSONException {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z2) {
                        AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS2S0211000_12(fragment, activity, i, z, 0));
                    } else {
                        HostChooseMediaAbility.LIZ();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IChooseMediaAbility
    public final void startMediaChooseActivity(final Fragment fragment, Context context, final int i, final int i2, final String str, ECBaseBridgeMethod.IReturn iReturn) {
        final Activity activity;
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            LIZIZ = iReturn;
            ArrayList arrayList = new ArrayList();
            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                if (Build.VERSION.SDK_INT >= 34) {
                    arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                }
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            } else if (TargetSdkAdaptKt.needAdaptToTarget34()) {
                if (C232800oN.LIZ()) {
                    arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                } else {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if (C232800oN.LIZ()) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            } else {
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            if (!EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((Activity) context, TokenCert.Companion.with("bpea-ecom_choose_media_store_share"));
                ezPermissionRequestBuilderWith.permissions(arrayList);
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Jd2
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list, List<String> list2) throws JSONException {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        if (z) {
                            AsyncService.Companion.from(IExternalService.class).execute(new HostChooseMediaAbility$startECommerceIMMediaChooseActivity$1(fragment, activity, i, i2, str));
                            return;
                        }
                        HostChooseMediaAbility.LIZ();
                    }
                });
                return;
            }
            AsyncService.Companion.from(IExternalService.class).execute(new HostChooseMediaAbility$startECommerceIMMediaChooseActivity$1(fragment, activity, i, i2, str));
        }
    }
}
