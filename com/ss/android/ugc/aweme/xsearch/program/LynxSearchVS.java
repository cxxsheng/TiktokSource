package com.ss.android.ugc.aweme.xsearch.program;

import X.C0Y8R;
import X.C0YAO;
import X.C0YAV;
import X.C873950YAc;
import X.C943160aXf;
import X.C943170aXg;
import X.InterfaceC872110Y3a;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LynxSearchVS extends LynxUI<C943160aXf> implements C0YAV {
    public static final /* synthetic */ int a = 0;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return getView().getCustomInfo();
    }

    @LynxUIMethod
    public final void pause() {
        InterfaceC872110Y3a interfaceC872110Y3a = ((C943160aXf) this.mView).getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @LynxUIMethod
    public final void play() {
        C943160aXf c943160aXf = (C943160aXf) this.mView;
        InterfaceC872110Y3a interfaceC872110Y3a = c943160aXf.getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
        C0Y8R.LIZIZ(c943160aXf);
    }

    public LynxSearchVS(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        ((C943160aXf) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "repeat")
    public final void setLoop(boolean z) {
        ((C943160aXf) this.mView).setRepeat(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((C943160aXf) this.mView).setMuted(z);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((C943160aXf) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "startposition")
    public final void setStartPosition(int i) {
        ((C943160aXf) this.mView).setStartPosition(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        C943160aXf c943160aXf = new C943160aXf(context);
        c943160aXf.setEventChangeListener(new ALambdaS951S0100000_14(this, 71));
        return c943160aXf;
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            C943160aXf c943160aXf = (C943160aXf) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            c943160aXf.setLogExtra(hashMap);
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            ((C943160aXf) this.mView).setSessionId(Integer.parseInt(str));
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C943160aXf c943160aXf = (C943160aXf) this.mView;
        if (c943160aXf != null) {
            c943160aXf.getVSCore().LJIIJJI(params.getLong("position", 0L), params.getBoolean("shouldPlay", true));
        }
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) {
        C873950YAc.LIZ(this);
        if (readableMap != null && readableMap.getDouble("card_rank", -1.0d) != -1.0d) {
            ((C943160aXf) this.mView).setAwemeIndex(new C943170aXg((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0aXk
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((C943160aXf) this.mView).setBtmInfo(searchBtmInfo);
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
