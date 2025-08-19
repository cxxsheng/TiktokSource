package kotlin.jvm.internal;

import X.C0RBE;
import X.C1846380y2T;
import X.C1866710yZG;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS4S3200000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S3200000_12 aLambdaS4S3200000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS137S1100000_12(aLambdaS4S3200000_12.s2, (String) aLambdaS4S3200000_12.l3, (List<String>) 8)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS34S2100000_12((MomentMemoryManager) aLambdaS4S3200000_12.l4, aLambdaS4S3200000_12.s1, aLambdaS4S3200000_12.s0, 2)));
        creation.setComposerFeature(CreationDslKt.composerFeature(AFLambdaS365S0000000_12.get$arr$(BuildConfig.VERSION_CODE)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S3200000_12 aLambdaS4S3200000_12, Object obj) throws JSONException {
        String str;
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject(BtmExtKt.toMap(params));
        String str2 = aLambdaS4S3200000_12.s0;
        String str3 = aLambdaS4S3200000_12.s1;
        String str4 = aLambdaS4S3200000_12.s2;
        Conversation conversation = (Conversation) aLambdaS4S3200000_12.l3;
        Map map = (Map) aLambdaS4S3200000_12.l4;
        jSONObject.put("action_type", str2);
        if (str3 != null) {
            jSONObject.put("button_name", str3);
        }
        jSONObject.put("enter_from", str4);
        jSONObject.put("enter_method", "pet_elf_widget_menu");
        if (C1846380y2T.LIZIZ.LIZIZ().LIZLLL(conversation)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_open_ai_chat", str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        C1866710yZG.LJI("streak_monster_long_press", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S3200000_12 aLambdaS4S3200000_12, Object obj) {
        String str;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS4S3200000_12.l4;
        if (shortVideoContext != null && (str = shortVideoContext.F) != null) {
            videoComposer.setCreationId(str);
        }
        videoComposer.canvas(new ALambdaS63S1000000_12(aLambdaS4S3200000_12.s0, 132));
        videoComposer.music(AFLambdaS365S0000000_12.get$arr$(701));
        if (!C0RBE.LIZ()) {
            videoComposer.bizData(new ALambdaS34S2100000_12(aLambdaS4S3200000_12.s1, aLambdaS4S3200000_12.s2, (String) aLambdaS4S3200000_12.l3, (List<ScanResultCrop>) 15));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S3200000_12(String str, String str2, List<String> list, MomentMemoryManager momentMemoryManager, String str3, String str4) {
        super(1);
        this.$t = str4;
        this.s2 = str;
        this.l3 = str2;
        this.l4 = list;
        this.s1 = momentMemoryManager;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S3200000_12(String str, String str2, String str3, String str4, Conversation conversation, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.l3 = str4;
        this.l4 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S3200000_12(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, String str, String str2, String str3, List<ScanResultCrop> list) {
        super(1);
        this.$t = list;
        this.l4 = shortVideoContext;
        this.s0 = shortVideoContext2;
        this.s1 = str;
        this.s2 = str2;
        this.l3 = str3;
    }
}
