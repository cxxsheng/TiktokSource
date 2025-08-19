package kotlin.jvm.internal;

import X.AnonymousClass0701;
import X.C04YG;
import X.C1599300rbx;
import X.C1615520s27;
import X.C1618990s7i;
import X.C1624700sGv;
import X.C1624750sH0;
import X.C1627450sLM;
import X.C1636640saB;
import X.C1760806oF;
import X.C941030aUE;
import X.InterfaceC1580710r7y;
import X.InterfaceC18484075r;
import X.InterfaceC915640ZpH;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.helper.LiveShareHelper;
import com.bytedance.android.live.landscape.LandscapeShareFragment;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.service.ToolbarPlatformService;
import com.bytedance.android.livesdk.arch.data.TbDataFromType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.interact.QuickShotSaveEvent;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EcomRedPacket;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.SpecialDanmakuPlay;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.RoomChatChannelCreator;
import com.bytedance.android.livesdk.interactivity.api.imagerecognition.api.ImageRecognitionRetrofitApi;
import com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionTask;
import com.bytedance.android.livesdk.interactivity.imagerecognition.util.ImageRecognitionUtil;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui.ChatCarnivalView;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes27.dex */
public class ALambdaS110S0400000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        LiveShareHelper.LIZ((FragmentActivity) aLambdaS110S0400000_32.l0, (MatchShareParam) aLambdaS110S0400000_32.l3, (CollectionItem) aLambdaS110S0400000_32.l1, (HashMap) aLambdaS110S0400000_32.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        Room room;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (room = (Room) c941030aUE.data) != null) {
            ToolbarPlatformService toolbarPlatformService = (ToolbarPlatformService) aLambdaS110S0400000_32.l3;
            DataCenter dataCenter = (DataCenter) aLambdaS110S0400000_32.l0;
            IRoom iRoom = (IRoom) aLambdaS110S0400000_32.l2;
            Function2 function2 = (Function2) aLambdaS110S0400000_32.l1;
            toolbarPlatformService.updateCommerceData(room, dataCenter);
            toolbarPlatformService.updateToolbarDataInRoom(iRoom, dataCenter, room.toolbarData);
            dataCenter.lambda$put$1("cmd_new_toolbar_double_check", "commerce");
            function2.invoke(TbDataFromType.DoubleCheckSuccess.getDesc(), room.toolbarData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((FrameLayout) aLambdaS110S0400000_32.l0, ((C1627450sLM) aLambdaS110S0400000_32.l2).LIZ);
        ((IconServiceImpl) aLambdaS110S0400000_32.l3).a.onEntryEvent((C1627450sLM) aLambdaS110S0400000_32.l2, IIconModel.EntryEvent.End);
        IconServiceImpl iconServiceImpl = (IconServiceImpl) aLambdaS110S0400000_32.l3;
        Disposable disposable = (Disposable) aLambdaS110S0400000_32.l1;
        iconServiceImpl.getClass();
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        iconServiceImpl.e.delete(disposable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        List<CollectionItem> list;
        CollectionItem collectionItem;
        QuickShotSaveEvent quickShotSaveEvent = (QuickShotSaveEvent) obj;
        MatchShareParam matchShareParam = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).c;
        if (matchShareParam != null && quickShotSaveEvent.getClickTime() == matchShareParam.getClickTime()) {
            MatchShareParam matchShareParam2 = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).c;
            if (matchShareParam2 != null && (list = matchShareParam2.d) != null && (collectionItem = list.get(0)) != null) {
                collectionItem.setLocalImagePath(quickShotSaveEvent.getQuickShotSavePath());
            }
            MatchShareParam matchShareParam3 = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).c;
            if (matchShareParam3 != null) {
                String string = Uri.parse(quickShotSaveEvent.getQuickShotSavePath()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                matchShareParam3.l = new PublishParam(string, "2", 4, 0);
            }
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS110S0400000_32.l2;
            MatchShareParam matchShareParam4 = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).c;
            if (matchShareParam4 == null) {
                matchShareParam4 = new MatchShareParam("", "", "", new ArrayList(), new VideoViewParams(0, 0, 0, 0.0f), null, null, 0L, "", null, 0, new PublishParam("", "", 4, 0), "", new HashMap(), false, 0L);
            }
            LiveShareHelper.LIZIZ(fragmentActivity, matchShareParam4, (CollectionItem) ((Ref.ObjectRef) aLambdaS110S0400000_32.l1).element, (HashMap) aLambdaS110S0400000_32.l0);
            DouyinLoadingLayout douyinLoadingLayout = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).h;
            DouyinLoadingLayout douyinLoadingLayout2 = null;
            if (douyinLoadingLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                douyinLoadingLayout = null;
            }
            douyinLoadingLayout.LIZJ();
            DouyinLoadingLayout douyinLoadingLayout3 = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).h;
            if (douyinLoadingLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                douyinLoadingLayout2 = douyinLoadingLayout3;
            }
            UtilityKotlinExtentionsKt.LJIJI(douyinLoadingLayout2);
            Disposable disposable = ((LandscapeShareFragment) aLambdaS110S0400000_32.l3).k;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        C1615520s27 c1615520s27 = (C1615520s27) aLambdaS110S0400000_32.l1;
        ((Uri) aLambdaS110S0400000_32.l2).toString();
        c1615520s27.getClass();
        System.currentTimeMillis();
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = (LiveInteractiveAnnieXHelper) aLambdaS110S0400000_32.l3;
        SSWebView sSWebViewLIZJ = AnonymousClass0701.LJIIIIZZ().LIZJ(obj);
        IBannerInfo iBannerInfo = (IBannerInfo) aLambdaS110S0400000_32.l0;
        liveInteractiveAnnieXHelper.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(liveInteractiveAnnieXHelper.hashCode());
        sb.append("]on hybrid view page finished");
        C1636640saB.LIZ(StringBuilderCache.release(sb));
        if (liveInteractiveAnnieXHelper.d.isVisible() && sSWebViewLIZJ != null) {
            sSWebViewLIZJ.setVisibility(0);
            if (liveInteractiveAnnieXHelper.g != null) {
                liveInteractiveAnnieXHelper.LJIILLIIL(new C1618990s7i(iBannerInfo, liveInteractiveAnnieXHelper.a, liveInteractiveAnnieXHelper.h));
            }
        }
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = (LiveInteractiveAnnieXHelper) aLambdaS110S0400000_32.l3;
        String string = ((Uri) aLambdaS110S0400000_32.l2).toString();
        liveInteractiveAnnieXHelper2.getClass();
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        Pair[] pairArr = new Pair[1];
        if (string == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("load_url", string);
        interfaceC18484075rLJIIJJI.LJIILL("livesdk_flexinteract_view_loaded", "live", "other", "live_detail", MapsKt__MapsKt.mutableMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        GeneralCarnivalMessage generalCarnivalMessage;
        SpecialDanmakuPlay specialDanmakuPlay;
        EcomRedPacket ecomRedPacket;
        String str;
        C1760806oF c1760806oF = (C1760806oF) obj;
        if (((DanmakuCarnivalTrayManager) aLambdaS110S0400000_32.l2).c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onShowCarnivalTrayContentEvent. show=");
            sb.append(c1760806oF.LIZ);
            C1599300rbx.LIZ(StringBuilderCache.release(sb));
            if (c1760806oF.LIZ) {
                UtilityKotlinExtentionsKt.LJIJI(((ChatCarnivalView) aLambdaS110S0400000_32.l1).getCarnivalBtn());
                InterfaceC915640ZpH interfaceC915640ZpH = (InterfaceC915640ZpH) aLambdaS110S0400000_32.l0;
                if ((interfaceC915640ZpH instanceof GeneralCarnivalMessage) && (generalCarnivalMessage = (GeneralCarnivalMessage) interfaceC915640ZpH) != null && (specialDanmakuPlay = generalCarnivalMessage.y) != null && (ecomRedPacket = specialDanmakuPlay.c) != null && (str = ecomRedPacket.c) != null) {
                    TextView chatCarnivalContent = ((ChatCarnivalView) aLambdaS110S0400000_32.l1).getChatCarnivalContent();
                    chatCarnivalContent.setText(str);
                    chatCarnivalContent.setPadding(0, 0, UtilityKotlinExtentionsKt.LJIIJ(6), 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((ChatCarnivalView) aLambdaS110S0400000_32.l1, null);
                    ((DanmakuCarnivalTrayManager.DanmakuCarnivalListener) aLambdaS110S0400000_32.l3).LIZJ = true;
                }
            } else {
                DanmakuCarnivalTrayManager.DanmakuCarnivalListener danmakuCarnivalListener = (DanmakuCarnivalTrayManager.DanmakuCarnivalListener) aLambdaS110S0400000_32.l3;
                if (danmakuCarnivalListener.LIZJ) {
                    danmakuCarnivalListener.LIZJ = false;
                    GeneralCarnivalMessage generalCarnivalMessage2 = danmakuCarnivalListener.LIZIZ;
                    if (generalCarnivalMessage2 != null) {
                        DanmakuCarnivalTrayManager danmakuCarnivalTrayManager = (DanmakuCarnivalTrayManager) aLambdaS110S0400000_32.l2;
                        ChatCarnivalView chatCarnivalView = (ChatCarnivalView) aLambdaS110S0400000_32.l1;
                        danmakuCarnivalListener.LJII(generalCarnivalMessage2);
                        TextView chatCarnivalContent2 = danmakuCarnivalTrayManager.LJIIJ().getChatCarnivalContent();
                        chatCarnivalContent2.setText(generalCarnivalMessage2.f6575m);
                        chatCarnivalContent2.setPadding(0, 0, 0, 0);
                        UtilityKotlinExtentionsKt.LJIL(chatCarnivalView.getCarnivalBtn());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS110S0400000_32 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS110S0400000_32.invoke$4(kotlin.jvm.internal.ALambdaS110S0400000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS110S0400000_32 aLambdaS110S0400000_32, Object obj) {
        String str;
        String str2;
        Optional croppedFrame = (Optional) obj;
        Intrinsics.checkNotNullParameter(croppedFrame, "croppedFrame");
        Object obj2 = (Bitmap) aLambdaS110S0400000_32.l0;
        Object obj3 = croppedFrame.LIZ;
        if (obj3 != null) {
            obj2 = obj3;
        }
        Bitmap bitmap = (Bitmap) obj2;
        ((Ref.LongRef) aLambdaS110S0400000_32.l1).element = System.currentTimeMillis();
        C1624700sGv c1624700sGv = ((ImageRecognitionTask) aLambdaS110S0400000_32.l3).LJIILL;
        long j = ((Ref.LongRef) aLambdaS110S0400000_32.l1).element;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS110S0400000_32.l2;
        c1624700sGv.LJIIIIZZ = j - longRef.element;
        longRef.element = j;
        ImageRecognitionUtil imageRecognitionUtil = ImageRecognitionUtil.LIZ;
        Intrinsics.checkNotNull(bitmap);
        int iLIZJ = ((ImageRecognitionTask) aLambdaS110S0400000_32.l3).LIZ.LIZJ();
        imageRecognitionUtil.getClass();
        Pair pairLIZ = ImageRecognitionUtil.LIZ(iLIZJ, bitmap);
        byte[] imageData = (byte[]) pairLIZ.getFirst();
        Object format = pairLIZ.getSecond();
        ((ImageRecognitionTask) aLambdaS110S0400000_32.l3).LJIILL.LIZ = bitmap;
        ((Ref.LongRef) aLambdaS110S0400000_32.l1).element = System.currentTimeMillis();
        C1624700sGv c1624700sGv2 = ((ImageRecognitionTask) aLambdaS110S0400000_32.l3).LJIILL;
        long j2 = ((Ref.LongRef) aLambdaS110S0400000_32.l1).element;
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS110S0400000_32.l2;
        c1624700sGv2.LJIIIZ = j2 - longRef2.element;
        longRef2.element = j2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            Observable observableError = Observable.error(new IllegalStateException("roomContext is null"));
            Intrinsics.checkNotNull(observableError);
            return observableError;
        }
        long roomId = roomContextLIZLLL.getRoom().getValue().getRoomId();
        long streamId = roomContextLIZLLL.getRoom().getValue().getStreamId();
        ImageRecognitionTask imageRecognitionTask = (ImageRecognitionTask) aLambdaS110S0400000_32.l3;
        C1624700sGv c1624700sGv3 = imageRecognitionTask.LJIILL;
        long j3 = imageRecognitionTask.LJIIIZ;
        c1624700sGv3.LJIILIIL = j3;
        C1624750sH0 c1624750sH0 = ImageRecognitionRetrofitApi.LIZ;
        int i = imageRecognitionTask.LIZIZ;
        c1624750sH0.getClass();
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        Intrinsics.checkNotNullParameter(format, "format");
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(roomId));
        map.put("stream_id", String.valueOf(streamId));
        map.put(Scene.SCENE_SERVICE, String.valueOf(i));
        map.put("request_id", String.valueOf(j3));
        map.put("width", String.valueOf(width));
        map.put("height", String.valueOf(height));
        if (format == Bitmap.CompressFormat.JPEG) {
            str = "stream.jpg";
            str2 = "image/jpeg";
        } else {
            str = "stream.png";
            str2 = "image/png";
        }
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);
        builder.addFormDataPart("image", str, RequestBody.create(MediaType.parse(str2), imageData));
        MultipartBody multipartBodyBuild = builder.build();
        ImageRecognitionRetrofitApi imageRecognitionRetrofitApi = (ImageRecognitionRetrofitApi) LiveClient.get().getService(ImageRecognitionRetrofitApi.class);
        Intrinsics.checkNotNull(multipartBodyBuild);
        return imageRecognitionRetrofitApi.recognition(map, multipartBodyBuild);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0400000_32(DanmakuCarnivalTrayManager danmakuCarnivalTrayManager, ChatCarnivalView chatCarnivalView, InterfaceC915640ZpH interfaceC915640ZpH, DanmakuCarnivalTrayManager.DanmakuCarnivalListener danmakuCarnivalListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = danmakuCarnivalTrayManager;
        this.l1 = chatCarnivalView;
        this.l0 = interfaceC915640ZpH;
        this.l3 = danmakuCarnivalListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0400000_32(Room room, RoomContext roomContext, RoomChatChannelCreator roomChatChannelCreator, InterfaceC1580710r7y interfaceC1580710r7y, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.l2 = roomContext;
        this.l3 = roomChatChannelCreator;
        this.l0 = interfaceC1580710r7y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S0400000_32(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, MatchShareParam matchShareParam, CollectionItem collectionItem, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = fragmentActivity;
        this.l3 = fragmentActivity2;
        this.l1 = matchShareParam;
        this.l2 = collectionItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0400000_32(C1615520s27 c1615520s27, Uri uri, LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, IBannerInfo iBannerInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1615520s27;
        this.l2 = uri;
        this.l3 = liveInteractiveAnnieXHelper;
        this.l0 = iBannerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S0400000_32(LandscapeShareFragment landscapeShareFragment, LandscapeShareFragment landscapeShareFragment2, FragmentActivity fragmentActivity, Ref.ObjectRef<CollectionItem> objectRef, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = landscapeShareFragment;
        this.l2 = landscapeShareFragment2;
        this.l1 = fragmentActivity;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0400000_32(Bitmap bitmap, Ref.LongRef longRef, ImageRecognitionTask imageRecognitionTask, Ref.LongRef longRef2, int i) {
        super(1);
        this.$t = i;
        this.l0 = bitmap;
        this.l1 = longRef;
        this.l3 = imageRecognitionTask;
        this.l2 = longRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S0400000_32(FrameLayout frameLayout, FrameLayout frameLayout2, C1627450sLM c1627450sLM, IconServiceImpl<STATE> iconServiceImpl, Disposable disposable) {
        super(1);
        this.$t = disposable;
        this.l0 = frameLayout;
        this.l2 = frameLayout2;
        this.l3 = c1627450sLM;
        this.l1 = iconServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S0400000_32(ToolbarPlatformService toolbarPlatformService, ToolbarPlatformService toolbarPlatformService2, DataCenter dataCenter, IRoom iRoom, Function2<? super String, ? super ILiveToolbarData, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l3 = toolbarPlatformService;
        this.l0 = toolbarPlatformService2;
        this.l2 = dataCenter;
        this.l1 = iRoom;
    }
}
