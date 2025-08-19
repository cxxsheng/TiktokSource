package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble;

import O.O;
import X.C1225960htn;
import X.C1717240ugB;
import X.C1723450uqC;
import X.C1736920vBv;
import X.C1740710vI2;
import X.C1744330vNs;
import X.C1748110vTy;
import X.C1748120vTz;
import X.C1748140vU1;
import X.C1748160vU3;
import X.C1748190vU6;
import X.C1748200vU7;
import X.C1885730z3w;
import X.C408050FsW;
import X.C470940ISb;
import X.C575240MaV;
import X.C576750Mcw;
import X.C581710Mkw;
import X.C959160axT;
import X.C967750bBK;
import X.InterfaceC1748220vU9;
import X.InterfaceC1748260vUD;
import Y.ACallableS400S0100000_13;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleSlardarCrashFix;
import com.ss.android.ugc.aweme.im.abtest.IMFixDefaultMsgBGErrorSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleWhiteListSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.IMSetBubblePreloadBGSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSingeBubbleDressUPBlackListSetting;
import com.ss.android.ugc.aweme.im.abtest.IMWebLinkCardBGSetting;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.BubbleSource;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS21S1110000_37;
import kotlin.jvm.internal.ALambdaS4S2201000_34;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class ChatBubbleHelper {
    public static final LruCache<Long, C1748140vU1> LIZ = new LruCache<>(100);

    public static Map LJIIIZ() {
        C1736920vBv c1736920vBvLJIIJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!IMMsgSupportBubbleExp.LIZIZ() || (c1736920vBvLJIIJ = LJIIJ()) == null) {
            return linkedHashMap;
        }
        C1748140vU1 c1748140vU1 = new C1748140vU1(c1736920vBvLJIIJ.LIZ, c1736920vBvLJIIJ.LIZIZ);
        ArrayList<String> arrayList = IMSingeBubbleDressUPBlackListSetting.LIZ;
        String bubbleId = String.valueOf(c1736920vBvLJIIJ.LIZ);
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        if (((List) IMSingeBubbleDressUPBlackListSetting.LIZIZ.getValue()).contains(bubbleId)) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUserBubbleIdAndSourceExt:false, bubbleid:");
            sb.append(c1748140vU1.LIZ());
            sb.append(" in black list");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            c1748140vU1.LIZJ();
        }
        linkedHashMap.put("a:chat_bubble", GsonUtil.LJIIJJI(c1748140vU1));
        return linkedHashMap;
    }

    public static C1736920vBv LJIIJ() {
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        String strValueOf = String.valueOf(curUser.getImBubbleId());
        long imBubbleExp = curUser.getImBubbleExp();
        long jLIZ = C581710Mkw.LIZ();
        if (Intrinsics.areEqual(strValueOf, "0")) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "getUserBubbleInfo: null", null);
            return null;
        }
        if (jLIZ > imBubbleExp && imBubbleExp != 0) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "getUserBubbleInfo:bubble is pass", null);
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String strValueOf2 = String.valueOf(curUser.getImBubbleSource());
        curUser.getImBubbleExp();
        return new C1736920vBv(strValueOf, strValueOf2);
    }

    public static boolean LIZ(Message message) {
        Long lValueOf;
        if (!IMMsgSupportBubbleExp.LIZIZ() || !Intrinsics.areEqual(LJII(message), GeckoXAdapter.INVALID_BUCKET_ID)) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableDegradeBubble:msgId:");
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", default bubble");
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return true;
    }

    public static String LJFF(Message message) {
        String strLJII;
        if (message == null || !IMMsgSupportBubbleExp.LIZIZ() || (strLJII = LJII(message)) == null || strLJII.length() == 0 || Intrinsics.areEqual(strLJII, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return null;
        }
        return C1748120vTz.LIZLLL(strLJII);
    }

    public static Integer LJI(Message message) {
        String strLJFF = LJFF(message);
        if (IMExtensionsKt.isNonNullOrEmpty(strLJFF)) {
            try {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJFF));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatbgandbubble.bub.ChatBubbleHelper", "getMsgBubbleColorInt", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, O.C("getMsgBubbleColorInt:parseColor fail, colorString:", strLJFF));
                return null;
            }
        }
        return null;
    }

    public static String LJIIIIZZ(Message message) {
        String str;
        Map<String, String> ext;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:chat_bubble");
        } else {
            str = null;
        }
        C1748140vU1 c1748140vU1 = (C1748140vU1) GsonUtil.LJII(C1748140vU1.class, str);
        if (c1748140vU1 == null) {
            return null;
        }
        return c1748140vU1.LIZIZ();
    }

    public static boolean LIZIZ(Message message) {
        boolean z;
        if (message == null) {
            return false;
        }
        if (!IMMsgSupportBubbleExp.LIZIZ()) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "enableRenderMsgBubble:false -1, invalid abgroup", null);
            return false;
        }
        ArrayList<String> arrayList = IMMsgBubbleWhiteListSetting.LIZ;
        if (!IMMsgBubbleWhiteListSetting.LIZ(message.getMsgType())) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableRenderMsgBubble:false -2, msg.msgType=");
            sb.append(message.getMsgType());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (((Boolean) IMWebLinkCardBGSetting.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z && message.getMsgType() == 7 && C1717240ugB.LJI(message)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableShowDressUpBtn:false,msgId:");
            sb2.append(message.getMsgId());
            sb2.append(", is web link card");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            return false;
        }
        if (((Boolean) IMFixDefaultMsgBGErrorSetting.LIZ.getValue()).booleanValue() && C576750Mcw.LIZJ(message)) {
            IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enableShowDressUpBtn:false,msgId:");
            sb3.append(message.getMsgId());
            sb3.append(", is defalt msg");
            IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
            return false;
        }
        String strLJII = LJII(message);
        if (!Intrinsics.areEqual(strLJII, GeckoXAdapter.INVALID_BUCKET_ID) && strLJII != null) {
            return true;
        }
        IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "enableRenderMsgBubble:false -4", null);
        return false;
    }

    public static boolean LIZLLL(Message message) {
        if (message == null) {
            return false;
        }
        if (!IMMsgSupportBubbleExp.LIZIZ()) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableShowDressUpBtn:msgId:");
            sb.append(message.getMsgId());
            sb.append(", is default bubble team");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        if (IMMsgSupportBubbleExp.LIZJ()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableShowDressUpBtn:false, msgId:");
            sb2.append(message.getMsgId());
            sb2.append(", curUser is enterPrise");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            return false;
        }
        ArrayList<String> arrayList = IMMsgBubbleWhiteListSetting.LIZ;
        if (!IMMsgBubbleWhiteListSetting.LIZ(message.getMsgType())) {
            IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enableShowDressUpBtn:false,msgId:");
            sb3.append(message.getMsgId());
            sb3.append(" in blacklist");
            IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
            return false;
        }
        if (C1717240ugB.LJI(message)) {
            IMModuleTag iMModuleTag4 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("enableShowDressUpBtn:false,msgId:");
            sb4.append(message.getMsgId());
            sb4.append(", is web link card");
            IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb4));
            return false;
        }
        String strLJII = LJII(message);
        if (strLJII != null) {
            C575240MaV c575240MaV = IMMsgBubbleDressUpSetting.LIZ;
            List<String> listLIZ = IMMsgBubbleDressUpSetting.LIZ().LIZ();
            if (listLIZ != null && listLIZ.contains(strLJII)) {
                IMModuleTag iMModuleTag5 = IMModuleTag.CHAT_BUBBLE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("enableShowDressUpBtn:false,msgId:");
                sb5.append(message.getMsgId());
                sb5.append(", bubbleId:");
                sb5.append(strLJII);
                sb5.append(" in black list");
                IMLog2.LIZJ(iMModuleTag5, StringBuilderCache.release(sb5));
                return false;
            }
        }
        return true;
    }

    public static boolean LJ(Message message) {
        IMUser iMUserLJIJJLI;
        if (message == null) {
            return false;
        }
        if (!LIZLLL(message)) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableShowDressUpBtn:msgId:");
            sb.append(message.getMsgId());
            sb.append(", is default bubble team");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        String strLJII = LJII(message);
        if (strLJII != null && strLJII.length() != 0 && !Intrinsics.areEqual(strLJII, GeckoXAdapter.INVALID_BUCKET_ID)) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
            if (conversationLJII == null || !conversationLJII.isSingleChat() || ((iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "ChatThemeSetting")) != null && iMUserLJIJJLI.getFollowStatus() == 2)) {
                return true;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableShowDressUpBtn:msgId:");
            sb2.append(message.getMsgId());
            sb2.append(", toUser is follow");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            return false;
        }
        IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("enableShowDressUpBtn:false,msgId:");
        sb3.append(message.getMsgId());
        sb3.append(", bubbleId:");
        sb3.append(strLJII);
        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
        return false;
    }

    public static String LJII(Message message) {
        String str;
        C1748140vU1 c1748140vU1;
        if (message == null) {
            return null;
        }
        LruCache<Long, C1748140vU1> lruCache = LIZ;
        if (lruCache.get(Long.valueOf(message.getMsgId())) != null && message.getMsgId() != 0) {
            c1748140vU1 = lruCache.get(Long.valueOf(message.getMsgId()));
            if (c1748140vU1 == null) {
                return null;
            }
        } else {
            Map<String, String> ext = message.getExt();
            if (ext != null) {
                str = ext.get("a:chat_bubble");
            } else {
                str = null;
            }
            c1748140vU1 = (C1748140vU1) GsonUtil.LJII(C1748140vU1.class, str);
            if (c1748140vU1 == null) {
                return null;
            }
        }
        if (message.getMsgId() != 0) {
            lruCache.put(Long.valueOf(message.getMsgId()), c1748140vU1);
        }
        ArrayList<String> arrayList = IMSingeBubbleDressUPBlackListSetting.LIZ;
        String bubbleId = String.valueOf(c1748140vU1.LIZ());
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        if (((List) IMSingeBubbleDressUPBlackListSetting.LIZIZ.getValue()).contains(bubbleId)) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, O.C("getMsgBubbleId:false, bubbleid:", c1748140vU1.LIZ(), " in black list"), null);
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return c1748140vU1.LIZ();
    }

    public static void LJIILIIL(final String bubbleId, final boolean z) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        if (((C959160axT) IMSetBubblePreloadBGSetting.LIZIZ.getValue()).LIZ() && PlatformAbility.LIZIZ.getAccount().isLogin()) {
            LruCache<String, NinePatchDrawable> lruCache = C1748160vU3.LIZ;
            C1748160vU3.LIZ(bubbleId, z, "preload", new InterfaceC1748220vU9() { // from class: X.0vU0
                @Override // X.InterfaceC1748220vU9
                public final void LIZ(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                }

                @Override // X.InterfaceC1748220vU9
                public final void LIZJ(C1748190vU6 info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
                    ChatBubbleHelper.LJIIL(bubbleId, z, info.LIZ(), new InterfaceC1748260vUD() { // from class: X.0MNT
                        @Override // X.InterfaceC1748260vUD
                        public final void onFail(String error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "preLoadBubbleInfo:fail");
                        }

                        @Override // X.InterfaceC1748260vUD
                        public final void LIZ(NinePatchDrawable drawable, Rect padding) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            Intrinsics.checkNotNullParameter(padding, "padding");
                            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "preLoadBubbleInfo:success", null);
                        }
                    });
                }

                @Override // X.InterfaceC1748220vU9
                public final void LIZIZ(NinePatchDrawable drawable, Rect paddingInfo, C1748200vU7 resourceConfigStruct, String str) {
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    Intrinsics.checkNotNullParameter(paddingInfo, "paddingInfo");
                    Intrinsics.checkNotNullParameter(resourceConfigStruct, "resourceConfigStruct");
                    IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "preLoadBubbleInfo:success, cache valid", null);
                }
            });
        }
    }

    public static boolean LIZJ(Message message, boolean z) {
        if (message == null || !LIZLLL(message)) {
            return false;
        }
        if (IMMsgSupportBubbleExp.LIZ()) {
            return true;
        }
        String strLJII = LJII(message);
        if (!Intrinsics.areEqual(strLJII, GeckoXAdapter.INVALID_BUCKET_ID) && strLJII != null && strLJII.length() > 0 && z) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableShowDressUpBtn:true :msgId:");
            sb.append(message.getMsgId());
            sb.append(", is has bubble id");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return true;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableShowDressUpBtn:msgId:");
        sb2.append(message.getMsgId());
        sb2.append(", not hit exp");
        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
        return false;
    }

    public static void LJIIJJI(Context context, String str, HashMap map) {
        String strLIZ;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        C967750bBK c967750bBKLJIIIZ = ImPetElfFireConfig.LIZ().LJIIIZ();
        if (c967750bBKLJIIIZ != null && (strLIZ = c967750bBKLJIIIZ.LIZ()) != null && strLIZ.length() != 0) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(strLIZ).buildUpon().appendQueryParameter("conversation_short_id", str);
            C1736920vBv c1736920vBvLJIIJ = LJIIJ();
            String str3 = "";
            if (c1736920vBvLJIIJ == null || (str2 = c1736920vBvLJIIJ.LIZ) == null) {
                str2 = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("self_bubble_id", str2);
            String str4 = (String) map.get("conversation_id");
            if (str4 != null) {
                str3 = str4;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("conversation_id", str3).appendQueryParameter("peer_bubble_id", (String) map.get("peer_bubble_id")).appendQueryParameter("peer_bubble_source", (String) map.get("peer_bubble_source")).appendQueryParameter("peer_sec_uid", (String) map.get("peer_sec_uid")).appendQueryParameter("is_group_con", (String) map.get("is_group_con")).appendQueryParameter("enter_from", (String) map.get("enter_from"));
            if (Intrinsics.areEqual(map.get("is_group_con"), "0")) {
                builderAppendQueryParameter3.appendQueryParameter("follow_status", (String) map.get("follow_status"));
            }
            String string = builderAppendQueryParameter3.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SmartRouter.buildRoute(context, string).open();
            return;
        }
        IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "jump error, source: chat setting");
    }

    public static void LJIIL(final String bubbleId, final boolean z, String str, final InterfaceC1748260vUD interfaceC1748260vUD) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        if (str == null) {
            interfaceC1748260vUD.onFail("url is null");
            return;
        }
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(C1740710vI2.LIZJ());
        }
        if (!ImagePipelineFactory.hasBeenInitialized()) {
            ImagePipelineFactory.initialize(C1740710vI2.LIZJ());
        }
        ImageOriginListener imageOriginListener = new ImageOriginListener() { // from class: X.0vU8
            @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
            public final void onImageLoaded(String str2, int i, boolean z2) {
                String str3;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            str3 = "未知来源";
                        } else {
                            str3 = "memory cache";
                        }
                    } else {
                        str3 = "disk";
                    }
                } else {
                    str3 = "network";
                }
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load ninepic res: ");
                sb.append(z2);
                sb.append(", source: ");
                sb.append(str3);
                sb.append(", Controller ID: ");
                sb.append(str2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        ImFrescoHelper.LIZ.getClass();
        imagePipeline.fetchEncodedImage(imageRequestBuild, ImFrescoHelper.LJIILIIL("im_chat_bubble"), new C1885730z3w(string, imageOriginListener)).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper$loadNinePatchDrawableAndScale$2
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                final InterfaceC1748260vUD interfaceC1748260vUD2 = interfaceC1748260vUD;
                C470940ISb.LIZIZ(new Runnable() { // from class: X.0yqU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1748260vUD interfaceC1748260vUD3 = interfaceC1748260vUD2;
                        if (interfaceC1748260vUD3 != null) {
                            interfaceC1748260vUD3.onFail("onFailureImpl");
                        }
                    }
                });
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                CloseableReference<PooledByteBuffer> result;
                final CloseableReference<PooledByteBuffer> closeableReferenceCloneOrNull;
                if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && (result = dataSource.getResult()) != null && result.get() != null) {
                    Lazy lazy = IMBubbleSlardarCrashFix.LIZ;
                    if (((Boolean) IMBubbleSlardarCrashFix.LIZ.getValue()).booleanValue()) {
                        CloseableReference<PooledByteBuffer> result2 = dataSource.getResult();
                        if (result2 != null && (closeableReferenceCloneOrNull = result2.cloneOrNull()) != null) {
                            try {
                                ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                                final InterfaceC1748260vUD interfaceC1748260vUD2 = interfaceC1748260vUD;
                                final String str2 = bubbleId;
                                final boolean z2 = z;
                                iOExecutor.execute(new Runnable() { // from class: X.0yqW
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.graphics.Rect] */
                                    /* JADX WARN: Type inference failed for: r1v3, types: [T, android.graphics.drawable.NinePatchDrawable] */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PooledByteBuffer pooledByteBuffer = closeableReferenceCloneOrNull.get();
                                        if (pooledByteBuffer == null || pooledByteBuffer.isClosed()) {
                                            final InterfaceC1748260vUD interfaceC1748260vUD3 = interfaceC1748260vUD2;
                                            C470940ISb.LIZIZ(new Runnable() { // from class: X.0yqV
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    InterfaceC1748260vUD interfaceC1748260vUD4 = interfaceC1748260vUD3;
                                                    if (interfaceC1748260vUD4 != null) {
                                                        interfaceC1748260vUD4.onFail("pooledByteBuffer is null");
                                                    }
                                                }
                                            });
                                        }
                                        PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inDensity = 480;
                                        options.inTargetDensity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
                                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                                            byte[] ninePatchChunk = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk();
                                            if (ninePatchChunk != null) {
                                                ImFrescoHelper.LIZ.getClass();
                                                objectRef.element = ImFrescoHelper.LJJIII(ninePatchChunk);
                                            }
                                            objectRef2.element = new NinePatchDrawable(C1740710vI2.LIZJ().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk(), (Rect) objectRef.element, null);
                                        }
                                        final String str3 = str2;
                                        final boolean z3 = z2;
                                        final InterfaceC1748260vUD interfaceC1748260vUD4 = interfaceC1748260vUD2;
                                        C470940ISb.LIZIZ(new Runnable() { // from class: X.0vUB
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Rect rect;
                                                if (objectRef2.element != null && (rect = objectRef.element) != null) {
                                                    Keva keva = C1748120vTz.LIZ;
                                                    C1748120vTz.LJ(str3, z3, rect);
                                                    InterfaceC1748260vUD interfaceC1748260vUD5 = interfaceC1748260vUD4;
                                                    if (interfaceC1748260vUD5 != null) {
                                                        interfaceC1748260vUD5.LIZ(objectRef2.element, objectRef.element);
                                                    }
                                                    LruCache<String, NinePatchDrawable> lruCache = C1748160vU3.LIZ;
                                                    String bubbleId2 = str3;
                                                    boolean z4 = z3;
                                                    NinePatchDrawable drawable = objectRef2.element;
                                                    Intrinsics.checkNotNullParameter(bubbleId2, "bubbleId");
                                                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                                                    C1748160vU3.LIZ.put(C1748160vU3.LIZIZ(bubbleId2, z4), drawable);
                                                    return;
                                                }
                                                InterfaceC1748260vUD interfaceC1748260vUD6 = interfaceC1748260vUD4;
                                                if (interfaceC1748260vUD6 == null) {
                                                    return;
                                                }
                                                interfaceC1748260vUD6.onFail("bitmap is null");
                                            }
                                        });
                                    }
                                });
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatbgandbubble.bub.ChatBubbleHelper$loadNinePatchDrawableAndScale$2", "oneresimp", "java/lang/Exception", ProfileManager.VERSION);
                                InterfaceC1748260vUD interfaceC1748260vUD3 = interfaceC1748260vUD;
                                if (interfaceC1748260vUD3 != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("loadNinePatchDrawableAndScale: ");
                                    sb.append(e.getMessage());
                                    interfaceC1748260vUD3.onFail(StringBuilderCache.release(sb));
                                    return;
                                }
                                return;
                            }
                        }
                        InterfaceC1748260vUD interfaceC1748260vUD4 = interfaceC1748260vUD;
                        if (interfaceC1748260vUD4 != null) {
                            interfaceC1748260vUD4.onFail("cloneResult is null");
                            return;
                        }
                        return;
                    }
                    CloseableReference<PooledByteBuffer> result3 = dataSource.getResult();
                    Intrinsics.checkNotNull(result3);
                    Observable.just(result3.get()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS21S1110000_37(bubbleId, z, interfaceC1748260vUD, 2), 68), new AConsumerS121S0100000_34(new ALambdaS921S0100000_37(interfaceC1748260vUD, 366), 68));
                    return;
                }
                InterfaceC1748260vUD interfaceC1748260vUD5 = interfaceC1748260vUD;
                if (interfaceC1748260vUD5 != null) {
                    interfaceC1748260vUD5.onFail("dataSource is not ready");
                }
            }
        }, UiThreadImmediateExecutorService.getInstance());
    }

    public static void LJIILJJIL(final View bgContainer, final String bubbleId, final Function2 function2, final boolean z) {
        Set<String> setKeySet;
        Set<String> setKeySet2;
        Intrinsics.checkNotNullParameter(bgContainer, "bgContainer");
        if (bubbleId != null && bubbleId.length() != 0) {
            C1748160vU3.LIZ(bubbleId, z, "msg", new InterfaceC1748220vU9() { // from class: com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper$realRenderMsgBubbleBG$1
                @Override // X.InterfaceC1748220vU9
                public final void LIZJ(C1748190vU6 info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                    boolean z2 = z;
                    String str = bubbleId;
                    final View view = bgContainer;
                    final Function2<Boolean, String, Unit> function22 = function2;
                    ChatBubbleHelper.LJIIL(str, z2, info.LIZ(), new InterfaceC1748260vUD() { // from class: X.0MNN
                        @Override // X.InterfaceC1748260vUD
                        public final void onFail(String error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadNinePatchDrawable fail: ");
                            sb.append(error);
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            Function2<Boolean, String, Unit> function23 = function22;
                            if (function23 != null) {
                                function23.invoke(Boolean.FALSE, BubbleSource.FAILED.getValue());
                            }
                        }

                        @Override // X.InterfaceC1748260vUD
                        public final void LIZ(NinePatchDrawable drawable, final Rect padding) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            Intrinsics.checkNotNullParameter(padding, "padding");
                            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "loadNinePatchDrawable success-1", null);
                            Task taskCall = Task.call(new ACallableS400S0100000_13(drawable, 11), ThreadPoolHelper.getIOExecutor());
                            final View view2 = view;
                            final Function2<Boolean, String, Unit> function23 = function22;
                            taskCall.continueWith(new Continuation() { // from class: X.0MNM
                                @Override // bolts.Continuation
                                public final Object then(Task task) {
                                    view2.setBackground((Drawable) task.getResult());
                                    Rect rect = padding;
                                    view2.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                                    Function2<Boolean, String, Unit> function24 = function23;
                                    if (function24 != null) {
                                        function24.invoke(Boolean.TRUE, BubbleSource.NET.getValue());
                                        return Unit.INSTANCE;
                                    }
                                    return null;
                                }
                            }, Task.UI_THREAD_EXECUTOR);
                        }
                    });
                }

                @Override // X.InterfaceC1748220vU9
                public final void LIZ(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get bubble info fail: ");
                    sb.append(errorMsg);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, BubbleSource.FAILED.getValue());
                    }
                }

                @Override // X.InterfaceC1748220vU9
                public final void LIZIZ(NinePatchDrawable backGroudDrawable, Rect paddingInfo, C1748200vU7 resourceConfigStruct, String str) {
                    Intrinsics.checkNotNullParameter(backGroudDrawable, "backGroudDrawable");
                    Intrinsics.checkNotNullParameter(paddingInfo, "paddingInfo");
                    Intrinsics.checkNotNullParameter(resourceConfigStruct, "resourceConfigStruct");
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("realRenderMsgBubbleBG:success:");
                    sb.append(str);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    bgContainer.setBackground(DrawableDslKt.copy(backGroudDrawable, AFLambdaS379S0000000_21.get$arr$(52)));
                    bgContainer.setPadding(paddingInfo.left, paddingInfo.top, paddingInfo.right, paddingInfo.bottom);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.TRUE, BubbleSource.CACHE.getValue());
                    }
                }
            });
            AtomicBoolean atomicBoolean = C1748110vTy.LIZ;
            Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
            if (!Intrinsics.areEqual(bubbleId, "0")) {
                if (z) {
                    C1225960htn<String> c1225960htn = C1748110vTy.LIZIZ;
                    c1225960htn.LIZ(bubbleId);
                    Map<String, Object> mapLIZIZ = c1225960htn.LIZIZ();
                    if (mapLIZIZ != null && (setKeySet2 = mapLIZIZ.keySet()) != null) {
                        Keva keva = C1748120vTz.LIZ;
                        C1748120vTz.LIZ.storeStringSet(C1748120vTz.LIZJ("", C1748120vTz.LIZIZ(true), "bubble_id_cache"), setKeySet2);
                        return;
                    }
                    return;
                }
                C1225960htn<String> c1225960htn2 = C1748110vTy.LIZJ;
                c1225960htn2.LIZ(bubbleId);
                Map<String, Object> mapLIZIZ2 = c1225960htn2.LIZIZ();
                if (mapLIZIZ2 == null || (setKeySet = mapLIZIZ2.keySet()) == null) {
                    return;
                }
                Keva keva2 = C1748120vTz.LIZ;
                C1748120vTz.LIZ.storeStringSet(C1748120vTz.LIZJ("", C1748120vTz.LIZIZ(false), "bubble_id_cache"), setKeySet);
                return;
            }
            return;
        }
        function2.invoke(Boolean.FALSE, BubbleSource.FAILED.getValue());
    }

    public static void LJIILL(String action, String bubbleId, String str, String cid, int i, Function1 function1) {
        int i2;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (Intrinsics.areEqual(action, "setOn")) {
            i2 = 1;
        } else if (Intrinsics.areEqual(action, "setOff")) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        C408050FsW c408050FsW = new C408050FsW(bubbleId, Integer.valueOf(i2), str, cid, Integer.valueOf(i));
        C1744330vNs c1744330vNs = new C1744330vNs();
        c1744330vNs.LIZIZ = System.currentTimeMillis();
        ChatThemeNetApi.LIZ.getClass();
        ChatThemeNetApi.Companion.LIZ().setUserBubble(c408050FsW).observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS4S2201000_34(c1744330vNs, (C1744330vNs) function1, (Function1<? super Boolean, Unit>) bubbleId, (String) i2, (int) cid, (String) 0), 68), new AConsumerS121S0100000_34(new ALambdaS4S2201000_34(c1744330vNs, (C1744330vNs) function1, (Function1<? super Boolean, Unit>) bubbleId, (String) i2, (int) cid, (String) 1), 68));
    }
}
