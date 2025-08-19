package kotlin.jvm.internal;

import X.AbstractC2251971CyO;
import X.C02FH;
import X.C14IP;
import X.C1D3U;
import X.C1D3W;
import X.C1D4H;
import X.C1D4J;
import X.C1D4K;
import X.C1D4N;
import X.C1D4S;
import X.C1DCM;
import X.C1DQ2;
import X.C2124908Ea;
import X.C2252831Czm;
import X.C2254091D4i;
import X.C2255961DBn;
import X.C2262381Da5;
import X.C2262931Day;
import X.InterfaceC2252891Czs;
import X.InterfaceC2254121D4l;
import X.InterfaceC2263171DbM;
import android.os.Bundle;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.NetRecoverOptAB;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.helper.uiupgrade.UiQualityCollectView;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectCombineViewModel;
import com.ss.android.ugc.aweme.privacy.model.LastSelectInfo;
import com.ss.android.ugc.aweme.privacy.permissions.WhoCanSeeStoryComponent;
import com.ss.android.ugc.aweme.privacy.permissions.mate.item.PermissionMateNotShareItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabNetworkOptComponent;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS112S0110000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(boolean z, C1D4K c1d4k, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1d4k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(boolean z, CollectView collectView, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = collectView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(boolean z, PostTabNetworkOptComponent postTabNetworkOptComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = postTabNetworkOptComponent;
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
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WhoCanSeeStoryComponent.LIZ(aLambdaS112S0110000_48.z1);
        ((Function0) aLambdaS112S0110000_48.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        C2255961DBn it = (C2255961DBn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PermissionMateNotShareItem) aLambdaS112S0110000_48.l0).LJI(it, aLambdaS112S0110000_48.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        C14IP it = (C14IP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MusicPlayerV2) aLambdaS112S0110000_48.l0).LIZLLL();
        C1DQ2 c1dq2 = ((MusicPlayerV2) aLambdaS112S0110000_48.l0).LIZJ;
        if (c1dq2 != null) {
            c1dq2.LJI(it, aLambdaS112S0110000_48.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        C1DCM build = (C1DCM) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJ = (List) aLambdaS112S0110000_48.l0;
        build.LIZLLL = aLambdaS112S0110000_48.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        LottieAnimationView collectAnimView = (LottieAnimationView) obj;
        Intrinsics.checkNotNullParameter(collectAnimView, "$this$collectAnimView");
        if (collectAnimView.isAnimating()) {
            collectAnimView.cancelAnimation();
        }
        if (aLambdaS112S0110000_48.z1) {
            collectAnimView.setMinAndMaxFrame(0, 34);
            ((CollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.AnimToCollect);
            collectAnimView.playAnimation();
        } else {
            collectAnimView.setMinAndMaxFrame(34, 34);
            collectAnimView.setFrame(34);
            ((CollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.Collect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        LottieAnimationView collectAnimView = (LottieAnimationView) obj;
        Intrinsics.checkNotNullParameter(collectAnimView, "$this$collectAnimView");
        if (collectAnimView.isAnimating()) {
            collectAnimView.cancelAnimation();
        }
        if (aLambdaS112S0110000_48.z1) {
            collectAnimView.setMinAndMaxFrame(34, 60);
            ((CollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.AnimToUnCollect);
            collectAnimView.playAnimation();
        } else {
            collectAnimView.setMinAndMaxFrame(60, 60);
            collectAnimView.setFrame(60);
            ((CollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.UnCollect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        LottieAnimationView collectAnimView = (LottieAnimationView) obj;
        Intrinsics.checkNotNullParameter(collectAnimView, "$this$collectAnimView");
        if (collectAnimView.isAnimating()) {
            collectAnimView.cancelAnimation();
        }
        if (aLambdaS112S0110000_48.z1) {
            collectAnimView.setSpeed(1.0f);
            collectAnimView.setMinAndMaxFrame(0, 60);
            collectAnimView.playAnimation();
            ((UiQualityCollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.AnimToCollect);
        } else {
            collectAnimView.setMinAndMaxFrame(60, 60);
            collectAnimView.setFrame(60);
            ((UiQualityCollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.Collect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        LottieAnimationView collectAnimView = (LottieAnimationView) obj;
        Intrinsics.checkNotNullParameter(collectAnimView, "$this$collectAnimView");
        if (collectAnimView.isAnimating()) {
            collectAnimView.cancelAnimation();
        }
        if (aLambdaS112S0110000_48.z1) {
            collectAnimView.setSpeed(-1.0f);
            collectAnimView.setMinAndMaxFrame(0, 60);
            collectAnimView.playAnimation();
            ((UiQualityCollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.AnimToUnCollect);
        } else {
            collectAnimView.setMinAndMaxFrame(0, 0);
            collectAnimView.setFrame(0);
            ((UiQualityCollectView) aLambdaS112S0110000_48.l0).LIZJ(CollectView.State.UnCollect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        BaseResponse rsp = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        IMOfflinePushShowDetailAb iMOfflinePushShowDetailAb = IMOfflinePushShowDetailAb.a;
        IMOfflinePushShowDetailAb.LIZIZ(aLambdaS112S0110000_48.z1);
        ((AbstractC2251971CyO) aLambdaS112S0110000_48.l0).LJ("im_msg_detail").LJ.setValue(Integer.valueOf(aLambdaS112S0110000_48.z1 ? 1 : 0));
        ((AbstractC2251971CyO) aLambdaS112S0110000_48.l0).LIZ.LIZIZ();
        CrashlyticsWrapper.log("IMOfflinePushShowDetailAb", rsp.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        List<? extends InterfaceC2254121D4l> listListOf;
        C1D4N build = (C1D4N) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        C2254091D4i c2254091D4i = new C2254091D4i(aLambdaS112S0110000_48.z1);
        build.getClass();
        build.LIZJ = c2254091D4i;
        C1D4K c1d4k = (C1D4K) aLambdaS112S0110000_48.l0;
        FTDSimpleUser fTDSimpleUser = c1d4k.LIZJ;
        List<FTDSimpleUser> list = c1d4k.LIZLLL;
        if (fTDSimpleUser != null) {
            Bundle bundle = new Bundle();
            C1D4H.LJ(bundle, "familiar_new_update_number_dot");
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1D4S(bundle, fTDSimpleUser, new C1D3W(true, !StoryExpManager.LIZ(), 9)));
        } else if (list != null) {
            Bundle bundle2 = new Bundle();
            C1D4H.LJ(bundle2, "familiar_new_update_number_dot");
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1D4J(bundle2, list, new C1D3U(true, !StoryExpManager.LIZ(), SettingsManager.getInstance().getLongValue("familiar_multi_avatar_no_click_time_interval", 300L), true, SettingsManager.getInstance().getLongValue("familiar_multi_avatar_change_time_interval", 300L), 65)));
        } else {
            listListOf = null;
        }
        build.LIZIZ = listListOf;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        List<User> list;
        List<User> list2;
        LastSelectInfo lastSelectInfo = (LastSelectInfo) obj;
        if (lastSelectInfo != null && (list2 = lastSelectInfo.LIZ) != null) {
            UserSelectCombineViewModel userSelectCombineViewModel = (UserSelectCombineViewModel) aLambdaS112S0110000_48.l0;
            C02FH.LIZ(list2);
            userSelectCombineViewModel.fl1(list2);
            ((ArrayList) userSelectCombineViewModel.e).addAll(list2);
        }
        NextLiveData nextLiveData = ((UserSelectCombineViewModel) aLambdaS112S0110000_48.l0).h;
        if (lastSelectInfo != null) {
            list = lastSelectInfo.LIZ;
        } else {
            list = null;
        }
        nextLiveData.setValue(list);
        ((UserSelectCombineViewModel) aLambdaS112S0110000_48.l0).getClass();
        List<Object> listGl1 = ((UserSelectCombineViewModel) aLambdaS112S0110000_48.l0).gl1();
        if (aLambdaS112S0110000_48.z1) {
            ((UserSelectCombineViewModel) aLambdaS112S0110000_48.l0).cl1(listGl1, true);
        }
        UserSelectCombineViewModel userSelectCombineViewModel2 = (UserSelectCombineViewModel) aLambdaS112S0110000_48.l0;
        userSelectCombineViewModel2.i = 1;
        userSelectCombineViewModel2.hl1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        C2262381Da5 c2262381Da5;
        C2262381Da5 c2262381Da52;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (aLambdaS112S0110000_48.z1 && iIntValue > 4) {
            C2262931Day c2262931DayLJIIL = ((PostTabNetworkOptComponent) aLambdaS112S0110000_48.l0).LJIIL();
            if (c2262931DayLJIIL != null && (c2262381Da52 = c2262931DayLJIIL.LIZLLL) != null) {
                c2262381Da52.LJIJJLI = true;
            }
            if (NetRecoverOptAB.LIZ()) {
                InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = ((PostTabNetworkOptComponent) aLambdaS112S0110000_48.l0).LJIIIZ();
                if (interfaceC2263171DbMLJIIIZ != null) {
                    interfaceC2263171DbMLJIIIZ.tryRefreshList();
                }
                NetRecoverOptAB.LIZIZ(true);
            } else {
                NetRecoverOptAB.LIZIZ(false);
            }
            C2262931Day c2262931DayLJIIL2 = ((PostTabNetworkOptComponent) aLambdaS112S0110000_48.l0).LJIIL();
            if (c2262931DayLJIIL2 != null && (c2262381Da5 = c2262931DayLJIIL2.LIZLLL) != null) {
                c2262381Da5.LJIJJLI = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        C2252831Czm c2252831Czm = (C2252831Czm) obj;
        LiveTabViewModel liveTabViewModel = (LiveTabViewModel) aLambdaS112S0110000_48.l0;
        liveTabViewModel.f = c2252831Czm.LIZJ;
        liveTabViewModel.h += 10;
        liveTabViewModel.d = c2252831Czm;
        liveTabViewModel.i += ((ArrayList) c2252831Czm.LIZIZ).size();
        InterfaceC2252891Czs interfaceC2252891Czs = ((LiveTabViewModel) aLambdaS112S0110000_48.l0).n;
        if (interfaceC2252891Czs != null) {
            Intrinsics.checkNotNull(c2252831Czm);
            interfaceC2252891Czs.LIZ(c2252831Czm, aLambdaS112S0110000_48.z1);
        }
        LiveTabViewModel liveTabViewModel2 = (LiveTabViewModel) aLambdaS112S0110000_48.l0;
        liveTabViewModel2.g = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess, isLoadMore(");
        sb.append(aLambdaS112S0110000_48.z1);
        sb.append("), size(");
        sb.append(((ArrayList) c2252831Czm.LIZIZ).size());
        sb.append(')');
        C2124908Ea.LIZ(liveTabViewModel2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS112S0110000_48 aLambdaS112S0110000_48, Object obj) {
        Throwable th = (Throwable) obj;
        LiveTabViewModel liveTabViewModel = (LiveTabViewModel) aLambdaS112S0110000_48.l0;
        liveTabViewModel.g = false;
        InterfaceC2252891Czs interfaceC2252891Czs = liveTabViewModel.n;
        if (interfaceC2252891Czs != null) {
            interfaceC2252891Czs.onFailed();
        }
        if (!aLambdaS112S0110000_48.z1) {
            ((LiveTabViewModel) aLambdaS112S0110000_48.l0).f11093m = true;
        }
        LiveTabViewModel liveTabViewModel2 = (LiveTabViewModel) aLambdaS112S0110000_48.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed, isLoadMore(");
        sb.append(aLambdaS112S0110000_48.z1);
        sb.append("), msg(");
        sb.append(th.getMessage());
        sb.append(')');
        C2124908Ea.LIZ(liveTabViewModel2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(LiveTabViewModel liveTabViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveTabViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S0110000_48(List list, List<User> list2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(MusicPlayerV2 musicPlayerV2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPlayerV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(PermissionMateNotShareItem permissionMateNotShareItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = permissionMateNotShareItem;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(UserSelectCombineViewModel userSelectCombineViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = userSelectCombineViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(boolean z, AbstractC2251971CyO abstractC2251971CyO, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = abstractC2251971CyO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S0110000_48(boolean z, boolean z2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0110000_48(boolean z, UiQualityCollectView uiQualityCollectView, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = uiQualityCollectView;
    }
}
