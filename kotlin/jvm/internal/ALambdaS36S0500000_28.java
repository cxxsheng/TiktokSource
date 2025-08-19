package kotlin.jvm.internal;

import X.C0G0A;
import X.C0VSS;
import X.C1338020koX;
import X.C1338160kol;
import X.C1340960ktH;
import X.C1340970ktI;
import X.C1341050ktQ;
import X.C16EO;
import X.C414090G5k;
import X.C559490LqC;
import X.InterfaceC1340110kru;
import X.InterfaceC1340780ksz;
import X.InterfaceC1341060ktR;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LongVideoCollectChecker;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public class ALambdaS36S0500000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0500000_28 aLambdaS36S0500000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJI = ((InterfaceC1340110kru) aLambdaS36S0500000_28.l1).LJI();
        final InterfaceC1341060ktR interfaceC1341060ktR = (InterfaceC1341060ktR) aLambdaS36S0500000_28.l4;
        final InterfaceC1340110kru interfaceC1340110kru = (InterfaceC1340110kru) aLambdaS36S0500000_28.l1;
        final C1341050ktQ c1341050ktQ = (C1341050ktQ) aLambdaS36S0500000_28.l2;
        final Function0 function0 = (Function0) aLambdaS36S0500000_28.l0;
        final Function2 function2 = (Function2) aLambdaS36S0500000_28.l3;
        AccountProxyService.showLogin(it, strLJI, "click_long_video_collect", null, new AccountProxyService.OnLoginCallback() { // from class: X.0kt7
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                InterfaceC1340670kso<C1341050ktQ> interfaceC1340670ksoLJ = interfaceC1341060ktR.LJ();
                if (interfaceC1340670ksoLJ != null) {
                    interfaceC1340670ksoLJ.LIZ(interfaceC1340110kru, c1341050ktQ, function0, function2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0500000_28 aLambdaS36S0500000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJI = ((InterfaceC1340110kru) aLambdaS36S0500000_28.l1).LJI();
        final LongVideoCollectChecker longVideoCollectChecker = (LongVideoCollectChecker) aLambdaS36S0500000_28.l4;
        final InterfaceC1340110kru interfaceC1340110kru = (InterfaceC1340110kru) aLambdaS36S0500000_28.l1;
        final C414090G5k c414090G5k = (C414090G5k) aLambdaS36S0500000_28.l2;
        final Function0 function0 = (Function0) aLambdaS36S0500000_28.l0;
        final Function2 function2 = (Function2) aLambdaS36S0500000_28.l3;
        AccountProxyService.showLogin(it, strLJI, "click_long_video_collect", null, new AccountProxyService.OnLoginCallback() { // from class: X.0ksk
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                longVideoCollectChecker.LIZ(interfaceC1340110kru, c414090G5k, function0, function2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0500000_28 aLambdaS36S0500000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MusicModel musicModel = (MusicModel) aLambdaS36S0500000_28.l2;
        final MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS36S0500000_28.l3;
        final Context context = (Context) aLambdaS36S0500000_28.l1;
        final InsertCommonEntranceResponse insertCommonEntranceResponse = (InsertCommonEntranceResponse) aLambdaS36S0500000_28.l0;
        final MusicInterestViewModel musicInterestViewModel = (MusicInterestViewModel) aLambdaS36S0500000_28.l4;
        execute.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: X.0klt
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Integer numLJJLIIIJLJLI;
                List arrayList;
                Intrinsics.checkNotNullParameter(service, "service");
                if (MusicDetailShootUtils.LIZ(musicModel, musicDetailFragmentData, context) && (numLJJLIIIJLJLI = insertCommonEntranceResponse.LJJLIIIJLJLI()) != null && numLJJLIIIJLJLI.intValue() == 9) {
                    String musicId = musicDetailFragmentData.getMusicId();
                    if (musicId == null || (arrayList = CollectionsKt__CollectionsKt.mutableListOf(StringsKt__StringsKt.trim((CharSequence) musicId).toString())) == null) {
                        arrayList = new ArrayList();
                    }
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    MusicDetailShootUtils.LIZJ(service, (Activity) context2, musicModel, musicInterestViewModel.getCreationId(), musicDetailFragmentData, arrayList);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S0500000_28 aLambdaS36S0500000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJI = ((InterfaceC1340110kru) aLambdaS36S0500000_28.l1).LJI();
        C1341050ktQ c1341050ktQ = (C1341050ktQ) aLambdaS36S0500000_28.l2;
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("group_id", c1341050ktQ.id());
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(c1341050ktQ.id()));
        Bundle bundle = c0vss.LIZ;
        Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
        final C1340970ktI c1340970ktI = (C1340970ktI) aLambdaS36S0500000_28.l4;
        final InterfaceC1340110kru interfaceC1340110kru = (InterfaceC1340110kru) aLambdaS36S0500000_28.l1;
        final C1341050ktQ c1341050ktQ2 = (C1341050ktQ) aLambdaS36S0500000_28.l2;
        final Function0 function0 = (Function0) aLambdaS36S0500000_28.l0;
        final Function2 function2 = (Function2) aLambdaS36S0500000_28.l3;
        AccountProxyService.showLogin(it, strLJI, "click_favorite_video", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0ktJ
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                c1340970ktI.LIZ(interfaceC1340110kru, c1341050ktQ2, function0, function2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS36S0500000_28 aLambdaS36S0500000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJI = ((InterfaceC1340110kru) aLambdaS36S0500000_28.l1).LJI();
        C0G0A c0g0a = (C0G0A) aLambdaS36S0500000_28.l2;
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("group_id", c0g0a.id());
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(c0g0a.id()));
        Bundle bundle = c0vss.LIZ;
        Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
        final C1340960ktH c1340960ktH = (C1340960ktH) aLambdaS36S0500000_28.l4;
        final InterfaceC1340110kru interfaceC1340110kru = (InterfaceC1340110kru) aLambdaS36S0500000_28.l1;
        final C0G0A c0g0a2 = (C0G0A) aLambdaS36S0500000_28.l2;
        final Function0 function0 = (Function0) aLambdaS36S0500000_28.l0;
        final Function2 function2 = (Function2) aLambdaS36S0500000_28.l3;
        AccountProxyService.showLogin(it, strLJI, "click_favorite_video", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0ktG
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                c1340960ktH.LIZ(interfaceC1340110kru, c0g0a2, function0, function2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0500000_28 aLambdaS36S0500000_28, Object obj) {
        FlashMobDetailCommonData commonMobData;
        Context context;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(((FlashMobDetailCommonData) aLambdaS36S0500000_28.l0).getConfigRightButtonSchema())) {
            SmartRouter.buildRoute(view.getContext(), C1338160kol.LIZIZ.LIZIZ((FlashMobDetailCommonData) aLambdaS36S0500000_28.l0)).open();
        } else if (!TextUtils.isEmpty((CharSequence) ((LiveData) ((FlashMobDetailViewModel) aLambdaS36S0500000_28.l2).n.getValue()).getValue())) {
            String str = (String) ((LiveData) ((FlashMobDetailViewModel) aLambdaS36S0500000_28.l2).n.getValue()).getValue();
            FlashMobDetailBottomSheet flashMobDetailBottomSheet = (FlashMobDetailBottomSheet) aLambdaS36S0500000_28.l1;
            if (flashMobDetailBottomSheet != null && (context = flashMobDetailBottomSheet.getContext()) != null) {
                SmartRouter.buildRoute(context, C1338020koX.LIZIZ(str, (FlashMobDetailCommonData) aLambdaS36S0500000_28.l0)).open();
            }
        } else {
            FlashMobDetailBottomSheet flashMobDetailBottomSheet2 = (FlashMobDetailBottomSheet) aLambdaS36S0500000_28.l1;
            if (flashMobDetailBottomSheet2 != null && (commonMobData = flashMobDetailBottomSheet2.getCommonMobData()) != null) {
                FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter = (FlashMobDetailDefaultPresenter) aLambdaS36S0500000_28.l4;
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS36S0500000_28.l3;
                flashMobDetailDefaultPresenter.getClass();
                FlashMobDetailDefaultPresenter.LIZJ(interactStickerStruct, commonMobData);
            }
            C559490LqC.LIZIZ(10L);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0500000_28(MusicModel musicModel, MusicDetailFragmentData musicDetailFragmentData, Context context, InsertCommonEntranceResponse insertCommonEntranceResponse, MusicInterestViewModel musicInterestViewModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = musicModel;
        this.l3 = musicDetailFragmentData;
        this.l1 = context;
        this.l0 = insertCommonEntranceResponse;
        this.l4 = musicInterestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0500000_28(InterfaceC1340110kru interfaceC1340110kru, InterfaceC1340110kru interfaceC1340110kru2, C1341050ktQ c1341050ktQ, C1340970ktI c1340970ktI, Function0<Unit> function0, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = interfaceC1340110kru;
        this.l2 = interfaceC1340110kru2;
        this.l4 = c1341050ktQ;
        this.l0 = c1340970ktI;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0500000_28(InterfaceC1340110kru interfaceC1340110kru, InterfaceC1340110kru interfaceC1340110kru2, InterfaceC1341060ktR<InterfaceC1340780ksz> interfaceC1341060ktR, C1341050ktQ c1341050ktQ, Function0<Unit> function0, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = interfaceC1340110kru;
        this.l4 = interfaceC1340110kru2;
        this.l2 = interfaceC1341060ktR;
        this.l0 = c1341050ktQ;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0500000_28(FlashMobDetailCommonData flashMobDetailCommonData, FlashMobDetailViewModel flashMobDetailViewModel, FlashMobDetailBottomSheet flashMobDetailBottomSheet, FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l0 = flashMobDetailCommonData;
        this.l2 = flashMobDetailViewModel;
        this.l1 = flashMobDetailBottomSheet;
        this.l4 = flashMobDetailDefaultPresenter;
        this.l3 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0500000_28(InterfaceC1340110kru interfaceC1340110kru, InterfaceC1340110kru interfaceC1340110kru2, C0G0A c0g0a, C1340960ktH c1340960ktH, Function0<Unit> function0, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = interfaceC1340110kru;
        this.l2 = interfaceC1340110kru2;
        this.l4 = c0g0a;
        this.l0 = c1340960ktH;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0500000_28(InterfaceC1340110kru interfaceC1340110kru, InterfaceC1340110kru interfaceC1340110kru2, LongVideoCollectChecker longVideoCollectChecker, C414090G5k c414090G5k, Function0<Unit> function0, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = interfaceC1340110kru;
        this.l4 = interfaceC1340110kru2;
        this.l2 = longVideoCollectChecker;
        this.l0 = c414090G5k;
        this.l3 = function0;
    }
}
