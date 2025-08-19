package kotlin.jvm.internal;

import X.C0B2E;
import X.C0BBM;
import X.C0BBP;
import X.C0BBR;
import X.C0BBU;
import X.C0CB7;
import X.C12M5;
import X.C309430Bxq;
import android.os.Bundle;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS11S1110000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1110000_6 aLambdaS11S1110000_6, Object obj) throws JSONException {
        String strLJJLI;
        List<IAnchorLinkUserBridge> linkedUsers;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers2;
        C12M5 c12m5 = (C12M5) obj;
        VoiceChatMuteManager voiceChatMuteManager = (VoiceChatMuteManager) aLambdaS11S1110000_6.l1;
        voiceChatMuteManager.h = false;
        InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - voiceChatMuteManager.n, aLambdaS11S1110000_6.s0, c12m5.logId);
        String str = aLambdaS11S1110000_6.s0;
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iUnSilenceResponseBridge != null && (linkedUsers2 = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
        } else {
            strLJJLI = null;
        }
        IUnSilenceResponseBridge iUnSilenceResponseBridge2 = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge2 != null && (linkerContentMap = iUnSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLLLLLL(str, "ktv_forceUnSilence", strLJJLI, string);
        ((VoiceChatMuteManager) aLambdaS11S1110000_6.l1).e.qe(false, "force UnSilence");
        MutableLiveData<Boolean> mutableLiveData = ((VoiceChatMuteManager) aLambdaS11S1110000_6.l1).l;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        ((VoiceChatMuteManager) aLambdaS11S1110000_6.l1).d.lambda$put$1("data_self_is_silenced", bool);
        IUnSilenceResponseBridge iUnSilenceResponseBridge3 = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge3 != null && (linkedUsers = iUnSilenceResponseBridge3.getLinkedUsers()) != null) {
            ((VoiceChatMuteManager) aLambdaS11S1110000_6.l1).c.A(linkedUsers, ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), "ktv forceUnSilence");
        }
        ALogger.i("voice_chat", "forceUnSilence success");
        if (aLambdaS11S1110000_6.z2) {
            ToastUtil.centerToast(R.string.__res_0x7f11a22a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1110000_6 aLambdaS11S1110000_6, Object obj) {
        Room room;
        Pair pair = (Pair) obj;
        if (pair == null) {
            ((C0BBM) aLambdaS11S1110000_6.l1).LJFF = false;
        } else {
            ((C0BBM) aLambdaS11S1110000_6.l1).LJ = (FeedExtra) pair.second;
            Object obj2 = pair.first;
            if (obj2 != null && !((List) obj2).isEmpty()) {
                C0BBM c0bbm = (C0BBM) aLambdaS11S1110000_6.l1;
                Object first = pair.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                List<FeedItem> list = (List) first;
                Object second = pair.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                FeedExtra feedExtra = (FeedExtra) second;
                c0bbm.getClass();
                C0BBU c0bbu = null;
                if (!list.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (FeedItem feedItem : list) {
                        if (feedItem.item == null) {
                            try {
                                feedItem.item = feedItem.getRoom();
                                C0BBM.LIZ(feedItem);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.liv553", "paro", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        C0B2E c0b2e = feedItem.item;
                        if ((c0b2e instanceof Room) && (room = (Room) c0b2e) != null) {
                            room.isFromRecommendCard = feedItem.isRecommendCard;
                            room.liveReason = feedItem.liveReason;
                            Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                            if (feedItem.isPseudoLiving) {
                                bundleLIZJ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
                            }
                            hashSet.add(Long.valueOf(room.getId()));
                            C0B2E c0b2e2 = feedItem.item;
                            Intrinsics.checkNotNull(c0b2e2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                            Room _room = (Room) c0b2e2;
                            Intrinsics.checkNotNullParameter(_room, "_room");
                            C0BBP c0bbp = new C0BBP();
                            c0bbp.LJ = _room;
                            String requestId = _room.getRequestId();
                            Intrinsics.checkNotNullExpressionValue(requestId, "getRequestId(...)");
                            c0bbp.LIZJ = requestId;
                            c0bbp.LIZJ(String.valueOf(_room.mGroupId));
                            Room roomLIZIZ = c0bbp.LIZIZ();
                            if (roomLIZIZ != null) {
                                roomLIZIZ.isFromRecommendCard = true;
                            }
                            try {
                                Object objFromJson = GsonHelper.get().fromJson(_room.getLog_pb(), JsonObject.class);
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                JsonObject jsonObject = (JsonObject) objFromJson;
                                Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
                                c0bbp.LIZLLL = jsonObject;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.sea.im.sea.mo.liv511", "wrarotaw", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            C0BBR c0bbr = new C0BBR();
                            c0bbr.LIZIZ(c0bbp);
                            arrayList.add(c0bbr);
                        }
                    }
                    c0bbu = new C0BBU();
                    c0bbu.LJII = feedExtra;
                    c0bbu.LJIILIIL(arrayList);
                    c0bbu.LJIILJJIL(feedExtra.LIZ());
                    c0bbu.LJIIJJI(feedExtra.g);
                    c0bbu.LJIIL();
                }
                C0BBM c0bbm2 = (C0BBM) aLambdaS11S1110000_6.l1;
                c0bbm2.LJFF = false;
                if (c0bbu != null) {
                    c0bbm2.LIZ.LIZIZ(c0bbu, aLambdaS11S1110000_6.z2, aLambdaS11S1110000_6.s0);
                } else {
                    c0bbm2.LIZ.LIZJ();
                }
            } else {
                ((C0BBM) aLambdaS11S1110000_6.l1).LJFF = false;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1110000_6(VoiceChatMuteManager voiceChatMuteManager, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = voiceChatMuteManager;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1110000_6(C0BBM c0bbm, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0bbm;
        this.z2 = z;
        this.s0 = str;
    }
}
