package kotlin.jvm.internal;

import X.C0INK;
import X.C141A;
import X.C141G;
import X.C141I;
import X.C141R;
import X.C141T;
import X.C20108113fI;
import X.C20108213fJ;
import X.C20231413zB;
import X.C469520IMp;
import X.InterfaceC20099213dr;
import X.InterfaceC20108313fK;
import Y.ACallableS0S2200100_40;
import Y.ACallableS9S0200100_40;
import Y.AContinuationS685S0100000_40;
import android.util.LruCache;
import android.view.View;
import bolts.Task;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.j1;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.psmv3.PlaySessionManagerV3;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public class ALambdaS117S0400000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS117S0400000_40 aLambdaS117S0400000_40, Object obj) {
        C141T c141t = (C141T) obj;
        C141G.LIZ("request loadMore success");
        ((C141I) aLambdaS117S0400000_40.l3).LJ = false;
        ((C141R) aLambdaS117S0400000_40.l0).LIZJ(c141t.LIZIZ, (C141A) aLambdaS117S0400000_40.l2);
        Function1 function1 = (Function1) aLambdaS117S0400000_40.l1;
        Intrinsics.checkNotNull(c141t);
        function1.invoke(c141t);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, X.13Zb, com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS117S0400000_40 aLambdaS117S0400000_40, Object obj) {
        ?? e = (PlaySessionV3) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        if (((PlaySessionV3) aLambdaS117S0400000_40.l1).LJIILIIL == e.LJIILIIL) {
            ((Ref.BooleanRef) aLambdaS117S0400000_40.l2).element = true;
        } else if (((ArrayList) aLambdaS117S0400000_40.l0).contains(Integer.valueOf(e.LJIILIIL))) {
            ((Ref.ObjectRef) aLambdaS117S0400000_40.l3).element = e;
        } else {
            ((ArrayList) aLambdaS117S0400000_40.l0).add(Integer.valueOf(e.LJIILIIL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS117S0400000_40 aLambdaS117S0400000_40, Object obj) throws NumberFormatException {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        h0 h0Var = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).a;
        if (h0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var = null;
        }
        LandingPageMiniAppInfo record = (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1;
        String userId = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).getUserId();
        String hostAppId = (String) ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).p1.getValue();
        h0Var.getClass();
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(hostAppId, "hostAppId");
        List<LandingPageMiniAppInfo> value = h0Var.b.getValue();
        if (value != null) {
            value.add(0, record);
            h0Var.b.setValue(value);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (record.getType() == -2) {
                Task.callInBackground(new ACallableS0S2200100_40(record, userId, hostAppId, jCurrentTimeMillis, h0Var, 2));
            } else {
                Task.callInBackground(new ACallableS9S0200100_40(record, jCurrentTimeMillis, h0Var, 5));
            }
        }
        ((LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1).setCollected(true);
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS117S0400000_40.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        DmtToast.makeNeutralToast(((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).getApplicationContext(), R.string.__res_0x7f115ba8).show();
        C20231413zB.LJIL(((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).L, (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1);
        int i = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).L;
        if (((MiniAppType) aLambdaS117S0400000_40.l2) == MiniAppType.RECENT_USED) {
            str = "recently_use";
        } else {
            str = "collect_use";
        }
        C20231413zB.LJJIFFI(i, (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1, str, "collect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS117S0400000_40 aLambdaS117S0400000_40, Object obj) {
        InterfaceC20108313fK action = (InterfaceC20108313fK) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        PlaySessionManagerV3 playSessionManagerV3 = (PlaySessionManagerV3) aLambdaS117S0400000_40.l3;
        C20108213fJ c20108213fJLIZIZ = action.LIZIZ(playSessionManagerV3.LIZLLL, (PrepareData) aLambdaS117S0400000_40.l0, (OnUIPlayListener) aLambdaS117S0400000_40.l2, playSessionManagerV3.LJFF);
        PrepareData prepareData = (PrepareData) aLambdaS117S0400000_40.l0;
        PlaySessionManagerV3 playSessionManagerV32 = (PlaySessionManagerV3) aLambdaS117S0400000_40.l3;
        OnUIPlayListener onUIPlayListener = (OnUIPlayListener) aLambdaS117S0400000_40.l2;
        InterfaceC20099213dr interfaceC20099213dr = (InterfaceC20099213dr) aLambdaS117S0400000_40.l1;
        boolean z = false;
        if (!c20108213fJLIZIZ.LIZ) {
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZIZ(c20108213fJLIZIZ.LIZLLL, prepareData.LJI, String.valueOf(c20108213fJLIZIZ.LJ), prepareData.LJIJ);
        } else {
            if (c20108213fJLIZIZ.LIZIZ == null) {
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache2 = C469520IMp.LIZ;
                C469520IMp.LIZJ(13, prepareData.LJI, prepareData.LJIJ);
            }
            PlaySessionV3 playSessionV3 = c20108213fJLIZIZ.LIZIZ;
            if (playSessionV3 != null) {
                prepareData.LJLILLLLZI = playSessionManagerV32.LJI;
                prepareData.LJLJI = playSessionV3.LJIL.ordinal();
                C20108113fI.LIZ("Manager", new ALambdaS564S0200000_39(playSessionManagerV32, playSessionV3, 93));
                C20108113fI.LIZ("Manager", new ALambdaS564S0200000_39(playSessionV3, action, 94));
                playSessionV3.LJIJI(onUIPlayListener);
                playSessionV3.LJIJJLI(interfaceC20099213dr);
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache3 = C469520IMp.LIZ;
                C469520IMp.LIZJ(-1, prepareData.LJI, prepareData.LJIJ);
                PrepareData prepareData2 = playSessionV3.LJII;
                if (prepareData2 != null && prepareData2.LJFF(prepareData) && PlayerSettingCenter.isSamePrepareDataPrepareResume().booleanValue()) {
                    if (!playSessionV3.LJIIIZ && !playSessionV3.LJIIJ) {
                        if (Intrinsics.areEqual(playSessionManagerV32.LIZLLL, c20108213fJLIZIZ.LIZIZ)) {
                            C20108113fI.LIZIZ("PlayControl", "same PrepareData; doNothing， just call resume and return");
                            playSessionV3.LJIIZILJ();
                            z = true;
                        }
                    } else {
                        C20108113fI.LIZIZ("PlayControl", "same PrepareData but released， just call prepare");
                    }
                }
                playSessionV3.LJIIL(prepareData);
            } else {
                playSessionV3 = null;
            }
            playSessionManagerV32.LIZLLL = playSessionV3;
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS117S0400000_40 aLambdaS117S0400000_40, Object obj) throws NumberFormatException {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        h0 h0Var = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).a;
        j1 j1Var = null;
        if (h0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var = null;
        }
        LandingPageMiniAppInfo record = (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1;
        String userId = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).getUserId();
        String hostAppId = (String) ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).p1.getValue();
        h0Var.getClass();
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(hostAppId, "hostAppId");
        List<LandingPageMiniAppInfo> value = h0Var.b.getValue();
        if (value != null) {
            value.remove(record);
            h0Var.b.setValue(value);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (record.getType() == -2) {
                Task.callInBackground(new ACallableS0S2200100_40(record, userId, hostAppId, jCurrentTimeMillis, h0Var, 0));
            } else {
                Task.callInBackground(new ACallableS9S0200100_40(record, jCurrentTimeMillis, h0Var, 3));
            }
        }
        List<LandingPageMiniAppInfo> value2 = h0Var.b.getValue();
        boolean z = true;
        if (value2 != null && value2.size() == 10) {
            BdpLogger.d("MiniApp_ProfileBaseActivity", "delayUpdateCollectedData");
            Task<Void> taskDelay = Task.delay(500L);
            Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
            Task<TContinuationResult> taskContinueWith = taskDelay.continueWith(new AContinuationS685S0100000_40(h0Var, 8), Task.BACKGROUND_EXECUTOR);
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
            taskContinueWith.continueWith(new AContinuationS685S0100000_40(h0Var, 9), Task.UI_THREAD_EXECUTOR);
        }
        ((LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1).setCollected(false);
        if (((MiniAppType) aLambdaS117S0400000_40.l2) == MiniAppType.COLLECTED) {
            j1 j1Var2 = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).b;
            if (j1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            } else {
                j1Var = j1Var2;
            }
            List<LandingPageMiniAppInfo> list = j1Var.h;
            LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1;
            for (LandingPageMiniAppInfo landingPageMiniAppInfo2 : list) {
                if (Intrinsics.areEqual(landingPageMiniAppInfo2.getAppId(), landingPageMiniAppInfo.getAppId())) {
                    landingPageMiniAppInfo2.setCollected(false);
                }
            }
        }
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS117S0400000_40.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        DmtToast.makeNeutralToast(((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).getApplicationContext(), R.string.__res_0x7f115bab).show();
        int i = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).L;
        LandingPageMiniAppInfo landingPageMiniAppInfo3 = (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1;
        MiniAppType miniAppType = (MiniAppType) aLambdaS117S0400000_40.l2;
        MiniAppType miniAppType2 = MiniAppType.RECENT_USED;
        if (miniAppType != miniAppType2) {
            z = false;
        }
        C20231413zB.LJIJJLI(i, landingPageMiniAppInfo3, z);
        int i2 = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).L;
        if (((MiniAppType) aLambdaS117S0400000_40.l2) == miniAppType2) {
            str = "recently_use";
        } else {
            str = "collect_use";
        }
        C20231413zB.LJJIFFI(i2, (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1, str, "cancel_collect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS117S0400000_40 aLambdaS117S0400000_40, Object obj) throws NumberFormatException {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        h0 h0Var = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).a;
        if (h0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var = null;
        }
        LandingPageMiniAppInfo record = (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1;
        String userId = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).getUserId();
        String hostAppId = (String) ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).p1.getValue();
        h0Var.getClass();
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(hostAppId, "hostAppId");
        List<LandingPageMiniAppInfo> value = h0Var.a.getValue();
        if (value != null) {
            value.remove(record);
            h0Var.a.setValue(value);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (record.getType() == -2) {
                Task.callInBackground(new ACallableS0S2200100_40(record, userId, hostAppId, jCurrentTimeMillis, h0Var, 1));
            } else {
                Task.callInBackground(new ACallableS9S0200100_40(record, jCurrentTimeMillis, h0Var, 4));
            }
        }
        List<LandingPageMiniAppInfo> value2 = h0Var.a.getValue();
        if (value2 != null && value2.size() == 10) {
            BdpLogger.d("MiniApp_ProfileBaseActivity", "delayUpdateRecentUsedData");
            Task<Void> taskDelay = Task.delay(500L);
            Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
            Task<TContinuationResult> taskContinueWith = taskDelay.continueWith(new AContinuationS685S0100000_40(h0Var, 10), Task.BACKGROUND_EXECUTOR);
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
            taskContinueWith.continueWith(new AContinuationS685S0100000_40(h0Var, 11), Task.UI_THREAD_EXECUTOR);
        }
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS117S0400000_40.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        DmtToast.makeNeutralToast(((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).getApplicationContext(), R.string.__res_0x7f115bb2).show();
        int i = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).L;
        LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1;
        C20231413zB.LJJ(i, landingPageMiniAppInfo, landingPageMiniAppInfo.isCollected());
        int i2 = ((MiniAppLandingPageActivityV2) aLambdaS117S0400000_40.l3).L;
        if (((MiniAppType) aLambdaS117S0400000_40.l2) == MiniAppType.RECENT_USED) {
            str = "recently_use";
        } else {
            str = "collect_use";
        }
        C20231413zB.LJJIFFI(i2, (LandingPageMiniAppInfo) aLambdaS117S0400000_40.l1, str, "delete");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0400000_40(PlaySessionV3 playSessionV3, PlaySessionV3 playSessionV32, Ref.BooleanRef booleanRef, ArrayList<Integer> arrayList, Ref.ObjectRef<PlaySessionV3> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = playSessionV3;
        this.l2 = playSessionV32;
        this.l0 = booleanRef;
        this.l3 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0400000_40(PlaySessionManagerV3 playSessionManagerV3, PrepareData prepareData, OnUIPlayListener onUIPlayListener, InterfaceC20099213dr interfaceC20099213dr, int i) {
        super(1);
        this.$t = i;
        this.l3 = playSessionManagerV3;
        this.l0 = prepareData;
        this.l2 = onUIPlayListener;
        this.l1 = interfaceC20099213dr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0400000_40(C141I c141i, C141I c141i2, C141R<Object> c141r, C141A c141a, Function1<? super C141T, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = c141i;
        this.l0 = c141i2;
        this.l2 = c141r;
        this.l1 = c141a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0400000_40(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2, MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22, LandingPageMiniAppInfo landingPageMiniAppInfo, Ref.ObjectRef<Function0<Unit>> objectRef, MiniAppType miniAppType) {
        super(1);
        this.$t = miniAppType;
        this.l3 = miniAppLandingPageActivityV2;
        this.l1 = miniAppLandingPageActivityV22;
        this.l0 = landingPageMiniAppInfo;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0400000_40(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2, MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22, LandingPageMiniAppInfo landingPageMiniAppInfo, MiniAppType miniAppType, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = miniAppLandingPageActivityV2;
        this.l1 = miniAppLandingPageActivityV22;
        this.l2 = landingPageMiniAppInfo;
        this.l0 = miniAppType;
    }
}
