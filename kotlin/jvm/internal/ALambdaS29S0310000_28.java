package kotlin.jvm.internal;

import X.C423120Gbj;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.ab.ChallengeButtonLinkAb;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS29S0310000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0310000_28 aLambdaS29S0310000_28, Object obj) {
        Throwable th = (Throwable) obj;
        ((VideoCutDetailPageViewModel) aLambdaS29S0310000_28.l2).f.setValue(null);
        Function1 function1 = (Function1) aLambdaS29S0310000_28.l1;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        VideoCutDetailPageViewModel videoCutDetailPageViewModel = (VideoCutDetailPageViewModel) aLambdaS29S0310000_28.l2;
        String strLJFF = ((MaterialStruct) aLambdaS29S0310000_28.l0).LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        videoCutDetailPageViewModel.cl1(false, -1, strLJFF, th.getMessage(), "", 13, aLambdaS29S0310000_28.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0310000_28 aLambdaS29S0310000_28, Object obj) {
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        mainShoot.setTranslationType(3);
        mainShoot.setMusicType(1);
        mainShoot.setMagicReportData(((ChallengeDetailFragment) aLambdaS29S0310000_28.l2).H);
        ChallengeDetailParam challengeDetailParam = ((ChallengeDetailFragment) aLambdaS29S0310000_28.l2).o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        mainShoot.setLastGroupId(challengeDetailParam.getAwemeId());
        Boolean bool = Boolean.FALSE;
        mainShoot.setReshootConfig(new ReshootConfig(true, bool));
        BizDataDsl bizDataDsl = (BizDataDsl) aLambdaS29S0310000_28.l1;
        ChallengeDetailParam challengeDetailParam2 = ((ChallengeDetailFragment) aLambdaS29S0310000_28.l2).o;
        if (challengeDetailParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam2 = null;
        }
        bizDataDsl.setShootPreviousPage(challengeDetailParam2.getPreviousPage());
        String flashId = ((Challenge) aLambdaS29S0310000_28.l0).getFlashId();
        if (flashId == null || flashId.length() == 0) {
            flashId = null;
        }
        if (flashId != null) {
            StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
            stickerVideoConfig.setFlashMobExtraData(new FlashMobExtraData(2, flashId, null, bool, null, null, null, null, null));
            mainShoot.setStickerVideoConfig(stickerVideoConfig);
        }
        if (aLambdaS29S0310000_28.z3 && ChallengeButtonLinkAb.LIZ()) {
            mainShoot.setDefaultTab(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0310000_28 aLambdaS29S0310000_28, Object obj) {
        C423120Gbj c423120Gbj = (C423120Gbj) obj;
        String str = "";
        if (c423120Gbj.LIZJ() != 0) {
            String imprId = null;
            ((VideoCutDetailPageViewModel) aLambdaS29S0310000_28.l2).f.setValue(null);
            Function1 function1 = (Function1) aLambdaS29S0310000_28.l1;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            VideoCutDetailPageViewModel videoCutDetailPageViewModel = (VideoCutDetailPageViewModel) aLambdaS29S0310000_28.l2;
            String strLJFF = ((MaterialStruct) aLambdaS29S0310000_28.l0).LJFF();
            if (strLJFF != null) {
                str = strLJFF;
            }
            boolean z = aLambdaS29S0310000_28.z3;
            Integer numValueOf = Integer.valueOf(c423120Gbj.LIZJ());
            String strLIZLLL = c423120Gbj.LIZLLL();
            LogPb logPbLIZIZ = c423120Gbj.LIZIZ();
            if (logPbLIZIZ != null) {
                imprId = logPbLIZIZ.getImprId();
            }
            videoCutDetailPageViewModel.cl1(false, numValueOf, str, strLIZLLL, imprId, 13, z);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), c423120Gbj.LIZLLL()).show();
        } else {
            ((MaterialStruct) aLambdaS29S0310000_28.l0).LJIILL(aLambdaS29S0310000_28.z3);
            ((VideoCutDetailPageViewModel) aLambdaS29S0310000_28.l2).f.setValue(c423120Gbj);
            Function1 function12 = (Function1) aLambdaS29S0310000_28.l1;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
            VideoCutDetailPageViewModel videoCutDetailPageViewModel2 = (VideoCutDetailPageViewModel) aLambdaS29S0310000_28.l2;
            String strLJFF2 = ((MaterialStruct) aLambdaS29S0310000_28.l0).LJFF();
            if (strLJFF2 != null) {
                str = strLJFF2;
            }
            videoCutDetailPageViewModel2.cl1(true, 0, str, "", "", 13, aLambdaS29S0310000_28.z3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S0310000_28(VideoCutDetailPageViewModel videoCutDetailPageViewModel, VideoCutDetailPageViewModel videoCutDetailPageViewModel2, Function1<? super Boolean, Unit> function1, MaterialStruct materialStruct, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = videoCutDetailPageViewModel;
        this.l1 = videoCutDetailPageViewModel2;
        this.l0 = function1;
        this.z3 = materialStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0310000_28(ChallengeDetailFragment challengeDetailFragment, BizDataDsl bizDataDsl, Challenge challenge, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = challengeDetailFragment;
        this.l1 = bizDataDsl;
        this.l0 = challenge;
        this.z3 = z;
    }
}
