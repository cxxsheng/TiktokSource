package kotlin.jvm.internal;

import X.AbstractC658860Pm5;
import X.C0CKT;
import X.C0E65;
import X.C0Q4F;
import X.C1621630sBy;
import X.C290430BJu;
import X.C291650BOm;
import X.C310650Bzo;
import X.C311320C2d;
import X.C315680CIx;
import X.InterfaceC1162204Zt;
import X.InterfaceC291660BOn;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeManageDialog;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.linkcast.LinkCastAnchorWidget;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.SeiHandlerV1;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.SeiHandlerV2;
import com.bytedance.android.live.liveinteract.plantform.model.MultiLinkFeedStoreData;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VideoTalkInteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel;
import com.bytedance.android.livesdk.chatroom.tabliveguide.InnerCardTabliveGuideView;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvSingModeWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FeedListPresenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.FitModelItem;
import com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS943S0100000_6 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(LinkCastAnchorWidget linkCastAnchorWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = linkCastAnchorWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(SeiHandlerV2 seiHandlerV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = seiHandlerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(VideoTalkInteractEmojiPanel videoTalkInteractEmojiPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoTalkInteractEmojiPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(InnerCardTabliveGuideView innerCardTabliveGuideView, int i) {
        super(2);
        this.$t = i;
        this.l0 = innerCardTabliveGuideView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(KtvRoomViewManager ktvRoomViewManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvRoomViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(KtvSingModeWidget ktvSingModeWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvSingModeWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(KtvVideoManager ktvVideoManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvVideoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS943S0100000_6(FeedListPresenter feedListPresenter, FeedListPresenter<Object, Object> feedListPresenter2) {
        super(2);
        this.$t = feedListPresenter2;
        this.l0 = feedListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(AuthIMMessageHandler authIMMessageHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = authIMMessageHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(SearchGeneralAbstractDialogFragment searchGeneralAbstractDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchGeneralAbstractDialogFragment;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(VoiceLiveThemeManageDialog voiceLiveThemeManageDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = voiceLiveThemeManageDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(LiveInnerTabliveGuideFragment liveInnerTabliveGuideFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveInnerTabliveGuideFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS943S0100000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<C0E65> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(VoiceChatInteractEmojiPanel voiceChatInteractEmojiPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = voiceChatInteractEmojiPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(C291650BOm c291650BOm, int i) {
        super(2);
        this.$t = i;
        this.l0 = c291650BOm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(C290430BJu c290430BJu, int i) {
        super(2);
        this.$t = i;
        this.l0 = c290430BJu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(KtvRoomInteractEmojiPanel ktvRoomInteractEmojiPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvRoomInteractEmojiPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS943S0100000_6(SeiHandlerV1 seiHandlerV1, int i) {
        super(2);
        this.$t = i;
        this.l0 = seiHandlerV1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        ((KtvRoomViewManager) aLambdaS943S0100000_6.l0).LJIILJJIL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        String name = (String) obj;
        Map<String, ? extends Object> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        C0E65 c0e65 = (C0E65) ((Ref.ObjectRef) aLambdaS943S0100000_6.l0).element;
        if (c0e65 != null) {
            return c0e65.LJIILLIIL(name, map);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        String tag = (String) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        MultiLinkFeedStoreData multiLinkFeedStoreData = (MultiLinkFeedStoreData) obj;
        if (multiLinkFeedStoreData != null) {
            C0Q4F.LJ("SeiHandler", "initSeiAppData with valid MultiLinkFeedStoreData");
            SeiAppData seiAppData = multiLinkFeedStoreData.getSeiAppData();
            if (seiAppData != null) {
                ((SeiHandlerV1) aLambdaS943S0100000_6.l0).LJFF(seiAppData);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        C315680CIx c315680CIx = (C315680CIx) obj;
        if (c315680CIx != null) {
            C0Q4F.LJ("SeiHandler", "initSeiAppData with valid MultiLinkFeedStoreDataV2");
            SeiAppData seiAppData = c315680CIx.LIZJ;
            if (seiAppData != null) {
                ((SeiHandlerV1) aLambdaS943S0100000_6.l0).LJFF(seiAppData);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        MultiLinkFeedStoreData multiLinkFeedStoreData = (MultiLinkFeedStoreData) obj;
        if (multiLinkFeedStoreData != null) {
            C0Q4F.LJ("SeiHandler", "initSeiAppData with valid MultiLinkFeedStoreData");
            SeiAppData seiAppData = multiLinkFeedStoreData.getSeiAppData();
            if (seiAppData != null) {
                ((SeiHandlerV2) aLambdaS943S0100000_6.l0).LJFF(seiAppData);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        C315680CIx c315680CIx = (C315680CIx) obj;
        if (c315680CIx != null) {
            C0Q4F.LJ("SeiHandler", "initSeiAppData with valid MultiLinkFeedStoreDataV2");
            SeiAppData seiAppData = c315680CIx.LIZJ;
            if (seiAppData != null) {
                ((SeiHandlerV2) aLambdaS943S0100000_6.l0).LJFF(seiAppData);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        ((VideoTalkInteractEmojiPanel) aLambdaS943S0100000_6.l0).hideProgressDialog();
        if (th == null) {
            ((VideoTalkInteractEmojiPanel) aLambdaS943S0100000_6.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        if (((Boolean) obj2).booleanValue()) {
            VoiceLiveThemeManageDialog voiceLiveThemeManageDialog = (VoiceLiveThemeManageDialog) aLambdaS943S0100000_6.l0;
            voiceLiveThemeManageDialog.themeWhenAttach = voiceLiveThemeManageDialog.themeManager.LJIIIZ(voiceLiveThemeManageDialog.bgType);
            ((VoiceLiveThemeManageDialog) aLambdaS943S0100000_6.l0).showUgcButtonIfNeeded();
        } else {
            ((VoiceLiveThemeManageDialog) aLambdaS943S0100000_6.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        if (((Boolean) obj2).booleanValue()) {
            VoiceLiveThemeManageDialog voiceLiveThemeManageDialog = (VoiceLiveThemeManageDialog) aLambdaS943S0100000_6.l0;
            voiceLiveThemeManageDialog.themeWhenAttach = voiceLiveThemeManageDialog.themeManager.LJIIIZ(voiceLiveThemeManageDialog.bgType);
            ((VoiceLiveThemeManageDialog) aLambdaS943S0100000_6.l0).showUgcButtonIfNeeded();
        } else {
            ((VoiceLiveThemeManageDialog) aLambdaS943S0100000_6.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        String cellRoomId = (String) obj;
        String cellAnchorId = (String) obj2;
        Intrinsics.checkNotNullParameter(cellRoomId, "cellRoomId");
        Intrinsics.checkNotNullParameter(cellAnchorId, "cellAnchorId");
        ((InnerCardTabliveGuideView) aLambdaS943S0100000_6.l0).LJ("live_cover", cellRoomId, cellAnchorId);
        InnerCardTabliveGuideView innerCardTabliveGuideView = (InnerCardTabliveGuideView) aLambdaS943S0100000_6.l0;
        Bundle bundle = new Bundle();
        bundle.putString("insert_type", "100");
        bundle.putString("insert_room_id_str", cellRoomId);
        innerCardTabliveGuideView.LIZJ(bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        String cellRoomId = (String) obj;
        String cellAnchorId = (String) obj2;
        Intrinsics.checkNotNullParameter(cellRoomId, "cellRoomId");
        Intrinsics.checkNotNullParameter(cellAnchorId, "cellAnchorId");
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aLambdaS943S0100000_6.l0).uV();
        if (liveInnerTabGuideManagerUV != null) {
            liveInnerTabGuideManagerUV.bl1("live_cover", cellRoomId, cellAnchorId);
        }
        ((LiveInnerTabliveGuideFragment) aLambdaS943S0100000_6.l0).vV(cellRoomId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) throws Resources.NotFoundException {
        ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        ((KtvRoomInteractEmojiPanel) aLambdaS943S0100000_6.l0).hideProgressDialog();
        if (th == null) {
            ((KtvRoomInteractEmojiPanel) aLambdaS943S0100000_6.l0).dismiss();
        } else {
            ExceptionUtils.handleException(((KtvRoomInteractEmojiPanel) aLambdaS943S0100000_6.l0).getContext(), th, R.string.__res_0x7f11a233);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) throws Resources.NotFoundException {
        ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        ((KtvRoomInteractEmojiPanel) aLambdaS943S0100000_6.l0).hideProgressDialog();
        if (th == null) {
            ((KtvRoomInteractEmojiPanel) aLambdaS943S0100000_6.l0).dismiss();
        } else if (!(th instanceof ApiServerException) || ((ApiException) th).getErrorCode() != 4004468) {
            ExceptionUtils.handleException(((KtvRoomInteractEmojiPanel) aLambdaS943S0100000_6.l0).getContext(), th, R.string.__res_0x7f11a235);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        if (((KtvSingModeWidget) aLambdaS943S0100000_6.l0).f == KtvSingMode.VIDEO) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119ed4));
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(KtvSingMode.AUDIO);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (iIntValue == 0) {
            ((AuthIMMessageHandler) aLambdaS943S0100000_6.l0).LIZJ("Success", 20000, null, true);
        } else {
            ((AuthIMMessageHandler) aLambdaS943S0100000_6.l0).LIZJ(errMsg, iIntValue, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        View view = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(zBooleanValue);
        }
        InterfaceC291660BOn interfaceC291660BOn = ((C291650BOm) aLambdaS943S0100000_6.l0).c;
        if (interfaceC291660BOn != null) {
            interfaceC291660BOn.LIZIZ(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) throws Resources.NotFoundException {
        ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        ((VoiceChatInteractEmojiPanel) aLambdaS943S0100000_6.l0).hideProgressDialog();
        if (th == null) {
            ((VoiceChatInteractEmojiPanel) aLambdaS943S0100000_6.l0).dismiss();
        } else {
            ExceptionUtils.handleException(((VoiceChatInteractEmojiPanel) aLambdaS943S0100000_6.l0).getContext(), th, R.string.__res_0x7f11a233);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) throws Resources.NotFoundException {
        ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        ((VoiceChatInteractEmojiPanel) aLambdaS943S0100000_6.l0).hideProgressDialog();
        if (th == null) {
            ((VoiceChatInteractEmojiPanel) aLambdaS943S0100000_6.l0).dismiss();
        } else if (!(th instanceof ApiServerException) || ((ApiException) th).getErrorCode() != 4004468) {
            ExceptionUtils.handleException(((VoiceChatInteractEmojiPanel) aLambdaS943S0100000_6.l0).getContext(), th, R.string.__res_0x7f11a235);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        if (((KtvVideoManager) aLambdaS943S0100000_6.l0).j.LIZJ.LIZIZ() instanceof AbstractC658860Pm5) {
            KtvVideoManager ktvVideoManager = (KtvVideoManager) aLambdaS943S0100000_6.l0;
            ktvVideoManager.LJIJI(ktvVideoManager.j.LIZJ.LIZIZ().LIZ);
            KtvVideoManager ktvVideoManager2 = (KtvVideoManager) aLambdaS943S0100000_6.l0;
            ktvVideoManager2.j.LIZJ.LIZIZ();
            ktvVideoManager2.LJIJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) {
        Integer value;
        int iIntValue = ((Number) obj).intValue();
        FitModelItem fitModelItem = (FitModelItem) obj2;
        C290430BJu c290430BJu = (C290430BJu) aLambdaS943S0100000_6.l0;
        int i = c290430BJu.c;
        c290430BJu.c = iIntValue;
        if (i != iIntValue && i != -1) {
            c290430BJu.notifyItemChanged(i);
        }
        C290430BJu c290430BJu2 = (C290430BJu) aLambdaS943S0100000_6.l0;
        if (i != c290430BJu2.c) {
            int iIntValue2 = 0;
            if (iIntValue != -1) {
                Function1<Integer, Unit> function1 = c290430BJu2.a;
                if (fitModelItem != null && (value = fitModelItem.getValue()) != null) {
                    iIntValue2 = value.intValue();
                }
                function1.invoke(Integer.valueOf(iIntValue2));
            } else {
                c290430BJu2.a.invoke(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS943S0100000_6 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            android.view.View r5 = (android.view.View) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r3 = r6.intValue()
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = (com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment) r0
            com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior<?> r0 = r0.behavior
            r2 = 1
            if (r0 == 0) goto L22
            int r1 = r0.j
            r0 = 4
            if (r1 != r0) goto L22
            if (r3 <= 0) goto L22
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L22:
            boolean r0 = r5 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L41
            if (r3 >= 0) goto L30
            r0 = -1
            boolean r0 = r5.canScrollVertically(r0)
            if (r0 == 0) goto L41
            goto L1d
        L30:
            r1 = 0
            if (r3 <= 0) goto L3f
            boolean r0 = r5.canScrollVertically(r2)
            if (r0 == 0) goto L3f
            r0 = 1
        L3a:
            if (r1 != 0) goto L1d
            if (r0 == 0) goto L41
            goto L1d
        L3f:
            r0 = 0
            goto L3a
        L41:
            r2 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS943S0100000_6.invoke$21(kotlin.jvm.internal.ALambdaS943S0100000_6, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS943S0100000_6 aLambdaS943S0100000_6, Object obj, Object obj2) throws JSONException {
        String liveCoreExtInfo;
        String liveCoreExtInfo2;
        String rtcExtInfo;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        LinkCastAnchorWidget linkCastAnchorWidget = (LinkCastAnchorWidget) aLambdaS943S0100000_6.l0;
        linkCastAnchorWidget.getClass();
        String str = "";
        try {
            HashMap map = new HashMap();
            map.put("scale_width", String.valueOf(iIntValue));
            map.put("scale_height", String.valueOf(iIntValue2));
            MiddlewareLiveLogger.inst().sendLog("start_link_cast_update_rtc_params", map, new Object[0]);
            InteractiveScreenCastOpenResponse interactiveScreenCastOpenResponse = linkCastAnchorWidget.p;
            if (interactiveScreenCastOpenResponse == null || (rtcExtInfo = interactiveScreenCastOpenResponse.getRtcExtInfo()) == null) {
                rtcExtInfo = "";
            }
            JSONObject jSONObject = new JSONObject(rtcExtInfo);
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "live_rtc_video_param");
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "rtc_video_param_server_define");
            jSONObject3.put("width", iIntValue);
            jSONObject3.put("height", iIntValue2);
            jSONObject2.put("rtc_video_param_server_define", jSONObject3);
            jSONObject.put("live_rtc_video_param", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                linkCastAnchorWidget.a.LJIIIIZZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin9.lin25", "ucasrtlivcorp", "java/lang/Exception", ProfileManager.VERSION);
            C0CKT.LJIJJ(LinkMonitorData.LinkCastUpdateRtcParamsErr, new JSONObject(), 0, null, false, 28);
        }
        try {
            InteractiveScreenCastOpenResponse interactiveScreenCastOpenResponse2 = linkCastAnchorWidget.p;
            if (interactiveScreenCastOpenResponse2 != null && (liveCoreExtInfo = interactiveScreenCastOpenResponse2.getLiveCoreExtInfo()) != null && liveCoreExtInfo.length() != 0) {
                InteractiveScreenCastOpenResponse interactiveScreenCastOpenResponse3 = linkCastAnchorWidget.p;
                if (interactiveScreenCastOpenResponse3 != null && (liveCoreExtInfo2 = interactiveScreenCastOpenResponse3.getLiveCoreExtInfo()) != null) {
                    str = liveCoreExtInfo2;
                }
                JSONObject jSONObject4 = new JSONObject(str);
                JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject4, "PushBase");
                jSONObject5.put("cap_adapted_quirks", 1);
                jSONObject4.put("PushBase", jSONObject5);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                if (!StringsKt__StringsKt.isBlank(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)) {
                    linkCastAnchorWidget.a.LJJLIIIIJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.lin9.lin25", "ucasrtlivcorp", "java/lang/Exception", ProfileManager.VERSION);
            C0CKT.LJIJJ(LinkMonitorData.LinkCastUpdateLiveCoreParamsErr, new JSONObject(), 0, null, false, 28);
        }
        return Unit.INSTANCE;
    }
}
