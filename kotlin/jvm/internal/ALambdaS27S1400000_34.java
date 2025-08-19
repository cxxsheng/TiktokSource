package kotlin.jvm.internal;

import X.C01N7;
import X.C0IRJ;
import X.C1501120p3b;
import X.C1705700uNZ;
import X.C1729080uzH;
import X.C1729490uzw;
import X.C1729700v0H;
import X.C1732790v5G;
import X.C1733910v74;
import X.C1733920v75;
import X.C1736770vBg;
import X.C1747730vTM;
import X.C1748100vTx;
import X.C1748590vUk;
import X.C1748600vUl;
import X.C1748690vUu;
import X.C1749240vVn;
import X.C1749290vVs;
import X.C1750190vXK;
import X.C1751990vaE;
import X.C1752000vaF;
import X.C1752030vaI;
import X.C1752060vaL;
import X.C1752310vak;
import X.C1754620veT;
import X.C558610Lom;
import X.C558620Lon;
import X.C970230bFK;
import X.C970240bFL;
import X.C970250bFM;
import X.C970260bFN;
import X.C970830bGI;
import X.ComponentCallbacks2C1729540v01;
import X.InterfaceC375780EhZ;
import Y.ACallableS30S1200000_34;
import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import android.widget.EditText;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheOnCardShow;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfGameSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BatchDetailList;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.VideoSource;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.experiment.IMStreakAchieveSupportIncrementalUpdate;
import com.ss.android.ugc.aweme.im.streak.model.PetAIModelScene;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ALambdaS27S1400000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(AwemePreloadHandler awemePreloadHandler, AwemePreloadHandler awemePreloadHandler2, List<C1729490uzw> list, Map<String, String> map, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l4 = awemePreloadHandler;
        this.l3 = awemePreloadHandler2;
        this.l2 = list;
        this.s0 = map;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1400000_34(String str, StoryVideoPreloadHelper storyVideoPreloadHelper, Message message, StoryVideoContent storyVideoContent, Context context, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l4 = storyVideoPreloadHelper;
        this.l3 = message;
        this.l1 = storyVideoContent;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(List list, List<String> list2, FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI, String str, Context context, BottomSheetDialog bottomSheetDialog) {
        super(1);
        this.$t = bottomSheetDialog;
        this.l1 = list;
        this.l4 = list2;
        this.s0 = fansGroupGuideAfterCreateCellUI;
        this.l2 = str;
        this.l3 = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        EditText editTextView;
        if (((Boolean) obj).booleanValue()) {
            InputDrawerApi inputDrawerApi = (InputDrawerApi) aLambdaS27S1400000_34.l1;
            if (inputDrawerApi != null) {
                inputDrawerApi.clearInputMayHint(null);
            }
            RefMsgApi refMsgApi = (RefMsgApi) aLambdaS27S1400000_34.l4;
            if (refMsgApi != null) {
                refMsgApi.clear(true);
            }
            EditingMsgApi editingMsgApi = (EditingMsgApi) aLambdaS27S1400000_34.l2;
            if (editingMsgApi != null) {
                editingMsgApi.clear(true);
            }
            QuickReplyApi quickReplyApi = (QuickReplyApi) aLambdaS27S1400000_34.l3;
            if (quickReplyApi != null) {
                quickReplyApi.clear(true);
            }
        }
        InputDrawerApi inputDrawerApi2 = (InputDrawerApi) aLambdaS27S1400000_34.l1;
        if (inputDrawerApi2 != null) {
            inputDrawerApi2.appendText(aLambdaS27S1400000_34.s0);
        }
        InputDrawerApi inputDrawerApi3 = (InputDrawerApi) aLambdaS27S1400000_34.l1;
        if (inputDrawerApi3 != null && (editTextView = inputDrawerApi3.getEditTextView()) != null) {
            EmojiViewHelper.LJII(editTextView, "InputTextChannel.openChannel", "chat_room_input");
        }
        InputDrawerApi inputDrawerApi4 = (InputDrawerApi) aLambdaS27S1400000_34.l1;
        if (inputDrawerApi4 != null) {
            inputDrawerApi4.switchInput(4, true, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        IMMember it = (IMMember) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS27S1400000_34.l1).element = it.getDisplayAvatar();
        ((Ref.ObjectRef) aLambdaS27S1400000_34.l2).element = C1729700v0H.LJIIJJI(it, aLambdaS27S1400000_34.s0);
        if (((Ref.BooleanRef) aLambdaS27S1400000_34.l3).element) {
            ((AvatarCellLogic) aLambdaS27S1400000_34.l4).setState(new ALambdaS507S0200000_34((Ref.ObjectRef) aLambdaS27S1400000_34.l1, (Ref.ObjectRef<UrlModel>) aLambdaS27S1400000_34.l2, (Ref.ObjectRef<String>) 69));
        }
        ((AvatarCellLogic) aLambdaS27S1400000_34.l4).mWaitRefreshUid = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FansGroupGuideAfterCreateCellUI) aLambdaS27S1400000_34.l4).logInvite(aLambdaS27S1400000_34.s0, 0, ((List) aLambdaS27S1400000_34.l1).size());
            ((FansGroupGuideAfterCreateCellUI) aLambdaS27S1400000_34.l4).sendInviteCard((Context) aLambdaS27S1400000_34.l2, (List) aLambdaS27S1400000_34.l1, aLambdaS27S1400000_34.s0);
            DuxToast.showText((Context) aLambdaS27S1400000_34.l2, R.string.__res_0x7f114343);
            ((FansGroupGuideAfterCreateCellUI) aLambdaS27S1400000_34.l4).inviteFrequency(aLambdaS27S1400000_34.s0);
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aLambdaS27S1400000_34.l3;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) throws NumberFormatException {
        Throwable th = (Throwable) obj;
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlameAchieveCache]fetchPetFlameAchieveInfo fail ");
        sb.append(th.getMessage());
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), String.valueOf(((C970260bFN) aLambdaS27S1400000_34.l3).LIZ.getConversationShortId()), 4);
        C1748590vUk c1748590vUk = (C1748590vUk) aLambdaS27S1400000_34.l2;
        c1748590vUk.LIZIZ = 1;
        c1748590vUk.LJIIIIZZ = -10087;
        ((C1748590vUk) aLambdaS27S1400000_34.l2).LJIIIZ = th.getMessage();
        FlameAchieveCache.LJII((C970260bFN) aLambdaS27S1400000_34.l3, (C1748590vUk) aLambdaS27S1400000_34.l2, aLambdaS27S1400000_34.s0, null);
        ((Function1) aLambdaS27S1400000_34.l1).invoke(Boolean.FALSE);
        long conversationShortId = ((C970260bFN) aLambdaS27S1400000_34.l3).LIZ.getConversationShortId();
        C970830bGI c970830bGI = (C970830bGI) aLambdaS27S1400000_34.l4;
        LRUCache<Long, C970830bGI> lRUCache = FlameAchieveCache.LIZIZ;
        if (Intrinsics.areEqual(lRUCache.LIZIZ(Long.valueOf(conversationShortId)), c970830bGI)) {
            lRUCache.LIZLLL(Long.valueOf(conversationShortId));
        }
        FlameAchieveCache.LIZ((C970260bFN) aLambdaS27S1400000_34.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        String imprId;
        List<AwemeFilter> filterList;
        String str;
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        LogPbBean logPb = batchDetailList.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logid:");
        sb.append(imprId);
        IMLog.i(StringBuilderCache.release(sb));
        if (C0IRJ.LIZIZ) {
            AwemePreloadHandler awemePreloadHandler = (AwemePreloadHandler) aLambdaS27S1400000_34.l4;
            filterList = batchDetailList.getFilterList();
            List<AwemeFilter> verificationFilterList = batchDetailList.getVerificationFilterList();
            awemePreloadHandler.getClass();
            if (filterList == null) {
                if (verificationFilterList == null) {
                    filterList = null;
                } else {
                    filterList = verificationFilterList;
                }
            } else if (verificationFilterList != null) {
                filterList = CollectionsKt___CollectionsKt.plus((Collection) filterList, (Iterable) verificationFilterList);
            }
        } else {
            filterList = batchDetailList.getFilterList();
        }
        ((AwemePreloadHandler) aLambdaS27S1400000_34.l4).LJIIJ(imprId, (List) aLambdaS27S1400000_34.l3, batchDetailList.getAwemeList(), filterList);
        AwemePreloadHandler awemePreloadHandler2 = (AwemePreloadHandler) aLambdaS27S1400000_34.l4;
        List<Aweme> awemeList = batchDetailList.getAwemeList();
        Map map = (Map) aLambdaS27S1400000_34.l2;
        awemePreloadHandler2.getClass();
        if (C1729080uzH.LIZJ) {
            if (filterList != null) {
                for (AwemeFilter awemeFilter : filterList) {
                    String str2 = "";
                    if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                        ComponentCallbacks2C1729540v01 componentCallbacks2C1729540v01 = ComponentCallbacks2C1729540v01.a;
                        String awemeId = awemeFilter.getAwemeId();
                        if (awemeId != null) {
                            str2 = awemeId;
                        }
                        componentCallbacks2C1729540v01.LIZIZ(str2);
                    } else {
                        AwemePreloadMemoryCacheModel awemePreloadMemoryCacheModel = AwemePreloadMemoryCacheModel.a;
                        Aweme aweme = (Aweme) AwemePreloadMemoryCacheModel.b.getValue();
                        String awemeId2 = awemeFilter.getAwemeId();
                        if (awemeId2 != null) {
                            str2 = awemeId2;
                        }
                        awemePreloadMemoryCacheModel.LIZLLL(aweme, str2);
                    }
                }
            }
            if (awemeList != null) {
                for (Aweme aweme2 : awemeList) {
                    if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                        ComponentCallbacks2C1729540v01.a.LIZJ(aweme2);
                    } else {
                        AwemePreloadMemoryCacheModel.LJ(aweme2);
                    }
                    if (map != null) {
                        str = (String) map.get(aweme2.getAid());
                    } else {
                        str = null;
                    }
                    if (((Boolean) IMVideoPlayCacheOnCardShow.LIZ.getValue()).booleanValue()) {
                        PlatformAbility.LIZIZ.getCommonFeed().LJIIL(aweme2, null, str, "after request im/aweme/detai");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("aweme user digg ");
                    sb2.append(aweme2.getUserDigg());
                    IMLog.LIZ(StringBuilderCache.release(sb2));
                }
            }
        }
        AwemePreloadHandler awemePreloadHandler3 = (AwemePreloadHandler) aLambdaS27S1400000_34.l4;
        List<C1729490uzw> list = (List) aLambdaS27S1400000_34.l3;
        String str3 = aLambdaS27S1400000_34.s0;
        List<EmojiStruct> emojiList = batchDetailList.getEmojiList();
        awemePreloadHandler3.getClass();
        if (str3 != null && emojiList != null) {
            for (C1729490uzw c1729490uzw : list) {
                if (Intrinsics.areEqual(c1729490uzw.LIZIZ, str3)) {
                    Message message = c1729490uzw.LIZ;
                    String str4 = message.getLocalExt().get("l:aweme_reply_and_comment_emoji_list");
                    C1732790v5G.LIZ.getClass();
                    Map<String, String> localExt = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("l:aweme_reply_and_comment_emoji_list", GsonUtil.LJIIJJI(emojiList));
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
                    String str5 = message.getLocalExt().get("l:aweme_reply_and_comment_emoji_list");
                    if (str4 == null && str5 != null) {
                        awemePreloadHandler3.LJ.setValue(message);
                        awemePreloadHandler3.LJIIIZ = true;
                    }
                }
            }
        }
        ((AwemePreloadHandler) aLambdaS27S1400000_34.l4).LJIIIZ((List) aLambdaS27S1400000_34.l3);
        Function0 function0 = (Function0) aLambdaS27S1400000_34.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        Map<String, UserTagModel> map;
        String str;
        final IMMember iMMember = (IMMember) obj;
        if (iMMember != null && iMMember.getMember() != null) {
            if (!ConversationExtKt.LJJJJJL((Conversation) aLambdaS27S1400000_34.l2)) {
                ((Function1) aLambdaS27S1400000_34.l1).invoke(iMMember);
            } else {
                Map<String, UserTagModel> map2 = (Map) ((LinkedHashMap) ((GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4).f).get(aLambdaS27S1400000_34.s0);
                if (map2 != null) {
                    iMMember.setTagModelMap(map2);
                    ((Function1) aLambdaS27S1400000_34.l1).invoke(iMMember);
                    GroupMemberTagServiceLogic groupMemberTagServiceLogic = (GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4;
                    boolean z = ((Ref.BooleanRef) aLambdaS27S1400000_34.l3).element;
                    if (groupMemberTagServiceLogic.f10521m.length() > 0) {
                        str = ((GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4).f10521m;
                    } else {
                        str = "tagModelMap";
                    }
                    groupMemberTagServiceLogic.LJJII(str, z);
                } else if (iMMember.getTagModelMap() != null) {
                    ((Function1) aLambdaS27S1400000_34.l1).invoke(iMMember);
                    ((GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4).LJJII("GroupMemberManager", ((Ref.BooleanRef) aLambdaS27S1400000_34.l3).element);
                } else {
                    C1749240vVn.LIZIZ.getClass();
                    Map map3 = (Map) ((LinkedHashMap) C1749240vVn.LIZJ).get(((GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4).LJJ());
                    if (map3 != null && (map = (Map) map3.get(aLambdaS27S1400000_34.s0)) != null) {
                        iMMember.setTagModelMap(map);
                        ((Function1) aLambdaS27S1400000_34.l1).invoke(iMMember);
                        ((GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4).LJJII("preload", ((Ref.BooleanRef) aLambdaS27S1400000_34.l3).element);
                    } else {
                        ((GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4).LJJII("db", ((Ref.BooleanRef) aLambdaS27S1400000_34.l3).element);
                        final GroupMemberTagServiceLogic groupMemberTagServiceLogic2 = (GroupMemberTagServiceLogic) aLambdaS27S1400000_34.l4;
                        final String str2 = aLambdaS27S1400000_34.s0;
                        final Function1 function1 = (Function1) aLambdaS27S1400000_34.l1;
                        groupMemberTagServiceLogic2.getClass();
                        Lazy lazy = GroupMemberTagManager.LIZ;
                        C1749290vVs c1749290vVs = new C1749290vVs();
                        c1749290vVs.LIZ.LJIIL = (Context) groupMemberTagServiceLogic2.getInjectionAware().get(Activity.class, null);
                        c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.DB);
                        c1749290vVs.LIZ(groupMemberTagServiceLogic2.LJJ());
                        List<? extends IMMember> list = CollectionsKt__CollectionsJVMKt.listOf(iMMember);
                        Intrinsics.checkNotNullParameter(list, "list");
                        c1749290vVs.LIZ.LJ = list;
                        c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.TAG_INFO);
                        InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vVr
                            @Override // X.InterfaceC375780EhZ
                            public final void LIZ(C375840Ehf result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "getGroupMemberTag callback", null);
                                Map<String, UserTagModel> map4 = (Map) ((LinkedHashMap) groupMemberTagServiceLogic2.f).get(str2);
                                if (map4 != null) {
                                    iMMember.setTagModelMap(map4);
                                    function1.invoke(iMMember);
                                    return;
                                }
                                Map<String, UserTagModel> map5 = result.LIZIZ.get(str2);
                                if (map5 != null) {
                                    groupMemberTagServiceLogic2.f.put(str2, map5);
                                    iMMember.setTagModelMap(map5);
                                    function1.invoke(iMMember);
                                } else {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    groupMemberTagServiceLogic2.f.put(str2, linkedHashMap);
                                    iMMember.setTagModelMap(linkedHashMap);
                                    function1.invoke(iMMember);
                                }
                            }
                        };
                        GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
                        groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
                        GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
                    }
                }
            }
        } else {
            ((Function1) aLambdaS27S1400000_34.l1).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        String playUrl;
        boolean z;
        C1752060vaL c1752060vaLLIZ;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        String avaliableSkey = null;
        if (c1752000vaF == null) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_VIDEO_PRELOAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task ");
            sb.append(aLambdaS27S1400000_34.s0.hashCode());
            sb.append(" failed");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((StoryVideoPreloadHelper) aLambdaS27S1400000_34.l4).LIZIZ().put(aLambdaS27S1400000_34.s0, Boolean.FALSE);
        } else {
            EncryptModel encryptModelLIZIZ = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ == null || (playUrl = encryptModelLIZIZ.getPlayUrl()) == null) {
                playUrl = "";
            }
            String uuid = ((Message) aLambdaS27S1400000_34.l3).getUuid();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
            if (uuid.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && playUrl.length() != 0) {
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_VIDEO_PRELOAD;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preload key is ");
                sb2.append(((Message) aLambdaS27S1400000_34.l3).getUuid().hashCode());
                sb2.append(" curVideoUrl ");
                sb2.append(playUrl);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                StoryVideoPreloadHelper storyVideoPreloadHelper = (StoryVideoPreloadHelper) aLambdaS27S1400000_34.l4;
                Message message = (Message) aLambdaS27S1400000_34.l3;
                StoryVideoContent storyVideoContent = (StoryVideoContent) aLambdaS27S1400000_34.l1;
                Context context = (Context) aLambdaS27S1400000_34.l2;
                if (!storyVideoPreloadHelper.LIZ && !storyVideoContent.hasLocalVideo() && (c1752060vaLLIZ = C1751990vaE.LIZ(context, StoryVideoPreloadHelper.LIZJ(message, playUrl))) != null && !c1752060vaLLIZ.k && !c1752060vaLLIZ.l && !c1752060vaLLIZ.LJIIIZ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("doPreDrawIf playOneFrame play ");
                    sb3.append(c1752060vaLLIZ.hashCode());
                    sb3.append(" msgId  ");
                    sb3.append(message.getUuid());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    EncryptModel encryptModelLIZIZ2 = c1752000vaF.LIZIZ();
                    if (encryptModelLIZIZ2 != null) {
                        EncryptedVideoContent video = storyVideoContent.getVideo();
                        if (video != null) {
                            avaliableSkey = video.getSecretKey();
                        }
                        avaliableSkey = encryptModelLIZIZ2.getAvaliableSkey(avaliableSkey);
                    }
                    c1752060vaLLIZ.LJIILLIIL(avaliableSkey);
                    c1752060vaLLIZ.LJIJ(StoryVideoPreloadHelper.LIZJ(message, playUrl), playUrl);
                    c1752060vaLLIZ.LJIILIIL();
                }
                final StoryVideoPreloadHelper storyVideoPreloadHelper2 = (StoryVideoPreloadHelper) aLambdaS27S1400000_34.l4;
                Message message2 = (Message) aLambdaS27S1400000_34.l3;
                final String uuid2 = message2.getUuid();
                Intrinsics.checkNotNullExpressionValue(uuid2, "getUuid(...)");
                final StoryVideoContent content = (StoryVideoContent) aLambdaS27S1400000_34.l1;
                Context ctx = (Context) aLambdaS27S1400000_34.l2;
                storyVideoPreloadHelper2.getClass();
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getNetwork().LJIIIZ() == 1 || (platformAbility.getNetwork().LJIIIZ() != 2 && TTNetInit.getEffectiveConnectionType() <= 5)) {
                    IMLog.e("downGrade", "netWork weak discard preload");
                } else {
                    PreloaderURLItem preloaderURLItem = new PreloaderURLItem(StoryVideoPreloadHelper.LIZJ(message2, playUrl), (String) null, 2097152L, new String[]{playUrl});
                    preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0vaH
                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                            IMModuleTag iMModuleTag3 = IMModuleTag.IM_VIDEO_PRELOAD;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("preload task status is ");
                            sb4.append(preLoaderItemCallBackInfo.getKey());
                            sb4.append(" cachedKey is ");
                            sb4.append(uuid2.hashCode());
                            sb4.append(' ');
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                            if (preLoaderItemCallBackInfo.getKey() != 3 && preLoaderItemCallBackInfo.getKey() != 5) {
                                if (preLoaderItemCallBackInfo.getKey() == 2) {
                                    content.setHasPlayerCached(true);
                                    storyVideoPreloadHelper2.LIZIZ().put(uuid2, Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                            storyVideoPreloadHelper2.LIZIZ().put(uuid2, Boolean.FALSE);
                        }
                    });
                    TTVideoEngine.addTask(preloaderURLItem);
                }
            } else {
                ((StoryVideoPreloadHelper) aLambdaS27S1400000_34.l4).LIZIZ().put(aLambdaS27S1400000_34.s0, Boolean.FALSE);
                IMModuleTag iMModuleTag3 = IMModuleTag.IM_VIDEO_PRELOAD;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("doPrefetch videoUrl ail cachedKey ");
                sb4.append(((Message) aLambdaS27S1400000_34.l3).getUuid());
                sb4.append(" curVideoUrl ");
                sb4.append(playUrl);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) throws JSONException {
        Boolean boolValueOf;
        String skey;
        Boolean boolValueOf2;
        String str;
        String avaliableSkey;
        String playUrl;
        C1733920v75 c1733920v75LIZIZ;
        C1733920v75 c1733920v75LIZIZ2;
        Map<String, String> localExt;
        EncryptModel encryptModelLIZIZ;
        EncryptModel encryptModelLIZIZ2;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSource tokKey ");
        sb.append(((EncryptedVideoContent) aLambdaS27S1400000_34.l4).getTosKey());
        sb.append(" cur secretKey ");
        sb.append(((EncryptedVideoContent) aLambdaS27S1400000_34.l4).getSecretKey());
        sb.append(" isNewTranscodeType: ");
        if (c1752000vaF != null && (encryptModelLIZIZ2 = c1752000vaF.LIZIZ()) != null) {
            boolValueOf = Boolean.valueOf(encryptModelLIZIZ2.isNewTranscodeType());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" new key: ");
        if (c1752000vaF != null && (encryptModelLIZIZ = c1752000vaF.LIZIZ()) != null) {
            skey = encryptModelLIZIZ.getSkey();
        } else {
            skey = null;
        }
        sb.append(skey);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        boolean z = false;
        if (c1752000vaF != null && c1752000vaF.LJFF()) {
            Message message = (Message) aLambdaS27S1400000_34.l3;
            if (message != null && (localExt = message.getLocalExt()) != null) {
                str = localExt.get("im_media_use_origin_url");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) && c1752000vaF.LJ()) {
                z = true;
                ((C1752030vaI) aLambdaS27S1400000_34.l2).LJIIIIZZ = ((EncryptedVideoContent) aLambdaS27S1400000_34.l4).getSecretKey();
                ((C1752030vaI) aLambdaS27S1400000_34.l2).LJI = c1752000vaF.LIZLLL();
            } else {
                C1752030vaI c1752030vaI = (C1752030vaI) aLambdaS27S1400000_34.l2;
                EncryptModel encryptModelLIZIZ3 = c1752000vaF.LIZIZ();
                if (encryptModelLIZIZ3 != null) {
                    avaliableSkey = encryptModelLIZIZ3.getAvaliableSkey(((EncryptedVideoContent) aLambdaS27S1400000_34.l4).getSecretKey());
                } else {
                    avaliableSkey = null;
                }
                c1752030vaI.LJIIIIZZ = avaliableSkey;
                C1752030vaI c1752030vaI2 = (C1752030vaI) aLambdaS27S1400000_34.l2;
                EncryptModel encryptModelLIZIZ4 = c1752000vaF.LIZIZ();
                if (encryptModelLIZIZ4 != null) {
                    playUrl = encryptModelLIZIZ4.getPlayUrl();
                } else {
                    playUrl = null;
                }
                c1752030vaI2.LJI = playUrl;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VideoSource getVideoUrlWithCached useOriginUrl ");
            sb2.append(z);
            sb2.append(" tosUrl ");
            sb2.append(((C1752030vaI) aLambdaS27S1400000_34.l2).LJI);
            sb2.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            ((C1752030vaI) aLambdaS27S1400000_34.l2).LJII = ((EncryptedVideoContent) aLambdaS27S1400000_34.l4).getTosKey();
            C1733910v74 c1733910v74 = C1733910v74.a;
            String str2 = aLambdaS27S1400000_34.s0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1733910v74.getClass();
            if (str2 != null && (c1733920v75LIZIZ2 = C1733910v74.LIZIZ(str2)) != null) {
                c1733920v75LIZIZ2.LJI = Long.valueOf(jCurrentTimeMillis);
            }
            String str3 = aLambdaS27S1400000_34.s0;
            boolean z2 = c1752000vaF.LJ;
            if (str3 != null && (c1733920v75LIZIZ = C1733910v74.LIZIZ(str3)) != null) {
                c1733920v75LIZIZ.LJ = z2;
            }
            ((Function0) aLambdaS27S1400000_34.l1).invoke();
        } else {
            ((C1752030vaI) aLambdaS27S1400000_34.l2).LJI = "";
            C1733910v74 c1733910v742 = C1733910v74.a;
            String str4 = aLambdaS27S1400000_34.s0;
            c1733910v742.getClass();
            C1733920v75 c1733920v75LIZIZ3 = C1733910v74.LIZIZ(str4);
            if (c1733920v75LIZIZ3 != null) {
                c1733920v75LIZIZ3.LJFF = null;
            }
            String strLIZ = VideoSource.LIZ(aLambdaS27S1400000_34.s0, (C1752030vaI) aLambdaS27S1400000_34.l2);
            C558610Lom c558610Lom = new C558610Lom(-1000);
            c558610Lom.LIZ(-1002L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "getVideoUrlWithCached";
            C1752310vak.LIZIZ(strLIZ, c558620Lon);
            C1752310vak.LJFF(VideoSource.LIZ(aLambdaS27S1400000_34.s0, (C1752030vaI) aLambdaS27S1400000_34.l2), UGCMonitor.TYPE_VIDEO, false);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VideoSource  getVideoUrlWithCached fail ");
            if (c1752000vaF != null) {
                boolValueOf2 = Boolean.valueOf(c1752000vaF.LJFF());
            } else {
                boolValueOf2 = null;
            }
            sb3.append(boolValueOf2);
            sb3.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) throws JSONException, NumberFormatException {
        Integer numValueOf;
        Integer numValueOf2;
        String strLIZ;
        String strLIZLLL;
        boolean z;
        boolean z2;
        int value;
        int value2;
        String str;
        String str2;
        C970250bFM c970250bFM = (C970250bFM) obj;
        JsonObject jsonObject = c970250bFM.LIZ;
        C970240bFL c970240bFL = c970250bFM.LIZIZ;
        C970260bFN c970260bFN = (C970260bFN) aLambdaS27S1400000_34.l3;
        String asString = null;
        if (c970240bFL != null && C01N7.LIZ) {
            C970230bFK c970230bFKLIZ = c970240bFL.LIZ();
            if (c970230bFKLIZ != null) {
                strLIZ = c970230bFKLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            C970230bFK c970230bFKLIZ2 = c970240bFL.LIZ();
            if (c970230bFKLIZ2 != null) {
                strLIZLLL = c970230bFKLIZ2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            Conversation conversation = c970260bFN.LIZ;
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            if (!Intrinsics.areEqual(ConversationExtKt.LJJZZI(conversation), strLIZLLL)) {
                if (strLIZLLL == null) {
                    str2 = "";
                } else {
                    str2 = strLIZLLL;
                }
                conversationModelImplLIZ.LJIJI("a:pet_elf_nickname", str2);
                z = true;
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(ConversationExtKt.LJJLJLI(conversation), strLIZ)) {
                if (strLIZ == null) {
                    str = "";
                } else {
                    str = strLIZ;
                }
                conversationModelImplLIZ.LJIJI("a:pet_elf_avatar", str);
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                value = PetAIModelScene.NAME.getValue();
            } else {
                value = 0;
            }
            if (z2) {
                value2 = PetAIModelScene.AVATAR.getValue();
            } else {
                value2 = 0;
            }
            int i = value + value2;
            PetAIModelScene[] petAIModelSceneArrValues = PetAIModelScene.values();
            int length = petAIModelSceneArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                PetAIModelScene petAIModelScene = petAIModelSceneArrValues[i2];
                if (petAIModelScene.getValue() == i) {
                    IMLog2.LJIIJ(IMModuleTag.PETAI, "wwwww get flame bot name and avatar ", null);
                    MutableLiveData<C1705700uNZ> mutableLiveData = C1747730vTM.LIZ;
                    String conversationId2 = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    IMExtKt.setValueSafely(mutableLiveData, new C1705700uNZ(conversationId2, strLIZLLL, strLIZ, petAIModelScene));
                } else {
                    i2++;
                }
            }
        }
        C1748590vUk c1748590vUk = (C1748590vUk) aLambdaS27S1400000_34.l2;
        JsonElement jsonElement = jsonObject.get("status_code");
        if (jsonElement != null) {
            numValueOf = Integer.valueOf(jsonElement.getAsInt());
        } else {
            numValueOf = null;
        }
        c1748590vUk.LJII = numValueOf;
        C1748590vUk c1748590vUk2 = (C1748590vUk) aLambdaS27S1400000_34.l2;
        JsonElement jsonElement2 = jsonObject.get("error_code");
        if (jsonElement2 != null) {
            numValueOf2 = Integer.valueOf(jsonElement2.getAsInt());
        } else {
            numValueOf2 = null;
        }
        c1748590vUk2.LJIIIIZZ = numValueOf2;
        C1748590vUk c1748590vUk3 = (C1748590vUk) aLambdaS27S1400000_34.l2;
        JsonElement jsonElement3 = jsonObject.get("message");
        if (jsonElement3 != null) {
            asString = jsonElement3.getAsString();
        }
        c1748590vUk3.LJIIIZ = asString;
        JsonElement jsonElement4 = jsonObject.get("status_code");
        if (jsonElement4 != null && jsonElement4.getAsInt() == 0) {
            C970830bGI c970830bGI = (C970830bGI) aLambdaS27S1400000_34.l4;
            if (((Boolean) IMStreakAchieveSupportIncrementalUpdate.LIZ.getValue()).booleanValue() && C1748690vUu.LIZIZ(c970830bGI.LIZJ)) {
                IMGrowthAsyncExtKt.LIZLLL(new ALambdaS43S1400000_34((C970260bFN) aLambdaS27S1400000_34.l3, (C970830bGI) aLambdaS27S1400000_34.l4, (C1748590vUk) aLambdaS27S1400000_34.l2, aLambdaS27S1400000_34.s0, jsonObject, 1));
            } else {
                C970260bFN c970260bFN2 = (C970260bFN) aLambdaS27S1400000_34.l3;
                C970830bGI c970830bGI2 = (C970830bGI) aLambdaS27S1400000_34.l4;
                FlameAchieveCache.LJIIIIZZ(c970260bFN2, c970830bGI2.LIZIZ, (C1748590vUk) aLambdaS27S1400000_34.l2, c970830bGI2, aLambdaS27S1400000_34.s0, jsonObject);
            }
            ((Function1) aLambdaS27S1400000_34.l1).invoke(Boolean.TRUE);
        } else {
            FlameAchieveCache.LJII((C970260bFN) aLambdaS27S1400000_34.l3, (C1748590vUk) aLambdaS27S1400000_34.l2, aLambdaS27S1400000_34.s0, jsonObject);
            ((Function1) aLambdaS27S1400000_34.l1).invoke(Boolean.FALSE);
        }
        long conversationShortId = ((C970260bFN) aLambdaS27S1400000_34.l3).LIZ.getConversationShortId();
        C970830bGI c970830bGI3 = (C970830bGI) aLambdaS27S1400000_34.l4;
        LRUCache<Long, C970830bGI> lRUCache = FlameAchieveCache.LIZIZ;
        if (Intrinsics.areEqual(lRUCache.LIZIZ(Long.valueOf(conversationShortId)), c970830bGI3)) {
            lRUCache.LIZLLL(Long.valueOf(conversationShortId));
        }
        FlameAchieveCache.LIZ((C970260bFN) aLambdaS27S1400000_34.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS27S1400000_34 aLambdaS27S1400000_34, Object obj) {
        Integer numValueOf;
        Integer numValueOf2;
        String asString;
        JsonObject jsonObject = (JsonObject) obj;
        C1748590vUk c1748590vUk = (C1748590vUk) aLambdaS27S1400000_34.l3;
        JsonElement jsonElement = jsonObject.get("status_code");
        if (jsonElement != null) {
            numValueOf = Integer.valueOf(jsonElement.getAsInt());
        } else {
            numValueOf = null;
        }
        c1748590vUk.LJII = numValueOf;
        C1748590vUk c1748590vUk2 = (C1748590vUk) aLambdaS27S1400000_34.l3;
        JsonElement jsonElement2 = jsonObject.get("error_code");
        if (jsonElement2 != null) {
            numValueOf2 = Integer.valueOf(jsonElement2.getAsInt());
        } else {
            numValueOf2 = null;
        }
        c1748590vUk2.LJIIIIZZ = numValueOf2;
        C1748590vUk c1748590vUk3 = (C1748590vUk) aLambdaS27S1400000_34.l3;
        JsonElement jsonElement3 = jsonObject.get("message");
        if (jsonElement3 != null) {
            asString = jsonElement3.getAsString();
        } else {
            asString = null;
        }
        c1748590vUk3.LJIIIZ = asString;
        JsonElement jsonElement4 = jsonObject.get("status_code");
        if (jsonElement4 != null && jsonElement4.getAsInt() == 0) {
            LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
            C970260bFN c970260bFN = (C970260bFN) aLambdaS27S1400000_34.l2;
            C1748590vUk c1748590vUk4 = (C1748590vUk) aLambdaS27S1400000_34.l3;
            String str = aLambdaS27S1400000_34.s0;
            String str2 = ((C1501120p3b) aLambdaS27S1400000_34.l4).LIZJ;
            Intrinsics.checkNotNull(jsonObject);
            if (jsonObject.get("pet_conf_list") != null || jsonObject.get("pet_elf_extra") != null) {
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setPetELfInviteData(String.valueOf(c970260bFN.LIZ.getConversationShortId()), GsonUtil.LJIIL(jsonObject));
                C1750190vXK.LIZ().setPetELfInviteCardGameVersion(String.valueOf(c970260bFN.LIZ.getConversationShortId()), ImPetElfGameSetting.LIZLLL);
                C1750190vXK.LIZ().setPetELfInviteWaterLine(String.valueOf(c970260bFN.LIZ.getConversationShortId()), str2);
            }
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invite fetch success logId");
            sb.append(jsonObject.get("log_pb"));
            C1748600vUl.LJFF(c1748600vUl, C1748100vTx.LIZ(StringBuilderCache.release(sb), "dara_fetch", String.valueOf(c970260bFN.LIZ.getConversationShortId()), null, "PetInviteCache.kt", "fetchServerDataComplete", "拉取数据完成", 18), null, 6);
            c1748590vUk4.LIZIZ = 0;
            c1748590vUk4.LIZLLL = System.currentTimeMillis();
            Task.callInBackground(new ACallableS30S1200000_34(c1748590vUk4, c970260bFN, str, 9));
            ((Function1) aLambdaS27S1400000_34.l1).invoke(Boolean.TRUE);
        } else {
            LruCache<Long, C1501120p3b> lruCache2 = PetInviteCache.LIZ;
            PetInviteCache.LJFF((C970260bFN) aLambdaS27S1400000_34.l2, (C1748590vUk) aLambdaS27S1400000_34.l3, aLambdaS27S1400000_34.s0, jsonObject, null);
            ((Function1) aLambdaS27S1400000_34.l1).invoke(Boolean.FALSE);
        }
        LruCache<Long, C1501120p3b> lruCache3 = PetInviteCache.LIZ;
        long conversationShortId = ((C970260bFN) aLambdaS27S1400000_34.l2).LIZ.getConversationShortId();
        C1501120p3b c1501120p3b = (C1501120p3b) aLambdaS27S1400000_34.l4;
        LruCache<Long, C1501120p3b> lruCache4 = PetInviteCache.LIZ;
        if (Intrinsics.areEqual(lruCache4.get(Long.valueOf(conversationShortId)), c1501120p3b)) {
            lruCache4.remove(Long.valueOf(conversationShortId));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(Ref.ObjectRef objectRef, Ref.ObjectRef<UrlModel> objectRef2, Ref.ObjectRef<String> objectRef3, String str, Ref.BooleanRef booleanRef, AvatarCellLogic avatarCellLogic) {
        super(1);
        this.$t = avatarCellLogic;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = objectRef3;
        this.l3 = str;
        this.l4 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(C1748590vUk c1748590vUk, C1748590vUk c1748590vUk2, C970260bFN c970260bFN, String str, C1501120p3b c1501120p3b, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = c1748590vUk;
        this.l2 = c1748590vUk2;
        this.s0 = c970260bFN;
        this.l4 = str;
        this.l1 = c1501120p3b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(Function1 function1, Function1<? super IMMember, Unit> function12, Conversation conversation, GroupMemberTagServiceLogic groupMemberTagServiceLogic, String str, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l1 = function1;
        this.l2 = function12;
        this.l4 = conversation;
        this.s0 = groupMemberTagServiceLogic;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(C970260bFN c970260bFN, C970260bFN c970260bFN2, C1748590vUk c1748590vUk, String str, Function1<? super Boolean, Unit> function1, C970830bGI c970830bGI) {
        super(1);
        this.$t = c970830bGI;
        this.l3 = c970260bFN;
        this.l2 = c970260bFN2;
        this.s0 = c1748590vUk;
        this.l1 = str;
        this.l4 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(EncryptedVideoContent encryptedVideoContent, EncryptedVideoContent encryptedVideoContent2, C1752030vaI c1752030vaI, String str, Message message, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l4 = encryptedVideoContent;
        this.l2 = encryptedVideoContent2;
        this.s0 = c1752030vaI;
        this.l3 = str;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S1400000_34(C970260bFN c970260bFN, C970260bFN c970260bFN2, C1748590vUk c1748590vUk, C970830bGI c970830bGI, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = c970260bFN;
        this.l2 = c970260bFN2;
        this.l4 = c1748590vUk;
        this.s0 = c970830bGI;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1400000_34(InputDrawerApi inputDrawerApi, RefMsgApi refMsgApi, EditingMsgApi editingMsgApi, QuickReplyApi quickReplyApi, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = inputDrawerApi;
        this.l4 = refMsgApi;
        this.l2 = editingMsgApi;
        this.l3 = quickReplyApi;
        this.s0 = str;
    }
}
