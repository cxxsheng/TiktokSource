package kotlin.jvm.internal;

import X.C1420390mxO;
import X.C1580090r6y;
import X.C1580140r73;
import X.C1646760sqV;
import X.C1649700svF;
import X.C1650630swk;
import X.C941030aUE;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.bytedance.android.live.broadcastgame.openplatform.interacttools.DraggableComponentDataStore;
import com.bytedance.android.livesdk.chatroom.ui.LoadMoreLayout;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftScrollDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.ModelUtilsKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightRenderHelper;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.scope.ScopeManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS100S0110000_32 extends Lambda implements Function1 {
    public final int $t;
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        DraggableComponentDataStore draggableComponentDataStore = (DraggableComponentDataStore) aLambdaS100S0110000_32.l0;
        mutateExternal.LIZ((InterfaceC21118217dp) draggableComponentDataStore.l.getValue(draggableComponentDataStore, DraggableComponentDataStore.s[5]), Boolean.valueOf(aLambdaS100S0110000_32.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        if (((Boolean) mutateExternal.LIZIZ(((GiftScrollDataStore) aLambdaS100S0110000_32.l0).LJIIIZ())).booleanValue() != aLambdaS100S0110000_32.z1) {
            mutateExternal.LIZ(((GiftScrollDataStore) aLambdaS100S0110000_32.l0).LJIIIZ(), Boolean.valueOf(aLambdaS100S0110000_32.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        C1649700svF it = (C1649700svF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ModelUtilsKt.LIZJ(it, new ALambdaS969S0100000_32((GiftListRepository) aLambdaS100S0110000_32.l0, 49), AFLambdaS418S0000000_5.get$arr$(1), AFLambdaS390S0000000_32.get$arr$(183), aLambdaS100S0110000_32.z1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS100S0110000_32.l0));
        if (aLambdaS100S0110000_32.z1) {
            play.alpha(new float[]{0.0f, 1.0f}, null);
        } else {
            play.alpha(new float[]{1.0f, 0.0f}, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.setDuration(200L);
        together.setInterpolator(new AccelerateInterpolator());
        together.play(new ALambdaS100S0110000_32((View) aLambdaS100S0110000_32.l0, aLambdaS100S0110000_32.z1, 4));
        together.play(new ALambdaS100S0110000_32((View) aLambdaS100S0110000_32.l0, aLambdaS100S0110000_32.z1, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS100S0110000_32.z1) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        PinType pinType = (PinType) aLambdaS100S0110000_32.l0;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS100S0110000_32.z1) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        PinType pinType = (PinType) aLambdaS100S0110000_32.l0;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        Object objLJFF;
        Pair pair = (Pair) obj;
        if (!C1646760sqV.LIZ()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
            } else {
                objLJFF = null;
            }
            GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
            if (giftExtraRepo != null) {
                long giftId = ((GiftExtraInfo) pair.getFirst()).getGiftId();
                Object first = pair.getFirst();
                Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
                giftExtraRepo.LJJII(giftId, new GiftExtraWrapper((GiftExtraInfo) first, null, (JsonObject) pair.getSecond()), aLambdaS100S0110000_32.z1);
            }
        }
        ((C1420390mxO) aLambdaS100S0110000_32.l0).finishWithSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS100S0110000_32.l0));
        if (aLambdaS100S0110000_32.z1) {
            int i = PSHighlightRenderHelper.LIZ;
            play.translationY(new float[]{PSHighlightRenderHelper.LIZJ((View) aLambdaS100S0110000_32.l0), 0.0f}, null);
        } else {
            int i2 = PSHighlightRenderHelper.LIZ;
            play.translationY(new float[]{0.0f, PSHighlightRenderHelper.LIZJ((View) aLambdaS100S0110000_32.l0)}, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS100S0110000_32 aLambdaS100S0110000_32, Object obj) {
        List<C1580140r73> list;
        C941030aUE c941030aUE = (C941030aUE) obj;
        C1580090r6y c1580090r6y = (C1580090r6y) c941030aUE.data;
        if (c1580090r6y != null && (list = c1580090r6y.LJ) != null) {
            boolean z = aLambdaS100S0110000_32.z1;
            ChannelMemberManagerDialog channelMemberManagerDialog = (ChannelMemberManagerDialog) aLambdaS100S0110000_32.l0;
            if (z) {
                channelMemberManagerDialog.setChannelUsers(list);
            } else {
                channelMemberManagerDialog.appendChannelUsers(list);
                LoadMoreLayout loadMoreLayout = (LoadMoreLayout) channelMemberManagerDialog.findViewById(R.id.pfb);
                loadMoreLayout.h = false;
                View view = loadMoreLayout.c;
                if (view != null && loadMoreLayout.e) {
                    loadMoreLayout.LIZ(0, -view.getMeasuredHeight());
                }
            }
            boolean z2 = ((C1580090r6y) c941030aUE.data).LIZ;
            channelMemberManagerDialog.hasMore = z2;
            if (!z2) {
                channelMemberManagerDialog.currentFootView = channelMemberManagerDialog.findViewById(R.id.r_2);
                ((LoadMoreLayout) channelMemberManagerDialog.findViewById(R.id.pfb)).setFootView(channelMemberManagerDialog.findViewById(R.id.r_2));
                channelMemberManagerDialog.findViewById(R.id.mtc).setVisibility(8);
                channelMemberManagerDialog.findViewById(R.id.r_2).setVisibility(0);
            }
            ((LoadMoreLayout) channelMemberManagerDialog.findViewById(R.id.pfb)).setEnableLoadMore(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(boolean z, ChannelMemberManagerDialog channelMemberManagerDialog, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = channelMemberManagerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(boolean z, PinType pinType, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = pinType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(boolean z, C1420390mxO c1420390mxO, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1420390mxO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(boolean z, GiftListRepository giftListRepository, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = giftListRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(DraggableComponentDataStore draggableComponentDataStore, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = draggableComponentDataStore;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(View view, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0110000_32(GiftScrollDataStore giftScrollDataStore, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftScrollDataStore;
        this.z1 = z;
    }
}
