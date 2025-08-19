package com.ss.android.ugc.aweme.im.sdk.group.utils;

import X.C056C;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1830460xcn;
import X.C1838210xpI;
import X.C20433414qf;
import X.C20433614qh;
import Y.ACallableS395S0100000_8;
import android.content.Context;
import android.content.res.Resources;
import android.widget.Toast;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupTipsDialog;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS90S1200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupHelper {
    public static final CreateGroupHelper LIZ = new CreateGroupHelper();

    public static void LIZIZ(String str) {
        EventBusWrapper.post(new C1830460xcn(RefreshFrom.CREATE_GROUP.getValue(), str, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0198  */
    @kotlin.Deprecated(message = "方法中代码耦合过多业务内容，根据callFrom判定各种业务类型设置，问题较多。废弃, see: officiallyCreateGroupV2()")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.ss.android.ugc.aweme.im.service.model.CreateGroupParams r7) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper.LIZ(com.ss.android.ugc.aweme.im.service.model.CreateGroupParams):void");
    }

    public static void LIZJ(final CreateGroupParams params, final Function1 createGroupCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAccount().LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(platformAbility.getApplication().getApplicationContext(), platformAbility.getApplication().getApplicationContext().getString(R.string.__res_0x7f113be9), 0));
            C1838210xpI c1838210xpI = C1838210xpI.LIZJ;
            c1838210xpI.LIZ = platformAbility.getApplication().getApplicationContext().getString(R.string.__res_0x7f113be9);
            C1838210xpI.LIZLLL = -1;
            C1838210xpI.LJ = -1;
            createGroupCallback.invoke(c1838210xpI);
            return;
        }
        List<String> userIdList = params.getUserIdList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userIdList, 10));
        for (String str : userIdList) {
            str.toString();
            arrayList.add(str);
        }
        final HashMap<String, String> bizExt = params.toBizConfig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create group bizConfig: ");
        sb.append(bizExt);
        IMLog.e("create_group_bizconfig", StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String uuid = params.getUuid();
        IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xpN
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                CreateGroupHelper createGroupHelper = CreateGroupHelper.LIZ;
                CreateGroupParams createGroupParams = params;
                long j = jCurrentTimeMillis;
                HashMap<String, String> map = bizExt;
                Function1<AbstractC1838200xpH, Unit> function1 = createGroupCallback;
                createGroupHelper.getClass();
                CreateGroupHelper.LIZLLL(createGroupParams, null, iMError, j, map, function1);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener2
            public final void onSuccessWithInfo(Conversation conversation, IMError iMError) {
                String conversationId;
                Conversation conversation2 = conversation;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createGroupConversation->onSuccessWithInfo:");
                if (conversation2 != null) {
                    conversationId = conversation2.getConversationId();
                } else {
                    conversationId = null;
                }
                sb2.append(conversationId);
                sb2.append(", info:");
                sb2.append(iMError);
                IMLog.i(StringBuilderCache.release(sb2));
                CreateGroupHelper createGroupHelper = CreateGroupHelper.LIZ;
                CreateGroupParams createGroupParams = params;
                long j = jCurrentTimeMillis;
                HashMap<String, String> map = bizExt;
                Function1<AbstractC1838200xpH, Unit> function1 = createGroupCallback;
                createGroupHelper.getClass();
                CreateGroupHelper.LIZLLL(createGroupParams, conversation2, iMError, j, map, function1);
            }
        };
        c20433414qfLIZ.getClass();
        Intrinsics.checkNotNullParameter(bizExt, "bizExt");
        C20433614qh.LJ().createGroupConversation(0, C1748690vUu.LJI(arrayList), uuid, bizExt, iRequestListener2);
    }

    public static void LJ(final CheckMsgInfo checkMsgInfo, final Context context, final String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (checkMsgInfo != null) {
            ImTask.callInBackground("CreateGroupHelper_showCreateGroupErrorTips", new ACallableS395S0100000_8(checkMsgInfo, 3)).continueWith(new Continuation() { // from class: X.0xpO
                @Override // bolts.Continuation
                public final Object then(Task task) throws Resources.NotFoundException {
                    if (task.isCompleted()) {
                        CreateGroupHelper createGroupHelper = CreateGroupHelper.LIZ;
                        Context context2 = context;
                        String str = conversationId;
                        CheckMsgInfo checkMsgInfo2 = checkMsgInfo;
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        createGroupHelper.getClass();
                        CreateGroupHelper.LJFF(context2, str, checkMsgInfo2, (ArrayList) result);
                    }
                    if (task.isFaulted()) {
                        IMLog.e("GroupChatPanel", "initParams, task.isFaulted.");
                        CreateGroupHelper createGroupHelper2 = CreateGroupHelper.LIZ;
                        Context context3 = context;
                        String str2 = conversationId;
                        CheckMsgInfo checkMsgInfo3 = checkMsgInfo;
                        ArrayList arrayList = new ArrayList();
                        createGroupHelper2.getClass();
                        CreateGroupHelper.LJFF(context3, str2, checkMsgInfo3, arrayList);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public static void LJFF(Context context, String str, CheckMsgInfo checkMsgInfo, ArrayList arrayList) throws Resources.NotFoundException {
        C056C c056c = new C056C(context);
        c056c.LJ = new ALambdaS90S1200000_8(checkMsgInfo, context, str, 2);
        StringBuilder sb = new StringBuilder();
        List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
        if (invalidMembers != null) {
            int iMin = Math.min(invalidMembers.size(), arrayList.size());
            for (int i = 0; i < iMin; i++) {
                IMContact iMContact = (IMContact) arrayList.get(i);
                if (iMContact != null) {
                    sb.append(iMContact.getDisplayName());
                    sb.append("、");
                } else {
                    sb.append(invalidMembers.get(i).getDisplayName());
                    sb.append("、");
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            if (invalidMembers.size() > 1) {
                C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(invalidMembers.size()));
            } else {
                C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
            }
            c056c.LIZIZ = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
        }
        c056c.LIZJ = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11411e);
        c056c.LIZLLL = new ALambdaS134S1100000_8(checkMsgInfo, str, 11);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new GroupTipsDialog(c056c));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.im.service.model.CreateGroupParams r25, com.bytedance.im.core.model.Conversation r26, com.bytedance.im.core.model.IMError r27, long r28, java.util.HashMap r30, kotlin.jvm.functions.Function1 r31) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper.LIZLLL(com.ss.android.ugc.aweme.im.service.model.CreateGroupParams, com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.IMError, long, java.util.HashMap, kotlin.jvm.functions.Function1):void");
    }
}
