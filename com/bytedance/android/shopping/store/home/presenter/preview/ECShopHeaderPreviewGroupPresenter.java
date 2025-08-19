package com.bytedance.android.shopping.store.home.presenter.preview;

import X.C0O0X;
import X.InterfaceC601210NbI;
import X.InterfaceC601630Nby;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopHeaderPreviewGroupPresenter extends AbsShopGroupPresenter<StoreV3LiveRoomVO> {
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter
    public final InterfaceC601630Nby LLJL() {
        return (InterfaceC601630Nby) this.h.getValue();
    }

    @Override // com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter
    public final InterfaceC601210NbI LLJLILLLLZIIL() {
        return (InterfaceC601210NbI) this.g.getValue();
    }

    public final boolean LLJZIJLIL() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopHeaderPreviewGroupPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNull(fragment);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(405));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 417));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 95));
    }

    public final String LLL(String str) {
        StoreV3LiveRoomVO value = LLJLIL().s.getValue();
        if (value != null && value.getHasLiveTab()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shop_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        LLJLIL().s.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 142), false);
        LLJLIL().C1.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 143), false);
        LLJLIL().C.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 144), false);
        LLJLIL().V1.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 145), false);
    }

    public final boolean LLLFF(View view, String str) throws JSONException {
        String roomId;
        String creativeId;
        String logExtra;
        String logExtra2;
        String strTakeIfNotEmpty;
        if (!StringsKt__StringsKt.isBlank(str) && !ECAppInfoService.INSTANCE.isSaas()) {
            IECStoreHostService iECStoreHostService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECStoreHostService();
            StoreV3LiveRoomVO value = LLJLIL().s.getValue();
            if (value != null && iECStoreHostService != null && (roomId = value.getRoomId()) != null && !StringsKt__StringsKt.isBlank(roomId)) {
                String creativeId2 = null;
                if (1 != 0) {
                    Bundle bundle = new Bundle();
                    Uri uri = Uri.parse(str);
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str2 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(queryParameter)) != null) {
                            bundle.putString(str2, strTakeIfNotEmpty);
                            if (Intrinsics.areEqual(str2, "is_reenter") && Intrinsics.areEqual(strTakeIfNotEmpty, ProfileManager.VERSION)) {
                                bundle.putBoolean("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", true);
                            }
                        }
                    }
                    bundle.putBoolean("use_custom_animation", true);
                    String queryParameter2 = uri.getQueryParameter("source_btm_token");
                    if (queryParameter2 == null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(getFragment());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        queryParameter2 = btmSDK.createJumpSourceBtmToken("c4706.d3124", pageFinderVia, null);
                    }
                    if (LLJLIL().f.getAdLogExtra() != null) {
                        bundle.putBoolean("enter_from_effect_ad", true);
                        HashMap map = new HashMap();
                        ECAdLogExtra adLogExtra = LLJLIL().f.getAdLogExtra();
                        String str3 = "";
                        if (adLogExtra == null || (creativeId = adLogExtra.getCreativeId()) == null) {
                            creativeId = "";
                        }
                        map.put("value", creativeId);
                        ECAdLogExtra adLogExtra2 = LLJLIL().f.getAdLogExtra();
                        if (adLogExtra2 != null && (logExtra2 = adLogExtra2.getLogExtra()) != null) {
                            str3 = logExtra2;
                        }
                        map.put("log_extra", str3);
                        map.put("is_other_channel", "effective_ad");
                        JSONObject jSONObject = new JSONObject();
                        ECAdLogExtra adLogExtra3 = LLJLIL().f.getAdLogExtra();
                        if (adLogExtra3 != null) {
                            logExtra = adLogExtra3.getLogExtra();
                        } else {
                            logExtra = null;
                        }
                        jSONObject.put("logExtra", logExtra);
                        ECAdLogExtra adLogExtra4 = LLJLIL().f.getAdLogExtra();
                        if (adLogExtra4 != null) {
                            creativeId2 = adLogExtra4.getCreativeId();
                        }
                        jSONObject.put("creativeID", creativeId2);
                        map.put("IESLiveEffectAdTrackExtraServiceKey", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        bundle.putSerializable("live_effect_ad_log_extra_map", map);
                    }
                    ECLogService.INSTANCE.tag("点击进直播间").d("openLiveWithAnimation2");
                    C0O0X.LIZ = true;
                    C0O0X.LIZIZ(getQContext().context());
                    Intrinsics.checkNotNull(iECStoreHostService);
                    Context context = getQContext().context();
                    String roomId2 = value.getRoomId();
                    Intrinsics.checkNotNull(roomId2);
                    iECStoreHostService.enterLiveRoomWithAnim(context, view, roomId2, value.getStreamData(), "store_page", bundle, queryParameter2);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LLJZ(java.lang.String r18, java.lang.String r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopHeaderPreviewGroupPresenter.LLJZ(java.lang.String, java.lang.String):java.lang.String");
    }
}
