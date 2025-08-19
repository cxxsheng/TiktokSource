package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service;

import X.C1349110l6Q;
import X.InterfaceC1745510vPm;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImService_extension {
    public static final ImService_extension INSTANCE = new ImService_extension();

    @JvmStatic
    public static final List<IMUser> getAllFriends(IIMService iIMService, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.getFriends");
        return iIMService.getContactService().LJJLIIJ("ImService_extension-getAllFriends");
    }

    @JvmStatic
    public static final void addGroupMember(IIMService iIMService, AddGroupMemberParams params, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.joinConversation");
        iIMService.getGroupService().LJIIIIZZ(params);
    }

    @JvmStatic
    public static final void sendTextMsgWithConversationId(IIMService iIMService, String str, String str2, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.sendMessage");
        iIMService.getMessageService().LJIIJJI(str, str2);
    }

    @JvmStatic
    public static final void enterChooseContact(IIMService iIMService, Context context, EnterRelationParams enterRelationParams, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterRelationParams, "enterRelationParams");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.share");
        iIMService.getContactSelectPanelService().enterChooseContact(context, enterRelationParams);
    }

    @JvmStatic
    public static final void sendTextMsg(IIMService iIMService, String str, String str2, InterfaceC1745510vPm interfaceC1745510vPm, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.sendMessage");
        iIMService.getMessageService().LJJIFFI(str, str2, interfaceC1745510vPm);
    }

    @JvmStatic
    public static final void shareSingleMsg(IIMService iIMService, Context context, IMContact iMContact, SharePackage sharePackage, Callback<Boolean> callback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.share");
        iIMService.getShareService().LJJIJ(context, iMContact, sharePackage, callback);
    }

    @JvmStatic
    public static final void showShareDialog(IIMService iIMService, Activity activity, SharePackage sharePackage, IMUser iMUser, Callback<Boolean> callback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.share");
        iIMService.getShareService().LJJLIIIJLLLLLLLZ(activity, sharePackage, iMUser, callback);
    }

    @JvmStatic
    public static final void addGroupConfirmDialog(IIMService iIMService, Context context, int i, String str, Map<String, String> map, Bundle bundle, Consumer<Boolean> consumer, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.joinConversation");
        iIMService.getGroupService().LJJJJL(context, i, str, map, bundle, consumer);
    }

    @JvmStatic
    public static final void enterChooseContactCrossProcess(IIMService iIMService, Context context, SharePackage sharePackage, String str, String str2, boolean z, Callback<RelationPanelData> callback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iIMService, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.im.share");
        iIMService.getContactSelectPanelService().enterChooseContactCrossProcess(context, sharePackage, str, str2, z, callback);
    }
}
