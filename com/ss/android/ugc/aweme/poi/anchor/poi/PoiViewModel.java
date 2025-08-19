package com.ss.android.ugc.aweme.poi.anchor.poi;

import X.C1013310cMo;
import X.C16A3;
import X.C16AE;
import X.C16AG;
import X.C207707169m;
import X.C207715169u;
import X.C20774016At;
import X.C20774116Au;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.AnchorAlienationButton;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class PoiViewModel extends C207707169m {
    public final MutableLiveData<C207715169u> j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public PoiStruct f11661m;
    public final Lazy n;

    public PoiViewModel() {
        this(0);
    }

    public C16AE cl1() {
        return C16AE.LIZ(C16AE.LIZLLL);
    }

    public final PoiItemAnchorInfo fl1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiStruct poiStruct = this.f11661m;
        if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null) {
            return null;
        }
        return poiItemExtStruct.getPoiItemAnchorInfo();
    }

    public final PoiSchema hl1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiStruct poiStruct = this.f11661m;
        if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null) {
            return null;
        }
        return poiItemAnchorInfo.getSchema();
    }

    public final boolean il1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiStruct poiStruct = this.f11661m;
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

    public final String gl1() {
        List<PoiAnchorContentStruct> minorTags;
        String strJoinToString$default;
        PoiItemAnchorInfo poiItemAnchorInfoFl1 = fl1();
        if (poiItemAnchorInfoFl1 == null || (minorTags = poiItemAnchorInfoFl1.getMinorTags()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(minorTags, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(178), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public final boolean jl1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        AnchorAlienationButton alienationRightBtn;
        String text;
        PoiStruct poiStruct = this.f11661m;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && poiItemAnchorInfo.getStyleType() == 3 && (alienationRightBtn = poiItemAnchorInfo.getAlienationRightBtn()) != null && (text = alienationRightBtn.getText()) != null && text.length() > 0) {
            return true;
        }
        return false;
    }

    public final boolean kl1() {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiStruct poiStruct = this.f11661m;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && poiItemAnchorInfo.getStyleType() == 2 && poiItemAnchorInfo.getAlienationInfo() != null) {
            return true;
        }
        return false;
    }

    public final boolean ml1() {
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiItemAnchorTag suffix;
        String content;
        if (this.a == QUIModuleBusinessScene.COMMENT) {
            return false;
        }
        JSONObject jSONObject = this.b;
        if ((jSONObject != null && jSONObject.optInt("show_suffix", -1) == 0) || (poiStruct = this.f11661m) == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null || (suffix = poiItemAnchorInfo.getSuffix()) == null) {
            return false;
        }
        if ((!SimpleLocationHelper.Companion.isLocationEnabled() && suffix.getType() == 4) || aM() || (content = suffix.getContent()) == null || content.length() <= 0) {
            return false;
        }
        return true;
    }

    public /* synthetic */ PoiViewModel(int i) {
        this(QUIModuleBusinessScene.FEED);
    }

    public C20774016At dl1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C20774016At c20774016At = C20774016At.LJIIIZ;
        return C20774116Au.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiViewModel(QUIModuleBusinessScene scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.j = new MutableLiveData<>();
        this.k = 3;
        this.l = 2;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 410));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ll1(org.json.JSONObject r35, com.ss.android.ugc.aweme.feed.model.Aweme r36) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel.ll1(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C207707169m
    public final void bl1(Aweme aweme, String str, JSONObject jSONObject) {
        super.bl1(aweme, str, jSONObject);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PoiViewModel$update$1(this, aweme, jSONObject, null), 3, null);
    }

    public C16A3 el1(String aid, PoiItemAnchorInfo anchorInfo, C1013310cMo c1013310cMo) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C16A3 c16a3 = C16A3.LJFF;
        return C16AG.LIZ();
    }
}
