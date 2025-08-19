package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.urgereply;

import X.C05J3;
import X.C0MPA;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1750190vXK;
import X.C1754270vdu;
import X.C1866710yZG;
import X.C1919900zx3;
import X.C20437114rG;
import X.C559630LqQ;
import X.C576640Mcl;
import X.InterfaceC557060LmH;
import Y.ACListenerS7S0101000_2;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMB2CUrgeReplyDialogConfig;
import com.ss.android.ugc.aweme.im.abtest.IMB2CUrgeReplyOptimizeEnable;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.group.model.B2CUrgeCommitResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S1101000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class UrgeReplyUtils {
    public static final UrgeReplyUtils LIZ = new UrgeReplyUtils();

    public static void LIZIZ(String conversationId) {
        Conversation conversationLJII;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (IMB2CUrgeReplyOptimizeEnable.LIZ() && conversationId.length() != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:hint_info")) != null && str.length() != 0) {
            String str2 = conversationLJII.getLocalKV().get("a:s_last_consumed_hint_info");
            if (((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) || Intrinsics.areEqual(str2, str)) {
                return;
            }
            if (str == null) {
                str = "";
            }
            ConversationExtKt.LLLII(conversationLJII, "a:s_last_consumed_hint_info", str, true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static void LIZJ(FragmentManager fragmentManager, final int i) {
        Activity validTopActivity;
        FragmentActivity fragmentActivityAsFragmentActivity;
        boolean z;
        long jLongValue;
        FragmentManager supportFragmentManager = fragmentManager;
        if (IMB2CUrgeReplyOptimizeEnable.LIZ() && (validTopActivity = ActivityStack.getValidTopActivity()) != null && (fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(validTopActivity)) != null) {
            IMKevaConfig.Companion.getClass();
            long lastShowUrgeReplyGuideTime = C1750190vXK.LIZ().getLastShowUrgeReplyGuideTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (lastShowUrgeReplyGuideTime > 0) {
                long j = jCurrentTimeMillis - lastShowUrgeReplyGuideTime;
                IMB2CUrgeReplyDialogConfig.LIZ.getClass();
                Long lLIZJ = ((C1919900zx3) IMB2CUrgeReplyDialogConfig.LIZJ.getValue()).LIZJ();
                if (lLIZJ != null) {
                    jLongValue = lLIZJ.longValue();
                } else {
                    jLongValue = 2592000;
                }
                if (j < jLongValue * 1000) {
                    return;
                }
            }
            C1750190vXK.LIZ().setLastShowUrgeReplyGuideTime(jCurrentTimeMillis);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivityAsFragmentActivity, 0);
            duxInfoPanelView.setMinimumHeight(0);
            duxInfoPanelView.setMinHeight(0);
            IMB2CUrgeReplyDialogConfig.LIZ.getClass();
            Lazy lazy = IMB2CUrgeReplyDialogConfig.LIZJ;
            String strLJ = ((C1919900zx3) lazy.getValue()).LJ();
            if (strLJ != null && strLJ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && strLJ != null) {
                ImageView topBannerView = duxInfoPanelView.getTopBannerView();
                ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = DuxUnitExtensionKt.dp2px(ReportExperiment.MASK_REPORT);
                marginLayoutParams.height = DuxUnitExtensionKt.dp2px(167);
                marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams);
                topBannerView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(topBannerView);
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJ));
                frescoLoadParams.setUrlModel(urlModel);
                frescoLoadParams.setCallerId("UrgeReplyUtils");
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityAsFragmentActivity, R.color.__res_0x7f060040));
                frescoLoadParams.setAutoPlayAnimations(true);
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_INSIDE;
                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            }
            String strLIZLLL = ((C1919900zx3) lazy.getValue()).LIZLLL();
            String str = "";
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            duxInfoPanelView.setTitle(strLIZLLL);
            String strLIZIZ = ((C1919900zx3) lazy.getValue()).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            duxInfoPanelView.setDesc(strLIZIZ);
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(fragmentActivityAsFragmentActivity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            String strLIZ = ((C1919900zx3) lazy.getValue()).LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            duxInfoPanelSingleBtnActionView.setBtnText(str);
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS7S0101000_2(i, objectRef, 30));
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.content(duxInfoPanelView);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivityAsFragmentActivity, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS7S0101000_2(i, objectRef, 29));
            builder.header(basicPanelDefaultHeader);
            builder.allowHeaderFloating(true);
            builder.LJIILL = true;
            builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.04pt
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C05J3.LIZIZ(i, "cancel");
                }
            });
            ?? Build = builder.build();
            objectRef.element = Build;
            if (supportFragmentManager == null) {
                supportFragmentManager = fragmentActivityAsFragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            }
            Build.show(supportFragmentManager, "urge_reply_guide_dialog");
            C1866710yZG.LJFF("urge_reply_guide_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", C05J3.LIZ(i))));
        }
    }

    public static void LIZ(final Context context, String conversationId, AdapterController adapterController, final int i, final FragmentManager fragmentManager) {
        Object next;
        long msgId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(adapterController, "adapterController");
        if (!IMB2CUrgeReplyOptimizeEnable.LIZ()) {
            return;
        }
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            C559630LqQ.LJFF("conversation not found", false, false, true, 4);
            return;
        }
        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "UrgeReplyUtils.b2cUrgeCommit");
        if (iMUserLJIJJLI == null) {
            C559630LqQ.LJFF("find user failed", false, false, true, 4);
            return;
        }
        final List listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
        Iterator it = listLJIILLIIL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!C1729600v07.LJJJJIZL((Message) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Message message = (Message) next;
        if (message == null) {
            C559630LqQ.LJFF("find lastNonSystemMessage failed", false, false, true, 4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId is ");
        sb.append(conversationId);
        sb.append(", urgeCommitType is ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        String secUid = iMUserLJIJJLI.getSecUid();
        long conversationShortId = conversationLJII.getConversationShortId();
        if (message != null) {
            msgId = message.getMsgId();
        } else {
            msgId = 0;
        }
        ChatRoomApiUtil.LIZ.b2cUrgeCommit(secUid, conversationShortId, msgId, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<B2CUrgeCommitResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.urgereply.UrgeReplyUtils$b2cUrgeCommit$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(B2CUrgeCommitResponse b2CUrgeCommitResponse) {
                Object next2;
                B2CUrgeCommitResponse response = b2CUrgeCommitResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.status_code != 0) {
                    if (IMExtensionsKt.isNonNullOrEmpty(response.status_msg)) {
                        DuxToast.showText(context, response.status_msg);
                    } else {
                        DuxToast.showText(context, R.string.__res_0x7f11452a);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("status_code=");
                    sb2.append(response.status_code);
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                } else {
                    Integer numLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
                    if (numLJJLIIIJLLLLLLLZ != null) {
                        int iIntValue = numLJJLIIIJLLLLLLLZ.intValue();
                        Iterator<T> it2 = listLJIILLIIL.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                Message message2 = (Message) next2;
                                if (message2.getMsgType() == 1 && C1731290v2q.LIZJ(message2) == iIntValue && !C1729600v07.LJJII(message2)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        Message message3 = (Message) next2;
                        if (message3 != null) {
                            int i2 = i;
                            UrgeReplyUtils urgeReplyUtils = UrgeReplyUtils.LIZ;
                            String strLJJLIIJ = response.LJJLIIJ();
                            urgeReplyUtils.getClass();
                            if (strLJJLIIJ != null && strLJJLIIJ.length() != 0) {
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(message3);
                                if (!(baseContentLIZ instanceof SystemContent)) {
                                    C559630LqQ.LJFF("baseContent should be SystemContent", false, false, false, 14);
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("conversationId is ");
                                    sb3.append(message3.getConversationId());
                                    sb3.append(", urgeCommitType is ");
                                    sb3.append(i2);
                                    IMLog.i(StringBuilderCache.release(sb3));
                                    SystemContent systemContent = (SystemContent) baseContentLIZ;
                                    systemContent.setNewTips(strLJJLIIJ);
                                    systemContent.setScene("b2c_update_urge_to_urged");
                                    message3.updateContent(baseContentLIZ);
                                    message3.addLocalExt("delete_after_quit", "false");
                                    message3.addLocalExt("delete_after_reply", "false");
                                    message3.addLocalExt("insert_notice_updated", "true");
                                    UpdateMessageParam.LJIIIIZZ.getClass();
                                    UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                                    builder.LIZJ = true;
                                    builder.LIZLLL = true;
                                    C1736770vBg.LJJIFFI(message3, builder.LIZ());
                                }
                            } else {
                                C559630LqQ.LJFF("replaceNoticeText is required", false, false, false, 14);
                            }
                        } else {
                            UrgeReplyUtils urgeReplyUtils2 = UrgeReplyUtils.LIZ;
                            Conversation conversation = conversationLJII;
                            int i3 = i;
                            String strLJJLIIJ2 = response.LJJLIIJ();
                            urgeReplyUtils2.getClass();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("conversationId is ");
                            sb4.append(conversation.getConversationId());
                            sb4.append(", urgeCommitType is ");
                            sb4.append(i3);
                            IMLog.i(StringBuilderCache.release(sb4));
                            SystemContent systemContent2 = new SystemContent();
                            systemContent2.setType(iIntValue);
                            systemContent2.setTips(strLJJLIIJ2);
                            systemContent2.setScene("b2c_insert_urged_notice");
                            InterfaceC557060LmH.LIZ.getClass();
                            C0MPA.LIZ();
                            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                            builderLIZ.content(GsonUtil.LJIIJJI(systemContent2));
                            builderLIZ.msgType(1);
                            builderLIZ.LIZ.localExt = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("delete_after_quit", "false"), TuplesKt.to("delete_after_reply", "false"), TuplesKt.to("insert_notice_updated", "true"));
                            builderLIZ.conversation(conversation);
                            Message messageBuild = builderLIZ.build();
                            messageBuild.setMsgStatus(5);
                            messageBuild.putLocalCache(-1, Boolean.TRUE);
                            C1736770vBg.LIZ(messageBuild, null, null, null);
                        }
                        if (IMExtensionsKt.isNonNullOrEmpty(response.status_msg)) {
                            DuxToast.showText(context, response.status_msg);
                        } else {
                            DuxToast.showText(context, R.string.__res_0x7f114c89);
                        }
                        if (Intrinsics.areEqual(response.LJJLIIIJLJLI(), Boolean.TRUE)) {
                            UrgeReplyUtils urgeReplyUtils3 = UrgeReplyUtils.LIZ;
                            int i4 = i;
                            FragmentManager fragmentManager2 = fragmentManager;
                            urgeReplyUtils3.getClass();
                            UrgeReplyUtils.LIZJ(fragmentManager2, i4);
                        }
                    } else {
                        Context context2 = context;
                        C559630LqQ.LJFF("aweType is required", false, false, false, 14);
                        DuxToast.showText(context2, R.string.__res_0x7f11452a);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 53), new AConsumerS129S0100000_42((Function1) new ALambdaS12S1101000_2(conversationId, i, context, 0), 53));
    }
}
