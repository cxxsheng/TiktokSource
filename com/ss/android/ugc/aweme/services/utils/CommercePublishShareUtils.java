package com.ss.android.ugc.aweme.services.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommercePublishShareUtils {
    public static final CommercePublishShareUtils INSTANCE = new CommercePublishShareUtils();

    public final void tryShowUploadRecover(Activity activity, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (activity instanceof FragmentActivity) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS485S0200000_12(draft, activity, 268));
        }
    }

    public final List<IMContact> getContactListByAweme(Aweme aweme, List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        if (PrivacyPermissionService.LIZIZ.LJIIJJI(aweme)) {
            for (IMContact iMContact : list) {
                if ((iMContact instanceof IMUser) && ((IMUser) iMContact).getFollowStatus() == 2) {
                    arrayList.add(iMContact);
                }
            }
        } else {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final void tryShowImShareDialog(final Activity activity, final Aweme aweme, final Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (aweme == null) {
            return;
        }
        final SharePackage aweme2 = ShareProxyService.shareService().parseAweme(activity, aweme, 0, "homepage_familiar", "share_after_publish");
        aweme2.getExtras().putString("platform", "chat_publish");
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: com.ss.android.ugc.aweme.services.utils.CommercePublishShareUtils.tryShowImShareDialog.1
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(2);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public void onLoadSuccess(List<IMContact> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                List<IMContact> contactListByAweme = CommercePublishShareUtils.INSTANCE.getContactListByAweme(aweme, list);
                if (!contactListByAweme.isEmpty()) {
                    Dialog dialogShowPublishShareDialog = IMProxy.get().getShareService().showPublishShareDialog(activity, aweme2, contactListByAweme);
                    if (dialogShowPublishShareDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowPublishShareDialog);
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(0);
                        }
                        final Function1<Integer, Unit> function13 = function1;
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowPublishShareDialog, new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.services.utils.CommercePublishShareUtils$tryShowImShareDialog$1$onLoadSuccess$1
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                Function1<Integer, Unit> function14 = function13;
                                if (function14 != null) {
                                    function14.invoke(1);
                                }
                            }
                        });
                        return;
                    }
                    Function1<Integer, Unit> function14 = function1;
                    if (function14 == null) {
                        return;
                    }
                    function14.invoke(2);
                    return;
                }
                Function1<Integer, Unit> function15 = function1;
                if (function15 == null) {
                    return;
                }
                function15.invoke(2);
            }
        });
    }
}
