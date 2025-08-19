package com.ss.android.ugc.aweme.xsearch.livereplay;

import X.C0YAO;
import X.C0YAV;
import X.C873950YAc;
import X.C943150aXe;
import X.C943170aXg;
import X.InterfaceC872110Y3a;
import android.content.Context;
import android.view.View;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LynxSearchLiveReplay extends PreloadedLynxUI<C943150aXe> implements C0YAV {
    public static final /* synthetic */ int a = 0;

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-replay-video";
    }

    @LynxUIMethod
    public final void play() {
        ((C943150aXe) this.mView).LJIJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return ((C943150aXe) getView()).getCustomInfo();
    }

    @LynxUIMethod
    public final void pause() {
        InterfaceC872110Y3a interfaceC872110Y3a = ((C943150aXe) this.mView).getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    public LynxSearchLiveReplay(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        ((C943150aXe) this.mView).setRepeat(z);
    }

    @LynxProp(name = "iszoomingenabled")
    public final void setZoomingEnable(boolean z) {
        ((C943150aXe) this.mView).setZoomingEnable(z);
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C943150aXe(context);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((C943150aXe) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "startposition")
    public final void setStartPosition(int i) {
        ((C943150aXe) this.mView).setStartPosition(i);
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            C943150aXe c943150aXe = (C943150aXe) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            c943150aXe.setLogExtra(hashMap);
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            ((C943150aXe) this.mView).setSessionId(Integer.parseInt(str));
        }
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        C943150aXe view2 = (C943150aXe) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setEventChangeListener(new ALambdaS951S0100000_14(this, 65));
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C943150aXe c943150aXe = (C943150aXe) this.mView;
        if (c943150aXe != null) {
            c943150aXe.getLiveReplayCore().LJIILIIL(params.getLong("position", 0L), params.getBoolean("shouldPlay", true));
        }
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) {
        C873950YAc.LIZ(this);
        if (readableMap != null && readableMap.getDouble("card_rank", -1.0d) != -1.0d) {
            ((C943150aXe) this.mView).setAwemeIndex(new C943170aXg((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0aXj
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((C943150aXe) this.mView).setBtmInfo(searchBtmInfo);
        }
    }
}
