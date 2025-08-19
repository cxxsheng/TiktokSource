package kotlin.jvm.internal;

import X.C1483580obJ;
import X.C1590860rOL;
import X.C1603590ris;
import X.C1608130rqC;
import X.C1622590sDW;
import X.C1645440soN;
import X.C21248617yr;
import X.C268590AXu;
import X.InterfaceC1622810sDs;
import X.InterfaceC1622870sDy;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.gift.tray.RelativeEnterAnimPos;
import com.bytedance.android.live.gift.tray.TrayMode;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.arch.task.TaskFailureException;
import com.bytedance.android.livesdk.arch.task.TaskResult;
import com.bytedance.android.livesdk.arch.task.TbTaskFlower;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.SendGiftMethod;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.GiftTrayDataStore;
import com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.common.InterceptLinearLayout;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS47S0301000_32 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(C268590AXu c268590AXu, int i, Context context, LikeEggManager likeEggManager, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c268590AXu;
        this.i3 = i;
        this.l0 = context;
        this.l2 = likeEggManager;
    }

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) throws TaskFailureException {
        TaskResult taskResult = (TaskResult) obj;
        TbTaskFlower tbTaskFlower = (TbTaskFlower) aLambdaS47S0301000_32.l2;
        Intrinsics.checkNotNull(taskResult);
        tbTaskFlower.LIZJ(taskResult, (InterfaceC1622870sDy) aLambdaS47S0301000_32.l0, (InterfaceC1622810sDs) ((List) aLambdaS47S0301000_32.l1).get(aLambdaS47S0301000_32.i3 - 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) throws TaskFailureException {
        TaskResult taskResult = (TaskResult) obj;
        Intrinsics.checkNotNullParameter(taskResult, "taskResult");
        if (taskResult instanceof C1622590sDW) {
            if (!((InterfaceC1622810sDs) ((List) aLambdaS47S0301000_32.l2).get(aLambdaS47S0301000_32.i3 - 1)).isComplete()) {
                return Observable.empty();
            }
            throw ((C1622590sDW) taskResult).LIZLLL;
        }
        return ((InterfaceC1622810sDs) aLambdaS47S0301000_32.l0).LIZ((InterfaceC1622870sDy) aLambdaS47S0301000_32.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.setOnStart(new ALambdaS68S0301000_32((C1590860rOL) aLambdaS47S0301000_32.l2, (int[]) aLambdaS47S0301000_32.l0, (View) aLambdaS47S0301000_32.l1, aLambdaS47S0301000_32.i3, 2));
        quickAnimate.play(new ALambdaS887S0100000_3((View) aLambdaS47S0301000_32.l1, 652));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) throws JSONException {
        ExtraResponse extraResponse = (ExtraResponse) obj;
        int i = aLambdaS47S0301000_32.i3;
        if (i == -1 || i == ((ISendGiftResult) extraResponse.LIZJ).getReqIndex()) {
            ((SendGiftMethod) aLambdaS47S0301000_32.l2).LJIIJJI((C1645440soN) aLambdaS47S0301000_32.l1, (ISendGiftResult) extraResponse.LIZJ, null);
        }
        ((CompositeDisposable) aLambdaS47S0301000_32.l0).clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) mutateExternal.LIZIZ(((GiftTrayDataStore) aLambdaS47S0301000_32.l2).LJIIIIZZ()));
        TrayMode trayMode = (TrayMode) aLambdaS47S0301000_32.l1;
        int i = aLambdaS47S0301000_32.i3;
        mutableMap.put(trayMode, TuplesKt.to(Integer.valueOf(i), (RelativeEnterAnimPos) aLambdaS47S0301000_32.l0));
        mutateExternal.LIZ(((GiftTrayDataStore) aLambdaS47S0301000_32.l2).LJIIIIZZ(), mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        String localPath = (String) obj;
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        ((LikeEggPSTopView) aLambdaS47S0301000_32.l2).getClass();
        C1603590ris.LIZ("saving composite image");
        C1608130rqC.LIZ((C268590AXu) aLambdaS47S0301000_32.l1, aLambdaS47S0301000_32.i3, "defined");
        TokenCert tokenCert = LikeEggHelper.LIZ;
        LikeEggHelper.LJFF((Context) aLambdaS47S0301000_32.l0, ((LikeEggPSTopView) aLambdaS47S0301000_32.l2).LJIILIIL, localPath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        String localPath = (String) obj;
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        ALogger.d("LikeEggManager", "saving composite image");
        C1608130rqC.LIZ((C268590AXu) aLambdaS47S0301000_32.l1, aLambdaS47S0301000_32.i3, "defined");
        TokenCert tokenCert = LikeEggHelper.LIZ;
        Context context = (Context) aLambdaS47S0301000_32.l0;
        Intrinsics.checkNotNull(context);
        LikeEggHelper.LJFF(context, ((LikeEggManager) aLambdaS47S0301000_32.l2).LIZIZ, localPath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.setOnStart(new ALambdaS68S0301000_32((C1590860rOL) aLambdaS47S0301000_32.l2, (int[]) aLambdaS47S0301000_32.l0, (View) aLambdaS47S0301000_32.l1, aLambdaS47S0301000_32.i3, 1));
        quickAnimate.setOnEnd(new ALambdaS557S0200000_32((View) aLambdaS47S0301000_32.l1, (C1590860rOL) aLambdaS47S0301000_32.l2, 20));
        quickAnimate.play(new ALambdaS887S0100000_3((View) aLambdaS47S0301000_32.l1, 651));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        GiftDialogStateDataStore giftDialogStateDataStore = (GiftDialogStateDataStore) aLambdaS47S0301000_32.l2;
        giftDialogStateDataStore.D = aLambdaS47S0301000_32.i3;
        InterfaceC21118217dp<GiftDialogStateDataStore, IGift> interfaceC21118217dpLJIIIZ = giftDialogStateDataStore.LJIIIZ();
        Object obj2 = (IGift) aLambdaS47S0301000_32.l1;
        if (obj2 == null) {
            obj2 = (FlexModel) C21248617yr.LIZLLL(IGift.class);
        }
        mutateExternal.LIZ(interfaceC21118217dpLJIIIZ, obj2);
        GiftDialogStateDataStore giftDialogStateDataStore2 = (GiftDialogStateDataStore) aLambdaS47S0301000_32.l2;
        giftDialogStateDataStore2.w.onNext(mutateExternal.LIZIZ(giftDialogStateDataStore2.LJIIIZ()));
        if (((GiftExtraInfo) aLambdaS47S0301000_32.l0) != null) {
            mutateExternal.LIZ(((GiftDialogStateDataStore) aLambdaS47S0301000_32.l2).LJIIJJI(), (GiftExtraInfo) aLambdaS47S0301000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS47S0301000_32 aLambdaS47S0301000_32, Object obj) {
        InputPanelSectionContainer inputPanelSectionContainer;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LivePortraitInputDialogV3 livePortraitInputDialogV3 = (LivePortraitInputDialogV3) aLambdaS47S0301000_32.l2;
        InputSectionType inputSectionType = livePortraitInputDialogV3.bottomLastSectionType;
        InputSectionType inputSectionType2 = InputSectionType.KEYBOARD;
        if (inputSectionType == inputSectionType2 && (inputPanelSectionContainer = livePortraitInputDialogV3.bottomSectionContainer) != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer, inputSectionType2, null, false, 6);
        }
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aLambdaS47S0301000_32.l1;
        if (layoutParams != null) {
            layoutParams.height = 0;
        }
        FrameLayout frameLayout = ((LivePortraitInputDialogV3) aLambdaS47S0301000_32.l2).fragmentContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
        if (((AbsLiveInputSecondaryFragment) aLambdaS47S0301000_32.l0).getNeedControlHeight()) {
            InterceptLinearLayout interceptLinearLayout = ((LivePortraitInputDialogV3) aLambdaS47S0301000_32.l2).baseFunctionContainer;
            if (interceptLinearLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(interceptLinearLayout);
            }
            RxBus.LIZJ().LIZ(new C1483580obJ(aLambdaS47S0301000_32.i3, true));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(GiftTrayDataStore giftTrayDataStore, TrayMode trayMode, int i, RelativeEnterAnimPos relativeEnterAnimPos, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = giftTrayDataStore;
        this.l1 = trayMode;
        this.i3 = i;
        this.l0 = relativeEnterAnimPos;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(GiftDialogStateDataStore giftDialogStateDataStore, int i, IGift iGift, GiftExtraInfo giftExtraInfo, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = giftDialogStateDataStore;
        this.i3 = i;
        this.l1 = iGift;
        this.l0 = giftExtraInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0301000_32(List list, List<? extends InterfaceC1622810sDs> list2, int i, InterfaceC1622810sDs interfaceC1622810sDs, InterfaceC1622870sDy interfaceC1622870sDy) {
        super(1);
        this.$t = interfaceC1622870sDy;
        this.l2 = list;
        this.i3 = list2;
        this.l0 = i;
        this.l1 = interfaceC1622810sDs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(LikeEggPSTopView likeEggPSTopView, C268590AXu c268590AXu, int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = likeEggPSTopView;
        this.l1 = c268590AXu;
        this.i3 = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(C1590860rOL c1590860rOL, int[] iArr, View view, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1590860rOL;
        this.l0 = iArr;
        this.l1 = view;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0301000_32(TbTaskFlower tbTaskFlower, TbTaskFlower tbTaskFlower2, InterfaceC1622870sDy interfaceC1622870sDy, List<? extends InterfaceC1622810sDs> list, int i) {
        super(1);
        this.$t = i;
        this.l2 = tbTaskFlower;
        this.l0 = tbTaskFlower2;
        this.l1 = interfaceC1622870sDy;
        this.i3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(LivePortraitInputDialogV3 livePortraitInputDialogV3, ViewGroup.LayoutParams layoutParams, AbsLiveInputSecondaryFragment absLiveInputSecondaryFragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = livePortraitInputDialogV3;
        this.l1 = layoutParams;
        this.l0 = absLiveInputSecondaryFragment;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0301000_32(int i, SendGiftMethod sendGiftMethod, C1645440soN c1645440soN, CompositeDisposable compositeDisposable, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l2 = sendGiftMethod;
        this.l1 = c1645440soN;
        this.l0 = compositeDisposable;
    }
}
