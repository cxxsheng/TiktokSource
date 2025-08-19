package kotlin.jvm.internal;

import X.C1359240lMl;
import X.C1367840lad;
import X.C1367960lap;
import X.C1368140lb7;
import X.C1368300lbN;
import X.C1368780lc9;
import X.C1369390ld8;
import X.C1373270ljO;
import X.C1373500ljl;
import X.C1376110lny;
import X.C1378960lsZ;
import X.C1380390lus;
import X.C1386360m4V;
import X.InterfaceC699930RQu;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelState;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.MediaListState;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyState;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterState;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarState;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS37S0010000_29 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0010000_29(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1359240lMl listViewConfig = (C1359240lMl) obj;
        Intrinsics.checkNotNullParameter(listViewConfig, "listViewConfig");
        listViewConfig.LIZ = aLambdaS37S0010000_29.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        FilterPanelState setState = (FilterPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.selectedFilter, aLambdaS37S0010000_29.z0, setState.data, setState.enterFilterBoxEvent, setState.pendingSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, 0, 0, null, false, 0, 0, aLambdaS37S0010000_29.z0, false, 767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, 0, 0, null, aLambdaS37S0010000_29.z0, 0, 0, false, false, 991);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, 0, 0, null, false, 0, 0, false, aLambdaS37S0010000_29.z0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, aLambdaS37S0010000_29.z0, false, 0, 0, null, false, 0, 0, false, false, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1368140lb7 setState = (C1368140lb7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1368140lb7.LIZ(setState, aLambdaS37S0010000_29.z0, null, null, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, aLambdaS37S0010000_29.z0, false, false, false, 0, 0, null, false, 0, 2045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1378960lsZ mobPanelLoadEvent = (C1378960lsZ) obj;
        Intrinsics.checkNotNullParameter(mobPanelLoadEvent, "$this$mobPanelLoadEvent");
        if (aLambdaS37S0010000_29.z0) {
            mobPanelLoadEvent.getClass();
            mobPanelLoadEvent.LIZ = "tab_more";
        } else {
            mobPanelLoadEvent.getClass();
            mobPanelLoadEvent.LIZ = "tab";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        EditBeautyState setState = (EditBeautyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        EditFilterState setState = (EditFilterState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.curFilter, setState.cancelStatus, setState.data, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1386360m4V setState = (C1386360m4V) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS37S0010000_29.z0;
        boolean z2 = setState.LIZ;
        setState.getClass();
        return new C1386360m4V(z2, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, null, null, null, null, null, null, null, null, null, null, aLambdaS37S0010000_29.z0, 0, null, null, 491519);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, null, null, null, null, null, null, null, false, 0, null, null, 524285);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, aLambdaS37S0010000_29.z0, null, null, null, null, null, false, null, null, null, null, null, null, false, 134216703);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, aLambdaS37S0010000_29.z0, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217215);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, aLambdaS37S0010000_29.z0, 0, 0.0f, null, null, null, null, null, 130559);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1369390ld8 setState = (C1369390ld8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1369390ld8.LIZ(setState, null, null, null, null, null, null, null, null, new UIEvent(Boolean.valueOf(!aLambdaS37S0010000_29.z0)), null, null, null, null, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, 114431);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, new UIEvent(new Pair(Boolean.FALSE, Boolean.valueOf(aLambdaS37S0010000_29.z0))), null, null, null, null, null, null, null, null, null, 4093);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, null, null, null, null, null, 4087);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        MediaListState setState = (MediaListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.previewOn, setState.stateEvent, setState.navigationEvent, setState.selectCountEvent, setState.showStatus, new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.exitManageMode, setState.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        EditStickerPanelState setStateImmediate = (EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.stickerViewVisibleEvent, setStateImmediate.selectEffectEvent, setStateImmediate.locationErrorEvent, setStateImmediate.temperatureErrorEvent, setStateImmediate.launchChooseImageActivityEvent, setStateImmediate.launchSearchPanel, new JediBooleanEvent(aLambdaS37S0010000_29.z0), setStateImmediate.refreshCustomStickerEvent, setStateImmediate.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        KeyBoardToolbarState setState = (KeyBoardToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.curBg, new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.showInteractView, setState.hideInteractView, setState.enableSetShowInProfile, setState.showInProfile, setState.bgData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        MediaListState setState = (MediaListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.previewOn, setState.stateEvent, setState.navigationEvent, setState.selectCountEvent, setState.showStatus, setState.albumDeleted, new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        MediaListState setState = (MediaListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.stateEvent, setState.navigationEvent, setState.selectCountEvent, setState.showStatus, setState.albumDeleted, setState.exitManageMode, setState.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, null, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, null, null, null, null, null, null, false, 0, null, null, 524255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, null, null, null, null, null, null, null, new UIEvent(Boolean.valueOf(aLambdaS37S0010000_29.z0)), null, null, false, 0, null, null, 520191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1368300lbN it = (C1368300lbN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS37S0010000_29.z0) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = new StringBuilder("viki filter, DefaultFilterRepository#fetchDataWithReturn -> ret -> filterTable=");
            List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list = it.LIZ.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((EffectCategoryResponse) ((Pair) it2.next()).getFirst()).getName());
            }
            sb.append(arrayList);
            sb.append(", filter.size=");
            sb.append(it.LIZ.LIZ.size());
            interfaceC699930RQuLJFF.d(sb.toString());
        }
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        C1368300lbN cachedResponse = (C1368300lbN) obj;
        Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
        if (aLambdaS37S0010000_29.z0) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = new StringBuilder("viki filter, alterCache -> filterTable=");
            List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list = cachedResponse.LIZ.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EffectCategoryResponse) ((Pair) it.next()).getFirst()).getName());
            }
            sb.append(arrayList);
            sb.append(", filter.size=");
            sb.append(cachedResponse.LIZ.LIZ.size());
            interfaceC699930RQuLJFF.d(sb.toString());
        }
        if (cachedResponse.LIZIZ) {
            if (aLambdaS37S0010000_29.z0) {
                CukaieManifest.LJFF().d("viki filter, cachedResponse.brokenData");
            }
            return Observable.empty();
        }
        return Observable.just(cachedResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS37S0010000_29 aLambdaS37S0010000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediBooleanEvent(aLambdaS37S0010000_29.z0), setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }
}
