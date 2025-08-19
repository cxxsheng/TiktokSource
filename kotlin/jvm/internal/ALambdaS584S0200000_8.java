package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.AbstractC397190Fb0;
import X.C0EV9;
import X.C0EYM;
import X.C0F26;
import X.C0F2Y;
import X.C0F3U;
import X.C0F43;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0FAA;
import X.C0FCX;
import X.C0FEX;
import X.C0FH2;
import X.C0FQT;
import X.C0FRQ;
import X.C0FTM;
import X.C1070370dqq;
import X.C1750380vXd;
import X.C1838840xqJ;
import X.C1866710yZG;
import X.C1IP8;
import X.C371570Eam;
import X.C371580Ean;
import X.C373240EdT;
import X.C374520EfX;
import X.C384450EvY;
import X.C384860EwD;
import X.C384870EwE;
import X.C385870Exq;
import X.C387120Ezr;
import X.C388060F3h;
import X.C388080F3j;
import X.C388090F3k;
import X.C388350F4k;
import X.C388890F6m;
import X.C389400F8l;
import X.C391540FGr;
import X.C522410KUa;
import X.InterfaceC371550Eak;
import X.InterfaceC385890Exs;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC388100F3l;
import X.InterfaceC388110F3m;
import X.InterfaceC393790FPi;
import X.InterfaceC396760FaJ;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.PathMeasure;
import android.view.View;
import android.widget.RemoteViews;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WrappedComposition;
import androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1;
import androidx.compose.ui.window.PopupLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1;
import com.ss.android.ugc.aweme.im.group.impl.business.join.delegate.AddMemberDelegate;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupExitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerLaunchHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerPickerLauncher$transferGroupOwner$1;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerViewModel$transferGroupOwner$1;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupMemberRemoveHelper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupTransferOwnerFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.BarDataExtModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showRowDialog$1$2$1;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService;
import com.ss.android.ugc.aweme.shortvideo.ui.RecommendCoverTaskObserver;
import com.ss.android.ugc.aweme.shortvideo.ui.RecommendCoverTaskObserver$onStateChanged$1$2$1;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public class ALambdaS584S0200000_8 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(C371570Eam c371570Eam, Ref.LongRef longRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = c371570Eam;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(C391540FGr c391540FGr, C391540FGr c391540FGr2, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = c391540FGr;
        this.l0 = c391540FGr2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(PathMeasure pathMeasure, PathMeasure pathMeasure2, Function3<? super View, ? super Float, ? super Float, Unit> function3) {
        super(2);
        this.$t = function3;
        this.l1 = pathMeasure;
        this.l0 = pathMeasure2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(RemoteViews remoteViews, RemoteViews remoteViews2, Function1<? super RemoteViews, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = remoteViews;
        this.l0 = remoteViews2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(LazySaveableStateHolder lazySaveableStateHolder, LazySaveableStateHolder lazySaveableStateHolder2, Function3<? super InterfaceC388110F3m, ? super C0F5S, ? super Integer, Unit> function3) {
        super(2);
        this.$t = function3;
        this.l1 = lazySaveableStateHolder;
        this.l0 = lazySaveableStateHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(WrappedComposition wrappedComposition, WrappedComposition wrappedComposition2, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = wrappedComposition;
        this.l0 = wrappedComposition2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(PopupLayout popupLayout, PopupLayout popupLayout2, C0EV9<? extends Function2<? super C0F5S, ? super Integer, Unit>> c0ev9) {
        super(2);
        this.$t = c0ev9;
        this.l1 = popupLayout;
        this.l0 = popupLayout2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(FragmentActivity fragmentActivity, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, ChatStickTopBarServiceLogic chatStickTopBarServiceLogic2, Map<String, ? extends List<BarDataExtModel>> map) {
        super(2);
        this.$t = map;
        this.l1 = chatStickTopBarServiceLogic;
        this.l0 = chatStickTopBarServiceLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(AddMemberDelegate addMemberDelegate, AddMemberDelegate addMemberDelegate2, List<? extends IMContact> list) {
        super(2);
        this.$t = list;
        this.l1 = addMemberDelegate;
        this.l0 = addMemberDelegate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(GroupExitBlock groupExitBlock, Conversation conversation, int i) {
        super(2);
        this.$t = i;
        this.l1 = groupExitBlock;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(TransferOwnerLaunchHelper transferOwnerLaunchHelper, IMContact iMContact, int i) {
        super(2);
        this.$t = i;
        this.l1 = transferOwnerLaunchHelper;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(TransferOwnerPickerLauncher transferOwnerPickerLauncher, IMContact iMContact, int i) {
        super(2);
        this.$t = i;
        this.l1 = transferOwnerPickerLauncher;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(GroupMemberRemoveHelper groupMemberRemoveHelper, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = groupMemberRemoveHelper;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(GroupTransferOwnerFragment groupTransferOwnerFragment, IMContact iMContact, int i) {
        super(2);
        this.$t = i;
        this.l1 = groupTransferOwnerFragment;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(BaseSelectFragment baseSelectFragment, BaseSelectFragment<AbstractC397190Fb0<?>> baseSelectFragment2, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = baseSelectFragment;
        this.l0 = baseSelectFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(LocalizeDebugTableFragment localizeDebugTableFragment, C374520EfX c374520EfX, int i) {
        super(2);
        this.$t = i;
        this.l1 = localizeDebugTableFragment;
        this.l0 = c374520EfX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(RecentDeleteDetailFeedBottomPresenter recentDeleteDetailFeedBottomPresenter, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l1 = recentDeleteDetailFeedBottomPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(List list, List<String> list2, List<String> list3) {
        super(2);
        this.$t = list3;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(Ref.FloatRef floatRef, InterfaceC371550Eak interfaceC371550Eak, int i) {
        super(2);
        this.$t = i;
        this.l1 = floatRef;
        this.l0 = interfaceC371550Eak;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            default:
                return null;
        }
    }

    /* renamed from: invoke-0kLqBqw$1, reason: not valid java name */
    public final InterfaceC387300F0j m3140invoke0kLqBqw$1(InterfaceC388100F3l interfaceC388100F3l, long j) {
        return (InterfaceC387300F0j) ((Function2) this.l1).invoke(new C388060F3h((C388080F3j) this.l0, interfaceC388100F3l), new C0F43(j));
    }

    /* renamed from: invoke-Uv8p0NA$0, reason: not valid java name */
    public final void m3141invokeUv8p0NA$0(C373240EdT c373240EdT, long j) {
        C371580Ean.LIZ((C371570Eam) this.l1, c373240EdT);
        c373240EdT.LIZ();
        ((Ref.LongRef) this.l0).element = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(C384870EwE c384870EwE, LiveTabSkylightEnvironment liveTabSkylightEnvironment, int i) {
        super(2);
        this.$t = i;
        this.l0 = c384870EwE;
        this.l1 = liveTabSkylightEnvironment;
    }

    public static /* synthetic */ Object invoke$0(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        aLambdaS584S0200000_8.m3141invokeUv8p0NA$0((C373240EdT) obj, ((C0EYM) obj2).LIZ);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object invoke$3(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        return aLambdaS584S0200000_8.m3140invoke0kLqBqw$1((InterfaceC388100F3l) obj, ((C0F43) obj2).LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(C385870Exq c385870Exq, C385870Exq c385870Exq2, Map<Integer, InterfaceC385890Exs> map) {
        super(2);
        this.$t = map;
        this.l0 = c385870Exq;
        this.l1 = c385870Exq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS584S0200000_8.l1;
        float f = floatRef.element;
        floatRef.element = f + ((InterfaceC371550Eak) aLambdaS584S0200000_8.l0).LIZ(fFloatValue - f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        InterfaceC396760FaJ interfaceC396760FaJ = ((AddMemberDelegate) aLambdaS584S0200000_8.l1).LIZIZ;
        if (interfaceC396760FaJ != null) {
            interfaceC396760FaJ.LIZIZ((List) aLambdaS584S0200000_8.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(C384860EwD c384860EwD, C384450EvY c384450EvY, int i) {
        super(2);
        this.$t = i;
        this.l0 = c384860EwD;
        this.l1 = c384450EvY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        float[] fArr = new float[2];
        ((PathMeasure) aLambdaS584S0200000_8.l1).getPosTan(((Number) obj2).floatValue(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        ((Function3) aLambdaS584S0200000_8.l0).invoke((View) obj, Float.valueOf(f), Float.valueOf(f2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            CompositionLocalKt.LIZ(CompositionLocalsKt.LJIILL.LIZIZ((C384860EwD) aLambdaS584S0200000_8.l0), C0FTM.LIZIZ(c0f5s, -1792005751, new ALambdaS945S0100000_8((C384450EvY) aLambdaS584S0200000_8.l1, 24)), c0f5s, 48);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            CompositionLocalKt.LIZ(CompositionLocalsKt.LJIILL.LIZIZ((C384870EwE) aLambdaS584S0200000_8.l0), C0FTM.LIZIZ(c0f5s, 1808975308, new ALambdaS945S0100000_8((LiveTabSkylightEnvironment) aLambdaS584S0200000_8.l1, 27)), c0f5s, 48);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        InterfaceC385890Exs interfaceC385890Exs = (InterfaceC385890Exs) ((Map) aLambdaS584S0200000_8.l1).get(Integer.valueOf(iIntValue % ((C385870Exq) aLambdaS584S0200000_8.l0).LIZIZ.LIZIZ));
        if (interfaceC385890Exs != null) {
            interfaceC385890Exs.LJII(fFloatValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ICoCreatorService loadServiceByUser = (ICoCreatorService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((FragmentActivity) aLambdaS584S0200000_8.l1), null, null, new CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1(loadServiceByUser, (Aweme) aLambdaS584S0200000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        List availableExtDataList = (List) obj;
        Intrinsics.checkNotNullParameter(availableExtDataList, "availableExtDataList");
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((ChatStickTopBarServiceLogic) aLambdaS584S0200000_8.l1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ChatStickTopBarServiceLogic$generateNewestBarModelList2$1$1$1$2$1(availableExtDataList, (Map) aLambdaS584S0200000_8.l0, (ChatStickTopBarServiceLogic) aLambdaS584S0200000_8.l1, (List) obj2, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        InterfaceC393790FPi interfaceC393790FPiQuit = C1838840xqJ.LIZIZ.quit();
        final GroupExitBlock groupExitBlock = (GroupExitBlock) aLambdaS584S0200000_8.l1;
        String str = groupExitBlock.f3733t;
        final Conversation conversation = (Conversation) aLambdaS584S0200000_8.l0;
        interfaceC393790FPiQuit.LIZJ(str, new IRequestListener<String>() { // from class: X.0FPd
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group exit block ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                ChatProfileLogger.LJI(conversation, "chat_setting", false);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str2) {
                EventBusWrapper.post(new C1830460xcn(RefreshFrom.EXIT_GROUP.getValue(), groupExitBlock.f3733t, null));
                GroupExitBlock groupExitBlock2 = groupExitBlock;
                C1754260vdt.LIZ(groupExitBlock2.u, groupExitBlock2.d);
                ChatProfileLogger.LJI(conversation, "chat_setting", true);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C0FEX c0fex = (C0FEX) ((TransferOwnerLaunchHelper) aLambdaS584S0200000_8.l1).b.getValue();
        IMContact contact = (IMContact) aLambdaS584S0200000_8.l0;
        c0fex.getClass();
        Intrinsics.checkNotNullParameter(contact, "contact");
        CoroutineScope coroutineScope = c0fex.LIZIZ;
        if (coroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TransferOwnerViewModel$transferGroupOwner$1(c0fex, contact, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        TransferOwnerPickerLauncher transferOwnerPickerLauncher = (TransferOwnerPickerLauncher) aLambdaS584S0200000_8.l1;
        BuildersKt__Builders_commonKt.launch$default(transferOwnerPickerLauncher.c, null, null, new TransferOwnerPickerLauncher$transferGroupOwner$1(transferOwnerPickerLauncher, (IMContact) aLambdaS584S0200000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C1866710yZG.LJFF("kick_group", ((GroupMemberRemoveHelper) aLambdaS584S0200000_8.l1).c);
        ((GroupMemberRemoveHelper) aLambdaS584S0200000_8.l1).LIZ().LIZLLL(new ALambdaS481S0200000_8((Context) aLambdaS584S0200000_8.l0, (GroupMemberRemoveHelper) aLambdaS584S0200000_8.l1, 81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        String secUid;
        String secUid2;
        IMContact iMContact = (IMContact) obj;
        String str = (String) obj2;
        List list = (List) aLambdaS584S0200000_8.l1;
        String str2 = "";
        if (iMContact == null || (secUid = iMContact.getSecUid()) == null) {
            secUid = "";
        }
        if (list.contains(secUid)) {
            return "正在一起看";
        }
        List list2 = (List) aLambdaS584S0200000_8.l0;
        if (iMContact != null && (secUid2 = iMContact.getSecUid()) != null) {
            str2 = secUid2;
        }
        if (!list2.contains(str2)) {
            return str;
        }
        return "已邀请一起看";
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        Context context;
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        if ((status instanceof C1070370dqq) && (context = ((BaseSelectFragment) aLambdaS584S0200000_8.l1).getContext()) != null) {
            DuxToast.showText(context, R.string.__res_0x7f113dbf);
        }
        Function2 function2 = (Function2) aLambdaS584S0200000_8.l0;
        if (function2 != null) {
            function2.invoke(status, bottomSheetDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismissAllowingStateLoss();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new LocalizeDebugTableFragment$showRowDialog$1$2$1((LocalizeDebugTableFragment) aLambdaS584S0200000_8.l1, (C374520EfX) aLambdaS584S0200000_8.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) aLambdaS584S0200000_8.l0), Dispatchers.getMain(), null, new RecommendCoverTaskObserver$onStateChanged$1$2$1((RecommendCoverTaskObserver) aLambdaS584S0200000_8.l1, (RecommendCoverBean) obj2, (LifecycleOwner) aLambdaS584S0200000_8.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RecentDeleteDetailFeedBottomPresenter recentDeleteDetailFeedBottomPresenter = (RecentDeleteDetailFeedBottomPresenter) aLambdaS584S0200000_8.l1;
        String aid = ((Aweme) aLambdaS584S0200000_8.l0).getAid();
        if (aid == null) {
            aid = "";
        }
        recentDeleteDetailFeedBottomPresenter.T(RecentDeleteActionType.DELETE.getValue(), aid);
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        RecentDeleteMobUtils.LJ(CollectionsKt__CollectionsJVMKt.listOf((Aweme) aLambdaS584S0200000_8.l0), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
        Intrinsics.checkNotNullParameter((Unit) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(element, "element");
        CoroutineContext[] coroutineContextArr = (CoroutineContext[]) aLambdaS584S0200000_8.l0;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS584S0200000_8.l1;
        int i = intRef.element;
        intRef.element = i + 1;
        coroutineContextArr[i] = element;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) aLambdaS584S0200000_8.l1;
            lazySaveableStateHolder.LIZIZ.setValue(C0FAA.LIZ(c0f5s));
            ((Function3) aLambdaS584S0200000_8.l0).invoke((LazySaveableStateHolder) aLambdaS584S0200000_8.l1, c0f5s, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
            return Unit.INSTANCE;
        }
        ((C0FQT) aLambdaS584S0200000_8.l0).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            AndroidCompositionLocals_androidKt.LIZ(((WrappedComposition) aLambdaS584S0200000_8.l1).a, (Function2) aLambdaS584S0200000_8.l0, c0f5s, 8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(C0FQT c0fqt, C0FQT<Object> c0fqt2, Object obj) {
        super(2);
        this.$t = obj;
        this.l0 = c0fqt;
        this.l1 = c0fqt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewBitmap(R.id.cc, bitmap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$getDefaultViews$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.cc, R.drawable.__res_0x7f085cfe);
            }
        } else {
            ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.cc, R.drawable.__res_0x7f085cfe);
        }
        ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewBitmap(R.id.cc, bitmap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$getTaskViews$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.cc, R.drawable.__res_0x7f085cfe);
            }
        } else {
            ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.cc, R.drawable.__res_0x7f085cfe);
        }
        ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewBitmap(R.id.nuh, bitmap);
                ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageWeather22WidgetAction$getBubbleViews$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.nuh, R.drawable.__res_0x7f085d06);
                ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
            }
        } else {
            ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.nuh, R.drawable.__res_0x7f085d06);
            ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewBitmap(R.id.nuh, bitmap);
                ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageWeather22WidgetAction$getDefaultViews$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.nuh, R.drawable.__res_0x7f085d06);
                ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
            }
        } else {
            ((RemoteViews) aLambdaS584S0200000_8.l1).setImageViewResource(R.id.nuh, R.drawable.__res_0x7f085d06);
            ((Function1) aLambdaS584S0200000_8.l0).invoke((RemoteViews) aLambdaS584S0200000_8.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        ArrayList arrayList;
        InterfaceC396760FaJ interfaceC396760FaJ;
        ArrayList arrayList2;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        AddMemberDelegate addMemberDelegate = (AddMemberDelegate) aLambdaS584S0200000_8.l1;
        List list = (List) aLambdaS584S0200000_8.l0;
        addMemberDelegate.getClass();
        if (list != null && !list.isEmpty()) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String uidS = ((IMContact) it.next()).getUidS();
                if (uidS == null) {
                    uidS = "";
                }
                arrayList.add(uidS);
            }
        } else {
            arrayList = null;
        }
        InterfaceC396760FaJ interfaceC396760FaJ2 = ((AddMemberDelegate) aLambdaS584S0200000_8.l1).LIZIZ;
        if (interfaceC396760FaJ2 != null) {
            if (arrayList == null) {
                arrayList2 = new ArrayList();
            } else {
                arrayList2 = arrayList;
            }
            interfaceC396760FaJ2.LIZLLL(arrayList2);
        } else {
            new ArrayList();
        }
        if (arrayList != null && (interfaceC396760FaJ = ((AddMemberDelegate) aLambdaS584S0200000_8.l1).LIZIZ) != null) {
            interfaceC396760FaJ.LIZ((List) aLambdaS584S0200000_8.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            boolean zBooleanValue = ((C391540FGr) aLambdaS584S0200000_8.l1).LJFF.getValue().booleanValue();
            Function2 function2 = (Function2) aLambdaS584S0200000_8.l0;
            c0f5s.LJJIFFI(Boolean.valueOf(zBooleanValue));
            boolean zLJJII = c0f5s.LJJII(zBooleanValue);
            if (zBooleanValue) {
                function2.invoke(c0f5s, 0);
            } else {
                c0f5s.LJIJI(zLJJII);
            }
            c0f5s.LJI();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(CoroutineContext[] coroutineContextArr, Ref.IntRef intRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = coroutineContextArr;
        this.l1 = intRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS584S0200000_8 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            r8 = r11
            X.0F5S r8 = (X.C0F5S) r8
            java.lang.Number r12 = (java.lang.Number) r12
            int r0 = r12.intValue()
            r1 = r0 & 11
            r0 = 2
            if (r1 != r0) goto L1a
            boolean r0 = r8.LJIIZILJ()
            if (r0 == 0) goto L1a
            r8.LJIJ()
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            java.lang.Object r0 = r10.l0
            X.0F3j r0 = (X.C388080F3j) r0
            kotlin.jvm.functions.Function0<X.0F2J> r0 = r0.LIZIZ
            java.lang.Object r4 = r0.invoke()
            X.0F2J r4 = (X.C0F2J) r4
            java.lang.Object r0 = r10.l1
            X.0F3k r0 = (X.C388090F3k) r0
            int r6 = r0.LIZJ
            int r0 = r4.getItemCount()
            r2 = -1
            if (r6 >= r0) goto L43
            java.lang.Object r1 = r4.getKey(r6)
            java.lang.Object r0 = r10.l1
            X.0F3k r0 = (X.C388090F3k) r0
            java.lang.Object r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L55
        L43:
            java.lang.Object r0 = r10.l1
            X.0F3k r0 = (X.C388090F3k) r0
            java.lang.Object r0 = r0.LIZ
            int r6 = r4.LIZIZ(r0)
            if (r6 == r2) goto L8d
            java.lang.Object r0 = r10.l1
            X.0F3k r0 = (X.C388090F3k) r0
            r0.LIZJ = r6
        L55:
            if (r6 == r2) goto L8d
            r3 = 1
        L58:
            java.lang.Object r2 = r10.l0
            X.0F3j r2 = (X.C388080F3j) r2
            java.lang.Object r1 = r10.l1
            X.0F3k r1 = (X.C388090F3k) r1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r8.LJJIFFI(r0)
            boolean r0 = r8.LJJII(r3)
            if (r3 == 0) goto L89
            X.0F3m r5 = r2.LIZ
            java.lang.Object r7 = r1.LIZ
            r9 = 0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt.LIZ(r4, r5, r6, r7, r8, r9)
        L75:
            r8.LJI()
            java.lang.Object r3 = r10.l1
            X.0F3k r3 = (X.C388090F3k) r3
            java.lang.Object r2 = r3.LIZ
            kotlin.jvm.internal.ALambdaS892S0100000_8 r1 = new kotlin.jvm.internal.ALambdaS892S0100000_8
            r0 = 27
            r1.<init>(r3, r0)
            X.C385290Ewu.LIZIZ(r2, r1, r8)
            goto L17
        L89:
            r8.LJIJI(r0)
            goto L75
        L8d:
            r3 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS584S0200000_8.invoke$2(kotlin.jvm.internal.ALambdaS584S0200000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        Long l;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        GroupTransferOwnerFragment groupTransferOwnerFragment = (GroupTransferOwnerFragment) aLambdaS584S0200000_8.l1;
        IMContact iMContact = (IMContact) aLambdaS584S0200000_8.l0;
        groupTransferOwnerFragment.getClass();
        long jLJ = C522410KUa.LJ(iMContact.getUidS());
        if (jLJ >= 0 && (l = groupTransferOwnerFragment.u) != null) {
            try {
                Intrinsics.checkNotNull(l);
                C1750380vXd.LIZ.transferGroupOwner(Long.valueOf(l.longValue()), Long.valueOf(jLJ)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS37S0100100_8(groupTransferOwnerFragment, jLJ, 6), 21), new AConsumerS96S0100000_8(new ALambdaS37S0100100_8(groupTransferOwnerFragment, jLJ, 7), 21));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.vie1.gro18", "tra3grow", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null && message.length() != 0 && groupTransferOwnerFragment.getContext() != null) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context contextRequireContext = groupTransferOwnerFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, e.getMessage(), null, null, 0, false, null, false, 252, null);
                }
                groupTransferOwnerFragment.lW(String.valueOf(jLJ), false);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("transferGroupOwner fatal: ");
                sb.append(e.getMessage());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[PHI: r4
      0x0051: PHI (r4v8 java.util.Set) = (r4v4 java.util.Set), (r4v9 java.util.Set) binds: [B:21:0x004f, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS584S0200000_8 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.0F5S r6 = (X.C0F5S) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r0 = r7.intValue()
            r1 = r0 & 11
            r0 = 2
            if (r1 != r0) goto L19
            boolean r0 = r6.LJIIZILJ()
            if (r0 == 0) goto L19
            r6.LJIJ()
        L16:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L19:
            java.lang.Object r0 = r5.l1
            androidx.compose.ui.platform.WrappedComposition r0 = (androidx.compose.ui.platform.WrappedComposition) r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r0.a
            r2 = 2131382483(0x7f0a50d3, float:1.8385313E38)
            java.lang.Object r4 = r0.getTag(r2)
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableSet(r4)
            r3 = 0
            if (r0 == 0) goto L31
            java.util.Set r4 = (java.util.Set) r4
            if (r4 != 0) goto L51
        L31:
            java.lang.Object r0 = r5.l1
            androidx.compose.ui.platform.WrappedComposition r0 = (androidx.compose.ui.platform.WrappedComposition) r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r0.a
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L8c
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L8c
            java.lang.Object r4 = r1.getTag(r2)
        L47:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableSet(r4)
            if (r0 == 0) goto L8a
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L5b
        L51:
            X.1IOS r0 = r6.LJJIJ()
            r4.add(r0)
            r6.LIZIZ()
        L5b:
            java.lang.Object r2 = r5.l1
            androidx.compose.ui.platform.WrappedComposition r2 = (androidx.compose.ui.platform.WrappedComposition) r2
            androidx.compose.ui.platform.AndroidComposeView r1 = r2.a
            androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1 r0 = new androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1
            r0.<init>(r2, r3)
            X.C385290Ewu.LIZLLL(r1, r0, r6)
            X.0Exx r0 = androidx.compose.runtime.tooling.InspectionTablesKt.LIZ
            X.0FOm r4 = r0.LIZIZ(r4)
            kotlin.jvm.internal.ALambdaS584S0200000_8 r3 = new kotlin.jvm.internal.ALambdaS584S0200000_8
            java.lang.Object r2 = r5.l1
            androidx.compose.ui.platform.WrappedComposition r2 = (androidx.compose.ui.platform.WrappedComposition) r2
            java.lang.Object r1 = r5.l0
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0 = 7
            r3.<init>(r2, r1, r0)
            r0 = -1193460702(0xffffffffb8dd3c22, float:-1.0549302E-4)
            androidx.compose.runtime.internal.ComposableLambdaImpl r1 = X.C0FTM.LIZIZ(r6, r0, r3)
            r0 = 56
            androidx.compose.runtime.CompositionLocalKt.LIZ(r4, r1, r6, r0)
            goto L16
        L8a:
            r4 = r3
            goto L5b
        L8c:
            r4 = r3
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS584S0200000_8.invoke$8(kotlin.jvm.internal.ALambdaS584S0200000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS584S0200000_8 aLambdaS584S0200000_8, Object obj, Object obj2) {
        float f;
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C387120Ezr.LIZ(C388890F6m.LIZ(InterfaceC387190Ezy.LIZ, AFLambdaS360S0000000_8.get$arr$(122)), new ALambdaS892S0100000_8((PopupLayout) aLambdaS584S0200000_8.l1, 86));
            if (((PopupLayout) aLambdaS584S0200000_8.l1).getCanCalculatePosition()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            InterfaceC387190Ezy interfaceC387190EzyLIZ2 = C0F26.LIZ(interfaceC387190EzyLIZ, f);
            ComposableLambdaImpl composableLambdaImplLIZIZ = C0FTM.LIZIZ(c0f5s, 606497925, new ALambdaS945S0100000_8((C0EV9) aLambdaS584S0200000_8.l0, (C0EV9<? extends Function2<? super C0F5S, ? super Integer, Unit>>) 13));
            c0f5s.LJIILJJIL(1406149896);
            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new C0FH2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                @Override // X.C0FH2
                public final /* synthetic */ int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
                    return C389400F8l.LIZ(this, nodeCoordinator, list, i);
                }

                @Override // X.C0FH2
                public final /* synthetic */ int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
                    return C389400F8l.LIZIZ(this, nodeCoordinator, list, i);
                }

                @Override // X.C0FH2
                public final /* synthetic */ int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
                    return C389400F8l.LIZLLL(this, nodeCoordinator, list, i);
                }

                @Override // X.C0FH2
                public final /* synthetic */ int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
                    return C389400F8l.LIZJ(this, nodeCoordinator, list, i);
                }

                @Override // X.C0FH2
                public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) {
                    int iMax;
                    int size = list.size();
                    int i = 0;
                    if (size != 0) {
                        if (size != 1) {
                            ArrayList arrayList = new ArrayList(list.size());
                            int size2 = list.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                arrayList.add(list.get(i2).LJJI(j));
                            }
                            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
                            if (lastIndex >= 0) {
                                int iMax2 = 0;
                                iMax = 0;
                                while (true) {
                                    C0FCX c0fcx = (C0FCX) arrayList.get(i);
                                    iMax2 = Math.max(iMax2, c0fcx.a);
                                    iMax = Math.max(iMax, c0fcx.b);
                                    if (i == lastIndex) {
                                        break;
                                    }
                                    i++;
                                }
                                i = iMax2;
                            } else {
                                iMax = 0;
                            }
                            return interfaceC387420F0v.LJJIL(i, iMax, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(arrayList, (List<? extends C0FCX>) 88));
                        }
                        C0FCX c0fcxLJJI = list.get(0).LJJI(j);
                        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 87));
                    }
                    return interfaceC387420F0v.LJJIL(0, 0, MapsKt__MapsKt.emptyMap(), AFLambdaS360S0000000_8.get$arr$(123));
                }
            };
            c0f5s.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(c0f5s);
            C0FRQ c0frqLJIIIZ = c0f5s.LJIIIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZ2);
            if (c0f5s.LJIL() instanceof C1IP8) {
                c0f5s.LJIIJ();
                if (c0f5s.LJIIL()) {
                    c0f5s.LJIIIIZZ(function0);
                } else {
                    c0f5s.LJFF();
                }
                C388350F4k.LIZ(c0f5s, androidPopup_androidKt$SimpleStack$1, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(c0f5s, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), Integer.valueOf(iLIZ))) {
                    c0f5s.LJIILIIL(Integer.valueOf(iLIZ));
                    c0f5s.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(c0f5s), c0f5s, 0);
                c0f5s.LJIILJJIL(2058660585);
                composableLambdaImplLIZIZ.invoke(c0f5s, 6);
                c0f5s.LJJIJIIJI();
                c0f5s.LJIJJ();
                c0f5s.LJJIJIIJI();
                c0f5s.LJJIJIIJI();
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS584S0200000_8(C388080F3j c388080F3j, C388080F3j c388080F3j2, Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j> function2) {
        super(2);
        this.$t = function2;
        this.l0 = c388080F3j;
        this.l1 = c388080F3j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(C388080F3j c388080F3j, C388090F3k c388090F3k, int i) {
        super(2);
        this.$t = i;
        this.l0 = c388080F3j;
        this.l1 = c388090F3k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS584S0200000_8(LifecycleOwner lifecycleOwner, RecommendCoverTaskObserver recommendCoverTaskObserver, int i) {
        super(2);
        this.$t = i;
        this.l0 = lifecycleOwner;
        this.l1 = recommendCoverTaskObserver;
    }
}
