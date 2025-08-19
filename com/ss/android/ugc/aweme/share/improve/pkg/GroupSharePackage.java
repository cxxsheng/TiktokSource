package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1087030eHi;
import X.C1087320eIB;
import X.C1087480eIR;
import X.C1087670eIk;
import X.C1089850eMG;
import X.C1089860eMH;
import X.C1091770ePM;
import X.C1093900eSn;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.InterfaceC1084240eDD;
import X.InterfaceC1838920xqR;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.MobParams;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareGroupParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.group.GroupLinkAction;
import com.ss.android.ugc.aweme.im.share.group.GroupNumAction;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.share.improve.channel.DouYinGroupPswChannelV2;
import com.ss.android.ugc.aweme.share.improve.channel.GroupLinkChannelModel;
import com.ss.android.ugc.aweme.share.improve.channel.GroupNumberCopyAdapterChannelModel;
import com.ss.android.ugc.aweme.share.improve.channel.GroupPublicShowAdapterChannelModel;
import com.ss.android.ugc.aweme.share.improve.channel.GroupQrcodeAdapterChannelModel;
import com.ss.android.ugc.aweme.share.improve.channel.GroupTokenAdapterChannelModel;
import com.ss.android.ugc.aweme.share.improve.channel.GroupTokenShareChannel;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.share.service.SharePanelChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GroupSharePackage extends SharePackage {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public static final class Companion {
        public static void LIZ(String str, MobParams mobParams, String str2) {
            String groupCreateType;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("conversation_id", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            if (mobParams != null) {
                groupCreateType = mobParams.getGroupCreateType();
            } else {
                groupCreateType = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_create_type", groupCreateType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_invite_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage$Companion", "addPanelShowEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/bd/im/model/share/MobParams;)V", "0");
        }

        public static void LIZIZ(Activity activity, final String str, String str2, final MobParams mobParams, boolean z, String str3, String str4, boolean z2, String str5, ShareGroupParams shareGroupParams) {
            String enterFrom;
            String str6;
            String str7;
            String enterMethod;
            String enterFrom2;
            String enterMethod2;
            GroupNumAction groupNumActionLJIJ;
            ShareChannelModel shareChannelModelLIZJ;
            C1087320eIB c1087320eIBLJJIZ;
            String str8 = str2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (str != null && str.length() != 0) {
                if (mobParams != null) {
                    enterFrom = mobParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                String str9 = "";
                if (str8 == null) {
                    str8 = "";
                }
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.LIZIZ = str;
                if (str3 == null) {
                    str6 = "";
                } else {
                    str6 = str3;
                }
                builder.LIZJ = str6;
                builder.itemType("group");
                builder.LIZJ("conversation_id", str);
                builder.LIZJ("conversation_icon", str8);
                builder.LIZLLL("key_invite_group_card_new_style", z);
                String string = activity.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                builder.LIZJ("app_name", string);
                if (str4 == null) {
                    str7 = "";
                } else {
                    str7 = str4;
                }
                builder.LIZJ("group_id", str7);
                if (mobParams == null || (enterMethod = mobParams.getEnterMethod()) == null) {
                    enterMethod = "";
                }
                builder.LIZJ("enter_method", enterMethod);
                if (mobParams == null || (enterFrom2 = mobParams.getEnterFrom()) == null) {
                    enterFrom2 = "";
                }
                builder.LIZJ("enter_from", enterFrom2);
                builder.LIZJ("function_type", "group");
                builder.LIZLLL("hideBottomTips", Intrinsics.areEqual(str5, "chat"));
                String string2 = activity.getString(R.string.__res_0x7f1180e4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                builder.LIZJ("key_share_panel_top_title", string2);
                builder.LIZJ("share_panel_id", IMProxy.get().getShareService().LJLILLLLZI(str));
                builder.LIZJ("panel_name", "share_3row_panel");
                builder.LIZJ("schema_type", "42");
                final GroupSharePackage groupSharePackage = new GroupSharePackage(builder);
                IImShareServiceKt.LIZJ(groupSharePackage, "enter_method", "click_share_button");
                groupSharePackage.addMobParam("unique_id", str);
                Bundle extras = groupSharePackage.getExtras();
                if (mobParams == null || (enterMethod2 = mobParams.getEnterMethod()) == null) {
                    enterMethod2 = "";
                }
                extras.putString("enter_method", enterMethod2);
                IExternalShareService shareService = IMProxy.get().getShareService();
                SharePanelScene sharePanelScene = SharePanelScene.GROUP_SHARE_PANEL;
                if (shareService.LJIILJJIL(sharePanelScene.getScene())) {
                    groupSharePackage.getExtras().putString("panel_name", "share_2row_panel");
                    final C1093900eSn c1093900eSn = new C1093900eSn(groupSharePackage, z2, str, mobParams, shareGroupParams);
                    C1089850eMG c1089850eMG = new C1089850eMG();
                    c1089850eMG.LIZIZ(sharePanelScene.getScene());
                    c1089850eMG.LIZIZ = groupSharePackage;
                    c1089850eMG.LIZJ = true;
                    c1089850eMG.LIZLLL = false;
                    ArrayList arrayList = new ArrayList();
                    if (c1093900eSn.LIZIZ) {
                        arrayList.add(ShareFunctionKey.CHAT_MERGE.getFunctionKey());
                    }
                    ShareGroupParams shareGroupParams2 = c1093900eSn.LJ;
                    if (shareGroupParams2 != null && !shareGroupParams2.getSupportGroupNum()) {
                        arrayList.add(ShareFunctionKey.IM_SHARE_GROUP_NUMBER.getFunctionKey());
                    }
                    InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
                    String str10 = c1093900eSn.LIZJ;
                    if (str10 != null) {
                        str9 = str10;
                    }
                    if (!interfaceC1838920xqRLJI.LJIIJ(str9)) {
                        arrayList.add(ShareFunctionKey.COPY_LINK.getFunctionKey());
                    }
                    c1089850eMG.LJFF = arrayList;
                    c1089850eMG.LJ = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.share.config.producer.GroupShareConfigProducer$getShareCallback$1
                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareResult(boolean z3) {
                            IImShareCallback.DefaultImpls.onShareResult(this, z3);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public boolean onPreShare(SharePackage sharePackage) {
                            return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareCancel(SharePackage sharePackage) {
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareFailed(SharePackage sharePackage) {
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onContactSelect(IMContact contact) {
                            Intrinsics.checkNotNullParameter(contact, "contact");
                            IMProxy.get().getShareService().LJJIIJZLJL(c1093900eSn.LIZ, contact, "chat_head");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onChannelShare(String str11, SharePackage sharePackage) {
                            IImShareCallback.DefaultImpls.onChannelShare(this, str11, sharePackage);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                            IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                            IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                            IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                            IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                            IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareSuccess(SharePackage sharePackage, boolean z3) {
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                            IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onPanelHeadClick(boolean z3, IMContact iMContact, String str11) {
                            IImShareCallback.DefaultImpls.onPanelHeadClick(this, z3, iMContact, str11);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                            IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                            IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                            IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
                            IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onChannelShare(String channelKey, boolean z3, SharePackage sharePackage, Context context) {
                            String enterFrom3;
                            String enterFrom4;
                            Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (!TextUtils.isEmpty(channelKey)) {
                                String enterFrom5 = null;
                                if (Intrinsics.areEqual(channelKey, ShareFunctionKey.SHARE_COPY_TOKEN.getFunctionKey())) {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("conversation_id", c1093900eSn.LIZJ);
                                    C1093900eSn c1093900eSn2 = c1093900eSn;
                                    MobParams mobParams2 = c1093900eSn2.LIZLLL;
                                    if (mobParams2 != null) {
                                        enterFrom4 = mobParams2.getEnterFrom();
                                    } else {
                                        enterFrom4 = null;
                                    }
                                    if (!TextUtils.isEmpty(enterFrom4)) {
                                        MobParams mobParams3 = c1093900eSn2.LIZLLL;
                                        if (mobParams3 != null) {
                                            enterFrom5 = mobParams3.getEnterFrom();
                                        }
                                        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom5);
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_method", "group_invite_panel");
                                    eventMapBuilderNewBuilder.appendParam("share_mode", 1);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_inner_invite_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.config.producer.GroupShareConfigProducer", "com.ss.android.ugc.aweme.share.config.producer.GroupShareConfigProducer$getShareCallback$1", "onChannelShare", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                                    return;
                                }
                                if (!Intrinsics.areEqual(channelKey, ShareFunctionKey.GROUP_QR_CODE.getFunctionKey())) {
                                    return;
                                }
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("conversation_id", c1093900eSn.LIZJ);
                                C1093900eSn c1093900eSn3 = c1093900eSn;
                                MobParams mobParams4 = c1093900eSn3.LIZLLL;
                                if (mobParams4 != null) {
                                    enterFrom3 = mobParams4.getEnterFrom();
                                } else {
                                    enterFrom3 = null;
                                }
                                if (!TextUtils.isEmpty(enterFrom3)) {
                                    MobParams mobParams5 = c1093900eSn3.LIZLLL;
                                    if (mobParams5 != null) {
                                        enterFrom5 = mobParams5.getEnterFrom();
                                    }
                                    eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom5);
                                }
                                eventMapBuilderNewBuilder2.appendParam("enter_method", "group_invite_panel");
                                eventMapBuilderNewBuilder2.appendParam("share_mode", 2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_inner_invite_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.config.producer.GroupShareConfigProducer", "com.ss.android.ugc.aweme.share.config.producer.GroupShareConfigProducer$getShareCallback$1", "onChannelShare", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                            }
                        }
                    };
                    c1089850eMG.LJIIJ = 42;
                    c1089850eMG.LJIIJJI = str;
                    c1089850eMG.LJIIL = str3;
                    c1089850eMG.LJIILIIL = str4;
                    c1089850eMG.LJIILJJIL = "group_invite_panel";
                    c1089850eMG.LJIILL = mobParams;
                    c1089850eMG.LJIILLIIL = 19;
                    c1089850eMG.LJJIFFI = true;
                    C1089860eMH c1089860eMHLIZ = c1089850eMG.LIZ();
                    IShareAbility share = PlatformAbility.LIZIZ.getShare();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    share.openSharePanel((FragmentActivity) activity, c1089860eMHLIZ);
                    LIZ(str, mobParams, enterFrom);
                    return;
                }
                groupSharePackage.getExtras().putString("panel_name", "share_3row_panel");
                C1087030eHi c1087030eHiLIZ = C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0ePR
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZJ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                        C1091790ePO.LIZIZ(this, sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(String channelKey, boolean z3, SharePackage sharePackage, Context context) {
                        String enterFrom3;
                        String enterFrom4;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!TextUtils.isEmpty(channelKey)) {
                            String enterFrom5 = null;
                            if (Intrinsics.areEqual(channelKey, "douyin_group_psw")) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("conversation_id", str);
                                MobParams mobParams2 = mobParams;
                                if (mobParams2 != null) {
                                    enterFrom4 = mobParams2.getEnterFrom();
                                } else {
                                    enterFrom4 = null;
                                }
                                if (!TextUtils.isEmpty(enterFrom4)) {
                                    if (mobParams2 != null) {
                                        enterFrom5 = mobParams2.getEnterFrom();
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom5);
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_method", "group_invite_panel");
                                eventMapBuilderNewBuilder.appendParam("share_mode", 1);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_inner_invite_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage$Companion$showNewGroupSharePanel$commonConfigBuilder$1", "onChannelShare", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                                return;
                            }
                            if (!Intrinsics.areEqual(channelKey, "qr_code")) {
                                return;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("conversation_id", str);
                            MobParams mobParams3 = mobParams;
                            if (mobParams3 != null) {
                                enterFrom3 = mobParams3.getEnterFrom();
                            } else {
                                enterFrom3 = null;
                            }
                            if (!TextUtils.isEmpty(enterFrom3)) {
                                if (mobParams3 != null) {
                                    enterFrom5 = mobParams3.getEnterFrom();
                                }
                                eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom5);
                            }
                            eventMapBuilderNewBuilder2.appendParam("enter_method", "group_invite_panel");
                            eventMapBuilderNewBuilder2.appendParam("share_mode", 2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_inner_invite_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage$Companion$showNewGroupSharePanel$commonConfigBuilder$1", "onChannelShare", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                        }
                    }
                }, null, -1);
                c1087030eHiLIZ.LJIILIIL = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage$Companion$showNewGroupSharePanel$commonConfigBuilder$2$1
                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareResult(boolean z3) {
                        IImShareCallback.DefaultImpls.onShareResult(this, z3);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public boolean onPreShare(SharePackage sharePackage) {
                        return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareCancel(SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareFailed(SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onContactSelect(IMContact contact) {
                        Intrinsics.checkNotNullParameter(contact, "contact");
                        IImShareCallback.DefaultImpls.onContactSelect(this, contact);
                        IMProxy.get().getShareService().LJJIIJZLJL(groupSharePackage, contact, "chat_head");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onChannelShare(String str11, SharePackage sharePackage) {
                        IImShareCallback.DefaultImpls.onChannelShare(this, str11, sharePackage);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                        IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                        IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                        IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                        IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                        IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareSuccess(SharePackage sharePackage, boolean z3) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onPanelHeadClick(boolean z3, IMContact iMContact, String str11) {
                        IImShareCallback.DefaultImpls.onPanelHeadClick(this, z3, iMContact, str11);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                        IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                        IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                        IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onChannelShare(String str11, boolean z3, SharePackage sharePackage, Context context) {
                        IImShareCallback.DefaultImpls.onChannelShare(this, str11, z3, sharePackage, context);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
                        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
                    }
                };
                IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                C1091770ePM c1091770ePM = new C1091770ePM(activity, groupSharePackage, c1087030eHiLIZ);
                c1091770ePM.LJII = R.style.__res_0x7f120718;
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (conversationLJII != null && IMProxy.get().getShareService().LJZI(conversationLJII) && (c1087320eIBLJJIZ = IMProxy.get().getGroupService().LJJIZ()) != null) {
                    c1091770ePM.LIZ(new GroupPublicShowAdapterChannelModel(c1087320eIBLJJIZ));
                }
                if (!z2 && (shareChannelModelLIZJ = iShareFeedServiceLJJI.LIZJ(SharePanelChannelKey.ChatMerge.getValue())) != null) {
                    c1091770ePM.LIZ(shareChannelModelLIZJ);
                }
                GroupLinkAction groupLinkActionLJJIIJZLJL = IMProxy.get().getGroupService().LJJIIJZLJL(str, enterFrom);
                if (groupLinkActionLJJIIJZLJL != null) {
                    c1091770ePM.LIZ(new GroupLinkChannelModel(groupLinkActionLJJIIJZLJL));
                }
                C1087480eIR c1087480eIRLJJIL = IMProxy.get().getGroupService().LJJIL(str, str3, str4, "group_invite_panel", mobParams);
                if (c1087480eIRLJJIL != null) {
                    c1091770ePM.LIZ(new GroupQrcodeAdapterChannelModel(c1087480eIRLJJIL));
                }
                c1091770ePM.LIZ(new GroupTokenAdapterChannelModel(new GroupTokenShareChannel(groupSharePackage, new DouYinGroupPswChannelV2(), str, 19, new MobParams(enterFrom, "group_invite_panel", null))));
                if (shareGroupParams != null && shareGroupParams.getSupportGroupNum() && (groupNumActionLJIJ = IMProxy.get().getGroupService().LJIJ(str, "group_invite_panel", "group_invite_panel")) != null) {
                    c1091770ePM.LIZ(new GroupNumberCopyAdapterChannelModel(groupNumActionLJIJ));
                }
                new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS382S0000000_24.get$arr$(129));
                LIZ(str, mobParams, enterFrom);
            }
        }
    }
}
