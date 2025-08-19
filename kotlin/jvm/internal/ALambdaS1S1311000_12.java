package kotlin.jvm.internal;

import X.AnonymousClass0108;
import X.C02HA;
import X.C0LEF;
import X.C519730KJs;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.dsp.musicforwarding.PathPart;
import com.ss.android.ugc.aweme.dsp.musicforwarding.StylePart;
import com.ss.android.ugc.aweme.dsp.musicforwarding.TitleAndArtistPart;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigDsl;
import com.ss.android.ugc.aweme.services.composer.edit.StickerDsl;
import com.ss.android.ugc.aweme.services.social.composer.slabs.LyricSticker;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS1S1311000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1311000_12 aLambdaS1S1311000_12, Object obj) {
        StickerDsl stickers = (StickerDsl) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        stickers.lyricSticker(new ALambdaS1S1311000_12((MusicModel) aLambdaS1S1311000_12.l2, (MusicModel) aLambdaS1S1311000_12.s0, (String) aLambdaS1S1311000_12.z4, (boolean) aLambdaS1S1311000_12.l1, (C0LEF) aLambdaS1S1311000_12.l3, (Ref.ObjectRef<String[]>) aLambdaS1S1311000_12.i5, 1));
        if (TextUtils.isEmpty(((MusicModel) aLambdaS1S1311000_12.l2).getLrcUrl()) && (TextUtils.equals("0", ((MusicModel) aLambdaS1S1311000_12.l2).getBindChallengeId()) || TextUtils.isEmpty(((MusicModel) aLambdaS1S1311000_12.l2).getBindChallengeId()))) {
            String stringValue = ABManager.getInstance().getStringValue(true, "studio_music_detail_share_to_story_video_text", 31744, "");
            if (!TextUtils.isEmpty(stringValue)) {
                stickers.textSticker(new ALambdaS13S1001000_12(stringValue, aLambdaS1S1311000_12.i5, 2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1311000_12 aLambdaS1S1311000_12, Object obj) {
        int iIntValue;
        Object[] objArr;
        String strLIZLLL;
        String[] strArrLIZJ;
        Integer numValueOf;
        int iIntValue2;
        LyricSticker lyricSticker = (LyricSticker) obj;
        Intrinsics.checkNotNullParameter(lyricSticker, "$this$lyricSticker");
        lyricSticker.setEffectId(AnonymousClass0108.LIZ());
        lyricSticker.setLayerWeight(0);
        Float fValueOf = Float.valueOf(0.5f);
        lyricSticker.setOffset(new Pair<>(fValueOf, fValueOf));
        lyricSticker.setRotate(0.0f);
        lyricSticker.setScale(1.0f);
        lyricSticker.setEndTime(aLambdaS1S1311000_12.i5);
        if (((MusicModel) aLambdaS1S1311000_12.l2).isPgc()) {
            lyricSticker.setMusicId(((MusicModel) aLambdaS1S1311000_12.l2).getMusicId());
            lyricSticker.setPreviewStartTime((int) (((MusicModel) aLambdaS1S1311000_12.l2).getPreviewStartTime() * 1000));
        }
        PathPart pathPart = new PathPart(aLambdaS1S1311000_12.s0);
        String name = ((MusicModel) aLambdaS1S1311000_12.l2).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String singer = ((MusicModel) aLambdaS1S1311000_12.l2).getSinger();
        Intrinsics.checkNotNullExpressionValue(singer, "getSinger(...)");
        TitleAndArtistPart titleAndArtistPart = new TitleAndArtistPart(name, singer);
        int i = !((MusicModel) aLambdaS1S1311000_12.l2).isPgc() ? 1 : 0;
        if (((MusicModel) aLambdaS1S1311000_12.l2).isPgc() && !TextUtils.isEmpty(((MusicModel) aLambdaS1S1311000_12.l2).getLrcUrl()) && ((iIntValue2 = (numValueOf = Integer.valueOf(((MusicModel) aLambdaS1S1311000_12.l2).getLrcType())).intValue()) == 2 || iIntValue2 == 3)) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1;
        }
        boolean z = aLambdaS1S1311000_12.z4;
        String strLIZ = ((C0LEF) aLambdaS1S1311000_12.l1).LIZ(((MusicModel) aLambdaS1S1311000_12.l2).getLunaColor());
        String strLJ = ((C0LEF) aLambdaS1S1311000_12.l1).LJ(((MusicModel) aLambdaS1S1311000_12.l2).getLunaColor());
        if (((MusicModel) aLambdaS1S1311000_12.l2).isPgc() || (objArr = (Object[]) ((Ref.ObjectRef) aLambdaS1S1311000_12.l3).element) == null || (strLIZLLL = (String) ArraysKt___ArraysKt.getOrNull(objArr, 1)) == null) {
            strLIZLLL = ((C0LEF) aLambdaS1S1311000_12.l1).LIZLLL(((MusicModel) aLambdaS1S1311000_12.l2).getLunaColor());
        }
        if (!((MusicModel) aLambdaS1S1311000_12.l2).isPgc()) {
            strArrLIZJ = C519730KJs.LIZJ((MusicModel) aLambdaS1S1311000_12.l2);
        } else {
            strArrLIZJ = new String[0];
        }
        lyricSticker.setExtra(((C0LEF) aLambdaS1S1311000_12.l1).LIZIZ(new C02HA[]{pathPart, titleAndArtistPart, new StylePart(i, iIntValue, z ? 1 : 0, strLIZ, strLJ, strLIZLLL, strArrLIZJ, "MusicForwardingProtocol")}));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1311000_12 aLambdaS1S1311000_12, Object obj) {
        int iIntValue;
        Object[] objArr;
        String strLIZLLL;
        String[] strArrLIZJ;
        Integer numValueOf;
        int iIntValue2;
        LyricStickerConfigDsl lyricSticker = (LyricStickerConfigDsl) obj;
        Intrinsics.checkNotNullParameter(lyricSticker, "$this$lyricSticker");
        lyricSticker.setEffectIdentifer(AnonymousClass0108.LIZ());
        lyricSticker.basicConfig(new ALambdaS27S0001000_12(aLambdaS1S1311000_12.i5, 5));
        if (((MusicModel) aLambdaS1S1311000_12.l2).isPgc()) {
            lyricSticker.setMusicId(((MusicModel) aLambdaS1S1311000_12.l2).getMusicId());
            lyricSticker.setPreviewStartTime((int) (((MusicModel) aLambdaS1S1311000_12.l2).getPreviewStartTime() * 1000));
        }
        PathPart pathPart = new PathPart(aLambdaS1S1311000_12.s0);
        String name = ((MusicModel) aLambdaS1S1311000_12.l2).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String singer = ((MusicModel) aLambdaS1S1311000_12.l2).getSinger();
        Intrinsics.checkNotNullExpressionValue(singer, "getSinger(...)");
        TitleAndArtistPart titleAndArtistPart = new TitleAndArtistPart(name, singer);
        int i = !((MusicModel) aLambdaS1S1311000_12.l2).isPgc() ? 1 : 0;
        if (((MusicModel) aLambdaS1S1311000_12.l2).isPgc() && !TextUtils.isEmpty(((MusicModel) aLambdaS1S1311000_12.l2).getLrcUrl()) && ((iIntValue2 = (numValueOf = Integer.valueOf(((MusicModel) aLambdaS1S1311000_12.l2).getLrcType())).intValue()) == 2 || iIntValue2 == 3)) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1;
        }
        boolean z = aLambdaS1S1311000_12.z4;
        String strLIZ = ((C0LEF) aLambdaS1S1311000_12.l1).LIZ(((MusicModel) aLambdaS1S1311000_12.l2).getLunaColor());
        String strLJ = ((C0LEF) aLambdaS1S1311000_12.l1).LJ(((MusicModel) aLambdaS1S1311000_12.l2).getLunaColor());
        if (((MusicModel) aLambdaS1S1311000_12.l2).isPgc() || (objArr = (Object[]) ((Ref.ObjectRef) aLambdaS1S1311000_12.l3).element) == null || (strLIZLLL = (String) ArraysKt___ArraysKt.getOrNull(objArr, 1)) == null) {
            strLIZLLL = ((C0LEF) aLambdaS1S1311000_12.l1).LIZLLL(((MusicModel) aLambdaS1S1311000_12.l2).getLunaColor());
        }
        if (!((MusicModel) aLambdaS1S1311000_12.l2).isPgc()) {
            strArrLIZJ = C519730KJs.LIZJ((MusicModel) aLambdaS1S1311000_12.l2);
        } else {
            strArrLIZJ = new String[0];
        }
        lyricSticker.setExtra(((C0LEF) aLambdaS1S1311000_12.l1).LIZIZ(new C02HA[]{pathPart, titleAndArtistPart, new StylePart(i, iIntValue, z ? 1 : 0, strLIZ, strLJ, strLIZLLL, strArrLIZJ, "MusicForwardingProtocol")}));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1311000_12(MusicModel musicModel, MusicModel musicModel2, String str, boolean z, C0LEF c0lef, Ref.ObjectRef<String[]> objectRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicModel;
        this.s0 = musicModel2;
        this.z4 = str;
        this.l1 = z;
        this.l3 = c0lef;
        this.i5 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1311000_12(int i, int i2, MusicModel musicModel, String str, boolean z, C0LEF c0lef, Ref.ObjectRef<String[]> objectRef) {
        super(1);
        this.$t = objectRef;
        this.i5 = i;
        this.l2 = i2;
        this.s0 = musicModel;
        this.z4 = str;
        this.l1 = z;
        this.l3 = c0lef;
    }
}
