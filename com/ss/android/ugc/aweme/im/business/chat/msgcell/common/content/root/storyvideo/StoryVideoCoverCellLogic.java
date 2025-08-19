package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.AbstractC1714740uc9;
import X.C0MGX;
import X.C0MXR;
import X.C0MZA;
import X.C0MZH;
import X.C0MZZ;
import X.C1704980uMP;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1732430v4g;
import X.C1736770vBg;
import X.C1743720vMt;
import X.C1746200vQt;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C408980Fu1;
import X.C559630LqQ;
import X.C572360MQd;
import X.C574620MYv;
import X.C574650MYy;
import X.C577040MdP;
import X.C580980Mjl;
import X.InterfaceC558320LoJ;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.common.utils.UExKt;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.CoverSizeHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS1S0411000_13;
import kotlin.jvm.internal.ALambdaS3S0211000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class StoryVideoCoverCellLogic extends AbsCellLogic<StoryVideoCoverState, StoryVideoCoverCellUI> {
    public final AdapterController<Message> adapterController;
    public final Function1<String, Unit> attachReportListener;
    public final StoryVideoContent content;
    public final Function1<Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> contentClickListener;
    public Map<String, String> logParam;
    public String mToUserId;
    public final AbstractC1714740uc9 messageModel;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy preloadHelper$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final StoryVideoPreloadHelper getPreloadHelper() {
        return (StoryVideoPreloadHelper) this.preloadHelper$delegate.getValue();
    }

    private final boolean blockVideoPlay() {
        if (PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing()) {
            UIUtils.displayToast(getContext(), R.string.__res_0x7f1143b9);
            return true;
        }
        return false;
    }

    private final String getToUserIdIfSingleChat() {
        Conversation conversationLJII;
        if (!isGroupChat(getCurrentMessage()) && (conversationLJII = C1723450uqC.LIZ().LJII(getCurrentMessage().getConversationId())) != null) {
            return ConversationExtKt.LJIL(conversationLJII);
        }
        return "";
    }

    public final int getScreenWidth() {
        if (getSessionInfo().isInPadMode()) {
            ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(getContext(), ChatScreenSizeLogic.class, RipsScene.ChatRoom);
            if (chatScreenSizeLogic == null) {
                return ScreenUtils.getScreenWidth(getContext());
            }
            return chatScreenSizeLogic.LJIJI();
        }
        return ScreenUtils.getScreenWidth(getContext());
    }

    private final Pair<Integer, Integer> generateNormalSize() {
        if (this.content == null) {
            return new Pair<>(0, 0);
        }
        Pair pairLIZ = C572360MQd.LIZ(MediaViewSizeHelper.LJI(r2.getWidth(), r2.getHeight(), false));
        int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue, RangesKt___RangesKt.coerceAtMost(C1743720vMt.LIZ(0, getContext(), false), (int) (getScreenWidth() - UExKt.dp(166))));
        return new Pair<>(Integer.valueOf(iCoerceAtMost), Integer.valueOf((int) (iIntValue2 * (iCoerceAtMost / iIntValue))));
    }

    private final void initLogParamIfNeed() {
        String str;
        if (this.logParam == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.logParam = linkedHashMap;
            linkedHashMap.put("to_user_id", this.mToUserId);
            Map<String, String> map = this.logParam;
            Map<String, String> map2 = null;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logParam");
                map = null;
            }
            if (isGroupChat(getCurrentMessage())) {
                str = "group";
            } else {
                str = "private";
            }
            map.put("chat_type", str);
            Map<String, String> map3 = this.logParam;
            if (map3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logParam");
            } else {
                map2 = map3;
            }
            map2.put("conversation_id", getCurrentMessage().getConversationId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        boolean z;
        Object objCreateFailure;
        long createTimeStampLong;
        final int iLJII;
        final String str;
        if (this.content != null) {
            getPreloadHelper().LJ(getContext(), getCurrentMessage(), this.content);
        }
        boolean z2 = true;
        boolean z3 = !C580980Mjl.LIZ(getCurrentMessage(), this.content);
        if (!CommonExtKt.LJJJLL(getCurrentMessage()) && !z3) {
            z = false;
        } else {
            z = true;
            if (z3) {
                C580980Mjl.LIZLLL(getCurrentMessage());
            }
        }
        Context context = getContext();
        Message currentMessage = getCurrentMessage();
        StoryVideoContent storyVideoContent = this.content;
        try {
            if (storyVideoContent instanceof StoryPictureContent) {
                if ((currentMessage == null || !C0MZZ.LIZLLL(currentMessage, storyVideoContent, false)) && ABIMExperienceOptPart1.LJIIIIZZ()) {
                    objCreateFailure = CoverSizeHelper.LIZJ(context, currentMessage, (StoryPictureContent) storyVideoContent);
                } else {
                    objCreateFailure = CoverSizeHelper.LIZ(context, currentMessage, (StoryPictureContent) storyVideoContent);
                }
            } else if (storyVideoContent instanceof StoryVideoContent) {
                if ((currentMessage == null || !C0MZZ.LIZLLL(currentMessage, storyVideoContent, false)) && ABIMExperienceOptPart1.LJIIIIZZ()) {
                    objCreateFailure = CoverSizeHelper.LIZLLL(context, currentMessage, storyVideoContent);
                } else {
                    objCreateFailure = CoverSizeHelper.LIZIZ(context, currentMessage, storyVideoContent);
                }
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.storyvideo.StoryVideoCoverCellLogic", "asusta1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        final C0MZH c0mzh = (C0MZH) objCreateFailure;
        final Pair<Integer, Integer> coverContentSize = getCoverContentSize(z);
        StoryVideoContent storyVideoContent2 = this.content;
        if (storyVideoContent2 != null) {
            createTimeStampLong = storyVideoContent2.getCreateTimeStampLong();
        } else {
            createTimeStampLong = -1;
        }
        if (LightCameraInteractiveHelper.LJII(getCurrentMessage()) || (C0MZA.LIZ() && createTimeStampLong > 0)) {
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
        } else {
            iLJII = 0;
        }
        if (c0mzh == null || (str = c0mzh.LIZJ) == null) {
            str = "medium";
        }
        if (this.content != null) {
            if (C574620MYv.LIZJ(getSplitData().LIZ, false)) {
                C0MXR<? extends BaseContent> splitData = getSplitData();
                if ((splitData instanceof C574650MYy) && splitData != null) {
                    Message message = getSplitData().LIZ;
                    StoryVideoContent storyVideoContent3 = this.content;
                    int i = C574650MYy.LJII;
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(storyVideoContent3, "storyVideoContent");
                    StoryVideoContent.Companion.updateContentLocal(storyVideoContent3, message);
                }
                final EncryptUrlModel poster = this.content.getPoster();
                if (poster == null || !poster.hasUrlList(str)) {
                    z2 = false;
                }
                if (z) {
                    setState(new ALambdaS1S0411000_13(this, z, coverContentSize, null, iLJII, c0mzh, 0));
                    C1854550yFe.LJZ(getCurrentMessage().getConversationShortId(), UGCMonitor.TYPE_VIDEO, isSelfMessage());
                    return;
                }
                final Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_msg_video_play_icon);
                if (!C0MGX.LJI(getSplitData().LIZ, this.content, false, 4) && !z2) {
                    final boolean z4 = false;
                    setState(new ALambdaS1S0411000_13(this, z, coverContentSize, drawable, iLJII, c0mzh, 2));
                    if (poster == null) {
                        return;
                    }
                    poster.fetchUrlList(str, new InterfaceC558320LoJ() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellLogic.asyncUpdateState.4
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StoryVideoCoverCellLogic storyVideoCoverCellLogic = StoryVideoCoverCellLogic.this;
                            storyVideoCoverCellLogic.setState(new ALambdaS1S0411000_13(storyVideoCoverCellLogic, z4, coverContentSize, drawable, iLJII, c0mzh, 3));
                            StoryVideoCoverCellLogic.this.getSplitData().LIZ.updateContent(StoryVideoCoverCellLogic.this.content);
                            Message message2 = StoryVideoCoverCellLogic.this.getSplitData().LIZ;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJ);
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            final StoryVideoCoverCellLogic storyVideoCoverCellLogic = StoryVideoCoverCellLogic.this;
                            final boolean z5 = z4;
                            final Drawable drawable2 = drawable;
                            final int i2 = iLJII;
                            final C0MZH c0mzh2 = c0mzh;
                            storyVideoCoverCellLogic.setState(new Function1<StoryVideoCoverState, StoryVideoCoverState>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellLogic$asyncUpdateState$4$onFailure$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ StoryVideoCoverState invoke(StoryVideoCoverState storyVideoCoverState) {
                                    StoryVideoCoverState setState = storyVideoCoverState;
                                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                                    Message currentMessage2 = storyVideoCoverCellLogic.getCurrentMessage();
                                    StoryVideoCoverCellLogic storyVideoCoverCellLogic2 = storyVideoCoverCellLogic;
                                    StoryVideoContent storyVideoContent4 = storyVideoCoverCellLogic2.content;
                                    boolean z6 = z5;
                                    C0MXR<? extends BaseContent> splitData2 = storyVideoCoverCellLogic2.getSplitData();
                                    Intrinsics.checkNotNull(splitData2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoData");
                                    List<C1746200vQt> listLJIIJJI = ((C577040MdP) splitData2).LJIIJJI();
                                    C1746200vQt c1746200vQt = null;
                                    if (listLJIIJJI != null) {
                                        Iterator<T> it = listLJIIJJI.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Object next = it.next();
                                            if (Intrinsics.areEqual(((C1746200vQt) next).LJII, LiveAudienceAvatarConfig.DEFAULT)) {
                                                c1746200vQt = next;
                                                break;
                                            }
                                        }
                                        c1746200vQt = c1746200vQt;
                                    }
                                    Boolean bool = Boolean.FALSE;
                                    Boolean bool2 = Boolean.TRUE;
                                    Drawable drawable3 = drawable2;
                                    int i3 = i2;
                                    StoryVideoCoverCellLogic storyVideoCoverCellLogic3 = storyVideoCoverCellLogic;
                                    return new StoryVideoCoverState(currentMessage2, storyVideoContent4, z6, null, c1746200vQt, bool, bool2, drawable3, i3, storyVideoCoverCellLogic3.contentClickListener, storyVideoCoverCellLogic3.attachReportListener, c0mzh2);
                                }
                            });
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed fetching url_list! oid = ");
                            sb.append(poster.getOid());
                            sb.append(", size = ");
                            sb.append(str);
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                    return;
                }
                setState(new ALambdaS1S0411000_13(this, z, coverContentSize, drawable, iLJII, c0mzh, 1));
                return;
            }
            setState(new ALambdaS3S0211000_13(this, z, iLJII, c0mzh, 1));
        }
    }

    private final boolean isGroupChat(Message message) {
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    private final Pair<Integer, Integer> getCoverContentSize(boolean z) {
        if (z) {
            return MediaViewSizeHelper.measureV1(getContext().getResources().getDimension(R.dimen.__res_0x7f070656), getContext().getResources().getDimension(R.dimen.__res_0x7f070655));
        }
        return generateNormalSize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryVideoCoverCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        StoryVideoContent storyVideoContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof StoryVideoContent) {
            storyVideoContent = (StoryVideoContent) t2;
        } else {
            storyVideoContent = null;
        }
        this.content = storyVideoContent;
        this.messageModel = (AbstractC1714740uc9) getInjectionAware().LIZ(AbstractC1714740uc9.class, null);
        this.adapterController = (AdapterController) getInjectionAware().LIZ(AdapterController.class, null);
        this.mToUserId = "";
        this.preloadHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(209));
        this.contentClickListener = new ALambdaS897S0100000_13(this, 359);
        this.attachReportListener = new ALambdaS897S0100000_13(this, 358);
    }

    public final void handleClick(Triple<? extends View, ? extends View, ? extends SessionInfo> triple) {
        List<Message> listEmptyList;
        if (this.content != null) {
            logVideoEvent("chat_video_share_click");
        }
        if (!CommonExtKt.LJJJLL(getCurrentMessage()) && !blockVideoPlay()) {
            if (C1729600v07.LJJIIZI(getCurrentMessage(), this.content)) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "isMediaCompiling goToDetailFeed fail", null);
                return;
            }
            View first = triple.getFirst();
            StoryVideoContent storyVideoContent = this.content;
            Message currentMessage = getCurrentMessage();
            View second = triple.getSecond();
            AdapterController<Message> adapterController = this.adapterController;
            if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            AbstractC1714740uc9 abstractC1714740uc9 = this.messageModel;
            SessionInfo third = triple.getThird();
            getActivity();
            C1732430v4g.LJIIJ(first, storyVideoContent, currentMessage, second, false, listEmptyList, abstractC1714740uc9, third);
        }
    }

    public final void logVideoEvent(String eventName) {
        String str;
        String str2;
        String itemId;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str3 = "";
        if (Intrinsics.areEqual(this.mToUserId, "")) {
            String toUserIdIfSingleChat = getToUserIdIfSingleChat();
            if (toUserIdIfSingleChat != null) {
                str3 = toUserIdIfSingleChat;
            }
            this.mToUserId = str3;
        }
        initLogParamIfNeed();
        Map<String, String> map = this.logParam;
        Map<String, String> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logParam");
            map = null;
        }
        StoryVideoContent storyVideoContent = this.content;
        if (storyVideoContent != null && storyVideoContent.getFromGallery() == 1) {
            str = "upload";
        } else {
            str = "shoot";
        }
        map.put("video_source", str);
        Map<String, String> map3 = this.logParam;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logParam");
            map3 = null;
        }
        map3.put("server_message_id", String.valueOf(getCurrentMessage().getMsgId()));
        StoryVideoContent storyVideoContent2 = this.content;
        if (storyVideoContent2 != null && (itemId = storyVideoContent2.getItemId()) != null) {
            Map<String, String> map4 = this.logParam;
            if (map4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logParam");
                map4 = null;
            }
            map4.put("group_id", itemId);
        }
        Map<String, String> map5 = this.logParam;
        if (map5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logParam");
        } else {
            map2 = map5;
        }
        boolean zIsSelfMessage = isSelfMessage();
        HashMap map6 = new HashMap(map2);
        if (zIsSelfMessage) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        map6.put("user_role", str2);
        C1866710yZG.LJFF(eventName, map6);
    }
}
