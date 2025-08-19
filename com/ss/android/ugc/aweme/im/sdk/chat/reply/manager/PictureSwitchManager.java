package com.ss.android.ugc.aweme.im.sdk.chat.reply.manager;

import X.C0MGX;
import X.C0MZI;
import X.C1720320ul9;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1740710vI2;
import X.C1745320vPT;
import X.C1754270vdu;
import X.C20456814uR;
import X.C529980Kjh;
import X.C532290KnQ;
import X.C582130Mlc;
import X.InterfaceC534120KqN;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImChangePictureOptimzeVaild;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes29.dex */
public final class PictureSwitchManager implements InterfaceC534120KqN {
    public static Message j;
    public static boolean k;
    public final long a;
    public Message b;
    public Message c;
    public View d;
    public Bitmap e;
    public Bitmap f;
    public Bitmap g;
    public Function0<Unit> h;
    public boolean i;

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    public static final class Companion {
        public static void LIZ() {
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            for (Activity activity : activityStack) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getDetailFeed().LIZ(activity) && platformAbility.getDetailFeed().LJ()) {
                    activity.finish();
                }
            }
        }

        public static void LIZJ(List list) {
            if (ImStoryChangeShowExperiment.LIZ(null, 3) && list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Message message = (Message) it.next();
                    if (message.getMsgType() == 111 || message.getMsgType() == 116) {
                        LIZLLL(message, "onUpdateMessage");
                    }
                }
            }
        }

        public static void LIZIZ(List list) {
            Intrinsics.checkNotNullParameter(list, "list");
            Object obj = null;
            if (!ImStoryChangeShowExperiment.LIZ(null, 3) || !PictureSwitchManager.k) {
                return;
            }
            PictureSwitchManager.k = false;
            int size = list.size();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onQueryMessage, flag is true, list size=");
            sb.append(size);
            IMLog.i(StringBuilderCache.release(sb));
            if (list.isEmpty()) {
                return;
            }
            if (size > ImStoryChangeSetting.LIZ()) {
                size = ImStoryChangeSetting.LIZ();
            }
            Iterator it = SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNot(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(CollectionsKt___CollectionsKt.take(list, size)), AFLambdaS365S0000000_12.get$arr$(402)), AFLambdaS365S0000000_12.get$arr$(403)), AFLambdaS365S0000000_12.get$arr$(404)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!CommonExtKt.LJIILIIL((Message) next)) {
                    obj = next;
                    break;
                }
            }
            Message message = (Message) obj;
            if (message != null) {
                LIZLLL(message, "ActionBarRefreshFlag");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryMessage, ActionBarRefreshFlag:");
                sb2.append(message.getConversationId());
                IMLog.i(StringBuilderCache.release(sb2));
            }
        }

        public static boolean LIZLLL(Message message, String str) {
            Boolean boolValueOf = null;
            boolean z = false;
            if (ImStoryChangeShowExperiment.LIZ(null, 3) && message != null && ((message.getMsgType() == 111 || message.getMsgType() == 116) && ((!message.isSelf()) || C20456814uR.LIZIZ(message)))) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPostChangePicMsgEvent:from=");
            sb.append(str);
            sb.append(", ");
            sb.append(z);
            sb.append(", ");
            if (message != null) {
                boolValueOf = Boolean.valueOf(CommonExtKt.LJIILIIL(message));
            }
            sb.append(boolValueOf);
            IMLog.i(StringBuilderCache.release(sb));
            if (z) {
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar_from_all_msg_change", "", true, false, null, false, 48));
            }
            return z;
        }
    }

    public final void LJFF() {
        ExchangeMediaContent exchangeMediaContent;
        try {
            Message message = this.c;
            if (message != null) {
                Message message2 = this.b;
                if (message2 != null) {
                    Map<Long, Long> map = C582130Mlc.i;
                    if (!map.containsKey(Long.valueOf(message2.getMsgId()))) {
                        map.put(Long.valueOf(message2.getMsgId()), Long.valueOf(message2.getCreatedAt()));
                    }
                    View view = this.d;
                    if (view != null) {
                        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                        if ((baseContentLJLIL instanceof ExchangeMediaContent) && (exchangeMediaContent = (ExchangeMediaContent) baseContentLJLIL) != null) {
                            if (exchangeMediaContent.isSameQuote(Long.valueOf(message2.getMsgId()))) {
                                LIZLLL(view, message, message2);
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("not sameQuote:");
                            sb.append(exchangeMediaContent.getQuoteMessageID());
                            sb.append(", ");
                            sb.append(this.a);
                            sb.append(", ");
                            sb.append(message2.getMsgId());
                            throw new Exception(StringBuilderCache.release(sb));
                        }
                        throw new Exception("sendContent is null");
                    }
                    throw new Exception("view is null");
                }
                throw new Exception("quoteMessage is null");
            }
            throw new Exception("sendMessage is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.rep5.man.pic14", "trgotdet", "java/lang/Exception", ProfileManager.VERSION);
            LJ(e.getMessage(), true);
        }
    }

    public static void LIZIZ(UrlModel urlModel, final Function1 function1) {
        IMLog.i("preloadBitmap: doLoadBitmap");
        ImFrescoHelper.LJJIIZI(C1740710vI2.LIZJ(), urlModel, new DummyImageLoadListener() { // from class: X.08ZW
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Function1<Bitmap, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(bitmap);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Function1<Bitmap, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }
        }, -1, -1, "ImFrescoHelper.loadBitmapLighten");
    }

    public static UrlModel LIZJ(BaseContent baseContent, String str) {
        if (baseContent instanceof StoryPictureContent) {
            UrlModel url = ((StoryPictureContent) baseContent).getUrl(str);
            if (url == null) {
                return new UrlModel();
            }
            return url;
        }
        if (baseContent instanceof StoryVideoContent) {
            UrlModel displayPoster = ((StoryVideoContent) baseContent).getDisplayPoster(str);
            if (displayPoster == null) {
                return new UrlModel();
            }
            return displayPoster;
        }
        return new UrlModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PictureSwitchManager(long j2, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = j2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation_is_null:");
            sb.append(conversationId);
            sb.append(", ");
            sb.append(j2);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            LJ("conversation_is_null", true);
            return;
        }
        this.i = conversationLJII.isGroupChat();
        C1745320vPT.LIZ().LIZLLL(conversationId, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j2)), new IRequestListener<List<? extends Message>>() { // from class: X.0Map
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMLog.LIZJ("getMsgAndPreLoadBitmap:getLocalMsgByServerId fail");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Message> list) {
                Long lValueOf;
                final Message message;
                final EncryptUrlModel poster;
                Message message2;
                List<? extends Message> list2 = list;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("first query --> quoteMsgId-");
                sb2.append(this.a.a);
                sb2.append(",result.msgId->");
                if (list2 != null && (message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    lValueOf = Long.valueOf(message2.getMsgId());
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                if (list2 != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    if (this.a.a == message.getMsgId() && (CommonExtKt.LJIJJ(message) || CommonExtKt.LJIJI(message))) {
                        this.a.b = message;
                    }
                    final PictureSwitchManager pictureSwitchManager = this.a;
                    final ALambdaS486S0200000_13 aLambdaS486S0200000_13 = new ALambdaS486S0200000_13(this, pictureSwitchManager, 94);
                    pictureSwitchManager.getClass();
                    final BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                    long msgId = message.getMsgId();
                    if (baseContentLJLIL instanceof StoryPictureContent) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("preloadBitmap(pic): ");
                        sb3.append(msgId);
                        sb3.append(", ");
                        StoryPictureContent storyPictureContent = (StoryPictureContent) baseContentLJLIL;
                        sb3.append(storyPictureContent.getItemId());
                        IMLog.i(StringBuilderCache.release(sb3));
                        poster = storyPictureContent.getOriginUrl();
                    } else {
                        if (baseContentLJLIL instanceof StoryVideoContent) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("preloadBitmap(video): ");
                            sb4.append(msgId);
                            sb4.append(", ");
                            StoryVideoContent storyVideoContent = (StoryVideoContent) baseContentLJLIL;
                            sb4.append(storyVideoContent.getItemId());
                            IMLog.i(StringBuilderCache.release(sb4));
                            poster = storyVideoContent.getPoster();
                        }
                        aLambdaS486S0200000_13.invoke(null);
                    }
                    if (poster != null) {
                        if (poster.hasUrlList("large")) {
                            PictureSwitchManager.LIZIZ(C0MGX.LJ(PictureSwitchManager.LIZJ(baseContentLJLIL, "large"), null), aLambdaS486S0200000_13);
                            return;
                        } else {
                            poster.fetchUrlList("large", new InterfaceC558320LoJ() { // from class: X.0Mao
                                @Override // X.InterfaceC558320LoJ
                                public final void LIZ(C408980Fu1 result) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    IMLog.i("preloadBitmap: fetchUrlList");
                                    BaseContent baseContent = baseContentLJLIL;
                                    if (baseContent != null) {
                                        PictureSwitchManager pictureSwitchManager2 = pictureSwitchManager;
                                        Function1<Bitmap, Unit> function1 = aLambdaS486S0200000_13;
                                        Message message3 = message;
                                        pictureSwitchManager2.getClass();
                                        PictureSwitchManager.LIZIZ(C0MGX.LJ(PictureSwitchManager.LIZJ(baseContent, "large"), null), function1);
                                        message3.updateContent(baseContent);
                                    }
                                }

                                @Override // X.InterfaceC558320LoJ
                                public final void onFailure(Throwable t2) {
                                    Intrinsics.checkNotNullParameter(t2, "t");
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("Failed fetching url_list! oid = ");
                                    sb5.append(poster.getOid());
                                    sb5.append(", size = medium");
                                    IMLog.LIZJ(StringBuilderCache.release(sb5));
                                    Function1<Bitmap, Unit> function1 = aLambdaS486S0200000_13;
                                    if (function1 != null) {
                                        function1.invoke(null);
                                    }
                                }
                            });
                            return;
                        }
                    }
                    aLambdaS486S0200000_13.invoke(null);
                }
            }
        });
    }

    public static Bitmap LIZ(Bitmap bitmap, boolean z) {
        if (bitmap == null) {
            return null;
        }
        if (!z) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = C0MZI.LIZ;
        if (C0MZI.LIZLLL(width, height, C0MZI.LIZJ)) {
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            float f = C0MZI.LIZLLL;
            canvas.drawRoundRect(rectF, f, f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmap;
    }

    public final void LJ(String str, boolean z) {
        this.b = null;
        this.c = null;
        if (z) {
            Companion.LIZ();
        }
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            function0.invoke();
        }
        C532290KnQ.LIZIZ();
        GlobalMsgObserver.a.removeObserver(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchEnd:");
        sb.append(str);
        IMLog.e("PictureSwitchManager", StringBuilderCache.release(sb));
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSwitchEnd:");
        sb2.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        C529980Kjh.LJIJ(this, list, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateMessage start--->quoteMsgId:");
        sb.append(this.a);
        sb.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb));
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUpdateMessage start--->quoteMsgId:");
        sb2.append(this.a);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (list != null) {
            for (Message message : list) {
                if (this.a == message.getMsgId() && CommonExtKt.LJIILIIL(message)) {
                    this.b = message;
                    IMLog.e("PictureSwitchManager", "onUpdateMessage");
                    C532290KnQ.LIZIZ();
                    GlobalMsgObserver.a.removeObserver(this);
                    ABImChangePictureOptimzeVaild.LIZ.getClass();
                    if (!((Boolean) ABImChangePictureOptimzeVaild.LIZIZ.getValue()).booleanValue()) {
                        LJFF();
                    }
                }
            }
        }
    }

    public final void LIZLLL(View view, Message message, Message message2) {
        if (message.getMsgType() == 116) {
            LIZIZ(C0MGX.LJ(null, message.getLocalExt().get("origin_video_poster_local_path")), new ALambdaS111S0400000_34(this, view, message, message2, 8));
        } else {
            LIZIZ(C0MGX.LJ(null, message.getLocalExt().get("ext_picture_local_path")), new ALambdaS111S0400000_34(this, view, message, message2, 9));
        }
    }
}
