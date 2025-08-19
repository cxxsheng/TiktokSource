package kotlin.jvm.internal;

import X.C0AE7;
import X.C0AE9;
import X.C1604540rkP;
import X.C968120bBv;
import X.InterfaceC1626120sJD;
import X.InterfaceC21118017dn;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.messagewindow.business.presenter.CommonCardServiceWidgetPresenter;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.RevenueUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ALambdaS8S0110100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0110100_32 aLambdaS8S0110100_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        mutateExternal.LIZ(((GiftExtraRepo) aLambdaS8S0110100_32.l0).LJIJ(), new C968120bBv(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(aLambdaS8S0110100_32.j2)), aLambdaS8S0110100_32.z1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0110100_32 aLambdaS8S0110100_32, Object obj) {
        BackendSwitchConfig value;
        List<C0AE9> list;
        List<C0AE7> list2;
        CommonCardResponse commonCardResponse = (CommonCardResponse) obj;
        if (commonCardResponse != null) {
            CommonCardResponse.Data data = commonCardResponse.a;
            if (data != null && (list2 = data.c) != null) {
                CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter = (CommonCardServiceWidgetPresenter) aLambdaS8S0110100_32.l0;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    commonCardServiceWidgetPresenter.LJJJJZ(((C0AE7) it.next()).b, "room_enter_common_card", ProfileManager.VERSION);
                }
            }
            CommonCardResponse.Data data2 = commonCardResponse.a;
            if (data2 != null && (list = data2.a) != null) {
                CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter2 = (CommonCardServiceWidgetPresenter) aLambdaS8S0110100_32.l0;
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    commonCardServiceWidgetPresenter2.LJJJJZ(((C0AE9) it2.next()).a, "room_enter_common_card", ProfileManager.VERSION);
                }
            }
        }
        InterfaceC1626120sJD viewInterface = ((CommonCardServiceWidgetPresenter) aLambdaS8S0110100_32.l0).getViewInterface();
        if (viewInterface != null) {
            viewInterface.Gd(commonCardResponse.a);
        }
        if (aLambdaS8S0110100_32.z1 || ((value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue()) != null && !value.getCommonCard())) {
            ((CommonCardServiceWidgetPresenter) aLambdaS8S0110100_32.l0).LJJJJLL(aLambdaS8S0110100_32.j2, "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0110100_32 aLambdaS8S0110100_32, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        final IAssetsModel iAssetsModel = (IAssetsModel) pair.getFirst();
        final boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        String strJf0 = ((RevenueUtils) aLambdaS8S0110100_32.l0).LIZJ().Jf0(aLambdaS8S0110100_32.j2, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (strJf0 != null) {
            return Single.just(new C1604540rkP(strJf0, iAssetsModel, jCurrentTimeMillis, 0L, zBooleanValue, false));
        }
        final long j = aLambdaS8S0110100_32.j2;
        final RevenueUtils revenueUtils = (RevenueUtils) aLambdaS8S0110100_32.l0;
        final boolean z = aLambdaS8S0110100_32.z1;
        return Single.create(new SingleOnSubscribe() { // from class: X.0rkT
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C1604540rkP> emitter) {
                AssetDownloadPriority assetDownloadPriority;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloading asset id=");
                sb.append(j);
                sb.append("...");
                ALogger.i("RevenueUtils", StringBuilderCache.release(sb));
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                IAssetsManager iAssetsManagerLIZJ = revenueUtils.LIZJ();
                final long j2 = j;
                final IAssetsModel iAssetsModel2 = iAssetsModel;
                final boolean z2 = zBooleanValue;
                InterfaceC21212917t6 interfaceC21212917t6 = new InterfaceC21212917t6() { // from class: X.0rkU
                    @Override // X.InterfaceC21212917t6
                    public final void LIZJ(boolean z3) {
                    }

                    @Override // X.InterfaceC21212917t6
                    public final void onFailed(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        emitter.onError(t2);
                    }

                    @Override // X.InterfaceC21212917t6
                    public final void LIZ(long j3) {
                        SingleEmitter<C1604540rkP> singleEmitter = emitter;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download cancelled: id=");
                        sb2.append(j2);
                        singleEmitter.onError(new Throwable(StringBuilderCache.release(sb2)));
                    }

                    @Override // X.InterfaceC21212917t6
                    public final void LIZLLL(long j3, String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        emitter.onSuccess(new C1604540rkP(path, iAssetsModel2, jCurrentTimeMillis2, System.currentTimeMillis() - jCurrentTimeMillis2, z2, true));
                    }
                };
                if (z) {
                    assetDownloadPriority = AssetDownloadPriority.LOCAL;
                } else {
                    assetDownloadPriority = AssetDownloadPriority.OTHER_SEND;
                }
                iAssetsManagerLIZJ.W3(j2, interfaceC21212917t6, 4, assetDownloadPriority);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0110100_32(RevenueUtils revenueUtils, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = revenueUtils;
        this.j2 = j;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0110100_32(CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = commonCardServiceWidgetPresenter;
        this.z1 = z;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0110100_32(GiftExtraRepo giftExtraRepo, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftExtraRepo;
        this.j2 = j;
        this.z1 = z;
    }
}
