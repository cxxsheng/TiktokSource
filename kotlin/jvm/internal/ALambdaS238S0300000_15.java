package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractC909630Zfa;
import X.C0AZG;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0PNU;
import X.C0PQK;
import X.C0PRE;
import X.C0PSE;
import X.C0PSI;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWB;
import X.C0PWC;
import X.C0PWE;
import X.C0PX9;
import X.C0QC8;
import X.C0QHI;
import X.C12M5;
import X.C1579790r6U;
import X.C1608610rqy;
import X.C270760AcZ;
import X.C307640Bux;
import X.C639220OvV;
import X.C650160PVj;
import X.C656510PiI;
import X.C656630PiU;
import X.C659610PnI;
import X.C670610QCa;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC639050OvE;
import X.InterfaceC649100PRh;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent;
import com.bytedance.android.live.base.model.message.IXplayInitContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplaySingleCastStream;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.soloktv.PracticeSongActivity;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetMVListResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RTChorusLogView;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.RealTimeChorusUIInfo;
import com.bytedance.android.livesdkapi.depend.message.UserChorusInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS238S0300000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS238S0300000_15(C0PNU c0pnu, C0PNU c0pnu2, HamletAvatarWidget hamletAvatarWidget, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c0pnu;
        this.l2 = c0pnu2;
        this.l0 = hamletAvatarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(C656630PiU c656630PiU, MvSelectViewModel mvSelectViewModel, IMVTab iMVTab, int i) {
        super(1);
        this.$t = i;
        this.l0 = c656630PiU;
        this.l2 = mvSelectViewModel;
        this.l1 = iMVTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(InterfaceC1591810rPs interfaceC1591810rPs, RTChorusLogView rTChorusLogView, C0C8C c0c8c, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1591810rPs;
        this.l2 = rTChorusLogView;
        this.l0 = c0c8c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(GiftMetaInfo giftMetaInfo, MultiLinkUniversalAnimWidget multiLinkUniversalAnimWidget, C0QHI c0qhi, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftMetaInfo;
        this.l2 = multiLinkUniversalAnimWidget;
        this.l1 = c0qhi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(MusicPanel musicPanel, KtvRoomViewModel ktvRoomViewModel, IImageModel iImageModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicPanel;
        this.l2 = ktvRoomViewModel;
        this.l0 = iImageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS238S0300000_15(Ref.LongRef longRef, Ref.LongRef longRef2, RealTimeChorusBusinessWidget realTimeChorusBusinessWidget, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = longRef;
        this.l2 = longRef2;
        this.l1 = realTimeChorusBusinessWidget;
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
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        XplaySingleCastStream xplaySingleCastStream = (XplaySingleCastStream) aLambdaS238S0300000_15.l2;
        IInputVideoStream iInputVideoStream = (IInputVideoStream) aLambdaS238S0300000_15.l0;
        Intrinsics.checkNotNull(iInputVideoStream);
        xplaySingleCastStream.LIZLLL(iInputVideoStream, (C639220OvV) aLambdaS238S0300000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!((PracticeSongActivity) aLambdaS238S0300000_15.l2).isFinishing()) {
            ((LiveDialog) aLambdaS238S0300000_15.l1).dismiss();
            Function1 function1 = (Function1) aLambdaS238S0300000_15.l0;
            Intrinsics.checkNotNull(bitmap);
            function1.invoke(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!((PracticeSongActivity) aLambdaS238S0300000_15.l2).isFinishing()) {
            ((LiveDialog) aLambdaS238S0300000_15.l1).dismiss();
            Function1 function1 = (Function1) aLambdaS238S0300000_15.l0;
            Intrinsics.checkNotNull(bitmap);
            function1.invoke(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        ((Number) obj).intValue();
        C0QC8 c0qc8 = ((VideoAudioEffectCoreManager) aLambdaS238S0300000_15.l2).j;
        if (c0qc8 != null) {
            c0qc8.LJ(((StartLiveViewModel) aLambdaS238S0300000_15.l1).gm1().getValue().intValue(), ((StartLiveViewModel) aLambdaS238S0300000_15.l1).im1().getValue().intValue(), (Pair) aLambdaS238S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        ((Number) obj).intValue();
        C0QC8 c0qc8 = ((VideoAudioEffectCoreManager) aLambdaS238S0300000_15.l2).j;
        if (c0qc8 != null) {
            c0qc8.LJ(((StartLiveViewModel) aLambdaS238S0300000_15.l1).gm1().getValue().intValue(), ((StartLiveViewModel) aLambdaS238S0300000_15.l1).im1().getValue().intValue(), (Pair) aLambdaS238S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C0PSE.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119da6);
        } else {
            ((InterfaceC649100PRh) aLambdaS238S0300000_15.l0).LJFF((MusicPanel) aLambdaS238S0300000_15.l1, ((KtvRoomSelectedMusicViewHolder) aLambdaS238S0300000_15.l2).D.isSelected());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        ((KtvRoomViewModel) aLambdaS238S0300000_15.l2).ul1((InteractiveSongUserInfo) aLambdaS238S0300000_15.l1);
        return C0PX9.LIZ(updateStage, null, null, (IImageModel) aLambdaS238S0300000_15.l0, false, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        ((KtvRoomViewModel) aLambdaS238S0300000_15.l2).ul1((InteractiveSongUserInfo) aLambdaS238S0300000_15.l1);
        return C0PX9.LIZ(updateStage, null, null, (IImageModel) aLambdaS238S0300000_15.l0, false, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        OrderInfo orderInfoLJJ = ((MusicPanel) aLambdaS238S0300000_15.l1).getMusic().LJJ();
        if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
            ((KtvRoomViewModel) aLambdaS238S0300000_15.l2).ul1(interactiveSongUserInfo);
        }
        return C0PX9.LIZ(updateStage, null, null, (IImageModel) ModelXCastToKt.toModel((IImageModel) aLambdaS238S0300000_15.l0), false, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        C670610QCa c670610QCa = (C670610QCa) aLambdaS238S0300000_15.l2;
        IMessage iMessage = (IMessage) aLambdaS238S0300000_15.l1;
        Intrinsics.checkNotNull(iMessage);
        String messageMethod = ((IMessage) aLambdaS238S0300000_15.l1).getMessageMethod();
        Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
        c670610QCa.LJIIIIZZ(iMessage, messageMethod, (CallContext) aLambdaS238S0300000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        StateMachine.GraphBuilder create = (StateMachine.GraphBuilder) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        create.LIZ((C0PVZ) aLambdaS238S0300000_15.l0);
        create.LIZJ(C659610PnI.LIZ(C0PWC.class), AFLambdaS369S0000000_15.get$arr$(224));
        create.LIZJ(C659610PnI.LIZ(C650160PVj.class), AFLambdaS369S0000000_15.get$arr$(225));
        create.LIZJ(C659610PnI.LIZ(C0PWE.class), new ALambdaS899S0100000_15((Function1) aLambdaS238S0300000_15.l2, (Function1<? super InterfaceC1445140nbJ, Unit>) 605));
        create.LIZJ(C659610PnI.LIZ(C0PWA.class), new ALambdaS899S0100000_15((Function1) aLambdaS238S0300000_15.l2, (Function1<? super InterfaceC1445140nbJ, Unit>) 606));
        create.LIZJ(C659610PnI.LIZ(C0PWB.class), AFLambdaS369S0000000_15.get$arr$(226));
        create.LIZIZ((Function1) aLambdaS238S0300000_15.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) throws JSONException {
        String str;
        String chorusId = String.valueOf(((Ref.LongRef) aLambdaS238S0300000_15.l0).element);
        RealTimeChorusViewModel realTimeChorusViewModel = ((RealTimeChorusBusinessWidget) aLambdaS238S0300000_15.l2).d;
        if (realTimeChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            realTimeChorusViewModel = null;
        }
        String leaderSingerId = realTimeChorusViewModel.dl1();
        Object leaderSingerInteractId = ((Ref.ObjectRef) aLambdaS238S0300000_15.l1).element;
        boolean zIsEngineOn = ((RealTimeChorusBusinessWidget) aLambdaS238S0300000_15.l2).isEngineOn();
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        Intrinsics.checkNotNullParameter(leaderSingerId, "leaderSingerId");
        Intrinsics.checkNotNullParameter(leaderSingerInteractId, "leaderSingerInteractId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorus_id", chorusId);
        jSONObject.put("lead_singer_uid", leaderSingerId);
        jSONObject.put("lead_singer_interactId", leaderSingerInteractId);
        if (zIsEngineOn) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_engine_on", str);
        C0PQK.LJJIII(LinkMonitorData.BgmSyncInfoReceiverException, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        InterfaceC639050OvE liveStreamControl = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(liveStreamControl, "liveStreamControl");
        liveStreamControl.startCapture();
        if (!((VideoAudioEffectCoreManager) aLambdaS238S0300000_15.l2).LJFF()) {
            VideoAudioEffectCoreManager videoAudioEffectCoreManager = (VideoAudioEffectCoreManager) aLambdaS238S0300000_15.l2;
            ALambdaS488S0200000_15 aLambdaS488S0200000_15 = new ALambdaS488S0200000_15(videoAudioEffectCoreManager, liveStreamControl, 13);
            ViewGroup viewGroup = (ViewGroup) videoAudioEffectCoreManager.a.findViewById(R.id.yyx);
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
                if (viewGroup.getChildCount() == 0) {
                    aLambdaS488S0200000_15.invoke(viewGroup);
                }
            }
        }
        ((VideoAudioEffectCoreManager) aLambdaS238S0300000_15.l2).a.e.LJ().rl1().setValue(((VideoAudioEffectCoreManager) aLambdaS238S0300000_15.l2).a.e.LJ().rl1().getValue());
        ((Ref.BooleanRef) aLambdaS238S0300000_15.l1).element = true;
        ((Function0) aLambdaS238S0300000_15.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter;
        Long lValueOf;
        long avatarId;
        IXplayHamletAvatarInitContent hamletAvatarInit;
        IXplayHamletAvatarInitContent hamletAvatarInit2;
        List<Long> allAvatarIds;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Integer num = (Integer) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (num != null && num.intValue() == 2) {
            C0PNU c0pnu = (C0PNU) aLambdaS238S0300000_15.l1;
            if ((c0pnu == null || !Intrinsics.areEqual(c0pnu.LIZ, Boolean.TRUE)) && (iLinkUserInfoCenter = ((HamletAvatarWidget) aLambdaS238S0300000_15.l2).j) != null && (lValueOf = Long.valueOf(iLinkUserInfoCenter.P())) != null) {
                HamletAvatarWidget hamletAvatarWidget = (HamletAvatarWidget) aLambdaS238S0300000_15.l2;
                long jLongValue = lValueOf.longValue();
                IXplayInitContent iXplayInitContent = hamletAvatarWidget.x;
                if (iXplayInitContent != null && (hamletAvatarInit = iXplayInitContent.getHamletAvatarInit()) != null) {
                    avatarId = hamletAvatarInit.getAvatarId();
                } else {
                    avatarId = 0;
                }
                hamletAvatarWidget.a0(avatarId, jLongValue, null);
            }
            IXplayInitContent iXplayInitContent2 = ((HamletAvatarWidget) aLambdaS238S0300000_15.l2).x;
            if (iXplayInitContent2 != null && (hamletAvatarInit2 = iXplayInitContent2.getHamletAvatarInit()) != null && (allAvatarIds = hamletAvatarInit2.getAllAvatarIds()) != null) {
                ((HamletAvatarWidget) aLambdaS238S0300000_15.l2).x2(allAvatarIds);
            }
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS238S0300000_15.l0).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        C656630PiU c656630PiU;
        List<IOrderSingMVInfo> mvList;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (c656630PiU = (C656630PiU) aLambdaS238S0300000_15.l0) != null) {
            MvSelectViewModel mvSelectViewModel = (MvSelectViewModel) aLambdaS238S0300000_15.l2;
            IMVTab iMVTab = (IMVTab) aLambdaS238S0300000_15.l1;
            IGetMVListResponse iGetMVListResponse = (IGetMVListResponse) c12m5.LIZJ;
            if (iGetMVListResponse != null && (mvList = iGetMVListResponse.getMvList()) != null) {
                for (IOrderSingMVInfo iOrderSingMVInfo : mvList) {
                    c656630PiU.LIZIZ.add(new C656510PiI(iOrderSingMVInfo, iOrderSingMVInfo.getPlayStatus(), 2));
                }
            }
            mvSelectViewModel.d.put(iMVTab.getName(), new C656630PiU(iMVTab, c656630PiU.LIZIZ));
            C307640Bux.LIZIZ(mvSelectViewModel.e, new ALambdaS899S0100000_15(c656630PiU, 186));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS238S0300000_15 r5, java.lang.Object r6) {
        /*
            java.lang.Long r6 = (java.lang.Long) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startAnim.timeout, try kill it.giftInfo:"
            r1.append(r0)
            java.lang.Object r0 = r5.l0
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r0 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo) r0
            r1.append(r0)
            java.lang.String r0 = ",curGiftInfo:"
            r1.append(r0)
            java.lang.Object r0 = r5.l2
            com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget r0 = (com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget) r0
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r0 = r0.r
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "MultiLinkEffect.Widget"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            java.lang.Object r0 = r5.l0
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r0 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo) r0
            java.lang.String r4 = r0.LIZ
            java.lang.Object r0 = r5.l2
            com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget r0 = (com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget) r0
            boolean r0 = r0.P3(r4)
            if (r0 == 0) goto L8d
            java.lang.Object r3 = r5.l2
            com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget r3 = (com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget) r3
            r3.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stopAnim,curGiftInfo:"
            r1.append(r0)
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r0 = r3.r
            r1.append(r0)
            java.lang.String r0 = ",animationId:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            int r0 = r4.length()
            r2 = 0
            if (r0 != 0) goto L92
            r0 = 1
        L65:
            r1 = 0
            if (r0 != 0) goto L74
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r0 = r3.r
            if (r0 == 0) goto L90
            java.lang.String r0 = r0.LIZ
        L6e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L7e
        L74:
            r3.l = r2
            r3.Ig(r4)
            r3.Lg()
            r3.r = r1
        L7e:
            java.lang.Object r2 = r5.l1
            X.0QHI r2 = (X.C0QHI) r2
            if (r2 == 0) goto L8d
            java.lang.Object r1 = r5.l0
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r1 = (com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo) r1
            com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState r0 = com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState.COMPLETE
            r2.LIZJ(r1, r0)
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L90:
            r0 = r1
            goto L6e
        L92:
            r0 = 0
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS238S0300000_15.invoke$4(kotlin.jvm.internal.ALambdaS238S0300000_15, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS238S0300000_15 aLambdaS238S0300000_15, Object obj) {
        RealTimeChorusUIInfo realTimeChorusInfo;
        Iterable arrayList;
        C0CBI c0cbiLJLJLJ;
        Config.MixStreamType mixStreamType;
        String userId;
        DataCenter value;
        ClientUIInfo clientUIInfo = ((IRoomLinkMicSyncData) ((C1608610rqy) obj).LIZIZ).getClientUIInfo();
        String strName = null;
        if (clientUIInfo != null && (realTimeChorusInfo = clientUIInfo.getRealTimeChorusInfo()) != null) {
            InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = ((InterfaceC1591810rPs) aLambdaS238S0300000_15.l1).Kb();
            if (interfaceC1702406epKb == null || (value = interfaceC1702406epKb.getValue()) == null || (arrayList = (List) value.get("data_online_changed_list", (String) new ArrayList())) == null) {
                arrayList = new ArrayList();
            }
            Map<String, UserChorusInfo> userInfoString = realTimeChorusInfo.getUserInfoString();
            if (userInfoString != null) {
                RTChorusLogView rTChorusLogView = (RTChorusLogView) aLambdaS238S0300000_15.l2;
                C0C8C outerScopeProvider = (C0C8C) aLambdaS238S0300000_15.l0;
                rTChorusLogView.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (UserChorusInfo userChorusInfo : userInfoString.values()) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        IBaseUser user = ((ILinkPlayerInfoBridge) obj2).getUser();
                        if (user != null) {
                            userId = user.getUserId();
                        } else {
                            userId = null;
                        }
                        if (Intrinsics.areEqual(userId, String.valueOf(userChorusInfo.getUserId()))) {
                            arrayList3.add(obj2);
                        }
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) KtvUtilsKt.LJJIJLIJ(0, arrayList3);
                    if (iLinkPlayerInfoBridge != null) {
                        C0PRE c0pre = new C0PRE();
                        c0pre.LIZIZ = iLinkPlayerInfoBridge.getUser();
                        c0pre.LIZ = userChorusInfo;
                        arrayList2.add(c0pre);
                    }
                }
                Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateChorusSingerInfo ");
                sb.append(arrayList2.size());
                C0AZG.LIZ("RealTimeChorusSingerInfoView", StringBuilderCache.release(sb));
                C0PSI c0psi = rTChorusLogView.b;
                c0psi.getClass();
                c0psi.a = arrayList2;
                rTChorusLogView.b.notifyDataSetChanged();
                if (C270760AcZ.LJIIIIZZ()) {
                    C0C8G c0c8g = (C0C8G) outerScopeProvider.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                    if (c0c8g != null) {
                        c0cbiLJLJLJ = c0c8g.LJLJLJ();
                    } else {
                        c0cbiLJLJLJ = null;
                    }
                    TextView textView = rTChorusLogView.d;
                    if (textView != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mixType: ");
                        if (c0cbiLJLJLJ != null && (mixStreamType = c0cbiLJLJLJ.getMixStreamType()) != null) {
                            strName = mixStreamType.name();
                        }
                        sb2.append(strName);
                        textView.setText(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS238S0300000_15(PracticeSongActivity practiceSongActivity, PracticeSongActivity practiceSongActivity2, LiveDialog liveDialog, Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = practiceSongActivity;
        this.l1 = practiceSongActivity2;
        this.l0 = liveDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(KtvRoomViewModel ktvRoomViewModel, InteractiveSongUserInfo interactiveSongUserInfo, IImageModel iImageModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = ktvRoomViewModel;
        this.l1 = interactiveSongUserInfo;
        this.l0 = iImageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS238S0300000_15(VideoAudioEffectCoreManager videoAudioEffectCoreManager, VideoAudioEffectCoreManager videoAudioEffectCoreManager2, Ref.BooleanRef booleanRef, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = videoAudioEffectCoreManager;
        this.l1 = videoAudioEffectCoreManager2;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS238S0300000_15(VideoAudioEffectCoreManager videoAudioEffectCoreManager, VideoAudioEffectCoreManager videoAudioEffectCoreManager2, StartLiveViewModel startLiveViewModel, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l2 = videoAudioEffectCoreManager;
        this.l1 = videoAudioEffectCoreManager2;
        this.l0 = startLiveViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(C670610QCa c670610QCa, IMessage iMessage, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = c670610QCa;
        this.l1 = iMessage;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(XplaySingleCastStream xplaySingleCastStream, IInputVideoStream iInputVideoStream, C639220OvV c639220OvV, int i) {
        super(1);
        this.$t = i;
        this.l2 = xplaySingleCastStream;
        this.l0 = iInputVideoStream;
        this.l1 = c639220OvV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS238S0300000_15(C0PVZ c0pvz, C0PVZ c0pvz2, Function1<? super AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs>, Unit> function1, Function1<? super C0PVZ, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = c0pvz;
        this.l1 = c0pvz2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S0300000_15(InterfaceC649100PRh interfaceC649100PRh, MusicPanel musicPanel, KtvRoomSelectedMusicViewHolder ktvRoomSelectedMusicViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC649100PRh;
        this.l1 = musicPanel;
        this.l2 = ktvRoomSelectedMusicViewHolder;
    }
}
