package kotlin.jvm.internal;

import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3700000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3700000_9 aLambdaS0S3700000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS0S3700000_9(aLambdaS0S3700000_9.s0, aLambdaS0S3700000_9.s1, (String) aLambdaS0S3700000_9.l5, (MusicDetailFragmentData) aLambdaS0S3700000_9.l6, (Map<String, String>) aLambdaS0S3700000_9.l3, (HashMap<String, Object>) aLambdaS0S3700000_9.l7, (RecordPresetResource) aLambdaS0S3700000_9.s2, (String) aLambdaS0S3700000_9.l8, (ReuseMobParamModel) aLambdaS0S3700000_9.l4, (Aweme) aLambdaS0S3700000_9.l9, (List<? extends InteractStickerStruct>) 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3700000_9 aLambdaS0S3700000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS0S3700000_9.s0);
        bizData.setShootWay("single_song");
        bizData.setShootEnterFrom("single_song");
        bizData.setShootEnterMethod(aLambdaS0S3700000_9.s1);
        bizData.setEnterFrom("single_song");
        bizData.setEnterMethod(aLambdaS0S3700000_9.s1);
        bizData.setShootPreviousPage(((MusicDetailFragmentData) aLambdaS0S3700000_9.l5).getShootPreviousPage());
        bizData.setCoreTrackParams((Map) aLambdaS0S3700000_9.l6);
        bizData.activity(new ALambdaS893S0100000_9((HashMap) aLambdaS0S3700000_9.l3, (HashMap<String, Object>) 242));
        bizData.mainShoot(new ALambdaS10S1500000_28((RecordPresetResource) aLambdaS0S3700000_9.l7, (RecordPresetResource) aLambdaS0S3700000_9.s2, (String) aLambdaS0S3700000_9.l8, (ReuseMobParamModel) aLambdaS0S3700000_9.l5, (MusicDetailFragmentData) aLambdaS0S3700000_9.l4, (Aweme) aLambdaS0S3700000_9.l9, (List<? extends InteractStickerStruct>) 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S3700000_9 aLambdaS0S3700000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS135S1100000_9(aLambdaS0S3700000_9.s0, (TEImageFactory.ImageInfo) aLambdaS0S3700000_9.l6, 33));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        pack.aiCreationComposer(new ALambdaS0S3600000_9((AIGCLoraUnifyToEditPageJumper) aLambdaS0S3700000_9.l9, (AIGCLoraUnifyToEditPageJumper) aLambdaS0S3700000_9.s1, (String) aLambdaS0S3700000_9.l5, (Effect) aLambdaS0S3700000_9.s2, aLambdaS0S3700000_9.s0, (String) aLambdaS0S3700000_9.l4, (AIGCUGCLORAData) aLambdaS0S3700000_9.l3, (AIGCMobData) aLambdaS0S3700000_9.l8, (List<String>) aLambdaS0S3700000_9.l7, (List<AICreationInfiniAvatar>) 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3700000_9(String str, String str2, TEImageFactory.ImageInfo imageInfo, AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper, String str3, Effect effect, String str4, AIGCUGCLORAData aIGCUGCLORAData, AIGCMobData aIGCMobData, List<String> list, List<AICreationInfiniAvatar> list2) {
        super(1);
        this.$t = list2;
        this.s0 = str;
        this.l6 = str2;
        this.l9 = imageInfo;
        this.s1 = aIGCLoraUnifyToEditPageJumper;
        this.l5 = str3;
        this.s2 = effect;
        this.l4 = str4;
        this.l3 = aIGCUGCLORAData;
        this.l8 = aIGCMobData;
        this.l7 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3700000_9(String str, String str2, String str3, MusicDetailFragmentData musicDetailFragmentData, Map<String, String> map, HashMap<String, Object> map2, RecordPresetResource recordPresetResource, String str4, ReuseMobParamModel reuseMobParamModel, Aweme aweme, List<? extends InteractStickerStruct> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.s1 = str2;
        this.l5 = str3;
        this.l6 = musicDetailFragmentData;
        this.l3 = map;
        this.l7 = map2;
        this.s2 = recordPresetResource;
        this.l8 = str4;
        this.l4 = reuseMobParamModel;
        this.l9 = aweme;
    }
}
