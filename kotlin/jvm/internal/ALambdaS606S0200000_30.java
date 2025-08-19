package kotlin.jvm.internal;

import X.AbstractC1441160nUt;
import X.AbstractC1470360oFz;
import X.AbstractC1478870oTi;
import X.AbstractC1478900oTl;
import X.C06KA;
import X.C0C2R;
import X.C1367805Gv;
import X.C1423900n33;
import X.C1435400nLb;
import X.C1437620nPB;
import X.C1440620nU1;
import X.C1440900nUT;
import X.C1461020o0v;
import X.C1462430o3C;
import X.C1462500o3J;
import X.C1463030o4A;
import X.C1463260o4X;
import X.C1464280o6B;
import X.C1469950oFK;
import X.C1470410oG4;
import X.C1478850oTg;
import X.C1478940oTp;
import X.C1478960oTr;
import X.C1621630sBy;
import X.C635680Opn;
import X.C791560Uud;
import X.InterfaceC1432340nGf;
import X.InterfaceC1435540nLp;
import X.InterfaceC1437650nPE;
import X.InterfaceC1475940oOz;
import X.InterfaceC1480250oVw;
import X.InterfaceC1480270oVy;
import X.InterfaceC1480300oW1;
import Y.AObjectS123S0000000_30;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserListFragment;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudResultType$ClientResultType;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.EnterRoomShelfInfoStateMachine;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.ComponentState;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerWebComponentV2;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.TopAssetMsgService;
import com.bytedance.android.livesdk.revenue.service.effect.RevStickerPanel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS606S0200000_30 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(InterfaceC1432340nGf interfaceC1432340nGf, C1423900n33 c1423900n33, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1432340nGf;
        this.l1 = c1423900n33;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(InterfaceC1437650nPE interfaceC1437650nPE, LiveSoundEffectHelper liveSoundEffectHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1437650nPE;
        this.l1 = liveSoundEffectHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(C1440900nUT c1440900nUT, StartLiveVisibilityContext startLiveVisibilityContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1440900nUT;
        this.l1 = startLiveVisibilityContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS606S0200000_30(List list, List<C1440620nU1> list2, C1440620nU1 c1440620nU1) {
        super(2);
        this.$t = c1440620nU1;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(JSONObject jSONObject, Object obj, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS606S0200000_30(List list, List<NameValuePair> list2, NameValuePair nameValuePair) {
        super(2);
        this.$t = nameValuePair;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(ChooseLimitUserListFragment chooseLimitUserListFragment, StartLiveVisibilityContext startLiveVisibilityContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = chooseLimitUserListFragment;
        this.l0 = startLiveVisibilityContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        InterfaceC1480270oVy interfaceC1480270oVy = (InterfaceC1480270oVy) obj;
        InterfaceC1480300oW1 interfaceC1480300oW1 = ((TopAssetMsgService) aLambdaS606S0200000_30.l1).b;
        RevStickerPanel revStickerPanel = RevStickerPanel.EFFECT_ATMOSPHERE;
        Intrinsics.checkNotNull(interfaceC1480270oVy);
        interfaceC1480300oW1.v30(revStickerPanel, interfaceC1480270oVy, (InterfaceC1480250oVw) aLambdaS606S0200000_30.l0, new AObjectS123S0000000_30(3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        CloudResultType$ClientResultType resultType = (CloudResultType$ClientResultType) obj;
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ((CloudExecutor) aLambdaS606S0200000_30.l1).LIZ((InterfaceC1475940oOz) aLambdaS606S0200000_30.l0, resultType, errMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) throws JSONException {
        String oldKey = (String) obj;
        String newKey = (String) obj2;
        Intrinsics.checkNotNullParameter(oldKey, "oldKey");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        ((JSONObject) aLambdaS606S0200000_30.l0).put(newKey, aLambdaS606S0200000_30.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(TopAssetMsgService topAssetMsgService, InterfaceC1480250oVw interfaceC1480250oVw, int i) {
        super(2);
        this.$t = i;
        this.l1 = topAssetMsgService;
        this.l0 = interfaceC1480250oVw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        final List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        ((ChooseLimitUserListFragment) aLambdaS606S0200000_30.l1).hideCenterStatus();
        View view_$_findCachedViewById = ((ChooseLimitUserListFragment) aLambdaS606S0200000_30.l1)._$_findCachedViewById(R.id.woi);
        if (view_$_findCachedViewById != null) {
            final ChooseLimitUserListFragment chooseLimitUserListFragment = (ChooseLimitUserListFragment) aLambdaS606S0200000_30.l1;
            final StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS606S0200000_30.l0;
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nUY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<?> list2 = list;
                    if (list2 != null) {
                        C1440940nUX c1440940nUX = chooseLimitUserListFragment.mAdapter;
                        c1440940nUX.getClass();
                        c1440940nUX.setItems(list2);
                        c1440940nUX.notifyDataSetChanged();
                        if (list.isEmpty()) {
                            ChooseLimitUserListFragment chooseLimitUserListFragment2 = chooseLimitUserListFragment;
                            if (chooseLimitUserListFragment2.mSelectedFilter != 0) {
                                chooseLimitUserListFragment2.showCenterLoadEmpty();
                            }
                        }
                    }
                    chooseLimitUserListFragment.changeConfirmBtnStatus();
                    if (chooseLimitUserListFragment.mSelectedFilter == 0) {
                        if (startLiveVisibilityContext.xl1()) {
                            StartLiveVisibilityContext startLiveVisibilityContext2 = startLiveVisibilityContext;
                            if (startLiveVisibilityContext2.N == ((C1440900nUT) CollectionsKt___CollectionsKt.last((List) startLiveVisibilityContext2.K)).LIZ) {
                                ALogger.d(chooseLimitUserListFragment.TAG, "refresh ALL empty");
                                chooseLimitUserListFragment.showCenterLoadEmpty();
                                return;
                            }
                        }
                        chooseLimitUserListFragment.hideCenterStatus();
                        return;
                    }
                    List<Object> list3 = list;
                    if (list3 != null && list3.isEmpty()) {
                        chooseLimitUserListFragment.showCenterLoadEmpty();
                    } else {
                        chooseLimitUserListFragment.hideCenterStatus();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        String newKey = (String) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        ((List) aLambdaS606S0200000_30.l1).add(new C1440620nU1(newKey, ((C1440620nU1) aLambdaS606S0200000_30.l0).b));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        if (((WebView) obj2) == null) {
            GameStickerWebComponentV2 gameStickerWebComponentV2 = (GameStickerWebComponentV2) aLambdaS606S0200000_30.l1;
            gameStickerWebComponentV2.LIZJ = ComponentState.FAIL;
            gameStickerWebComponentV2.LJI = -2002;
            ((Function2) aLambdaS606S0200000_30.l0).invoke(-2002, "web view is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        GameStickerWebComponentV2 gameStickerWebComponentV2 = (GameStickerWebComponentV2) aLambdaS606S0200000_30.l1;
        gameStickerWebComponentV2.LIZJ = ComponentState.FAIL;
        gameStickerWebComponentV2.LJI = -2002;
        String str = "unknown error";
        if (th != null) {
            Function2 function2 = (Function2) aLambdaS606S0200000_30.l0;
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            function2.invoke(-2002, str);
        } else {
            ((Function2) aLambdaS606S0200000_30.l0).invoke(-2002, "unknown error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        Sticker sticker = (Sticker) obj;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        sticker.setDownloaded(((InterfaceC1432340nGf) aLambdaS606S0200000_30.l0).H4(sticker));
        if (!sticker.isDownloaded()) {
            InterfaceC1432340nGf interfaceC1432340nGf = (InterfaceC1432340nGf) aLambdaS606S0200000_30.l0;
            final C1423900n33 c1423900n33 = (C1423900n33) aLambdaS606S0200000_30.l1;
            interfaceC1432340nGf.E4(new InterfaceC1435540nLp() { // from class: X.0n35
                @Override // X.InterfaceC1435540nLp
                public final void LLJJI(Sticker sticker2) {
                }

                @Override // X.InterfaceC1435540nLp
                public final void LJZI(Sticker sticker2, String str) {
                    if (sticker2 != null) {
                        c1423900n33.LIZIZ(sticker2);
                    }
                }

                @Override // X.InterfaceC1435540nLp
                public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DownloadFail error:");
                    sb.append(exceptionResult);
                    ALogger.e("CupRecognitionManager", StringBuilderCache.release(sb));
                }
            }, sticker, "magicGestureActivity");
        } else {
            ((C1423900n33) aLambdaS606S0200000_30.l1).LIZIZ(sticker);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        String newKey = (String) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        ((List) aLambdaS606S0200000_30.l1).add(new NameValuePair(newKey, ((NameValuePair) aLambdaS606S0200000_30.l0).getValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(CloudExecutor cloudExecutor, InterfaceC1475940oOz interfaceC1475940oOz, int i) {
        super(2);
        this.$t = i;
        this.l1 = cloudExecutor;
        this.l0 = interfaceC1475940oOz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        List<C0C2R> roomStamps;
        C1478960oTr on = (C1478960oTr) obj;
        C1470410oG4 it = (C1470410oG4) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C06KA c06ka = C06KA.LIZ;
        if (c06ka.getValue().LJ() && c06ka.getValue().LJIILL()) {
            Room room = ((EnterRoomShelfInfoStateMachine) aLambdaS606S0200000_30.l1).LIZ.g;
            if (room != null) {
                roomStamps = room.getRoomStamps();
            } else {
                roomStamps = null;
            }
            if (C1469950oFK.LIZIZ(roomStamps)) {
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS606S0200000_30.l0;
                C1478940oTp c1478940oTp = new C1478940oTp(null);
                C1478850oTg c1478850oTg = C1478850oTg.LIZ;
                stateDefinitionBuilder.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478940oTp, c1478850oTg);
            }
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS606S0200000_30.l0;
        C1478960oTr c1478960oTr = C1478960oTr.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478960oTr, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        List<Sticker> list = (List) obj;
        Throwable th = (Throwable) obj2;
        if (list != null && !list.isEmpty() && th == null) {
            LiveSoundEffectHelper liveSoundEffectHelper = (LiveSoundEffectHelper) aLambdaS606S0200000_30.l1;
            for (Sticker sticker : list) {
                Intrinsics.checkNotNull(sticker);
                liveSoundEffectHelper.getClass();
                List<String> list2 = LiveEffectContext.LJII;
                sticker.setDownloaded(C1435400nLb.LIZ(liveSoundEffectHelper.a).LIZIZ().getLiveComposerPresenter().H4(sticker));
                if (!sticker.isDownloaded() && LiveSoundEffectHelper.LIZ(sticker)) {
                    LiveSoundEffectHelper.LJFF(liveSoundEffectHelper, sticker, new C1437620nPB(liveSoundEffectHelper, sticker), null, 4);
                }
                liveSoundEffectHelper.f.add(sticker);
            }
            InterfaceC1437650nPE interfaceC1437650nPE = (InterfaceC1437650nPE) aLambdaS606S0200000_30.l0;
            if (interfaceC1437650nPE != null) {
                interfaceC1437650nPE.onSuccess(list);
            }
        } else {
            InterfaceC1437650nPE interfaceC1437650nPE2 = (InterfaceC1437650nPE) aLambdaS606S0200000_30.l0;
            if (interfaceC1437650nPE2 != null) {
                interfaceC1437650nPE2.onError();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(StartLiveVisibilityContext startLiveVisibilityContext, C1440900nUT c1440900nUT, int i) {
        super(2);
        this.$t = i;
        this.l1 = startLiveVisibilityContext;
        this.l0 = c1440900nUT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        Integer numValueOf;
        List list = (List) obj;
        ((Boolean) obj2).booleanValue();
        StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS606S0200000_30.l1;
        startLiveVisibilityContext.L = false;
        if (list != null) {
            C1440900nUT c1440900nUT = (C1440900nUT) aLambdaS606S0200000_30.l0;
            if (C635680Opn.LIZ().booleanValue() && c1440900nUT.LIZ == 4 && ((!list.isEmpty()) || c1440900nUT.LIZIZ.LIZJ)) {
                AbstractC1441160nUt abstractC1441160nUt = c1440900nUT.LIZIZ;
                if (abstractC1441160nUt.LJFF) {
                    abstractC1441160nUt.LJFF = false;
                    List<Object> list2 = startLiveVisibilityContext.G;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b02e);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    ((ArrayList) list2).add(new C791560Uud(strLJJIII, true));
                }
            }
            ((ArrayList) startLiveVisibilityContext.G).addAll(list);
        }
        StartLiveVisibilityContext startLiveVisibilityContext2 = (StartLiveVisibilityContext) aLambdaS606S0200000_30.l1;
        startLiveVisibilityContext2.el1(startLiveVisibilityContext2.G, true);
        String str = ((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreAllUserList: mIsRefresh = true ,refresh for ");
        sb.append((C1440900nUT) aLambdaS606S0200000_30.l0);
        sb.append(" ,result size:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.d(str, StringBuilderCache.release(sb));
        if (((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).xl1()) {
            ALogger.d(((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).h, "load more FILTER_ALL 2");
            ((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).zl1(0);
            ALogger.d(((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).h, "loadMoreAllUserList: until now empty, trigger loadMoreAll again");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Long lInvoke = ((C1440900nUT) aLambdaS606S0200000_30.l0).LIZLLL.invoke();
        if (lInvoke != null) {
            StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS606S0200000_30.l1;
            C1440900nUT c1440900nUT = (C1440900nUT) aLambdaS606S0200000_30.l0;
            long jLongValue = lInvoke.longValue();
            String str = startLiveVisibilityContext.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshAllUserList: getCount for ");
            sb.append(c1440900nUT);
            sb.append(" :[");
            sb.append(jLongValue);
            sb.append(']');
            ALogger.d(str, StringBuilderCache.release(sb));
            if (jLongValue != 0) {
                List<Object> list = startLiveVisibilityContext.G;
                String strLJJIIJ = C1621630sBy.LJJIIJ(c1440900nUT.LJ, c1440900nUT.LIZLLL.invoke());
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                ((ArrayList) list).add(new C791560Uud(strLJJIIJ, false));
            }
        }
        StartLiveVisibilityContext startLiveVisibilityContext2 = (StartLiveVisibilityContext) aLambdaS606S0200000_30.l1;
        startLiveVisibilityContext2.gl1(startLiveVisibilityContext2.G, true);
        ((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).Pl1(((C1440900nUT) aLambdaS606S0200000_30.l0).LIZ);
        StartLiveVisibilityContext startLiveVisibilityContext3 = (StartLiveVisibilityContext) aLambdaS606S0200000_30.l1;
        startLiveVisibilityContext3.L = true;
        if (startLiveVisibilityContext3.xl1()) {
            ALogger.d(((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).h, "load more FILTER_ALL");
            ((StartLiveVisibilityContext) aLambdaS606S0200000_30.l1).zl1(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS606S0200000_30(C1463260o4X c1463260o4X, LinearLayoutManager linearLayoutManager, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1463260o4X;
        this.l0 = linearLayoutManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS606S0200000_30 aLambdaS606S0200000_30, Object obj, Object obj2) {
        NextLiveData<List<Object>> nextLiveData;
        List<Object> value;
        C1462500o3J c1462500o3J;
        String strLIZIZ;
        C1463030o4A c1463030o4A;
        RecyclerView recyclerView;
        String strLIZIZ2;
        C1462500o3J c1462500o3J2;
        String strLIZIZ3;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue <= 0) {
            iIntValue = 0;
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = ((C1463260o4X) aLambdaS606S0200000_30.l1).o;
        if (absOpenFeaturePanelViewModel != null && (nextLiveData = absOpenFeaturePanelViewModel.k) != null && (value = nextLiveData.getValue()) != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) aLambdaS606S0200000_30.l0;
            while (iIntValue <= iIntValue2 && iIntValue < value.size()) {
                String currentSwitchSceneSource = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource();
                String str = "";
                if (!TextUtils.equals(currentSwitchSceneSource, "link_interact_panel_tab") && !TextUtils.equals(currentSwitchSceneSource, "link_setting_panel") && !TextUtils.equals(currentSwitchSceneSource, "link_playmode_panel")) {
                    Object obj3 = value.get(iIntValue);
                    if ((obj3 instanceof C1462500o3J) && (c1462500o3J2 = (C1462500o3J) obj3) != null) {
                        C1464280o6B c1464280o6BLJ = c1462500o3J2.u.LJ();
                        if (c1464280o6BLJ == null || (strLIZIZ3 = c1464280o6BLJ.LIZIZ()) == null) {
                            strLIZIZ3 = "";
                        }
                        InteractEntranceCell interactEntranceCell = c1462500o3J2.u;
                        String str2 = interactEntranceCell.b;
                        C1461020o0v c1461020o0v = InteractID.Companion;
                        int i = interactEntranceCell.a;
                        c1461020o0v.getClass();
                        InteractID interactIDLIZIZ = C1461020o0v.LIZIZ(i);
                        InteractEntranceCell interactEntranceCell2 = c1462500o3J2.u;
                        C1462430o3C.LIZJ(strLIZIZ3, str2, interactIDLIZIZ, "use_recently", interactEntranceCell2.e, interactEntranceCell2.f5711t, interactEntranceCell2);
                    }
                    Object obj4 = value.get(iIntValue);
                    if ((obj4 instanceof C1463030o4A) && (c1463030o4A = (C1463030o4A) obj4) != null) {
                        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iIntValue);
                        if ((viewFindViewByPosition instanceof C1367805Gv) && (recyclerView = (RecyclerView) viewFindViewByPosition) != null) {
                            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                            if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
                                for (C1462500o3J c1462500o3J3 : c1463030o4A.LIZ) {
                                    C1464280o6B c1464280o6BLJ2 = c1462500o3J3.u.LJ();
                                    if (c1464280o6BLJ2 == null || (strLIZIZ2 = c1464280o6BLJ2.LIZIZ()) == null) {
                                        strLIZIZ2 = "";
                                    }
                                    InteractEntranceCell interactEntranceCell3 = c1462500o3J3.u;
                                    String str3 = interactEntranceCell3.b;
                                    C1461020o0v c1461020o0v2 = InteractID.Companion;
                                    int i2 = interactEntranceCell3.a;
                                    c1461020o0v2.getClass();
                                    InteractID interactIDLIZIZ2 = C1461020o0v.LIZIZ(i2);
                                    InteractEntranceCell interactEntranceCell4 = c1462500o3J3.u;
                                    C1462430o3C.LIZJ(strLIZIZ2, str3, interactIDLIZIZ2, "use_recently", interactEntranceCell4.e, interactEntranceCell4.f5711t, interactEntranceCell4);
                                }
                            }
                        }
                    }
                } else {
                    Object obj5 = value.get(iIntValue);
                    if ((obj5 instanceof C1462500o3J) && (c1462500o3J = (C1462500o3J) obj5) != null) {
                        C1464280o6B c1464280o6BLJ3 = c1462500o3J.u.LJ();
                        if (c1464280o6BLJ3 != null && (strLIZIZ = c1464280o6BLJ3.LIZIZ()) != null) {
                            str = strLIZIZ;
                        }
                        InteractEntranceCell interactEntranceCell5 = c1462500o3J.u;
                        String str4 = interactEntranceCell5.b;
                        C1461020o0v c1461020o0v3 = InteractID.Companion;
                        int i3 = interactEntranceCell5.a;
                        c1461020o0v3.getClass();
                        InteractID interactIDLIZIZ3 = C1461020o0v.LIZIZ(i3);
                        Intrinsics.checkNotNull(currentSwitchSceneSource);
                        InteractEntranceCell interactEntranceCell6 = c1462500o3J.u;
                        C1462430o3C.LIZJ(str, str4, interactIDLIZIZ3, currentSwitchSceneSource, interactEntranceCell6.e, interactEntranceCell6.f5711t, interactEntranceCell6);
                    }
                }
                iIntValue++;
                if (iIntValue < 0) {
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS606S0200000_30(GameStickerWebComponentV2 gameStickerWebComponentV2, GameStickerWebComponentV2 gameStickerWebComponentV22, Function2<? super Integer, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = gameStickerWebComponentV2;
        this.l0 = gameStickerWebComponentV22;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS606S0200000_30 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS606S0200000_30.invoke$0(kotlin.jvm.internal.ALambdaS606S0200000_30, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS606S0200000_30(EnterRoomShelfInfoStateMachine enterRoomShelfInfoStateMachine, EnterRoomShelfInfoStateMachine enterRoomShelfInfoStateMachine2, StateMachine.GraphBuilder<AbstractC1478900oTl, AbstractC1470360oFz, AbstractC1478870oTi>.StateDefinitionBuilder<C1478960oTr> stateDefinitionBuilder) {
        super(2);
        this.$t = stateDefinitionBuilder;
        this.l1 = enterRoomShelfInfoStateMachine;
        this.l0 = enterRoomShelfInfoStateMachine2;
    }
}
