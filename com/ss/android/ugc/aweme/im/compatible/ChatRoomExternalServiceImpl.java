package com.ss.android.ugc.aweme.im.compatible;

import O.O;
import X.ActivityC1738430vEM;
import X.C038P;
import X.C0LKR;
import X.C1072840dup;
import X.C1297220jkj;
import X.C13332053n;
import X.C15IB;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1731730v3Y;
import X.C1732790v5G;
import X.C1736950vBy;
import X.C1737120vCF;
import X.C1737140vCH;
import X.C1737150vCI;
import X.C1738890vF6;
import X.C1744080vNT;
import X.C1745010vOy;
import X.C1746440vRH;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C20433714qi;
import X.C522410KUa;
import X.C553360LgJ;
import X.C568800MCl;
import X.C576710Mcs;
import X.C579310Mh4;
import X.C710302jC;
import X.InterfaceC1703210uJY;
import X.InterfaceC1737580vCz;
import X.InterfaceC1738540vEX;
import X.InterfaceC1754870ves;
import Y.AObjectS126S0000000_34;
import Y.AObjectS22S0000000_13;
import Y.AObjectS324S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.PushEnterChatStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.emojiupload.colect.CollectToEmojiHelper;
import com.ss.android.ugc.aweme.im.enter.ChatRoomEnterAction;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestUnReadFeedExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCacheCleanSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMShowPushGuideSetting;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.im.service.sub.xrtc.XrInteractiveProviderImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.ImDiggOperater;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes29.dex */
public class ChatRoomExternalServiceImpl implements IChatRoomExternalService {
    public static volatile ChatRoomExternalServiceImpl LIZ;

    public static ChatRoomExternalServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (ChatRoomExternalServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ChatRoomExternalServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final int LJIJJ() {
        return Constants.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJIILJJIL() {
        return XEmojiBiz.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final XrInteractiveProviderImpl LJIILIIL() {
        return XrInteractiveProviderImpl.LIZIZ.getValue();
    }

    public static IChatRoomExternalService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChatRoomExternalService.class, false);
        if (serviceFromMap != null) {
            return (IChatRoomExternalService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final String LIZ() {
        SessionInfo sessionInfoLJIJI;
        if (LJIILLIIL() && (sessionInfoLJIJI = LJIJI(ActivityStack.getTopActivity())) != null) {
            return sessionInfoLJIJI.getConversationId();
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final C13332053n LJIIJJI() {
        IMShowPushGuideSetting.LIZ.getClass();
        return ((C15IB) IMShowPushGuideSetting.LIZJ.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final File LJIJ() {
        if (((Number) ImCacheCleanSetting.LIZ.getValue()).intValue() == 1) {
            return new File(O.C(C1900090zR6.LJIILIIL().toString(), "/im/"));
        }
        if (ABImDiskOptimize.LIZIZ) {
            return C1745010vOy.LIZIZ();
        }
        return C1745010vOy.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJIILLIIL() {
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof ChatRoomActivity) && !topActivity.isFinishing()) {
            return true;
        }
        if (topActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
            if (fragmentFindFragmentByTag != null) {
                if (fragmentFindFragmentByTag instanceof HalfChatDialogFragment) {
                    DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                    if (dialogFragment.getDialog() != null && dialogFragment.getDialog().isShowing()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag("chat_room_fragment");
            if (fragmentFindFragmentByTag2 instanceof RipsChatRoomFragment) {
                return fragmentFindFragmentByTag2.isVisible();
            }
            if (fragmentFindFragmentByTag2 == null) {
                Fragment fragmentLJZI = C1754270vdu.LIZIZ().LJZI(supportFragmentManager);
                if (fragmentLJZI instanceof RipsChatRoomFragment) {
                    return fragmentLJZI.isVisible();
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJJ() {
        File fileLIZJ;
        if (((Number) ImCacheCleanSetting.LIZ.getValue()).intValue() == 1) {
            File file = new File(O.C(C1900090zR6.LJIILIIL().toString(), "/im/"));
            if (!file.exists()) {
                return false;
            }
            FileHelper.LJIJ(file);
            return true;
        }
        C1746440vRH.LJ();
        if (ABImDiskOptimize.LIZIZ) {
            fileLIZJ = C1745010vOy.LIZIZ();
        } else {
            fileLIZJ = C1745010vOy.LIZJ();
        }
        if (!fileLIZJ.exists()) {
            return false;
        }
        FileHelper.LJIJ(fileLIZJ);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final EnterChatParamsV2 LJIIIZ(Uri uri) {
        return ChatRoomEnterAction.convertV2(uri);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean isAwemeValidInIM(Aweme aweme) {
        C1732790v5G.LIZ.getClass();
        if (C1732790v5G.LJI(aweme) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJFF(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("chat_room_fragment");
            if (fragmentFindFragmentByTag != null) {
                if (fragmentFindFragmentByTag instanceof RipsChatRoomFragment) {
                    return ((RipsChatRoomFragment) fragmentFindFragmentByTag).N4();
                }
                return false;
            }
            InterfaceC1754870ves interfaceC1754870vesLLILZ = C1754270vdu.LIZIZ().LLILZ(supportFragmentManager);
            if (interfaceC1754870vesLLILZ != null) {
                return interfaceC1754870vesLLILZ.handleBackPress();
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJII(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        if (fragmentActivity == null || fragmentActivity.isDestroyed() || fragmentActivity.isFinishing() || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return false;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("half_chat_dialog_fragment");
        if (!(fragmentFindFragmentByTag instanceof HalfChatDialogFragment) || !fragmentFindFragmentByTag.isVisible()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void LJIIL(AppCompatActivity appCompatActivity) {
        FragmentManager supportFragmentManager;
        if (appCompatActivity == null || appCompatActivity.isDestroyed() || appCompatActivity.isFinishing() || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("half_chat_dialog_fragment");
        if ((fragmentFindFragmentByTag instanceof HalfChatDialogFragment) && fragmentFindFragmentByTag.isVisible()) {
            ((HalfChatDialogFragment) fragmentFindFragmentByTag).finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final SessionInfo LJIJI(Activity activity) {
        SessionInfo sessionInfo;
        InterfaceC1738540vEX backPressOwner;
        if (activity instanceof ChatRoomActivity) {
            SessionInfo sessionInfo2 = ((ActivityC1738430vEM) activity).f;
            if (sessionInfo2 != null) {
                return sessionInfo2;
            }
            return null;
        }
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
            if ((fragmentFindFragmentByTag instanceof HalfChatDialogFragment) && (backPressOwner = ((HalfChatDialogFragment) fragmentFindFragmentByTag).getBackPressOwner()) != null) {
                return backPressOwner.u8();
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (fragmentFindFragmentByTag == null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("chat_room_fragment")) == null) {
                fragmentFindFragmentByTag = C1754270vdu.LIZIZ().LJZI(supportFragmentManager);
            }
            if ((fragmentFindFragmentByTag instanceof RipsChatRoomFragment) && (sessionInfo = ((RipsChatRoomFragment) fragmentFindFragmentByTag).getSessionInfo()) != null) {
                return sessionInfo;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJIIJ(Aweme aweme) {
        boolean zBooleanValue;
        Set<String> set = CollectToEmojiHelper.LJI;
        if (aweme != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getSecurityCompliance().isGuestMode() && !platformAbility.getSecurityCompliance().isTeenModeON()) {
                Boolean boolNeedDownloadAction = platformAbility.getShare().needDownloadAction(aweme, "");
                if (boolNeedDownloadAction != null) {
                    zBooleanValue = boolNeedDownloadAction.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    IMLog iMLog = IMLog.LIZ;
                } else {
                    if (!C1737140vCH.LIZ(aweme)) {
                        IMLog iMLog2 = IMLog.LIZ;
                        return false;
                    }
                    List<TextExtraStruct> textExtra = aweme.getTextExtra();
                    if (textExtra != null && !textExtra.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = textExtra.iterator();
                        while (it.hasNext()) {
                            String hashTagName = ((TextExtraStruct) it.next()).getHashTagName();
                            if (hashTagName != null) {
                                arrayList.add(hashTagName);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            String str = (String) next;
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "表情", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "斗图", false, 2, (Object) null)) {
                                if (next != null) {
                                    return C1748690vUu.LIZIZ(PlatformAbility.LIZIZ.getPhotos().filterImageClips(aweme));
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final IIMAwemeIdProvider.ImDiggInfo unwrapAidIfNecessary(String aid) throws NumberFormatException {
        boolean z = ImDiggOperater.LIZ;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!ImDiggOperater.LIZ || !StringsKt__StringsJVMKt.startsWith$default(aid, "20220926,", false, 2, null)) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) aid, new String[]{com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        String str = (String) listSplit$default.get(0);
        int i = Integer.parseInt((String) listSplit$default.get(1));
        String str2 = (String) listSplit$default.get(2);
        if (i == IIMAwemeIdProvider.DiggScene.SHARE_FEED.ordinal()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(Scene.SCENE_SERVICE, "share_feed");
            jsonObject.addProperty("share_uid", Long.valueOf(Long.parseLong((String) listSplit$default.get(3))));
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new IIMAwemeIdProvider.ImDiggInfo(str2, str, string);
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(Scene.SCENE_SERVICE, "im");
        jsonObject2.addProperty("msg_id", Long.valueOf(Long.parseLong((String) listSplit$default.get(3))));
        jsonObject2.addProperty("conv_id", Long.valueOf(Long.parseLong((String) listSplit$default.get(4))));
        String string2 = jsonObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new IIMAwemeIdProvider.ImDiggInfo(str2, str, string2);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void appendDiggInfo(Aweme aweme, String str) {
        ImDiggOperater.LIZJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void appendDiggInfo(Aweme aweme, C1731730v3Y c1731730v3Y) {
        ImDiggOperater.LIZIZ(aweme, c1731730v3Y);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void LIZLLL(final Activity activity, final Map map) {
        int i = C553360LgJ.LIZ;
        PhotoPermissionChecker.newInstance().LIZIZ(activity, "bpea-im_open_album", new Callback<Boolean>() { // from class: X.0LgM
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Boolean bool) {
                if (bool.booleanValue()) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getAvTools().LJIIZILJ()) {
                        C553360LgJ.LIZ(activity, map);
                        return;
                    }
                    InterfaceC1745160vPD avTools = platformAbility.getAvTools();
                    final Activity activity2 = activity;
                    final Map map2 = map;
                    avTools.LJIIIZ(true, activity2, new Function1() { // from class: X.0LgN
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            C553360LgJ.LIZ(activity2, map2);
                            return Unit.INSTANCE;
                        }
                    }, new AObjectS22S0000000_13(2));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void openAlbum(final Activity activity, final String str) {
        int i = C553360LgJ.LIZ;
        PhotoPermissionChecker.newInstance().LIZIZ(activity, "bpea-im_open_album", new Callback<Boolean>() { // from class: X.0LgL
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Boolean bool) {
                if (bool.booleanValue()) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getAvTools().LJIIZILJ()) {
                        if ("from_life_service".equals(str)) {
                            C553360LgJ.LIZIZ(activity);
                            return;
                        } else {
                            C553360LgJ.LIZ(activity, null);
                            return;
                        }
                    }
                    InterfaceC1745160vPD avTools = platformAbility.getAvTools();
                    final Activity activity2 = activity;
                    final String str2 = str;
                    avTools.LJIIIZ(true, activity2, new Function1() { // from class: X.0LgK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String str3 = str2;
                            Activity activity3 = activity2;
                            if ("from_life_service".equals(str3)) {
                                C553360LgJ.LIZIZ(activity3);
                            } else {
                                C553360LgJ.LIZ(activity3, null);
                            }
                            return Unit.INSTANCE;
                        }
                    }, new AObjectS22S0000000_13(1));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final IIMAwemeIdProvider.ImDiggInfo getImDiggInfoFromAweme(Aweme aweme, String str) {
        String aid;
        IMShareRecordStruct iMShareRecordStruct;
        Long lValueOf;
        Long lValueOf2;
        List<IMShareRecordStruct> list;
        boolean z = ImDiggOperater.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!ImDiggOperater.LIZ) {
            return null;
        }
        if (AbTestUnReadFeedExp.LIZ.LIZ(aweme, str)) {
            IMShareStruct iMShareStruct = aweme.imShare;
            if (iMShareStruct != null && (list = iMShareStruct.shareRecords) != null) {
                iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            } else {
                iMShareRecordStruct = null;
            }
            String aid2 = aweme.getAid();
            if (iMShareRecordStruct != null) {
                lValueOf = Long.valueOf(iMShareRecordStruct.messageId);
                lValueOf2 = Long.valueOf(iMShareRecordStruct.convShortId);
            } else {
                lValueOf = null;
                lValueOf2 = null;
            }
            if (aid2 != null && aid2.length() != 0 && lValueOf != null && lValueOf2 != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(Scene.SCENE_SERVICE, "im");
                jsonObject.addProperty("msg_id", lValueOf);
                jsonObject.addProperty("conv_id", lValueOf2);
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new IIMAwemeIdProvider.ImDiggInfo(aid2, "20220926", string);
            }
        }
        Object otherParam = aweme.getOtherParam("key_im_digg_info");
        boolean z2 = otherParam instanceof C1737120vCF;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z2), "is_legal");
        C1866710yZG.LJFF("rd_digg_share_class_type_legal", c1849320y7D.builder());
        if (!z2) {
            return null;
        }
        C1737120vCF c1737120vCF = (C1737120vCF) otherParam;
        if (!Intrinsics.areEqual("20220926", c1737120vCF.LIZIZ) || (aid = aweme.getAid()) == null || aid.length() == 0) {
            return null;
        }
        if (c1737120vCF.LIZ == IIMAwemeIdProvider.DiggScene.SHARE_FEED) {
            String str2 = c1737120vCF.LJ;
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(Scene.SCENE_SERVICE, "share_feed");
            jsonObject2.addProperty("share_uid", Long.valueOf(C522410KUa.LJ(str2)));
            String string2 = jsonObject2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new IIMAwemeIdProvider.ImDiggInfo(aid, "20220926", string2);
        }
        String str3 = c1737120vCF.LIZJ;
        String str4 = c1737120vCF.LIZLLL;
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty(Scene.SCENE_SERVICE, "im");
        jsonObject3.addProperty("msg_id", Long.valueOf(C522410KUa.LJ(str3)));
        jsonObject3.addProperty("conv_id", Long.valueOf(C522410KUa.LJ(str4)));
        String string3 = jsonObject3.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return new IIMAwemeIdProvider.ImDiggInfo(aid, "20220926", string3);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final String wrapAidIfNecessary(Aweme aweme, String str) {
        IMShareRecordStruct iMShareRecordStruct;
        String string;
        List<IMShareRecordStruct> list;
        boolean z = ImDiggOperater.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!ImDiggOperater.LIZ) {
            return aweme.getAid();
        }
        if (AbTestUnReadFeedExp.LIZ.LIZ(aweme, str)) {
            IMShareStruct iMShareStruct = aweme.imShare;
            String string2 = null;
            if (iMShareStruct != null && (list = iMShareStruct.shareRecords) != null) {
                iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            } else {
                iMShareRecordStruct = null;
            }
            String aid = aweme.getAid();
            if (iMShareRecordStruct != null) {
                string = Long.valueOf(iMShareRecordStruct.messageId).toString();
                string2 = Long.valueOf(iMShareRecordStruct.convShortId).toString();
            } else {
                string = null;
            }
            if (aid != null && aid.length() != 0 && string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                return ImDiggOperater.LIZ(aid, string, string2);
            }
        }
        Object otherParam = aweme.getOtherParam("key_im_digg_info");
        boolean z2 = otherParam instanceof C1737120vCF;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z2), "is_legal");
        C1866710yZG.LJFF("rd_digg_share_class_type_legal", c1849320y7D.builder());
        if (z2) {
            C1737120vCF c1737120vCF = (C1737120vCF) otherParam;
            if (Intrinsics.areEqual("20220926", c1737120vCF.LIZIZ)) {
                String aid2 = aweme.getAid();
                if (aid2 == null || aid2.length() == 0) {
                    return aid2;
                }
                IIMAwemeIdProvider.DiggScene diggScene = c1737120vCF.LIZ;
                IIMAwemeIdProvider.DiggScene diggScene2 = IIMAwemeIdProvider.DiggScene.SHARE_FEED;
                if (diggScene == diggScene2) {
                    return O.C("20220926,", Integer.valueOf(diggScene2.ordinal()), com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP, aid2, com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP, c1737120vCF.LJ);
                }
                return ImDiggOperater.LIZ(aid2, c1737120vCF.LIZJ, c1737120vCF.LIZLLL);
            }
        }
        return aweme.getAid();
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final Pair<Integer, Integer> LJIILL(int i, int i2, int i3) {
        return C576710Mcs.LIZ(i, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJIL(Activity activity, int i, Intent intent) {
        IMContact iMContactLLLF;
        C579310Mh4.LIZJ().getClass();
        if (C1736950vBy.LJI(activity, false, true) || i != 7 || intent == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra("conversation_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            HashMap map = new HashMap();
            map.put("enter_method", "im_shoot");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stringExtra);
            sb.append("_camera");
            C1744080vNT.LJIIIZ(intent, StringBuilderCache.release(sb), LinkScene.UPLOAD);
            C1738890vF6.LIZLLL(stringExtra, intent, null, "im_shoot_upload", null, map, map);
            if (intent.getBooleanExtra("is_need_share_complete", false)) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(stringExtra);
                if (conversationLJII == null) {
                    return false;
                }
                if (conversationLJII.isSingleChat()) {
                    iMContactLLLF = ConversationExtKt.LJIJJLI(conversationLJII, "handlerIMonActivityResult");
                } else {
                    iMContactLLLF = ConversationExtKt.LLLF(conversationLJII);
                }
                EventBusWrapper.post(new ShareCompleteEvent(iMContactLLLF, false, intent.getStringExtra("item_type"), intent.getStringExtra("enter_from"), intent.getStringExtra("aid")));
                String stringExtra2 = intent.getStringExtra("aid");
                String stringExtra3 = intent.getStringExtra("reply_user_uid");
                String stringExtra4 = intent.getStringExtra("reply_comment_id");
                if (!TextUtils.isEmpty(stringExtra2) && !TextUtils.isEmpty(stringExtra3)) {
                    EventBusWrapper.post(new C1072840dup(stringExtra2, stringExtra3, stringExtra4));
                }
            }
            activity.overridePendingTransition(0, 0);
            if (intent.getBooleanExtra("finish_activity", true)) {
                activity.finish();
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void LJIIIIZZ(Context context, Aweme aweme, String str, String str2) {
        new CollectToEmojiHelper().LIZLLL(context, aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void LIZJ(Context context, final EnterChatParamsV2 enterChatParamsV2, final String str, final String str2, final String str3, final C038P c038p) {
        if (!C710302jC.LIZIZ()) {
            C1848800y6N.LJJIZ(C710302jC.LIZ(), "startChatByConvIdForFTF()");
        }
        ChatRoomEnterAction.officiallyRealStartChatV2(context, enterChatParamsV2, new AObjectS324S0100000_34(new Callback() { // from class: X.0uvq
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                Map<String, C1726920uvn> mapLIZ;
                String str4 = str;
                String str5 = str3;
                EnterChatParamsV2 enterChatParamsV22 = enterChatParamsV2;
                String str6 = str2;
                Callback callback = c038p;
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && !TextUtils.isEmpty(str4)) {
                    String conversationId = enterChatParamsV22.getConversationId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCreateActivityGroup ");
                    sb.append(conversationId);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (!C1726890uvk.LIZIZ()) {
                        IMLog.i("onCreateActivityGroup !isActivityOpen()");
                    } else if (conversationId != null && str4 != null) {
                        C1726920uvn c1726920uvnLIZ = C1726940uvp.LIZ(conversationId);
                        if (C1726940uvp.LIZ == null) {
                            C1726990uvu c1726990uvu = new C1726990uvu();
                            C1726940uvp.LIZ = c1726990uvu;
                            c1726990uvu.LIZIZ(new LinkedHashMap());
                        }
                        if (c1726920uvnLIZ == null) {
                            c1726920uvnLIZ = new C1726920uvn();
                            if (str6 == null) {
                                str6 = "";
                            }
                            c1726920uvnLIZ.LJIILJJIL(str6);
                            c1726920uvnLIZ.LJIILL(str4);
                            if (str5 == null) {
                                str5 = "";
                            }
                            c1726920uvnLIZ.LJIIIIZZ(str5);
                        }
                        C1726990uvu c1726990uvu2 = C1726940uvp.LIZ;
                        if (c1726990uvu2 != null && (mapLIZ = c1726990uvu2.LIZ()) != null) {
                            mapLIZ.put(conversationId, c1726920uvnLIZ);
                        }
                        C1726940uvp.LJ(conversationId);
                    }
                }
                callback.run(bool);
            }
        }, 0));
        EventBus.getDefault().post(new Object() { // from class: X.0Fbx
        });
    }

    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final void LJJI(long j, Activity activity, IMAdLog iMAdLog, String str, String str2, String str3, String str4) {
        if (!C710302jC.LIZIZ()) {
            C1848800y6N.LJJIZ(C710302jC.LIZ(), "startChat(4)");
        }
        if (TextUtils.isEmpty(str3)) {
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
            if (iMAdLog != null) {
                businessExtra.setImAdLog(iMAdLog);
            }
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = str;
            c0lkr.LJI = str4;
            c0lkr.LJIIIIZZ = businessExtra;
            EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
            ChatRoomEnterAction.officiallyRealStartChatV2(activity, enterChatParamsV2LIZ, new AObjectS126S0000000_34(1));
            ImPerfMonitor.LJIILJJIL(j, enterChatParamsV2LIZ, "AdsCommands");
            return;
        }
        C1297220jkj.LIZ(activity, j, "AdsCommands2", str, str2, str3, iMAdLog, null, null, null, null, str4, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0vCw] */
    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    public final boolean LJIJJLI(final Context ctx, final String str, final long j, final String str2, final String str3, boolean z, final C1737150vCI pushParams) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(pushParams, "pushParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChatFromPush: ");
        sb.append(str);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(z);
        PushEnterChatStrategy.LJ(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0 && !z && C568800MCl.LJ()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            Pair pairLIZIZ = PushEnterChatStrategy.LIZIZ(1, str);
            if (!((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                return true;
            }
            intRef2.element = ((Number) pairLIZIZ.getSecond()).intValue();
            if (C1754270vdu.LIZ().LIZIZ(new InterfaceC1737580vCz() { // from class: X.0vCw
                @Override // X.InterfaceC1737580vCz
                public final boolean onIMClientLogin() {
                    PushEnterChatStrategy.LJ("startChatOpt onIMClientLogin");
                    if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getOuterPushService().LJI() != null && C1737760vDH.LJ > 0) {
                        C1737760vDH.LJIIIZ = SystemClock.uptimeMillis() - C1737760vDH.LJ;
                    }
                    Ref.IntRef intRef3 = intRef;
                    InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
                    String str4 = str;
                    long j2 = j;
                    String str5 = str3;
                    PushEnterChatStrategy.LIZLLL();
                    intRef3.element = ((C20433714qi) interfaceC1703210uJYLIZ).LIZLLL(str4, true, str5, j2);
                    return PushEnterChatStrategy.LJI(ctx, str, str2, str3, intRef.element, pushParams, intRef2.element);
                }
            })) {
                PushEnterChatStrategy.LJ("startChatOpt IMClient already login");
                InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
                PushEnterChatStrategy.LIZLLL();
                int iLIZLLL = ((C20433714qi) interfaceC1703210uJYLIZ).LIZLLL(str, true, str3, j);
                intRef.element = iLIZLLL;
                return PushEnterChatStrategy.LJI(ctx, str, str2, str3, iLIZLLL, pushParams, intRef2.element);
            }
            PushEnterChatStrategy.LJ("startChatOpt IMClient not login");
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startChatFromPush limit by param, ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(z);
        PushEnterChatStrategy.LJ(StringBuilderCache.release(sb2));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0274  */
    @Override // com.ss.android.ugc.aweme.im.external.IChatRoomExternalService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent LJIIZILJ(android.content.Context r21, java.lang.String r22, long r23, java.lang.String r25, java.lang.String r26, boolean r27, X.C1737150vCI r28) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl.LJIIZILJ(android.content.Context, java.lang.String, long, java.lang.String, java.lang.String, boolean, X.0vCI):android.content.Intent");
    }
}
