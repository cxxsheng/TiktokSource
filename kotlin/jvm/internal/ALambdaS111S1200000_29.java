package kotlin.jvm.internal;

import X.C1365630lX4;
import X.C1365640lX5;
import X.C1380240lud;
import X.C1380390lus;
import X.C1401350mSg;
import X.C1401370mSi;
import X.C1402430mUQ;
import X.C1760210vnU;
import X.C1853500yDx;
import X.InterfaceC1406230maY;
import X.InterfaceC1659530tB6;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurPresenter;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalMemoryInfo;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.logic.FilterAbilityComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListLoadState;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import com.ss.ugc.aweme.creative.component.AbsInfiniFilterDataComponent;
import io.reactivex.SingleEmitter;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS111S1200000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(Effect effect, String str, StickerMobParams stickerMobParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = effect;
        this.s0 = str;
        this.l2 = stickerMobParams;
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

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        InfiniFilterData it = (InfiniFilterData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FilterAbilityComponent filterAbilityComponent = (FilterAbilityComponent) aLambdaS111S1200000_29.l2;
        ALambdaS154S1100000_29 aLambdaS154S1100000_29 = new ALambdaS154S1100000_29((FilterModel) aLambdaS111S1200000_29.l1, aLambdaS111S1200000_29.s0, 17);
        filterAbilityComponent.getClass();
        return AbsInfiniFilterDataComponent.u0(it, aLambdaS154S1100000_29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        MutableLiveData<C1401350mSg> mutableLiveData;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = GaussianBlurManager.LIZ;
        String str2 = aLambdaS111S1200000_29.s0;
        if (str2 != null) {
            GaussianBlurManager.LIZJ().put(str2, Boolean.TRUE);
        }
        C1401370mSi c1401370mSi = ((MomentReverseFriendGaussianBlurPresenter) aLambdaS111S1200000_29.l2).p;
        if (c1401370mSi != null && (mutableLiveData = c1401370mSi.b) != null) {
            mutableLiveData.setValue(new C1401350mSg(1, (C1402430mUQ) aLambdaS111S1200000_29.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        LocalData localData = (LocalData) obj;
        if (localData != null) {
            LocalMemoryHelperImpl localMemoryHelperImpl = (LocalMemoryHelperImpl) aLambdaS111S1200000_29.l2;
            String str = aLambdaS111S1200000_29.s0;
            localMemoryHelperImpl.getClass();
            ((SingleEmitter) aLambdaS111S1200000_29.l1).onSuccess(LocalMemoryHelperImpl.LJII(localData, str));
        } else {
            ((SingleEmitter) aLambdaS111S1200000_29.l1).onError(new Throwable("has no localMemory"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS111S1200000_29 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r4
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager r0 = (com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager) r0
            java.lang.Object r1 = r3.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r1 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r1
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.LIZ
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager.LJIILLIIL(r1, r0)
            java.lang.String r1 = "tab_name"
            java.lang.String r0 = r3.s0
            r2.appendParam(r1, r0)
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            java.util.List r0 = r0.getChildList()
            if (r0 == 0) goto L3e
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L3e
        L2f:
            java.lang.String r0 = "has_more_choice"
            r2.appendParam(r0, r1)
            java.util.Map r0 = r2.builder()
            r4.appendParam(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            r1 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS111S1200000_29.invoke$4(kotlin.jvm.internal.ALambdaS111S1200000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILLIIL = RecordBeautyBuriedManager.LJIILLIIL((ComposerBeauty) aLambdaS111S1200000_29.l1, ((RecordBeautyBuriedManager) aLambdaS111S1200000_29.l2).LIZ);
        eventMapBuilderLJIILLIIL.appendParam("tab_name", aLambdaS111S1200000_29.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIILLIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1380240lud c1380240lud = new C1380240lud();
        StickerListLoadState stickerListLoadState = (StickerListLoadState) aLambdaS111S1200000_29.l2;
        StickerListType stickerListType = (StickerListType) aLambdaS111S1200000_29.l1;
        String str = aLambdaS111S1200000_29.s0;
        Intrinsics.checkNotNullParameter(stickerListLoadState, "<set-?>");
        c1380240lud.LIZ = stickerListLoadState;
        Intrinsics.checkNotNullParameter(stickerListType, "<set-?>");
        c1380240lud.LIZIZ = stickerListType;
        c1380240lud.LIZJ = str;
        return C1380390lus.LIZ(setState, null, null, null, null, null, null, null, null, new UIEvent(c1380240lud), null, null, 3583);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Effect effect = ((InfiniVoiceCloneComponent) aLambdaS111S1200000_29.l2).q;
        if (effect != null) {
            effect.setName(aLambdaS111S1200000_29.s0);
        }
        ((Function1) aLambdaS111S1200000_29.l1).invoke(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        EditStickerPanelState setState = (EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, new JediTripeEvent<>(new Triple((Effect) aLambdaS111S1200000_29.l1, aLambdaS111S1200000_29.s0, (StickerMobParams) aLambdaS111S1200000_29.l2)), setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, setState.launchSearchPanel, setState.hidePanelEvent, setState.refreshCustomStickerEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        IFeedDataContext iFeedDataContextFeedDataContext;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1365630lX4) aLambdaS111S1200000_29.l2).Y(R.string.__res_0x7f112d51);
        C1853500yDx.LIZIZ.LJII(it);
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((C1365630lX4) aLambdaS111S1200000_29.l2).d.mFeedContext;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            iFeedDataContextFeedDataContext.LJIIJ(aLambdaS111S1200000_29.s0, "none");
        }
        EventBusWrapper.post(new C1365640lX5(((C1365630lX4) aLambdaS111S1200000_29.l2).W((Aweme) aLambdaS111S1200000_29.l1), 2));
        ((C1365630lX4) aLambdaS111S1200000_29.l2).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS111S1200000_29 aLambdaS111S1200000_29, Object obj) {
        String str;
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        MomentPageEnterParamsBuilder.setEnterFrom("notification_notice_circle");
        MomentPageEnterParamsBuilder.setUserId(aLambdaS111S1200000_29.s0);
        C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
        String str2 = aLambdaS111S1200000_29.s0;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        C1760210vnU c1760210vnULJIILL = c1853500yDx.LJIILL(str2);
        if (c1760210vnULJIILL != null) {
            str = c1760210vnULJIILL.LIZ;
        } else {
            str = null;
        }
        MomentPageEnterParamsBuilder.setInsertedAwemeId(str);
        MomentPageEnterParamsBuilder.setViewToAnimAvatar((View) aLambdaS111S1200000_29.l1);
        MomentPageEnterParamsBuilder.setViewToAnimContent((View) aLambdaS111S1200000_29.l2);
        MomentPageEnterParamsBuilder.setEnterType("feed");
        MomentPageEnterParamsBuilder.setShowShareAnimExit(true);
        MomentPageEnterParamsBuilder.setShowShareAnimEnter(true);
        MomentPageEnterParamsBuilder.setTransitionScene(2);
        MomentPageEnterParamsBuilder.setPreviousPage("notification_notice");
        InterfaceC1406230maY mobService = c1853500yDx.getMobService();
        String str4 = aLambdaS111S1200000_29.s0;
        if (str4 == null) {
            str4 = "";
        }
        MomentPageEnterParamsBuilder.setCircleSource(mobService.LJIIJ(str4));
        String str5 = aLambdaS111S1200000_29.s0;
        if (str5 != null) {
            str3 = str5;
        }
        MomentPageEnterParamsBuilder.setColorRingReadStatus(c1853500yDx.LIZ(str3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S1200000_29(InfiniVoiceCloneComponent infiniVoiceCloneComponent, InfiniVoiceCloneComponent infiniVoiceCloneComponent2, String str, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = infiniVoiceCloneComponent;
        this.s0 = infiniVoiceCloneComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(C1365630lX4 c1365630lX4, Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1365630lX4;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, ComposerBeauty composerBeauty, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordBeautyBuriedManager;
        this.l1 = composerBeauty;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(StickerListLoadState stickerListLoadState, StickerListType stickerListType, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = stickerListLoadState;
        this.l1 = stickerListType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(FilterAbilityComponent filterAbilityComponent, FilterModel filterModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = filterAbilityComponent;
        this.l1 = filterModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S1200000_29(LocalMemoryHelperImpl localMemoryHelperImpl, LocalMemoryHelperImpl localMemoryHelperImpl2, String str, SingleEmitter<LocalMemoryInfo> singleEmitter) {
        super(1);
        this.$t = singleEmitter;
        this.l2 = localMemoryHelperImpl;
        this.s0 = localMemoryHelperImpl2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(String str, View view, View view2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S1200000_29(String str, MomentReverseFriendGaussianBlurPresenter momentReverseFriendGaussianBlurPresenter, C1402430mUQ c1402430mUQ, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = momentReverseFriendGaussianBlurPresenter;
        this.l1 = c1402430mUQ;
    }
}
