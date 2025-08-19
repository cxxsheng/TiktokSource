package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn;

import X.C08TW;
import X.C08UZ;
import X.C0O3W;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1042140d7J;
import X.C1049760dJb;
import X.C1051250dM0;
import X.C1052230dNa;
import X.C1055690dTA;
import X.C1058500dXh;
import X.C1059390dZ8;
import X.C1060390dak;
import X.C2038307ru;
import X.InterfaceC1036390cy2;
import X.InterfaceC1051300dM5;
import X.InterfaceC1058400dXX;
import X.InterfaceC1058480dXf;
import android.text.Editable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickGifRecommendInputSearchExperiment;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnViewModel;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.CommentGroupChatModel;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS94S0110000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PublishBtnViewModel extends StateViewModel<C1060390dak> implements InterfaceC1036390cy2 {
    public static final /* synthetic */ int j = 0;
    public final C1055690dTA g;
    public InterfaceC1058480dXf h;
    public InterfaceC1058400dXX i;

    public final InterfaceC1058480dXf ml1() {
        if (this.h == null) {
            C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
            C1055690dTA c1055690dTA = this.g;
            c1058500dXh.getClass();
            this.h = C1058500dXh.LIZ(c1055690dTA);
        }
        return this.h;
    }

    @Override // X.InterfaceC1036390cy2
    public final void sI(boolean z) {
        ll1(new ALambdaS94S0110000_24(C1059390dZ8.LIZ(this.g), z, 3));
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1049760dJb) {
            Ru0(false);
        } else {
            if (!(event instanceof C08UZ)) {
                return;
            }
            UZ(((C08UZ) event).LIZ);
        }
    }

    @Override // X.InterfaceC1036390cy2
    public final void UZ(final String method) {
        ViewModelProvider viewModelProviderOf;
        C2038307ru c2038307ru;
        QLiveData<String> qLiveData;
        Editable editableMV0;
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPublishComment: ");
        sb.append(method);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        CommentRoot<?> commentRoot = this.g.d;
        if (commentRoot != null && !C1042140d7J.LIZ(commentRoot)) {
            C1052230dNa.LIZJ("tryPublishComment: cannot comment");
            DmtToast.makeNeutralToast(this.g.b, R.string.__res_0x7f111f15).show();
            return;
        }
        FragmentActivity fragmentActivity = this.g.b;
        if (fragmentActivity.getApplication() != null && (viewModelProviderOf = ViewModelProviders.of(fragmentActivity)) != null && (c2038307ru = (C2038307ru) viewModelProviderOf.get(C2038307ru.class)) != null && (qLiveData = c2038307ru.b) != null) {
            InterfaceC1058480dXf interfaceC1058480dXfMl1 = ml1();
            if (interfaceC1058480dXfMl1 != null) {
                editableMV0 = interfaceC1058480dXfMl1.mV0();
            } else {
                editableMV0 = null;
            }
            qLiveData.setValue(String.valueOf(editableMV0));
        }
        C1051250dM0.LIZ(this.g.b, new InterfaceC1051300dM5() { // from class: X.0dT9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1051300dM5
            public final void LIZ() {
                Editable editableMV02;
                CommentGroupChatModel commentGroupChatModel;
                Integer numValueOf;
                String clickType;
                String accountType;
                Emoji emoji;
                int i;
                boolean z;
                int i2;
                String conversationId;
                String picChallengeEnterMethod;
                Collection collectionEmptyList;
                Collection collectionEmptyList2;
                Editable editable;
                int iIntValue;
                String str;
                String str2;
                List<ImageModel> list;
                UrlModel urlModel;
                List<String> urlList;
                InputContent inputContentLJI;
                InputContent inputContentLJI2;
                InputContent inputContentLJI3;
                InputContent inputContentLJI4;
                InterfaceC1058480dXf interfaceC1058480dXfMl12;
                Editable editableMV03;
                List<ImageModel> list2;
                String clickType2;
                Emoji emoji2;
                MentionHintHelper mentionHintHelperVR0;
                PublishBtnViewModel publishBtnViewModel = this.LIZ;
                String str3 = method;
                if (publishBtnViewModel.i == null) {
                    C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
                    C1055690dTA c1055690dTA = publishBtnViewModel.g;
                    c1048990dIM.getClass();
                    publishBtnViewModel.i = C1048990dIM.LIZ(c1055690dTA);
                }
                InterfaceC1058400dXX interfaceC1058400dXX = publishBtnViewModel.i;
                if (interfaceC1058400dXX != null && (mentionHintHelperVR0 = interfaceC1058400dXX.VR0()) != null) {
                    mentionHintHelperVR0.hideMentionHint();
                }
                InterfaceC1058480dXf interfaceC1058480dXfMl13 = publishBtnViewModel.ml1();
                if (interfaceC1058480dXfMl13 != null) {
                    editableMV02 = interfaceC1058480dXfMl13.mV0();
                } else {
                    editableMV02 = null;
                }
                InputContent inputContentLJI5 = publishBtnViewModel.g.LJI();
                if (inputContentLJI5 != null) {
                    commentGroupChatModel = inputContentLJI5.LJIIIZ;
                } else {
                    commentGroupChatModel = null;
                }
                InputContent inputContentLJI6 = publishBtnViewModel.g.LJI();
                if (inputContentLJI6 != null && (emoji2 = inputContentLJI6.LJ) != null) {
                    numValueOf = Integer.valueOf(emoji2.getEmojiType());
                } else {
                    numValueOf = null;
                }
                PublishMobParam publishMobParam = new PublishMobParam();
                CommentMobParameters commentMobParameters = publishBtnViewModel.g.s;
                if (commentMobParameters != null) {
                    clickType = commentMobParameters.getClickType();
                } else {
                    clickType = null;
                }
                if (!Intrinsics.areEqual(clickType, "click_emoji_icon")) {
                    CommentMobParameters commentMobParameters2 = publishBtnViewModel.g.s;
                    if (commentMobParameters2 != null) {
                        clickType2 = commentMobParameters2.getClickType();
                    } else {
                        clickType2 = null;
                    }
                    publishMobParam.LJIL = clickType2;
                }
                CommentMobParameters commentMobParameters3 = publishBtnViewModel.g.s;
                if (commentMobParameters3 != null) {
                    accountType = commentMobParameters3.getAccountType();
                } else {
                    accountType = null;
                }
                publishMobParam.LJJL = accountType;
                InputContent inputContentLJI7 = publishBtnViewModel.g.LJI();
                if (inputContentLJI7 != null) {
                    emoji = inputContentLJI7.LJ;
                } else {
                    emoji = null;
                }
                if (emoji != null && CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
                    C1055690dTA c1055690dTA2 = publishBtnViewModel.g;
                    if (c1055690dTA2.H) {
                        publishMobParam.LJJJJLL = 1;
                        publishMobParam.LJJJJZ = c1055690dTA2.I;
                        c1055690dTA2.I = "";
                        publishBtnViewModel.g.H = false;
                    }
                }
                if (numValueOf != null && numValueOf.intValue() == 22) {
                    i = 1;
                } else {
                    i = 0;
                }
                publishMobParam.LJJJJZI = i;
                InputContent inputContentLJI8 = publishBtnViewModel.g.LJI();
                if (inputContentLJI8 == null || inputContentLJI8.LJ == null || (((inputContentLJI = publishBtnViewModel.g.LJI()) != null && inputContentLJI.LJIIIIZZ != null) || (((inputContentLJI2 = publishBtnViewModel.g.LJI()) != null && (list2 = inputContentLJI2.LJFF) != null && !list2.isEmpty()) || (((inputContentLJI3 = publishBtnViewModel.g.LJI()) != null && inputContentLJI3.LJI != null) || (((inputContentLJI4 = publishBtnViewModel.g.LJI()) != null && inputContentLJI4.LJIIIZ != null) || ((interfaceC1058480dXfMl12 = publishBtnViewModel.ml1()) != null && (editableMV03 = interfaceC1058480dXfMl12.mV0()) != null && editableMV03.length() > 0)))))) {
                    z = false;
                } else {
                    z = true;
                }
                publishMobParam.LJJJLIIL = z;
                C1055690dTA c1055690dTA3 = publishBtnViewModel.g;
                publishMobParam.LJJJ = c1055690dTA3.G;
                InputContent inputContentLJI9 = c1055690dTA3.LJI();
                if (inputContentLJI9 != null && (list = inputContentLJI9.LJFF) != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (urlList = urlModel.getUrlList()) != null) {
                    CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                }
                if (commentGroupChatModel == null) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                publishMobParam.LJJJI = i2;
                if (commentGroupChatModel != null) {
                    conversationId = commentGroupChatModel.getConversationId();
                } else {
                    conversationId = null;
                }
                publishMobParam.LJJJIL = conversationId;
                CommentMobParameters commentMobParameters4 = publishBtnViewModel.g.s;
                if (commentMobParameters4 != null) {
                    picChallengeEnterMethod = commentMobParameters4.getPicChallengeEnterMethod();
                } else {
                    picChallengeEnterMethod = null;
                }
                publishMobParam.LJJLIIIJJI = picChallengeEnterMethod;
                ArrayList arrayList = new ArrayList();
                InterfaceC1058480dXf interfaceC1058480dXfMl14 = publishBtnViewModel.ml1();
                if (interfaceC1058480dXfMl14 == null || (collectionEmptyList = interfaceC1058480dXfMl14.Gj()) == null) {
                    collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(collectionEmptyList);
                InterfaceC1058480dXf interfaceC1058480dXfMl15 = publishBtnViewModel.ml1();
                if (interfaceC1058480dXfMl15 == null || (collectionEmptyList2 = interfaceC1058480dXfMl15.ue1()) == null) {
                    collectionEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(collectionEmptyList2);
                if (commentGroupChatModel != null) {
                    String strLIZ = C1052790dOU.LIZ(String.valueOf(editableMV02), commentGroupChatModel.getGroupName());
                    int iLIZIZ = C1052790dOU.LIZIZ(strLIZ, commentGroupChatModel.getGroupName());
                    TextExtraStruct textExtraStruct = new TextExtraStruct();
                    textExtraStruct.setStart(iLIZIZ);
                    textExtraStruct.setConversationId(commentGroupChatModel.getConversationId());
                    textExtraStruct.setEnd(strLIZ.length());
                    textExtraStruct.setBoldText(true);
                    textExtraStruct.setClickable(true);
                    textExtraStruct.setType(16);
                    arrayList.add(textExtraStruct);
                    editable = strLIZ;
                } else {
                    editable = editableMV02;
                }
                C1055690dTA c1055690dTA4 = publishBtnViewModel.g;
                InterfaceC1055700dTB interfaceC1055700dTB = c1055690dTA4.E;
                if (interfaceC1055700dTB != null) {
                    ClickPublishParams clickPublishParams = new ClickPublishParams(editable, arrayList, c1055690dTA4.LJI(), str3, publishMobParam);
                    clickPublishParams.LJIIIIZZ(publishBtnViewModel.g.x);
                    interfaceC1055700dTB.LIZLLL(clickPublishParams);
                }
                ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
                LinkedHashMap<String, Integer> emojiCountMap = EmojiServiceProxy.get().LJ(editableMV02);
                boolean zLIZJ = EmojiServiceProxy.get().LIZJ(editableMV02, emojiCountMap);
                String emojiResourceMd5 = smartAdapter.getEmojiResourceMd5();
                String str4 = publishBtnViewModel.g.q;
                Intrinsics.checkNotNullParameter(emojiCountMap, "emojiCountMap");
                if (!emojiCountMap.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    for (Map.Entry<String, Integer> entry : emojiCountMap.entrySet()) {
                        String key = entry.getKey();
                        int iIntValue2 = entry.getValue().intValue();
                        sb2.append(key);
                        sb2.append(',');
                        sb3.append(iIntValue2);
                        sb3.append(',');
                    }
                    if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == ',') {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    if (sb3.length() > 0 && sb3.charAt(sb3.length() - 1) == ',') {
                        sb3.deleteCharAt(sb3.length() - 1);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (!Intrinsics.areEqual("fresh_friend_card", str4)) {
                        str4 = UGCMonitor.EVENT_COMMENT;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str4);
                    eventMapBuilderNewBuilder.appendParam("md5", emojiResourceMd5);
                    if (zLIZJ) {
                        str2 = "only_emoji";
                    } else {
                        str2 = "text";
                    }
                    eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, str2);
                    eventMapBuilderNewBuilder.appendParam("emoji_name", sb2.toString());
                    eventMapBuilderNewBuilder.appendParam("cnt", sb3.toString());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("send_emoji", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "sendSmallEmojiSendEvent", "(Ljava/lang/String;Ljava/util/LinkedHashMap;ZLjava/lang/String;)V", "0");
                }
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
                String strLJFF = EmojiBusinessMobHelper.LJFF(iIntValue, null, null);
                String strLJII = EmojiBusinessMobHelper.LJII(numValueOf, null);
                if (zLIZJ) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                if (numValueOf != null) {
                    numValueOf.intValue();
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("tab_name", strLJII);
                    eventMapBuilderNewBuilder2.appendParam("emoji_type", strLJFF);
                    eventMapBuilderNewBuilder2.appendParam("is_with_text", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("send_comment_emoji", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "sendCommentEmojiMob", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                }
            }
        });
        C1041840d6p.LIZ(new C1041850d6q("input_send_tap", C0O3W.LIZIZ(this.g.e), this.g.d, null, false, 120), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0105  */
    @Override // X.InterfaceC1036390cy2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ru0(boolean r6) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnViewModel.Ru0(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishBtnViewModel(C1055690dTA inputContext, C1060390dak initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            StateViewModel.jl1(InterfaceC1036390cy2.class, this, fragment);
        }
    }
}
