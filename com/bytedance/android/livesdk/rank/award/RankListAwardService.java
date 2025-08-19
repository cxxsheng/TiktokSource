package com.bytedance.android.livesdk.rank.award;

import X.C07VH;
import X.C1605750rmM;
import X.C1605760rmN;
import X.C1635900sYz;
import X.C1GEZ;
import X.C2481609hD;
import X.InterfaceC1604640rkZ;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.message.model.IRankListAwardMessage;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RankListAwardService implements C07VH {
    public final InterfaceC1642330sjM a;
    public final InterfaceC1641580si9 b;
    public final CompositeDisposable c;
    public final Lazy d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
    }

    /* renamed from: com.bytedance.android.livesdk.rank.award.RankListAwardService$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RankListAwardService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            final RankListAwardService rankListAwardService = (RankListAwardService) this.receiver;
            rankListAwardService.getClass();
            if (p0 instanceof IRankListAwardMessage) {
                final IRankListAwardMessage iRankListAwardMessage = (IRankListAwardMessage) p0;
                if (12 == iRankListAwardMessage.getRankType() || 10000 == iRankListAwardMessage.getRankType()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("new reward message: assetId=");
                    sb.append(iRankListAwardMessage.getGiftAssetId());
                    sb.append(", text=");
                    sb.append(iRankListAwardMessage.getText());
                    ALogger.i("RankListAwardService", StringBuilderCache.release(sb));
                    final ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(rankListAwardService, p0, 252);
                    ALogger.i("RankListAwardService", "preparing play");
                    final IText text = iRankListAwardMessage.getText();
                    if (text == null) {
                        aLambdaS505S0200000_32.invoke(null);
                        return;
                    }
                    final InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
                    if (interfaceC1604640rkZLJII == null) {
                        aLambdaS505S0200000_32.invoke(null);
                        return;
                    }
                    IAssetsManager iAssetsManager = (IAssetsManager) rankListAwardService.d.getValue();
                    Intrinsics.checkNotNullExpressionValue(iAssetsManager, "<get-assetManager>(...)");
                    interfaceC1604640rkZLJII.go0(iAssetsManager, iRankListAwardMessage.getGiftAssetId(), 1001, new Function2<Result<? extends String>, Boolean, Unit>() { // from class: com.bytedance.android.livesdk.rank.award.RankListAwardService$prepare$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Result<? extends String> result, Boolean bool) {
                            C1605760rmN c1605760rmNLIZ;
                            Object objM1875unboximpl = result.m1875unboximpl();
                            bool.booleanValue();
                            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                                objM1875unboximpl = null;
                            }
                            String str = (String) objM1875unboximpl;
                            if (str == null) {
                                IRankListAwardMessage iRankListAwardMessage2 = iRankListAwardMessage;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("resource load failed: assetId=");
                                sb2.append(iRankListAwardMessage2.getGiftAssetId());
                                ALogger.e("RankListAwardService", StringBuilderCache.release(sb2));
                            } else {
                                C1605750rmM c1605750rmMLIZIZ = interfaceC1604640rkZLJII.qb(str).LIZIZ();
                                if (c1605750rmMLIZIZ != null && (c1605760rmNLIZ = c1605750rmMLIZIZ.LIZ("{default_image}")) != null) {
                                    RxUtilKt.LIZIZ(interfaceC1604640rkZLJII.x21().LIZIZ(rankListAwardService.a.getContext(), text, null, c1605760rmNLIZ.LIZIZ().LIZ * 3, c1605760rmNLIZ.LIZIZ().LIZIZ * 3, TextAlignType.Middle).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32(rankListAwardService, (RankListAwardService) aLambdaS505S0200000_32, (Function1<? super List<C1GEZ>, Unit>) c1605760rmNLIZ, (C1605760rmN) 37), 422)), rankListAwardService.c);
                                } else {
                                    aLambdaS505S0200000_32.invoke(null);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }

    public RankListAwardService(InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = roomDataService;
        this.b = roomMessageService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(419));
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(roomMessageService.i91(C2481609hD.LJJJJJL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass1(this), 422)), compositeDisposable);
    }
}
