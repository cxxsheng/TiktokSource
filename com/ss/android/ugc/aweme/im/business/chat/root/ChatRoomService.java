package com.ss.android.ugc.aweme.im.business.chat.root;

import X.AbstractC1714740uc9;
import X.ActivityC1738430vEM;
import X.C01G3;
import X.C0IRJ;
import X.C0L1A;
import X.C0MG7;
import X.C0MYS;
import X.C1389640m9n;
import X.C1711820uXR;
import X.C1711890uXY;
import X.C1712080uXr;
import X.C1712620uYj;
import X.C1715560udT;
import X.C1715640udb;
import X.C1719980ukb;
import X.C1722330uoO;
import X.C1722380uoT;
import X.C1722390uoU;
import X.C1724620us5;
import X.C1726890uvk;
import X.C1726940uvp;
import X.C1727680ux1;
import X.C1727870uxK;
import X.C1727890uxM;
import X.C1728300uy1;
import X.C1728520uyN;
import X.C1729070uzG;
import X.C1729520uzz;
import X.C1729600v07;
import X.C1730100v0v;
import X.C1731240v2l;
import X.C1731270v2o;
import X.C1732430v4g;
import X.C1732450v4i;
import X.C1732790v5G;
import X.C1733220v5x;
import X.C1733230v5y;
import X.C1735640v9r;
import X.C1735720v9z;
import X.C1736010vAS;
import X.C1736020vAT;
import X.C1736030vAU;
import X.C1736750vBe;
import X.C1736770vBg;
import X.C1736800vBj;
import X.C1736830vBm;
import X.C1736860vBp;
import X.C1736920vBv;
import X.C1737070vCA;
import X.C1737730vDE;
import X.C1738310vEA;
import X.C1738890vF6;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1744020vNN;
import X.C1744370vNw;
import X.C1744450vO4;
import X.C1744710vOU;
import X.C1744750vOY;
import X.C1748110vTy;
import X.C1748140vU1;
import X.C1754050vdY;
import X.C1835810xlQ;
import X.C1848030y58;
import X.C1849320y7D;
import X.C1860760yPf;
import X.C1865790yXm;
import X.C1865850yXs;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C21442518p2;
import X.C21442618p3;
import X.C21445418pV;
import X.C2234501CQz;
import X.C2244851Cmu;
import X.C2299971Etc;
import X.C395760FWx;
import X.C470940ISb;
import X.C503370Jhs;
import X.C539420Kyv;
import X.C548800LXn;
import X.C552350Leg;
import X.C553050Lfo;
import X.C558610Lom;
import X.C558620Lon;
import X.C574440MYd;
import X.C575270MaY;
import X.C575930Mbc;
import X.C576640Mcl;
import X.C577340Mdt;
import X.C579450MhI;
import X.C967750bBK;
import X.ComponentCallbacksC1715610udY;
import X.InterfaceC1237800iCt;
import X.InterfaceC1709990uUU;
import X.InterfaceC1722550uok;
import X.InterfaceC1727880uxL;
import X.InterfaceC1729480uzv;
import X.InterfaceC1736890vBs;
import X.InterfaceC1736910vBu;
import X.InterfaceC1738540vEX;
import X.InterfaceC1745100vP7;
import X.InterfaceC1754480veF;
import X.InterfaceC1754870ves;
import X.InterfaceC1848380y5h;
import X.InterfaceC1865840yXr;
import X.InterfaceC558330LoK;
import X.RunnableC1726900uvl;
import Y.ACallableS14S1000000_34;
import Y.ACallableS19S1100000_34;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS657S0100000_1;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bd.im.model.IIMContact;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.CloseFriendBubbleColorExp;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleWhiteListSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgInsertBubbleInfoSetting;
import com.ss.android.ugc.aweme.im.abtest.ImBDUploadConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImChatTogetherStatusSettings;
import com.ss.android.ugc.aweme.im.abtest.ImGroupActivitySetting;
import com.ss.android.ugc.aweme.im.abtest.PushEnterChatStrategy;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.business.awemereplypage.RefImControllerWrapper;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dialog.EditFastReplyDialogActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.EnterChatBGParams;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataRepository;
import com.ss.android.ugc.aweme.im.business.landingpage.LoadingActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CompileUploadManager;
import com.ss.android.ugc.aweme.im.business.selectmsgpage.SelectChatMsgActivity;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeFragment;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity;
import com.ss.android.ugc.aweme.im.business.typingsettingpage.UserTypingPrivacyDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.enter.ChatRoomEnterAction;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.proto.TipsTemplate;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMActiveStatusLocalStoreOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperFragmentSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatStartUpdateConInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.EnterChatAction;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.MessageViewHolderFactory;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishModel;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AiTextStickerResult;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS153S0400000_34;
import kotlin.jvm.internal.ALambdaS332S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class ChatRoomService implements IChatRoomService {
    public static volatile ChatRoomService LIZIZ;
    public C503370Jhs LIZ;

    public static ChatRoomService LIZJ() {
        if (LIZIZ == null) {
            synchronized (ChatRoomService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ChatRoomService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIJIL() {
        C1722330uoO.LIZIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIZLLLIL() {
        this.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJJJZ() {
        PushEnterChatStrategy.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJJJLL() {
        return C1722330uoO.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLLLL() {
        RetryUploadItemCenter.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C503370Jhs LLD() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final Class<?> LLFII() {
        return C1738310vEA.class;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LJJ() {
        return C21445418pV.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final Map<String, String> LJJJJLI() {
        return ChatBubbleHelper.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final int LJJLIIIJL() {
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        return ImPreloadHelper.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJLLJ() {
        return IMChatThemeEntranceExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILIL() {
        UploadManager.LIZJ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILZIL() {
        RipsChatRoomFragment ripsChatRoomFragment = RipsFragmentCreator.LIZ;
        RipsFragmentCreator.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final int LJIIL() {
        return PlatformAbility.LIZIZ.getXrtcAwemeService().LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJIILIIL() {
        return PlatformAbility.LIZIZ.getXrtcAwemeService().LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C1736860vBp LJJIJ() {
        C1736860vBp c1736860vBpLIZLLL = C1736770vBg.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(c1736860vBpLIZLLL, "getImJsbSendMessageConfig(...)");
        return c1736860vBpLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLJL() {
        AtomicBoolean atomicBoolean = C1748110vTy.LIZ;
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0vBl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C1748110vTy.LIZ.getAndSet(true)) {
                    return;
                }
                Iterator it = C1748110vTy.LIZ(true).iterator();
                while (it.hasNext()) {
                    ChatBubbleHelper.LJIILIIL((String) it.next(), true);
                }
                Iterator it2 = C1748110vTy.LIZ(false).iterator();
                while (it2.hasNext()) {
                    ChatBubbleHelper.LJIILIIL((String) it2.next(), false);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIIJI() {
        StrategyConfigManager.LIZ(StrategyConfigManager.a, false, null, false, 0, 15);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void fetchConfig() {
        StrategyConfigManager.LIZ(StrategyConfigManager.a, false, null, true, 0, 8);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJIJJ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new ChatRoomService$initChatPreloader$1(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final File LJJIJIIJI() {
        CompileUploadManager.LIZIZ.getValue().getClass();
        VideoMsgSender.LJFF.getClass();
        return new File((String) VideoMsgSender.LJIIJ.getValue());
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJJJI() {
        boolean zLJIIL = PlatformAbility.LIZIZ.getAccount().LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt  isAccountAssist ");
        sb.append(zLJIIL);
        IMLog.i(StringBuilderCache.release(sb));
        return !zLJIIL;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLIIIJLLLLLLLZ() {
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        PlatformAbility.LIZIZ.getLego().LJ(new InterfaceC1237800iCt() { // from class: X.0vMC
            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_IDLE;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.IDLE;
            }

            @Override // X.InterfaceC1237800iCt
            public final void run() {
                LIZ(MessageViewHolderFactory.class);
                LIZ(MessageViewHelper.class);
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                PlatformAbility.LIZIZ.getLego().LIZ();
                return 1;
            }

            public static void LIZ(Object ins) {
                Intrinsics.checkNotNullParameter(ins, "ins");
                IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload ins=");
                sb.append(ins);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final JSONObject LJJZ() {
        C21442518p2 c21442518p2LIZJ = ImBDUploadConfigSetting.LIZ().LIZJ();
        if (c21442518p2LIZJ != null) {
            return c21442518p2LIZJ.LJIILJJIL();
        }
        return new JSONObject();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final JSONObject LJLJJI() {
        C21442618p3 c21442618p3LIZ = ImBDUploadConfigSetting.LIZ().LIZ();
        if (c21442618p3LIZ != null) {
            return c21442618p3LIZ.LJIIIIZZ();
        }
        return new JSONObject();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final int LJJJ() {
        C1722390uoU c1722390uoULIZIZ;
        String strLIZ;
        C1722380uoT c1722380uoT = CloseFriendBubbleColorExp.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        boolean zLJIILJJIL = C1865790yXm.LJIILJJIL();
        C1722380uoT c1722380uoTLIZ = CloseFriendBubbleColorExp.LIZ();
        if (!zLJIILJJIL ? (c1722390uoULIZIZ = c1722380uoTLIZ.LIZIZ()) != null : (c1722390uoULIZIZ = c1722380uoTLIZ.LIZ()) != null) {
            strLIZ = c1722390uoULIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJZZI() {
        for (Map.Entry<String, C1715640udb> entry : ComponentCallbacksC1715610udY.e.entrySet()) {
            entry.getValue().LIZIZ.LIZIZ();
            C1715560udT c1715560udT = entry.getValue().LIZ;
            c1715560udT.LIZ();
            ((LinkedHashMap) c1715560udT.LIZJ).clear();
        }
        ComponentCallbacksC1715610udY.e.clear();
        ComponentCallbacksC1715610udY.f.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLLL() {
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        IMLog2.LJIIJ(IMModuleTag.STRATEGY, "clear", null);
        StrategyConfigManager.c = false;
        Disposable disposable = StrategyConfigManager.b;
        if (disposable != null) {
            disposable.dispose();
        }
        StrategyConfigManager.d = null;
        RetryUploadItemCenter.LJIIJ();
        boolean z = AutoEmojiCacheManager.LIZIZ;
        C1735640v9r.LIZ().evictAll();
        C1735720v9z.LIZLLL.evictAll();
        ((LinkedHashMap) C1735720v9z.LIZ).clear();
        ((LinkedHashMap) C1735720v9z.LIZJ).clear();
        ((LinkedHashMap) C1735720v9z.LIZIZ).clear();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final AwemePreloadHandler LLIIL() {
        AwemePreloadHandler awemePreloadHandler = new AwemePreloadHandler();
        awemePreloadHandler.LIZJ(new C1729070uzG());
        awemePreloadHandler.LIZJ(new C1729520uzz());
        if (C0IRJ.LIZIZ) {
            ((ArrayList) awemePreloadHandler.LIZJ).add(new InterfaceC1729480uzv() { // from class: X.0v1k
                public final RenamedLruCache<Long, Long> LIZ;

                {
                    C0IRD c0ird = C0IRJ.LIZ;
                    this.LIZ = new RenamedLruCache<>(C0IRJ.LIZJ);
                }

                @Override // X.InterfaceC1729480uzv
                public final boolean LIZ(C1729490uzw msg) {
                    long jLongValue;
                    Long longOrNull;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (!C0IRJ.LIZIZ) {
                        return false;
                    }
                    Message message = msg.LIZ;
                    Long l = this.LIZ.get(Long.valueOf(message.getMsgId()));
                    long jLongValue2 = 0;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C1732790v5G.LIZ.getClass();
                    String strLJFF = C1732790v5G.LJFF(message);
                    if (strLJFF != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF)) != null) {
                        jLongValue2 = longOrNull.longValue();
                    }
                    long jMax = Math.max(jLongValue2, jLongValue);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jMax < C0IRJ.LIZLLL) {
                        return false;
                    }
                    this.LIZ.put(Long.valueOf(message.getMsgId()), Long.valueOf(jCurrentTimeMillis));
                    return true;
                }
            });
        }
        return awemePreloadHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILZLL() {
        Collection<Map> collectionValues;
        int i = UserChatStateManager.a;
        Map map = (Map) ImChatTogetherStatusSettings.LIZ.getValue();
        if (map != null && (collectionValues = map.values()) != null) {
            for (Map map2 : collectionValues) {
                ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                String str = (String) map2.get("bubble_url");
                imFrescoUtils.getClass();
                ImFrescoUtils.LJFF(str, "UserChatStateManager0");
                ImFrescoUtils.LJFF((String) map2.get("text_icon_url"), "UserChatStateManager1");
            }
        }
        UserChatStateManager.a = C1754050vdY.LJ().LIZ.getInt("key_active_setting_option", 0);
        UserChatStateManager.b = C1754050vdY.LJ().LJJIFFI();
        UserChatStateManager.c = C1754050vdY.LJ().LJJII();
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJ(new InterfaceC1848380y5h() { // from class: X.0vBk
            @Override // X.InterfaceC1848380y5h
            public final void LIZ() {
            }

            @Override // X.InterfaceC1848380y5h
            public final void LIZIZ(int i2, List<String> list, List<String> list2) {
                UserChatStateManager.a = i2;
                UserChatStateManager.b = list;
                UserChatStateManager.c = list2;
                if (!IMActiveStatusLocalStoreOpt.LIZ()) {
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    c1754050vdYLJ.LIZ.storeInt("key_active_setting_option", UserChatStateManager.a);
                    List<String> list3 = UserChatStateManager.b;
                    if (list3 != null) {
                        C1754050vdY.LJ().LJLILLLLZI(list3);
                    }
                    if (UserChatStateManager.c != null) {
                        C1754050vdY.LJ().LJLJI(UserChatStateManager.c);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJIIIIZZ(Activity activity) {
        return activity instanceof EditFastReplyDialogActivity;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLJJLL(C1860760yPf c1860760yPf) {
        ConversationCellSmartPredictHelper.LIZJ(c1860760yPf);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LL(Activity activity) {
        C1727870uxK.LIZIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final int LJIILL(C1733220v5x c1733220v5x) {
        return C1736770vBg.LJIIIIZZ(c1733220v5x);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final BaseContent LJIJ(Message message) {
        return C574440MYd.LJ(message);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJJLL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof RipsChatRoomFragment;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJJZZIII(Context context) {
        return ZoomUtils.LJIIIIZZ(context) instanceof ChatRoomActivity;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJLJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof HalfChatDialogFragment;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final AIPublishModel LLIIIJ(String str) {
        return C0MG7.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C0MYS LLIIZ(boolean z) {
        return MessageCellStyleHelper.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LLILLIZIL(Integer num) {
        return CommonExtKt.LIZLLL(num);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LLJILJILJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof ReplyKeyboardDialogFragment;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C1711890uXY LJFF(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1711890uXY c1711890uXY = new C1711890uXY(cid);
        c1711890uXY.LIZLLL = false;
        return c1711890uXY;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C1711820uXR LJII(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return new C1711820uXR(cid);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJIIIZ(ImEditOutData imEditOutData) {
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        C1728520uyN.LIZ.getClass();
        C1728520uyN.LIZJ(imEditOutData);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJIIJ(Message message) {
        if (message == null || !C1729600v07.LJJIJIIJIL(message)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIIJZLJL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RipsFragmentCreator.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final AudioContent LJJIIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C577340Mdt.LIZJ(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJJJJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1732790v5G.LJIIIIZZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final int LJJJZ(Object obj) {
        C1732790v5G.LIZ.getClass();
        return C1732790v5G.LIZ(obj);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C1712080uXr LJJLIIIIJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new C1712080uXr(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJLL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1732790v5G.LJIIIIZZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LJLLLLLL(BaseContent baseContent) {
        C1744370vNw.LJII().getClass();
        return C1744370vNw.LJI(baseContent);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LJZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Pattern pattern = C1736030vAU.LIZ;
        return C1736010vAS.LIZ(content);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final Fragment LJZI(FragmentManager fragmentManager) {
        InterfaceC1754870ves interfaceC1754870vesLLILZ;
        if (fragmentManager == null || (interfaceC1754870vesLLILZ = LLILZ(fragmentManager)) == null) {
            return null;
        }
        return interfaceC1754870vesLLILZ.MH();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LLFF(Conversation conversation) {
        C548800LXn c548800LXnLIZ;
        if (conversation == null || (c548800LXnLIZ = C552350Leg.LIZ(conversation)) == null) {
            return null;
        }
        return c548800LXnLIZ.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RipsFragmentCreator.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean enableTop(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1729600v07.LIZIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final BehaviorSubject LJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Lazy lazy = XEmojiBiz.LIZ;
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        Task.call(new ACallableS19S1100000_34(behaviorSubjectCreate, path, 12), ImThreadManager.LIZ());
        return behaviorSubjectCreate;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LJIIJJI(Message message) {
        BaseContent baseContent;
        String searchContent;
        C0L1A c0l1a = SettingsFileMessageConfig.LIZ;
        if (!SettingsFileMessageConfig.LIZIZ(message.getConversationType()) || (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, FileContent.class, true)) == null || (searchContent = baseContent.getSearchContent()) == null) {
            return "";
        }
        return searchContent;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIIJ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        IMLog2.LJIIJ(ImPreloadHelper.LIZ, "remove msg model because conv is deleted", null);
        ImPreloadHelper.LIZLLL.remove(cid);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJJJ(FragmentActivity fragmentActivity) {
        ActivityResultCaller activityResultCallerLJJJJJ = LJJJJJ(fragmentActivity);
        if (activityResultCallerLJJJJJ != null && (activityResultCallerLJJJJJ instanceof InterfaceC1727880uxL)) {
            ((InterfaceC1727880uxL) activityResultCallerLJJJJJ).jO(false, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final ExchangeMediaContent LJJJLIIL(Intent intent) {
        ChangeMediaParam changeMediaParamLIZJ = C1738890vF6.LIZJ(intent);
        if (changeMediaParamLIZJ instanceof VideoParam) {
            return StoryVideoContent.Companion.obtain((VideoParam) changeMediaParamLIZJ);
        }
        if (changeMediaParamLIZJ instanceof PhotoParam) {
            return StoryPictureContent.obtain((PhotoParam) changeMediaParamLIZJ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final InterfaceC1754870ves LJL(Context context) {
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return LLILZ(supportFragmentManager);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLILLLLZI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImPerfMonitor.LJIJ(conversationId).LIZIZ.LIZLLL = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LLIFFJFJJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof RipsChatRoomFragment) {
            return ((RipsChatRoomFragment) fragment).N4();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILLL(ChatEarlyPreloadParam preloadParam) {
        String sessionId;
        Intrinsics.checkNotNullParameter(preloadParam, "preloadParam");
        if (AbIMPreloadWithRedDot.LIZ() && (sessionId = preloadParam.getSessionId()) != null) {
            ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
            ImTask.callInBackground("IMPreloadManager_beforeEnterChat", new ACallableS14S1000000_34(sessionId, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLJIJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) ChatRoomActivity.class);
        intent.putExtra("back_to_chat_room", true);
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLJILJIL(List<? extends Conversation> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
        ImTask.callInBackground("IMPreloadManager_preloadList", new ACallableS421S0100000_34(conversations, (List<AudioEmoji>) 60));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final Observable<String> LJI(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        Task.call(new ACallableS19S1100000_34(behaviorSubjectCreate, path, 10), ImThreadManager.LIZ());
        Observable observableRetryWhen = behaviorSubjectCreate.retryWhen(new C2244851Cmu(AIEmojiSetting.LIZ().LJIILIIL(), AIEmojiSetting.LIZ().LJIILJJIL()));
        Intrinsics.checkNotNullExpressionValue(observableRetryWhen, "retryWhen(...)");
        return observableRetryWhen;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final InterfaceC1722550uok LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = null;
        if (context instanceof FragmentActivity) {
            RipsScene ripsScene = RipsScene.ChatRoom;
            Object obj2 = (InputApi) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
            if (obj2 != null && (obj2 instanceof InterfaceC1722550uok)) {
                obj = obj2;
            } else {
                Object obj3 = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, ripsScene);
                if (obj3 instanceof InterfaceC1722550uok) {
                    obj = obj3;
                }
                obj = (InterfaceC1722550uok) obj;
            }
        }
        return (InterfaceC1722550uok) obj;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIII(String str) {
        if (str != null) {
            if (!C1726890uvk.LIZIZ()) {
                IMLog.i("onCallInviteClick !isActivityOpen()");
                return;
            }
            if (!C1726940uvp.LIZLLL(str)) {
                IMLog.i("onCallInviteClick !isActivityGroup");
            } else {
                if (!ImGroupActivitySetting.LIZ().LIZ()) {
                    IMLog.i("onCallInviteClick !enableVoipMsg");
                    return;
                }
                C1726940uvp.LJFF(str);
                IMLog.i("onCallInviteClick");
                C470940ISb.LIZIZ(new RunnableC1726900uvl(str));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final Fragment LJJJJJ(Activity activity) {
        if (activity == null) {
            return null;
        }
        if (C01G3.LIZ(11)) {
            return LJJJIL(activity, true, true);
        }
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
        if (fragmentFindFragmentByTag == null) {
            return LJZI(fragmentActivity.getSupportFragmentManager());
        }
        return fragmentFindFragmentByTag;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJLIIIL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ArrayList<String> arrayList = IMMsgBubbleWhiteListSetting.LIZ;
        if (!IMMsgBubbleWhiteListSetting.LIZ(msg.getMsgType()) || !((Boolean) IMSendMsgInsertBubbleInfoSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LLFZ(Context context) {
        MutableLiveData<IMUser> mutableLiveData;
        IMUser value;
        Intrinsics.checkNotNullParameter(context, "context");
        SingleUserInfoServiceLogic singleUserInfoServiceLogic = (SingleUserInfoServiceLogic) RipsDslKt.getRipsService(context, SingleUserInfoServiceLogic.class, RipsScene.ChatRoom);
        if (singleUserInfoServiceLogic != null && (mutableLiveData = singleUserInfoServiceLogic.i) != null && (value = mutableLiveData.getValue()) != null && value.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJZL(Activity activity) {
        if (activity == null || (activity instanceof SelectChatMsgActivity)) {
            return false;
        }
        if (activity instanceof ChatRoomActivity) {
            ((ChatRoomActivity) activity).finish();
            return true;
        }
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = LJZI(fragmentActivity.getSupportFragmentManager());
            }
            Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
            if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof RipsChatRoomFragment)) {
                ((RipsChatRoomFragment) fragmentFindFragmentByTag).w(false);
                return true;
            }
            if (fragmentFindFragmentByTag2 != null && (fragmentFindFragmentByTag2 instanceof HalfChatDialogFragment)) {
                ((HalfChatDialogFragment) fragmentFindFragmentByTag2).finish();
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LLF(String text) {
        SpannableStringBuilder markdown;
        String string;
        Intrinsics.checkNotNullParameter(text, "text");
        MarkdownContent markdownContentLIZ = C2299971Etc.LIZ(null, text, true, new CustomMarkDownInfo(0, null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null), null);
        if (markdownContentLIZ != null && (markdown = markdownContentLIZ.getMarkdown()) != null && (string = markdown.toString()) != null) {
            return string;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJII(ResourceConfig resourceConfig) {
        List<SpecialKeywordConf> listLJLI;
        Pattern pattern = C1736030vAU.LIZ;
        if (resourceConfig != null && (listLJLI = resourceConfig.LJLI()) != null && !C1736030vAU.LIZJ) {
            C1736030vAU.LIZJ = true;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLJLI.iterator();
            while (it.hasNext()) {
                List<String> listLIZIZ = ((SpecialKeywordConf) it.next()).LIZIZ();
                if (listLIZIZ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLIZIZ);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Pattern pattern2 = C1736030vAU.LIZ;
                arrayList2.add(C1736010vAS.LIZ(str));
            }
            C1736020vAT.LIZ = CollectionsKt___CollectionsKt.toSet(arrayList2);
            ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
            if (!DateUtils.LJFF(C1754050vdY.LJ().LIZ.getLong("key_im_last_special_info_file_clean_time", 0L))) {
                ImTask.callInBackground("MagicTextResourceDownloadManager_tryDeleteLegacySpecialInfoFile", new ACallableS421S0100000_34(listLJLI, (List<AudioEmoji>) 39));
            }
            MagicTextResourceDownloadManager.LIZ(listLJLI, ABImDiskOptimize.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final InterfaceC1754870ves LLILZ(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (fragmentManager.getFragments().isEmpty()) {
            return null;
        }
        try {
            Fragment fragment = fragmentManager.getFragments().get(0);
            if (!fragment.isAdded()) {
                return null;
            }
            List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (fragments.isEmpty()) {
                return null;
            }
            Fragment fragment2 = fragments.get(0);
            InterfaceC1865840yXr awemeMain = PlatformAbility.LIZIZ.getAwemeMain();
            Intrinsics.checkNotNull(fragment2);
            C1865850yXs c1865850yXsA1 = awemeMain.a1(fragment2);
            if (c1865850yXsA1 == null) {
                return null;
            }
            Fragment fragmentLIZ = c1865850yXsA1.LIZ();
            if ((fragmentLIZ != 0 && !fragmentLIZ.isVisible()) || !(fragmentLIZ instanceof InterfaceC1754870ves)) {
                return null;
            }
            return (InterfaceC1754870ves) fragmentLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.cha73", "finpadcon4", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.PAD_MODE, "findPadContainer exception is " + e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01b4 A[PHI: r17
      0x01b4: PHI (r17v4 java.lang.String) = (r17v0 java.lang.String), (r17v5 java.lang.String) binds: [B:138:0x01ec, B:120:0x01b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b8 A[PHI: r17 r18
      0x01b8: PHI (r17v1 java.lang.String) = (r17v4 java.lang.String), (r17v5 java.lang.String) binds: [B:122:0x01b6, B:120:0x01b2] A[DONT_GENERATE, DONT_INLINE]
      0x01b8: PHI (r18v0 java.lang.String) = (r18v3 java.lang.String), (r18v4 java.lang.String) binds: [B:122:0x01b6, B:120:0x01b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01be A[PHI: r17 r18
      0x01be: PHI (r17v3 java.lang.String) = (r17v1 java.lang.String), (r17v4 java.lang.String) binds: [B:124:0x01bc, B:122:0x01b6] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r18v2 java.lang.String) = (r18v0 java.lang.String), (r18v3 java.lang.String) binds: [B:124:0x01bc, B:122:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01f4 A[PHI: r0 r3 r4 r14
      0x01f4: PHI (r0v9 java.lang.String) = (r0v6 java.lang.String), (r0v16 java.lang.String) binds: [B:114:0x01a2, B:19:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r3v5 java.lang.String) = (r3v2 java.lang.String), (r3v9 java.lang.String) binds: [B:114:0x01a2, B:19:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v12 java.lang.String) binds: [B:114:0x01a2, B:19:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v6 java.lang.String) binds: [B:114:0x01a2, B:19:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[PHI: r17
      0x006a: PHI (r17v9 java.lang.String) = (r17v0 java.lang.String), (r17v10 java.lang.String) binds: [B:94:0x0159, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014d A[PHI: r17 r18
      0x014d: PHI (r17v7 java.lang.String) = (r17v9 java.lang.String), (r17v10 java.lang.String) binds: [B:27:0x006c, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x014d: PHI (r18v5 java.lang.String) = (r18v7 java.lang.String), (r18v8 java.lang.String) binds: [B:27:0x006c, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sharer.ui.SharePackage LJJLIIIJILLIZJL(android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomService.LJJLIIIJILLIZJL(android.content.Intent):com.ss.android.ugc.aweme.sharer.ui.SharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJJJZI(AutoEmojiIntervene autoEmojiIntervene, AutoEmojiIntervene autoEmojiIntervene2) {
        AutoEmojiCacheUtils.LIZ(autoEmojiIntervene, autoEmojiIntervene2);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLJLJ(int i, String str) {
        C1719980ukb.LIZIZ(i, str);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final BaseContent LJLIL(Message message, boolean z) {
        return C576640Mcl.LIZIZ(message, z, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final AbstractC1714740uc9 LJLZ(int i, String str) {
        return ImPreloadHelper.LJ(i, 0L, str);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIILII(Message message, ExchangeAnswerContent exchangeAnswerContent) {
        C1732430v4g.LJI(message, exchangeAnswerContent, "inner_push", "chat");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C1731270v2o LIZIZ(String convId, String chainsId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(chainsId, "chainsId");
        return GroupChainsDataRepository.LIZ(convId, chainsId);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final IBusinessData LJLIIL(IMUser iMUser, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return StrategyConfigManager.LJIIJ(StrategyConfigManager.a, scene, iMUser, 12);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final SystemContent LLIIIZ(Message chatMessage, boolean z) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        return C577340Mdt.LJ(chatMessage, z);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILL(Context context, IMUser iMUser) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility.LIZIZ.getFeedLiveShare().LJIIJ(context, iMUser);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final UrlModel LLJI(UrlModel urlModel, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C575930Mbc.LJI(msg);
        return urlModel;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJIIZILJ(int i, List<String> list) {
        UserChatStateManager.a = i;
        List<String> list2 = null;
        if (i != 2) {
            if (i == 3) {
                if (list != null) {
                    list2 = CollectionsKt___CollectionsKt.toList(list);
                }
                UserChatStateManager.c = list2;
                return;
            }
            return;
        }
        if (list != null) {
            list2 = CollectionsKt___CollectionsKt.toList(list);
        }
        UserChatStateManager.b = list2;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final <T extends ViewModel> T LJIJI(FragmentActivity fragmentActivity, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ViewModelProvider viewModelProviderLIZIZ = C1727890uxM.LIZIZ(fragmentActivity);
        if (viewModelProviderLIZIZ != null) {
            return (T) viewModelProviderLIZIZ.get(clazz);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final View LJJJJIZL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NitaPreloader.LIZIZ.getClass();
        return C2234501CQz.LIZIZ(context, i, new FrameLayout(context), false, -1);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final IBusinessData LJJJJLL(String scene, C1730100v0v strategyOriginData) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(strategyOriginData, "strategyOriginData");
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        return StrategyConfigManager.LJIIIZ(scene, strategyOriginData);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final <T extends ViewModel> T LJJJLZIJ(FragmentActivity fragmentActivity, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) C1727890uxM.LIZ(fragmentActivity).get(clazz);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLI(Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility.LIZIZ.getCamera().LJ(context, sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLJ(String str, C579450MhI c579450MhI) {
        C1744370vNw c1744370vNwLJII = C1744370vNw.LJII();
        c1744370vNwLJII.getClass();
        C1744710vOU c1744710vOU = new C1744710vOU();
        c1744710vOU.h = str;
        c1744710vOU.LJIL(c579450MhI);
        c1744710vOU.e = System.currentTimeMillis();
        c1744370vNwLJII.LIZ(c1744710vOU);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILII(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) LoadingActivity.class);
            intent.putExtra("url", url);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Kyv, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LIZLLL(Context context, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = new C503370Jhs();
        ?? r5 = new JsEventSubscriber() { // from class: X.0Kyv
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "ucenter_verify_result")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        string = params.getString("status");
                    } else {
                        string = null;
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("verify status is ");
                    sb.append(string);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (Intrinsics.areEqual(string, "close")) {
                        callback.invoke(Boolean.FALSE);
                        EventCenter.unregisterJsEventSubscriber("ucenter_verify_result", this);
                    }
                }
            }
        };
        EventCenter.registerJsEventSubscriber("ucenter_verify_result", r5);
        C503370Jhs c503370Jhs = this.LIZ;
        if (c503370Jhs != null) {
            c503370Jhs.LIZ(AFLambdaS332S0000000_34.get$arr$(399), new ALambdaS485S0200000_12((Function1) callback, (Function1<? super Boolean, Unit>) r5, (C539420Kyv) BuildConfig.VERSION_CODE), new ALambdaS332S0300000_12(context, (Context) callback, (Function1<? super Boolean, Unit>) r5, (C539420Kyv) 5));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void requestImageAiText(String str, final InterfaceC1736890vBs callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && FileUtils.exists(str)) {
            UploadManager.LIZJ().LJI(str, 0, 1, new InterfaceC558330LoK() { // from class: X.0vBh
                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon) {
                    String str2;
                    InterfaceC1736890vBs interfaceC1736890vBs = callback;
                    AiTextStickerResult aiTextStickerResult = new AiTextStickerResult();
                    aiTextStickerResult.setRetCode(-1003);
                    if (c558620Lon == null || (str2 = c558620Lon.LIZJ) == null) {
                        str2 = "上传失败";
                    }
                    aiTextStickerResult.LIZJ = str2;
                    interfaceC1736890vBs.LIZ(aiTextStickerResult);
                }

                @Override // X.InterfaceC558330LoK
                public final void LJIILL(UrlModel urlModel, String str2, boolean z) {
                    String uri;
                    String uri2;
                    String uri3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onComplete realUpload ");
                    sb.append(z);
                    sb.append(",uri ");
                    if (urlModel != null) {
                        uri = urlModel.getUri();
                    } else {
                        uri = null;
                    }
                    sb.append(uri);
                    StringBuilderCache.release(sb);
                    if (urlModel != null && (uri2 = urlModel.getUri()) != null && uri2.length() != 0) {
                        if (urlModel == null || (uri3 = urlModel.getUri()) == null) {
                            uri3 = "";
                        }
                        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(callback, 692);
                        if (uri3.length() == 0) {
                            aLambdaS918S0100000_34.invoke(null);
                            return;
                        } else {
                            ChatRoomApiUtil.LIZ.aiTextStickerRequest(uri3).continueWith(new AContinuationS657S0100000_1(aLambdaS918S0100000_34, 2), Task.UI_THREAD_EXECUTOR);
                            return;
                        }
                    }
                    InterfaceC1736890vBs interfaceC1736890vBs = callback;
                    AiTextStickerResult aiTextStickerResult = new AiTextStickerResult();
                    aiTextStickerResult.setRetCode(-1003);
                    aiTextStickerResult.LIZJ = "图片上传失败";
                    interfaceC1736890vBs.LIZ(aiTextStickerResult);
                }
            }, "", false, false);
        } else {
            AiTextStickerResult aiTextStickerResult = new AiTextStickerResult();
            aiTextStickerResult.setRetCode(-1001);
            aiTextStickerResult.LIZJ = "文件不存在";
            callback.LIZ(aiTextStickerResult);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLJLI(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        RipsChatRoomFragment ripsChatRoomFragment = RipsFragmentCreator.LIZ;
        if (((Boolean) ImEnterChatRipsOptExp.LIZJ.getValue()).booleanValue()) {
            if (z) {
                ((Handler) RipsFragmentCreator.LIZJ.getValue()).postDelayed((Runnable) RipsFragmentCreator.LIZIZ.getValue(), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            } else {
                QmiHandler.removeCallbacks2((Handler) RipsFragmentCreator.LIZJ.getValue(), (Runnable) RipsFragmentCreator.LIZIZ.getValue());
                RipsFragmentCreator.LIZIZ(context);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LLIILZL(Activity activity, boolean z) {
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = LJZI(fragmentActivity.getSupportFragmentManager());
            }
            if (z) {
                Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
                if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof RipsChatRoomFragment) && fragmentFindFragmentByTag.isVisible()) {
                    return true;
                }
                if (fragmentFindFragmentByTag2 != null && (fragmentFindFragmentByTag2 instanceof HalfChatDialogFragment) && fragmentFindFragmentByTag2.isVisible()) {
                    return true;
                }
                return false;
            }
            if (fragmentFindFragmentByTag != null) {
                return fragmentFindFragmentByTag.isVisible();
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LLIL(UpdateConversationInfo updateConversationInfo, String str) throws JSONException {
        if (!((Boolean) ImEnterChatStartUpdateConInfoSetting.LIZIZ.getValue()).booleanValue() || str == null || updateConversationInfo == null || !ImPerfMonitor.LJIIIZ(str)) {
            return false;
        }
        ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(str);
        int i = updateConversationInfo.LJ;
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LJIJJLI == null) {
            c1737730vDE.LJIJJLI = new JSONObject();
        }
        JSONObject jSONObject = imPerfDataLJIJ.LIZIZ.LJIJJLI;
        if (jSONObject != null && jSONObject.optJSONObject(String.valueOf(i)) != null) {
            return false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIIIZ == 0) {
            jSONObject2.put("before_refresh_data", 1);
        } else {
            jSONObject2.put("before_refresh_data", 0);
        }
        if (imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIIJ == 0) {
            jSONObject2.put("before_get_msg_list", 1);
        } else {
            jSONObject2.put("before_get_msg_list", 0);
        }
        if (imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIIJJI == 0) {
            jSONObject2.put("before_update_data", 1);
        } else {
            jSONObject2.put("before_update_data", 0);
        }
        if (imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIILIIL == 0) {
            jSONObject2.put("before_notify_data_change", 1);
        } else {
            jSONObject2.put("before_notify_data_change", 0);
        }
        JSONObject jSONObject3 = imPerfDataLJIJ.LIZIZ.LJIJJLI;
        if (jSONObject3 != null) {
            jSONObject3.put(String.valueOf(i), jSONObject2);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void isContentClassMatch(Message message, Object obj) {
        Long lValueOf;
        String str;
        if (message != null && message.isRecalled()) {
            Map<String, String> ext = message.getExt();
            if (ext != null && (str = ext.get("s:recall_uid")) != null) {
                message.setPreloadMemberUidList(CollectionsKt__CollectionsKt.arrayListOf(str));
                return;
            }
            return;
        }
        if (obj instanceof GroupNoticeContent) {
            ArrayList arrayList = new ArrayList();
            GroupNoticeContent groupNoticeContent = (GroupNoticeContent) obj;
            List<IMUser> activeUsers = groupNoticeContent.getActiveUsers();
            if (activeUsers != null && !activeUsers.isEmpty()) {
                Iterator<IMUser> it = activeUsers.iterator();
                while (it.hasNext()) {
                    String uid = it.next().getUid();
                    if (uid != null) {
                        arrayList.add(uid);
                    }
                }
            }
            List<IMUser> passiveUsers = groupNoticeContent.getPassiveUsers();
            if (passiveUsers != null && !passiveUsers.isEmpty()) {
                Iterator<IMUser> it2 = passiveUsers.iterator();
                while (it2.hasNext()) {
                    String uid2 = it2.next().getUid();
                    if (uid2 != null) {
                        arrayList.add(uid2);
                    }
                }
            }
            if (!(!arrayList.isEmpty()) || message == null) {
                return;
            }
            message.setPreloadMemberUidList(arrayList);
            return;
        }
        if (message == null || (lValueOf = Long.valueOf(message.getSender())) == null) {
            return;
        }
        message.setPreloadMemberUidList(CollectionsKt__CollectionsKt.arrayListOf(lValueOf.toString()));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIIIL(BaseContent baseContent, final C1744020vNN c1744020vNN) {
        final boolean z;
        String compressPath;
        final C1744370vNw c1744370vNwLJII = C1744370vNw.LJII();
        c1744370vNwLJII.getClass();
        String strLJI = C1744370vNw.LJI(baseContent);
        if (C1900090zR6.LIZIZ(strLJI)) {
            if ((baseContent instanceof SharePoiContent) || (baseContent instanceof OnlyPictureContent) || ((baseContent instanceof ShareWebContent) && IMInternalProxy.get().getExperimentService() != null && IMInternalProxy.get().getExperimentService().LJJIJLIJ())) {
                C1744710vOU c1744710vOU = new C1744710vOU();
                c1744710vOU.h = strLJI;
                c1744710vOU.LJIL(c1744020vNN);
                c1744710vOU.e = System.currentTimeMillis();
                c1744370vNwLJII.LIZ(c1744710vOU);
                return;
            }
            if (!(baseContent instanceof StoryPictureContent)) {
                return;
            }
            final StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
            List<String> checkPics = storyPictureContent.getCheckPics();
            if (storyPictureContent.getType() != 2703 && storyPictureContent.getType() != 2702) {
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(storyPictureContent.getCompressPath(null))) {
                compressPath = storyPictureContent.getPicturePath(null);
            } else {
                compressPath = storyPictureContent.getCompressPath(null);
            }
            if (!C1900090zR6.LIZIZ(compressPath)) {
                if (compressPath == storyPictureContent.getPicturePath(null)) {
                    C558610Lom c558610Lom = new C558610Lom(1);
                    c558610Lom.LIZ(-7L);
                    C558620Lon c558620Lon = c558610Lom.LIZ;
                    c558620Lon.LIZLLL = "reUploadImage";
                    c1744020vNN.LIZJ(c558620Lon);
                    return;
                }
                C558610Lom c558610Lom2 = new C558610Lom(1);
                c558610Lom2.LIZ(-9L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "reUploadImage";
                c1744020vNN.LIZJ(c558620Lon2);
                return;
            }
            if (z) {
                if (checkPics != null && checkPics.size() > 0 && C1900090zR6.LIZIZ(compressPath) && C1900090zR6.LIZIZ(storyPictureContent.getCheckPics().get(0))) {
                    c1744370vNwLJII.LJIIIIZZ(storyPictureContent, c1744020vNN);
                    return;
                }
            } else if (C1900090zR6.LIZIZ(compressPath)) {
                c1744370vNwLJII.LJIIIIZZ(storyPictureContent, c1744020vNN);
                return;
            }
            C1744750vOY.LJFF().LIZLLL(strLJI, storyPictureContent.isSendRaw(), z, new InterfaceC1745100vP7() { // from class: X.0vO9
                @Override // X.InterfaceC1745100vP7
                public final void onError(String str) {
                    InterfaceC558330LoK interfaceC558330LoK = c1744020vNN;
                    if (interfaceC558330LoK != null) {
                        C558610Lom c558610Lom3 = new C558610Lom(2);
                        c558610Lom3.LIZ(-23L);
                        C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                        c558620Lon3.LIZJ = str;
                        interfaceC558330LoK.LIZJ(c558620Lon3);
                    }
                }

                @Override // X.InterfaceC1745100vP7
                public final void LIZ(C1744920vOp c1744920vOp) {
                    if (c1744920vOp != null && Boolean.TRUE.equals(c1744920vOp.LJFF)) {
                        c1744370vNwLJII.LJIIJ(c1744920vOp.LIZJ);
                        c1744370vNwLJII.LJIIJ(c1744920vOp.LIZLLL);
                        storyPictureContent.setCompressPath(c1744920vOp.LIZJ);
                        ArrayList arrayList = new ArrayList();
                        String str = c1744920vOp.LIZLLL;
                        if (str != null && !TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                        storyPictureContent.setCheckPics(arrayList);
                        c1744370vNwLJII.LJIIIIZZ(storyPictureContent, c1744020vNN);
                        return;
                    }
                    if (!z) {
                        storyPictureContent.setCompressPath("");
                        c1744370vNwLJII.LJIIIIZZ(storyPictureContent, c1744020vNN);
                        return;
                    }
                    InterfaceC558330LoK interfaceC558330LoK = c1744020vNN;
                    C558610Lom c558610Lom3 = new C558610Lom(2);
                    c558610Lom3.LIZ(-23L);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZJ = "encodePicture fail";
                    interfaceC558330LoK.LIZJ(c558620Lon3);
                }
            });
            return;
        }
        if (!TextUtils.isEmpty(strLJI)) {
            C558610Lom c558610Lom3 = new C558610Lom(1);
            c558610Lom3.LIZ(-6L);
            C558620Lon c558620Lon3 = c558610Lom3.LIZ;
            c558620Lon3.LIZLLL = "reUploadImage";
            c1744020vNN.LIZJ(c558620Lon3);
            return;
        }
        C558610Lom c558610Lom4 = new C558610Lom(1);
        c558610Lom4.LIZ(-7L);
        C558620Lon c558620Lon4 = c558610Lom4.LIZ;
        c558620Lon4.LIZLLL = "reUploadImage";
        c1744020vNN.LIZJ(c558620Lon4);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final String LJIILLIIL(int i, BaseContent baseContent, Map<String, String> map) {
        return C1736770vBg.LJFF(i, baseContent, map, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLIIIJJI(Context context, EnterChatParamsV2 enterChatParams, Function1<? super C1835810xlQ, Unit> function1) {
        Intrinsics.checkNotNullParameter(enterChatParams, "enterChatParams");
        ChatRoomEnterAction.Companion.getClass();
        C1727680ux1.LIZJ(context, enterChatParams, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJIL(Context context, String conversationId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        EnterChatBGParams enterChatBGParams = new EnterChatBGParams(conversationId, map);
        Intent intent = new Intent(context, (Class<?>) ChatBGSettingActivity.class);
        intent.putExtra("enterParams", enterChatBGParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIJLIJ(String sessionId, FileContent fileContent, C1724620us5 sendMobParams) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        Intrinsics.checkNotNullParameter(sendMobParams, "sendMobParams");
        FileMessageSender.LIZ.getClass();
        FileMessageSender.LJFF(sessionId, fileContent, sendMobParams);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJJJL(int i, List<String> list, List<String> list2) {
        List<String> list3;
        UserChatStateManager.a = i;
        List<String> list4 = null;
        if (list != null) {
            list3 = CollectionsKt___CollectionsKt.toList(list);
        } else {
            list3 = null;
        }
        UserChatStateManager.b = list3;
        if (list2 != null) {
            list4 = CollectionsKt___CollectionsKt.toList(list2);
        }
        UserChatStateManager.c = list4;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final C575270MaY LJJLIIIJJIZ(Context context, Message currentMsg, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        return C1731240v2l.LIZ(context, currentMsg, baseContent, "history_media");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final boolean LJLJJL(Activity activity, boolean z, boolean z2) {
        if (activity != null) {
            if (activity instanceof SelectChatMsgActivity) {
                return z;
            }
            if (activity instanceof ChatRoomActivity) {
                return true;
            }
            if (activity instanceof FragmentActivity) {
                return LLIILZL(activity, z2);
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLLI(Context context, IMUser imUser, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        PlatformAbility.LIZIZ.getFeedLiveShare().LJFF(context, imUser, str);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIIJLIL(FragmentManager fragmentManager, String enterFrom, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        UserTypingPrivacyDialogFragment.Companion.getClass();
        C1737070vCA.LIZ(fragmentManager, enterFrom, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLILLJJLI(String str, List list, long j) {
        C1744370vNw.LJII().getClass();
        C1744370vNw.LJFF(str, list, false, j, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLJ(Context context, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (IMChatThemeEntranceExp.LIZ()) {
            C553050Lfo.LIZ(context, str, enterFrom);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIIZI(String str, UpdateConversationInfo updateConversationInfo, long j) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (((Boolean) ImEnterChatStartUpdateConInfoSetting.LIZIZ.getValue()).booleanValue() && str != null && updateConversationInfo != null && ImPerfMonitor.LJIIIZ(str) && (jSONObject = ImPerfMonitor.LJIJ(str).LIZIZ.LJIJJLI) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(String.valueOf(updateConversationInfo.LJ))) != null) {
            jSONObjectOptJSONObject.put("refresh_ui_duration", j);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLI(DuxTextView duxTextView, String str, List list) {
        SystemContent systemContent = new SystemContent();
        systemContent.setTips(str);
        if (list != null) {
            SystemContent.Key[] keyArr = new SystemContent.Key[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                keyArr[i] = SystemContent.Key.from((TipsTemplate) it.next());
                i++;
            }
            systemContent.setTemplate(keyArr);
        }
        MessageViewHelper.LJIIZILJ(null, systemContent, duxTextView, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final SessionInfo LJJIZ(Activity activity, boolean z, boolean z2) {
        Fragment fragmentFindFragmentByTag;
        InterfaceC1738540vEX halfChatRoomFragment;
        if (activity == null) {
            return null;
        }
        if (activity instanceof SelectChatMsgActivity) {
            if (!z) {
                return null;
            }
            return ((ActivityC1738430vEM) activity).f;
        }
        if (activity instanceof ChatRoomActivity) {
            return ((ActivityC1738430vEM) activity).f;
        }
        if (activity instanceof ShareMergeShowActivity) {
            ShareMergeFragment shareMergeFragment = ((ShareMergeShowActivity) activity).d;
            if (shareMergeFragment == null) {
                return null;
            }
            return shareMergeFragment.vV();
        }
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
        if ((fragmentFindFragmentByTag2 != null || (fragmentFindFragmentByTag2 = LJZI(fragmentActivity.getSupportFragmentManager())) != null) && (fragmentFindFragmentByTag2 instanceof RipsChatRoomFragment)) {
            return ((RipsChatRoomFragment) fragmentFindFragmentByTag2).getSessionInfo();
        }
        if (!z2 || (fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment")) == null || !(fragmentFindFragmentByTag instanceof HalfChatDialogFragment) || (halfChatRoomFragment = ((HalfChatDialogFragment) fragmentFindFragmentByTag).getHalfChatRoomFragment()) == null) {
            return null;
        }
        return halfChatRoomFragment.u8();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final Fragment LJJJIL(Activity activity, boolean z, boolean z2) {
        Fragment fragmentFindFragmentByTag;
        if (activity != null && (activity instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
            if ((fragmentFindFragmentByTag2 != null || (fragmentFindFragmentByTag2 = LJZI(fragmentActivity.getSupportFragmentManager())) != null) && (fragmentFindFragmentByTag2 instanceof RipsChatRoomFragment)) {
                return fragmentFindFragmentByTag2;
            }
            if ((z || z2) && (fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment")) != null && (fragmentFindFragmentByTag instanceof HalfChatDialogFragment)) {
                if (z2) {
                    Object halfChatRoomFragment = ((HalfChatDialogFragment) fragmentFindFragmentByTag).getHalfChatRoomFragment();
                    if (!(halfChatRoomFragment instanceof RipsHalfChatRoomFragment)) {
                        return null;
                    }
                    return (Fragment) halfChatRoomFragment;
                }
                return fragmentFindFragmentByTag;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLIIIJ(String eventType, String itemName, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("item_name", itemName);
        String str = map.get("relation_tag");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("relation_tag", str);
        String str3 = map.get("enter_from");
        if (str3 == null) {
            str3 = "";
        }
        c1849320y7D.LJJIFFI("enter_from", str3);
        String str4 = map.get("chat_type");
        if (str4 == null) {
            str4 = "";
        }
        c1849320y7D.LJJIFFI("chat_type", str4);
        String str5 = map.get("to_user_id");
        if (str5 == null) {
            str5 = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str5);
        String str6 = map.get("conversation_id");
        if (str6 != null) {
            str2 = str6;
        }
        c1849320y7D.LJJIFFI("conversation_id", str2);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3(eventType, c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLJLLL(String conversationId, final ShareLocationContent locationContent, final String filePath) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(locationContent, "locationContent");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        C1736800vBj.LJFF.getClass();
        if (C1900090zR6.LIZIZ(filePath)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("location_image_local_path", filePath);
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
            c1743650vMmLIZIZ.LJIIJ(locationContent);
            c1743650vMmLIZIZ.LIZ.LJII = linkedHashMap;
            C1724620us5 c1724620us5 = new C1724620us5();
            c1724620us5.LJJII = locationContent.logParams;
            c1743650vMmLIZIZ.LJI(c1724620us5);
            c1743650vMmLIZIZ.LIZ.LJIIIZ = 0;
            c1743650vMmLIZIZ.LJIIIZ(new InterfaceC1754480veF() { // from class: X.0vBi
                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                }

                @Override // X.InterfaceC1754480veF
                public final void LIZLLL(Conversation conversation, Message msg) {
                    Intrinsics.checkNotNullParameter(conversation, "conversation");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start upload image: ");
                    sb.append(filePath);
                    IMLog.i("im_share_location", StringBuilderCache.release(sb));
                    C1736800vBj.LJFF.LJ(filePath, msg, locationContent);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIJL(Context context, String str, HashMap<String, String> map) {
        String strLIZ;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        C967750bBK c967750bBKLJ = ImPetElfFireConfig.LIZ().LJ();
        if (c967750bBKLJ != null && (strLIZ = c967750bBKLJ.LIZ()) != null && strLIZ.length() != 0) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(strLIZ).buildUpon().appendQueryParameter("conversation_short_id", str);
            C1736920vBv c1736920vBvLJIIJ = ChatBubbleHelper.LJIIJ();
            String str3 = "";
            if (c1736920vBvLJIIJ == null || (str2 = c1736920vBvLJIIJ.LIZ) == null) {
                str2 = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("self_bubble_id", str2);
            String str4 = map.get("conversation_id");
            if (str4 == null) {
                str4 = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("conversation_id", str4);
            String str5 = map.get("is_group_con");
            if (str5 == null) {
                str5 = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("is_group_con", str5);
            String str6 = map.get("follow_status");
            if (str6 == null) {
                str6 = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("follow_status", str6);
            String str7 = map.get("enter_from");
            if (str7 != null) {
                str3 = str7;
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("enter_from", str3);
            if (map.get("target_bubble_id") != null) {
                builderAppendQueryParameter6.appendQueryParameter("target_bubble_id", map.get("target_bubble_id"));
            }
            String string = builderAppendQueryParameter6.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SmartRouter.buildRoute(context, string).open();
            return;
        }
        IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "jump error, source: chat setting");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final EnterChatAction LJLI(Context context, ActionChain chain, ChatEnterParams chatEnterParams, Long l) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return new EnterChatAction(context, chain, chatEnterParams, l);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIIIILZ(String str, VideoParam videoParam, ImageUploadLogParams imageUploadLogParams, C1728300uy1 c1728300uy1) {
        VideoMsgSender.LJFF.getClass();
        VideoMsgSender.LJIIIZ(str, videoParam, imageUploadLogParams, null, c1728300uy1, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLIIIJLJLI(TextView textView, String str, List<? extends SystemContent.Key> list, Function1<? super SystemContent.Key, Unit> function1) {
        SystemContent.Key[] keyArr;
        if (list != null) {
            keyArr = (SystemContent.Key[]) list.toArray(new SystemContent.Key[0]);
        } else {
            keyArr = null;
        }
        SystemContent systemContent = new SystemContent();
        systemContent.setTips(str);
        systemContent.setTemplate(keyArr);
        MessageViewHelper.LJIIZILJ(null, systemContent, textView, null, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLIIII(final String str, final List list, final long j, final C1728300uy1 c1728300uy1) {
        final C1744370vNw c1744370vNwLJII = C1744370vNw.LJII();
        c1744370vNwLJII.getClass();
        ImTask.callInBackground("PhotoMsgSender_sendEncryptMessage", new Callable() { // from class: X.0Mhm
            public final /* synthetic */ boolean d = false;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1744370vNw c1744370vNw = c1744370vNwLJII;
                String str2 = str;
                List<PhotoParam> list2 = list;
                boolean z = this.d;
                long j2 = j;
                InterfaceC1709990uUU interfaceC1709990uUU = c1728300uy1;
                c1744370vNw.getClass();
                for (PhotoParam photoParam : list2) {
                    C1744750vOY.LJFF().getClass();
                    StoryPictureContent storyPictureContentLIZIZ = C1744750vOY.LIZIZ(photoParam, z);
                    if (storyPictureContentLIZIZ != null) {
                        if (C558560Loh.LIZ() && C1745420vPd.LJIJI(photoParam.getWidth(), photoParam.getHeight())) {
                            String str3 = LongPictureLoadUtil.LIZ;
                            LongPictureLoadUtil.LJIIJ(photoParam, "doSendEncryptMessageWithCallback");
                        }
                        C1744370vNw.LJIIJJI(str2, storyPictureContentLIZIZ, photoParam, z, j2, null, interfaceC1709990uUU, null);
                    }
                }
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIFFI(FragmentActivity activity, IIMContact receiver, C1848030y58 fastReplyParams, IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(fastReplyParams, "fastReplyParams");
        Bundle bundle = fastReplyParams.LJ;
        if (bundle != null && bundle.getBoolean("authorized_sharing")) {
            PlatformAbility.LIZIZ.getPrivacy().LJIIIZ(fastReplyParams.LIZ, CollectionsKt__CollectionsKt.mutableListOf(receiver), new ALambdaS153S0400000_34(activity, receiver, fastReplyParams, iImShareCallback, 4));
        } else {
            C1733230v5y.LJ(activity, receiver, fastReplyParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJIJIIJIL(String sessionId, StoryVideoContent storyVideoContent, C1724620us5 sendMobParams, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
        Intrinsics.checkNotNullParameter(sendMobParams, "sendMobParams");
        VideoMsgSender.LJFF.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Map mapLIZIZ = C1736750vBe.LIZIZ(sessionId, null);
        if (mapLIZIZ != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        C1744450vO4 c1744450vO4 = C1744450vO4.LJFF;
        c1744450vO4.getClass();
        String strLJII = C1744450vO4.LJII(null, storyVideoContent, sendMobParams);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doShareEncryptMessage videoUploadMethod ");
        sb.append(strLJII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMLog2.LJIIJ(iMModuleTag, "doShareEncryptMessage start new send", null);
        C1736830vBm c1736830vBm = new C1736830vBm();
        c1736830vBm.LIZIZ = map;
        c1736830vBm.LIZJ = sendMobParams;
        IMModuleTag iMModuleTag2 = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doShareEncryptMessage ext ");
        sb2.append(linkedHashMap);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("doShareEncryptMessage extMap ");
        sb3.append(map);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
        c1744450vO4.getClass();
        C1744450vO4.LJIIJJI(sessionId, null, storyVideoContent, jCurrentTimeMillis, null, null, null, c1736830vBm, sendMobParams, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJIJJLI(OPERATION_TYPE op, Message message, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(op, "op");
        C1712620uYj.LIZJ(op, "[爱心]", message, str, str2, map);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJL(String sessionId, VideoParam videoParam, StoryVideoContent storyVideoContent, long j, ImageUploadLogParams imageUploadLogParams) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
        VideoMsgSender.LJFF.getClass();
        VideoMsgSender.LJII(sessionId, videoParam, storyVideoContent, j, imageUploadLogParams, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJI(Context context, String str, String enterFrom, Integer num, FragmentManager fragmentManager) {
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (IMChatThemeEntranceExp.LIZ()) {
            C553050Lfo.LIZ(context, str, enterFrom);
            return;
        }
        if (((Boolean) IMWallpaperFragmentSetting.LIZ.getValue()).booleanValue()) {
            if (fragmentManager == null) {
                if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
                    return;
                }
            } else {
                supportFragmentManager = fragmentManager;
            }
            WallpaperSettingDialogFragment.Companion.getClass();
            WallpaperSettingDialogFragment wallpaperSettingDialogFragment = new WallpaperSettingDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("conversation_id", str);
            bundle.putSerializable("enter_from", enterFrom);
            wallpaperSettingDialogFragment.setArguments(bundle);
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WallpaperSettingDialogFragment bind chatRoomFragment : ");
            sb.append(fragmentManager);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            wallpaperSettingDialogFragment.chatRoomFragmentManager = fragmentManager;
            C1389640m9n.LIZ(supportFragmentManager, wallpaperSettingDialogFragment, "WallpaperSettingDialogFragment");
            return;
        }
        C395760FWx.LIZ(context, num, str, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLIL(String str, List list, boolean z, long j, MsgRefInfoWrapper msgRefInfoWrapper, Map map) {
        C1744370vNw.LJII().getClass();
        C1744370vNw.LJFF(str, list, z, j, msgRefInfoWrapper, null, map);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLFFF(Context context, Message message, String str, SingleSessionInfo singleSessionInfo, List list, C1732450v4i c1732450v4i) {
        C1732430v4g.LIZLLL(null, context, message, str, false, null, singleSessionInfo, list, null, false, false, c1732450v4i, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJLIIJ(String str, final StoryPictureContent storyPictureContent, C1724620us5 c1724620us5, HashMap<String, String> map, SharePackage sharePackage, final InterfaceC1736910vBu interfaceC1736910vBu) {
        C1744370vNw.LJII().getClass();
        C1744450vO4.LJFF.getClass();
        String strLJI = C1744450vO4.LJI(null, storyPictureContent, c1724620us5);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reUploadImageWithFakeMessage start uploadMethod ");
        sb.append(strLJI);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMLog2.LJIIJ(iMModuleTag, "reUploadImageWithFakeMessage start new send ", null);
        InterfaceC1709990uUU interfaceC1709990uUU = new InterfaceC1709990uUU(storyPictureContent) { // from class: X.0vBn
            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LIZIZ(Conversation conversation, Message message, IMError iMError) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map2) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                InterfaceC1736910vBu interfaceC1736910vBu2 = this.LIZ;
                if (interfaceC1736910vBu2 != null) {
                    interfaceC1736910vBu2.onMsgSend();
                }
            }
        };
        C1736830vBm c1736830vBm = new C1736830vBm();
        c1736830vBm.LIZ = map;
        c1736830vBm.LIZJ = c1724620us5;
        c1736830vBm.LIZLLL = sharePackage;
        C1744450vO4.LJIIJ(str, storyPictureContent, null, false, System.currentTimeMillis(), null, interfaceC1709990uUU, c1736830vBm, c1724620us5, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJLLILLLL(String conversationId, Intent intent, String str, String enterMethod, MsgRefInfoWrapper msgRefInfoWrapper, Map<String, String> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1738890vF6.LIZLLL(conversationId, intent, str, enterMethod, msgRefInfoWrapper, map, map2);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LLII(String sessionId, StoryVideoContent storyVideoContent, long j, MsgRefInfoWrapper msgRefInfoWrapper, ImageUploadLogParams imageUploadLogParams, VideoParam videoParam, Map map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
        VideoMsgSender.LJFF.getClass();
        C1744450vO4 c1744450vO4 = C1744450vO4.LJFF;
        c1744450vO4.getClass();
        String strLJII = C1744450vO4.LJII(imageUploadLogParams, storyVideoContent, null);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSendEncryptMessageWithCb videoUploadMethod ");
        sb.append(strLJII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMLog2.LJIIJ(iMModuleTag, "doSendEncryptMessageWithCb start new send", null);
        c1744450vO4.getClass();
        C1744450vO4.LJIIJJI(sessionId, videoParam, storyVideoContent, j, imageUploadLogParams, msgRefInfoWrapper, null, null, null, map, null);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LJJJJJL(View view, Message message, String str, boolean z, AbstractC1714740uc9 abstractC1714740uc9, SessionInfo sessionInfo, List list, Bundle bundle, boolean z2, C1732450v4i c1732450v4i) {
        C1732430v4g.LJFF(view, message, str, z, abstractC1714740uc9, sessionInfo, list, bundle, z2, false, c1732450v4i);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IChatRoomService
    public final void LIZ(IMContact contact, String messageText, Aweme aweme, IImShareCallback iImShareCallback, Map<String, String> map, boolean z, int i, int i2, Bundle bundle, ITipParams iTipParams, List<String> list) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        RefImControllerWrapper.LIZ.LIZ(contact, messageText, aweme, iImShareCallback, map, z, i, i2, bundle, iTipParams, list);
    }
}
