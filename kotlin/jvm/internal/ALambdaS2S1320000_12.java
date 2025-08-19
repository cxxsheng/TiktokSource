package kotlin.jvm.internal;

import X.C0L7X;
import X.C1350040l7v;
import X.C544300LGf;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.ugc.aweme.ChallengeTemplate;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0310000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS2S1320000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1320000_12 aLambdaS2S1320000_12, Object obj) {
        boolean z;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setStartPage(CreationDslKt.startPage(new ALambdaS63S1000000_12(aLambdaS2S1320000_12.s0, 8)));
        if (Intrinsics.areEqual(aLambdaS2S1320000_12.s0, "camera")) {
            creation.setCamera(CreationDslKt.camera(new ALambdaS485S0200000_12((ChallengeDetailFragment) aLambdaS2S1320000_12.l3, (Challenge) aLambdaS2S1320000_12.l2, 45)));
        }
        if (Intrinsics.areEqual(aLambdaS2S1320000_12.s0, "album")) {
            creation.setAlbum(CreationDslKt.album(AFLambdaS365S0000000_12.get$arr$(169)));
            creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((Challenge) aLambdaS2S1320000_12.l2, (ChallengeDetailFragment) aLambdaS2S1320000_12.l3, 47)));
            ChallengeTemplate challengeTemplate = ((Challenge) aLambdaS2S1320000_12.l2).ugcTemplate;
            if (challengeTemplate != null) {
                creation.setDataConfig(CreationDslKt.dataConfig(new ALambdaS896S0100000_12(challengeTemplate, 152)));
            }
        }
        if (((ChallengeDetailFragment) aLambdaS2S1320000_12.l3).w && HashTagStickerNewStyle.getEnable()) {
            z = true;
        } else {
            z = false;
        }
        creation.setPublish(CreationDslKt.publish(new ALambdaS82S0110000_12((Challenge) aLambdaS2S1320000_12.l2, z, 6)));
        final ChallengeDetailFragment challengeDetailFragment = (ChallengeDetailFragment) aLambdaS2S1320000_12.l3;
        final boolean z2 = aLambdaS2S1320000_12.z5;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS2S1320000_12.l1;
        final Challenge challenge = (Challenge) aLambdaS2S1320000_12.l2;
        final boolean z3 = aLambdaS2S1320000_12.z4;
        creation.setBizData(CreationDslKt.bizData(new Function1<BizDataDsl, Unit>() { // from class: com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecordWithComposer$creation$1$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BizDataDsl bizDataDsl) {
                String str;
                Map<String, String> shootMobExtras;
                BizDataDsl bizData = bizDataDsl;
                Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
                challengeDetailFragment.EV(new ALambdaS949S0100000_12(bizData, 12), z2);
                bizData.activity(new ALambdaS896S0100000_12(challengeDetailFragment, 153));
                bizData.setCreationId(challengeDetailFragment.u);
                CommonUtilsKt.LIZ(bizData.getCoreTrackParams(), C544300LGf.LIZJ(fragmentActivity.getIntent()));
                Map<String, String> coreTrackParams = bizData.getCoreTrackParams();
                Pair pair = TuplesKt.to("is_favourite_hashtag", String.valueOf(challenge.getCollectStatus()));
                coreTrackParams.put(pair.getFirst(), pair.getSecond());
                Map<String, String> coreTrackParams2 = bizData.getCoreTrackParams();
                C1350040l7v c1350040l7v = C1350040l7v.LIZ;
                Challenge challenge2 = challenge;
                c1350040l7v.getClass();
                CommonUtilsKt.LJIL(coreTrackParams2, "hashtag_default_music_id", C1350040l7v.LIZIZ(challenge2));
                CommonUtilsKt.LJIL(bizData.getCoreTrackParams(), "hashtag_default_prop_id", challenge.getStickerId());
                Map<String, String> coreTrackParams3 = bizData.getCoreTrackParams();
                ChallengeTemplate challengeTemplate2 = challenge.ugcTemplate;
                if (challengeTemplate2 != null) {
                    str = challengeTemplate2.templateId;
                } else {
                    str = null;
                }
                CommonUtilsKt.LJIL(coreTrackParams3, "hashtag_default_mv_id", str);
                ChallengeDetail challengeDetail = challengeDetailFragment.r;
                if (challengeDetail != null && (shootMobExtras = challengeDetail.getShootMobExtras()) != null) {
                    bizData.getCoreTrackParams().putAll(shootMobExtras);
                }
                bizData.mainShoot(new ALambdaS29S0310000_28(challengeDetailFragment, bizData, challenge, z3, 0));
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1320000_12 aLambdaS2S1320000_12, Object obj) {
        String str;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        videoComposer.setCreationId(string);
        videoComposer.setStory(true);
        C0L7X c0l7x = (C0L7X) aLambdaS2S1320000_12.l1;
        if (c0l7x.LIZLLL) {
            str = c0l7x.LJI;
        } else {
            str = null;
        }
        videoComposer.setCover(str);
        videoComposer.setLandingBack(aLambdaS2S1320000_12.z5);
        videoComposer.canvas(new ALambdaS896S0100000_12((C0L7X) aLambdaS2S1320000_12.l1, 317));
        videoComposer.textSticker(new ALambdaS896S0100000_12((Context) aLambdaS2S1320000_12.l2, 318));
        videoComposer.textSticker(new ALambdaS896S0100000_12((Context) aLambdaS2S1320000_12.l2, 319));
        videoComposer.hashTagSticker(new ALambdaS896S0100000_12((Context) aLambdaS2S1320000_12.l2, 320));
        videoComposer.infoSticker(new ALambdaS896S0100000_12((C0L7X) aLambdaS2S1320000_12.l1, 321));
        videoComposer.infoSticker(new ALambdaS896S0100000_12((C0L7X) aLambdaS2S1320000_12.l1, 322));
        videoComposer.customSticker(new ALambdaS485S0200000_12((C0L7X) aLambdaS2S1320000_12.l1, (C0L7X) aLambdaS2S1320000_12.l3, (Ref.ObjectRef<Pair<Integer, Integer>>) 106));
        videoComposer.music(AFLambdaS365S0000000_12.get$arr$(260));
        videoComposer.bizData(new ALambdaS896S0100000_12((C0L7X) aLambdaS2S1320000_12.l1, 323));
        videoComposer.mob(new ALambdaS63S1000000_12(aLambdaS2S1320000_12.s0, 60));
        if (!aLambdaS2S1320000_12.z5 && aLambdaS2S1320000_12.z4) {
            videoComposer.uiConfig(AFLambdaS413S0000000_53.get$arr$(286));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1320000_12(C0L7X c0l7x, C0L7X c0l7x2, boolean z, boolean z2, Context context, Ref.ObjectRef<Pair<Integer, Integer>> objectRef, String str) {
        super(1);
        this.$t = str;
        this.l1 = c0l7x;
        this.z5 = c0l7x2;
        this.z4 = z;
        this.l2 = z2;
        this.l3 = context;
        this.s0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1320000_12(String str, Challenge challenge, ChallengeDetailFragment challengeDetailFragment, boolean z, FragmentActivity fragmentActivity, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = challenge;
        this.l3 = challengeDetailFragment;
        this.z5 = z;
        this.l1 = fragmentActivity;
        this.z4 = z2;
    }
}
