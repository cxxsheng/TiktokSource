package com.bytedance.android.livesdk.livecommerce.cutprice;

import X.C0OSP;
import X.C0OT4;
import X.C0OV0;
import X.C0OWH;
import X.C623880OSh;
import X.InterfaceC624920OWh;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.InstantBargainSuccess;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.cutprice.component.ContentView;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListAtomicRefreshType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class CutPriceFragment extends DialogFragment implements SceneInterface {
    public static final C0OT4 Companion = new Object() { // from class: X.0OT4
    };
    public final Lazy closeHandler$delegate = LazyKt__LazyJVMKt.lazy((CutPriceFragment$closeHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.livecommerce.cutprice.CutPriceFragment$closeHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CutPriceFragment$closeHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy closeRunnable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 119));
    public ContentView contentView;
    public C0OV0 cutPriceVO;
    public Runnable initViewRunnable;
    public boolean isDismiss;
    public boolean isHaveData;
    public LiveRoomParams liveRoomParams;
    public ILivePromotionCard promotionCardListener;
    public PromotionParams promotionParams;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/cutprice/CutPriceFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CutPriceFragment";
    }

    private final Handler getCloseHandler() {
        return (Handler) this.closeHandler$delegate.getValue();
    }

    private final Runnable getCloseRunnable() {
        return (Runnable) this.closeRunnable$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String roomId;
        LiveRoomParams liveRoomParams = this.liveRoomParams;
        String roomUniqueKey = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
        } else {
            roomId = null;
        }
        LiveRoomParams liveRoomParams2 = this.liveRoomParams;
        if (liveRoomParams2 != null) {
            roomUniqueKey = liveRoomParams2.getRoomUniqueKey();
        }
        ControllerCenter.LJIIIIZZ(roomId, roomUniqueKey).LLILZLL(false);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setDimAmount(0.0f);
            window.setWindowAnimations(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    public final void initView() {
        ViewGroup.LayoutParams layoutParams;
        String roomId;
        ContentView contentView = this.contentView;
        if (contentView != null && (layoutParams = contentView.getLayoutParams()) != null) {
            Context context = getContext();
            LiveRoomParams liveRoomParams = this.liveRoomParams;
            String roomUniqueKey = null;
            if (liveRoomParams != null) {
                roomId = liveRoomParams.getRoomId();
            } else {
                roomId = null;
            }
            LiveRoomParams liveRoomParams2 = this.liveRoomParams;
            if (liveRoomParams2 != null) {
                roomUniqueKey = liveRoomParams2.getRoomUniqueKey();
            }
            layoutParams.height = (int) (ECDisplayUtils.LIZ(context) * (C0OWH.LIZ(roomId, roomUniqueKey) / 100.0f));
        }
        ContentView contentView2 = this.contentView;
        if (contentView2 != null) {
            contentView2.setVisibility(0);
        }
        UtilityKotlinExtentionsKt.LIZLLL(this.cutPriceVO, this.promotionCardListener, new ALambdaS951S0100000_14(this, 1));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("room_id");
        } else {
            string = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("room_unique_key");
        }
        ControllerCenter.LJIIIIZZ(string, string2).LLILZLL(true);
        getCloseHandler().postDelayed(getCloseRunnable(), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) throws JSONException {
        String roomId;
        String roomUniqueKey;
        String roomId2;
        String roomUniqueKey2;
        InstantBargainSuccess bargainSuccess;
        String relatedInfo;
        String roomId3;
        String roomUniqueKey3;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.isDismiss = true;
        QmiHandler.removeCallbacks2(getCloseHandler(), getCloseRunnable());
        Context context = getContext();
        if (context != null) {
            ECLogService.INSTANCE.tag("CutPriceFragment").d("onDismiss context is not null");
            LiveRoomParams liveRoomParams = this.liveRoomParams;
            if (liveRoomParams != null) {
                roomId = liveRoomParams.getRoomId();
            } else {
                roomId = null;
            }
            LiveRoomParams liveRoomParams2 = this.liveRoomParams;
            if (liveRoomParams2 != null) {
                roomUniqueKey = liveRoomParams2.getRoomUniqueKey();
            } else {
                roomUniqueKey = null;
            }
            ControllerCenter.LJIIIIZZ(roomId, roomUniqueKey).LLILZLL(false);
            C0OV0 c0ov0 = this.cutPriceVO;
            if (c0ov0 != null && (bargainSuccess = c0ov0.LIZIZ.getBargainSuccess()) != null && (relatedInfo = bargainSuccess.getRelatedInfo()) != null && relatedInfo.length() != 0) {
                try {
                    boolean z = EntryController.T1;
                    LiveRoomParams liveRoomParams3 = this.liveRoomParams;
                    if (liveRoomParams3 != null) {
                        roomId3 = liveRoomParams3.getRoomId();
                    } else {
                        roomId3 = null;
                    }
                    LiveRoomParams liveRoomParams4 = this.liveRoomParams;
                    if (liveRoomParams4 != null) {
                        roomUniqueKey3 = liveRoomParams4.getRoomUniqueKey();
                    } else {
                        roomUniqueKey3 = null;
                    }
                    RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ = ControllerCenter.LJ(roomId3, roomUniqueKey3).LJJLIIIJLLLLLLLZ();
                    String strDecode = Uri.decode(relatedInfo);
                    if (strDecode == null) {
                        strDecode = "";
                    }
                    relatedInfoManagerLJJLIIIJLLLLLLLZ.LJIIJJI(strDecode, IRelatedInfoManager$FromSource.LIVE_LIST_TAB_RESORT_ABILITY);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.cutprice.CutPriceFragment", "odis", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
            InterfaceC624920OWh interfaceC624920OWhLIZ = C623880OSh.LIZ().LIZ();
            JSONObject jSONObject = new JSONObject();
            LiveRoomParams liveRoomParams5 = this.liveRoomParams;
            if (liveRoomParams5 != null) {
                roomId2 = liveRoomParams5.getRoomId();
            } else {
                roomId2 = null;
            }
            jSONObject.put("room_id", roomId2);
            LiveRoomParams liveRoomParams6 = this.liveRoomParams;
            if (liveRoomParams6 != null) {
                roomUniqueKey2 = liveRoomParams6.getRoomUniqueKey();
            } else {
                roomUniqueKey2 = null;
            }
            jSONObject.put("room_unique_key", roomUniqueKey2);
            jSONObject.put("refresh_type", LiveListAtomicRefreshType.SILENCE_RESET_TO_TOP.getValue());
            interfaceC624920OWhLIZ.LIZ(context, new C0OSP("LiveList", "live_list_refresh", jSONObject), null, null, null);
        }
        this.initViewRunnable = null;
        super.onDismiss(dialog);
    }

    public void bindData(C0OV0 cutPriceVO, ILivePromotionCard iLivePromotionCard) {
        PromotionParams promotion;
        Intrinsics.checkNotNullParameter(cutPriceVO, "cutPriceVO");
        if (this.isDismiss) {
            return;
        }
        this.isHaveData = true;
        this.cutPriceVO = cutPriceVO;
        LiveRoomParams liveRoomParams = null;
        if (iLivePromotionCard != null) {
            promotion = iLivePromotionCard.getPromotion();
        } else {
            promotion = null;
        }
        this.promotionParams = promotion;
        if (promotion != null) {
            liveRoomParams = (LiveRoomParams) promotion.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        }
        this.liveRoomParams = liveRoomParams;
        this.promotionCardListener = iLivePromotionCard;
        Runnable runnable = this.initViewRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.contentView = (ContentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.d0e);
        if (this.isHaveData) {
            initView();
        } else {
            this.initViewRunnable = new Runnable() { // from class: X.0OV1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.initView();
                }
            };
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return PluginResourcesKt.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0d19, viewGroup, false);
        }
        return null;
    }
}
