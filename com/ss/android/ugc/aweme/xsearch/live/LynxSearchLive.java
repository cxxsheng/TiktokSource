package com.ss.android.ugc.aweme.xsearch.live;

import X.C0Y8R;
import X.C0Y9B;
import X.C0Y9F;
import X.C0YAO;
import X.C0YAV;
import X.C873950YAc;
import X.InterfaceC872110Y3a;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchLive extends PreloadedLynxUI<C0Y9B> implements C0YAV {
    public static final /* synthetic */ int a = 0;

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-live";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return ((C0Y9B) getView()).getCustomInfo();
    }

    @LynxUIMethod
    public final void stop() {
        InterfaceC872110Y3a interfaceC872110Y3a = ((C0Y9B) this.mView).getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @LynxUIMethod
    public final void play() {
        C0Y9B c0y9b = (C0Y9B) this.mView;
        InterfaceC872110Y3a interfaceC872110Y3a = c0y9b.getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
        C0Y8R.LIZIZ(c0y9b);
    }

    public LynxSearchLive(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        ((C0Y9B) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "duration")
    public final void setDuration(float f) {
        ((C0Y9B) this.mView).setPlayClipDuration(f);
    }

    @LynxProp(name = "isplayclip")
    public final void setIsPlayClip(boolean z) {
        ((C0Y9B) this.mView).setIsPlayClip(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((C0Y9B) this.mView).setMuted(z);
    }

    @LynxProp(name = "startplaytime")
    public final void setStartPlayTime(float f) {
        ((C0Y9B) this.mView).setStartPlayTime(f);
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C0Y9B(context);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((C0Y9B) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        ((C0Y9B) this.mView).setPoster(poster);
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            C0Y9B c0y9b = (C0Y9B) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            c0y9b.setLogExtra(hashMap);
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            ((C0Y9B) this.mView).setSessionId(Integer.parseInt(str));
        }
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        C0Y9B view2 = (C0Y9B) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setEventChangeListener(new ALambdaS951S0100000_14(this, 64));
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) {
        C873950YAc.LIZ(this);
        if (readableMap != null && readableMap.getDouble("card_rank", -1.0d) != -1.0d) {
            ((C0Y9B) this.mView).setAwemeIndex(new C0Y9F(readableMap.getInt("card_rank"), readableMap.getInt("aweme_index")));
        }
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0YAQ
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((C0Y9B) this.mView).setBtmInfo(searchBtmInfo);
        }
    }

    @LynxUIMethod
    public final void openPaidPanel(ReadableMap params) {
        String str;
        String string;
        Room roomLIZ;
        PaidLiveData paidLiveData;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        Intrinsics.checkNotNullParameter(params, "params");
        C0Y9B c0y9b = (C0Y9B) this.mView;
        params.getString("jumpUrl");
        Aweme mAweme = c0y9b.getMAweme();
        String queryParameter = null;
        if (mAweme != null && (roomLIZ = AwemeUtilsKt.LIZ(mAweme)) != null && (paidLiveData = roomLIZ.paidLiveData) != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
            str = ticketSession.ticketPanelJumpUrlV2;
        } else {
            str = null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("url");
            }
            if (queryParameter != null) {
                String string2 = Uri.parse(queryParameter).buildUpon().appendQueryParameter("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(c0y9b.getMAweme())).appendQueryParameter("enter_method", "live_cell").appendQueryParameter("ticket_entrance", "paidlive_window_tryend_card").appendQueryParameter("action_type", "click").toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null) {
                    for (String str2 : queryParameterNames) {
                        if (!Intrinsics.areEqual(str2, "url")) {
                            builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                        }
                    }
                }
                builderClearQuery.appendQueryParameter("url", string2);
                string = builderClearQuery.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = uri.buildUpon().appendQueryParameter("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(c0y9b.getMAweme())).appendQueryParameter("enter_method", "live_cell").appendQueryParameter("ticket_entrance", "paidlive_window_tryend_card").appendQueryParameter("action_type", "click").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            c0y9b.getLiveCore().LJJIFFI(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.l.sea216", "oppai1pan", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
