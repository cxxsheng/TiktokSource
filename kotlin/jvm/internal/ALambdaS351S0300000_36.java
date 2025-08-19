package kotlin.jvm.internal;

import X.AbstractC1844090xym;
import X.C1084600eDn;
import X.C1748520vUd;
import X.C1821670xOc;
import X.C1822350xPi;
import X.C1822560xQ3;
import X.C1822630xQA;
import X.C1822970xQi;
import X.C1822990xQk;
import X.C1823090xQu;
import X.C1840240xsZ;
import X.C1840300xsf;
import X.C1842120xvb;
import X.C1846430y2Y;
import X.C1848390y5i;
import X.C1848410y5k;
import X.C1848430y5m;
import X.C1848800y6N;
import X.C1849720y7r;
import X.C1850480y95;
import X.C1850490y96;
import X.C1854550yFe;
import X.C1866710yZG;
import X.InterfaceC1821500xOL;
import X.InterfaceC1838040xp1;
import X.InterfaceC1840010xsC;
import X.InterfaceC1848400y5j;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.view.ViewGroup;
import android.widget.EditText;
import com.bytedance.android.xr.business.floatwindow.VideoWindowLayout;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.view.FeedShareDetectListener;
import com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate;
import com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.GroupMemberRemovePickerLauncher;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.service.IImMessageService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanel;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanelV2;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ALambdaS351S0300000_36 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS351S0300000_36(C1822990xQk c1822990xQk, C1822970xQi c1822970xQi, C1822350xPi c1822350xPi, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1822990xQk;
        this.l0 = c1822970xQi;
        this.l2 = c1822350xPi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(ShareParams shareParams, ShareParams shareParams2, IMSharePostscriptPanelV2 iMSharePostscriptPanelV2, List<IMContact> list) {
        super(2);
        this.$t = list;
        this.l1 = shareParams;
        this.l2 = shareParams2;
        this.l0 = iMSharePostscriptPanelV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC1821500xOL> objectRef2, XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher, XrFeedShareSceneDispatcher.XrInteractDelegateHolder xrInteractDelegateHolder) {
        super(2);
        this.$t = xrInteractDelegateHolder;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.l2 = xrFeedShareSceneDispatcher;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        ((ServiceGroupCreateChooseMemberLimitBlock) aLambdaS351S0300000_36.l2).LJIILLIIL().LJI("check_source", (Integer) aLambdaS351S0300000_36.l0);
        ((ServiceGroupCreateChooseMemberLimitBlock) aLambdaS351S0300000_36.l2).LJIILLIIL().LJI("group_type", (Integer) aLambdaS351S0300000_36.l1);
        ((ServiceGroupCreateChooseMemberLimitBlock) aLambdaS351S0300000_36.l2).LJIILLIIL().LJI("model", (GroupActionCheckResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C1850490y96 c1850490y96 = (C1850490y96) aLambdaS351S0300000_36.l2;
        IMContact iMContact = (IMContact) aLambdaS351S0300000_36.l0;
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) aLambdaS351S0300000_36.l1;
        c1850490y96.getClass();
        if (iMContact != null) {
            C1849720y7r.LJIIIZ(false, iMContact, new C1850480y95(c1850490y96, iMContact, recommendFriendsInfo));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        VideoWindowPreviewConfig$VideoWindowPreviewRegion lastRegionHorizontal = (VideoWindowPreviewConfig$VideoWindowPreviewRegion) obj;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion lastRegionVertical = (VideoWindowPreviewConfig$VideoWindowPreviewRegion) obj2;
        Intrinsics.checkNotNullParameter(lastRegionHorizontal, "lastRegionHorizontal");
        Intrinsics.checkNotNullParameter(lastRegionVertical, "lastRegionVertical");
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] XrFeedShareSceneDispatcher", "onFirstBackToSideEnd", 1);
        FeedShareDetectListener feedShareDetectListenerLJIJI = ((FeedShareDisplayDelegate) ((Ref.ObjectRef) aLambdaS351S0300000_36.l0).element).LJIJI();
        if (feedShareDetectListenerLJIJI != null) {
            VideoWindowLayout videoWindowLayout = ((XrFeedShareSceneDispatcher) aLambdaS351S0300000_36.l1).b;
            Intrinsics.checkNotNullParameter(videoWindowLayout, "<set-?>");
            feedShareDetectListenerLJIJI.LIZ = videoWindowLayout;
        }
        ((FeedShareDisplayDelegate) ((Ref.ObjectRef) aLambdaS351S0300000_36.l0).element).LJFF(null);
        VideoWindowLayout videoWindowLayout2 = ((XrFeedShareSceneDispatcher) aLambdaS351S0300000_36.l1).b;
        Intrinsics.checkNotNullParameter(videoWindowLayout2, "<this>");
        UIUtils.setViewVisibility(videoWindowLayout2, 4);
        ((XrFeedShareSceneDispatcher) aLambdaS351S0300000_36.l1).b.setClickable(false);
        XrFeedShareSceneDispatcher.XrInteractDelegateHolder xrInteractDelegateHolder = (XrFeedShareSceneDispatcher.XrInteractDelegateHolder) aLambdaS351S0300000_36.l2;
        C1821670xOc c1821670xOc = xrInteractDelegateHolder.LIZJ;
        if (c1821670xOc != null) {
            c1821670xOc.LJIIIZ(((XrFeedShareSceneDispatcher) aLambdaS351S0300000_36.l1).d, new ALambdaS310S0300000_36(xrInteractDelegateHolder, lastRegionHorizontal, lastRegionVertical, 13));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        ServerRoom serverRoom;
        Map<Long, Long> map;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OperationRequest request = (OperationRequest) obj2;
        Intrinsics.checkNotNullParameter(request, "request");
        if (zBooleanValue) {
            C1822990xQk c1822990xQk = (C1822990xQk) aLambdaS351S0300000_36.l1;
            Long l = c1822990xQk.LJII;
            if (l != null) {
                long jLongValue = l.longValue();
                if (c1822990xQk.LIZ != null && C1823090xQu.LIZ != null && (map = C1823090xQu.LJII) != null) {
                    map.put(Long.valueOf(jLongValue), Long.valueOf(request.getSequenceId()));
                }
            }
            C1822970xQi c1822970xQi = (C1822970xQi) aLambdaS351S0300000_36.l0;
            XrRoomInfo xrRoomInfo = ((C1822350xPi) aLambdaS351S0300000_36.l2).LIZ;
            if (xrRoomInfo != null) {
                serverRoom = xrRoomInfo.LIZJ;
            } else {
                serverRoom = null;
            }
            C1822630xQA.LIZ(c1822970xQi, serverRoom);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        IMMember iMMember;
        Long lValueOf;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        final GroupMemberRemovePickerLauncher groupMemberRemovePickerLauncher = (GroupMemberRemovePickerLauncher) aLambdaS351S0300000_36.l2;
        final InterfaceC1838040xp1 interfaceC1838040xp1 = (InterfaceC1838040xp1) aLambdaS351S0300000_36.l0;
        List list = (List) aLambdaS351S0300000_36.l1;
        groupMemberRemovePickerLauncher.getClass();
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object obj3 = ((C1842120xvb) it.next()).LIZJ;
                if ((obj3 instanceof IMMember) && (iMMember = (IMMember) obj3) != null && (lValueOf = Long.valueOf(iMMember.getUid())) != null) {
                    arrayList.add(lValueOf);
                }
            }
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJJIFFI(groupMemberRemovePickerLauncher.d, arrayList, null, new IRequestListener<List<? extends Member>>() { // from class: X.0xoq
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Context context;
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeGroupMemberList remove member error: ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    InterfaceC1838040xp1 interfaceC1838040xp12 = interfaceC1838040xp1;
                    if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
                        C398470Fd4.LIZJ(context, iMError, true);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Member> list2) {
                    InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
                    InterfaceC1838040xp1 interfaceC1838040xp12 = interfaceC1838040xp1;
                    if (interfaceC1838040xp12 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp12.LIZIZ()) != null) {
                        interfaceC1838030xp0LIZIZ.finish();
                    }
                    EventBusWrapper.post(new C1830460xcn(RefreshFrom.REMOVE_MEMBER.getValue(), groupMemberRemovePickerLauncher.d, null));
                }
            });
        }
        C1866710yZG.LJFF("kick_group", ((GroupMemberRemovePickerLauncher) aLambdaS351S0300000_36.l2).f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        InterfaceC1848400y5j pushGuideController;
        String str;
        C1848410y5k c1848410y5k = (C1848410y5k) obj2;
        if (((Boolean) obj).booleanValue() && (pushGuideController = ((ImFastReplyFragment) aLambdaS351S0300000_36.l2).getPushGuideController()) != null) {
            Context context = (Context) aLambdaS351S0300000_36.l1;
            ImFastReplyFragment imFastReplyFragment = (ImFastReplyFragment) aLambdaS351S0300000_36.l2;
            ViewGroup viewGroup = (ViewGroup) aLambdaS351S0300000_36.l0;
            String str2 = null;
            if (c1848410y5k != null) {
                str = c1848410y5k.LIZ;
                str2 = c1848410y5k.LIZIZ;
            } else {
                str = null;
            }
            pushGuideController.LIZJ(new C1848430y5m(context, imFastReplyFragment, viewGroup, str, str2), new C1848390y5i((ImFastReplyFragment) aLambdaS351S0300000_36.l2, (Context) aLambdaS351S0300000_36.l1, c1848410y5k));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        new C1854550yFe();
        C1854550yFe.LLILZIL((SharePackage) aLambdaS351S0300000_36.l2, (IMContact) aLambdaS351S0300000_36.l0, false, false, "chat_forward", "create_group_real_share");
        LegacyLoggerKt.LJII((SharePackage) aLambdaS351S0300000_36.l2, "", (List) aLambdaS351S0300000_36.l1);
        C1084600eDn.LIZIZ((SharePackage) aLambdaS351S0300000_36.l2, (List) aLambdaS351S0300000_36.l1, "create_group", false, null, 12);
        PlatformAbility.LIZIZ.getPlayable().LIZ((Aweme) obj2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097 A[PHI: r5
      0x0097: PHI (r5v1 boolean) = (r5v0 boolean), (r5v5 boolean), (r5v5 boolean), (r5v5 boolean), (r5v5 boolean), (r5v5 boolean), (r5v5 boolean) binds: [B:29:0x0094, B:8:0x0029, B:10:0x002d, B:12:0x0035, B:13:0x0037, B:15:0x003d, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS351S0300000_36 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            X.0xlQ r7 = (X.C1835810xlQ) r7
            com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo r8 = (com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo) r8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "error: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", result: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r7 == 0) goto L99
            int r1 = r7.LIZIZ
            r0 = 3
            if (r1 != r0) goto L93
            r5 = 1
        L27:
            int r0 = r7.LIZIZ
            if (r0 != 0) goto L97
            int r0 = r7.LIZ
            if (r0 != 0) goto L97
            long r3 = r7.LIZLLL
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L97
            if (r8 == 0) goto L97
            java.lang.Integer r0 = r8.getStatusCode()
            if (r0 == 0) goto L97
            int r0 = r0.intValue()
            if (r0 != 0) goto L97
            r0 = 1
        L46:
            if (r5 != 0) goto L4a
            if (r0 == 0) goto L99
        L4a:
            java.lang.Object r5 = r6.l2
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity r5 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity) r5
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup r0 = (com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup) r0
            java.lang.Long r0 = r0.LJIIIIZZ()
            r4 = 0
            if (r0 == 0) goto L91
            java.lang.String r1 = r0.toString()
        L5d:
            r5.getClass()
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r3 = X.C1754270vdu.LIZIZ()
            X.0LKR r2 = new X.0LKR
            com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType r0 = com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType.TypeGroup
            int r0 = r0.getIntValue()
            r2.<init>(r0)
            r2.LIZLLL = r1
            java.lang.String r1 = "enter_chat_create_group_type"
            java.lang.String r0 = "200"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.LIZIZ(r0)
            com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2 r0 = r2.LIZ()
            r3.LJJLIIIJJI(r5, r0, r4)
        L87:
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L91:
            r1 = r4
            goto L5d
        L93:
            r5 = 0
            if (r7 == 0) goto L97
            goto L27
        L97:
            r0 = 0
            goto L46
        L99:
            if (r8 == 0) goto Lb4
            java.lang.Integer r0 = r8.getStatusCode()
            if (r0 == 0) goto Lb4
            int r1 = r0.intValue()
            r0 = 7601(0x1db1, float:1.0651E-41)
            if (r1 != r0) goto Lb4
            java.lang.Object r1 = r6.l2
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity r1 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity) r1
            r0 = 2131837153(0x7f1140e1, float:1.9307493E38)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
            goto L87
        Lb4:
            java.lang.Object r2 = r6.l2
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity r2 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity) r2
            if (r8 == 0) goto Lc0
            java.lang.String r1 = r8.getStatusMsg()
            if (r1 != 0) goto Ld0
        Lc0:
            java.lang.Object r1 = r6.l2
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity r1 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity) r1
            r0 = 2131836651(0x7f113eeb, float:1.9306475E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Ld0:
            com.bytedance.dux.toast.DuxToast.showText(r2, r1)
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS351S0300000_36.invoke$4(kotlin.jvm.internal.ALambdaS351S0300000_36, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        EditText editText;
        Editable text;
        String string;
        List<IMContact> list;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ShareParams shareParams = (ShareParams) aLambdaS351S0300000_36.l1;
        SharePackage sharePackage = shareParams.c;
        if (sharePackage != null) {
            C1840300xsf c1840300xsf = (C1840300xsf) aLambdaS351S0300000_36.l2;
            List list2 = (List) aLambdaS351S0300000_36.l0;
            String str = shareParams.e;
            if (str == null) {
                str = "";
            }
            List<IMContact> list3 = shareParams.b;
            Intrinsics.checkNotNull(list3);
            C1848800y6N.LJLJLLL(sharePackage, str, list3, shareParams.g);
            InterfaceC1840010xsC interfaceC1840010xsC = c1840300xsf.LIZ.LJIIIIZZ;
            if (interfaceC1840010xsC != null) {
                Bundle bundle = new Bundle();
                bundle.putStringArray("conversation_ids", (String[]) ((ArrayList) C1748520vUd.LJFF((IMContact[]) list2.toArray(new IMContact[0]))).toArray(new String[0]));
                Collection arrayList = shareParams.b;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                bundle.putSerializable("im_share_more_panel_contact", new LinkedList(arrayList));
                bundle.putString("share_postscript_panel", ProfileManager.VERSION);
                interfaceC1840010xsC.LIZJ(bundle);
            }
            if (zBooleanValue) {
                KeyboardUtils.dismissKeyboard(c1840300xsf.LJII);
                IMChatShareHelper.LIZ.getClass();
                IMChatShareHelper.LJIIIIZZ(list2);
                if (C1840240xsZ.LIZ(shareParams.c) && (editText = c1840300xsf.LJII) != null && (text = editText.getText()) != null && (string = text.toString()) != null && string.length() != 0 && (list = shareParams.b) != null) {
                    for (IMContact iMContact : list) {
                        if (iMContact instanceof IMUser) {
                            IImMessageService messageService = IMInternalProxy.get().getMessageService();
                            String uid = ((IMUser) iMContact).getUid();
                            string.toString();
                            messageService.LJIIZILJ(uid, string);
                        } else if (iMContact instanceof IMConversation) {
                            IImMessageService messageService2 = IMInternalProxy.get().getMessageService();
                            String conversationId = ((IMConversation) iMContact).getConversationId();
                            string.toString();
                            messageService2.LJIIJJI(conversationId, string);
                        }
                    }
                }
                InterfaceC1840010xsC interfaceC1840010xsC2 = c1840300xsf.LIZ.LJIIIIZZ;
                if (interfaceC1840010xsC2 != null) {
                    interfaceC1840010xsC2.onDialogDismiss();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        InterfaceC1840010xsC interfaceC1840010xsC;
        AbstractC1844090xym abstractC1844090xym;
        EditText editText;
        Editable text;
        String string;
        List<IMContact> list;
        IImShareCallback iImShareCallback;
        InterfaceC1840010xsC interfaceC1840010xsC2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ShareParams shareParams = (ShareParams) aLambdaS351S0300000_36.l1;
        SharePackage sharePackage = shareParams.c;
        if (sharePackage != null) {
            IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = (IMSharePostscriptPanelV2) aLambdaS351S0300000_36.l2;
            List<? extends IMContact> list2 = (List) aLambdaS351S0300000_36.l0;
            String str = shareParams.e;
            if (str == null) {
                str = "";
            }
            List<IMContact> list3 = shareParams.b;
            Intrinsics.checkNotNull(list3);
            C1848800y6N.LJLJLLL(sharePackage, str, list3, shareParams.g);
            C1846430y2Y c1846430y2Y = iMSharePostscriptPanelV2.b;
            if (c1846430y2Y != null && (interfaceC1840010xsC2 = c1846430y2Y.LJIILJJIL) != null) {
                Bundle bundle = new Bundle();
                bundle.putStringArray("conversation_ids", (String[]) ((ArrayList) C1748520vUd.LJFF((IMContact[]) list2.toArray(new IMContact[0]))).toArray(new String[0]));
                Collection arrayList = shareParams.b;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                bundle.putSerializable("im_share_more_panel_contact", new LinkedList(arrayList));
                bundle.putString("share_postscript_panel", ProfileManager.VERSION);
                interfaceC1840010xsC2.LIZJ(bundle);
            }
            if (zBooleanValue) {
                C1846430y2Y c1846430y2Y2 = iMSharePostscriptPanelV2.b;
                if (c1846430y2Y2 != null && (iImShareCallback = c1846430y2Y2.LJIIJ) != null) {
                    iImShareCallback.onShareSuccessWithUser(sharePackage, list2);
                }
                KeyboardUtils.dismissKeyboard(iMSharePostscriptPanelV2.e);
                IMChatShareHelper.LIZ.getClass();
                IMChatShareHelper.LJIIIIZZ(list2);
                if (C1840240xsZ.LIZ(shareParams.c) && (editText = iMSharePostscriptPanelV2.e) != null && (text = editText.getText()) != null && (string = text.toString()) != null && string.length() != 0 && (list = shareParams.b) != null) {
                    for (IMContact iMContact : list) {
                        if (iMContact instanceof IMUser) {
                            IImMessageService messageService = IMInternalProxy.get().getMessageService();
                            String uid = ((IMUser) iMContact).getUid();
                            string.toString();
                            messageService.LJIIZILJ(uid, string);
                        } else if (iMContact instanceof IMConversation) {
                            IImMessageService messageService2 = IMInternalProxy.get().getMessageService();
                            String conversationId = ((IMConversation) iMContact).getConversationId();
                            string.toString();
                            messageService2.LJIIJJI(conversationId, string);
                        }
                    }
                }
                C1846430y2Y c1846430y2Y3 = iMSharePostscriptPanelV2.b;
                if (c1846430y2Y3 != null && (abstractC1844090xym = c1846430y2Y3.LJIIIZ) != null) {
                    abstractC1844090xym.LIZJ(list2);
                }
                C1846430y2Y c1846430y2Y4 = iMSharePostscriptPanelV2.b;
                if (c1846430y2Y4 != null && (interfaceC1840010xsC = c1846430y2Y4.LJIILJJIL) != null) {
                    interfaceC1840010xsC.onDialogDismiss();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS351S0300000_36 aLambdaS351S0300000_36, Object obj, Object obj2) {
        InterfaceC1840010xsC interfaceC1840010xsC;
        AbstractC1844090xym abstractC1844090xym;
        EditText editText;
        Editable text;
        String string;
        List<IMContact> list;
        IImShareCallback iImShareCallback;
        InterfaceC1840010xsC interfaceC1840010xsC2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ShareParams shareParams = (ShareParams) aLambdaS351S0300000_36.l1;
        SharePackage sharePackage = shareParams.c;
        if (sharePackage != null) {
            IMSharePostscriptPanel iMSharePostscriptPanel = (IMSharePostscriptPanel) aLambdaS351S0300000_36.l2;
            List<? extends IMContact> list2 = (List) aLambdaS351S0300000_36.l0;
            String str = shareParams.e;
            if (str == null) {
                str = "";
            }
            List<IMContact> list3 = shareParams.b;
            Intrinsics.checkNotNull(list3);
            C1848800y6N.LJLJLLL(sharePackage, str, list3, shareParams.g);
            C1846430y2Y c1846430y2Y = iMSharePostscriptPanel.b;
            if (c1846430y2Y != null && (interfaceC1840010xsC2 = c1846430y2Y.LJIILJJIL) != null) {
                Bundle bundle = new Bundle();
                bundle.putStringArray("conversation_ids", (String[]) ((ArrayList) C1748520vUd.LJFF((IMContact[]) list2.toArray(new IMContact[0]))).toArray(new String[0]));
                Collection arrayList = shareParams.b;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                bundle.putSerializable("im_share_more_panel_contact", new LinkedList(arrayList));
                bundle.putString("share_postscript_panel", ProfileManager.VERSION);
                interfaceC1840010xsC2.LIZJ(bundle);
            }
            if (zBooleanValue) {
                C1846430y2Y c1846430y2Y2 = iMSharePostscriptPanel.b;
                if (c1846430y2Y2 != null && (iImShareCallback = c1846430y2Y2.LJIIJ) != null) {
                    iImShareCallback.onShareSuccessWithUser(sharePackage, list2);
                }
                KeyboardUtils.dismissKeyboard(iMSharePostscriptPanel.e);
                IMChatShareHelper.LIZ.getClass();
                IMChatShareHelper.LJIIIIZZ(list2);
                if (C1840240xsZ.LIZ(shareParams.c) && (editText = iMSharePostscriptPanel.e) != null && (text = editText.getText()) != null && (string = text.toString()) != null && string.length() != 0 && (list = shareParams.b) != null) {
                    for (IMContact iMContact : list) {
                        if (iMContact instanceof IMUser) {
                            IImMessageService messageService = IMInternalProxy.get().getMessageService();
                            String uid = ((IMUser) iMContact).getUid();
                            string.toString();
                            messageService.LJIIZILJ(uid, string);
                        } else if (iMContact instanceof IMConversation) {
                            IImMessageService messageService2 = IMInternalProxy.get().getMessageService();
                            String conversationId = ((IMConversation) iMContact).getConversationId();
                            string.toString();
                            messageService2.LJIIJJI(conversationId, string);
                        }
                    }
                }
                C1846430y2Y c1846430y2Y3 = iMSharePostscriptPanel.b;
                if (c1846430y2Y3 != null && (abstractC1844090xym = c1846430y2Y3.LJIIIZ) != null) {
                    abstractC1844090xym.LIZJ(list2);
                }
                C1846430y2Y c1846430y2Y4 = iMSharePostscriptPanel.b;
                if (c1846430y2Y4 != null && (interfaceC1840010xsC = c1846430y2Y4.LJIILJJIL) != null) {
                    interfaceC1840010xsC.onDialogDismiss();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(SharePackage sharePackage, SharePackage sharePackage2, IMContact iMContact, List<IMContact> list) {
        super(2);
        this.$t = list;
        this.l2 = sharePackage;
        this.l0 = sharePackage2;
        this.l1 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS351S0300000_36(ServiceGroupCreateChooseMemberLimitBlock serviceGroupCreateChooseMemberLimitBlock, Integer num, Integer num2, int i) {
        super(2);
        this.$t = i;
        this.l2 = serviceGroupCreateChooseMemberLimitBlock;
        this.l0 = num;
        this.l1 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(GroupMemberRemovePickerLauncher groupMemberRemovePickerLauncher, GroupMemberRemovePickerLauncher groupMemberRemovePickerLauncher2, InterfaceC1838040xp1 interfaceC1838040xp1, List<C1842120xvb> list) {
        super(2);
        this.$t = list;
        this.l2 = groupMemberRemovePickerLauncher;
        this.l0 = groupMemberRemovePickerLauncher2;
        this.l1 = interfaceC1838040xp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(OtherPublicGroupActivity otherPublicGroupActivity, OtherPublicGroupActivity otherPublicGroupActivity2, OtherPublicGroup otherPublicGroup, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l2 = otherPublicGroupActivity;
        this.l1 = otherPublicGroupActivity2;
        this.l0 = otherPublicGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS351S0300000_36(C1850490y96 c1850490y96, IMContact iMContact, RecommendFriendsInfo recommendFriendsInfo, int i) {
        super(2);
        this.$t = i;
        this.l2 = c1850490y96;
        this.l0 = iMContact;
        this.l1 = recommendFriendsInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS351S0300000_36(ImFastReplyFragment imFastReplyFragment, Context context, ViewGroup viewGroup, int i) {
        super(2);
        this.$t = i;
        this.l2 = imFastReplyFragment;
        this.l1 = context;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(ShareParams shareParams, ShareParams shareParams2, C1840300xsf c1840300xsf, List<? extends IMContact> list) {
        super(2);
        this.$t = list;
        this.l1 = shareParams;
        this.l2 = shareParams2;
        this.l0 = c1840300xsf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS351S0300000_36(ShareParams shareParams, ShareParams shareParams2, IMSharePostscriptPanel iMSharePostscriptPanel, List<IMContact> list) {
        super(2);
        this.$t = list;
        this.l1 = shareParams;
        this.l2 = shareParams2;
        this.l0 = iMSharePostscriptPanel;
    }
}
