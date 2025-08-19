package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A7E;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameAnchorInfo")
/* loaded from: classes51.dex */
public final class GameAnchorInfo implements InterfaceC2508409lX {
    public static final C0A7E Companion = new C0A7E();
    public static final InterfaceC21248117ym<GameAnchorInfo> META;
    public static final InterfaceC21252217zR meta_category_id;
    public static final InterfaceC21252217zR meta_is_key_anchor;

    @SerializedName("category_id")
    public String _categoryId;

    @SerializedName("is_key_anchor")
    public Boolean _isKeyAnchor;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameAnchorInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getCategoryId() {
        return this._categoryId;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String get_categoryId() {
        return this._categoryId;
    }

    public final Boolean get_isKeyAnchor() {
        return this._isKeyAnchor;
    }

    public final Boolean isKeyAnchor() {
        return this._isKeyAnchor;
    }

    public final void setCategoryId(String str) {
        this._categoryId = str;
    }

    public final void setKeyAnchor(Boolean bool) {
        this._isKeyAnchor = bool;
    }

    public final void set_categoryId(String str) {
        this._categoryId = str;
    }

    public final void set_isKeyAnchor(Boolean bool) {
        this._isKeyAnchor = bool;
    }

    public GameAnchorInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final String logCategoryId() {
        String categoryId = getCategoryId();
        if (categoryId == null) {
            return "";
        }
        return categoryId;
    }

    public final String logIsKeyAnchor() {
        Boolean boolIsKeyAnchor = isKeyAnchor();
        if (boolIsKeyAnchor != null) {
            if (boolIsKeyAnchor.booleanValue()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("category_id", 1, C260390A2g.LIZJ, null);
        meta_category_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_key_anchor", 2, C260360A2d.LIZJ, null);
        meta_is_key_anchor = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameAnchorInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameAnchorInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GameAnchorInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
