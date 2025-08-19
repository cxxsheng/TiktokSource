package kotlin.jvm.internal;

import X.C04YF;
import X.C0AE7;
import X.C0AE9;
import X.C1583740rCr;
import X.C1583930rDA;
import X.C1583940rDB;
import X.C1604930rl2;
import X.C1607120roZ;
import X.C1609340rs9;
import X.C1638910sdq;
import X.C1640720sgl;
import X.C1640730sgm;
import X.C1646440spz;
import X.C1651970syu;
import X.C21109417cP;
import X.InterfaceC1162704Zy;
import X.InterfaceC1584040rDL;
import X.InterfaceC1626120sJD;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.messagewindow.business.presenter.CommonCardServiceWidgetPresenter;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.android.live.profit.vote.model.VoteService;
import com.bytedance.android.live.profit.vote.transfer.IVoteListModel;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import com.bytedance.android.live.room.widget.LiveRoomAudienceWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDynamicPanelViewModel;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes27.dex */
public class ALambdaS1017S0100000_32 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(VoteService voteService, int i) {
        super(3);
        this.$t = i;
        this.l0 = voteService;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(GiftMVIDynamicPanelViewModel giftMVIDynamicPanelViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftMVIDynamicPanelViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(LiveRoomAudienceWidget liveRoomAudienceWidget, int i) {
        super(3);
        this.$t = i;
        this.l0 = liveRoomAudienceWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = commonCardServiceWidgetPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(C1609340rs9 c1609340rs9, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1609340rs9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(C1583940rDB c1583940rDB, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1583940rDB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(C1607120roZ c1607120roZ, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1607120roZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(C1640730sgm c1640730sgm, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1640730sgm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1017S0100000_32(C1583930rDA c1583930rDA, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1583930rDA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        String str = (String) obj3;
        C1640720sgl c1640720sgl = ((C1640730sgm) aLambdaS1017S0100000_32.l0).LJFF;
        if (c1640720sgl != null) {
            c1640720sgl.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load lynx failed, msg: ");
        sb.append(str);
        C1638910sdq.LIZIZ("LynxGiftView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        ImageView imageView = ((C1609340rs9) aLambdaS1017S0100000_32.l0).LJI;
        if (imageView != null) {
            imageView.setTranslationX(fFloatValue - (r3.LIZ.LJIIIIZZ * 0.5f));
            imageView.setTranslationY(fFloatValue2 - (r3.LIZ.LJIIIIZZ * 0.5f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        List<IVoteModel> mVotes;
        IVoteModel iVoteModel;
        IVoteListModel iVoteListModel = (IVoteListModel) obj;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj2;
        BackendItem backendItem = (BackendItem) obj3;
        if (iVoteListModel != null && (mVotes = iVoteListModel.getMVotes()) != null && (iVoteModel = (IVoteModel) CollectionsKt___CollectionsKt.firstOrNull((List) mVotes)) != null) {
            VoteService voteService = (VoteService) aLambdaS1017S0100000_32.l0;
            long jCurrentTimeMillis = 0;
            if (backendGeneratedData != null) {
                voteService.e.getClass();
                Long typedWaitTime = backendGeneratedData.getTypedWaitTime(IVoteListModel.class);
                if (typedWaitTime != null) {
                    jCurrentTimeMillis = typedWaitTime.longValue();
                }
                jCurrentTimeMillis = ((System.currentTimeMillis() - backendGeneratedData.localBackendResponseTimeStamp) + jCurrentTimeMillis) / 1000;
            }
            if (backendItem != null) {
                jCurrentTimeMillis = ((System.currentTimeMillis() - backendItem.localItemResponseTimeStamp) + backendItem.waitTime) / 1000;
            }
            iVoteModel.setCurrentTime(iVoteModel.getCurrentTime() + jCurrentTimeMillis);
            voteService.LJFF(iVoteModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        InterfaceC1584040rDL section = (InterfaceC1584040rDL) obj3;
        Intrinsics.checkNotNullParameter(section, "section");
        if (((C1583940rDB) aLambdaS1017S0100000_32.l0).getSelfIsVisibility()) {
            if (iIntValue == 0) {
                ((C1583940rDB) aLambdaS1017S0100000_32.l0).c.scrollToPositionWithOffset(0, 0);
            } else {
                ((C1583940rDB) aLambdaS1017S0100000_32.l0).c.scrollToPosition(iIntValue);
            }
            ((C1583940rDB) aLambdaS1017S0100000_32.l0).l = iIntValue;
        }
        ((C1583940rDB) aLambdaS1017S0100000_32.l0).e.LLLLJI(iIntValue);
        C1583940rDB c1583940rDB = (C1583940rDB) aLambdaS1017S0100000_32.l0;
        c1583940rDB.j = iIntValue;
        c1583940rDB.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        InterfaceC1584040rDL section = (InterfaceC1584040rDL) obj3;
        Intrinsics.checkNotNullParameter(section, "section");
        if (((C1583930rDA) aLambdaS1017S0100000_32.l0).getSelfIsVisibility()) {
            if (iIntValue == 0) {
                ((C1583930rDA) aLambdaS1017S0100000_32.l0).f.scrollToPositionWithOffset(0, 0);
            } else {
                ((C1583930rDA) aLambdaS1017S0100000_32.l0).f.scrollToPosition(iIntValue);
            }
            ((C1583930rDA) aLambdaS1017S0100000_32.l0).k = iIntValue;
        }
        if (section instanceof C1583740rCr) {
            View viewLIZ = ((C1583930rDA) aLambdaS1017S0100000_32.l0).LIZ(R.id.hlp);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(0);
            }
        } else {
            View viewLIZ2 = ((C1583930rDA) aLambdaS1017S0100000_32.l0).LIZ(R.id.hlp);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            }
        }
        ((C1583930rDA) aLambdaS1017S0100000_32.l0).h.LLLLJI(iIntValue);
        ((C1583930rDA) aLambdaS1017S0100000_32.l0).getClass();
        ((C1583930rDA) aLambdaS1017S0100000_32.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        if (((C1607120roZ) aLambdaS1017S0100000_32.l0).LJI.compareTo(AbsBarrage.State.HIDDEN) >= 0) {
            ((C1607120roZ) aLambdaS1017S0100000_32.l0).LJIIL.LIZLLL.LIZIZ(bitmap);
        } else {
            C1607120roZ c1607120roZ = (C1607120roZ) aLambdaS1017S0100000_32.l0;
            c1607120roZ.LJIJJ = bitmap;
            c1607120roZ.LJIILJJIL(iIntValue, iIntValue2);
            ((C1607120roZ) aLambdaS1017S0100000_32.l0).LIZIZ = true;
        }
        ((C1607120roZ) aLambdaS1017S0100000_32.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        long j;
        CommonCardResponse.Data data = (CommonCardResponse.Data) obj;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj2;
        BackendItem backendItem = (BackendItem) obj3;
        if (data != null) {
            List<C0AE7> list = data.c;
            if (list != null) {
                CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter = (CommonCardServiceWidgetPresenter) aLambdaS1017S0100000_32.l0;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    commonCardServiceWidgetPresenter.LJJJJZ(((C0AE7) it.next()).b, "room_enter_backend", ProfileManager.VERSION);
                }
            }
            List<C0AE9> list2 = data.a;
            if (list2 != null) {
                CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter2 = (CommonCardServiceWidgetPresenter) aLambdaS1017S0100000_32.l0;
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    commonCardServiceWidgetPresenter2.LJJJJZ(((C0AE9) it2.next()).a, "room_enter_backend", ProfileManager.VERSION);
                }
            }
            InterfaceC1626120sJD viewInterface = ((CommonCardServiceWidgetPresenter) aLambdaS1017S0100000_32.l0).getViewInterface();
            if (viewInterface != null) {
                viewInterface.Gd(data);
            }
            CommonCardServiceWidgetPresenter commonCardServiceWidgetPresenter3 = (CommonCardServiceWidgetPresenter) aLambdaS1017S0100000_32.l0;
            if (backendGeneratedData != null) {
                j = backendGeneratedData.localBackendResponseTimeStamp;
            } else if (backendItem != null) {
                j = backendItem.localItemResponseTimeStamp;
            } else {
                j = -1;
            }
            commonCardServiceWidgetPresenter3.LJJJJLL(j, ProfileManager.VERSION);
        } else if (!new SSettingKey<Boolean>() { // from class: X.0OlM
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ((CommonCardServiceWidgetPresenter) aLambdaS1017S0100000_32.l0).LJJJJZ(-1, "room_enter_backend", "0");
            ((CommonCardServiceWidgetPresenter) aLambdaS1017S0100000_32.l0).LJJJJZI(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        InterfaceC1162704Zy<RoomRankMessage> interfaceC1162704ZyRl1;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyPl1;
        RoomRankMessage roomRankMessage = (RoomRankMessage) obj;
        if (roomRankMessage != null) {
            MiddlewareRoomContext middlewareRoomContext = ((LiveRoomAudienceWidget) aLambdaS1017S0100000_32.l0).getMiddlewareRoomContext();
            int i = 0;
            if (middlewareRoomContext == null || (interfaceC1162704ZyPl1 = middlewareRoomContext.Pl1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyPl1.getValue(), Boolean.TRUE)) {
                ArrayList arrayList = new ArrayList();
                List<RoomRankMessage.IRoomRank> ranks = roomRankMessage.getRanks();
                if (ranks != null && (!ranks.isEmpty())) {
                    for (Object obj4 : ranks) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RoomRankMessage.IRoomRank iRoomRank = (RoomRankMessage.IRoomRank) obj4;
                        arrayList.add(new C1604930rl2(iRoomRank.getUser(), i2, iRoomRank.getProfileHidden(), iRoomRank.getScoreStr()));
                        i = i2;
                    }
                }
                MiddlewareRoomContext.y8.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
                if (middlewareRoomContextLIZ != null && (interfaceC1162704ZyRl1 = middlewareRoomContextLIZ.rl1()) != null) {
                    interfaceC1162704ZyRl1.setValue(roomRankMessage);
                }
                ((LiveRoomAudienceWidget) aLambdaS1017S0100000_32.l0).er(arrayList);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1017S0100000_32 aLambdaS1017S0100000_32, Object obj, Object obj2, Object obj3) {
        UpdateTopViewSource updateTopViewSource;
        UpdateTopViewSource updateTopViewSource2;
        UpdateTopViewSource updateTopViewSource3;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP isFirstScreen = (C21109417cP) obj2;
        C21109417cP selectedGiftIsShow = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(isFirstScreen, "isFirstScreen");
        Intrinsics.checkNotNullParameter(selectedGiftIsShow, "selectedGiftIsShow");
        ((GiftMVIDynamicPanelViewModel) aLambdaS1017S0100000_32.l0).Q = (HashMap) isFirstScreen.LIZ();
        ((GiftMVIDynamicPanelViewModel) aLambdaS1017S0100000_32.l0).R = ((Boolean) selectedGiftIsShow.LIZ()).booleanValue();
        if (!((GiftMVIDynamicPanelViewModel) aLambdaS1017S0100000_32.l0).M.LJIILIIL()) {
            GiftMVIDynamicPanelViewModel giftMVIDynamicPanelViewModel = (GiftMVIDynamicPanelViewModel) aLambdaS1017S0100000_32.l0;
            giftMVIDynamicPanelViewModel.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("map info: ");
            sb.append(giftMVIDynamicPanelViewModel.Q);
            sb.append(" curSelectedGiftIsShow: ");
            sb.append(giftMVIDynamicPanelViewModel.R);
            sb.append(" currentPage ");
            GiftDialogStateDataStore giftDialogStateDataStore = giftMVIDynamicPanelViewModel.w;
            giftDialogStateDataStore.getClass();
            sb.append(Integer.valueOf(giftDialogStateDataStore.E));
            StringBuilderCache.release(sb);
            HashMap<Integer, Boolean> map = giftMVIDynamicPanelViewModel.Q;
            GiftDialogStateDataStore giftDialogStateDataStore2 = giftMVIDynamicPanelViewModel.w;
            giftDialogStateDataStore2.getClass();
            if (Intrinsics.areEqual(map.get(Integer.valueOf(giftDialogStateDataStore2.E)), Boolean.FALSE) && !giftMVIDynamicPanelViewModel.R) {
                giftMVIDynamicPanelViewModel.LJJIL(false, UpdateTopViewSource.SCROLL);
            } else if (((List) C1646440spz.LJJLIL.getValue(null, C1646440spz.LIZ[67])).contains(Integer.valueOf(giftMVIDynamicPanelViewModel.H.LJIIIIZZ()))) {
                if (giftMVIDynamicPanelViewModel.N.LJIIJJI()) {
                    updateTopViewSource3 = UpdateTopViewSource.SCROLL;
                } else {
                    updateTopViewSource3 = UpdateTopViewSource.OTHERS;
                }
                giftMVIDynamicPanelViewModel.LJJIJIL(updateTopViewSource3);
            } else if (giftMVIDynamicPanelViewModel.H.LJIIIIZZ() != 0) {
                if (giftMVIDynamicPanelViewModel.N.LJIIJJI()) {
                    updateTopViewSource2 = UpdateTopViewSource.SCROLL;
                } else {
                    updateTopViewSource2 = UpdateTopViewSource.OTHERS;
                }
                giftMVIDynamicPanelViewModel.LJJIL(true, updateTopViewSource2);
            } else {
                if (giftMVIDynamicPanelViewModel.N.LJIIJJI()) {
                    updateTopViewSource = UpdateTopViewSource.SCROLL;
                } else {
                    updateTopViewSource = UpdateTopViewSource.OTHERS;
                }
                giftMVIDynamicPanelViewModel.LJJIL(false, updateTopViewSource);
            }
        }
        return Unit.INSTANCE;
    }
}
