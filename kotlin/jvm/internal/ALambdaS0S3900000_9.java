package kotlin.jvm.internal;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3900000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l10;
    public Object l11;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3900000_9 aLambdaS0S3900000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(AFLambdaS362S0000000_9.get$arr$(168)));
        creation.setDataConfig(CreationDslKt.dataConfig(new ALambdaS893S0100000_9((MusicDetailFragmentData) aLambdaS0S3900000_9.l7, 245)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS0S3900000_9(aLambdaS0S3900000_9.s0, (String) aLambdaS0S3900000_9.l3, (Activity) aLambdaS0S3900000_9.s1, (String) aLambdaS0S3900000_9.l7, (MusicDetailFragmentData) aLambdaS0S3900000_9.l8, (Map<String, String>) aLambdaS0S3900000_9.l4, (HashMap<String, Object>) aLambdaS0S3900000_9.l9, (RecordPresetResource) aLambdaS0S3900000_9.s2, (String) aLambdaS0S3900000_9.l10, (ReuseMobParamModel) aLambdaS0S3900000_9.l6, (Aweme) aLambdaS0S3900000_9.l11, (List<? extends InteractStickerStruct>) aLambdaS0S3900000_9.l5, (Boolean) 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3900000_9 aLambdaS0S3900000_9, Object obj) {
        String stringExtra;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setDisableShootMob(Boolean.TRUE);
        bizData.setCreationId(aLambdaS0S3900000_9.s0);
        bizData.setShootWay("single_song");
        Intent intent = ((Activity) aLambdaS0S3900000_9.l3).getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("extra_music_from")) == null) {
            stringExtra = "";
        }
        if (Intrinsics.areEqual("coin_task", stringExtra)) {
            bizData.setShootWay(stringExtra);
        }
        bizData.setEnterFrom("single_song");
        bizData.setShootEnterFrom("single_song");
        bizData.setEnterMethod(aLambdaS0S3900000_9.s1);
        bizData.setShootEnterMethod(aLambdaS0S3900000_9.s1);
        bizData.setShootPreviousPage(((MusicDetailFragmentData) aLambdaS0S3900000_9.l7).getShootPreviousPage());
        bizData.setCoreTrackParams((Map) aLambdaS0S3900000_9.l8);
        bizData.setShootPreviousPage(((MusicDetailFragmentData) aLambdaS0S3900000_9.l7).getFrom());
        bizData.activity(new ALambdaS482S0200000_9((Activity) aLambdaS0S3900000_9.l3, (Activity) aLambdaS0S3900000_9.l4, (HashMap<String, Object>) 45));
        bizData.mainShoot(new ALambdaS1S1600000_28((RecordPresetResource) aLambdaS0S3900000_9.l9, (RecordPresetResource) aLambdaS0S3900000_9.s2, (String) aLambdaS0S3900000_9.l10, (ReuseMobParamModel) aLambdaS0S3900000_9.l7, (MusicDetailFragmentData) aLambdaS0S3900000_9.l6, (Aweme) aLambdaS0S3900000_9.l11, (List<? extends InteractStickerStruct>) aLambdaS0S3900000_9.l5, (Boolean) 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3900000_9(MusicDetailFragmentData musicDetailFragmentData, MusicDetailFragmentData musicDetailFragmentData2, String str, Activity activity, String str2, Map<String, String> map, HashMap<String, Object> map2, RecordPresetResource recordPresetResource, String str3, ReuseMobParamModel reuseMobParamModel, Aweme aweme, List<? extends InteractStickerStruct> list, Boolean bool) {
        super(1);
        this.$t = bool;
        this.l7 = musicDetailFragmentData;
        this.s0 = musicDetailFragmentData2;
        this.l3 = str;
        this.s1 = activity;
        this.l8 = str2;
        this.l4 = map;
        this.l9 = map2;
        this.s2 = recordPresetResource;
        this.l10 = str3;
        this.l6 = reuseMobParamModel;
        this.l11 = aweme;
        this.l5 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3900000_9(String str, String str2, Activity activity, String str3, MusicDetailFragmentData musicDetailFragmentData, Map<String, String> map, HashMap<String, Object> map2, RecordPresetResource recordPresetResource, String str4, ReuseMobParamModel reuseMobParamModel, Aweme aweme, List<? extends InteractStickerStruct> list, Boolean bool) {
        super(1);
        this.$t = bool;
        this.s0 = str;
        this.l3 = str2;
        this.s1 = activity;
        this.l7 = str3;
        this.l8 = musicDetailFragmentData;
        this.l4 = map;
        this.l9 = map2;
        this.s2 = recordPresetResource;
        this.l10 = str4;
        this.l6 = reuseMobParamModel;
        this.l11 = aweme;
        this.l5 = list;
    }
}
