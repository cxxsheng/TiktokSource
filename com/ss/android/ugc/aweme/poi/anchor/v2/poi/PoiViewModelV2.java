package com.ss.android.ugc.aweme.poi.anchor.v2.poi;

import X.C1013310cMo;
import X.C16A3;
import X.C16AE;
import X.C16AG;
import X.C207714169t;
import X.C207715169u;
import X.C20774016At;
import X.C20774116Au;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class PoiViewModelV2 extends C207714169t {
    public final MutableLiveData<C207715169u> j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public PoiStruct f11671m;
    public final Lazy n;

    public PoiViewModelV2() {
        this(QUIModuleBusinessScene.FEED);
    }

    public C16AE bl1() {
        return C16AE.LIZ(C16AE.LIZLLL);
    }

    public final PoiItemAnchorInfo el1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiStruct poiStruct = this.f11671m;
        if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null) {
            return null;
        }
        return poiItemExtStruct.getPoiItemAnchorInfo();
    }

    public final PoiSchema gl1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiStruct poiStruct = this.f11671m;
        if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null) {
            return null;
        }
        return poiItemAnchorInfo.getSchema();
    }

    public final boolean il1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiStruct poiStruct = this.f11671m;
        if (poiStruct != null) {
            poiExtJsonStruct = poiStruct.poiJsonStruct;
        } else {
            poiExtJsonStruct = null;
        }
        if (poiExtJsonStruct == null || (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) == null || poiAnchorInfoExtra.getBizType() != 1) {
            return false;
        }
        return true;
    }

    public final String fl1() {
        List<PoiAnchorContentStruct> minorTags;
        String strJoinToString$default;
        PoiItemAnchorInfo poiItemAnchorInfoEl1 = el1();
        if (poiItemAnchorInfoEl1 == null || (minorTags = poiItemAnchorInfoEl1.getMinorTags()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(minorTags, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(180), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public final boolean kl1() {
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiItemAnchorTag suffix;
        String content;
        if (this.a == QUIModuleBusinessScene.COMMENT || (poiStruct = this.f11671m) == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null || (suffix = poiItemAnchorInfo.getSuffix()) == null) {
            return false;
        }
        if ((!SimpleLocationHelper.Companion.isLocationEnabled() && suffix.getType() == 4) || aM() || (content = suffix.getContent()) == null || content.length() <= 0) {
            return false;
        }
        return true;
    }

    public C20774016At cl1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C20774016At c20774016At = C20774016At.LJIIIZ;
        return C20774116Au.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiViewModelV2(QUIModuleBusinessScene scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.j = new MutableLiveData<>();
        this.k = 3;
        this.l = 2;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 411));
    }

    public final boolean hl1(String str) {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        if (aM() || TextUtils.isEmpty(str)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.equals("homepage_fresh", this.e, true) && !il1()) {
            PoiStruct poiStruct = this.f11671m;
            String str2 = null;
            if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) == null || poiAnchorInfoExtra.getBizType() != 2) {
                String str3 = this.h;
                PoiStruct poiStruct2 = this.f11671m;
                if (poiStruct2 != null) {
                    str2 = poiStruct2.poiId;
                }
                if (TextUtils.equals(str3, str2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jl1(org.json.JSONObject r34, com.ss.android.ugc.aweme.feed.model.Aweme r35) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2.jl1(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C207714169t
    public final void al1(Aweme aweme, String str, JSONObject jSONObject) {
        super.al1(aweme, str, jSONObject);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PoiViewModelV2$update$1(this, aweme, jSONObject, null), 3, null);
    }

    public C16A3 dl1(String aid, PoiItemAnchorInfo anchorInfo, C1013310cMo c1013310cMo) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C16A3 c16a3 = C16A3.LJFF;
        return C16AG.LIZ();
    }
}
