package com.ss.android.ugc.aweme.im.sdk.service;

import X.AbstractC21647719h2;
import X.C0FQE;
import X.C0MZA;
import X.C1723450uqC;
import X.C20716415vD;
import X.C404960FnX;
import X.C565630M0g;
import X.C970110bF8;
import X.InterfaceC1339640kr9;
import X.InterfaceC1736890vBs;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupPFPExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCameraSupportLivePhotoExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEditSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSupportSpecificEffectExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PublishImShare implements IImPublishShareService {
    public static final PublishImShare LIZ = new PublishImShare();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(118));
    public static C404960FnX LIZJ;

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean isImPerformanceOpt() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean sendWithNew() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean LJII() {
        return ImEditSaveOptExperiment.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final int LJI() {
        return ((Number) ImSupportSpecificEffectExperiment.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean isVideoUploadOptEnable() {
        IMProxy.get().getExperimentService().isVideoUploadOptEnable();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean getShareCompleteExpValue() {
        if (SettingsManager.getInstance().getBooleanValue("im_memories_share_complete", true) && C0MZA.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean isImSupportLivePhoto() {
        if (((Number) ImCameraSupportLivePhotoExperiment.LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    public static String LIZIZ() {
        String enterFrom;
        Activity topActivity = ActivityStack.getTopActivity();
        if (!(topActivity instanceof IMainActivity)) {
            return "other";
        }
        AbstractC21647719h2.w.getClass();
        ActivityResultCaller activityResultCallerDl1 = C565630M0g.LIZ((FragmentActivity) topActivity).dl1("page_feed");
        if (!(activityResultCallerDl1 instanceof InterfaceC1339640kr9) || (enterFrom = ((InterfaceC1339640kr9) activityResultCallerDl1).getEnterFrom()) == null || enterFrom.length() == 0) {
            return "other";
        }
        return enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final Pair<Integer, Integer> getImOptResolution() {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getImOptResolution ");
        sb.append(OpenOptimizeTakePhotoMaxW.OPTION_W);
        sb.append(' ');
        sb.append(OpenOptimizeTakePhotoMaxH.OPTION_H);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return new Pair<>(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final String LJFF(int i) {
        return PlatformAbility.LIZIZ.getBusinessCommon().LJFF(i);
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final void sendMediaMsg(Intent intent) {
        IMProxy.get().getShareService().sendMediaMsg(intent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final void LJIIIIZZ(ImEditOutData imEditOutData) {
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        IMProxy.get().getShareService().LJIIIZ(imEditOutData);
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final void requestImageAiText(String str, InterfaceC1736890vBs callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        IMProxy.get().getShareService().requestImageAiText(str, callBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.im.sdk.service.PublishImShare$sendMediaMsg$1] */
    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final void sendMediaMsg(Intent intent, final IImPublishShareService.IShareCompleteCallback iShareCompleteCallback) {
        IMProxy.get().getShareService().LJIJI(intent, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.service.PublishImShare.sendMediaMsg.1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                super.onShareFailed(sharePackage);
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                super.onShareStart(sharePackage, contractList);
                IImPublishShareService.IShareCompleteCallback iShareCompleteCallback2 = iShareCompleteCallback;
                if (iShareCompleteCallback2 != null) {
                    iShareCompleteCallback2.onShareStart();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final void showMultiChoosePanel(FragmentActivity context, Function1<? super List<String>, Unit> chooseCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseCallback, "chooseCallback");
        IMProxy.get().getShareService().showMultiChoosePanel(context, chooseCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final void LIZ(ImSocialEffectModel imSocialEffectModel, List<ImSocialRequestType> imSocialRequestTypeList, Function1<? super C970110bF8, Unit> callback) {
        Intrinsics.checkNotNullParameter(imSocialRequestTypeList, "imSocialRequestTypeList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PlatformAbility.LIZIZ.getBusinessCommon().LIZ(imSocialEffectModel, imSocialRequestTypeList, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final boolean isSupportExchange(boolean z, String str, Boolean bool) {
        boolean zBooleanValue;
        Conversation conversationLJII;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (ImStoryChangeShowExperiment.LIZ(str, 2) && !C0FQE.LIZIZ().isUserEnterprise()) {
            if (!zBooleanValue) {
                if (str != null && str.length() != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null && ((!conversationLJII.isGroupChat() || (ConversationExtKt.LLJILLL(conversationLJII) && IMGroupPFPExp.LIZ())) && !conversationLJII.isThreadChat())) {
                    IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "exchange-support");
                    if ((!conversationLJII.isSingleChat() || (iMUserLJIJJLI != null && iMUserLJIJJLI.getFollowStatus() == 2)) && !C0FQE.LIZIZ().isUserEnterprise()) {
                        if (iMUserLJIJJLI != null && iMUserLJIJJLI.isEnterprise()) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static void LIZJ(int i, final Aweme aweme, Bundle bundle, final Function1 function1) {
        C404960FnX c404960FnX;
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && aweme != null && (c404960FnX = LIZJ) != null && Intrinsics.areEqual(c404960FnX.LIZ, aweme.getAid())) {
            C20716415vD.LIZ.getClass();
            if (2 != i && 1 != i) {
                if (function1 != null) {
                    function1.invoke(2);
                    return;
                }
                return;
            } else {
                Set<Integer> set = AwemeSharePackage.b;
                final AwemeSharePackage awemeSharePackageLJIIIIZZ = AwemeSharePackage.Companion.LJIIIIZZ(aweme, currentActivity, 0, LIZIZ(), "share_after_publish", null);
                if (bundle != null) {
                    awemeSharePackageLJIIIIZZ.getExtras().putAll(bundle);
                }
                awemeSharePackageLJIIIIZZ.getExtras().putString("platform", "chat_publish");
                IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.15r8
                    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                    public final void onLoadError(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(2);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                    public final void onLoadSuccess(List<IMContact> list) {
                        AwemeStatus status;
                        C404960FnX c404960FnX2;
                        List<User> list2;
                        String uid;
                        Intrinsics.checkNotNullParameter(list, "list");
                        PublishImShare publishImShare = PublishImShare.LIZ;
                        Aweme aweme2 = aweme;
                        ArrayList arrayList = new ArrayList();
                        if (PrivacyPermissionService.LIZIZ.LJIIJJI(aweme2)) {
                            for (IMContact iMContact : list) {
                                if ((iMContact instanceof IMUser) && ((IMUser) iMContact).getFollowStatus() == 2) {
                                    arrayList.add(iMContact);
                                }
                            }
                        } else if (aweme2 != null && (status = aweme2.getStatus()) != null && status.getExcludeStatus() > 0) {
                            arrayList.addAll(list);
                            for (IMContact iMContact2 : list) {
                                if ((iMContact2 instanceof IMUser) && (c404960FnX2 = PublishImShare.LIZJ) != null && (list2 = c404960FnX2.LIZIZ) != null) {
                                    Iterator<User> it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        User next = it.next();
                                        if (next != null) {
                                            uid = next.getUid();
                                        } else {
                                            uid = null;
                                        }
                                        if (Intrinsics.areEqual(uid, ((IMUser) iMContact2).getUid())) {
                                            arrayList.remove(iMContact2);
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            arrayList.addAll(list);
                        }
                        UgPublishShareServiceImpl.LJFF().LIZLLL(currentActivity, awemeSharePackageLJIIIIZZ, list, function1);
                    }
                });
                return;
            }
        }
        if (function1 != null) {
            function1.invoke(2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.15vC] */
    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService
    public final DialogFragment showSharePanelWhenPublish(FragmentActivity activity, Intent intent, String str, Runnable runnable, final IImPublishShareService.IPublishShareCallBack<Bundle> iPublishShareCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return IMProxy.get().getShareService().LJLIIL(activity, str, intent, runnable, new Callback() { // from class: X.15vC
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                IImPublishShareService.IPublishShareCallBack<Bundle> iPublishShareCallBack2 = iPublishShareCallBack;
                if (iPublishShareCallBack2 != null) {
                    iPublishShareCallBack2.callBack(obj);
                }
            }
        });
    }
}
