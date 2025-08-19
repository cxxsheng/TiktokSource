package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS6S2300000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2300000_9 aLambdaS6S2300000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS91S1200000_9(aLambdaS6S2300000_9.s1, (VEUtils.VEVideoFileInfo) aLambdaS6S2300000_9.l4, (CreationData) aLambdaS6S2300000_9.l2, 18));
        pack.setType(InfiniPackMode.SINGLE_VIDEO);
        pack.aiCreationComposer(new ALambdaS135S1100000_9((EditPageSlideEffectMobModel) aLambdaS6S2300000_9.l3, aLambdaS6S2300000_9.s0, 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S2300000_9 aLambdaS6S2300000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", (Integer) aLambdaS6S2300000_9.l4);
        creativeMobEvent.appendParam("duration", (Long) aLambdaS6S2300000_9.l2);
        creativeMobEvent.appendParam("error_code", (Integer) aLambdaS6S2300000_9.l3);
        creativeMobEvent.appendParam("error_msg", aLambdaS6S2300000_9.s0);
        creativeMobEvent.appendParam("video_url", aLambdaS6S2300000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2300000_9 aLambdaS6S2300000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS6S2300000_9.s0);
        bizData.setShootWay("single_song");
        bizData.setShootEnterFrom("single_song");
        bizData.setShootPreviousPage(((MusicDetailFragmentData) aLambdaS6S2300000_9.l3).getShootPreviousPage());
        bizData.setCoreTrackParams((Map) aLambdaS6S2300000_9.l4);
        bizData.activity(new ALambdaS893S0100000_9((HashMap) aLambdaS6S2300000_9.l2, (HashMap<String, Object>) 243));
        bizData.mainShoot(new ALambdaS153S1100000_28((MusicDetailFragmentData) aLambdaS6S2300000_9.l3, aLambdaS6S2300000_9.s1, 8));
        bizData.setEnterFrom("single_song");
        bizData.setEnterMethod("click_music_ai_upload");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S2300000_9(String str, String str2, MusicDetailFragmentData musicDetailFragmentData, Map<String, String> map, HashMap<String, Object> map2, String str3) {
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.l3 = str2;
        this.l4 = musicDetailFragmentData;
        this.l2 = map;
        this.s1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2300000_9(String str, VEUtils.VEVideoFileInfo vEVideoFileInfo, CreationData creationData, EditPageSlideEffectMobModel editPageSlideEffectMobModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l4 = vEVideoFileInfo;
        this.l2 = creationData;
        this.l3 = editPageSlideEffectMobModel;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2300000_9(Integer num, Long l, Integer num2, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l4 = num;
        this.l2 = l;
        this.l3 = num2;
        this.s0 = str;
        this.s1 = str2;
    }
}
