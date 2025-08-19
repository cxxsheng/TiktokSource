package com.ss.android.ugc.aweme.openplatform.share;

import X.C05YP;
import X.C0LEE;
import X.C0LGG;
import X.C0LGH;
import X.C0LH9;
import X.C0LHD;
import X.C0LHO;
import X.C0LI6;
import X.C0LI7;
import X.C0LI8;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C535900KtF;
import X.C544470LGw;
import Y.ADListenerS426S0200000_12;
import android.app.Activity;
import android.os.Bundle;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.PublishCallbackManager;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS13S2400000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class OpenPlatformPublishCallback implements PublishCallback {
    public final String TAG = "OpenPlatformPublishCall";

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "publishService_openplatform_dialog";
    }

    private final ShareContext getShareContextFromEditModel(Object obj) {
        if (obj == null) {
            return null;
        }
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().shareContextInfo(obj);
    }

    public final boolean canShowDialog(ShareContext shareContext) {
        String str = shareContext.mClientKey;
        if (str == null || StringsKt__StringsKt.isBlank(str) || !shareContext.mNeedShowDialog) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) throws JSONException {
        Activity activity;
        int iIntValue;
        String strLIZLLL;
        ShareContext shareContextShareContextInfo;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        ShareContext shareContextFromEditModel = getShareContextFromEditModel(model.getEditModel());
        if (shareContextFromEditModel == null) {
            return;
        }
        boolean zFromDraft = model.getEditModel().fromDraft();
        C0LGG openShareExtra = C0LGH.LIZ(shareContextFromEditModel.openShareExtra);
        Lazy<PublishCallbackManager> lazy = PublishCallbackManager.LIZIZ;
        PublishCallbackManager publishCallbackManagerLIZ = C0LH9.LIZ();
        String str = shareContextFromEditModel.openShareLocalId;
        if (str == null) {
            str = "";
        }
        C0LHD c0lhdLIZ = publishCallbackManagerLIZ.LIZ(str);
        Activity activity2 = null;
        if (c0lhdLIZ != null) {
            C0LH9.LIZ().getClass();
            Intrinsics.checkNotNullParameter(openShareExtra, "openShareExtra");
            BaseShortVideoContext editModel = model.getEditModel();
            if (editModel != null && (shareContextShareContextInfo = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().shareContextInfo(editModel)) != null) {
                if (model.getEditModel().fromDraft()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fromDraft ");
                    sb.append(shareContextShareContextInfo.openShareLocalId);
                    C535900KtF.LJ("ToolShareCallbackManage", StringBuilderCache.release(sb));
                    if (result instanceof C502410JgK) {
                        new ShareCallbackMob(shareContextShareContextInfo, openShareExtra).LIZ(ShareCallbackMob.ShareResult.PUBLISH_SUCCESS, 0, 20000, "Success", true, 1);
                        return;
                    }
                    return;
                }
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                int length = activityStack.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Activity activity3 = activityStack[i];
                    if (activity3 instanceof FragmentActivity) {
                        ComponentActivity componentActivity = (ComponentActivity) activity3;
                        if (!componentActivity.isFinishing() && componentActivity.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                            activity2 = activity3;
                            break;
                        }
                    }
                    i++;
                }
                c0lhdLIZ.LIZIZ(activity2, result, shareContextShareContextInfo, model);
                return;
            }
            return;
        }
        C535900KtF.LJ(this.TAG, "onFinish, callback is null");
        Activity[] activityStack2 = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack2, "getActivityStack(...)");
        int length2 = activityStack2.length;
        int i2 = 0;
        while (true) {
            if (i2 < length2) {
                activity = activityStack2[i2];
                if (activity instanceof FragmentActivity) {
                    ComponentActivity componentActivity2 = (ComponentActivity) activity;
                    if (!componentActivity2.isFinishing() && componentActivity2.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                        break;
                    }
                }
                i2++;
            } else {
                activity = null;
                break;
            }
        }
        if (result instanceof C502410JgK) {
            new ShareCallbackMob(shareContextFromEditModel, openShareExtra).LIZ(ShareCallbackMob.ShareResult.PUBLISH_SUCCESS, 0, 20000, "Success", zFromDraft, 1);
            OpenShareResult openShareResult = new OpenShareResult(20000, "Success", 1, shareContextFromEditModel, openShareExtra);
            C0LI7 c0li7LJ = openShareExtra.LJ();
            if (c0li7LJ != null) {
                c0li7LJ.LIZ("douyin_call_other_back");
            }
            ArrayList<C0LI8> arrayList = C0LI6.LIZ;
            C0LI6.LIZ(openShareExtra.LJ(), openShareResult.LIZ, openShareResult.LIZIZ);
            openShareExtra.LJIILL(((C502410JgK) result).LIZ.itemAwemeId);
            if (!zFromDraft && (strLIZLLL = openShareExtra.LIZLLL()) != null && strLIZLLL.length() > 0 && (shareContextFromEditModel.getShareMobType() & 61440) == 12288 && C0LEE.LIZLLL().getH5DialogShow() == 1) {
                if (activity != null) {
                    showPublishDialog(activity, openShareResult, openShareExtra.LIZJ());
                    return;
                }
                return;
            } else if (!canShowDialog(shareContextFromEditModel)) {
                new ShareRespHelper(activity).LIZIZ(openShareResult, false);
                return;
            } else if (activity != null) {
                showPublishDialog(activity, openShareResult, openShareExtra.LIZJ());
                return;
            } else {
                C535900KtF.LIZJ(this.TAG, "activity is null", null);
                new ShareRespHelper(activity).LIZIZ(openShareResult, true);
                return;
            }
        }
        if (result instanceof C520050KKy) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("开平分享发布失败，err = ");
            C520050KKy c520050KKy = (C520050KKy) result;
            sb2.append(c520050KKy.LIZ);
            String strRelease = StringBuilderCache.release(sb2);
            C535900KtF.LIZJ(getTag(), strRelease, c520050KKy.LIZ.LIZLLL);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(c520050KKy.LIZ.LIZ);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 20001;
            }
            C0LI7 c0li7LJ2 = openShareExtra.LJ();
            if (c0li7LJ2 != null) {
                c0li7LJ2.LIZ("douyin_call_other_back");
            }
            ArrayList<C0LI8> arrayList2 = C0LI6.LIZ;
            C0LI6.LIZ(openShareExtra.LJ(), iIntValue, strRelease);
            new ShareRespHelper(activity).LIZ(new OpenShareResult(iIntValue, strRelease, 1, shareContextFromEditModel, openShareExtra), true);
            return;
        }
        if (result instanceof C519560KJb) {
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void showPublishDialog(final Activity activity, final OpenShareResult openShareResult, String str) {
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback.showPublishDialog.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Not initialized variable reg: 1, insn: 0x0095: IGET (r0 I:com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback) = (r1 I:com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback$showPublishDialog$1) (LINE:393365) com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback.showPublishDialog.1.b com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback, block:B:22:0x0095 */
            /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback$showPublishDialog$1] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? r1;
                try {
                    OpenShareResult openShareResult2 = openShareResult;
                    C0LGG c0lgg = openShareResult2.LJ;
                    ShareContext shareContext = openShareResult2.LIZLLL;
                    int shareMobType = shareContext.getShareMobType() & 61440;
                    if (shareMobType != 8192) {
                        if (shareMobType != 12288) {
                            C535900KtF.LJ(this.TAG, "");
                            return;
                        } else {
                            OpenPlatformPublishCallback.onSharePublishCallback$default(this, shareContext, activity, c0lgg, C0LEE.LIZLLL().getDialogCustomBackText(), null, new ALambdaS537S0200000_12(activity, c0lgg, 72), 16, null);
                            return;
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(this.canShowDialog(shareContext));
                    if ((!boolValueOf.booleanValue()) && !boolValueOf.booleanValue()) {
                        "ClientKey无效".toString();
                        throw new IllegalArgumentException("ClientKey无效");
                    }
                    OpenPlatformPublishCallback openPlatformPublishCallback = this;
                    Activity activity2 = activity;
                    OpenPlatformPublishCallback.onSharePublishCallback$default(openPlatformPublishCallback, shareContext, activity2, c0lgg, null, new ALambdaS537S0200000_12(shareContext, activity2, 70), new ALambdaS537S0200000_12(activity, openShareResult, 71), 8, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.OpenPlatformPublishCallback$showPublishDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    if (!(e instanceof IllegalArgumentException)) {
                        CrashlyticsWrapper.catchException(e);
                    }
                    String simpleName = this.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("开平分享弹窗失败，context = ");
                    sb.append(openShareResult.LIZLLL.getShareRequestBundle());
                    C535900KtF.LIZJ(simpleName, StringBuilderCache.release(sb), e);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }

    private final void onSharePublishCallback(final ShareContext shareContext, Activity activity, final C0LGG c0lgg, String str, Function0<Unit> function0, final Function0<Unit> function02) throws JSONException {
        final String str2;
        final String str3;
        String str4;
        C0LI7 c0li7LJ = c0lgg.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("show_publish_dialog");
        }
        int shareMobType = shareContext.getShareMobType() & 61440;
        String str5 = ProfileManager.VERSION;
        if (shareMobType == 4096) {
            str2 = "0";
        } else if (shareMobType != 12288) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        if ((shareContext.getShareMobType() & 255) == 5) {
            str3 = "dy_item";
        } else {
            str3 = "local_item";
        }
        String string = shareContext.mAppName;
        if (string == null) {
            string = activity.getString(R.string.__res_0x7f116570);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        final ShareCallbackMob.TerminalPage terminalPageLIZ = C544470LGw.LIZ(shareContext);
        final ALambdaS13S2400000_12 aLambdaS13S2400000_12 = new ALambdaS13S2400000_12(shareContext, (ShareContext) str2, (String) terminalPageLIZ, (ShareCallbackMob.TerminalPage) str3, (String) c0lgg, (C0LGG) function0, (Function0<Unit>) 0);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String str6 = str3;
        DYShareResultPopDialog dYShareResultPopDialog = new DYShareResultPopDialog(activity, string, "share success", new C05YP() { // from class: X.0LHA
            @Override // X.C05YP
            public final void LIZ() {
                booleanRef.element = true;
                aLambdaS13S2400000_12.invoke();
            }

            @Override // X.C05YP
            public final void LIZIZ() throws JSONException {
                String str7;
                String str8;
                Bundle bundle;
                String string2;
                booleanRef.element = true;
                ShareContext shareContext2 = shareContext;
                String str9 = shareContext2.mClientKey;
                String str10 = "";
                if (str9 == null) {
                    str9 = "";
                }
                if (shareContext2.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
                    str7 = "open_record";
                } else {
                    str7 = "share_to_tools";
                }
                String str11 = str2;
                ShareContext shareContext3 = shareContext;
                String str12 = shareContext3.mCallerSDKVersion;
                if (str12 == null) {
                    str12 = "";
                }
                if (shareContext3.coldBoot) {
                    str8 = ProfileManager.VERSION;
                } else {
                    str8 = "0";
                }
                C0LHO.LJ(str9, str7, str11, str12, str8, null, "return", String.valueOf(terminalPageLIZ.ordinal()), str3, c0lgg.LJIIIIZZ());
                ShareContext shareContext4 = shareContext;
                String str13 = shareContext4.mClientKey;
                Bundle shareRequestBundle = shareContext4.getShareRequestBundle();
                if (shareRequestBundle != null && (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) != null && (string2 = bundle.getString("style_id")) != null) {
                    str10 = string2;
                }
                C0LHO.LJIIIIZZ(str13, str10);
                C0LI7 c0li7LJ2 = c0lgg.LJ();
                if (c0li7LJ2 != null) {
                    c0li7LJ2.LIZ("publish_dialog_back_third");
                }
                function02.invoke();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dYShareResultPopDialog, new ADListenerS426S0200000_12(booleanRef, aLambdaS13S2400000_12, 4));
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            dYShareResultPopDialog.setBackText(str);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dYShareResultPopDialog);
        String str7 = shareContext.mClientKey;
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            str4 = "open_record";
        } else {
            str4 = "share_to_tools";
        }
        String str9 = shareContext.mCallerSDKVersion;
        if (str9 != null) {
            str8 = str9;
        }
        if (!shareContext.coldBoot) {
            str5 = "0";
        }
        C0LHO.LJI(str7, str4, str2, str8, str5, null, String.valueOf(terminalPageLIZ.ordinal()), str6, c0lgg.LJIIIIZZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onSharePublishCallback$default(OpenPlatformPublishCallback openPlatformPublishCallback, ShareContext shareContext, Activity activity, C0LGG c0lgg, String str, Function0 function0, Function0 function02, int i, Object obj) throws JSONException {
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            function0 = AFLambdaS309S0000000_12.get$arr$(341);
        }
        if ((i & 32) != 0) {
            function02 = AFLambdaS309S0000000_12.get$arr$(342);
        }
        openPlatformPublishCallback.onSharePublishCallback(shareContext, activity, c0lgg, str, function0, function02);
    }
}
