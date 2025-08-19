package kotlin.jvm.internal;

import X.C0C4G;
import X.C0C4H;
import X.C0C4P;
import X.C0C4Q;
import X.C12M5;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C21248617yr;
import X.C274780Aj3;
import X.C302880BnH;
import X.C302890BnI;
import X.C303080Bnb;
import X.C309360Bxj;
import X.C311980C4r;
import X.C312780C7t;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.IVideoShareMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchResultTag;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS0S0211100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0211100_6 aLambdaS0S0211100_6, Object obj) {
        long jLongValue;
        long jLongValue2;
        String string;
        String string2;
        String ownerUserIdString;
        Long lValueOf;
        IRoom value;
        IRoom value2;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((C0C4G) aLambdaS0S0211100_6.l1).a.setValue(C0C4Q.LIZ);
        IVideoShareMessage iVideoShareMessage = (IVideoShareMessage) C21248617yr.LIZLLL(IVideoShareMessage.class);
        Long lLIZIZ = ((C311980C4r) c941030aUE.data).LIZIZ();
        long jLongValue3 = 0;
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        iVideoShareMessage.setItemId(jLongValue);
        Long lLIZJ = ((C311980C4r) c941030aUE.data).LIZJ();
        if (lLIZJ != null) {
            jLongValue2 = lLIZJ.longValue();
        } else {
            jLongValue2 = 0;
        }
        iVideoShareMessage.setItemType(jLongValue2);
        iVideoShareMessage.setTitle(((C311980C4r) c941030aUE.data).LJ());
        iVideoShareMessage.setBaseUser(((C311980C4r) c941030aUE.data).LJFF());
        Long lLIZIZ2 = ((C311980C4r) c941030aUE.data).LIZIZ();
        if (lLIZIZ2 != null) {
            string = lLIZIZ2.toString();
        } else {
            string = null;
        }
        iVideoShareMessage.setItemIdStr(string);
        Long lLIZJ2 = ((C311980C4r) c941030aUE.data).LIZJ();
        if (lLIZJ2 != null) {
            string2 = lLIZJ2.toString();
        } else {
            string2 = null;
        }
        iVideoShareMessage.setItemTypeStr(string2);
        Long lLIZLLL = ((C311980C4r) c941030aUE.data).LIZLLL();
        if (lLIZLLL != null) {
            jLongValue3 = lLIZLLL.longValue();
        }
        ICommonMessageData iCommonMessageData = (ICommonMessageData) C21248617yr.LIZLLL(ICommonMessageData.class);
        iCommonMessageData.setRoomId(aLambdaS0S0211100_6.j4);
        iCommonMessageData.setMessageId(jLongValue3);
        IText iTextLIZ = ((C311980C4r) c941030aUE.data).LIZ();
        if (iTextLIZ != null) {
            iCommonMessageData.setDisplayText(iTextLIZ);
        }
        iCommonMessageData.setShowMsg(true);
        iCommonMessageData.setMethod("WebcastVideoShareMessage");
        iVideoShareMessage.setBaseMessage(iCommonMessageData);
        iVideoShareMessage.setPin(aLambdaS0S0211100_6.z2);
        iVideoShareMessage.setMessageMethod("WebcastVideoShareMessage");
        ((C0C4G) aLambdaS0S0211100_6.l1).a.setValue(new C0C4P(iVideoShareMessage));
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            ownerUserIdString = value2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        Long lLIZIZ3 = ((C0C4H) aLambdaS0S0211100_6.l0).LIZIZ();
        int i = aLambdaS0S0211100_6.i3;
        if (ownerUserIdString != null && lValueOf != null && lLIZIZ3 != null) {
            long jLongValue4 = lLIZIZ3.longValue();
            long jLongValue5 = lValueOf.longValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
            linkedHashMap.put("anchor_id", ownerUserIdString);
            linkedHashMap.put("room_id", String.valueOf(jLongValue5));
            C303080Bnb.LIZIZ(linkedHashMap);
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) C303080Bnb.LIZ;
            Object obj2 = linkedHashMap2.get(Integer.valueOf(i));
            if (obj2 == null) {
                obj2 = "";
            }
            linkedHashMap.put("tab_send", obj2);
            linkedHashMap.put("video_id", String.valueOf(jLongValue4));
            MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_send_success", linkedHashMap, new Object[0]);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_video_comment_send_success: tab_send=");
            sb.append((String) linkedHashMap2.get(Integer.valueOf(i)));
            sb.append(", video_id=");
            sb.append(jLongValue4);
            ALogger.i("LiveVideoCommentPlayLog", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0211100_6 aLambdaS0S0211100_6, Object obj) throws JSONException {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        Object obj2;
        Object obj3;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS0S0211100_6.i3;
        long j = aLambdaS0S0211100_6.j4;
        String logId = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("match_type", C312780C7t.LIZJ(i));
        jSONObject.put("match_scene", "fast_match");
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.FastMatchApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), logId, jSONObject);
        boolean z = ((ChatMatchViewModel) aLambdaS0S0211100_6.l1).q;
        String str = "voice_live";
        String str2 = "anchor";
        if (z) {
            IRoom iRoom = (IRoom) aLambdaS0S0211100_6.l0;
            String matchType = C302890BnI.LIZIZ(Boolean.valueOf(aLambdaS0S0211100_6.z2), Integer.valueOf(aLambdaS0S0211100_6.i3)).getValue();
            Intrinsics.checkNotNullParameter(matchType, "matchType");
            HashMap map = new HashMap();
            if (iRoom != null) {
                if (iRoom.isLiveTypeAudio()) {
                    obj3 = "voice_live";
                } else {
                    obj3 = "video_live";
                }
                map.put("live_type", obj3);
            }
            String requestId = null;
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
            map.put("request_page", ChatMatchWidget.q);
            map.put("match_type", matchType);
            map.put("match_enter_from", C302890BnI.LIZ());
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                obj2 = "anchor";
            } else {
                obj2 = "user";
            }
            map.put("user_type", obj2);
            if (iRoom != null) {
                requestId = iRoom.getRequestId();
            }
            TalkRoomLogUtils.LL(requestId, map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_connection_match_apply", map, iRoom, C274780Aj3.class);
            ((ChatMatchViewModel) aLambdaS0S0211100_6.l1).q = false;
        }
        IFastMatchData iFastMatchData = (IFastMatchData) c12m5.LIZJ;
        if (iFastMatchData != null) {
            ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) aLambdaS0S0211100_6.l1;
            IRoom iRoom2 = (IRoom) aLambdaS0S0211100_6.l0;
            int i2 = aLambdaS0S0211100_6.i3;
            boolean z2 = aLambdaS0S0211100_6.z2;
            if (iFastMatchData.getStopMatch()) {
                ToastUtil.centerToast(iFastMatchData.getToast());
                chatMatchViewModel.e.setValue(Boolean.FALSE);
                CompositeDisposable compositeDisposable3 = chatMatchViewModel.w;
                if (compositeDisposable3 != null) {
                    compositeDisposable3.clear();
                }
            } else if (iFastMatchData.getMatchedRoomId() > 0 && iFastMatchData.getMatchedUser() != null) {
                chatMatchViewModel.e.setValue(Boolean.FALSE);
                CompositeDisposable compositeDisposable4 = chatMatchViewModel.w;
                if (compositeDisposable4 != null) {
                    compositeDisposable4.clear();
                }
                chatMatchViewModel.d.setValue(iFastMatchData);
                chatMatchViewModel.dl1(false);
                final Ref.LongRef longRef = new Ref.LongRef();
                long countDownSeconds = iFastMatchData.getCountDownSeconds();
                longRef.element = countDownSeconds;
                if (countDownSeconds <= 0) {
                    countDownSeconds = chatMatchViewModel.p;
                }
                longRef.element = countDownSeconds;
                chatMatchViewModel.g.setValue(Integer.valueOf((int) countDownSeconds));
                if (!chatMatchViewModel.v) {
                    Disposable disposable = chatMatchViewModel.s;
                    if (disposable != null && (compositeDisposable2 = chatMatchViewModel.w) != null) {
                        compositeDisposable2.remove(disposable);
                    }
                    Observable<R> map2 = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(longRef.element + 1).map(new AFunctionS440S0100000_6(new Function1<Long, Long>() { // from class: com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel$startWait$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Long invoke(Long l) {
                            return Long.valueOf(longRef.element - l.longValue());
                        }
                    }, 20));
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Disposable disposableSubscribe = map2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(chatMatchViewModel, 432), 207));
                    chatMatchViewModel.s = disposableSubscribe;
                    if (disposableSubscribe != null && (compositeDisposable = chatMatchViewModel.w) != null) {
                        compositeDisposable.add(disposableSubscribe);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<IFastMatchResultTag> resultTagList = iFastMatchData.getResultTagList();
                if (resultTagList != null) {
                    for (IFastMatchResultTag iFastMatchResultTag : resultTagList) {
                        linkedHashMap.put(iFastMatchResultTag.getTagName(), iFastMatchResultTag.getValue());
                    }
                }
                C302880BnH.LIZIZ = linkedHashMap;
                if (iFastMatchData.getLinkedUser() != null) {
                    C302880BnH.LIZLLL = r0.size() - 1;
                }
                String matchType2 = C302890BnI.LIZIZ(Boolean.valueOf(z2), Integer.valueOf(i2)).getValue();
                long jCurrentTimeMillis = System.currentTimeMillis() - chatMatchViewModel.r;
                Intrinsics.checkNotNullParameter(matchType2, "matchType");
                HashMap map3 = new HashMap();
                if (iRoom2 != null) {
                    if (!iRoom2.isLiveTypeAudio()) {
                        str = "video_live";
                    }
                    map3.put("live_type", str);
                }
                String requestId2 = null;
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map3);
                map3.put("request_page", ChatMatchWidget.q);
                map3.put("match_type", matchType2);
                map3.put("duration", String.valueOf(jCurrentTimeMillis));
                map3.put("match_enter_from", C302890BnI.LIZ());
                if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                    str2 = "user";
                }
                map3.put("user_type", str2);
                if (iRoom2 != null) {
                    requestId2 = iRoom2.getRequestId();
                }
                TalkRoomLogUtils.LL(requestId2, map3);
                TalkRoomLogUtils.LJLLJ(map3, 105, matchType2, false, 8);
                MiddlewareLiveLogger.inst().sendLog("livesdk_connection_match_success", map3, iRoom2, C274780Aj3.class);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0211100_6(C0C4G c0c4g, long j, boolean z, C0C4H c0c4h, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c0c4g;
        this.j4 = j;
        this.z2 = z;
        this.l0 = c0c4h;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0211100_6(int i, long j, ChatMatchViewModel chatMatchViewModel, IRoom iRoom, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.j4 = j;
        this.l1 = chatMatchViewModel;
        this.l0 = iRoom;
        this.z2 = z;
    }
}
