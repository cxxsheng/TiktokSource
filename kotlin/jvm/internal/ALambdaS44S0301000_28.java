package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS44S0301000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0301000_28 aLambdaS44S0301000_28, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS44S0301000_28.l2;
        musicDetailInterestViewHolder.h.Yk1(musicDetailInterestViewHolder.a, (MDMusic) musicDetailInterestViewHolder.o2(), (InsertCommonEntranceResponse) aLambdaS44S0301000_28.l0);
        MusicDetailInterestViewHolder musicDetailInterestViewHolder2 = (MusicDetailInterestViewHolder) aLambdaS44S0301000_28.l2;
        MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS44S0301000_28.l1;
        Integer num = musicDetailInterestViewHolder2.s;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        int i = aLambdaS44S0301000_28.i3;
        if (zBooleanValue) {
            str = "button";
        } else {
            str = "banner";
        }
        musicDetailInterestViewHolder2.p2("trends_page_mimic_entrance_click", musicDetailFragmentData, iIntValue, i, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("position", str)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0301000_28 aLambdaS44S0301000_28, Object obj) {
        String str;
        String str2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS44S0301000_28.l2;
        musicDetailInterestViewHolder.h.al1(musicDetailInterestViewHolder.a, (MDMusic) musicDetailInterestViewHolder.o2(), (InteractStickerStruct) aLambdaS44S0301000_28.l0);
        MusicDetailInterestViewHolder musicDetailInterestViewHolder2 = (MusicDetailInterestViewHolder) aLambdaS44S0301000_28.l2;
        MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS44S0301000_28.l1;
        int i = aLambdaS44S0301000_28.i3;
        Pair[] pairArr = new Pair[3];
        if (zBooleanValue) {
            str = "button";
        } else {
            str = "banner";
        }
        pairArr[0] = TuplesKt.to("position", str);
        pairArr[1] = TuplesKt.to("material_flash_mob_id", ((MusicDetailInterestViewHolder) aLambdaS44S0301000_28.l2).q);
        FlashMobInfoStruct flashMobInfoStruct = ((InteractStickerStruct) aLambdaS44S0301000_28.l0).flashMobInfo;
        if (flashMobInfoStruct != null) {
            str2 = flashMobInfoStruct.text;
        } else {
            str2 = null;
        }
        pairArr[2] = TuplesKt.to("material_flash_mob_title", str2);
        musicDetailInterestViewHolder2.p2("trends_page_mimic_entrance_click", musicDetailFragmentData, 5, i, MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0301000_28(MusicDetailInterestViewHolder musicDetailInterestViewHolder, InsertCommonEntranceResponse insertCommonEntranceResponse, MusicDetailFragmentData musicDetailFragmentData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = musicDetailInterestViewHolder;
        this.l0 = insertCommonEntranceResponse;
        this.l1 = musicDetailFragmentData;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0301000_28(MusicDetailInterestViewHolder musicDetailInterestViewHolder, InteractStickerStruct interactStickerStruct, MusicDetailFragmentData musicDetailFragmentData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = musicDetailInterestViewHolder;
        this.l0 = interactStickerStruct;
        this.l1 = musicDetailFragmentData;
        this.i3 = i;
    }
}
