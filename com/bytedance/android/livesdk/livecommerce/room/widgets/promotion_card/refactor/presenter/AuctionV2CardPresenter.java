package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C0OR7;
import X.C0OV6;
import X.C0OY8;
import X.C0OY9;
import X.C1886380z4z;
import X.C612440NtP;
import X.InterfaceC623680ORn;
import Y.AConsumerS101S0100000_14;
import Y.AObserverS244S0100000_14;
import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAuctionCurrentUserInfo;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.model.utils.ECTimeUtil;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.AuctionV2CardAtmosphereHelper;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.widget.newauction.AuctionButtonView;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.widget.newauction.AuctionStatusView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AuctionV2CardPresenter extends AbstractC623640ORj {
    public boolean c;
    public AuctionV2CardAtmosphereHelper d;
    public final DisposableScope e = new DisposableScope();
    public String f;
    public String g;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        clear();
    }

    public final void clear() {
        if (this.c) {
            AuctionV2CardAtmosphereHelper auctionV2CardAtmosphereHelper = this.d;
            if (auctionV2CardAtmosphereHelper != null) {
                C0OR7.LIZ.LIZJ(auctionV2CardAtmosphereHelper);
            }
            AuctionV2CardAtmosphereHelper auctionV2CardAtmosphereHelper2 = this.d;
            if (auctionV2CardAtmosphereHelper2 != null) {
                Runnable runnable = auctionV2CardAtmosphereHelper2.h;
                if (runnable != null) {
                    QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable);
                }
                Runnable runnable2 = auctionV2CardAtmosphereHelper2.h;
                if (runnable2 != null) {
                    QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable2);
                }
                auctionV2CardAtmosphereHelper2.h = null;
            }
            AuctionStatusView auctionStatusView = (AuctionStatusView) getQuery().find(R.id.c37).view();
            C0OR7.LIZ.LIZJ(auctionStatusView);
            auctionStatusView.f = null;
            this.e.clearDisposable();
        }
    }

    public final boolean U(ECAuctionInfo eCAuctionInfo) {
        if (eCAuctionInfo == null || ((AuctionStatusView) getQuery().find(R.id.c37).view()).E1(null)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        String strLJJJJJL;
        QLiveData<ECUIPromotion> qLiveData;
        C0OV6 c0ov6;
        C0OV6 c0ov62;
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        String strLJJIIZI = null;
        if (explainCardViewModel != null && (c0ov62 = explainCardViewModel.g) != null) {
            strLJJJJJL = c0ov62.LJJJJJL();
        } else {
            strLJJJJJL = null;
        }
        this.f = strLJJJJJL;
        ExplainCardViewModel explainCardViewModel2 = this.b;
        if (explainCardViewModel2 != null && (c0ov6 = explainCardViewModel2.g) != null) {
            strLJJIIZI = c0ov6.LJJIIZI();
        }
        this.g = strLJJIIZI;
        ExplainCardViewModel explainCardViewModel3 = this.b;
        if (explainCardViewModel3 != null && (qLiveData = explainCardViewModel3.j) != null) {
            qLiveData.observe(model.getLifecycleOwner(), new AObserverS244S0100000_14(this, 1));
        }
    }

    public final void X(ECAuctionInfo eCAuctionInfo) {
        if (eCAuctionInfo != null) {
            AuctionStatusView auctionStatusView = (AuctionStatusView) getQuery().find(R.id.c37).view();
            ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(this, eCAuctionInfo, 42);
            auctionStatusView.getClass();
            auctionStatusView.g = eCAuctionInfo;
            auctionStatusView.f = aLambdaS539S0200000_14;
            auctionStatusView.b.setVisibility(8);
            auctionStatusView.e = ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(eCAuctionInfo.getEndTime());
            auctionStatusView.D1(eCAuctionInfo);
            if (auctionStatusView.E1(null)) {
                C0OR7.LIZ.LIZIZ(auctionStatusView);
            } else {
                C0OR7.LIZ.LIZJ(auctionStatusView);
            }
        }
    }

    public final void W(ECAuctionInfo eCAuctionInfo) {
        boolean z;
        ECUrlModel userPic;
        String userName;
        if (eCAuctionInfo != null) {
            AuctionButtonView auctionButtonView = (AuctionButtonView) getQuery().find(R.id.c4c).view();
            auctionButtonView.getClass();
            Long lValueOf = Long.valueOf(eCAuctionInfo.getStatus());
            if (lValueOf.longValue() <= 2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                lValueOf.longValue();
                TextView textView = auctionButtonView.b;
                ECColorUtils.INSTANCE.getClass();
                textView.setTextColor(ECColorUtils.LIZ("#FFFFFFFF", -1));
                Context context = auctionButtonView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                auctionButtonView.setBackground(PluginResourcesKt.drawable(context, R.drawable.__res_0x7f081899));
                lValueOf.longValue();
            } else {
                TextView textView2 = auctionButtonView.b;
                ECColorUtils.INSTANCE.getClass();
                textView2.setTextColor(ECColorUtils.LIZ("#FFFF3344", -1));
                Context context2 = auctionButtonView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                auctionButtonView.setBackground(PluginResourcesKt.drawable(context2, R.drawable.__res_0x7f081898));
            }
            auctionButtonView.a.setVisibility(8);
            String str = "";
            if (eCAuctionInfo.getStatus() == 3) {
                ECAuctionCurrentUserInfo currentUserInfo = eCAuctionInfo.getCurrentUserInfo();
                if (currentUserInfo != null && (userPic = currentUserInfo.getUserPic()) != null) {
                    auctionButtonView.a.setVisibility(0);
                    auctionButtonView.a.getRoundingParams().setRoundAsCircle(true);
                    ECDraweeView eCDraweeView = auctionButtonView.a;
                    C1886380z4z.LJII.getClass();
                    ImageHelper.LIZIZ(eCDraweeView, userPic, C612440NtP.LIZIZ("auction_card_button_head_icon"), null, null, null, null);
                    TextView textView3 = auctionButtonView.b;
                    Context context3 = auctionButtonView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    Object[] objArr = new Object[1];
                    ECAuctionCurrentUserInfo currentUserInfo2 = eCAuctionInfo.getCurrentUserInfo();
                    if (currentUserInfo2 != null && (userName = currentUserInfo2.getUserName()) != null) {
                        str = userName;
                    }
                    objArr[0] = str;
                    textView3.setText(PluginResourcesKt.string(context3, R.string.__res_0x7f11273d, objArr));
                    return;
                }
                auctionButtonView.a.setVisibility(8);
                TextView textView4 = auctionButtonView.b;
                String buttonLabel = eCAuctionInfo.getButtonLabel();
                if (buttonLabel != null) {
                    str = buttonLabel;
                }
                textView4.setText(str);
                return;
            }
            TextView textView5 = auctionButtonView.b;
            String buttonLabel2 = eCAuctionInfo.getButtonLabel();
            if (buttonLabel2 != null) {
                str = buttonLabel2;
            }
            textView5.setText(str);
        }
    }

    public final void V(ECUIPromotion eCUIPromotion, String str) {
        ECAuctionInfo eCAuctionInfo;
        String strBroadcastId;
        ILiveRoomInfo iLiveRoomInfo;
        String strBroadcastSecId;
        ILiveRoomInfo iLiveRoomInfo2;
        ILiveRoomInfo iLiveRoomInfo3;
        if (eCUIPromotion != null && (eCAuctionInfo = eCUIPromotion.auctionV2) != null && str.length() > 0) {
            String strRoomId = null;
            if (1 != 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("report_type", ProfileManager.VERSION);
                linkedHashMap.put("auction_id", String.valueOf(eCAuctionInfo.getAuctionId()));
                linkedHashMap.put("product_id", eCUIPromotion.getProductId());
                ExplainCardViewModel explainCardViewModel = this.b;
                if (explainCardViewModel != null && (iLiveRoomInfo3 = explainCardViewModel.d) != null) {
                    strRoomId = iLiveRoomInfo3.roomId();
                }
                String str2 = "";
                if (strRoomId == null) {
                    strRoomId = "";
                }
                linkedHashMap.put("room_id", strRoomId);
                ExplainCardViewModel explainCardViewModel2 = this.b;
                if (explainCardViewModel2 == null || (iLiveRoomInfo2 = explainCardViewModel2.d) == null || (strBroadcastId = iLiveRoomInfo2.broadcastId()) == null) {
                    strBroadcastId = "";
                }
                ExplainCardViewModel explainCardViewModel3 = this.b;
                if (explainCardViewModel3 != null && (iLiveRoomInfo = explainCardViewModel3.d) != null && (strBroadcastSecId = iLiveRoomInfo.broadcastSecId()) != null) {
                    str2 = strBroadcastSecId;
                }
                Disposable disposableSubscribe = C0OY9.LIZIZ(str, new C0OY8(str2, strBroadcastId, str, linkedHashMap, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("Agw-Js-Conv", "str")))).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(97), 31), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(98), 31));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe, this.e);
            }
        }
    }
}
