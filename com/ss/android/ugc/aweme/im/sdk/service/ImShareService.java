package com.ss.android.ugc.aweme.im.sdk.service;

import X.C0FF8;
import X.C0FS4;
import X.C0K4F;
import X.C0MCB;
import X.C1082670eAg;
import X.C1082710eAk;
import X.C1082790eAs;
import X.C1364250lUq;
import X.C1401530mSy;
import X.C1723450uqC;
import X.C1733320v67;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1745020vOz;
import X.C1748520vUd;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1750830vYM;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1837460xo5;
import X.C1837620xoL;
import X.C1838280xpP;
import X.C1838770xqC;
import X.C1838810xqG;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.C1839330xr6;
import X.C1840210xsW;
import X.C1844170xyu;
import X.C1844200xyx;
import X.C1844220xyz;
import X.C1844250xz2;
import X.C1844780xzt;
import X.C1845010y0G;
import X.C1845760y1T;
import X.C1845850y1c;
import X.C1848030y58;
import X.C1849620y7h;
import X.C1854550yFe;
import X.C2348771Gq8;
import X.C397510FbW;
import X.C568800MCl;
import X.C967160bAN;
import X.InterfaceC1216840hf5;
import X.InterfaceC1733310v66;
import X.InterfaceC1736890vBs;
import X.InterfaceC1838950xqU;
import X.InterfaceC20414914ng;
import X.InterfaceC2348781Gq9;
import X.InterfaceC383400Etr;
import X.InterfaceC967530bAy;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import Y.AConsumerS100S0100000_13;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.button.MaterialButton;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.im.SharePanelToShareImageService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMFastReplyEnterHalfChatExp;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.IContactSelectService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUnreadShareVideoMessageAddPoint;
import com.ss.android.ugc.aweme.im.sdk.abtest.NoticeStableOptSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ModularNoticeReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeAnchorInfoExtraModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchShareManager$showShareSearchPanel$1$2$doSearch$2;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMShareMediaHelper;
import com.ss.android.ugc.aweme.im.sdk.share.model.LocalVideoSharePackage;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast;
import com.ss.android.ugc.aweme.im.selectpanel.internal.ContactSelectService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelPostscriptBtnShowAirplaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePressEnterToSendSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareRemoveAnimatorSetting;
import com.ss.android.ugc.aweme.im.service.experiment.MessageTabPerfKt;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.bullet.IIMBulletApi;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;

/* loaded from: classes31.dex */
public class ImShareService implements IImShareService {
    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public ImSharePanelPopoverHelper LJIIL() {
        return ImSharePanelPopoverHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final ShareVideoTaskManager LJLJJI() {
        return ShareVideoTaskManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLZ() {
        C1849620y7h c1849620y7h = C1849620y7h.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LIZJ() {
        return ActivityStack.getTopActivity() instanceof RelationSelectActivity;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LJ() {
        return C1844170xyu.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJIIJ() {
        C1844170xyu.a.getClass();
        C1844170xyu.g = 1;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final int LJIJJ() {
        IMKevaConfig.Companion.getClass();
        return C1750190vXK.LIZ().getFeedRecommendShareSwitch();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJLIIIJL() {
        IMChatShareHelper.LIZ.getClass();
        IMChatShareHelper.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LLIFFJFJJ() {
        return C1754050vdY.LJ().LJZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJLIIIJJIZ() {
        C1844170xyu.c = 0L;
        C1844170xyu.d = 0L;
        C1844170xyu.e = 0L;
        C1844170xyu.f = 0L;
        C1844170xyu.g = 0;
        C1844170xyu.h = "";
        C1844170xyu.i = false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJIIJJI() {
        if (C1844170xyu.c > 0 && C1844170xyu.e > 0) {
            C1844170xyu.f = SystemClock.uptimeMillis();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadStartTime=");
        sb.append(C1844170xyu.c);
        sb.append(", loadDialogShowTime=");
        sb.append(C1844170xyu.d);
        sb.append(", relationDataLoadStartTime=");
        sb.append(C1844170xyu.e);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJJZ() {
        C1844170xyu c1844170xyu = C1844170xyu.a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (C1844170xyu.c <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadStartTime=");
            sb.append(C1844170xyu.c);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        C1844170xyu.d = jUptimeMillis;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLIIIL() {
        if (C1844170xyu.c <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadStartTime=");
            sb.append(C1844170xyu.c);
            sb.append(", loadDialogShowTime=");
            sb.append(C1844170xyu.d);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        C1844170xyu.e = SystemClock.uptimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void sendMediaMsg(Intent intent) {
        C1845760y1T.LIZLLL(intent, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJIIIZ(ImEditOutData imEditOutData) {
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        C1754270vdu.LIZIZ().LJIIIZ(imEditOutData);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final List<String> LJIILL(IMContact[] contactArray) {
        Intrinsics.checkNotNullParameter(contactArray, "contactArray");
        return C1748520vUd.LJFF(contactArray);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLLILLLL(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C1844170xyu.LIZIZ(status);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public C1364250lUq LJZ(boolean z) {
        if (ImShareRemoveAnimatorSetting.LIZ()) {
            return new C1364250lUq(z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LLD(SharePackage sharePackage) {
        C1754270vdu.LJFF().LJJIIJZLJL(sharePackage, null, false, false, "chat_head", null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LLF(int i) {
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setFeedRecommendShareSwitch(i);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJI(String str) {
        C1844170xyu c1844170xyu = C1844170xyu.a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (str == null) {
            IMLog.LIZJ("aid null");
        } else {
            C1844170xyu.j.put(str, Long.valueOf(jUptimeMillis));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJIIZILJ(String str) {
        if (OutsideShareRecomIMExperiment.LIZLLL() && str != null && str.length() != 0) {
            EventBus.getDefault().post(new C1844250xz2(str));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final IMConversation LJJIZ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            return ConversationExtKt.LLLF(conversationLJII);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJLZIJ(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        C1838810xqG c1838810xqG = C1838810xqG.LIZIZ;
        PlatformAbility.LIZIZ.getShare().recordLastShareType("chat_merge");
        C1838810xqG.LIZIZ.LIZJ(contact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final int LJJLIIIJLJLI(String shareType) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        if (Intrinsics.areEqual(shareType, "aweme")) {
            return 1;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJZ(String str) {
        if (!C1844170xyu.b) {
            C1844170xyu.b = true;
            ActivityStack.addAppBackGroundListener(C1844170xyu.a);
        }
        if (str == null) {
            str = "";
        }
        C1844170xyu.h = str;
        C1844170xyu.c = SystemClock.uptimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final InterfaceC1733310v66 LJZL(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new InterfaceC1733310v66() { // from class: X.0v6F
                        @Override // X.InterfaceC1733310v66
                        public final int LIZ() {
                            return 0;
                        }

                        @Override // X.InterfaceC1733310v66
                        public final void LIZIZ(IMContact receiver, String messageText, C1848030y58 params, IImShareCallback iImShareCallback) {
                            Intrinsics.checkNotNullParameter(receiver, "receiver");
                            Intrinsics.checkNotNullParameter(messageText, "messageText");
                            Intrinsics.checkNotNullParameter(params, "params");
                            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                            Aweme aweme = params.LIZ;
                            Map<String, String> map = params.LJFF;
                            C1752380var c1752380var = params.LIZJ;
                            iChatRoomServiceLIZIZ.LIZ(receiver, messageText, aweme, iImShareCallback, map, true, c1752380var.LIZJ, c1752380var.LIZIZ, params.LJ, params.LJIIJJI, params.LJI);
                        }
                    };
                }
                return new InterfaceC1733310v66() { // from class: X.0vYK
                    @Override // X.InterfaceC1733310v66
                    public final int LIZ() {
                        return 2;
                    }

                    @Override // X.InterfaceC1733310v66
                    public final void LIZIZ(final IMContact receiver, String messageText, C1848030y58 params, final IImShareCallback iImShareCallback) {
                        String str;
                        int i2;
                        boolean z;
                        Intrinsics.checkNotNullParameter(receiver, "receiver");
                        Intrinsics.checkNotNullParameter(messageText, "messageText");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1750820vYL c1750820vYL = new Object() { // from class: X.0vYL
                        };
                        final Map<String, String> map = params.LJFF;
                        Bundle bundle = params.LJ;
                        c1750820vYL.getClass();
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        if (TextUtils.isEmpty(messageText)) {
                            UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f1144df);
                            return;
                        }
                        int length = messageText.length() - 1;
                        int i3 = 0;
                        boolean z2 = false;
                        while (i3 <= length) {
                            if (!z2) {
                                i2 = i3;
                            } else {
                                i2 = length;
                            }
                            if (Intrinsics.compare((int) messageText.charAt(i2), 32) <= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z2) {
                                if (!z) {
                                    z2 = true;
                                } else {
                                    i3++;
                                }
                            } else if (!z) {
                                break;
                            } else {
                                length--;
                            }
                        }
                        if (TextUtils.isEmpty(messageText.subSequence(i3, length + 1).toString())) {
                            UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f1144e0);
                            return;
                        }
                        if (TextUtils.isEmpty(messageText)) {
                            return;
                        }
                        Context contextLIZJ2 = C1740710vI2.LIZJ();
                        if (messageText.length() > Constants.LIZIZ) {
                            UIUtils.displayToast(contextLIZJ2, contextLIZJ2.getString(R.string.__res_0x7f11442a));
                            return;
                        }
                        ModularNoticeReplyContent modularNoticeReplyContentObtain = ModularNoticeReplyContent.Companion.obtain(bundle, messageText);
                        C1744080vNT.LJI(receiver, modularNoticeReplyContentObtain, LinkScene.FAST_CHAT);
                        SharePackage.Builder builder = new SharePackage.Builder();
                        String str2 = "";
                        builder.itemType("");
                        builder.getClass();
                        builder.LIZJ = "";
                        final SharePackage sharePackage = new SharePackage(builder);
                        String strLIZLLL = C1748520vUd.LIZLLL(receiver);
                        if (iImShareCallback != null) {
                            iImShareCallback.onShareStart(sharePackage, CollectionsKt__CollectionsJVMKt.listOf(receiver));
                        }
                        C1724620us5 c1724620us5 = new C1724620us5();
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        platformAbility.getSocialNotice().LJJIL();
                        c1724620us5.LIZ = "message";
                        platformAbility.getSocialNotice().LJJII();
                        c1724620us5.LIZIZ = "click_notice_button";
                        if (NoticeStableOptSetting.LIZ()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (map != null && (str = map.get("account_type")) != null && str.length() > 0) {
                                linkedHashMap.put("account_type", str);
                            }
                            c1724620us5.LJJII = linkedHashMap;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        String str3 = c1724620us5.LIZIZ;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        linkedHashMap2.put("message_enter_method", str2);
                        Pair pair = TuplesKt.to(c1724620us5, linkedHashMap2);
                        C1724660us9 c1724660us9 = (C1724660us9) pair.getFirst();
                        Map<String, String> map2 = (Map) pair.getSecond();
                        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ.LIZ.LIZIZ = strLIZLLL;
                        c1743650vMmLIZIZ.LJIIJ(modularNoticeReplyContentObtain);
                        c1743650vMmLIZIZ.LJI(c1724660us9);
                        c1743650vMmLIZIZ.LIZ.LJII = map2;
                        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0eT1
                            @Override // X.InterfaceC1754480veF
                            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                            }

                            @Override // X.InterfaceC1754480veF
                            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map3) {
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final void LIZ(Conversation conversation, Message msg) {
                                String itemType;
                                boolean z3;
                                String str4;
                                Bundle extras;
                                Intrinsics.checkNotNullParameter(conversation, "conversation");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                IImShareCallback iImShareCallback2 = iImShareCallback;
                                if (iImShareCallback2 != null) {
                                    iImShareCallback2.onShareSuccessWithUser(sharePackage, CollectionsKt__CollectionsJVMKt.listOf(receiver));
                                }
                                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(receiver);
                                IMContact iMContact = receiver;
                                SharePackage sharePackage2 = sharePackage;
                                String string = null;
                                if (sharePackage2 != null) {
                                    itemType = sharePackage2.getItemType();
                                } else {
                                    itemType = null;
                                }
                                SharePackage sharePackage3 = sharePackage;
                                if (sharePackage3 != null && (extras = sharePackage3.getExtras()) != null) {
                                    string = extras.getString("aid");
                                }
                                ShareCompleteEvent shareCompleteEvent = new ShareCompleteEvent(listListOf, iMContact, false, itemType, "", string);
                                Map<String, String> map3 = map;
                                if (map3 != null && (str4 = map3.get("show_share_tip_when_comment_show")) != null) {
                                    z3 = Boolean.parseBoolean(str4);
                                } else {
                                    z3 = false;
                                }
                                shareCompleteEvent.canShowWhenCommentPanelShow = z3;
                                EventBusWrapper.post(shareCompleteEvent);
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                                Intrinsics.checkNotNullParameter(conversation, "conversation");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Intrinsics.checkNotNullParameter(error, "error");
                                IImShareCallback iImShareCallback2 = iImShareCallback;
                                if (iImShareCallback2 != null) {
                                    iImShareCallback2.onShareFailedWithUser(sharePackage, CollectionsKt__CollectionsJVMKt.listOf(receiver), null);
                                }
                            }
                        });
                    }
                };
            }
            return new InterfaceC1733310v66() { // from class: X.0v6G
                @Override // X.InterfaceC1733310v66
                public final int LIZ() {
                    return 1;
                }

                @Override // X.InterfaceC1733310v66
                public final void LIZIZ(IMContact receiver, String messageText, C1848030y58 params, IImShareCallback iImShareCallback) {
                    Intrinsics.checkNotNullParameter(receiver, "receiver");
                    Intrinsics.checkNotNullParameter(messageText, "messageText");
                    Intrinsics.checkNotNullParameter(params, "params");
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    Aweme aweme = params.LIZ;
                    Map<String, String> map = params.LJFF;
                    C1752380var c1752380var = params.LIZJ;
                    iChatRoomServiceLIZIZ.LIZ(receiver, messageText, aweme, iImShareCallback, map, false, c1752380var.LIZJ, c1752380var.LIZIZ, params.LJ, params.LJIIJJI, params.LJI);
                }
            };
        }
        return new InterfaceC1733310v66() { // from class: X.0v6F
            @Override // X.InterfaceC1733310v66
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC1733310v66
            public final void LIZIZ(IMContact receiver, String messageText, C1848030y58 params, IImShareCallback iImShareCallback) {
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                Intrinsics.checkNotNullParameter(messageText, "messageText");
                Intrinsics.checkNotNullParameter(params, "params");
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                Aweme aweme = params.LIZ;
                Map<String, String> map = params.LJFF;
                C1752380var c1752380var = params.LIZJ;
                iChatRoomServiceLIZIZ.LIZ(receiver, messageText, aweme, iImShareCallback, map, true, c1752380var.LIZJ, c1752380var.LIZIZ, params.LJ, params.LJIIJJI, params.LJI);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final IBottomToast.IBottomToastBuilder LLIIII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BottomToast.BottomToastBuilder bottomToastBuilder = new BottomToast.BottomToastBuilder(context);
        bottomToastBuilder.LJIIJJI = new C0MCB(context);
        bottomToastBuilder.LJIIL = null;
        return bottomToastBuilder;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final int LJJL(IMContact iMContact) {
        String conversationId;
        IMChatShareHelper.LIZ.getClass();
        if (iMContact instanceof IMUser) {
            conversationId = C1754620veT.LIZJ(((IMUser) iMContact).getUid());
        } else if (iMContact instanceof IMConversation) {
            conversationId = ((IMConversation) iMContact).getConversationId();
        } else {
            return 0;
        }
        return IMChatShareHelper.LJ(conversationId);
    }

    public static void LLIIJI(C1844200xyx config) {
        Object obj;
        Bundle extras;
        Intrinsics.checkNotNullParameter(config, "config");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(config.LIZIZ);
        if (awemeExtractAwemeFromSharePackage == null) {
            SharePackage sharePackage = config.LIZIZ;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                obj = extras.get("item_id_string");
            } else {
                obj = null;
            }
            awemeExtractAwemeFromSharePackage = platformAbility.getAweme().getAwemeById((String) obj);
        }
        platformAbility.getPrivacy().LJIIIZ(awemeExtractAwemeFromSharePackage, CollectionsKt___CollectionsKt.toMutableList((Collection) config.LIZJ), new ALambdaS867S0100000_36(config, 744));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final Fragment LJLJI(final C1837620xoL c1837620xoL) {
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            C1840210xsW.LIZ(c1837620xoL.LIZ);
            return null;
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(40, null);
        builderLIZ.LIZ.F = c1837620xoL.LJIIIIZZ;
        builderLIZ.LIZIZ(Boolean.TRUE, "auto_select_online_member");
        builderLIZ.LIZIZ(c1837620xoL.LJFF, "click_from");
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.L1 = new C0FS4() { // from class: X.0xcm
            @Override // X.C0FS4
            public final void LIZ() {
            }

            @Override // X.C0FS4
            public final boolean LIZIZ(List<? extends IMContact> list) {
                Function1<? super List<? extends IMContact>, Unit> function1 = c1837620xoL.LJIILJJIL;
                if (function1 != null) {
                    function1.invoke(list);
                    return true;
                }
                return false;
            }
        };
        Fragment fragmentLIZ = C397510FbW.LIZ(40, enterRelationParams);
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_enter_relation_select_params", enterRelationParams);
        fragmentLIZ.setArguments(bundle);
        return fragmentLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLJLJ(C1844200xyx config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZJ.isEmpty()) {
            C1745020vOz.LIZIZ(config.LIZ, R.string.__res_0x7f1112fb, 0, 12);
            return;
        }
        if (config.LIZLLL) {
            CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(config.LIZJ);
            createGroupShareUtil.getClass();
            if (CreateGroupShareUtil.LIZ(CreateGroupShareUtil.LJFF(mutableSet))) {
                return;
            }
            CreateGroupShareUtil.LJ(config.LIZJ, config.LIZIZ, new ALambdaS509S0200000_36(config, this, 74));
            return;
        }
        LLIIJI(config);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LLIIIZ(String str) {
        C1844780xzt c1844780xztLIZ;
        List<C1082790eAs> listLIZIZ;
        IMChatShareHelper.LIZ.getClass();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && (c1844780xztLIZ = C1845010y0G.LIZ()) != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            for (C1082790eAs c1082790eAs : listLIZIZ) {
                if (2 == c1082790eAs.LIZJ() && conversationLJII.isGroupChat() && Intrinsics.areEqual(c1082790eAs.LIZIZ(), str)) {
                    return true;
                }
                if (1 == c1082790eAs.LIZJ() && conversationLJII.isSingleChat() && Intrinsics.areEqual(c1082790eAs.LJ(), String.valueOf(C1754620veT.LJ(str)))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final Fragment LJJIII(final C1837620xoL c1837620xoL) {
        int i;
        int i2;
        EnterRelationParams enterRelationParams;
        WindowManager windowManager;
        Display defaultDisplay;
        Integer numValueOf;
        final Activity activity = c1837620xoL.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().isLogin()) {
            C1840210xsW.LIZ(activity);
            return null;
        }
        int i3 = c1837620xoL.LIZIZ;
        String str = c1837620xoL.LIZJ;
        String str2 = c1837620xoL.LIZLLL;
        int i4 = c1837620xoL.LJ;
        String str3 = c1837620xoL.LJFF;
        String str4 = c1837620xoL.LJI;
        boolean z = c1837620xoL.LJII;
        boolean z2 = c1837620xoL.LJIIIZ;
        String str5 = c1837620xoL.LJIIJ;
        final Function1<? super Boolean, Unit> function1 = c1837620xoL.LJIIJJI;
        Bundle bundle = c1837620xoL.LJIIL;
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && (numValueOf = Integer.valueOf(defaultDisplay.getOrientation())) != null && ((numValueOf.intValue() == 1 || numValueOf.intValue() == 3) && !platformAbility.getPad().isPad())) {
            i = 36;
        } else {
            i = 27;
        }
        if (bundle != null) {
            i2 = bundle.getInt("inviteRecentMaxCount");
        } else {
            i2 = -1;
        }
        if (str2 == null) {
            Conversation conversationLIZJ = C1838770xqC.LIZJ(str);
            if (conversationLIZJ != null && conversationLIZJ.isMember()) {
                if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLIZJ)) {
                    C1745020vOz.LJII(activity, R.string.__res_0x7f1140b1, 0, 12);
                } else if (conversationLIZJ.isDissolved()) {
                    C1745020vOz.LJII(activity, R.string.__res_0x7f114133, 0, 12);
                } else {
                    int memberCount = conversationLIZJ.getMemberCount();
                    platformAbility.getXrtcAwemeService().LJJJJL();
                    if (memberCount > 1) {
                        Bundle bundle2 = new Bundle();
                        if (bundle != null) {
                            bundle2.putAll(bundle);
                        }
                        EnterRelationParams.V2.getClass();
                        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(i, null);
                        EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
                        enterRelationParams2.A = str;
                        enterRelationParams2.Z = true;
                        enterRelationParams2.D = i4;
                        platformAbility.getXrtcAwemeService().LJJIZ();
                        builderLIZ.LIZIZ(2, "voip_invite_panel_type");
                        builderLIZ.LIZIZ(str3, "click_from");
                        builderLIZ.LIZIZ(Boolean.valueOf(z), "feed_voip_share_is_open");
                        builderLIZ.LIZIZ(Integer.valueOf(i2), "voip_invite_recent_max_count");
                        builderLIZ.LIZIZ(Boolean.valueOf(z2), "auto_select_online_member");
                        builderLIZ.LIZIZ(str5, "sticky_user_sec_uid");
                        builderLIZ.LIZ(bundle2);
                        enterRelationParams = builderLIZ.LIZ;
                        C1854550yFe.LLIIIZ(str4);
                        if (enterRelationParams == null) {
                            return null;
                        }
                    }
                }
            } else {
                C1745020vOz.LJII(activity, R.string.__res_0x7f11488a, 0, 12);
            }
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean("relation_select_show_bottom_sheet", true);
        bundle3.putBoolean("auto_select_online_member", z2);
        bundle3.putInt("key_member_list_type", i);
        bundle3.putInt("voip_invite_recent_max_count", i2);
        platformAbility.getXrtcAwemeService().LJJJLIIL();
        bundle3.putInt("voip_invite_panel_type", 1);
        bundle3.putString("sticky_user_sec_uid", str5);
        bundle3.putString("click_from", str3);
        if (str3 != null && str3.length() != 0) {
            bundle3.putString("click_from", str3);
        }
        if (str != null && str.length() != 0) {
            bundle3.putString("session_id", str);
        }
        if (str2.length() != 0) {
            bundle3.putString("calling_id", str2);
        }
        if (bundle != null) {
            bundle3.putAll(bundle);
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ2 = EnterRelationParams.Companion.LIZ(i, null);
        EnterRelationParams enterRelationParams3 = builderLIZ2.LIZ;
        enterRelationParams3.f10894Y = 0;
        enterRelationParams3.Z = true;
        builderLIZ2.LIZ(bundle3);
        enterRelationParams = builderLIZ2.LIZ;
        enterRelationParams.D = i4;
        enterRelationParams.A = str;
        final Fragment fragmentLIZ = C397510FbW.LIZ(i, enterRelationParams);
        Bundle bundle4 = new Bundle();
        bundle4.putParcelable("key_enter_relation_select_params", enterRelationParams);
        fragmentLIZ.setArguments(bundle4);
        if (c1837620xoL.LJIILIIL) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Intrinsics.checkNotNull(fragmentActivity);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(i3, fragmentLIZ);
            fragmentTransactionBeginTransaction.show(fragmentLIZ);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        enterRelationParams.L1 = new C0FS4() { // from class: X.0xcl
            @Override // X.C0FS4
            public final void LIZ() {
                if (c1837620xoL.LJIILIIL) {
                    FragmentActivity fragmentActivity2 = (FragmentActivity) activity;
                    Intrinsics.checkNotNull(fragmentActivity2);
                    FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentActivity2.getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction2.remove(fragmentLIZ);
                    fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                }
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }

            @Override // X.C0FS4
            public final boolean LIZIZ(List<? extends IMContact> list) {
                Function1<? super List<? extends IMContact>, Unit> function12 = c1837620xoL.LJIILJJIL;
                if (function12 != null) {
                    function12.invoke(list);
                    return true;
                }
                return false;
            }
        };
        return fragmentLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final Bundle LJJIIZI(Aweme aweme) {
        AnchorInfo anchorInfo;
        int iIntValue;
        String string;
        List<UrlModel> elasticImages;
        String title;
        long price;
        String elasticTitle;
        String productId;
        String channelId;
        List<String> tags;
        String str;
        List<String> urlList;
        Bundle bundle = new Bundle();
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int channelType = -1;
            if (type != null) {
                iIntValue = type.intValue();
            } else {
                iIntValue = -1;
            }
            bundle.putInt("anchor_info_type", iIntValue);
            UrlModel icon = anchorInfo.getIcon();
            boolean z = false;
            if (icon != null && (urlList = icon.getUrlList()) != null && urlList.size() > 0) {
                bundle.putString("anchor_commerce_info_icon", urlList.get(0));
            }
            bundle.putString("anchor_commerce_info_title_tag", anchorInfo.getTitleTag());
            try {
                string = new JSONArray(anchorInfo.getExtra()).opt(0).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ims12", "gshawanccom7i", "java/lang/Exception", ProfileManager.VERSION);
                string = "";
            }
            ShareAwemeAnchorInfoExtraModel shareAwemeAnchorInfoExtraModel = (ShareAwemeAnchorInfoExtraModel) C0K4F.LIZIZ(ShareAwemeAnchorInfoExtraModel.class, string);
            String channelId2 = null;
            if (shareAwemeAnchorInfoExtraModel != null) {
                elasticImages = shareAwemeAnchorInfoExtraModel.getElasticImages();
            } else {
                elasticImages = null;
            }
            if (elasticImages != null && (!elasticImages.isEmpty()) && C1748690vUu.LIZIZ(elasticImages.get(0).getUrlList())) {
                List<String> urlList2 = elasticImages.get(0).getUrlList();
                if (urlList2 != null) {
                    str = urlList2.get(0);
                } else {
                    str = null;
                }
                bundle.putString("anchor_commerce_info_image", str);
            }
            if (shareAwemeAnchorInfoExtraModel != null) {
                title = shareAwemeAnchorInfoExtraModel.getTitle();
            } else {
                title = null;
            }
            bundle.putString("anchor_commerce_info_title", title);
            if (shareAwemeAnchorInfoExtraModel != null) {
                price = shareAwemeAnchorInfoExtraModel.getPrice();
            } else {
                price = 0;
            }
            bundle.putLong("anchor_commerce_info_price", price);
            if (shareAwemeAnchorInfoExtraModel != null && (tags = shareAwemeAnchorInfoExtraModel.getTags()) != null) {
                bundle.putStringArrayList("anchor_commerce_info_tags", new ArrayList<>(tags));
            }
            if (shareAwemeAnchorInfoExtraModel != null) {
                elasticTitle = shareAwemeAnchorInfoExtraModel.getElasticTitle();
            } else {
                elasticTitle = null;
            }
            bundle.putString("anchor_commerce_info_elastic_title", elasticTitle);
            if (shareAwemeAnchorInfoExtraModel != null) {
                productId = shareAwemeAnchorInfoExtraModel.getProductId();
            } else {
                productId = null;
            }
            bundle.putString("anchor_commerce_info_product_id", productId);
            if (shareAwemeAnchorInfoExtraModel != null) {
                channelId = shareAwemeAnchorInfoExtraModel.getChannelId();
            } else {
                channelId = null;
            }
            if (!TextUtils.isEmpty(channelId)) {
                if (shareAwemeAnchorInfoExtraModel != null) {
                    channelId2 = shareAwemeAnchorInfoExtraModel.getChannelId();
                }
                bundle.putString("anchor_commerce_info_channel_id", channelId2);
            }
            if (shareAwemeAnchorInfoExtraModel != null && shareAwemeAnchorInfoExtraModel.getChannelType() == -1) {
                z = true;
            }
            if (!z) {
                if (shareAwemeAnchorInfoExtraModel != null) {
                    channelType = shareAwemeAnchorInfoExtraModel.getChannelType();
                }
                bundle.putInt("anchor_commerce_info_channel_type", channelType);
            }
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJIJI(Intent intent, PublishImShare.AnonymousClass1 anonymousClass1) {
        C1845760y1T.LIZLLL(intent, anonymousClass1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJLIIIJ(List<IMContact> list, Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CreateGroupShareUtil.LIZ.LIZLLL(list, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void requestImageAiText(String str, InterfaceC1736890vBs callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1754270vdu.LIZIZ().requestImageAiText(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJ(EditText editText, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        if (((Boolean) ImSharePressEnterToSendSettings.LIZ.getValue()).booleanValue() && editText != null) {
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0WDS
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i == 6 || i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
                        onSend.invoke();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LJJLIL(String str, boolean z) {
        if (!SettingsManager.getInstance().getBooleanValue("aweme_share_risk_warning", true)) {
            return false;
        }
        return C1754050vdY.LJ().LIZJ(str, z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final IBottomToast.IBottomToastBuilder getBottomToastBuilder(Context context, View contentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        BottomToast.BottomToastBuilder bottomToastBuilder = new BottomToast.BottomToastBuilder(context);
        bottomToastBuilder.LJIIJJI = contentView;
        bottomToastBuilder.LJIIL = null;
        return bottomToastBuilder;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void showMultiChoosePanel(FragmentActivity context, Function1<? super List<String>, Unit> chooseCallback) {
        IContactSelectService iContactSelectServiceLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseCallback, "chooseCallback");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactSelectService.class, false);
        if (serviceFromMap != null) {
            iContactSelectServiceLIZ = (IContactSelectService) serviceFromMap;
        } else {
            iContactSelectServiceLIZ = ContactSelectService.LIZ();
        }
        iContactSelectServiceLIZ.showMultiChoosePanel(context, chooseCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJZ(String str, boolean z) {
        if (!SettingsManager.getInstance().getBooleanValue("aweme_share_risk_warning", true)) {
            return;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        if (z) {
            c1754050vdYLJ.LJJLIIIJL(str, "share_aweme_risk_warn_aid_im", "share_aweme_risk_warn_day_im");
        } else {
            c1754050vdYLJ.LJJLIIIJL(str, "share_aweme_risk_warn_aid_ug", "share_aweme_risk_warn_day_ug");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0xmb] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJZZIII(final int i, final Function1 function1) {
        C1082710eAk c1082710eAk = new C1082710eAk();
        c1082710eAk.LIZLLL = "pet_fans_red_packet_panel";
        c1082710eAk.LIZJ = true;
        c1082710eAk.LJI = true;
        c1082710eAk.LIZIZ = false;
        c1082710eAk.LJFF = true;
        c1082710eAk.LJ = true;
        c1082710eAk.LIZ = i;
        IMInternalProxy.get().getContactService().LJJIJLIJ(c1082710eAk, new IImContactService.ILoadCallback() { // from class: X.0xmb
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                IMConversation iMConversation;
                Intrinsics.checkNotNullParameter(list, "list");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (IMContact iMContact : list) {
                    int i2 = 0;
                    if (iMContact instanceof IMUser) {
                        iMConversation = new IMConversation();
                        iMConversation.setConversationId(C1754620veT.LIZJ(((IMUser) iMContact).getUid()));
                        iMConversation.setConversationName(IMSecurityUtils.LIZJ(iMContact));
                        iMConversation.setConversationMemberCount(0);
                        iMConversation.setConversationAvatar(iMContact.getDisplayAvatar());
                        iMConversation.setConversationType(2);
                    } else {
                        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                        iMConversation = (IMConversation) iMContact;
                        if (iMConversation.getOwner() != C568800MCl.LIZLLL()) {
                            i2 = 1;
                        }
                        iMConversation.setConversationType(i2);
                    }
                    arrayList.add(iMConversation);
                }
                function1.invoke(CollectionsKt___CollectionsKt.take(arrayList, i));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJL(final Aweme aweme, final String str) {
        final IMShareRecordStruct iMShareRecordStruct;
        final String aid;
        final String str2;
        Boolean ifPresent;
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        if (aweme != null && (iMShareStruct = aweme.imShare) != null && (list = iMShareStruct.shareRecords) != null) {
            iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            iMShareRecordStruct = null;
        }
        if (((Boolean) ImUnreadShareVideoMessageAddPoint.LIZ.getValue()).booleanValue() && iMShareRecordStruct != null && aweme != null && (aid = aweme.getAid()) != null) {
            Cache<String, Boolean> cache = C1844220xyz.LIZ;
            if ((cache != null && (ifPresent = cache.getIfPresent(aid)) != null && ifPresent.booleanValue()) || (str2 = iMShareRecordStruct.convId) == null) {
                return;
            }
            final long j = iMShareRecordStruct.messageId;
            Task.call(new Callable() { // from class: X.0y6p
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Message lastMessage;
                    boolean z;
                    Cache<String, Boolean> cache2;
                    int i = 0;
                    Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(str2, false);
                    if (conversationLJIILL != null && (lastMessage = conversationLJIILL.getLastMessage()) != null && !lastMessage.isRecalled()) {
                        if (conversationLJIILL.getReadIndex() - lastMessage.getIndex() < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                        String str3 = str;
                        String str4 = aid;
                        Aweme aweme2 = aweme;
                        IMShareRecordStruct iMShareRecordStruct2 = iMShareRecordStruct;
                        long j2 = j;
                        String str5 = str2;
                        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                        c1849320y7D.LJJIFFI("enter_from", str3);
                        c1849320y7D.LJJIFFI("chat_type", "private");
                        c1849320y7D.LJJIFFI("group_id", str4);
                        String authorUid = aweme2.getAuthorUid();
                        if (authorUid == null) {
                            authorUid = "";
                        }
                        c1849320y7D.LJJIFFI("author_id", authorUid);
                        c1849320y7D.LJIJJLI(iMShareRecordStruct2.fromUid, "from_user_id");
                        c1849320y7D.LJIJJLI(j2, "message_id");
                        c1849320y7D.LJJIFFI("cov_id", str5);
                        if (lastMessage.getMsgId() == j2 && z) {
                            i = 1;
                        }
                        c1849320y7D.LJIL(i, "is_last_unread_message");
                        C1866710yZG.LJFF("im_unread_share_video_show", c1849320y7D.builder());
                        String str6 = aid;
                        if (C1844220xyz.LIZ == null) {
                            CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
                            cacheBuilderNewBuilder.maximumSize(50L);
                            C1844220xyz.LIZ = cacheBuilderNewBuilder.build();
                        }
                        if (str6 != null && (cache2 = C1844220xyz.LIZ) != null) {
                            cache2.put(str6, Boolean.TRUE);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, ImThreadManager.LJFF());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLLL(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bundle bundle = new Bundle();
        bundle.putBoolean("relation_select_show_bottom_sheet", true);
        bundle.putBoolean("flower", true);
        bundle.putString("origin_scheme", uri.toString());
        try {
            bundle.putString("enter_from", uri.getQueryParameter("enter_from"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ims12", "opinv3vicalfr", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("uri getQueryParameter " + e);
        }
        bundle.putBoolean("auto_select_online_member", false);
        bundle.putInt("key_member_list_type", 27);
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(27, null);
        builderLIZ.LIZ.f10894Y = 0;
        builderLIZ.LIZ(bundle);
        RelationSelectActivity.Z3(context, builderLIZ.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.text.SpannableString LJLLLL(final com.ss.android.ugc.aweme.feed.model.Aweme r18, final com.ss.android.ugc.aweme.feed.model.ShareAwemeRiskWarnClickListener r19) {
        /*
            r17 = this;
            java.lang.String r0 = "clickListener"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r7 = r18
            com.ss.ugc.aweme.ShareRiskWarningStruct r2 = r7.shareRiskWarning
            java.lang.String r1 = ""
            if (r2 != 0) goto L15
            android.text.SpannableString r0 = new android.text.SpannableString
            r0.<init>(r1)
            return r0
        L15:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r11 = r2.title
            java.lang.String r8 = r2.remindType
            java.util.List<com.ss.ugc.aweme.ShareRiskWarningParamStruct> r0 = r2.params
            if (r0 == 0) goto L8a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8a
            java.util.List<com.ss.ugc.aweme.ShareRiskWarningParamStruct> r2 = r2.params
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.ss.ugc.aweme.ShareRiskWarningParamStruct r2 = (com.ss.ugc.aweme.ShareRiskWarningParamStruct) r2
            if (r2 == 0) goto L8a
            int r5 = r2.paramType
            java.lang.String r12 = r2.key
            java.lang.String r0 = r2.text
            java.lang.String r6 = r2.target
            if (r11 == 0) goto L51
            if (r12 != 0) goto L44
            r12 = r1
        L44:
            if (r0 != 0) goto L88
            r13 = r1
        L47:
            r16 = 0
            r14 = 0
            r15 = 4
            java.lang.String r9 = kotlin.text.StringsKt.replace$default(r11, r12, r13, r14, r15, r16)
            if (r9 != 0) goto L52
        L51:
            r9 = r1
        L52:
            if (r0 != 0) goto L86
            r12 = r1
        L55:
            r13 = 0
            r15 = 6
            r16 = 0
            r11 = r9
            r14 = r13
            int r2 = kotlin.text.StringsKt.indexOf$default(r11, r12, r13, r14, r15, r16)
            X.0xz1 r4 = new X.0xz1
            r4.<init>()
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r9)
            if (r0 == 0) goto L6c
            r1 = r0
        L6c:
            int r1 = r1.length()
            int r1 = r1 + r2
            r0 = 33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r3, r4, r2, r1, r0)
            java.lang.String r2 = r7.getAid()
            java.lang.String r1 = r7.getAuthorUid()
            java.lang.String r0 = X.C0FQE.LIZ()
            X.C1848800y6N.LJLLILLLL(r2, r1, r0, r8, r9)
            return r3
        L86:
            r12 = r0
            goto L55
        L88:
            r13 = r0
            goto L47
        L8a:
            java.lang.String r2 = r7.getAid()
            java.lang.String r1 = r7.getAuthorUid()
            java.lang.String r0 = X.C0FQE.LIZ()
            X.C1848800y6N.LJLLILLLL(r2, r1, r0, r8, r11)
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.service.ImShareService.LJLLLL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.ShareAwemeRiskWarnClickListener):android.text.SpannableString");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJIILIIL(final int i, final Function1 function1) {
        ?? EmptyList;
        ?? EmptyList2;
        Map<String, String> ext;
        Map<String, String> ext2;
        final ArrayList arrayList = new ArrayList();
        if (MessageTabPerfKt.isMainThread()) {
            ImTask.callInBackground("PetFansRedPacketGroupHelper_getOwnerGroupsList", new Callable() { // from class: X.0Fcu
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Collection] */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection] */
                /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ?? EmptyList3;
                    ?? EmptyList4;
                    Map<String, String> ext3;
                    Map<String, String> ext4;
                    List list = arrayList;
                    List listLJIILLIIL = C1723450uqC.LIZ().LJIILLIIL(0L, C568800MCl.LIZLLL(), 1, i);
                    if (listLJIILLIIL != null) {
                        EmptyList3 = new ArrayList();
                        for (Object obj : listLJIILLIIL) {
                            Conversation conversation = (Conversation) obj;
                            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                            if (coreInfo != null && (ext4 = coreInfo.getExt()) != null) {
                                ext4.put("conType", "0");
                            }
                            if (C1748690vUu.LIZ(conversation.getConversationId()) && conversation.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation) && ConversationExtKt.LLILL(conversation)) {
                                EmptyList3.add(obj);
                            }
                        }
                    } else {
                        EmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list.addAll(EmptyList3);
                    List list2 = arrayList;
                    List listLJIILLIIL2 = C1723450uqC.LIZ().LJIILLIIL(0L, C568800MCl.LIZLLL(), 2, i);
                    if (listLJIILLIIL2 != null) {
                        EmptyList4 = new ArrayList();
                        for (Object obj2 : listLJIILLIIL2) {
                            Conversation conversation2 = (Conversation) obj2;
                            ConversationCoreInfo coreInfo2 = conversation2.getCoreInfo();
                            if (coreInfo2 != null && (ext3 = coreInfo2.getExt()) != null) {
                                ext3.put("conType", ProfileManager.VERSION);
                            }
                            if (C1748690vUu.LIZ(conversation2.getConversationId()) && conversation2.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation2) && !ConversationExtKt.LLILL(conversation2)) {
                                EmptyList4.add(obj2);
                            }
                        }
                    } else {
                        EmptyList4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list2.addAll(EmptyList4);
                    int[] iArr = {IMEnum.ConversationType.SINGLE_CHAT};
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    int i2 = i;
                    final List<Conversation> list3 = arrayList;
                    final Function1<List<? extends IMConversation>, Unit> function12 = function1;
                    c20433414qfLIZ.LJIIL(iArr, Long.MAX_VALUE, i2, false, new InterfaceC20414914ng() { // from class: X.0Fcv
                        @Override // X.InterfaceC20414914ng
                        public final void LIZ(List list4, boolean z, long j) {
                            Map<String, String> ext5;
                            String str;
                            UrlModel avatarThumb;
                            List<String> urlList;
                            Map<String, String> ext6;
                            Intrinsics.checkNotNull(list4);
                            Iterator it = list4.iterator();
                            while (it.hasNext()) {
                                Conversation conversation3 = (Conversation) it.next();
                                ConversationCoreInfo coreInfo3 = conversation3.getCoreInfo();
                                if (coreInfo3 != null && (ext6 = coreInfo3.getExt()) != null) {
                                    ext6.put("conType", "2");
                                }
                                long jLJ = C1754620veT.LJ(conversation3.getConversationId());
                                C0FF8 c0ff8 = new C0FF8();
                                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                                UserRequestParam userRequestParam = c0ff8.LIZ;
                                userRequestParam.LJ = "getOwnerGroupsList";
                                String strLIZ = null;
                                IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                                ConversationCoreInfo coreInfo4 = conversation3.getCoreInfo();
                                if (coreInfo4 != null && (ext5 = coreInfo4.getExt()) != null) {
                                    if (iMUserLJIILJJIL == null || (avatarThumb = iMUserLJIILJJIL.getAvatarThumb()) == null || (urlList = avatarThumb.getUrlList()) == null || (str = urlList.get(0)) == null) {
                                        str = "";
                                    }
                                    ext5.put("a:ab_avatar", str);
                                }
                                conversation3.setMemberCount(0);
                                ConversationCoreInfo coreInfo5 = conversation3.getCoreInfo();
                                if (coreInfo5 != null) {
                                    if (iMUserLJIILJJIL != null) {
                                        Lazy lazy = IMSecurityUtils.LIZ;
                                        strLIZ = IMSecurityUtils.LIZ(iMUserLJIILJJIL);
                                    }
                                    coreInfo5.setName(strLIZ);
                                }
                            }
                            list3.addAll(list4);
                            Function1<List<? extends IMConversation>, Unit> function13 = function12;
                            List<Conversation> list5 = list3;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                            Iterator<T> it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(C1748510vUc.LIZ((Conversation) it2.next()));
                            }
                            function13.invoke(arrayList2);
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        List listLJIILLIIL = C1723450uqC.LIZ().LJIILLIIL(0L, C568800MCl.LIZLLL(), 1, i);
        if (listLJIILLIIL != null) {
            EmptyList = new ArrayList();
            for (Object obj : listLJIILLIIL) {
                Conversation conversation = (Conversation) obj;
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null && (ext2 = coreInfo.getExt()) != null) {
                    ext2.put("conType", "0");
                }
                if (C1748690vUu.LIZ(conversation.getConversationId()) && conversation.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation) && ConversationExtKt.LLILL(conversation)) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(EmptyList);
        List listLJIILLIIL2 = C1723450uqC.LIZ().LJIILLIIL(0L, C568800MCl.LIZLLL(), 2, i);
        if (listLJIILLIIL2 != null) {
            EmptyList2 = new ArrayList();
            for (Object obj2 : listLJIILLIIL2) {
                Conversation conversation2 = (Conversation) obj2;
                ConversationCoreInfo coreInfo2 = conversation2.getCoreInfo();
                if (coreInfo2 != null && (ext = coreInfo2.getExt()) != null) {
                    ext.put("conType", ProfileManager.VERSION);
                }
                if (C1748690vUu.LIZ(conversation2.getConversationId()) && conversation2.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation2) && !ConversationExtKt.LLILL(conversation2)) {
                    EmptyList2.add(obj2);
                }
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(EmptyList2);
        C1723450uqC.LIZ().LJIIL(new int[]{IMEnum.ConversationType.SINGLE_CHAT}, Long.MAX_VALUE, i, false, new InterfaceC20414914ng() { // from class: X.0Fcw
            @Override // X.InterfaceC20414914ng
            public final void LIZ(List list, boolean z, long j) {
                Map<String, String> ext3;
                String str;
                UrlModel avatarThumb;
                List<String> urlList;
                Map<String, String> ext4;
                Intrinsics.checkNotNull(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Conversation conversation3 = (Conversation) it.next();
                    ConversationCoreInfo coreInfo3 = conversation3.getCoreInfo();
                    if (coreInfo3 != null && (ext4 = coreInfo3.getExt()) != null) {
                        ext4.put("conType", "2");
                    }
                    long jLJ = C1754620veT.LJ(conversation3.getConversationId());
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "getOwnerGroupsList";
                    String strLIZ = null;
                    IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    ConversationCoreInfo coreInfo4 = conversation3.getCoreInfo();
                    if (coreInfo4 != null && (ext3 = coreInfo4.getExt()) != null) {
                        if (iMUserLJIILJJIL == null || (avatarThumb = iMUserLJIILJJIL.getAvatarThumb()) == null || (urlList = avatarThumb.getUrlList()) == null || (str = urlList.get(0)) == null) {
                            str = "";
                        }
                        ext3.put("a:ab_avatar", str);
                    }
                    conversation3.setMemberCount(0);
                    ConversationCoreInfo coreInfo5 = conversation3.getCoreInfo();
                    if (coreInfo5 != null) {
                        if (iMUserLJIILJJIL != null) {
                            Lazy lazy = IMSecurityUtils.LIZ;
                            strLIZ = IMSecurityUtils.LIZ(iMUserLJIILJJIL);
                        }
                        coreInfo5.setName(strLIZ);
                    }
                }
                arrayList.addAll(list);
                Function1<List<? extends IMConversation>, Unit> function12 = function1;
                List<Conversation> list2 = arrayList;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(C1748510vUc.LIZ((Conversation) it2.next()));
                }
                function12.invoke(arrayList2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJJLI(List<String> list, List<String> list2, Function1<? super String, Unit> function1) {
        IMShareMediaHelper.LIZ(list, list2, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJLL(SimpleDraweeView simpleDraweeView, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(simpleDraweeView, "simpleDraweeView");
        C1082670eAg.LIZ.getClass();
        C1082670eAg.LIZIZ(simpleDraweeView, bool, bool2);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJ(Context context, User user, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        C1754270vdu.LIZIZ().LJLLI(context, IMUser.Companion.fromUser(user), str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJLIIIIJ(Context context, String msg, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CreateGroupShareUtil.LIZ.getClass();
        CreateGroupShareUtil.LIZIZ(context, msg, list);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LJJZZI(C1848030y58 params, IMContact receiver, MentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1 mentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1733320v67.LIZ(receiver, params.LIZIZ.getEditTextStr(), params, mentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LLII(Aweme aweme, String replyText, Map map) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(replyText, "replyText");
        IMUser iMUserLIZJ = C1733320v67.LIZJ(aweme);
        if (iMUserLIZJ != null) {
            C1744080vNT.LJI(aweme, iMUserLIZJ, LinkScene.FAST_CHAT);
            return C1733320v67.LIZIZ(iMUserLIZJ, aweme, replyText, map);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final boolean LJJIJIIJIL(Context context, String str, C1848030y58 params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(null)) {
            UIUtils.displayToast(context, R.string.__res_0x7f113b90);
            return false;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = null;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ImShareService-showAwemeImReplyPanel";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS259S0300000_36(context, params, (IImShareCallback) null, 15));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJIIZ(Context context, C1401530mSy params, SharePanelToShareImageService.AnonymousClass2 anonymousClass2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = C1750830vYM.LIZ;
        SharePackage sharePackageLIZ = C1750830vYM.LIZ(params);
        if (sharePackageLIZ == null) {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("");
            builder.getClass();
            anonymousClass2.onShareFailedWithUser(new SharePackage(builder), CollectionsKt__CollectionsKt.emptyList(), null);
            return;
        }
        ArrayList<String> eventTrackSourceList = sharePackageLIZ.getEventTrackSourceList();
        List<String> listEmptyList = params.LIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        eventTrackSourceList.addAll(listEmptyList);
        String str = (String) ((LinkedHashMap) params.LJFF).get("previous_page");
        if (str == null) {
            str = "";
        }
        IImShareServiceKt.LIZIZ(sharePackageLIZ, "previous_page", str);
        String str2 = (String) ((LinkedHashMap) params.LJFF).get("previous_page");
        if (str2 == null) {
            str2 = "";
        }
        IImShareServiceKt.LIZJ(sharePackageLIZ, "previous_page", str2);
        FragmentActivity fragmentActivityLIZIZ = C1837460xo5.LIZIZ(context);
        if (fragmentActivityLIZIZ == null) {
            return;
        }
        IIMContactSelectPanelService contactSelectPanelService = IMInternalProxy.get().getContactSelectPanelService();
        ContactParams.Builder builder2 = new ContactParams.Builder();
        InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
        C1838280xpP c1838280xpP = new C1838280xpP();
        c1838280xpP.LJ = UUID.randomUUID().toString();
        CreateGroupParams createGroupParamsLIZ = c1838280xpP.LIZ();
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        builder2.LIZ.LJIIIIZZ = new EntranceParams(CollectionsKt__CollectionsJVMKt.listOf(C1838960xqV.LIZIZ(interfaceC1838950xqUCreate, createGroupParamsLIZ, null, chatEnterParams, false, null, 26)), null, false, 6, null);
        SearchParams.Builder builder3 = new SearchParams.Builder();
        builder3.searchHeightType(SearchHeightType.SHORT);
        builder3.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqq
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, this, 5)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((SearchShareManager$showShareSearchPanel$1$2$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.SearchShareManager$showShareSearchPanel$1$2$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 27)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.SearchShareManager$showShareSearchPanel$1$2$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 76), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.SearchShareManager$showShareSearchPanel$1$2$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 76));
            }
        };
        builder2.LIZ.LJI = builder3.build();
        ListParams.Builder builder4 = new ListParams.Builder();
        builder4.showType(ShowType.SHORT);
        builder4.chooseMode(new ChooseMode.Button("分享"));
        builder4.chatIconLocation("im_share");
        builder4.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder4.contactListConfig(ShareConfigRepo.LJ());
        builder2.LIZIZ(builder4.build());
        ContactParams contactParams = builder2.LIZ;
        contactParams.LJIIZILJ = sharePackageLIZ;
        contactParams.LJIJ = anonymousClass2;
        builder2.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "")));
        contactSelectPanelService.startContactSelectPanel(fragmentActivityLIZIZ, builder2.build());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJJZI(IMConversation imConversation, TextView nameTv, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(imConversation, "imConversation");
        Intrinsics.checkNotNullParameter(nameTv, "nameTv");
        C1082670eAg.LIZ.LIZ(imConversation, nameTv, z, bool, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLJJLL(final FragmentActivity activity, final C1848030y58 params, String conversationId, final IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1723450uqC.LIZ().LJIIIIZZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0xyv
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String checkMsg;
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailure");
                if (iMError != null) {
                    checkMsg = iMError.getCheckMsg();
                } else {
                    checkMsg = null;
                }
                sb.append(checkMsg);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                IMContact iMContactLIZLLL;
                Conversation conversation2 = conversation;
                if (conversation2 != null && (iMContactLIZLLL = C1841960xvL.LIZLLL(conversation2)) != null) {
                    this.a.LJJLIIIJILLIZJL(activity, params, iMContactLIZLLL, iImShareCallback);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void shareWithCallBack(SharePackage sharePackage, List<IMContact> contactList, IImShareCallback callback, ITipParams iTipParams) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1845760y1T.LJFF(contactList, null, sharePackage, null, callback, iTipParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJIJ(Context context, final IMContact iMContact, final SharePackage sharePackage, final Callback<Boolean> callback) {
        if (iMContact != null) {
            C1744080vNT.LIZ(iMContact, C1748520vUd.LIZLLL(iMContact), LinkScene.OUT_SHARE);
            C1744080vNT.LJI(iMContact, sharePackage, LinkScene.OUT_SHARE);
        }
        if (sharePackage != null) {
            if (callback != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("share callback:");
                sb.append(callback.getClass().getName());
                IMLog.i(StringBuilderCache.release(sb));
            }
            new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0xyy
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    SharePackage sharePackage2 = sharePackage;
                    IMContact iMContact2 = iMContact;
                    Callback callback2 = callback;
                    if (sharePackage2 != null && sharePackage2.getExtras() != null) {
                        sharePackage2.getExtras().getString("process_id", null);
                    }
                    C1845760y1T.LJ(Collections.singletonList(iMContact2), null, sharePackage2, null);
                    if (callback2 != null) {
                        callback2.run(Boolean.TRUE);
                    }
                }
            }).sendMsg();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJLIIIJILLIZJL(FragmentActivity activity, C1848030y58 params, IMContact receiver, IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Lazy lazy = IMFastReplyEnterHalfChatExp.LIZ;
        if (IMFastReplyEnterHalfChatExp.LIZ(params.LIZLLL.LIZ)) {
            C1754270vdu.LIZIZ().LJJIFFI(activity, receiver, params, iImShareCallback);
            return;
        }
        String strLIZLLL = C1748520vUd.LIZLLL(receiver);
        if (strLIZLLL != null) {
            C1744080vNT.LIZ(receiver, strLIZLLL, LinkScene.FAST_CHAT);
        }
        PlatformAbility.LIZIZ.getInnerPush().LJIIIIZZ(activity, receiver, params, iImShareCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJJ(int i, int i2, Map<String, ? extends Object> map, InterfaceC967530bAy callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IIMBulletApi.LIZ.getClass();
        IIMBulletApi.Companion.LIZIZ.getValue().fetchBulletContent(new C967160bAN(i, i2, map)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS907S0100000_23(callback, 421), 69), new AConsumerS123S0100000_36((Function1) new ALambdaS907S0100000_23(callback, 422), 69));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJJLL(IMContact iMContact, String str, String str2, String str3) {
        String displayName;
        String singleId;
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panelSource=");
        sb.append(str);
        sb.append("; scene=");
        sb.append(str2);
        sb.append("; contact=(");
        if (iMContact != null) {
            displayName = iMContact.getDisplayName();
        } else {
            displayName = null;
        }
        sb.append(displayName);
        sb.append(", ");
        if (iMContact != null) {
            singleId = iMContact.getSingleId();
        } else {
            singleId = null;
        }
        sb.append(singleId);
        sb.append("); logMsg=");
        sb.append(str3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLLI(View view, boolean z, Boolean bool, Integer num) throws Resources.NotFoundException {
        Context contextLIZJ;
        int iRoundToInt;
        BitmapDrawable bitmapDrawable;
        boolean z2;
        C1082670eAg.LIZ.getClass();
        if (view != null && ((Boolean) ImSharePanelPostscriptBtnShowAirplaneExp.LIZ.getValue()).booleanValue() && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            if (z) {
                float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
                if (bigFontScale == 1.15f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else if (bigFontScale == 1.3f) {
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            boolean z3 = view instanceof MaterialButton;
            Drawable drawable = null;
            int iIntValue = R.drawable.__res_0x7f082aac;
            if (z3) {
                MaterialButton materialButton = (MaterialButton) view;
                Resources resources = contextLIZJ.getResources();
                if (resources != null) {
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    drawable = resources.getDrawable(iIntValue);
                }
                materialButton.setIcon(drawable);
                materialButton.setIconSize(iRoundToInt);
                materialButton.setIconTintResource(R.color.ConstTextInverse);
                return;
            }
            if (view instanceof TextView) {
                Resources resources2 = contextLIZJ.getResources();
                if (num != null) {
                    iIntValue = num.intValue();
                }
                Drawable drawable2 = ResourcesCompat.getDrawable(resources2, iIntValue, null);
                if (drawable2 == null) {
                    return;
                }
                Resources resources3 = contextLIZJ.getResources();
                Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                if ((drawable2 instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable2) != null) {
                    drawable2 = new BitmapDrawable(resources3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDrawable.getBitmap(), iRoundToInt, iRoundToInt, true));
                }
                Drawable drawableTintDrawable = DrawableDslKt.tintDrawable(-1, drawable2);
                if (drawableTintDrawable == null) {
                    return;
                }
                drawableTintDrawable.setBounds(0, 0, iRoundToInt, iRoundToInt);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("  ");
                TextView textView = (TextView) view;
                sb.append((Object) textView.getText());
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawableTintDrawable, 2), 0, 1, 33);
                textView.setText(spannableString);
                return;
            }
            IMLog2.LJIIJ(IMModuleTag.SHARE_PANEL, "show airplane btn error, button type is ".concat(view.getClass().getSimpleName()), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJLJ(Context context, List<? extends IMContact> contacts, ITipParams iTipParams, Bundle bundle, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        C1845850y1c.LIZJ(context, bundle, iTipParams, sharePackage, contacts, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJLJJL(FragmentActivity activity, C1848030y58 params, UnreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2 unreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            UIUtils.displayToast(activity, R.string.__res_0x7f113b90);
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ImShareService-showAwemeImReplyPanel";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS257S0300000_34(activity, params, unreadShareIMReplyPresenter$showImAwemeReplyPanel$1$1$2, 30));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 LLFII(FragmentActivity context, View rootView, Window window, final Function1 opened, final Function0 closed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(opened, "opened");
        Intrinsics.checkNotNullParameter(closed, "closed");
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = new ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(context, rootView, window, null);
        viewTreeObserverOnGlobalLayoutListenerC1216860hf7.r = new InterfaceC1216840hf5() { // from class: X.0JZB
            @Override // X.InterfaceC1216840hf5
            public final void onClosed() {
                closed.invoke();
            }

            @Override // X.InterfaceC1216840hf5
            public final void onOpened(int i) {
                opened.invoke(Integer.valueOf(i));
            }
        };
        return viewTreeObserverOnGlobalLayoutListenerC1216860hf7;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void shareMediaCallBack(String path, int i, List<IMContact> contactList, IImShareCallback callback, ITipParams iTipParams, Map<String, String> eventMap) {
        SharePackage sharePackageLIZ;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        if (i != 0) {
            if (i == 1) {
                sharePackageLIZ = LocalVideoSharePackage.a.LIZ(path);
                sharePackageLIZ.getExtras().putBoolean("key_no_read_external_storage", true);
            } else {
                return;
            }
        } else {
            sharePackageLIZ = ImageSharePackage.a.LIZ(path, "", "");
            sharePackageLIZ.getExtras().putBoolean("key_no_read_external_storage", true);
        }
        IImShareServiceKt.appendSendMsgParams(sharePackageLIZ, eventMap);
        IImShareServiceKt.appendSendMsgResponseParams(sharePackageLIZ, eventMap);
        if (eventMap.containsKey("enter_from")) {
            sharePackageLIZ.getExtras().putString("enter_from", eventMap.get("enter_from"));
        }
        shareWithCallBack(sharePackageLIZ, contactList, callback, iTipParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LLFZ(ImageView imageView, int i, int i2, int i3, int i4, int i5, Integer num) {
        int iIntValue;
        BitmapDrawable bitmapDrawable;
        C1082670eAg.LIZ.getClass();
        if (imageView != null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (TiktokSkinHelper.isNightMode()) {
                i4 = i5;
            }
            Resources resources = contextLIZJ.getResources();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.drawable.im_share_ic_s_s_magnifier;
            }
            Drawable drawableTintDrawable = null;
            Drawable drawable = ResourcesCompat.getDrawable(resources, iIntValue, null);
            if (drawable != null) {
                Resources resources2 = contextLIZJ.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                int i6 = (int) (i * 0.6d);
                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null) {
                    drawable = new BitmapDrawable(resources2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDrawable.getBitmap(), i6, i6, true));
                }
                drawableTintDrawable = DrawableDslKt.tintDrawable(i4, drawable);
            }
            if (TiktokSkinHelper.isNightMode()) {
                i2 = i3;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i2);
            gradientDrawable.setSize(i, i);
            gradientDrawable.setShape(1);
            imageView.setBackground(gradientDrawable);
            imageView.setImageDrawable(drawableTintDrawable);
            imageView.getLayoutParams().width = i;
            imageView.getLayoutParams().height = i;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImShareService
    public final void LJJJJIZL(Activity activity, String str, String str2, String clickFrom, String mediaType, boolean z, boolean z2, String str3, Function1 callback, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = bundle.getInt("inviteRecentMaxCount");
        if (str2 == null) {
            Conversation conversationLIZJ = C1838770xqC.LIZJ(str);
            if (conversationLIZJ != null && conversationLIZJ.isMember()) {
                if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLIZJ)) {
                    C1745020vOz.LJII(activity, R.string.__res_0x7f1140b1, 0, 12);
                    return;
                }
                if (conversationLIZJ.isDissolved()) {
                    C1745020vOz.LJII(activity, R.string.__res_0x7f114133, 0, 12);
                    return;
                }
                int memberCount = conversationLIZJ.getMemberCount();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getXrtcAwemeService().LJJJJL();
                if (memberCount <= 1) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putAll(bundle);
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(27, null);
                EnterRelationParams enterRelationParams = builderLIZ.LIZ;
                enterRelationParams.A = str;
                enterRelationParams.Z = true;
                enterRelationParams.D = 231;
                platformAbility.getXrtcAwemeService().LJJIZ();
                builderLIZ.LIZIZ(2, "voip_invite_panel_type");
                builderLIZ.LIZIZ(clickFrom, "click_from");
                builderLIZ.LIZIZ(Boolean.valueOf(z), "feed_voip_share_is_open");
                builderLIZ.LIZIZ(Integer.valueOf(i), "voip_invite_recent_max_count");
                builderLIZ.LIZIZ(Boolean.valueOf(z2), "auto_select_online_member");
                builderLIZ.LIZIZ(str3, "sticky_user_sec_uid");
                builderLIZ.LIZ(bundle2);
                C1839330xr6.LIZ(activity, builderLIZ.LIZ);
                C1854550yFe.LLIIIZ(mediaType);
                return;
            }
            C1745020vOz.LJII(activity, R.string.__res_0x7f11488a, 0, 12);
            return;
        }
        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
        if (!platformAbility2.getAccount().isLogin()) {
            C1840210xsW.LIZ(activity);
            return;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean("relation_select_show_bottom_sheet", true);
        bundle3.putBoolean("auto_select_online_member", z2);
        bundle3.putInt("key_member_list_type", 27);
        bundle3.putInt("voip_invite_recent_max_count", i);
        platformAbility2.getXrtcAwemeService().LJJJLIIL();
        bundle3.putInt("voip_invite_panel_type", 1);
        bundle3.putString("sticky_user_sec_uid", str3);
        if (clickFrom.length() > 0) {
            bundle3.putString("click_from", clickFrom);
        }
        if (str != null && str.length() != 0) {
            bundle3.putString("session_id", str);
        }
        if (str2.length() != 0) {
            bundle3.putString("calling_id", str2);
        }
        bundle3.putAll(bundle);
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ2 = EnterRelationParams.Companion.LIZ(27, null);
        EnterRelationParams enterRelationParams2 = builderLIZ2.LIZ;
        enterRelationParams2.f10894Y = 0;
        enterRelationParams2.Z = true;
        builderLIZ2.LIZ(bundle3);
        builderLIZ2.LIZIZ(clickFrom, "click_from");
        EnterRelationParams enterRelationParams3 = builderLIZ2.LIZ;
        enterRelationParams3.D = 231;
        enterRelationParams3.A = str;
        RelationSelectActivity.Z3(activity, enterRelationParams3);
        callback.invoke(Boolean.TRUE);
    }
}
