package kotlin.jvm.internal;

import X.AbstractC375870Ehi;
import X.AbstractC397190Fb0;
import X.C01Z8;
import X.C097Q;
import X.C0F3U;
import X.C0F3W;
import X.C0F41;
import X.C0F43;
import X.C0F4V;
import X.C0F5S;
import X.C0F5V;
import X.C0F84;
import X.C0FCX;
import X.C0FQE;
import X.C0FZ6;
import X.C1695306dg;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C375060EgP;
import X.C385390Ex4;
import X.C387800F2h;
import X.C388350F4k;
import X.C388960F6t;
import X.C389210F7s;
import X.C389280F7z;
import X.InterfaceC1883880z0x;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC387730F2a;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.kmp.image.KImage_androidKt;
import com.bytedance.kmp.image.options.AnimatedImageOptions;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.OperationPageViewModel$enterByRoomAction$1$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapter;
import com.ss.android.ugc.aweme.im.creama.FriendRadioSelectAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAssistantAIDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupMemberFansAdapter;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberVideoChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.ActiveStatusFriendListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.RelationMemberListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.RelationMemberSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.CreateGroupAndShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.adapter.LandscapeRelationMemberSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.streak.chatsetting.ConsecutiveChatStreakIntroduceBlock;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionAdapter;
import com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import douyinkmp.douyin_business.business_modules.live.live_community.generated.resources.CommonMainDrawable0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS27S1210000_8;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public class ALambdaS996S0100000_8 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(C1695306dg c1695306dg, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1695306dg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(C388960F6t c388960F6t, int i) {
        super(3);
        this.$t = i;
        this.l0 = c388960F6t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(C0FZ6 c0fz6, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0fz6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(BasicFruitHandler basicFruitHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = basicFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(GridCommodityFruitHandler gridCommodityFruitHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = gridCommodityFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(NewAtMemberAdapter newAtMemberAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = newAtMemberAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(FriendRadioSelectAdapter friendRadioSelectAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = friendRadioSelectAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(GroupAssistantAIDetailDialog groupAssistantAIDetailDialog, int i) {
        super(3);
        this.$t = i;
        this.l0 = groupAssistantAIDetailDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(GroupMemberFansAdapter groupMemberFansAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = groupMemberFansAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(ActiveStatusFriendListAdapter activeStatusFriendListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = activeStatusFriendListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(RelationMemberSelectListAdapter relationMemberSelectListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = relationMemberSelectListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(LandscapeRelationMemberSelectListAdapter landscapeRelationMemberSelectListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = landscapeRelationMemberSelectListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(ConsecutiveChatStreakIntroduceBlock consecutiveChatStreakIntroduceBlock, int i) {
        super(3);
        this.$t = i;
        this.l0 = consecutiveChatStreakIntroduceBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(StoryFriendsPermissionAdapter storyFriendsPermissionAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = storyFriendsPermissionAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler basicFruitHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = basicFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(RecordStickerLogicComponent recordStickerLogicComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = recordStickerLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS996S0100000_8(Lazy lazy, Lazy<MediaTopAreaViewModel> lazy2) {
        super(3);
        this.$t = lazy2;
        this.l0 = lazy;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2, obj3);
            case 24:
                return invoke$24(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2, obj3);
            case 26:
                return invoke$26(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(RelationMemberListAdapter relationMemberListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = relationMemberListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(CreateGroupAndShareListAdapter createGroupAndShareListAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = createGroupAndShareListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(C385390Ex4 c385390Ex4, int i) {
        super(3);
        this.$t = i;
        this.l0 = c385390Ex4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(int[] iArr, int i) {
        super(3);
        this.$t = i;
        this.l0 = iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(InterfaceC387190Ezy interfaceC387190Ezy, int i) {
        super(3);
        this.$t = i;
        this.l0 = interfaceC387190Ezy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(StoryFriendsPermissionDialog storyFriendsPermissionDialog, int i) {
        super(3);
        this.$t = i;
        this.l0 = storyFriendsPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS996S0100000_8(com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler gridCommodityFruitHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = gridCommodityFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS996S0100000_8(Function0 function0, Function0<Float> function02) {
        super(3);
        this.$t = function02;
        this.l0 = function0;
    }

    /* renamed from: invoke-3p2s80s$0, reason: not valid java name */
    public final InterfaceC387300F0j m3223invoke3p2s80s$0(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS481S0200000_8(c0fcxLJJI, (C388960F6t) this.l0, 0));
    }

    /* renamed from: invoke-3p2s80s$2, reason: not valid java name */
    public final InterfaceC387300F0j m3224invoke3p2s80s$2(InterfaceC387420F0v layout, C0F3U measureable, long j) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measureable, "measureable");
        int iLJJIJIIJIL = layout.LJJIJIIJIL(56 * ((Number) ((Function0) this.l0).invoke()).floatValue());
        return layout.LJJIL(iLJJIJIIJIL, iLJJIJIIJIL, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(measureable.LJJI(C0F41.LIZJ(iLJJIJIIJIL, iLJJIJIIJIL)), 104));
    }

    /* renamed from: invoke-Deg8D_g$1, reason: not valid java name */
    public final void m3225invokeDeg8D_g$1(C0F5S c0f5s, C0F5S c0f5s2, int i) {
        int iLIZ = C0F5V.LIZ(c0f5s2);
        InterfaceC387190Ezy interfaceC387190EzyLIZ = ComposedModifierKt.LIZ(c0f5s2, (InterfaceC387190Ezy) this.l0);
        c0f5s.LJIILJJIL(509942095);
        ComposeUiNode.LJFF.getClass();
        C388350F4k.LIZ(c0f5s, interfaceC387190EzyLIZ, ComposeUiNode.Companion.LIZJ);
        Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
        if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), Integer.valueOf(iLIZ))) {
            c0f5s.LJIILIIL(Integer.valueOf(iLIZ));
            c0f5s.LJJI(Integer.valueOf(iLIZ), function2);
        }
        c0f5s.LJJIJIIJI();
    }

    public static /* synthetic */ Object invoke$0(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        return aLambdaS996S0100000_8.m3223invoke3p2s80s$0((InterfaceC387420F0v) obj, (C0F3U) obj2, ((C0F43) obj3).LIZ);
    }

    public static /* synthetic */ Object invoke$4(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        return aLambdaS996S0100000_8.m3224invoke3p2s80s$2((InterfaceC387420F0v) obj, (C0F3U) obj2, ((C0F43) obj3).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        return Integer.valueOf(((int[]) aLambdaS996S0100000_8.l0)[iIntValue]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        return Integer.valueOf(((int[]) aLambdaS996S0100000_8.l0)[iIntValue]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        List preMediaList = (List) obj2;
        List curMediaList = (List) obj3;
        Intrinsics.checkNotNullParameter(preMediaList, "preMediaList");
        Intrinsics.checkNotNullParameter(curMediaList, "curMediaList");
        ((RecordStickerLogicComponent) aLambdaS996S0100000_8.l0).g1((Effect) obj, preMediaList, curMediaList);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$3(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        aLambdaS996S0100000_8.m3225invokeDeg8D_g$1(((C0F4V) obj).LIZ, (C0F5S) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        IMContact item;
        AbstractC375870Ehi abstractC375870Ehi;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((iIntValue == 0 || iIntValue == 2) && (item = ((NewAtMemberAdapter) aLambdaS996S0100000_8.l0).getItem(iIntValue2)) != null && (abstractC375870Ehi = ((NewAtMemberAdapter) aLambdaS996S0100000_8.l0).F) != null) {
            abstractC375870Ehi.wl1(item);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        C097Q c097q = (C097Q) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Function3<Integer, C097Q, Boolean, Unit> function3 = ((StoryFriendsPermissionAdapter) aLambdaS996S0100000_8.l0).A;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(iIntValue), c097q, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        boolean z;
        ((Number) obj2).floatValue();
        ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        if (((com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler) aLambdaS996S0100000_8.l0).k.isKiwiFruitMode() && !((com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler) aLambdaS996S0100000_8.l0).k.isBehaviorExpand()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        boolean z;
        ((Number) obj2).floatValue();
        ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        if (((BasicFruitHandler) aLambdaS996S0100000_8.l0).getViewModel().isKiwiFruitMode() && !((BasicFruitHandler) aLambdaS996S0100000_8.l0).getViewModel().isBehaviorExpand()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        AbstractC397190Fb0 abstractC397190Fb0;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((iIntValue == 0 || iIntValue == 1 || iIntValue == 2) && (abstractC397190Fb0 = (AbstractC397190Fb0) ((ActiveStatusFriendListAdapter) aLambdaS996S0100000_8.l0).G.getValue()) != null) {
            ActiveStatusFriendListAdapter activeStatusFriendListAdapter = (ActiveStatusFriendListAdapter) aLambdaS996S0100000_8.l0;
            if (abstractC397190Fb0.pl1().size() >= activeStatusFriendListAdapter.F && !CollectionsKt___CollectionsKt.contains(abstractC397190Fb0.pl1(), activeStatusFriendListAdapter.getItem(iIntValue2))) {
                C1745020vOz.LJIIIIZZ(ActivityStack.getTopActivity(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114967, Integer.valueOf(activeStatusFriendListAdapter.F)), 0, 12);
            } else {
                IMContact item = activeStatusFriendListAdapter.getItem(iIntValue2);
                if (item != null) {
                    abstractC397190Fb0.wl1(item);
                    activeStatusFriendListAdapter.notifyItemChanged(iIntValue2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) throws JSONException {
        String conversationId;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        String level = (String) obj3;
        Intrinsics.checkNotNullParameter(level, "level");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ConsecutiveChatStreakIntroduceBlock) aLambdaS996S0100000_8.l0).f3733t);
        JSONObject jSONObject = new JSONObject();
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        jSONObject.put("conversation_id", conversationId);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        jSONObject.put("chat_type", str);
        jSONObject.put("if_streak", zBooleanValue);
        jSONObject.put("streak_day_num", iIntValue);
        C1866710yZG.LJI("chat_setting_streak_click", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        int i;
        boolean zCanScrollVertically;
        boolean zBooleanValue;
        boolean z;
        StateFlow<Boolean> stateFlow;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z2 = true;
        if (fFloatValue < 0.0f) {
            i = -1;
        } else {
            i = 1;
        }
        if (target instanceof RecyclerView) {
            zCanScrollVertically = target.canScrollVertically(i);
        } else {
            zCanScrollVertically = false;
        }
        FilterViewModel filterViewModelLJIIIIZZ = ((com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).LJIIIIZZ();
        if (filterViewModelLJIIIIZZ != null && (stateFlow = filterViewModelLJIIIIZZ.s) != null) {
            zBooleanValue = stateFlow.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (fFloatValue <= 0.0f ? ((com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).LIZIZ().getTop() != 0 : ((com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).LIZIZ().getBottom() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!((com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).k.isBehaviorExpand() || (!z && !zCanScrollVertically && !zBooleanValue)) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387730F2a Klay = (InterfaceC387730F2a) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            Intrinsics.checkNotNullParameter(C387800F2h.LIZ, "<this>");
            C0F84 c0f84 = new C0F84((C389280F7z) CommonMainDrawable0.LLLLLJLJLL.getValue());
            InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(C0F3W.LJIIIZ(InterfaceC387190Ezy.LIZ, 30), 18);
            C389210F7s c389210F7s = new C389210F7s();
            AnimatedImageOptions animatedImageOptions = new AnimatedImageOptions();
            AFLambdaS360S0000000_8 block = AFLambdaS360S0000000_8.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
            Intrinsics.checkNotNullParameter(block, "block");
            animatedImageOptions.LIZIZ = block;
            final Lazy lazy = (Lazy) aLambdaS996S0100000_8.l0;
            animatedImageOptions.LIZ = new InterfaceC1883880z0x() { // from class: X.0F61
                @Override // X.InterfaceC1883880z0x
                public final void LIZ() {
                }

                @Override // X.InterfaceC1883880z0x
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1883880z0x
                public final void LIZIZ() {
                    ALambdaS27S1210000_8.invoke$lambda$0$0(lazy).p.setValue(Boolean.FALSE);
                }
            };
            c389210F7s.LJII.setValue(animatedImageOptions);
            KImage_androidKt.LIZ(c0f84, null, null, c389210F7s, interfaceC387190EzyLJ, c0f5s, 24576, 6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        Room room = (Room) obj;
        int iIntValue = ((Number) obj2).intValue();
        Map extra = (Map) obj3;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(extra.size()));
        for (Map.Entry entry : extra.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new OperationPageViewModel$enterByRoomAction$1$1(room, (C385390Ex4) aLambdaS996S0100000_8.l0, iIntValue, linkedHashMap, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        int i;
        boolean zCanScrollVertically;
        boolean zBooleanValue;
        boolean z;
        StateFlow<Boolean> stateFlow;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z2 = true;
        if (fFloatValue < 0.0f) {
            i = -1;
        } else {
            i = 1;
        }
        if (target instanceof RecyclerView) {
            zCanScrollVertically = target.canScrollVertically(i);
        } else {
            zCanScrollVertically = false;
        }
        FilterViewModel filterViewModel = ((GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).getFilterViewModel();
        if (filterViewModel != null && (stateFlow = filterViewModel.s) != null) {
            zBooleanValue = stateFlow.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (fFloatValue <= 0.0f ? ((GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).getKiwiAppBar().getTop() != 0 : ((GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).getKiwiAppBar().getBottom() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!((GridCommodityFruitHandler) aLambdaS996S0100000_8.l0).getViewModel().isBehaviorExpand() || (!z && !zCanScrollVertically && !zBooleanValue)) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2 A[PHI: r1
      0x00c2: PHI (r1v5 android.app.Activity) = (r1v4 android.app.Activity), (r1v6 android.app.Activity) binds: [B:29:0x00c0, B:27:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS996S0100000_8 r11, java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            java.lang.Number r12 = (java.lang.Number) r12
            int r1 = r12.intValue()
            java.lang.Number r13 = (java.lang.Number) r13
            int r3 = r13.intValue()
            android.view.View r14 = (android.view.View) r14
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r0 = 5
            if (r1 != r0) goto Lcb
            java.lang.Object r4 = r11.l0
            com.ss.android.ugc.aweme.im.creama.FriendRadioSelectAdapter r4 = (com.ss.android.ugc.aweme.im.creama.FriendRadioSelectAdapter) r4
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r4.F
            java.lang.String r2 = "photo_for_photo"
            if (r0 == 0) goto L2c
            android.os.Bundle r1 = r0.H0
            if (r1 == 0) goto L2c
            java.lang.String r0 = "action_type"
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L2d
        L2c:
            r0 = r2
        L2d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r4.getItem(r3)
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            if (r0 == 0) goto Lcb
            java.lang.String r7 = "enter_from"
            java.lang.String r10 = r4.LLLZIL(r7)
            if (r10 != 0) goto L45
            java.lang.String r10 = "pineapple"
        L45:
            X.0Fay r2 = new X.0Fay
            r2.<init>()
            r2.LIZ = r10
            java.lang.String r0 = X.C1748520vUd.LIZLLL(r0)
            r2.LIZJ = r0
            r0 = 1
            r2.LIZLLL = r0
            java.lang.String r0 = "exchange_photo"
            r2.LJFF = r0
            boolean r0 = r4.G
            java.lang.String r6 = "ug_activity"
            java.lang.String r5 = "params_for_activity"
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.im.creama.PineappleTaskParams r8 = new com.ss.android.ugc.aweme.im.creama.PineappleTaskParams
            java.lang.String r0 = "task_frequency_control_id"
            java.lang.String r9 = r4.LLLZIL(r0)
            java.lang.String r0 = "task_token"
            java.lang.String r11 = r4.LLLZIL(r0)
            java.lang.String r0 = "task_activity_id"
            java.lang.String r12 = r4.LLLZIL(r0)
            r0 = 0
            java.lang.Long r13 = java.lang.Long.valueOf(r0)
            r8.<init>(r9, r10, r11, r12, r13)
            r2.LJ = r8
            r0 = 1
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            r1 = 0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r6)
            r3[r1] = r0
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r3)
            r2.LJI = r0
        L90:
            X.0LpS r3 = X.C1866710yZG.LIZLLL()
            X.0y7D r3 = (X.C1849320y7D) r3
            r3.LJJIFFI(r7, r10)
            boolean r0 = r4.G
            if (r0 == 0) goto La0
            r3.LJJIFFI(r5, r6)
        La0:
            java.lang.String r1 = "sf_exchange_photo_click"
            java.util.Map r0 = r3.builder()
            X.C1866710yZG.LJFF(r1, r0)
            androidx.lifecycle.LifecycleOwner r1 = r4.y
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto Lb3
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 != 0) goto Lc2
        Lb3:
            android.content.Context r1 = r14.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.app.Activity r1 = com.bytedance.dux.tools.ContextExtKt.LIZ(r1)
            if (r1 == 0) goto Lcb
        Lc2:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0Faz r0 = r0.getPfp()
            r0.LIZ(r1, r2)
        Lcb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS996S0100000_8.invoke$11(kotlin.jvm.internal.ALambdaS996S0100000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        Context context = ((GroupAssistantAIDetailDialog) aLambdaS996S0100000_8.l0).getContext();
        if (context != null && map != null) {
            GroupAssistantAIDetailDialog groupAssistantAIDetailDialog = (GroupAssistantAIDetailDialog) aLambdaS996S0100000_8.l0;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                int iHashCode = str.hashCode();
                if (iHashCode != -554993701) {
                    if (iHashCode != 399480167) {
                        if (iHashCode == 488226537 && str.equals("a:ai_lead_spk")) {
                            groupAssistantAIDetailDialog.initOpenSwitch(context, groupAssistantAIDetailDialog.tvOpenAutoTalk, 3, groupAssistantAIDetailDialog.conversation);
                        }
                    } else if (str.equals("a:group_assistant_summary_switch")) {
                        groupAssistantAIDetailDialog.initOpenSwitch(context, groupAssistantAIDetailDialog.tvOpenSummary, 1, groupAssistantAIDetailDialog.conversation);
                    }
                } else if (str.equals("a:ai_w_msg")) {
                    groupAssistantAIDetailDialog.initOpenSwitch(context, groupAssistantAIDetailDialog.tvOpenGreeting, 4, groupAssistantAIDetailDialog.conversation);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        GroupMemberVideoChatViewModel groupMemberVideoChatViewModel;
        GroupMemberVideoChatViewModel groupMemberVideoChatViewModel2;
        List<IMContact> value;
        String strLJIIZILJ;
        Long longOrNull;
        IIMXRtcProxy xrtcProxy;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((iIntValue == 0 || iIntValue == 1 || iIntValue == 2) && (groupMemberVideoChatViewModel = (GroupMemberVideoChatViewModel) ((C0FZ6) aLambdaS996S0100000_8.l0).G.getValue()) != null) {
            C0FZ6 c0fz6 = (C0FZ6) aLambdaS996S0100000_8.l0;
            if (!CollectionsKt___CollectionsKt.contains(groupMemberVideoChatViewModel.v, c0fz6.getItem(iIntValue2))) {
                if (groupMemberVideoChatViewModel.pl1().size() + ((ArrayList) groupMemberVideoChatViewModel.v).size() == c0fz6.F && CollectionsKt___CollectionsKt.contains(groupMemberVideoChatViewModel.u, c0fz6.getItem(iIntValue2))) {
                    String string = view.getContext().getString(R.string.__res_0x7f11ba90, String.valueOf(c0fz6.F + 1));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C1745020vOz.LJIIIIZZ(ActivityStack.getTopActivity(), string, 0, 12);
                } else {
                    IMContact item = c0fz6.getItem(iIntValue2);
                    if (item != null && (groupMemberVideoChatViewModel2 = (GroupMemberVideoChatViewModel) c0fz6.G.getValue()) != null) {
                        if (((ArrayList) groupMemberVideoChatViewModel2.y).contains(item) && (value = groupMemberVideoChatViewModel2.f1555m.getValue()) != null && value.contains(item)) {
                            String str = c0fz6.H;
                            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                                long jLongValue = longOrNull.longValue();
                                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                                if (proxy == null || (xrtcProxy = proxy.getXrtcProxy()) == null || (strLJIIZILJ = xrtcProxy.LJIIZILJ(jLongValue)) == null) {
                                    strLJIIZILJ = "";
                                }
                            } else {
                                strLJIIZILJ = null;
                            }
                            HashMap map = new HashMap();
                            map.put("conversation_id", str);
                            map.put("room_id", strLJIIZILJ);
                            C1866710yZG.LJFF("video_call_system_add_cancel", map);
                        }
                        groupMemberVideoChatViewModel.wl1(item);
                        c0fz6.notifyItemChanged(iIntValue2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        boolean z;
        List<IMContact> listEmptyList;
        String str;
        ArrayList<IMContact> arrayListXl1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 2) {
            CreateGroupAndShareListAdapter createGroupAndShareListAdapter = (CreateGroupAndShareListAdapter) aLambdaS996S0100000_8.l0;
            IMContact item = createGroupAndShareListAdapter.getItem(iIntValue2);
            if (item != null) {
                RelationMemberListViewModel relationMemberListViewModelLLLZIL = createGroupAndShareListAdapter.LLLZIL();
                if (relationMemberListViewModelLLLZIL != null && (arrayListXl1 = relationMemberListViewModelLLLZIL.xl1()) != null && arrayListXl1.contains(item)) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = null;
                if (z) {
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f11414b, 0, 12);
                    String strLIZ = C0FQE.LIZ();
                    strLIZ.toString();
                    RelationMemberListViewModel relationMemberListViewModelLLLZIL2 = createGroupAndShareListAdapter.LLLZIL();
                    if (relationMemberListViewModelLLLZIL2 != null) {
                        str2 = relationMemberListViewModelLLLZIL2.u;
                    }
                    C1848800y6N.LJJLIIIJLLLLLLLZ(item, strLIZ, str2);
                } else {
                    RelationMemberListViewModel relationMemberListViewModelLLLZIL3 = createGroupAndShareListAdapter.LLLZIL();
                    if (relationMemberListViewModelLLLZIL3 == null || (listEmptyList = relationMemberListViewModelLLLZIL3.pl1()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listEmptyList.contains(item) && listEmptyList.size() == 10) {
                        C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10), 0, 12);
                        RelationMemberListViewModel relationMemberListViewModelLLLZIL4 = createGroupAndShareListAdapter.LLLZIL();
                        if (relationMemberListViewModelLLLZIL4 != null) {
                            str = relationMemberListViewModelLLLZIL4.u;
                        } else {
                            str = null;
                        }
                        C1854550yFe.LJJLIIIJLJLI("start", "num_limit", "", str, null);
                    } else {
                        RelationMemberListViewModel relationMemberListViewModelLLLZIL5 = createGroupAndShareListAdapter.LLLZIL();
                        if (relationMemberListViewModelLLLZIL5 != null) {
                            relationMemberListViewModelLLLZIL5.wl1(item);
                        }
                        createGroupAndShareListAdapter.notifyItemChanged(iIntValue2);
                    }
                }
            }
            RelationMemberListViewModel relationMemberListViewModelLLLZIL6 = ((CreateGroupAndShareListAdapter) aLambdaS996S0100000_8.l0).LLLZIL();
            if (relationMemberListViewModelLLLZIL6 != null) {
                ((LiveData) relationMemberListViewModelLLLZIL6.N.getValue()).postValue(Integer.valueOf(iIntValue2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS996S0100000_8 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            java.lang.Number r5 = (java.lang.Number) r5
            int r1 = r5.intValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r3 = r6.intValue()
            android.view.View r7 = (android.view.View) r7
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = 1
            if (r1 == 0) goto L1e
            if (r1 == r6) goto L1e
            r0 = 2
            if (r1 == r0) goto L1e
        L1b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1e:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.adapter.LandscapeRelationMemberSelectListAdapter r0 = (com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.adapter.LandscapeRelationMemberSelectListAdapter) r0
            java.lang.Object r2 = r0.getItem(r3)
            com.ss.android.ugc.aweme.im.service.model.IMContact r2 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r2
            if (r2 == 0) goto L1b
            java.lang.Object r5 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.adapter.LandscapeRelationMemberSelectListAdapter r5 = (com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.adapter.LandscapeRelationMemberSelectListAdapter) r5
            kotlin.Lazy r0 = r5.G
            java.lang.Object r0 = r0.getValue()
            X.0Fb0 r0 = (X.AbstractC397190Fb0) r0
            r4 = 0
            if (r0 == 0) goto La3
            boolean r0 = r0.rl1()
            if (r0 == 0) goto La3
            kotlin.Lazy r0 = r5.G
            java.lang.Object r0 = r0.getValue()
            X.0Fb0 r0 = (X.AbstractC397190Fb0) r0
            if (r0 == 0) goto L4f
            java.util.List r1 = r0.pl1()
            if (r1 != 0) goto L53
        L4f:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L53:
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto L91
            int r1 = r1.size()
            r0 = 25
            if (r1 < r0) goto L7e
            android.content.Context r3 = X.C1740710vI2.LIZJ()
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r4] = r0
            r0 = 2131839478(0x7f1149f6, float:1.9312209E38)
            java.lang.String r1 = r2.getString(r0, r1)
            r0 = 12
            X.C1745020vOz.LJIIIIZZ(r3, r1, r4, r0)
            goto L1b
        L7e:
            kotlin.Lazy r0 = r5.G
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel r0 = (com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel) r0
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = r0.v
            if (r1 == 0) goto L91
            java.lang.String r0 = "share_more"
            X.C1084600eDn.LIZ(r2, r1, r0)
        L91:
            kotlin.Lazy r0 = r5.G
            java.lang.Object r0 = r0.getValue()
            X.0Fb0 r0 = (X.AbstractC397190Fb0) r0
            if (r0 == 0) goto L9e
            r0.wl1(r2)
        L9e:
            r5.notifyItemChanged(r3)
            goto L1b
        La3:
            kotlin.Lazy r0 = r5.G
            java.lang.Object r0 = r0.getValue()
            X.0Fb0 r0 = (X.AbstractC397190Fb0) r0
            if (r0 == 0) goto L1b
            r0.wl1(r2)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS996S0100000_8.invoke$19(kotlin.jvm.internal.ALambdaS996S0100000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        String uid;
        int iIntValue;
        int i;
        int iIntValue2 = ((Number) obj).intValue();
        C097Q c097q = (C097Q) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        if (c097q != null) {
            StoryFriendsPermissionDialog storyFriendsPermissionDialog = (StoryFriendsPermissionDialog) aLambdaS996S0100000_8.l0;
            C375060EgP c375060EgP = storyFriendsPermissionDialog.userSelectCombineViewModel;
            if (c375060EgP != null && (uid = c097q.LIZ.getUid()) != null && !Intrinsics.areEqual(((LinkedHashMap) c375060EgP.h).get(uid), Boolean.valueOf(zBooleanValue))) {
                Integer value = c375060EgP.j.getValue();
                int iIntValue3 = 0;
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                int i2 = 1;
                if (zBooleanValue) {
                    i = 1;
                } else {
                    i = -1;
                }
                int i3 = iIntValue + i;
                Integer value2 = c375060EgP.l.getValue();
                if (value2 != null) {
                    iIntValue3 = value2.intValue();
                }
                if (zBooleanValue) {
                    i2 = -1;
                }
                int i4 = iIntValue3 + i2;
                PermissionDialogConfig permissionDialogConfig = c375060EgP.a;
                int i5 = permissionDialogConfig.LJIIL;
                if (i5 > 0 && i3 > i5) {
                    c375060EgP.f1531m.setValue("已达最高人数上限，无法勾选");
                } else {
                    int i6 = permissionDialogConfig.LJIILIIL;
                    if (i6 > 0 && i4 > i6) {
                        c375060EgP.f1531m.setValue("已达最高人数上限，无法取消勾选");
                    } else {
                        c375060EgP.j.setValue(Integer.valueOf(i3));
                        c375060EgP.l.setValue(Integer.valueOf(i4));
                        c375060EgP.h.put(uid, Boolean.valueOf(zBooleanValue));
                    }
                }
            }
            storyFriendsPermissionDialog.getAdapter().notifyItemChanged(iIntValue2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS996S0100000_8 r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            com.ss.android.ugc.effectmanager.effect.model.Effect r9 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r9
            java.util.List r10 = (java.util.List) r10
            java.util.List r11 = (java.util.List) r11
            java.lang.String r0 = "preMediaList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "curMediaList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Object r4 = r8.l0
            com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent r4 = (com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent) r4
            r4.getClass()
            int r1 = r11.size()
            int r0 = r10.size()
            r6 = 1
            r7 = 0
            if (r1 != r0) goto L59
            java.util.Iterator r8 = r11.iterator()
            r5 = 0
            r1 = 0
        L29:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r3 = r8.next()
            int r2 = r1 + 1
            if (r1 >= 0) goto L3a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L3a:
            com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData r3 = (com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData) r3
            java.lang.Object r0 = r10.get(r1)
            com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData r0 = (com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = r3.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4d
            r5 = 1
        L4d:
            r1 = r2
            goto L29
        L4f:
            if (r5 != 0) goto L59
            X.0Qzs r0 = r4.T0()
            r0.RK(r6)
            goto L76
        L59:
            boolean r0 = r11.isEmpty()
            r6 = 0
            if (r0 == 0) goto L7b
            X.0RPu r5 = X.C699670RPu.LIZIZ
            if (r9 == 0) goto L79
            java.lang.String r3 = r9.getUnzipPath()
        L68:
            android.graphics.Bitmap[] r2 = new android.graphics.Bitmap[r7]
            kotlin.jvm.internal.ALambdaS839S0100000_8 r1 = new kotlin.jvm.internal.ALambdaS839S0100000_8
            r0 = 400(0x190, float:5.6E-43)
            r1.<init>(r4, r0)
            com.ss.android.ugc.aweme.sticker.types.DiyPropParser.LJIIL(r5, r3, r2, r6, r1)
            r4.b1 = r7
        L76:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L79:
            r3 = r6
            goto L68
        L7b:
            if (r9 == 0) goto Lb2
            java.lang.String r2 = r9.getUnzipPath()
        L81:
            if (r9 == 0) goto L87
            java.lang.String r6 = r9.getUnzipPath()
        L87:
            int[] r1 = com.ss.android.ugc.aweme.sticker.types.DiyPropParser.LJIIIIZZ(r6)
            if (r1 != 0) goto L93
            r0 = 2
            int[] r1 = new int[r0]
            r1 = {x00b4: FILL_ARRAY_DATA , data: [480, 480} // fill-array
        L93:
            r0 = 4
            kotlin.Pair r0 = com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent.z1(r0, r2, r1)
            java.lang.Object r3 = r0.getFirst()
            int[] r3 = (int[]) r3
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            kotlin.jvm.internal.ALambdaS329S0300000_8 r1 = new kotlin.jvm.internal.ALambdaS329S0300000_8
            r0 = 7
            r1.<init>(r9, r4, r11, r0)
            com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt.LIZJ(r11, r3, r2, r1)
            goto L76
        Lb2:
            r2 = r6
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS996S0100000_8.invoke$25(kotlin.jvm.internal.ALambdaS996S0100000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS996S0100000_8 aLambdaS996S0100000_8, Object obj, Object obj2, Object obj3) {
        GroupMemberFansAdapter groupMemberFansAdapter;
        IMContact iMContactLLLZIL;
        List<IMContact> listEmptyList;
        int size;
        int size2;
        String str;
        List<? extends IMContact> list;
        List<IMContact> listPl1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((View) obj3, "<unused var>");
        if ((iIntValue == 0 || iIntValue == 1 || iIntValue == 2) && (iMContactLLLZIL = (groupMemberFansAdapter = (GroupMemberFansAdapter) aLambdaS996S0100000_8.l0).getItem(iIntValue2)) != null) {
            AbstractC397190Fb0 abstractC397190Fb0 = (AbstractC397190Fb0) groupMemberFansAdapter.G.getValue();
            if (abstractC397190Fb0 == null || (listEmptyList = abstractC397190Fb0.pl1()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            AbstractC397190Fb0 abstractC397190Fb02 = (AbstractC397190Fb0) groupMemberFansAdapter.G.getValue();
            if (abstractC397190Fb02 != null && (listPl1 = abstractC397190Fb02.pl1()) != null) {
                size = listPl1.size();
            } else {
                size = 0;
            }
            GroupMemberFansViewModel groupMemberFansViewModel = (GroupMemberFansViewModel) groupMemberFansAdapter.G.getValue();
            if (groupMemberFansViewModel != null && (list = groupMemberFansViewModel.u) != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            int i = size2 + size;
            if (!listEmptyList.contains(iMContactLLLZIL) && size >= 10) {
                Context context = groupMemberFansAdapter.F;
                C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f111261, 10), 0, 12);
                GroupMemberFansViewModel groupMemberFansViewModel2 = (GroupMemberFansViewModel) groupMemberFansAdapter.G.getValue();
                if (groupMemberFansViewModel2 != null) {
                    str = groupMemberFansViewModel2.f10741t;
                } else {
                    str = null;
                }
                C1854550yFe.LJJLIIIJLJLI("add", "num_limit", "", str, null);
            } else if (!listEmptyList.contains(iMContactLLLZIL) && i >= 100) {
                Context context2 = groupMemberFansAdapter.F;
                C1745020vOz.LJIIIIZZ(context2, context2.getString(R.string.__res_0x7f114151), 0, 12);
            } else {
                if (!C1754050vdY.LJ().LIZ.getBoolean("has_show_new_member_can_see_old_msg_tips", false)) {
                    try {
                        Boolean groupNewMemberCanPullOldMsg = C01Z8.LIZIZ.LIZ.getGroupNewMemberCanPullOldMsg();
                        Intrinsics.checkNotNullExpressionValue(groupNewMemberCanPullOldMsg, "getGroupNewMemberCanPullOldMsg(...)");
                        if (groupNewMemberCanPullOldMsg.booleanValue()) {
                            C1745020vOz.LJII(groupMemberFansAdapter.F, R.string.__res_0x7f11127e, 0, 12);
                            C1754050vdY.LJ().LIZ.storeBoolean("has_show_new_member_can_see_old_msg_tips", true);
                        }
                    } catch (NullValueException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ada.gro34", "selfan", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                AbstractC397190Fb0 abstractC397190Fb03 = (AbstractC397190Fb0) groupMemberFansAdapter.G.getValue();
                if (abstractC397190Fb03 != null) {
                    abstractC397190Fb03.wl1(iMContactLLLZIL);
                }
                groupMemberFansAdapter.notifyItemChanged(iIntValue2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS996S0100000_8 r6, java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS996S0100000_8.invoke$17(kotlin.jvm.internal.ALambdaS996S0100000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS996S0100000_8 r15, java.lang.Object r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS996S0100000_8.invoke$16(kotlin.jvm.internal.ALambdaS996S0100000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS996S0100000_8 r13, java.lang.Object r14, java.lang.Object r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS996S0100000_8.invoke$5(kotlin.jvm.internal.ALambdaS996S0100000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
