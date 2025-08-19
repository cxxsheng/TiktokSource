package com.ss.android.ugc.aweme.im.group.impl.business.setting.util;

import X.C1723450uqC;
import X.C399510Fek;
import Y.ACListenerS537S0100000_8;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.group.impl.business.create.api.CreateGroupApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupEntryLimitHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class GroupEntryLimitHelper {
    public static final GroupEntryLimitHelper LIZ = new GroupEntryLimitHelper();

    @JvmStatic
    public static final void LIZIZ(Conversation conversation, String currentLimitJsonString, List<Pair<String, String>> changeList, final IRequestListener<Void> callback) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(currentLimitJsonString, "currentLimitJsonString");
        Intrinsics.checkNotNullParameter(changeList, "changeList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonObject jsonObjectLJ = UExKt.LJ(currentLimitJsonString);
        Iterator<T> it = changeList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            jsonObjectLJ.addProperty((String) pair.getFirst(), (String) pair.getSecond());
        }
        String string = jsonObjectLJ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C399510Fek.LIZ().LIZJ(conversation.getConversationShortId(), Integer.parseInt("18"), string, new IRequestListener<Object>() { // from class: X.0FbO
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                callback.onSuccess(null);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateConversationEntryLimit ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                callback.onFailure(iMError);
            }
        });
    }

    @JvmStatic
    public static final Disposable LIZ(final Context context, String conversationId, String currentLimitJsonString, final Function0<Unit> onConfirm, final Function0<Unit> onCancel, final Function1<? super Throwable, Unit> onError) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(currentLimitJsonString, "currentLimitJsonString");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation is null for ");
            sb.append(conversationId);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conversation is null with conversation id: ");
            sb2.append(conversationId);
            onError.invoke(new Throwable(StringBuilderCache.release(sb2)));
            return null;
        }
        try {
            JsonObject jsonObjectLJ = UExKt.LJ(currentLimitJsonString);
            jsonObjectLJ.addProperty("remove_not_renew_vip_user", ProfileManager.VERSION);
            String jSONString = FormatExtensionKtKt.toJSONString(jsonObjectLJ);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("group_entry_limit", jSONString);
            String jSONString2 = FormatExtensionKtKt.toJSONString(jsonObject);
            Consumer<GroupActionCheckResponse> consumer = new Consumer<GroupActionCheckResponse>() { // from class: X.0FWE
                @Override // io.reactivex.functions.Consumer
                public final void accept(GroupActionCheckResponse groupActionCheckResponse) {
                    String strLIZLLL;
                    String strLIZLLL2;
                    GroupActionCheckResponse groupActionCheckResponse2 = groupActionCheckResponse;
                    if (groupActionCheckResponse2 == null) {
                        onError.invoke(new Throwable("response is null"));
                        return;
                    }
                    GroupEntryLimitHelper groupEntryLimitHelper = GroupEntryLimitHelper.LIZ;
                    Context context2 = context;
                    Function0<Unit> function0 = onConfirm;
                    final Function0<Unit> function02 = onCancel;
                    groupEntryLimitHelper.getClass();
                    Integer numLJJLIIIJLJLI = groupActionCheckResponse2.LJJLIIIJLJLI();
                    if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 1) {
                        C562720LvP c562720LvPLJJLJ = groupActionCheckResponse2.LJJLJ();
                        if (c562720LvPLJJLJ == null) {
                            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "action check prompt info is null");
                            function0.invoke();
                            return;
                        }
                        Integer numLJI = c562720LvPLJJLJ.LJI();
                        if (numLJI != null && numLJI.intValue() == 6) {
                            C0FWC c0fwcLJ = c562720LvPLJJLJ.LJ();
                            if (c0fwcLJ == null) {
                                IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "action check multiButtonPopup is null");
                                function0.invoke();
                                return;
                            }
                            String strLJ = c0fwcLJ.LJ();
                            if (strLJ != null && strLJ.length() != 0) {
                                String strLIZLLL3 = c0fwcLJ.LIZLLL();
                                if (strLIZLLL3 != null && strLIZLLL3.length() != 0 && strLIZLLL3 != null) {
                                    List<C0FWD> listLIZIZ = c0fwcLJ.LIZIZ();
                                    if (listLIZIZ != null) {
                                        for (C0FWD c0fwd : listLIZIZ) {
                                            if (c0fwd.LIZJ() == 1 && (strLIZLLL = c0fwd.LIZLLL()) != null && StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
                                                List<C0FWD> listLIZIZ2 = c0fwcLJ.LIZIZ();
                                                if (listLIZIZ2 != null) {
                                                    for (C0FWD c0fwd2 : listLIZIZ2) {
                                                        if (c0fwd2.LIZJ() == 0 && (strLIZLLL2 = c0fwd2.LIZLLL()) != null && StringExtKt.isNotNullOrEmpty(strLIZLLL2)) {
                                                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context2);
                                                            duxAlertDialogBuilder.title(strLJ);
                                                            duxAlertDialogBuilder.message(strLIZLLL3);
                                                            String strLIZLLL4 = c0fwd.LIZLLL();
                                                            String str = "";
                                                            if (strLIZLLL4 == null) {
                                                                strLIZLLL4 = "";
                                                            }
                                                            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, strLIZLLL4, new ACListenerS537S0100000_8(function0, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                                            String strLIZLLL5 = c0fwd2.LIZLLL();
                                                            if (strLIZLLL5 != null) {
                                                                str = strLIZLLL5;
                                                            }
                                                            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, str, new ACListenerS537S0100000_8(function02, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                                            duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0FWF
                                                                @Override // android.content.DialogInterface.OnCancelListener
                                                                public final void onCancel(DialogInterface dialogInterface) {
                                                                    if (dialogInterface != null) {
                                                                        dialogInterface.dismiss();
                                                                    }
                                                                    function02.invoke();
                                                                }
                                                            });
                                                            duxAlertDialogBuilder.show();
                                                            return;
                                                        }
                                                    }
                                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                }
                                                IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "action check negative button is invalid");
                                                function0.invoke();
                                                return;
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "action check positive button is invalid");
                                    function0.invoke();
                                    return;
                                }
                                IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "action check subtitle is invalid");
                                function0.invoke();
                                return;
                            }
                            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "action check title is invalid");
                            function0.invoke();
                            return;
                        }
                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("action check prompt info type is ");
                        sb3.append(c562720LvPLJJLJ.LJI());
                        sb3.append(", is not 6");
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
                        function0.invoke();
                        return;
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("action check result: ");
                    sb4.append(groupActionCheckResponse2.LJJLIIIJLJLI());
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                    function0.invoke();
                }
            };
            CreateGroupApi.LIZ.getClass();
            CreateGroupApi createGroupApiLIZ = CreateGroupApi.Companion.LIZ();
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            if (strLJJLIIIJLLLLLLLZ != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJJLIIIJLLLLLLLZ)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            return createGroupApiLIZ.getGroupActionCheck(3, 8, Integer.valueOf(iIntValue), String.valueOf(conversationLJII.getConversationShortId()), null, jSONString2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(consumer, new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupEntryLimitHelper$checkServerBeforeOpenVipEntryLimit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, th2.toString());
                    Function1<Throwable, Unit> function1 = onError;
                    Intrinsics.checkNotNull(th2);
                    function1.invoke(th2);
                    return Unit.INSTANCE;
                }
            }, 13));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.uti.GroupEntryLimitHelper", "checkServerBeforeOpenVipEntryLimit", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, th.toString());
            onError.invoke(th);
            return null;
        }
    }
}
