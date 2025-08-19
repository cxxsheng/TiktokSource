package kotlin.jvm.internal;

import android.app.Activity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper$startSharePhotosToDaily$1$3$3;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS2S1310000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1310000_12 aLambdaS2S1310000_12, Object obj) {
        final JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final boolean z = aLambdaS2S1310000_12.z4;
        final Conversation conversation = (Conversation) aLambdaS2S1310000_12.l1;
        final SessionInfo sessionInfo = (SessionInfo) aLambdaS2S1310000_12.l3;
        final String str = aLambdaS2S1310000_12.s0;
        final Map map = (Map) aLambdaS2S1310000_12.l2;
        Task.call(new Callable() { // from class: X.0KK4
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String str2;
                String str3;
                String str4;
                Map<String, String> localKV;
                try {
                    if (z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    String strLJJZZI = ConversationExtKt.LJJZZI(conversation);
                    Conversation conversation2 = conversation;
                    if (conversation2 != null && (localKV = conversation2.getLocalKV()) != null) {
                        str3 = localKV.get("a:pet_ai_chat_style");
                    } else {
                        str3 = null;
                    }
                    SessionInfo sessionInfo2 = sessionInfo;
                    if (sessionInfo2 != null && sessionInfo2.getFromHalfScreen()) {
                        str4 = "chat_half";
                    } else {
                        str4 = "chat";
                    }
                    String str5 = str;
                    JSONObject jSONObject = it;
                    Map<String, String> map2 = map;
                    jSONObject.put("if_at_ai_pet", str2);
                    if (strLJJZZI != null) {
                        jSONObject.put("pet_name", strLJJZZI);
                    }
                    if (str3 != null) {
                        jSONObject.put("pet_chat_style", str3);
                    }
                    jSONObject.put("enter_from", str4);
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                    C1866710yZG.LJI(str5, jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.LoggerKt$logSendAtMessageForPetAI$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.LIZJ("mobAtPetAI fail, e is " + e);
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1310000_12 aLambdaS2S1310000_12, Object obj) {
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BizData bizData = it.getBizData();
        if (bizData != null) {
            bizData.setReactId(aLambdaS2S1310000_12.s0);
        }
        BizData bizData2 = it.getBizData();
        if (bizData2 != null) {
            bizData2.setCategoryDA(29);
        }
        IVideoComposerService iVideoComposerServiceVideoComposerService = ((IExternalService) aLambdaS2S1310000_12.l3).videoComposerService();
        if (!aLambdaS2S1310000_12.z4) {
            iVideoComposerServiceVideoComposerService.preview((Activity) aLambdaS2S1310000_12.l1, it, new ALambdaS896S0100000_12((ShareImageToStoryModel) aLambdaS2S1310000_12.l2, 555), AFLambdaS365S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        } else {
            it.setLandingBack(false);
            iVideoComposerServiceVideoComposerService.silentPublish((Activity) aLambdaS2S1310000_12.l1, it, new ShareToDailyHelper$startSharePhotosToDaily$1$3$3((ShareImageToStoryModel) aLambdaS2S1310000_12.l2, null), AFLambdaS425S0000000_12.get$arr$(18));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1310000_12 aLambdaS2S1310000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((List) aLambdaS2S1310000_12.l2, (List<MediaModel>) aLambdaS2S1310000_12.l1, (Activity) 324)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((Map) aLambdaS2S1310000_12.l3, (Map<String, Object>) 944)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS22S0010000_12(aLambdaS2S1310000_12.z4, 13)));
        creation.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS63S1000000_12(aLambdaS2S1310000_12.s0, 158)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1310000_12(boolean z, boolean z2, Conversation conversation, SessionInfo sessionInfo, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.z4 = z;
        this.l1 = z2;
        this.l3 = conversation;
        this.s0 = sessionInfo;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1310000_12(List list, List<MediaModel> list2, Activity activity, Map<String, String> map, boolean z, String str) {
        super(1);
        this.$t = str;
        this.l2 = list;
        this.l1 = list2;
        this.l3 = activity;
        this.z4 = map;
        this.s0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1310000_12(String str, IExternalService iExternalService, boolean z, Activity activity, ShareImageToStoryModel shareImageToStoryModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = iExternalService;
        this.z4 = z;
        this.l1 = activity;
        this.l2 = shareImageToStoryModel;
    }
}
